package vo.vortex.enums;

import java.nio.charset.StandardCharsets;

/**
 *
 *
 * @author zhangzhen
 * @date 2023年7月1日
 *
 */
public enum HttpStatusCodeEnum {

	HTTP_100(100, "Continue", "Continue".getBytes(StandardCharsets.US_ASCII)),
	HTTP_101(101, "Switching Protocols", "Switching Protocols".getBytes(StandardCharsets.US_ASCII)),
	HTTP_102(102, "Processing", "Processing".getBytes(StandardCharsets.US_ASCII)),
	HTTP_103(103, "Early Hints", "Early Hints".getBytes(StandardCharsets.US_ASCII)),

	HTTP_200(200, "OK", "OK".getBytes(StandardCharsets.US_ASCII)),
	HTTP_201(201, "Created", "Created".getBytes(StandardCharsets.US_ASCII)),
	HTTP_202(202, "Accepted", "Accepted".getBytes(StandardCharsets.US_ASCII)),
	HTTP_203(203, "Non-Authoritative Information", "Non-Authoritative Information".getBytes(StandardCharsets.US_ASCII)),
	/**
	 * 204 要求body必须为空且无Content*头
	 */
	HTTP_204(204, "No Content", "No Content".getBytes(StandardCharsets.US_ASCII)),
	HTTP_205(205, "Reset Content", "Reset Content".getBytes(StandardCharsets.US_ASCII)),
	HTTP_206(206, "Partial Content", "Partial Content".getBytes(StandardCharsets.US_ASCII)),
	HTTP_207(207, "Multi-Status", "Multi-Status".getBytes(StandardCharsets.US_ASCII)),
	HTTP_208(208, "Already Reported", "Already Reported".getBytes(StandardCharsets.US_ASCII)),
	HTTP_226(226, "IM Used", "IM Used".getBytes(StandardCharsets.US_ASCII)),
	HTTP_300(300, "Multiple Choices", "Multiple Choices".getBytes(StandardCharsets.US_ASCII)),
	HTTP_301(301, "Moved Permanently", "Moved Permanently".getBytes(StandardCharsets.US_ASCII)),
	HTTP_302(302, "Found", "Found".getBytes(StandardCharsets.US_ASCII)),
	HTTP_303(303, "See Other", "See Other".getBytes(StandardCharsets.US_ASCII)),
	HTTP_304(304, "Not Modified", "Not Modified".getBytes(StandardCharsets.US_ASCII)),
	HTTP_307(307, "Temporary Redirect", "Temporary Redirect".getBytes(StandardCharsets.US_ASCII)),
	HTTP_308(308, "Permanent Redirect", "Permanent Redirect".getBytes(StandardCharsets.US_ASCII)),

	HTTP_400(400, "Bad Request", "Bad Request".getBytes(StandardCharsets.US_ASCII)),
	HTTP_401(401, "Unauthorized", "Unauthorized".getBytes(StandardCharsets.US_ASCII)),
	HTTP_402(402, "Payment Required", "Payment Required".getBytes(StandardCharsets.US_ASCII)),
	HTTP_403(403, "Forbidden", "Forbidden".getBytes(StandardCharsets.US_ASCII)),
	HTTP_404(404, "Not Found", "Not Found".getBytes(StandardCharsets.US_ASCII)),
	HTTP_405(405, "Method Not Allowed", "Method Not Allowed".getBytes(StandardCharsets.US_ASCII)),
	HTTP_406(406, "Not Acceptable", "Not Acceptable".getBytes(StandardCharsets.US_ASCII)),
	HTTP_407(407, "Proxy Authentication Required", "Proxy Authentication Required".getBytes(StandardCharsets.US_ASCII)),
	HTTP_408(408, "Request Timeout", "Request Timeout".getBytes(StandardCharsets.US_ASCII)),
	HTTP_409(409, "Conflict", "Conflict".getBytes(StandardCharsets.US_ASCII)),
	HTTP_410(410, "Gone", "Gone".getBytes(StandardCharsets.US_ASCII)),
	HTTP_411(411, "Length Required", "Length Required".getBytes(StandardCharsets.US_ASCII)),
	HTTP_412(412, "Precondition Failed", "Precondition Failed".getBytes(StandardCharsets.US_ASCII)),
	HTTP_413(413, "Content Too Large", "Content Too Large".getBytes(StandardCharsets.US_ASCII)),
	HTTP_414(414, "URI Too Long", "URI Too Long".getBytes(StandardCharsets.US_ASCII)),
	HTTP_415(415, "Unsupported Media Type", "Unsupported Media Type".getBytes(StandardCharsets.US_ASCII)),
	HTTP_416(416, "Range Not Satisfiable", "Range Not Satisfiable".getBytes(StandardCharsets.US_ASCII)),
	HTTP_417(417, "Expectation Failed", "Expectation Failed".getBytes(StandardCharsets.US_ASCII)),
	/**
	 * 418 非标准：IANA 注册为“(Unused)”，"I'm a teapot" 为社区玩笑短语
	 */
	HTTP_418(418, "I'm a teapot", "I'm a teapot".getBytes(StandardCharsets.US_ASCII)),
	HTTP_421(421, "Misdirected Request", "Misdirected Request".getBytes(StandardCharsets.US_ASCII)),
	/**
	 * 422 原因短语按 RFC 9110 已由 "Unprocessable Entity" 更新为 "Unprocessable Content"
	 */
	HTTP_422(422, "Unprocessable Content", "Unprocessable Content".getBytes(StandardCharsets.US_ASCII)),
	HTTP_423(423, "Locked", "Locked".getBytes(StandardCharsets.US_ASCII)),
	HTTP_424(424, "Failed Dependency", "Failed Dependency".getBytes(StandardCharsets.US_ASCII)),
	HTTP_425(425, "Too Early", "Too Early".getBytes(StandardCharsets.US_ASCII)),
	HTTP_426(426, "Upgrade Required", "Upgrade Required".getBytes(StandardCharsets.US_ASCII)),
	HTTP_428(428, "Precondition Required", "Precondition Required".getBytes(StandardCharsets.US_ASCII)),
	HTTP_429(429, "Too Many Requests", "Too Many Requests".getBytes(StandardCharsets.US_ASCII)),
	HTTP_431(431, "Request Header Fields Too Large",
			"Request Header Fields Too Large".getBytes(StandardCharsets.US_ASCII)),
	HTTP_451(451, "Unavailable For Legal Reasons", "Unavailable For Legal Reasons".getBytes(StandardCharsets.US_ASCII)),

	HTTP_500(500, "Internal Server Error", "Internal Server Error".getBytes(StandardCharsets.US_ASCII)),
	HTTP_501(501, "Not Implemented", "Not Implemented".getBytes(StandardCharsets.US_ASCII)),
	HTTP_502(502, "Bad Gateway", "Bad Gateway".getBytes(StandardCharsets.US_ASCII)),
	HTTP_503(503, "Service Unavailable", "Service Unavailable".getBytes(StandardCharsets.US_ASCII)),
	HTTP_504(504, "Gateway Timeout", "Gateway Timeout".getBytes(StandardCharsets.US_ASCII)),
	HTTP_505(505, "HTTP Version Not Supported", "HTTP Version Not Supported".getBytes(StandardCharsets.US_ASCII)),
	HTTP_506(506, "Variant Also Negotiates", "Variant Also Negotiates".getBytes(StandardCharsets.US_ASCII)),
	HTTP_507(507, "Insufficient Storage", "Insufficient Storage".getBytes(StandardCharsets.US_ASCII)),
	HTTP_508(508, "Loop Detected", "Loop Detected".getBytes(StandardCharsets.US_ASCII)),
	/**
	 * 510 状态码已被 IANA 废弃（OBSOLETED），保留仅作历史参考
	 */
	HTTP_510(510, "Not Extended", "Not Extended".getBytes(StandardCharsets.US_ASCII)),
	HTTP_511(511,
			"Network Authentication Required", "Network Authentication Required".getBytes(StandardCharsets.US_ASCII)),

	;

	private final int statusCode;
	private final String reasonPhrase;
	private final byte[] reasonPhraseBytes;

	HttpStatusCodeEnum(final int statusCode, final String reasonPhrase, final byte[] reasonPhraseBytes) {
		this.statusCode = statusCode;
		this.reasonPhrase = reasonPhrase;
		this.reasonPhraseBytes = reasonPhraseBytes;
	}

	public int getStatusCode() {
		return this.statusCode;
	}

	public String getReasonPhrase() {
		return this.reasonPhrase;
	}

	public byte[] getReasonPhraseBytes() {
		return this.reasonPhraseBytes;
	}

	private static final int MAX_STATUS_CODE = 512;

	private static final byte[][] REASON_PHRASE_BYTES_TABLE = new byte[MAX_STATUS_CODE][];

	private static final byte[] EMPTY = {};

	static {
		for (final HttpStatusCodeEnum e : values()) {
			if ((e.statusCode >= 0) && (e.statusCode < MAX_STATUS_CODE)) {
				REASON_PHRASE_BYTES_TABLE[e.statusCode] = e.reasonPhraseBytes;
			}
		}
	}

	public static byte[] reasonPhraseBytesOf(final int statusCode) {
		if ((statusCode < 0) || (statusCode >= MAX_STATUS_CODE)) {
			return EMPTY;
		}
		final byte[] b = REASON_PHRASE_BYTES_TABLE[statusCode];
		return b == null ? EMPTY : b;
	}

}