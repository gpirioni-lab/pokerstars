package com.sumsub.sns.presentation.screen;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.sumsub.sns.core.common.h0;
import com.sumsub.sns.core.presentation.BaseFragment;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import com.sumsub.sns.core.presentation.base.SNSViewModel.SNSViewModelState;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import xh.c;

@Metadata(bv = {}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\u000e\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005B\u0007¢\u0006\u0004\b\u0017\u0010\u0018J&\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\u001a\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J#\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0013\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/sumsub/sns/presentation/screen/a;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;", "S", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel;", "VM", "Lcom/sumsub/sns/core/presentation/BaseFragment;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "", "success", "Landroid/os/Parcelable;", "payload", "", "a", "Lcom/sumsub/sns/core/domain/model/c;", "introParams", "(Lcom/sumsub/sns/core/domain/model/c;Landroid/os/Parcelable;)Lkotlin/Unit;", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public abstract class a<S extends SNSViewModel.SNSViewModelState, VM extends SNSViewModel<S>> extends BaseFragment<S, VM> {
    /* access modifiers changed from: private */
    public static final void a(a aVar, String str, Bundle bundle) {
        aVar.a(BaseFragment.Companion.isSuccessResult(bundle), bundle.getParcelable("payload"));
    }

    public void a(boolean z10, Parcelable parcelable) {
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        requireActivity().getSupportFragmentManager().C1("instructions_request_key", this, new c(this));
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    public final Unit a(@NotNull com.sumsub.sns.core.domain.model.c cVar, Parcelable parcelable) {
        h0 appListener = getAppListener();
        if (appListener == null) {
            return null;
        }
        appListener.a(cVar, parcelable);
        return Unit.f39065a;
    }
}
