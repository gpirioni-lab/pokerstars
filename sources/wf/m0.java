package wf;

import android.text.InputFilter;
import com.pokerstars.mf.j4;
import org.jetbrains.annotations.NotNull;
import qe.f;
import we.i0;
import we.i1;
import we.k1;

public class m0 implements a1, w0 {

    /* renamed from: a  reason: collision with root package name */
    private j f40661a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final f f40662b;

    public m0(@NotNull s0 s0Var) {
        this.f40662b = j4.f31247a.h(s0Var);
    }

    public void a(j jVar) {
        this.f40661a = jVar;
    }

    @NotNull
    public b1 b(@NotNull String str) {
        b1 r10 = i1.f28685a.r(str, getConfig());
        b1 b1Var = b1.Valid;
        if (r10 != b1Var) {
            return r10;
        }
        return b1Var;
    }

    @NotNull
    public InputFilter[] c() {
        return new InputFilter[]{new InputFilter.LengthFilter(getConfig().getMax()), new i0(getConfig(), e()), new k1()};
    }

    @NotNull
    /* renamed from: d */
    public f getConfig() {
        return this.f40662b;
    }

    public j e() {
        return this.f40661a;
    }
}
