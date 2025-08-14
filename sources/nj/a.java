package nj;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.URLSpan;
import android.text.util.Linkify;
import androidx.annotation.NonNull;
import androidx.core.text.util.e;
import bj.i;
import bj.l;
import bj.q;
import bj.s;
import bj.t;
import cj.a;
import ko.o;

public class a extends bj.a {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final int f39381a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final boolean f39382b;

    /* renamed from: nj.a$a  reason: collision with other inner class name */
    class C0689a implements i.a<cj.a> {
        C0689a() {
        }

        /* renamed from: b */
        public void a(@NonNull cj.a aVar) {
            a.p pVar;
            if (a.this.f39382b) {
                pVar = new b(a.this.f39381a);
            } else {
                pVar = new c(a.this.f39381a);
            }
            aVar.d(pVar);
        }
    }

    private static class b extends c {
        b(int i10) {
            super(i10);
        }

        /* access modifiers changed from: protected */
        public boolean b(@NonNull Spannable spannable, int i10) {
            return e.b(spannable, i10);
        }
    }

    private static class c implements a.p {

        /* renamed from: a  reason: collision with root package name */
        private final int f39384a;

        c(int i10) {
            this.f39384a = i10;
        }

        public void a(@NonNull l lVar, @NonNull String str, int i10) {
            s sVar = lVar.v().c().get(o.class);
            if (sVar != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                if (b(spannableStringBuilder, this.f39384a)) {
                    URLSpan[] uRLSpanArr = (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class);
                    if (uRLSpanArr != null && uRLSpanArr.length > 0) {
                        q n10 = lVar.n();
                        t builder = lVar.builder();
                        for (URLSpan uRLSpan : uRLSpanArr) {
                            cj.b.f30380e.d(n10, uRLSpan.getURL());
                            t.j(builder, sVar.a(lVar.v(), n10), spannableStringBuilder.getSpanStart(uRLSpan) + i10, spannableStringBuilder.getSpanEnd(uRLSpan) + i10);
                        }
                    }
                }
            }
        }

        /* access modifiers changed from: protected */
        public boolean b(@NonNull Spannable spannable, int i10) {
            return Linkify.addLinks(spannable, i10);
        }
    }

    a(int i10, boolean z10) {
        this.f39381a = i10;
        this.f39382b = z10;
    }

    @NonNull
    public static a c() {
        return e(false);
    }

    @NonNull
    public static a d(int i10, boolean z10) {
        return new a(i10, z10);
    }

    @NonNull
    public static a e(boolean z10) {
        return d(7, z10);
    }

    public void configure(@NonNull i.b bVar) {
        bVar.a(cj.a.class, new C0689a());
    }
}
