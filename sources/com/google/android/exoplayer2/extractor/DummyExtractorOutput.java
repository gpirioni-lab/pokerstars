package com.google.android.exoplayer2.extractor;

@Deprecated
public final class DummyExtractorOutput implements ExtractorOutput {
    public void endTracks() {
    }

    public void seekMap(SeekMap seekMap) {
    }

    public TrackOutput track(int i10, int i11) {
        return new DummyTrackOutput();
    }
}
