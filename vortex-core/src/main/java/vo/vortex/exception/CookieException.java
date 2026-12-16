package vo.vortex.exception;

/**
 *
 * Cookie设值异常
 *
 * @author zhangzhen
 * @date 2026年12月16日 12:26:10
 */
public class CookieException extends ResponseException {

	private static final long serialVersionUID = 1L;

	public static final String PREFIX = "Cookie设值异常：";

	public CookieException(final String message) {
		super(PREFIX + message);
	}

	public CookieException(final String message, final Integer httpStatus) {
		super(PREFIX + message, httpStatus);
	}

}
