package b0;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class h extends a<Intent, androidx.activity.result.a> {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f7751d = new a((DefaultConstructorMarker) null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @NotNull
    /* renamed from: a */
    public Intent createIntent(@NotNull Context context, @NotNull Intent intent) {
        return intent;
    }

    @NotNull
    /* renamed from: b */
    public androidx.activity.result.a parseResult(int i10, Intent intent) {
        return new androidx.activity.result.a(i10, intent);
    }
}
