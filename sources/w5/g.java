package w5;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import r5.f;
import u5.v;
import w5.h;

public class g extends n6.g<f, v<?>> implements h {

    /* renamed from: e  reason: collision with root package name */
    private h.a f15985e;

    public g(long j10) {
        super(j10);
    }

    @SuppressLint({"InlinedApi"})
    public void a(int i10) {
        if (i10 >= 40) {
            d();
        } else if (i10 >= 20 || i10 == 15) {
            m(h() / 2);
        }
    }

    @Nullable
    public /* bridge */ /* synthetic */ v b(@NonNull f fVar, @Nullable v vVar) {
        return (v) super.k(fVar, vVar);
    }

    @Nullable
    public /* bridge */ /* synthetic */ v c(@NonNull f fVar) {
        return (v) super.l(fVar);
    }

    public void e(@NonNull h.a aVar) {
        this.f15985e = aVar;
    }

    /* access modifiers changed from: protected */
    /* renamed from: n */
    public int i(@Nullable v<?> vVar) {
        if (vVar == null) {
            return super.i(null);
        }
        return vVar.getSize();
    }

    /* access modifiers changed from: protected */
    /* renamed from: o */
    public void j(@NonNull f fVar, @Nullable v<?> vVar) {
        h.a aVar = this.f15985e;
        if (aVar != null && vVar != null) {
            aVar.d(vVar);
        }
    }
}
