package b0;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import b0.a;
import org.jetbrains.annotations.NotNull;

public class i extends a<Uri, Boolean> {
    @NotNull
    /* renamed from: a */
    public Intent createIntent(@NotNull Context context, @NotNull Uri uri) {
        return new Intent("android.media.action.IMAGE_CAPTURE").putExtra("output", uri);
    }

    /* renamed from: b */
    public final a.C0117a<Boolean> getSynchronousResult(@NotNull Context context, @NotNull Uri uri) {
        return null;
    }

    @NotNull
    /* renamed from: c */
    public final Boolean parseResult(int i10, Intent intent) {
        return Boolean.valueOf(i10 == -1);
    }
}
