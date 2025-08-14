package com.google.android.exoplayer2;

import android.os.Bundle;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.offline.StreamKey;

public final /* synthetic */ class f2 implements Bundleable.Creator {
    public final Bundleable fromBundle(Bundle bundle) {
        return StreamKey.fromBundle(bundle);
    }
}
