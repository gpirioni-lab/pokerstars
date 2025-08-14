package com.google.android.exoplayer2.util;

import android.view.SurfaceView;
import androidx.annotation.Nullable;

@Deprecated
public interface DebugViewProvider {
    public static final DebugViewProvider NONE = new c();

    @Nullable
    SurfaceView getDebugPreviewSurfaceView(int i10, int i11);
}
