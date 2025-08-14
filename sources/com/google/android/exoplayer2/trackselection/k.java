package com.google.android.exoplayer2.trackselection;

import android.os.Bundle;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;

public final /* synthetic */ class k implements Bundleable.Creator {
    public final Bundleable fromBundle(Bundle bundle) {
        return new DefaultTrackSelector.Parameters.Builder(bundle).build();
    }
}
