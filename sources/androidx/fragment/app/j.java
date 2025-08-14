package androidx.fragment.app;

import android.view.View;
import androidx.core.os.e;
import androidx.fragment.app.SpecialEffectsController;
import androidx.fragment.app.k;

public final /* synthetic */ class j implements e.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f5688a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ k f5689b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ k.a f5690c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ SpecialEffectsController.Operation f5691d;

    public /* synthetic */ j(View view, k kVar, k.a aVar, SpecialEffectsController.Operation operation) {
        this.f5688a = view;
        this.f5689b = kVar;
        this.f5690c = aVar;
        this.f5691d = operation;
    }

    public final void onCancel() {
        k.K(this.f5688a, this.f5689b, this.f5690c, this.f5691d);
    }
}
