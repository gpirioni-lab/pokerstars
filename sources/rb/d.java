package rb;

import android.content.Context;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import androidx.annotation.NonNull;
import r7.a;
import u7.c;
import ua.g;

public class d {
    @NonNull
    public static g a(String str, Context context) {
        try {
            String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(context.getContentResolver().getType(Uri.parse(str)));
            if (extensionFromMimeType != null) {
                return g.getFileTypeFromExtension(extensionFromMimeType);
            }
            return g.UNKNOWN;
        } catch (Exception e10) {
            c.f17176a.e("FileSharingUtils", a.ERR_000000B8, "Failed to get file sharing type.", e10);
            return g.UNKNOWN;
        }
    }

    public static boolean b(g gVar) {
        return gVar != null && gVar.getCommonFileType() == g.a.DOCUMENT;
    }
}
