package io.agora.rtc.internal;

interface AudioRoutingListener {
    void onAudioBtProfileChanged(int i10);

    void onAudioRoutingChanged(int i10);

    void onAudioRoutingDestroyed();

    void onAudioRoutingError(int i10);
}
