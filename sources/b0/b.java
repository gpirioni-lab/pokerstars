package b0;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.annotation.RequiresApi;
import b0.a;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@RequiresApi
public class b extends a<String, List<Uri>> {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f7745d = new a((DefaultConstructorMarker) null);

    @RequiresApi
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<Uri> a(@NotNull Intent intent) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Uri data = intent.getData();
            if (data != null) {
                linkedHashSet.add(data);
            }
            ClipData clipData = intent.getClipData();
            if (clipData == null && linkedHashSet.isEmpty()) {
                return r.j();
            }
            if (clipData != null) {
                int itemCount = clipData.getItemCount();
                for (int i10 = 0; i10 < itemCount; i10++) {
                    Uri uri = clipData.getItemAt(i10).getUri();
                    if (uri != null) {
                        linkedHashSet.add(uri);
                    }
                }
            }
            return new ArrayList(linkedHashSet);
        }
    }

    @NotNull
    /* renamed from: a */
    public Intent createIntent(@NotNull Context context, @NotNull String str) {
        return new Intent("android.intent.action.GET_CONTENT").addCategory("android.intent.category.OPENABLE").setType(str).putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
    }

    /* renamed from: b */
    public final a.C0117a<List<Uri>> getSynchronousResult(@NotNull Context context, @NotNull String str) {
        return null;
    }

    @NotNull
    /* renamed from: c */
    public final List<Uri> parseResult(int i10, Intent intent) {
        List<Uri> a10;
        if (!(i10 == -1)) {
            intent = null;
        }
        return (intent == null || (a10 = f7745d.a(intent)) == null) ? r.j() : a10;
    }
}
