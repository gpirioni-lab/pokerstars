package com.pokerstars.mpcocos;

import android.graphics.Bitmap;
import com.pokerstars.mpcocos.CocosDirector;

public final /* synthetic */ class g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Bitmap f32080a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CocosDirector.CocosScreenShotListener f32081b;

    public /* synthetic */ g(Bitmap bitmap, CocosDirector.CocosScreenShotListener cocosScreenShotListener) {
        this.f32080a = bitmap;
        this.f32081b = cocosScreenShotListener;
    }

    public final void run() {
        CocosDirector.lambda$getGameScreenShot$2(this.f32080a, this.f32081b);
    }
}
