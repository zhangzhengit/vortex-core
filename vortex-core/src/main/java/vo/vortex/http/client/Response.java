package vo.vortex.http.client;

import java.util.Arrays;
import java.util.List;

/**
 *
 *
 * @author zhangzhen
 * @date 2026年12月8日 07:36:26
 */
public class Response {

	private StatusLine statusLine;
	private ResponseParseStatusEnum rpse = ResponseParseStatusEnum.PARSE_LINE;

	private int headerRNIndex;
	private int headerRNRNIndex;
	private List<Header> headers;
	private byte[] body;
	/**
	 * 原始的协议响应
	 */
	private byte[] rawResponse;

	public void nextRPSE() {
		if (this.rpse == ResponseParseStatusEnum.PARSE_LINE) {
			this.setRpse(ResponseParseStatusEnum.PARSE_HEADER);
		} else if (this.rpse == ResponseParseStatusEnum.PARSE_HEADER) {
			this.setRpse(ResponseParseStatusEnum.PARSE_BODY);
		} else if (this.rpse == ResponseParseStatusEnum.PARSE_BODY) {
			this.setRpse(ResponseParseStatusEnum.PARSE_LINE);
		}
	}

	public ResponseParseStatusEnum getRpse() {
		return this.rpse;
	}

	public void setRpse(final ResponseParseStatusEnum rpse) {
		this.rpse = rpse;
	}

	public StatusLine getStatusLine() {
		return this.statusLine;
	}

	public void setStatusLine(final StatusLine line) {
		this.statusLine = line;
	}

	public int getHeaderRNIndex() {
		return this.headerRNIndex;
	}

	public void setHeaderRNIndex(final int headerRNIndex) {
		this.headerRNIndex = headerRNIndex;
	}

	public List<Header> getHeaders() {
		return this.headers;
	}

	public void setHeaders(final List<Header> headers) {
		this.headers = headers;
	}

	public int getHeaderRNRNIndex() {
		return this.headerRNRNIndex;
	}

	public void setHeaderRNRNIndex(final int headerRNRNIndex) {
		this.headerRNRNIndex = headerRNRNIndex;
	}

	public byte[] getBody() {
		return this.body;
	}

	public void setBody(final byte[] body) {
		this.body = body;
	}


	public String rawResponseString() {
		return new String(this.rawResponse);
	}

	public boolean isOk() {
		return this.getStatusLine().getStatusCode() == 200;
	}

	public String body() {
		return new String(this.body);
	}

	public byte[] getRawResponse() {
		return this.rawResponse;
	}

	public void setRawResponse(final byte[] rawResponse) {
		this.rawResponse = rawResponse;
	}

	@Override
	public String toString() {
		final StringBuilder builder = new StringBuilder();
		builder.append("Response [statusLine=");
		builder.append(this.statusLine);
		builder.append(", headers=");
		builder.append(this.headers);
		builder.append(", body=");
		builder.append(Arrays.toString(this.body));
		builder.append(", rawResponse=");
		builder.append(Arrays.toString(this.rawResponse));
		builder.append("]");
		return builder.toString();
	}


}
