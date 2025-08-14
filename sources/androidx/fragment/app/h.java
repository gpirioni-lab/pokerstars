package androidx.fragment.app;

import androidx.fragment.app.SpecialEffectsController;
import androidx.fragment.app.k;

public final /* synthetic */ class h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k.c f5684a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SpecialEffectsController.Operation f5685b;

    public /* synthetic */ h(k.c cVar, SpecialEffectsController.Operation operation) {
        this.f5684a = cVar;
        this.f5685b = operation;
    }

    public final void run() {
        k.O(this.f5684a, this.f5685b);
    }
}
