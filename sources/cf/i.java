package cf;

import android.view.View;
import android.widget.TextView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import ld.m1;
import org.jetbrains.annotations.NotNull;
import sk.m;
import tf.q;
import xf.d;
import xf.e;

public abstract class i extends o {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f29702d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final m f29703e = o.a(new a(this));

    static final class a extends t implements Function0<e> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ i f29704l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(i iVar) {
            super(0);
            this.f29704l = iVar;
        }

        @NotNull
        /* renamed from: b */
        public final e invoke() {
            return new e(this.f29704l.f29702d);
        }
    }

    public i(@NotNull View view, @NotNull String str) {
        super(view, str, false, 4, (DefaultConstructorMarker) null);
        this.f29702d = (TextView) view.findViewById(m1.navbar_subtitle);
    }

    private final e v() {
        return (e) this.f29703e.getValue();
    }

    public final void w() {
        if (q.f39874p0.c().R()) {
            d.g().removeCallbacks(v());
            if (d.t() || d.u()) {
                d.g().post(v());
            }
        }
    }
}
