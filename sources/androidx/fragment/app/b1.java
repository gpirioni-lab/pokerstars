package androidx.fragment.app;

import androidx.fragment.app.SpecialEffectsController;

public final /* synthetic */ class b1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SpecialEffectsController f5663a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SpecialEffectsController.b f5664b;

    public /* synthetic */ b1(SpecialEffectsController specialEffectsController, SpecialEffectsController.b bVar) {
        this.f5663a = specialEffectsController;
        this.f5664b = bVar;
    }

    public final void run() {
        SpecialEffectsController.e(this.f5663a, this.f5664b);
    }
}
