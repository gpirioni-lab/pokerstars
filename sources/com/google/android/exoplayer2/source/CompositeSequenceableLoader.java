package com.google.android.exoplayer2.source;

@Deprecated
public class CompositeSequenceableLoader implements SequenceableLoader {
    protected final SequenceableLoader[] loaders;

    public CompositeSequenceableLoader(SequenceableLoader[] sequenceableLoaderArr) {
        this.loaders = sequenceableLoaderArr;
    }

    public boolean continueLoading(long j10) {
        boolean z10;
        long j11 = j10;
        boolean z11 = false;
        while (true) {
            long nextLoadPositionUs = getNextLoadPositionUs();
            if (nextLoadPositionUs != Long.MIN_VALUE) {
                boolean z12 = false;
                for (SequenceableLoader sequenceableLoader : this.loaders) {
                    long nextLoadPositionUs2 = sequenceableLoader.getNextLoadPositionUs();
                    if (nextLoadPositionUs2 == Long.MIN_VALUE || nextLoadPositionUs2 > j11) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    if (nextLoadPositionUs2 == nextLoadPositionUs || z10) {
                        z12 |= sequenceableLoader.continueLoading(j11);
                    }
                }
                z11 |= z12;
                if (!z12) {
                    break;
                }
            } else {
                break;
            }
        }
        return z11;
    }

    public final long getBufferedPositionUs() {
        long j10 = Long.MAX_VALUE;
        for (SequenceableLoader bufferedPositionUs : this.loaders) {
            long bufferedPositionUs2 = bufferedPositionUs.getBufferedPositionUs();
            if (bufferedPositionUs2 != Long.MIN_VALUE) {
                j10 = Math.min(j10, bufferedPositionUs2);
            }
        }
        if (j10 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j10;
    }

    public final long getNextLoadPositionUs() {
        long j10 = Long.MAX_VALUE;
        for (SequenceableLoader nextLoadPositionUs : this.loaders) {
            long nextLoadPositionUs2 = nextLoadPositionUs.getNextLoadPositionUs();
            if (nextLoadPositionUs2 != Long.MIN_VALUE) {
                j10 = Math.min(j10, nextLoadPositionUs2);
            }
        }
        if (j10 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j10;
    }

    public boolean isLoading() {
        for (SequenceableLoader isLoading : this.loaders) {
            if (isLoading.isLoading()) {
                return true;
            }
        }
        return false;
    }

    public final void reevaluateBuffer(long j10) {
        for (SequenceableLoader reevaluateBuffer : this.loaders) {
            reevaluateBuffer.reevaluateBuffer(j10);
        }
    }
}
