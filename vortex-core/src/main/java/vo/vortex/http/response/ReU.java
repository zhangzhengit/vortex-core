package vo.vortex.http.response;

import java.nio.charset.StandardCharsets;

import vo.vortex.common.CR;
import vo.vortex.common.J;
import vo.vortex.enums.AccessDeniedCodeEnum;
import vo.vortex.enums.ConnectionEnum;
import vo.vortex.enums.ContentTypeEnum;
import vo.vortex.enums.HeaderEnum;
import vo.vortex.enums.HttpStatusCodeEnum;

/**
 * 一些响应
 *
 * @author zhangzhen
 * @date 2025年1月21日 下午4:24:43
 *
 */
public class ReU {

	private static final byte[] SERVICE_UNAVAILABLE_RESPONSE =
								("HTTP/1.1 " + HttpStatusCodeEnum.HTTP_503.getStatusCode() + " " + HttpStatusCodeEnum.HTTP_503.getReasonPhrase() + "\r\n" +
							    "Content-Length: 0\r\n" +
							    "Connection: close\r\n" +
							    "\r\n")
							    .getBytes(StandardCharsets.ISO_8859_1);

	private static final byte[] BAD_REQUEST_RESPONSE =
			("HTTP/1.1 " + HttpStatusCodeEnum.HTTP_400.getStatusCode() + " " + HttpStatusCodeEnum.HTTP_400.getReasonPhrase() + "\r\n" +
					"Content-Length: 0\r\n" +
					"Connection: close\r\n" +
					"\r\n")
			.getBytes(StandardCharsets.ISO_8859_1);

	public static byte[] g503Bytes() {
		return SERVICE_UNAVAILABLE_RESPONSE;
	}

	public static byte[] g400Bytes() {
		return BAD_REQUEST_RESPONSE;
	}

	public static ZResponse response429(final String message, final boolean keepAlive) {
		return jsonResponse(keepAlive)
				.httpStatusCodeEnum(HttpStatusCodeEnum.HTTP_429)
				.body(J.toJSONString(CR.error(HttpStatusCodeEnum.HTTP_429.getReasonPhrase() + " " + message)));
	}

	public static ZResponse response429API() {
		return new ZResponse()
						.contentType(ContentTypeEnum.APPLICATION_JSON.getTypeBytes())
						.httpStatusCodeEnum(HttpStatusCodeEnum.HTTP_429)
						.header(HeaderEnum.CONNECTION.getNameBytes(), ConnectionEnum.CLOSE.getValueBytes())
						.body(J.toJSONString(CR.error(AccessDeniedCodeEnum.API.getCode(),
								AccessDeniedCodeEnum.API.getInternalMessage())));
	}

	public static ZResponse response429ZSESSIONID() {
		return new ZResponse()
						.contentType(ContentTypeEnum.APPLICATION_JSON.getTypeBytes())
						.httpStatusCodeEnum(HttpStatusCodeEnum.HTTP_429)
						.header(HeaderEnum.CONNECTION.getNameBytes(), ConnectionEnum.CLOSE.getValueBytes())
						.body(J.toJSONString(CR.error(AccessDeniedCodeEnum.ZSESSIONID.getCode(),
								AccessDeniedCodeEnum.ZSESSIONID.getMessageToClient())));
	}

	public static ZResponse response405(final String message, final boolean keepAlive) {
		final ZResponse r = jsonResponse(keepAlive)
				.httpStatusCodeEnum(HttpStatusCodeEnum.HTTP_405)
				.body(J.toJSONString(CR.error(HttpStatusCodeEnum.HTTP_405.getReasonPhrase() + " " + message)))
				;
		return r;
	}

	public static ZResponse response505(final String message, final boolean keepAlive) {
		final String m = HttpStatusCodeEnum.HTTP_505.getReasonPhrase() + " " + message;
		final ZResponse r = jsonResponse(keepAlive)
				.httpStatusCodeEnum(HttpStatusCodeEnum.HTTP_505)
				.body(J.toJSONString(CR.error(m)));
		return r;
	}
	public static ZResponse response404(final String message, final boolean keepAlive) {
		final ZResponse r = jsonResponse(keepAlive)
				.httpStatusCodeEnum(HttpStatusCodeEnum.HTTP_404)
				.body(J.toJSONString(CR.error(HttpStatusCodeEnum.HTTP_404.getReasonPhrase() + " " + message)));
		return r;
	}

	public static ZResponse response400(final String message, final boolean keepAlive) {
		final ZResponse r = jsonResponse(keepAlive)
				.httpStatusCodeEnum(HttpStatusCodeEnum.HTTP_400)
				.body(J.toJSONString(CR.error(HttpStatusCodeEnum.HTTP_400.getReasonPhrase() + " " + message)));
		return r;
	}

	public static ZResponse response431(final String message, final boolean keepAlive) {
		final ZResponse r = jsonResponse(keepAlive)
				.httpStatusCodeEnum(HttpStatusCodeEnum.HTTP_431)
				.body(J.toJSONString(CR.error(HttpStatusCodeEnum.HTTP_431.getReasonPhrase() + " " + message)));
		return r;
	}

	private static ZResponse jsonResponse(final boolean keepAlive) {
		return new ZResponse()
				.contentType(ContentTypeEnum.APPLICATION_JSON.getTypeBytes())
				.header(HeaderEnum.CONNECTION.getNameBytes(),
						keepAlive
						? ConnectionEnum.KEEP_ALIVE.getValueBytes()
						: ConnectionEnum.CLOSE.getValueBytes());
	}

}
