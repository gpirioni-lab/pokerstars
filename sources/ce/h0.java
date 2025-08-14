package ce;

import android.net.Uri;
import android.webkit.WebView;
import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.fragments.fe;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import we.g0;

public final class h0 extends c1 {
    @NotNull
    public static final a G0 = new a((DefaultConstructorMarker) null);
    private final int C0 = 310;
    private final int D0 = 450;
    private int E0 = 310;
    private int F0 = 450;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final h0 a(@NotNull String str, String str2, @NotNull String str3) {
            return (h0) fe.k1(new h0(), str, str2, str3);
        }
    }

    public h0() {
        JsonObject L = w1.L(y7.e().h("@postlogin-popUp-style"));
        this.E0 = w1.r(L, "w", 310);
        this.F0 = w1.r(L, CmcdHeadersFactory.STREAMING_FORMAT_HLS, 450);
    }

    @NotNull
    public static final h0 Y1(@NotNull String str, String str2, @NotNull String str3) {
        return G0.a(str, str2, str3);
    }

    /* access modifiers changed from: protected */
    public int G1() {
        return g0.z() ? this.F0 : this.E0;
    }

    /* access modifiers changed from: protected */
    public int H1() {
        return g0.z() ? this.E0 : this.F0;
    }

    /* access modifiers changed from: protected */
    public boolean j1(@NotNull WebView webView, Uri uri) {
        return true;
    }
}
