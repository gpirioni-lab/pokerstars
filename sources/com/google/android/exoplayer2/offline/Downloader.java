package com.google.android.exoplayer2.offline;

import androidx.annotation.Nullable;
import java.io.IOException;

@Deprecated
public interface Downloader {

    public interface ProgressListener {
        void onProgress(long j10, long j11, float f10);
    }

    void cancel();

    void download(@Nullable ProgressListener progressListener) throws IOException, InterruptedException;

    void remove();
}
