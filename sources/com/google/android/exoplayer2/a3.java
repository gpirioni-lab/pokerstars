package com.google.android.exoplayer2;

import android.os.Bundle;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.Player;

public final /* synthetic */ class a3 implements Bundleable.Creator {
    public final Bundleable fromBundle(Bundle bundle) {
        return Player.Commands.fromBundle(bundle);
    }
}
