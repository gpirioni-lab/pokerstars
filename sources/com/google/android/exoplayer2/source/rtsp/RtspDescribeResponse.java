package com.google.android.exoplayer2.source.rtsp;

@Deprecated
final class RtspDescribeResponse {
    public final RtspHeaders headers;
    public final SessionDescription sessionDescription;
    public final int status;

    public RtspDescribeResponse(RtspHeaders rtspHeaders, int i10, SessionDescription sessionDescription2) {
        this.headers = rtspHeaders;
        this.status = i10;
        this.sessionDescription = sessionDescription2;
    }
}
