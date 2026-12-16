package vo.vortex.exception;

/**
 *
 * 响应时出现的异常
 *
 * @author zhangzhen
 * @date 2026年12月16日 16:07:04
 */
public class ResponseException extends ZFException {

	private static final long serialVersionUID = 1L;

	public ResponseException() {
	}

	public ResponseException(final String message) {
		super(message);
	}

	public ResponseException(final String message, final int httpStatus) {
		super(message, httpStatus);
	}

}
