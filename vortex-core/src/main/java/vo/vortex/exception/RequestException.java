package vo.vortex.exception;

/**
 *
 * 解析请求时的异常
 *
 * @author zhangzhen
 * @date 2026年12月16日 16:02:24
 */
public class RequestException extends ZFException {

	private static final long serialVersionUID = 1L;

	public RequestException() {
	}

	public RequestException(final String message) {
		super(message);
	}

	public RequestException(final String message, final int httpStatus) {
		super(message, httpStatus);
	}

}
