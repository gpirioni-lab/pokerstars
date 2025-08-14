package androidx.camera.view;

import android.graphics.SurfaceTexture;
import androidx.camera.view.PreviewView;

public final /* synthetic */ class y implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PreviewView.e f3157a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SurfaceTexture f3158b;

    public /* synthetic */ y(PreviewView.e eVar, SurfaceTexture surfaceTexture) {
        this.f3157a = eVar;
        this.f3158b = surfaceTexture;
    }

    public final void run() {
        this.f3157a.a(this.f3158b.getTimestamp());
    }
}
