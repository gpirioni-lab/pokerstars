package com.pokerstars.mpbba.api;

import android.content.Context;
import com.pokerstars.mpbba.api.StyleManager;
import com.pokerstars.mpbba.impl.StyleManagerImpl;

public final /* synthetic */ class j implements StyleManagerImpl.StyleManagerRunnableInterface {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ StyleManager.Style f31968a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f31969b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f31970c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Context f31971d;

    public /* synthetic */ j(StyleManager.Style style, String str, Object obj, Context context) {
        this.f31968a = style;
        this.f31969b = str;
        this.f31970c = obj;
        this.f31971d = context;
    }

    public final void run(StyleManagerImpl styleManagerImpl) {
        styleManagerImpl.applyStyle(this.f31968a, this.f31969b, this.f31970c, this.f31971d);
    }
}
