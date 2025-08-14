package wf;

import com.pokerstars.mf.i3;
import com.pokerstars.mf.r2d.R2DSignUpDelegate;
import org.jetbrains.annotations.NotNull;

public final class f1 extends i3<R2DSignUpDelegate> {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final f1 f40630c = new f1();

    public static final class a extends i3<R2DSignUpDelegate>.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f40631b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(String str) {
            super();
            this.f40631b = str;
        }

        /* renamed from: b */
        public void a(@NotNull R2DSignUpDelegate r2DSignUpDelegate) {
            r2DSignUpDelegate.c(this.f40631b);
        }
    }

    private f1() {
    }

    public final void d(String str) {
        b(new a(str));
    }
}
