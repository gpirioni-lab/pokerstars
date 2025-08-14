package t5;

import android.net.Uri;
import com.urbanairship.analytics.MediaEventTemplate;

public final class b {
    public static boolean a(Uri uri) {
        return b(uri) && !e(uri);
    }

    public static boolean b(Uri uri) {
        if (uri == null || !"content".equals(uri.getScheme()) || !MediaEventTemplate.MEDIA_EVENT_TEMPLATE.equals(uri.getAuthority())) {
            return false;
        }
        return true;
    }

    public static boolean c(Uri uri) {
        return b(uri) && e(uri);
    }

    public static boolean d(int i10, int i11) {
        return i10 != Integer.MIN_VALUE && i11 != Integer.MIN_VALUE && i10 <= 512 && i11 <= 384;
    }

    private static boolean e(Uri uri) {
        return uri.getPathSegments().contains("video");
    }
}
