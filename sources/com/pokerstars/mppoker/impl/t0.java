package com.pokerstars.mppoker.impl;

import android.view.View;
import android.webkit.WebView;
import com.pokerstars.mppoker.impl.GameViewHolder;

public final /* synthetic */ class t0 implements GameViewHolder.VoidViewRunnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ GameViewHolder.HandHistoryWebViewClient f32157a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WebView f32158b;

    public /* synthetic */ t0(GameViewHolder.HandHistoryWebViewClient handHistoryWebViewClient, WebView webView) {
        this.f32157a = handHistoryWebViewClient;
        this.f32158b = webView;
    }

    public final void run(View view) {
        this.f32157a.lambda$onRenderProcessGone$0(this.f32158b, view);
    }
}
