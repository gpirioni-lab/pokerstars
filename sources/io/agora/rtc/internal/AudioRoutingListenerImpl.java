package io.agora.rtc.internal;

class AudioRoutingListenerImpl implements AudioRoutingListener {
    private long mAudioRoutingNativeHandle;

    AudioRoutingListenerImpl(long j10) {
        this.mAudioRoutingNativeHandle = j10;
    }

    /* access modifiers changed from: package-private */
    public native void nativeAudioBtProfileChanged(long j10, int i10);

    /* access modifiers changed from: package-private */
    public native void nativeAudioRoutingChanged(long j10, int i10);

    /* access modifiers changed from: package-private */
    public native void nativeAudioRoutingError(long j10, int i10);

    public void onAudioBtProfileChanged(int i10) {
        synchronized (this) {
            nativeAudioBtProfileChanged(this.mAudioRoutingNativeHandle, i10);
        }
    }

    public void onAudioRoutingChanged(int i10) {
        synchronized (this) {
            nativeAudioRoutingChanged(this.mAudioRoutingNativeHandle, i10);
        }
    }

    public void onAudioRoutingDestroyed() {
        synchronized (this) {
            this.mAudioRoutingNativeHandle = 0;
        }
    }

    public void onAudioRoutingError(int i10) {
        synchronized (this) {
            nativeAudioRoutingError(this.mAudioRoutingNativeHandle, i10);
        }
    }
}
