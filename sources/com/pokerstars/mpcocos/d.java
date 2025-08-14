package com.pokerstars.mpcocos;

import com.pokerstars.mpcocos.CocosDirector;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.opengles.GL10;

public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CocosDirector.CocosView f32076a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CocosDirector.CocosScreenShotListener f32077b;

    public /* synthetic */ d(CocosDirector.CocosView cocosView, CocosDirector.CocosScreenShotListener cocosScreenShotListener) {
        this.f32076a = cocosView;
        this.f32077b = cocosScreenShotListener;
    }

    public final void run() {
        CocosDirector.getHandler().post(new g(CocosDirector.createBitmapFromGLSurface(this.f32076a.getWidth(), this.f32076a.getHeight(), (GL10) ((EGL10) EGLContext.getEGL()).eglGetCurrentContext().getGL()), this.f32077b));
    }
}
