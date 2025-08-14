package com.pokerstars.mpbba.impl.views;

import android.content.Context;
import android.util.AttributeSet;
import com.pokerstars.mpbba.impl.components.BaseWebViewContainer;
import com.pokerstars.mpbba.impl.components.StarsWebViewContainer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public class StarsWebViewHolderView extends BaseWebViewHolderView {
    private boolean authenticated;
    private String name;
    private String url;
    private String webTag;

    public StarsWebViewHolderView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
    }

    public StarsWebViewHolderView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ StarsWebViewHolderView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* access modifiers changed from: protected */
    public final boolean getAuthenticated() {
        return this.authenticated;
    }

    public final boolean getDepositBonusVisibility() {
        BaseWebViewContainer baseWebViewContainer = this.webViewContainer;
        if (baseWebViewContainer != null) {
            return baseWebViewContainer.getDepositBonusVisibility();
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public final String getName() {
        return this.name;
    }

    /* access modifiers changed from: protected */
    public final String getUrl() {
        return this.url;
    }

    public Context getVisualInterfaceContext() {
        return getContext();
    }

    /* access modifiers changed from: protected */
    public final String getWebTag() {
        return this.webTag;
    }

    public final String getWebTitle() {
        BaseWebViewContainer baseWebViewContainer = this.webViewContainer;
        if (baseWebViewContainer != null) {
            return baseWebViewContainer.getWebViewTitle();
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public final void initContainer(@NotNull StarsWebViewContainer starsWebViewContainer) {
        starsWebViewContainer.setWebTag(this.webTag);
        starsWebViewContainer.setUrl(this.url);
        if (this.authenticated) {
            starsWebViewContainer.setAuthenticatedContainer();
        }
    }

    /* access modifiers changed from: protected */
    public final void initImpl(String str, String str2, String str3, boolean z10) {
        this.webTag = str;
        this.url = str2;
        this.name = str3;
        this.authenticated = z10;
    }

    @NotNull
    public final StarsWebViewHolderView initUrl(@NotNull String str, @NotNull String str2) {
        initImpl((String) null, str, str2, false);
        return this;
    }

    @NotNull
    public final StarsWebViewHolderView initWebTag(@NotNull String str, @NotNull String str2) {
        initImpl(str, (String) null, str2, false);
        return this;
    }

    /* access modifiers changed from: protected */
    public final void setAuthenticated(boolean z10) {
        this.authenticated = z10;
    }

    /* access modifiers changed from: protected */
    public final void setName(String str) {
        this.name = str;
    }

    /* access modifiers changed from: protected */
    public final void setUrl(String str) {
        this.url = str;
    }

    /* access modifiers changed from: protected */
    public final void setWebTag(String str) {
        this.webTag = str;
    }

    public StarsWebViewHolderView(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    @NotNull
    public StarsWebViewContainer getWebViewContainer() {
        StarsWebViewContainer starsWebViewContainer = new StarsWebViewContainer();
        initContainer(starsWebViewContainer);
        return starsWebViewContainer;
    }

    @NotNull
    public final StarsWebViewHolderView initWebTag(@NotNull String str, @NotNull String str2, boolean z10) {
        initImpl(str, (String) null, str2, z10);
        return this;
    }
}
