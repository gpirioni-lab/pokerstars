package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.AudioCapabilitiesReceiver;

public final /* synthetic */ class c0 implements AudioCapabilitiesReceiver.Listener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DefaultAudioSink f16593a;

    public /* synthetic */ c0(DefaultAudioSink defaultAudioSink) {
        this.f16593a = defaultAudioSink;
    }

    public final void onAudioCapabilitiesChanged(AudioCapabilities audioCapabilities) {
        this.f16593a.onAudioCapabilitiesChanged(audioCapabilities);
    }
}
