package vo.vortex.http.client;

/**
 *
 *
 * @author zhangzhen
 * @date 2026年12月8日 07:51:12
 */
public class Header {

	private final String name;
	private final String value;

	public Header(final String name, final String value) {
		this.name = name;
		this.value = value;
	}

	public String getName() {
		return this.name;
	}

	public String getValue() {
		return this.value;
	}

	@Override
	public String toString() {
		final StringBuilder builder = new StringBuilder();
		builder.append("Header [name=");
		builder.append(this.name);
		builder.append(", value=");
		builder.append(this.value);
		builder.append("]");
		return builder.toString();
	}

}
