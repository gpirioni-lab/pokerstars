package cf;

import ae.z2;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.pokerstars.casinog.views.AspectRatioImageView;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import we.g0;
import we.o0;

public final class v extends z2 {

    /* renamed from: w  reason: collision with root package name */
    private final String f30101w;
    @NotNull

    /* renamed from: x  reason: collision with root package name */
    private final z2 f30102x;
    @NotNull

    /* renamed from: y  reason: collision with root package name */
    private final b f30103y = new b(this);

    static final class a extends t implements Function1<Boolean, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ ImageView f30104l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ int f30105m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(ImageView imageView, int i10) {
            super(1);
            this.f30104l = imageView;
            this.f30105m = i10;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Boolean) obj).booleanValue());
            return Unit.f39065a;
        }

        public final void invoke(boolean z10) {
            if (!z10) {
                this.f30104l.setImageResource(this.f30105m);
            }
        }
    }

    public static final class b extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ v f30106a;

        b(v vVar) {
            this.f30106a = vVar;
        }

        public void w() {
            this.f30106a.l0(true);
        }
    }

    public v(@NotNull View view, String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
        this.f30101w = str;
        this.f30102x = z2.a(view);
        m0(this, false, 1, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void l0(boolean z10) {
        int i10;
        String z11 = w1.z(y7.f(this.f30101w), "backgroundImage.uri");
        AspectRatioImageView aspectRatioImageView = this.f30102x.f20402e;
        if (g0.F()) {
            i10 = o0.f28741a.f(0L);
        } else {
            i10 = o0.c(0L);
        }
        int i11 = i10;
        aspectRatioImageView.post(new u(aspectRatioImageView, z11, i11, new a(aspectRatioImageView, i11), z10));
    }

    static /* synthetic */ void m0(v vVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        vVar.l0(z10);
    }

    /* access modifiers changed from: private */
    public static final void n0(ImageView imageView, String str, int i10, Function1 function1, boolean z10) {
        o0.s(o0.f28741a, imageView, str, i10, function1, 0, z10, false, 80, (Object) null);
    }
}
