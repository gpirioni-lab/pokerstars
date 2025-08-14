package ph;

import com.sumsub.sns.core.presentation.form.FormFragment;

public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FormFragment f39454a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f39455b;

    public /* synthetic */ b(FormFragment formFragment, int i10) {
        this.f39454a = formFragment;
        this.f39455b = i10;
    }

    public final void run() {
        FormFragment.m21validateForm$lambda7(this.f39454a, this.f39455b);
    }
}
