package com.pokerstars.mpbba.api;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mpbba.api.utils.Finishable;
import com.pokerstars.mpbba.impl.components.MessageBoxFragmentImpl;
import com.pokerstars.mpbba.mpbbaConstants;
import java.util.ArrayList;
import java.util.List;

public class MessageBoxFragmentData {
    private boolean autoDismissOnHrefClick = false;
    private boolean autoDismissOnLogout = true;
    @Nullable
    private List<MessageBoxFragment.AlertScreenButton> buttons;
    @NonNull
    private MessageBoxFragment.MessageBoxHtmlCompatCustomURLSpanFactory customURLSpanFactory = MessageBoxFragment.DEFAULT_MESSAGE_BOX_SPAN_FACTORY;
    private int gravity = 17;
    @Nullable
    private Boolean isCancelable = null;
    private boolean logoutOccurred = false;
    @NonNull
    private String message = "";
    private boolean plainMessage = false;
    @NonNull
    private String screenName = mpbbaConstants.PYRScreenId_Unknown;
    private Class<? extends Finishable> stateClassToFinishOnDismiss = null;
    private boolean styleHyperLinkColor = true;
    @Nullable
    private String title = null;
    private boolean useWebView = true;
    private boolean withPadding = true;

    public MessageBoxFragmentData addCloseButton() {
        if (this.buttons == null) {
            this.buttons = new ArrayList();
        }
        this.buttons.add(MessageBoxFragmentImpl.CLOSE_ALERT_SCREEN_BUTTON);
        return this;
    }

    @Nullable
    public List<MessageBoxFragment.AlertScreenButton> getButtons() {
        return this.buttons;
    }

    @NonNull
    public MessageBoxFragment.MessageBoxHtmlCompatCustomURLSpanFactory getCustomURLSpanFactory() {
        return this.customURLSpanFactory;
    }

    public int getGravity() {
        return this.gravity;
    }

    @NonNull
    public String getMessage() {
        return this.message;
    }

    public String getScreenName() {
        return this.screenName;
    }

    public Class<? extends Finishable> getStateClassToFinishOnDismiss() {
        return this.stateClassToFinishOnDismiss;
    }

    @Nullable
    public String getTitle() {
        return this.title;
    }

    public boolean hasPadding() {
        return this.withPadding;
    }

    public boolean isAutoDismissOnHrefClick() {
        return this.autoDismissOnHrefClick;
    }

    public boolean isAutoDismissOnLogout() {
        return this.autoDismissOnLogout;
    }

    @Nullable
    public Boolean isCancelable() {
        return this.isCancelable;
    }

    public boolean isLogoutOccurred() {
        return this.logoutOccurred;
    }

    public boolean isPlainMessage() {
        return this.plainMessage;
    }

    public boolean isStyleHyperLinkColor() {
        return this.styleHyperLinkColor;
    }

    public boolean isUseWebView() {
        return this.useWebView;
    }

    public MessageBoxFragmentData setAutoDismissOnHrefClick(boolean z10) {
        this.autoDismissOnHrefClick = z10;
        return this;
    }

    @NonNull
    public MessageBoxFragmentData setAutoDismissOnLogout(boolean z10) {
        this.autoDismissOnLogout = z10;
        return this;
    }

    public MessageBoxFragmentData setButton(@Nullable MessageBoxFragment.AlertScreenButton alertScreenButton) {
        if (alertScreenButton == null) {
            this.buttons = null;
        } else {
            ArrayList arrayList = new ArrayList();
            this.buttons = arrayList;
            arrayList.add(alertScreenButton);
        }
        return this;
    }

    @NonNull
    public MessageBoxFragmentData setButtons(List<MessageBoxFragment.AlertScreenButton> list) {
        this.buttons = list;
        return this;
    }

    @NonNull
    public MessageBoxFragmentData setCancelable(boolean z10) {
        this.isCancelable = Boolean.valueOf(z10);
        return this;
    }

    @NonNull
    public MessageBoxFragmentData setCustomURLSpanFactory(@NonNull MessageBoxFragment.MessageBoxHtmlCompatCustomURLSpanFactory messageBoxHtmlCompatCustomURLSpanFactory) {
        this.customURLSpanFactory = messageBoxHtmlCompatCustomURLSpanFactory;
        return this;
    }

    public void setGravity(int i10) {
        this.gravity = i10;
    }

    public void setLogoutOccurred(boolean z10) {
        this.logoutOccurred = z10;
    }

    @NonNull
    public MessageBoxFragmentData setMessage(@Nullable String str) {
        this.message = str == null ? "" : str.replace("\n", "<br/>");
        return this;
    }

    public MessageBoxFragmentData setPlainMessage(boolean z10) {
        this.plainMessage = z10;
        return this;
    }

    public MessageBoxFragmentData setScreenName(@NonNull String str) {
        this.screenName = str;
        return this;
    }

    public void setStateClassToFinishOnDismiss(Class<? extends Finishable> cls) {
        this.stateClassToFinishOnDismiss = cls;
    }

    public MessageBoxFragmentData setStyleHyperLinkColor(boolean z10) {
        this.styleHyperLinkColor = z10;
        return this;
    }

    @NonNull
    public MessageBoxFragmentData setTitle(String str) {
        this.title = str;
        return this;
    }

    @NonNull
    public MessageBoxFragmentData setUseWebView(boolean z10) {
        this.useWebView = z10;
        return this;
    }

    @NonNull
    public MessageBoxFragmentData setWithPadding(boolean z10) {
        this.withPadding = z10;
        return this;
    }
}
