package qg;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import ig.f;

public class p {

    /* renamed from: a  reason: collision with root package name */
    private f f39554a;

    /* renamed from: b  reason: collision with root package name */
    private p f39555b;

    /* renamed from: c  reason: collision with root package name */
    private q f39556c;

    /* renamed from: d  reason: collision with root package name */
    private o f39557d;

    public p(@NonNull f fVar, @Nullable p pVar, @NonNull q qVar) {
        this.f39554a = fVar;
        this.f39555b = pVar;
        this.f39556c = qVar;
    }

    @Nullable
    public synchronized o a() {
        o oVar;
        if (this.f39557d == null && this.f39556c != null) {
            p pVar = this.f39555b;
            if (pVar != null) {
                oVar = pVar.a();
            } else {
                oVar = null;
            }
            this.f39557d = this.f39556c.e(this.f39554a, oVar);
            this.f39554a = null;
            this.f39555b = null;
            this.f39556c = null;
        }
        return this.f39557d;
    }
}
