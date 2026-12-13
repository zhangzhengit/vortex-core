package vo.vortex.http.client;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.stream.IntStream;

/**
 *
 *
 * @author zhangzhen
 * @date 2026年12月6日 01:52:10
 */
public class H {

	public static void main(final String[] args) {
		System.setProperty("java.util.concurrent.ForkJoinPool.common.parallelism", "32");
		final String rawRequest =
				    "GET /now HTTP/3.1\r\n"
				  + "hoST: localhost\r\n"
				  + "user-agent: javaclient1.0\r\n"
				  + "connection:keep-alive\r\n"
				  + "connection:close\r\n"
//				  + "Accept-Encoding:gzip, deflate, br, zstd\r\n"
				  + "\r\n";

		final int n = 1 * 1;

		IntStream.range(1, n + 1)
//		.parallel()
		.forEach(c -> {

			System.out.println(
					LocalDateTime.now() + " "
							+ "已完成次数 = " + c);
//			r("localhost:80", rawRequest);
			r("47.95.221.254:11111", rawRequest);
		});
		for (int c = 1; c <= n; c++) {
		}

	}
	public static void r(final String url, final String rawRequest) {
		final CF cf = CF.p(url);
		final Connection c = connect(cf.getPort(),cf.getHost());
//		System.out.println("连接成功");
		final Response response = c.send(rawRequest);
		System.out.println("------rawResponseString = ");
		final String responseString = response.rawResponseString();
		System.out.println(responseString);
	}

	private static Connection connect(final int port, final String host) {
		try {
			return new Connection(host, port);
		} catch (final IOException e) {
			e.printStackTrace();
		}
		return null;
	}


}
