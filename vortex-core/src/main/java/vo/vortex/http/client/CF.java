package vo.vortex.http.client;

/**
 *
 *
 * @author zhangzhen
 * @date 2026年12月13日 06:10:42
 */
public class CF {
	private int port;

	public int getPort() {
		return this.port;
	}

	public String getHost() {
		return this.host;
	}

	private String host;

	public static CF p(final String url) {
		int port = 80;
		String host = null;
		final int i = url.indexOf(":");
		if (i > -1) {
			host = url.substring(0, i);
			final int m2 = url.indexOf("/", i);
			final String ps = m2 > i ? url.substring(i + 1, m2) : url.substring(i + 1);
			port = Integer.parseInt(ps);
		} else {
			host = url;
		}

		final CF cf = new CF();
		cf.host = host;
		cf.port = port;
		return cf;

	}

}
