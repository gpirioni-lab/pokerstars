package io.agora.rtc.audio;

interface IHardwareEarback {
    void destroy();

    int enableEarbackFeature(boolean z10);

    void initialize();

    boolean isHardwareEarbackSupported();

    int setHardwareEarbackVolume(int i10);
}
