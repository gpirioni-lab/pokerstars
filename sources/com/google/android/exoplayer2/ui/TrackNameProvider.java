package com.google.android.exoplayer2.ui;

import com.google.android.exoplayer2.Format;

@Deprecated
public interface TrackNameProvider {
    String getTrackName(Format format);
}
