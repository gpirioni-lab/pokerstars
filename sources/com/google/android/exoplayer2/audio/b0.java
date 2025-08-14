package com.google.android.exoplayer2.audio;

import android.media.AudioTrack;
import com.google.android.exoplayer2.util.ConditionVariable;

public final /* synthetic */ class b0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AudioTrack f16591a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ConditionVariable f16592b;

    public /* synthetic */ b0(AudioTrack audioTrack, ConditionVariable conditionVariable) {
        this.f16591a = audioTrack;
        this.f16592b = conditionVariable;
    }

    public final void run() {
        DefaultAudioSink.lambda$releaseAudioTrackAsync$0(this.f16591a, this.f16592b);
    }
}
