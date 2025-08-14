package androidx.fragment.app;

import androidx.collection.a;
import androidx.fragment.app.SpecialEffectsController;

public final /* synthetic */ class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SpecialEffectsController.Operation f5673a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SpecialEffectsController.Operation f5674b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f5675c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ a f5676d;

    public /* synthetic */ e(SpecialEffectsController.Operation operation, SpecialEffectsController.Operation operation2, boolean z10, a aVar) {
        this.f5673a = operation;
        this.f5674b = operation2;
        this.f5675c = z10;
        this.f5676d = aVar;
    }

    public final void run() {
        k.P(this.f5673a, this.f5674b, this.f5675c, this.f5676d);
    }
}
