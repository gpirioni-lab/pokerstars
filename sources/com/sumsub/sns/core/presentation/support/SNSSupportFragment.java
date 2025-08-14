package com.sumsub.sns.core.presentation.support;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.x0;
import com.sumsub.log.a;
import com.sumsub.sns.core.R$id;
import com.sumsub.sns.core.R$layout;
import com.sumsub.sns.core.analytics.Screen;
import com.sumsub.sns.core.common.ExtensionsKt;
import com.sumsub.sns.core.common.b0;
import com.sumsub.sns.core.common.h;
import com.sumsub.sns.core.presentation.BaseFragment;
import com.sumsub.sns.core.presentation.support.SNSSupportViewModel;
import com.sumsub.sns.core.widget.SNSStepStateKt;
import com.sumsub.sns.core.widget.SNSSupportItemView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.n0;
import org.jetbrains.annotations.NotNull;
import sk.m;

@Metadata(bv = {}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 !2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001!B\u0007¢\u0006\u0004\b\u001f\u0010 J\b\u0010\u0005\u001a\u00020\u0004H\u0014J\u001a\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014R\u001b\u0010\u000f\u001a\u00020\u00038TX\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0011\u001a\u00020\u00108\u0016X\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00158BX\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00158BX\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017R\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u001b8BX\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\""}, d2 = {"Lcom/sumsub/sns/core/presentation/support/SNSSupportFragment;", "Lcom/sumsub/sns/core/presentation/BaseFragment;", "Lcom/sumsub/sns/core/presentation/support/SNSSupportViewModel$ViewState;", "Lcom/sumsub/sns/core/presentation/support/SNSSupportViewModel;", "", "getLayoutId", "state", "Landroid/os/Bundle;", "savedInstanceState", "", "handleState", "viewModel$delegate", "Lsk/m;", "getViewModel", "()Lcom/sumsub/sns/core/presentation/support/SNSSupportViewModel;", "viewModel", "Lcom/sumsub/sns/core/analytics/Screen;", "screen", "Lcom/sumsub/sns/core/analytics/Screen;", "getScreen", "()Lcom/sumsub/sns/core/analytics/Screen;", "Landroid/widget/TextView;", "getTvTitle", "()Landroid/widget/TextView;", "tvTitle", "getTvSubtitle", "tvSubtitle", "Landroid/view/ViewGroup;", "getVgItems", "()Landroid/view/ViewGroup;", "vgItems", "<init>", "()V", "Companion", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public final class SNSSupportFragment extends BaseFragment<SNSSupportViewModel.ViewState, SNSSupportViewModel> {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @NotNull
    private final Screen screen = Screen.SupportScreen;
    @NotNull
    private final m viewModel$delegate = x0.c(this, n0.b(SNSSupportViewModel.class), new SNSSupportFragment$special$$inlined$viewModels$default$2(new SNSSupportFragment$special$$inlined$viewModels$default$1(this)), new x0.a(this), new SNSSupportFragment$viewModel$2(this));

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/presentation/support/SNSSupportFragment$Companion;", "", "()V", "TAG", "", "newInstance", "Landroidx/fragment/app/Fragment;", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Fragment newInstance() {
            return new SNSSupportFragment();
        }
    }

    private final TextView getTvSubtitle() {
        View view = getView();
        if (view != null) {
            return (TextView) view.findViewById(R$id.sns_subtitle);
        }
        return null;
    }

    private final TextView getTvTitle() {
        View view = getView();
        if (view != null) {
            return (TextView) view.findViewById(R$id.sns_title);
        }
        return null;
    }

    private final ViewGroup getVgItems() {
        View view = getView();
        if (view != null) {
            return (ViewGroup) view.findViewById(R$id.sns_list);
        }
        return null;
    }

    /* access modifiers changed from: private */
    /* renamed from: handleState$lambda-2$lambda-1  reason: not valid java name */
    public static final void m24handleState$lambda2$lambda1(SNSSupportViewModel.SupportItem supportItem, SNSSupportFragment sNSSupportFragment, View view) {
        if (!ExtensionsKt.resolve(supportItem.getItem(), sNSSupportFragment.requireContext())) {
            a aVar = a.f32454a;
            wg.a.b(aVar, "SNSSupportFragment", "The SDK is not possible to resolve a click on support item (" + supportItem + ')', (Throwable) null, 4, (Object) null);
        }
    }

    /* access modifiers changed from: protected */
    public int getLayoutId() {
        return R$layout.sns_bottom_sheet_support;
    }

    @NotNull
    public Screen getScreen() {
        return this.screen;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public SNSSupportViewModel getViewModel() {
        return (SNSSupportViewModel) this.viewModel$delegate.getValue();
    }

    /* access modifiers changed from: protected */
    public void handleState(@NotNull SNSSupportViewModel.ViewState viewState, Bundle bundle) {
        TextView tvTitle = getTvTitle();
        if (tvTitle != null) {
            h.a(tvTitle, viewState.getTitle());
        }
        TextView tvSubtitle = getTvSubtitle();
        if (tvSubtitle != null) {
            h.a(tvSubtitle, viewState.getSubtitle());
        }
        ViewGroup vgItems = getVgItems();
        if (vgItems != null) {
            vgItems.removeAllViews();
        }
        for (SNSSupportViewModel.SupportItem supportItem : viewState.getSupportItems()) {
            SNSSupportItemView sNSSupportItemView = new SNSSupportItemView(requireContext(), (AttributeSet) null, 0, 0, 14, (DefaultConstructorMarker) null);
            SNSStepStateKt.setSnsStepState(sNSSupportItemView, supportItem.getStepState());
            Drawable icon = supportItem.getIcon();
            if (icon == null) {
                String iconName = supportItem.getItem().getIconName();
                icon = iconName != null ? b0.f33428a.getIconHandler().onResolveIcon(requireContext(), iconName) : null;
            }
            sNSSupportItemView.setIconStart(icon);
            sNSSupportItemView.setTitle(supportItem.getTitle());
            sNSSupportItemView.setSubtitle(supportItem.getSubtitle());
            sNSSupportItemView.setOnClickListener(new rh.a(supportItem, this));
            ViewGroup vgItems2 = getVgItems();
            if (vgItems2 != null) {
                vgItems2.addView(sNSSupportItemView);
            }
        }
    }
}
