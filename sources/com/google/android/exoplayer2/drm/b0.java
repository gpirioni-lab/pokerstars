package com.google.android.exoplayer2.drm;

import android.media.MediaDrm;
import android.media.MediaDrm$OnKeyStatusChangeListener;
import com.google.android.exoplayer2.drm.ExoMediaDrm;
import java.util.List;

public final /* synthetic */ class b0 implements MediaDrm$OnKeyStatusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FrameworkMediaDrm f16636a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ExoMediaDrm.OnKeyStatusChangeListener f16637b;

    public /* synthetic */ b0(FrameworkMediaDrm frameworkMediaDrm, ExoMediaDrm.OnKeyStatusChangeListener onKeyStatusChangeListener) {
        this.f16636a = frameworkMediaDrm;
        this.f16637b = onKeyStatusChangeListener;
    }

    public final void onKeyStatusChange(MediaDrm mediaDrm, byte[] bArr, List list, boolean z10) {
        this.f16636a.lambda$setOnKeyStatusChangeListener$2(this.f16637b, mediaDrm, bArr, list, z10);
    }
}
