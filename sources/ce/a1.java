package ce;

import android.net.Uri;
import android.webkit.WebView;
import com.pokerstars.casinog.fragments.fe;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class a1 extends c1 {
    @NotNull
    public static final a C0 = new a((DefaultConstructorMarker) null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final a1 a(@NotNull String str, String str2, @NotNull String str3, int i10, boolean z10, boolean z11) {
            return (a1) fe.n1(new a1(), str, str2, str3, i10, z10, z11);
        }
    }

    @NotNull
    public static final a1 Y1(@NotNull String str, String str2, @NotNull String str3, int i10, boolean z10, boolean z11) {
        return C0.a(str, str2, str3, i10, z10, z11);
    }

    /* access modifiers changed from: protected */
    public boolean j1(@NotNull WebView webView, Uri uri) {
        return true;
    }
}
