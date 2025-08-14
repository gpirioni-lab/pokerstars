package l8;

import android.view.View;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l9.d;
import m7.b;
import org.jetbrains.annotations.NotNull;
import s9.g;
import y7.p;

@Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0004H\u0016J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\b\u0010\f\u001a\u00020\u000bH\u0014¨\u0006\u0013"}, d2 = {"Ll8/u0;", "Ll9/d;", "", "message", "", "C", "Q", "z", "", "t", "()Ljava/lang/Long;", "", "O", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "o", "a", "messaging_ui_release"}, k = 1, mv = {1, 6, 0})
public final class u0 extends d {
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    public static final a f18699o = new a((DefaultConstructorMarker) null);

    /* renamed from: p  reason: collision with root package name */
    private static final long f18700p = TimeUnit.DAYS.toMillis(1);

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Ll8/u0$a;", "", "", "DAY_IN_MILLIS", "J", "<init>", "()V", "messaging_ui_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public u0(@NotNull View view) {
        super(view);
    }

    public void C(String str) {
        this.itemView.setContentDescription(str);
        h8.a.b(this.itemView, true);
    }

    /* access modifiers changed from: protected */
    public boolean O() {
        boolean z10;
        boolean b10 = b.b(p.B);
        if (g.i(this.f26485f) || g.j(this.f26485f)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!v() || b10 || !z10) {
            return false;
        }
        return true;
    }

    public void Q() {
        String a10 = g8.b.a(this.itemView.getContext(), this.f26485f);
        I(a10);
        C(a10);
    }

    @NotNull
    public Long t() {
        return Long.valueOf((f18700p + this.f26485f) - System.currentTimeMillis());
    }

    public void z() {
        Q();
    }
}
