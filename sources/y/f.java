package y;

import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import java.util.regex.Pattern;

public final class f {

    /* renamed from: a  reason: collision with root package name */
    public static final Pattern f16190a = Pattern.compile("^[0-1]*$", 2);

    public static String a(int i10, int i11) {
        String str;
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            str = SessionDescription.SUPPORTED_SDP_VERSION;
            if (i10 <= 0) {
                break;
            }
            if ((i10 & 1) == 1) {
                str = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
            }
            sb2.insert(0, str);
            i10 >>= 1;
        }
        while (sb2.length() < i11) {
            sb2.insert(0, str);
        }
        return sb2.toString();
    }
}
