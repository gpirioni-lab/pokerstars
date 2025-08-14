package we;

import ae.v2;
import android.net.Uri;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.view.View;
import android.webkit.URLUtil;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pokerstars.mf.a1;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.g9;
import com.pokerstars.mf.w;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRWebTokenType;
import com.squareup.picasso.e;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import tf.q;

public final class c1 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final c1 f28629a = new c1();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final String f28630b = ".png";

    public static final class a implements Runnable {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<TextView> f28631a;

        public a(@NotNull TextView textView) {
            this.f28631a = new WeakReference<>(textView);
        }

        public void run() {
            TextView textView = this.f28631a.get();
            if (textView != null) {
                q.a aVar = q.f39874p0;
                String format = aVar.c().C().format(w1.f28803a.s());
                String j10 = w.f31748c.j();
                String o10 = aVar.c().o();
                textView.setText(format + " | v " + j10 + "-" + o10);
                xf.d.g().postDelayed(this, 1000);
            }
        }
    }

    public static final class b extends URLSpan {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final String f28632a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final Function0<Unit> f28633b;

        public b(@NotNull String str, @NotNull String str2, @NotNull Function0<Unit> function0) {
            super(str);
            this.f28632a = str2;
            this.f28633b = function0;
        }

        public void onClick(@NotNull View view) {
            Uri safeParseUri = UrlUtils.safeParseUri("NativeLegalFooterUtils - 3", getURL());
            if (s.W(safeParseUri.toString(), this.f28632a, false, 2, (Object) null)) {
                this.f28633b.invoke();
            } else if (!nf.d.f39372a.t(safeParseUri, (Fragment) null)) {
                f0.A0().w1(getURL());
            }
        }
    }

    static final class c extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f28634l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(String str) {
            super(0);
            this.f28634l = str;
        }

        @NotNull
        public final String invoke() {
            String str = this.f28634l;
            return "Cannot find drawable resource with name: " + str + " from WidgetLegalFooter.getImageViewForLogo()";
        }
    }

    public static final class d extends e.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f28635a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ImageView f28636b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f28637c;

        d(String str, ImageView imageView, String str2) {
            this.f28635a = str;
            this.f28636b = imageView;
            this.f28637c = str2;
        }

        public void onError(Exception exc) {
            o0.k(exc, this.f28635a);
            c1.f28629a.c(this.f28636b, this.f28637c);
        }
    }

    public static final class e implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f28638a;

        e(String str) {
            this.f28638a = str;
        }

        public void a(Object obj, Object obj2, Error error) {
            boolean z10;
            if (g9.o(error, obj2)) {
                String valueOf = String.valueOf(obj2);
                c1 c1Var = c1.f28629a;
                String f10 = c1Var.f(this.f28638a);
                boolean z11 = true;
                if (c1Var.f(valueOf).length() == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    if (f10.length() <= 0) {
                        z11 = false;
                    }
                    if (z11) {
                        f0.A0().w1(valueOf + StyleConstants.SpecialSymbols.STYLE_COLOR_PREFIX + f10);
                        return;
                    }
                }
                f0.A0().w1(valueOf);
            }
        }
    }

    public static final class f implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f28639a;

        f(String str) {
            this.f28639a = str;
        }

        public void a(Object obj, Object obj2, Error error) {
            boolean z10;
            if (g9.o(error, obj2)) {
                String valueOf = String.valueOf(obj2);
                c1 c1Var = c1.f28629a;
                String f10 = c1Var.f(this.f28639a);
                boolean z11 = true;
                if (c1Var.f(valueOf).length() == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    if (f10.length() <= 0) {
                        z11 = false;
                    }
                    if (z11) {
                        f0.A0().w1(valueOf + StyleConstants.SpecialSymbols.STYLE_COLOR_PREFIX + f10);
                        return;
                    }
                }
                f0.A0().w1(valueOf);
            }
        }
    }

    static final class g extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f28640l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(String str) {
            super(0);
            this.f28640l = str;
        }

        public final void invoke() {
            c1.f28629a.g((String) z.t0(UrlUtils.safeParseUri("NativeLegalFooterUtils - 2", this.f28640l).getPathSegments()), this.f28640l);
        }
    }

    private c1() {
    }

    /* access modifiers changed from: private */
    public final void c(ImageView imageView, String str) {
        int identifier = imageView.getResources().getIdentifier(str, "drawable", f0.y0().getPackageName());
        if (identifier != 0) {
            imageView.setImageDrawable(androidx.core.content.a.getDrawable(imageView.getContext(), identifier));
            return;
        }
        a3.f(a3.f30956a, imageView, (com.pokerstars.mf.f) null, (com.pokerstars.mf.e) null, (com.pokerstars.mf.f[]) null, new c(str), 7, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void e(String str, View view) {
        if (r.R(str, "https://pokerstars.com/resolve/", false, 2, (Object) null)) {
            g9.n().x((String) z.t0(UrlUtils.safeParseUri("NativeLegalFooterUtils - 1", str).getPathSegments()), PYRWebTokenType.PYRT_None, new e(str));
            return;
        }
        f0.A0().w1(str);
    }

    @NotNull
    public final ImageView d(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        ImageView imageView = new ImageView(f0.y0());
        com.pokerstars.casinog.views.d.i(imageView, y7.f(str3), "footerLogo");
        boolean z10 = true;
        imageView.setAdjustViewBounds(true);
        if (r.R(str, "&", false, 2, (Object) null)) {
            f28629a.c(imageView, s.C0(str, "&"));
        } else {
            if (str4.length() <= 0) {
                z10 = false;
            }
            if (z10) {
                String str5 = f28630b;
                o0.h(str4 + str + str5).l(imageView, new d(str2, imageView, str));
            } else {
                f28629a.c(imageView, str);
            }
        }
        if (URLUtil.isValidUrl(str2)) {
            imageView.setOnClickListener(new b1(str2));
        }
        return imageView;
    }

    @NotNull
    public final String f(@NotNull String str) {
        if (!s.W(str, StyleConstants.SpecialSymbols.STYLE_COLOR_PREFIX, false, 2, (Object) null)) {
            return "";
        }
        return (String) s.O0(str, new String[]{StyleConstants.SpecialSymbols.STYLE_COLOR_PREFIX}, false, 0, 6, (Object) null).get(1);
    }

    public final void g(@NotNull String str, @NotNull String str2) {
        g9.n().x(str, PYRWebTokenType.PYRT_None, new f(str2));
    }

    public final void h(@NotNull JsonObject jsonObject, @NotNull TextView textView) {
        String N = w1.N(jsonObject.get("html"));
        if (N == null) {
            N = "";
        }
        textView.setText(sf.e.i(p1.n(N)));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        SpannableString spannableString = (SpannableString) textView.getText();
        for (URLSpan uRLSpan : (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class)) {
            int spanStart = spannableString.getSpanStart(uRLSpan);
            int spanEnd = spannableString.getSpanEnd(uRLSpan);
            spannableString.removeSpan(uRLSpan);
            String url = uRLSpan.getURL();
            spannableString.setSpan(new b(url, "https://pokerstars.com/resolve/", new g(url)), spanStart, spanEnd, 0);
        }
    }

    public final void i(@NotNull View view, @NotNull JsonObject jsonObject, @NotNull String str) {
        v2 a10 = v2.a(view);
        a10.f20266b.removeAllViews();
        for (JsonElement jsonElement : w1.n(jsonObject, "logos")) {
            String z10 = w1.z(jsonElement, "icon");
            String z11 = w1.z(jsonElement, "uri");
            if (!(z10 == null || z11 == null)) {
                a10.f20266b.addView(f28629a.d(z10, z11, "legal-footer-casino-style", str));
            }
        }
    }
}
