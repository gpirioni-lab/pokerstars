package com.google.android.exoplayer2.video.spherical;

import android.graphics.SurfaceTexture;

public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SphericalGLSurfaceView f17087a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SurfaceTexture f17088b;

    public /* synthetic */ b(SphericalGLSurfaceView sphericalGLSurfaceView, SurfaceTexture surfaceTexture) {
        this.f17087a = sphericalGLSurfaceView;
        this.f17088b = surfaceTexture;
    }

    public final void run() {
        this.f17087a.lambda$onSurfaceTextureAvailable$1(this.f17088b);
    }
}
