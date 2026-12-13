package vo.vortex.http.client;

/**
 * 	header
 *
 * @author zhangzhen
 * @date 2026年12月8日 03:15:58
 */
public class HU {

	public static boolean startsWithHttp11(final byte[] ba) {
		if (!startsWithHttp(ba)) {
			return false;
		}

		if (ba.length < 8) {
			return false;
		}

		return ((ba[4] == '/')) && ((ba[5] == '1')) && ((ba[6] == '.')) && ((ba[7] == '1'));
	}

	public static boolean startsWithHttp(final byte[] ba) {
		// HTTP/1.1
		if((ba == null) || (ba.length < 4)) {
			return false;
		}

		return
			  ((ba[0] == 'H') || (ba[0] == 'h'))
			&&((ba[1] == 'T') || (ba[1] == 't'))
			&&((ba[2] == 'T') || (ba[2] == 't'))
			&&((ba[3] == 'P') || (ba[3] == 'p'))
				;

	}

}
