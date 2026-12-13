package vo.vortex.http.client;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;

import vo.vortex.common.AU;
import vo.vortex.common.ZArray;
import vo.vortex.enums.HeaderEnum;

/**
 *
 * 一个http连接
 *
 * @author zhangzhen
 * @date 2026年12月8日 02:08:03
 */
public class Connection {

	public static final String RN = "\r\n";
	public static final String RNRN = "\r\n\r\n";
	public static final int BUFFER_MAX = 1024 * 8;

	private final String host;
	private final int port;
	private final Socket socket;
	private final OutputStream outputStream;
	private final InputStream inputStream;
	private final BufferedInputStream bufferedInputStream;

	public Response send(final String rawRequest) {
		try {
			this.outputStream.write(rawRequest.getBytes(StandardCharsets.UTF_8));
			this.outputStream.flush();
		} catch (final IOException e) {
			e.printStackTrace();
		}

		// 开始读取
		final byte[] b = new byte[BUFFER_MAX];
		final ZArray array = new ZArray(BUFFER_MAX);
		final Response response = new Response();
		while (true) {
			// 三种break情况 Content-Length读完了/-1了/transfer-encoding读到0\r\n\r\n了
			int read = -1;
			try {
				read = this.bufferedInputStream.read(b);
			} catch (final IOException e) {
				e.printStackTrace();
			}
			if (read == -1) {
				break;
			}

			array.add(b, 0, read);

			parse(array, response);

			if (response.getRpse() == ResponseParseStatusEnum.PARSE_LINE) {
				break;
			}

		}

		return response;
	}

	private void close() {
		try {
			this.outputStream.close();
			this.bufferedInputStream.close();
			this.socket.close();
		} catch (final IOException e) {
			e.printStackTrace();
		}
	}

	public Socket getSocket() {
		return this.socket;
	}

	public OutputStream getOutputStream() {
		return this.outputStream;
	}

	public InputStream getInputStream() {
		return this.inputStream;
	}

	public BufferedInputStream getBufferedInputStream() {
		return this.bufferedInputStream;
	}

	public Connection(final String host, final int port) throws UnknownHostException, IOException {
		this.host = host;
		this.port = port;
		this.socket =new Socket(host, port) ;
//		System.out.println("new socket = " + (host + ":" + port) + "\t" + "id = " + this.socket.hashCode());

		this.outputStream = this.socket.getOutputStream();
		this.inputStream = this.socket.getInputStream();
		this.bufferedInputStream = new BufferedInputStream(this.inputStream);
	}

	private static void parse(final ZArray array, final Response response) {
		final ResponseParseStatusEnum rpse = response.getRpse();
		switch (rpse) {
		case PARSE_LINE:
			parseLine(array, response);
			break;

		case PARSE_HEADER:
			parseHeader(array, response);
			break;

		case PARSE_BODY:
			parseBody(array, response);
			break;

		default:
			throw new IllegalArgumentException("Unexpected value: " + rpse);
		}

	}

	private static void parseLine(final ZArray array, final Response response) {
		final byte[] b = array.getRawArray();
		final boolean startsWithHttp = HU.startsWithHttp(b);
		if (!startsWithHttp) {
			throw new IllegalArgumentException("响应错误");
		}

		final int headerRNIndex = AU.search(b, RN, 1, 8);
		if (headerRNIndex > -1) {
			response.setHeaderRNIndex(headerRNIndex);
			final String line = new String(b, 0, headerRNIndex);
			final String[] lineA = line.split("\\s+", 3);

			final int statusCode = parseStatusCode(lineA);
			final String rp = lineA.length < 3 ? "" : lineA[2];
			final StatusLine line2 = new StatusLine(lineA[0], statusCode, rp);
			response.setStatusLine(line2);

			// line OK，继续解析header
			response.nextRPSE();
			parseHeader(array, response);
		}
	}

	private static void parseHeader(final ZArray array, final Response res) {
		final byte[] b = array.getRawArray();
		final int rnrnIndex = AU.search(b, RNRN, 1, res.getHeaderRNIndex() + RN.getBytes().length);

//		System.out.println("rnrnIndex = " + rnrnIndex);
		// 找到了头的截止符号了
		if (rnrnIndex > -1) {
			res.setHeaderRNRNIndex(rnrnIndex);
			// 开始解析header
			final byte[] copyOfRange = Arrays.copyOfRange(b, res.getHeaderRNIndex() + RN.getBytes().length, rnrnIndex);
//			System.out.println("header = ");
			final String hs = new String(copyOfRange);
//			System.out.println(hs);
			final String[] split = hs.split(RN);
			final List<Header> headers = new ArrayList<>();
			for (final String c : split) {
				final String[] s2 = c.split(":", 2);
				final Header hea = new Header(s2[0].trim().toLowerCase(Locale.ROOT),
						s2.length == 2 ? (s2[1].trim()) : "");
				headers.add(hea);
			}

			// header OK，继续解析body
			res.setHeaders(headers);
			res.nextRPSE();
			parseBody(array, res);
		}

	}
	private static void parseBody(final ZArray array, final Response res) {

		final List<Header> hs = res.getHeaders();

		final Optional<Header> te = hs.stream()
				.filter(h -> Objects.equals(h.getName(), HeaderEnum.TRANSFER_ENCODING.getName()))
				.findAny();
		final Optional<Header> cl = hs.stream()
				.filter(h -> Objects.equals(h.getName(), HeaderEnum.CONTENT_LENGTH.getName()))
				.findAny();

		res.setRawResponse(array.toByteArray());

		if (!te.isPresent() && !cl.isPresent()) {
			// 无TE和CL，表示无body
			res.nextRPSE();
			return;
		}

		// 优先 transfer-encoding 然后 content-length 都无则无body
		if (te.isPresent()) {
			// FIXME 2026年12月9日 02:38:02 zhangzhen : 补充这里
			return;
		}

		if (cl.isPresent()) {
			final Header clH = cl.get();
			final int headerRNRNIndex = res.getHeaderRNRNIndex();

			final int tC = headerRNRNIndex + RNRN.getBytes().length
					+ Integer.parseInt(clH.getValue())
					+ RN.length();

			final byte[] byteArray = array.toByteArray();
			if (byteArray.length == tC) {

				final byte[] bodyBA = Arrays.copyOfRange(byteArray, headerRNRNIndex + RNRN.getBytes().length,
						tC - RN.getBytes().length);
				res.setBody(bodyBA);
			}
		}

		return;

	}

	private static int parseStatusCode(final String[] lineA) {
		return Integer.parseInt(lineA[1]);
	}

}
