package b0;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.annotation.RequiresApi;
import b0.a;
import org.jetbrains.annotations.NotNull;

@RequiresApi
public class c extends a<String[], Uri> {
    @NotNull
    /* renamed from: a */
    public Intent createIntent(@NotNull Context context, @NotNull String[] strArr) {
        return new Intent("android.intent.action.OPEN_DOCUMENT").putExtra("android.intent.extra.MIME_TYPES", strArr).setType("*/*");
    }

    /* renamed from: b */
    public final a.C0117a<Uri> getSynchronousResult(@NotNull Context context, @NotNull String[] strArr) {
        return null;
    }

    /* renamed from: c */
    public final Uri parseResult(int i10, Intent intent) {
        if (!(i10 == -1)) {
            intent = null;
        }
        if (intent != null) {
            return intent.getData();
        }
        return null;
    }
}
