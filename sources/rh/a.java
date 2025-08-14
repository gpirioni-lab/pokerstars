package rh;

import android.view.View;
import com.sumsub.sns.core.presentation.support.SNSSupportFragment;
import com.sumsub.sns.core.presentation.support.SNSSupportViewModel;

public final /* synthetic */ class a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SNSSupportViewModel.SupportItem f39669a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SNSSupportFragment f39670b;

    public /* synthetic */ a(SNSSupportViewModel.SupportItem supportItem, SNSSupportFragment sNSSupportFragment) {
        this.f39669a = supportItem;
        this.f39670b = sNSSupportFragment;
    }

    public final void onClick(View view) {
        SNSSupportFragment.m24handleState$lambda2$lambda1(this.f39669a, this.f39670b, view);
    }
}
