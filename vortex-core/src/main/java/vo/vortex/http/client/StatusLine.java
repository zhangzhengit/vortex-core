package vo.vortex.http.client;

/**
 *
 * 响应行
 *
 * @author zhangzhen
 * @date 2026年12月8日 06:53:09
 */
public class StatusLine {

	private final String httpVersion;
	private final int statusCode;
	private final String reasonPhrase;

	public StatusLine(final String httpVersion, final int statusCode, final String reasonPhrase) {
		this.httpVersion = httpVersion;
		this.statusCode = statusCode;
		this.reasonPhrase = reasonPhrase;
	}

	public String getHttpVersion() {
		return this.httpVersion;
	}

	public int getStatusCode() {
		return this.statusCode;
	}

	public String getReasonPhrase() {
		return this.reasonPhrase;
	}

	@Override
	public String toString() {
		final StringBuilder builder = new StringBuilder();
		builder.append("StatusLine [httpVersion=");
		builder.append(this.httpVersion);
		builder.append(", statusCode=");
		builder.append(this.statusCode);
		builder.append(", reasonPhrase=");
		builder.append(this.reasonPhrase);
		builder.append("]");
		return builder.toString();
	}


}
