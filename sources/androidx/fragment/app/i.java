package androidx.fragment.app;

import android.animation.Animator;
import androidx.core.os.e;
import androidx.fragment.app.SpecialEffectsController;

public final /* synthetic */ class i implements e.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Animator f5686a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SpecialEffectsController.Operation f5687b;

    public /* synthetic */ i(Animator animator, SpecialEffectsController.Operation operation) {
        this.f5686a = animator;
        this.f5687b = operation;
    }

    public final void onCancel() {
        k.J(this.f5686a, this.f5687b);
    }
}
