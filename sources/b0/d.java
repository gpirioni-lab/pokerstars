package b0;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.annotation.RequiresApi;
import b0.a;
import java.util.List;
import org.jetbrains.annotations.NotNull;

@RequiresApi
public class d extends a<String[], List<Uri>> {
    @NotNull
    /* renamed from: a */
    public Intent createIntent(@NotNull Context context, @NotNull String[] strArr) {
        return new Intent("android.intent.action.OPEN_DOCUMENT").putExtra("android.intent.extra.MIME_TYPES", strArr).putExtra("android.intent.extra.ALLOW_MULTIPLE", true).setType("*/*");
    }

    /* renamed from: b */
    public final a.C0117a<List<Uri>> getSynchronousResult(@NotNull Context context, @NotNull String[] strArr) {
        return null;
    }

    @NotNull
    /* renamed from: c */
    public final List<Uri> parseResult(int i10, Intent intent) {
        List<Uri> a10;
        if (!(i10 == -1)) {
            intent = null;
        }
        return (intent == null || (a10 = b.f7745d.a(intent)) == null) ? r.j() : a10;
    }
}
