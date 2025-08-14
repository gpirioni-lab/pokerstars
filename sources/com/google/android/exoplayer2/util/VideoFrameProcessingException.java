package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.C;

@Deprecated
public final class VideoFrameProcessingException extends Exception {
    public final long presentationTimeUs;

    public VideoFrameProcessingException(String str) {
        this(str, (long) C.TIME_UNSET);
    }

    public static VideoFrameProcessingException from(Exception exc) {
        return from(exc, C.TIME_UNSET);
    }

    public VideoFrameProcessingException(String str, long j10) {
        super(str);
        this.presentationTimeUs = j10;
    }

    public static VideoFrameProcessingException from(Exception exc, long j10) {
        if (exc instanceof VideoFrameProcessingException) {
            return (VideoFrameProcessingException) exc;
        }
        return new VideoFrameProcessingException((Throwable) exc, j10);
    }

    public VideoFrameProcessingException(String str, Throwable th2) {
        this(str, th2, C.TIME_UNSET);
    }

    public VideoFrameProcessingException(String str, Throwable th2, long j10) {
        super(str, th2);
        this.presentationTimeUs = j10;
    }

    public VideoFrameProcessingException(Throwable th2) {
        this(th2, (long) C.TIME_UNSET);
    }

    public VideoFrameProcessingException(Throwable th2, long j10) {
        super(th2);
        this.presentationTimeUs = j10;
    }
}
