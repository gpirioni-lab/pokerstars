package cf;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.j4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public abstract class h0 extends i0 {
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public static final a f29689m = new a((DefaultConstructorMarker) null);

    /* renamed from: l  reason: collision with root package name */
    private ge.a f29690l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(String str) {
            if (j4.f31247a.I()) {
                we.a aVar = we.a.f28610a;
                if (str == null) {
                    str = "";
                }
                MfRAMService.R1().t6(aVar.e(str));
            }
        }

        public final void b(String str) {
            if (j4.f31247a.t()) {
                we.a aVar = we.a.f28610a;
                if (str == null) {
                    str = "";
                }
                MfRAMService.R1().y6(aVar.j(str));
            }
        }
    }

    public h0(@NotNull View view, String str, @NotNull Fragment fragment) {
        super(view, str, fragment);
    }

    public final ge.a U() {
        return this.f29690l;
    }

    public final void V(ge.a aVar) {
        this.f29690l = aVar;
    }
}
