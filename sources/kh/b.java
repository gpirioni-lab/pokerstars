package kh;

import androidx.camera.view.PreviewView;
import androidx.lifecycle.e0;
import com.sumsub.sns.core.domain.camera.CameraX;

public final /* synthetic */ class b implements e0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CameraX f39052a;

    public /* synthetic */ b(CameraX cameraX) {
        this.f39052a = cameraX;
    }

    public final void onChanged(Object obj) {
        CameraX.a(this.f39052a, (PreviewView.h) obj);
    }
}
