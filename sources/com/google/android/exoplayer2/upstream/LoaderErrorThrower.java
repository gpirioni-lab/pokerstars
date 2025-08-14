package com.google.android.exoplayer2.upstream;

import java.io.IOException;

@Deprecated
public interface LoaderErrorThrower {

    public static final class Placeholder implements LoaderErrorThrower {
        public void maybeThrowError() {
        }

        public void maybeThrowError(int i10) {
        }
    }

    void maybeThrowError() throws IOException;

    void maybeThrowError(int i10) throws IOException;
}
