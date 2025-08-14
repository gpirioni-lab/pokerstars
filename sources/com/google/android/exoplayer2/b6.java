package com.google.android.exoplayer2;

import android.os.Bundle;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.Timeline;

public final /* synthetic */ class b6 implements Bundleable.Creator {
    public final Bundleable fromBundle(Bundle bundle) {
        return Timeline.Window.fromBundle(bundle);
    }
}
