package com.pokerstars.mpbba.impl.components;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.Window;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.StyleManager;
import com.pokerstars.mpbba.impl.PlatformApplicationImpl;
import com.pokerstars.mpbba.impl.StyleManagerImpl;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpbba.impl.views.BaseWebViewHolderView;

public class SimpleHtmlWebViewHolderView extends BaseWebViewHolderView {
    public SimpleHtmlWebViewHolderView(@NonNull Context context) {
        super(context);
    }

    private String getStylePathPath(String str) {
        return StyleManagerImpl.buildPath(new String[]{str, StyleConstants.StyleNames.DIALOG});
    }

    public void close() {
        PlatformApplicationImpl.navigator().dismiss(getFragment(), Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
    }

    @Nullable
    public Context getVisualInterfaceContext() {
        return getContext();
    }

    @NonNull
    public BaseWebViewContainer getWebViewContainer() {
        return new SimpleHtmlWebViewContainer();
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        String styleName;
        WebView webView;
        super.onAttachedToWindow();
        if (this.webViewContainer != null && (styleName = getStyleName()) != null && (webView = this.webViewContainer.getWebView()) != null) {
            StyleManager.applyStyle((StyleManager.Style) null, getStylePathPath(styleName), webView, (Context) null);
        }
    }

    public void setHtmlText(String str) {
        ((SimpleHtmlWebViewContainer) this.webViewContainer).setHtmlText(str);
    }

    public void setWindowWidth(Window window) {
        String styleName = getStyleName();
        if (window != null && styleName != null) {
            String stylePathPath = getStylePathPath(styleName);
            Context context = getContext();
            if (context instanceof Activity) {
                StyleManager.applyStyle((StyleManager.Style) null, stylePathPath, window, context);
            }
        }
    }

    public SimpleHtmlWebViewHolderView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SimpleHtmlWebViewHolderView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
