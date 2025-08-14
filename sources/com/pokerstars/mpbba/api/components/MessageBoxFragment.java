package com.pokerstars.mpbba.api.components;

import android.graphics.Point;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.FragmentTagDelegate;
import com.pokerstars.mpbba.api.MessageBoxFragmentData;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.b;
import com.pokerstars.mpbba.api.utils.Finishable;
import com.pokerstars.mpbba.api.utils.StateMachineHelper;
import com.pokerstars.mpbba.impl.components.MessageBoxFragmentImpl;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpbba.impl.utils.HtmlCompat;
import java.util.List;

public class MessageBoxFragment extends MessageBoxFragmentImpl implements FragmentTagDelegate, FragmentDelegate {
    public static MessageBoxHtmlCompatCustomURLSpanFactory DEFAULT_MESSAGE_BOX_SPAN_FACTORY = new MessageBoxHtmlCompatCustomURLSpanFactory();
    protected String uniqueCustomFragmentTag = null;

    public static class BaseUrlSpan extends HtmlCompat.CustomURLSpan {
        public BaseUrlSpan(@NonNull String str, @Nullable Fragment fragment) {
            super(str, fragment);
        }

        public final void onClick(View view) {
            if (!performClick()) {
                super.onClick(view);
            }
        }

        /* access modifiers changed from: protected */
        public boolean performClick() {
            Fragment fragment = this.parent.get();
            if (!(fragment instanceof MessageBoxFragmentImpl)) {
                return false;
            }
            MessageBoxFragment messageBoxFragment = (MessageBoxFragment) fragment;
            if (!messageBoxFragment.isAutoDismissOnHrefClick()) {
                return false;
            }
            messageBoxFragment.dismissAllowingStateLoss();
            return false;
        }
    }

    public static class MessageBoxHtmlCompatCustomURLSpanFactory implements HtmlCompat.HtmlCompatCustomURLSpanFactory {
        public BaseUrlSpan createSpan(@Nullable Fragment fragment, String str) {
            return new BaseUrlSpan(str, fragment);
        }
    }

    public static void setDefaultMessageBoxSpanFactory(MessageBoxHtmlCompatCustomURLSpanFactory messageBoxHtmlCompatCustomURLSpanFactory) {
        DEFAULT_MESSAGE_BOX_SPAN_FACTORY = messageBoxHtmlCompatCustomURLSpanFactory;
    }

    public /* synthetic */ void computeMinimumSizes(Point point) {
        b.a(this, point);
    }

    public boolean forceDialogPresentationOfChildren() {
        return true;
    }

    public /* synthetic */ Fragment getDrawerFragment(FragmentDelegate.DrawerType drawerType) {
        return b.c(this, drawerType);
    }

    public MessageBoxFragmentData getFragmentData() {
        return super.getFragmentData();
    }

    public /* synthetic */ NavigationBarDelegate getNavigationBarDelegate() {
        return b.d(this);
    }

    public /* synthetic */ float getRequestedMinimumHeightPercent() {
        return b.e(this);
    }

    public /* synthetic */ float getRequestedMinimumWidthPercent() {
        return b.f(this);
    }

    public /* synthetic */ FragmentDelegate.ScreenOrientation getScreenOrientation() {
        return b.g(this);
    }

    public Class<? extends Finishable> getStateToFinishOnDismiss() {
        MessageBoxFragmentData fragmentData = getFragmentData();
        if (fragmentData != null) {
            return fragmentData.getStateClassToFinishOnDismiss();
        }
        return null;
    }

    @Nullable
    public String getStyleName() {
        MessageBoxFragmentData fragmentData = getFragmentData();
        if (fragmentData == null || fragmentData.hasPadding()) {
            return StyleConstants.StyleNames.PLATFORM_HTML_MESSAGE_DIALOG;
        }
        return StyleConstants.StyleNames.PLATFORM_HTML_MESSAGE_DIALOG_NO_PADDING;
    }

    @Nullable
    public String getUniqueCustomFragmentTag() {
        return this.uniqueCustomFragmentTag;
    }

    /* access modifiers changed from: protected */
    public boolean isAutoDismissOnHrefClick() {
        MessageBoxFragmentData fragmentData = getFragmentData();
        if (fragmentData != null) {
            return fragmentData.isAutoDismissOnHrefClick();
        }
        return false;
    }

    public /* synthetic */ boolean isTabBarVisible() {
        return b.i(this);
    }

    public /* synthetic */ boolean onBackPressed() {
        return b.j(this);
    }

    public /* synthetic */ void onFragmentFocusChanged(boolean z10) {
        b.k(this, z10);
    }

    public /* synthetic */ void onNavigationElementsUpdated() {
        b.l(this);
    }

    public void onStart() {
        super.onStart();
        StateMachineHelper.registerStateFinishOnDismiss(this);
    }

    public void setUniqueCustomFragmentTag(@Nullable String str) {
        this.uniqueCustomFragmentTag = str;
    }

    public /* synthetic */ boolean shouldClose() {
        return b.m(this);
    }

    public /* synthetic */ boolean showBackButtonInsteadOfLeftDrawerIcon() {
        return b.n(this);
    }

    public /* synthetic */ boolean showLeftBackButton() {
        return b.o(this);
    }

    public boolean useParentForDeepLink() {
        return !isAutoDismissOnHrefClick();
    }

    public MessageBoxFragment initPlain(String str, @NonNull String str2) {
        super.initPlain(str, str2);
        return this;
    }

    public static class AlertScreenButton {
        @Nullable
        private final Runnable action;
        @NonNull
        private final String businessEventButtonName;
        @NonNull
        private final String text;

        public AlertScreenButton(@NonNull String str, @NonNull String str2, @Nullable Runnable runnable) {
            this.text = str;
            this.action = runnable;
            this.businessEventButtonName = str2;
        }

        @Nullable
        public Runnable getAction() {
            return this.action;
        }

        @NonNull
        public String getBusinessEventButtonName() {
            return this.businessEventButtonName;
        }

        @NonNull
        public String getText() {
            return this.text;
        }

        @Deprecated
        public AlertScreenButton(@NonNull String str, @Nullable Runnable runnable) {
            this(str, "", runnable);
        }
    }

    public MessageBoxFragment init(String str, String str2, @NonNull String str3) {
        super.init(str, str2, str3);
        return this;
    }

    public MessageBoxFragment init(String str, String str2, AlertScreenButton alertScreenButton, @NonNull String str3) {
        super.init(str, str2, alertScreenButton, str3);
        return this;
    }

    public MessageBoxFragment init(String str, String str2, List<AlertScreenButton> list, @NonNull String str3) {
        super.init(str, str2, list, str3);
        return this;
    }

    public MessageBoxFragment init(@NonNull MessageBoxFragmentData messageBoxFragmentData) {
        super.init(messageBoxFragmentData);
        return this;
    }
}
