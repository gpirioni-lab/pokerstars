package we;

import android.net.Uri;
import android.text.Spanned;
import android.view.View;
import android.webkit.URLUtil;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.pokerstars.mf.a1;
import com.pokerstars.mf.g9;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.impl.utils.HtmlCompat;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRWebTokenType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import kotlin.text.Regex;
import ld.f0;
import org.jetbrains.annotations.NotNull;

public final class m0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final m0 f28724a = new m0();

    public static final class a implements HtmlCompat.HtmlCompatCustomURLSpanFactory {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f28725a;

        /* renamed from: we.m0$a$a  reason: collision with other inner class name */
        public static final class C0446a extends HtmlCompat.CustomURLSpan {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Function0<Unit> f28726a;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0446a(Fragment fragment, Function0<Unit> function0, String str) {
                super(str, fragment);
                this.f28726a = function0;
            }

            public void onClick(@NotNull View view) {
                this.f28726a.invoke();
            }
        }

        a(Function0<Unit> function0) {
            this.f28725a = function0;
        }

        @NotNull
        public HtmlCompat.CustomURLSpan createSpan(Fragment fragment, String str) {
            return new C0446a(fragment, this.f28725a, p1.C(str));
        }
    }

    public static final class b implements a1 {
        b() {
        }

        public void a(Object obj, Object obj2, Error error) {
            if (g9.o(error, obj2)) {
                String valueOf = String.valueOf(obj2);
                if (URLUtil.isValidUrl(valueOf)) {
                    f0.A0().openExternalUrl(valueOf);
                }
            }
        }
    }

    public static final class c implements HtmlCompat.HtmlCompatCustomURLSpanFactory {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Fragment f28727a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Regex f28728b;

        static final class a extends t implements Function0<Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ String f28729l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ Regex f28730m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(String str, Regex regex) {
                super(0);
                this.f28729l = str;
                this.f28730m = regex;
            }

            /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
                r1 = we.m0.f28724a;
             */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final void invoke() {
                /*
                    r3 = this;
                    java.lang.String r0 = r3.f28729l
                    if (r0 == 0) goto L_0x0011
                    we.m0 r1 = we.m0.f28724a
                    kotlin.text.Regex r2 = r3.f28730m
                    java.lang.String r0 = r1.d(r0, r2)
                    if (r0 == 0) goto L_0x0011
                    r1.g(r0)
                L_0x0011:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: we.m0.c.a.invoke():void");
            }
        }

        c(Fragment fragment, Regex regex) {
            this.f28727a = fragment;
            this.f28728b = regex;
        }

        @NotNull
        public HtmlCompat.CustomURLSpan createSpan(Fragment fragment, String str) {
            String C = p1.C(str);
            Fragment fragment2 = this.f28727a;
            Regex regex = this.f28728b;
            return new n1(C, fragment2, regex, new a(str, regex));
        }
    }

    private m0() {
    }

    /* access modifiers changed from: private */
    public final String d(String str, Regex regex) {
        return p1.C(regex != null ? i1.f28685a.c(regex, str) : null);
    }

    private final CharSequence e(Fragment fragment, String str, String str2, String str3, String str4, String str5, String str6) {
        return HtmlCompat.fromHtml(fragment, z2.q(str, str2, str3, str4, str5, str6));
    }

    /* access modifiers changed from: private */
    public final void g(String str) {
        g9.n().z(str, PYRWebTokenType.PYRT_None, true, new b());
    }

    public static /* synthetic */ void j(m0 m0Var, TextView textView, Fragment fragment, String str, String str2, String str3, String str4, String str5, String str6, int i10, Object obj) {
        int i11 = i10;
        m0Var.i(textView, fragment, str, (i11 & 8) != 0 ? "" : str2, (i11 & 16) != 0 ? "" : str3, (i11 & 32) != 0 ? "" : str4, (i11 & 64) != 0 ? "" : str5, (i11 & 128) != 0 ? "" : str6);
    }

    @NotNull
    public final String c(@NotNull String str, @NotNull String str2) {
        return d(Uri.decode(str), new Regex(str2));
    }

    @NotNull
    public final Spanned f(Fragment fragment, String str, @NotNull Function0<Unit> function0) {
        return HtmlCompat.fromHtml(fragment, str, new a(function0));
    }

    @NotNull
    public final Spanned h(Fragment fragment, String str, Regex regex) {
        return HtmlCompat.fromHtml(fragment, str, new c(fragment, regex));
    }

    public final void i(@NotNull TextView textView, Fragment fragment, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6) {
        TextView textView2 = textView;
        textView.setText(e(fragment, str, str2, str3, str4, str5, str6));
        textView.setMovementMethod(d1.f28644a.a());
    }
}
