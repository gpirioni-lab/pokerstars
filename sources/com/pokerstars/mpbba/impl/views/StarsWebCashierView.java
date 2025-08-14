package com.pokerstars.mpbba.impl.views;

import android.content.Context;
import android.util.AttributeSet;
import com.pokerstars.mpbba.api.components.WebComponentsEnums;
import com.pokerstars.mpbba.impl.components.StarsWebCashierWebViewContainer;
import com.pokerstars.mpbba.impl.components.StarsWebViewContainer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public class StarsWebCashierView extends StarsWebViewHolderView {
    private WebComponentsEnums.WebCashierMode mode;
    private String params;

    public StarsWebCashierView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
    }

    public StarsWebCashierView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ StarsWebCashierView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    public static /* synthetic */ void initView$default(StarsWebCashierView starsWebCashierView, WebComponentsEnums.WebCashierMode webCashierMode, boolean z10, boolean z11, String str, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 8) != 0) {
                str = null;
            }
            starsWebCashierView.initView(webCashierMode, z10, z11, str);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initView");
    }

    public boolean canInitWebViewContainer() {
        return this.mode != null;
    }

    /* access modifiers changed from: protected */
    public final WebComponentsEnums.WebCashierMode getMode() {
        return this.mode;
    }

    /* access modifiers changed from: protected */
    public final String getParams() {
        return this.params;
    }

    public final void initView(@NotNull WebComponentsEnums.WebCashierMode webCashierMode, String str) {
        this.mode = webCashierMode;
        this.params = str;
        initWebViewContainer();
    }

    /* access modifiers changed from: protected */
    public final void setMode(WebComponentsEnums.WebCashierMode webCashierMode) {
        this.mode = webCashierMode;
    }

    /* access modifiers changed from: protected */
    public final void setParams(String str) {
        this.params = str;
    }

    public StarsWebCashierView(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    @NotNull
    public StarsWebViewContainer getWebViewContainer() {
        WebComponentsEnums.WebCashierMode webCashierMode = this.mode;
        if (webCashierMode == null || webCashierMode.getSwResolverTag() == null) {
            return new StarsWebViewContainer();
        }
        return StarsWebCashierWebViewContainer.getCashierWebViewContainer(webCashierMode, this.params);
    }

    public final void initView(@NotNull WebComponentsEnums.WebCashierMode webCashierMode, boolean z10, boolean z11, String str) {
        initView(webCashierMode, StarsWebCashierWebViewContainer.buildWebCashierParams(z10, z11, str));
    }
}
