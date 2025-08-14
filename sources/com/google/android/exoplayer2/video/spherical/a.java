package com.google.android.exoplayer2.video.spherical;

import android.graphics.SurfaceTexture;

public final /* synthetic */ class a implements SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SceneRenderer f17086a;

    public /* synthetic */ a(SceneRenderer sceneRenderer) {
        this.f17086a = sceneRenderer;
    }

    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f17086a.lambda$init$0(surfaceTexture);
    }
}
