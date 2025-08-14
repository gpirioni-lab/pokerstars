package we;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class t {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f28781e = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public static final Void f28782f = null;

    /* renamed from: a  reason: collision with root package name */
    private boolean f28783a;

    /* renamed from: b  reason: collision with root package name */
    private Integer f28784b;

    /* renamed from: c  reason: collision with root package name */
    private ConstraintLayout f28785c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final d f28786d = new d();

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Void a() {
            return t.f28782f;
        }
    }

    private final void e() {
        if (!this.f28783a) {
            h.x("View has not been binded, please call .bind first", "ConstraintLayoutUtils", (String) null, 4, (Object) null);
        }
    }

    public final void b() {
        e();
        ConstraintLayout constraintLayout = this.f28785c;
        if (constraintLayout != null) {
            this.f28786d.i(constraintLayout);
        }
    }

    @NotNull
    public final t c(int i10, @NotNull ConstraintLayout constraintLayout) {
        this.f28784b = Integer.valueOf(i10);
        this.f28785c = constraintLayout;
        this.f28786d.n(constraintLayout);
        this.f28783a = true;
        return this;
    }

    @NotNull
    public final t d(Integer num) {
        int i10;
        e();
        Integer num2 = this.f28784b;
        if (num2 != null) {
            int intValue = num2.intValue();
            d dVar = this.f28786d;
            if (num != null) {
                i10 = num.intValue();
            } else {
                i10 = 0;
            }
            dVar.q(intValue, 4, i10, 4);
        }
        return this;
    }

    @NotNull
    public final t f(Integer num) {
        int i10;
        e();
        Integer num2 = this.f28784b;
        if (num2 != null) {
            int intValue = num2.intValue();
            d dVar = this.f28786d;
            if (num != null) {
                i10 = num.intValue();
            } else {
                i10 = 0;
            }
            dVar.q(intValue, 7, i10, 7);
        }
        return this;
    }

    @NotNull
    public final t g(Integer num) {
        int i10;
        e();
        Integer num2 = this.f28784b;
        if (num2 != null) {
            int intValue = num2.intValue();
            d dVar = this.f28786d;
            if (num != null) {
                i10 = num.intValue();
            } else {
                i10 = 0;
            }
            dVar.q(intValue, 7, i10, 6);
        }
        return this;
    }

    @NotNull
    public final t h(Integer num) {
        int i10;
        e();
        Integer num2 = this.f28784b;
        if (num2 != null) {
            int intValue = num2.intValue();
            d dVar = this.f28786d;
            if (num != null) {
                i10 = num.intValue();
            } else {
                i10 = 0;
            }
            dVar.q(intValue, 6, i10, 7);
        }
        return this;
    }

    @NotNull
    public final t i(Integer num) {
        int i10;
        e();
        Integer num2 = this.f28784b;
        if (num2 != null) {
            int intValue = num2.intValue();
            d dVar = this.f28786d;
            if (num != null) {
                i10 = num.intValue();
            } else {
                i10 = 0;
            }
            dVar.q(intValue, 3, i10, 3);
        }
        return this;
    }
}
