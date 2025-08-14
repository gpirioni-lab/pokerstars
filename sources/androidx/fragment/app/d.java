package androidx.fragment.app;

import androidx.fragment.app.SpecialEffectsController;
import java.util.List;

public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ List f5669a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SpecialEffectsController.Operation f5670b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ k f5671c;

    public /* synthetic */ d(List list, SpecialEffectsController.Operation operation, k kVar) {
        this.f5669a = list;
        this.f5670b = operation;
        this.f5671c = kVar;
    }

    public final void run() {
        k.F(this.f5669a, this.f5670b, this.f5671c);
    }
}
