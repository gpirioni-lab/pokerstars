package wf;

import android.text.Editable;
import android.widget.EditText;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import we.i2;
import we.v1;

public class r0 {

    /* renamed from: a  reason: collision with root package name */
    private final EditText f40714a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final t0 f40715b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f40716c;

    public static final class a implements t0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function0<Boolean> f40717a;

        a(Function0<Boolean> function0) {
            this.f40717a = function0;
        }

        @NotNull
        public b1 b(@NotNull String str) {
            return this.f40717a.invoke().booleanValue() ? b1.Valid : b1.Empty;
        }
    }

    static final class b extends t implements Function0<Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f40718l = new b();

        b() {
            super(0);
        }

        @NotNull
        public final Boolean invoke() {
            return Boolean.TRUE;
        }
    }

    public r0(EditText editText, @NotNull t0 t0Var) {
        this.f40714a = editText;
        this.f40715b = t0Var;
        this.f40716c = true;
    }

    public EditText a() {
        return this.f40714a;
    }

    public final boolean b() {
        return this.f40716c;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0007, code lost:
        r0 = r0.getText();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean c() {
        /*
            r2 = this;
            android.widget.EditText r0 = r2.a()
            r1 = 1
            if (r0 == 0) goto L_0x0016
            android.text.Editable r0 = r0.getText()
            if (r0 == 0) goto L_0x0016
            int r0 = r0.length()
            if (r0 != 0) goto L_0x0014
            goto L_0x0016
        L_0x0014:
            r0 = 0
            r1 = 0
        L_0x0016:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: wf.r0.c():boolean");
    }

    public final boolean d() {
        boolean z10;
        EditText a10;
        EditText a11 = a();
        if (a11 == null || a11.isFocusable()) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10 || (a10 = a()) == null) {
            return false;
        }
        a10.requestFocus();
        i2.f28687a.t(a10);
        v1.f28794a.o(a10);
        return true;
    }

    public final void e(boolean z10) {
        this.f40716c = z10;
    }

    @NotNull
    public b1 f() {
        Editable editable;
        EditText a10 = a();
        if (a10 != null) {
            editable = a10.getText();
        } else {
            editable = null;
        }
        return this.f40715b.b(s.n1(String.valueOf(editable)).toString());
    }

    public r0(EditText editText, @NotNull Function0<Boolean> function0) {
        this(editText, (t0) new a(function0));
    }

    public r0(EditText editText) {
        this(editText, (Function0<Boolean>) b.f40718l);
    }
}
