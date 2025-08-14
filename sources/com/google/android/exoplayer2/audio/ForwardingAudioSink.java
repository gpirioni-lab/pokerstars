package com.google.android.exoplayer2.audio;

import android.media.AudioDeviceInfo;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.audio.AudioSink;
import java.nio.ByteBuffer;

@Deprecated
public class ForwardingAudioSink implements AudioSink {
    private final AudioSink sink;

    public ForwardingAudioSink(AudioSink audioSink) {
        this.sink = audioSink;
    }

    public void configure(Format format, int i10, @Nullable int[] iArr) throws AudioSink.ConfigurationException {
        this.sink.configure(format, i10, iArr);
    }

    public void disableTunneling() {
        this.sink.disableTunneling();
    }

    public void enableTunnelingV21() {
        this.sink.enableTunnelingV21();
    }

    public void experimentalFlushWithoutAudioTrackRelease() {
        this.sink.experimentalFlushWithoutAudioTrackRelease();
    }

    public void flush() {
        this.sink.flush();
    }

    @Nullable
    public AudioAttributes getAudioAttributes() {
        return this.sink.getAudioAttributes();
    }

    public long getCurrentPositionUs(boolean z10) {
        return this.sink.getCurrentPositionUs(z10);
    }

    public int getFormatSupport(Format format) {
        return this.sink.getFormatSupport(format);
    }

    public PlaybackParameters getPlaybackParameters() {
        return this.sink.getPlaybackParameters();
    }

    public boolean getSkipSilenceEnabled() {
        return this.sink.getSkipSilenceEnabled();
    }

    public boolean handleBuffer(ByteBuffer byteBuffer, long j10, int i10) throws AudioSink.InitializationException, AudioSink.WriteException {
        return this.sink.handleBuffer(byteBuffer, j10, i10);
    }

    public void handleDiscontinuity() {
        this.sink.handleDiscontinuity();
    }

    public boolean hasPendingData() {
        return this.sink.hasPendingData();
    }

    public boolean isEnded() {
        return this.sink.isEnded();
    }

    public void pause() {
        this.sink.pause();
    }

    public void play() {
        this.sink.play();
    }

    public void playToEndOfStream() throws AudioSink.WriteException {
        this.sink.playToEndOfStream();
    }

    public /* synthetic */ void release() {
        r.a(this);
    }

    public void reset() {
        this.sink.reset();
    }

    public void setAudioAttributes(AudioAttributes audioAttributes) {
        this.sink.setAudioAttributes(audioAttributes);
    }

    public void setAudioSessionId(int i10) {
        this.sink.setAudioSessionId(i10);
    }

    public void setAuxEffectInfo(AuxEffectInfo auxEffectInfo) {
        this.sink.setAuxEffectInfo(auxEffectInfo);
    }

    public void setListener(AudioSink.Listener listener) {
        this.sink.setListener(listener);
    }

    public void setOutputStreamOffsetUs(long j10) {
        this.sink.setOutputStreamOffsetUs(j10);
    }

    public void setPlaybackParameters(PlaybackParameters playbackParameters) {
        this.sink.setPlaybackParameters(playbackParameters);
    }

    public void setPlayerId(@Nullable PlayerId playerId) {
        this.sink.setPlayerId(playerId);
    }

    @RequiresApi
    public void setPreferredDevice(@Nullable AudioDeviceInfo audioDeviceInfo) {
        this.sink.setPreferredDevice(audioDeviceInfo);
    }

    public void setSkipSilenceEnabled(boolean z10) {
        this.sink.setSkipSilenceEnabled(z10);
    }

    public void setVolume(float f10) {
        this.sink.setVolume(f10);
    }

    public boolean supportsFormat(Format format) {
        return this.sink.supportsFormat(format);
    }
}
