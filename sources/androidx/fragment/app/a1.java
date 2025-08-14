package androidx.fragment.app;

import androidx.fragment.app.SpecialEffectsController;

public final /* synthetic */ class a1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SpecialEffectsController f5643a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SpecialEffectsController.b f5644b;

    public /* synthetic */ a1(SpecialEffectsController specialEffectsController, SpecialEffectsController.b bVar) {
        this.f5643a = specialEffectsController;
        this.f5644b = bVar;
    }

    public final void run() {
        SpecialEffectsController.d(this.f5643a, this.f5644b);
    }
}
