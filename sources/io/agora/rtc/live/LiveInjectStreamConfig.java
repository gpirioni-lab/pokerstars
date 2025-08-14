package io.agora.rtc.live;

import com.google.android.exoplayer2.audio.OpusUtil;

public class LiveInjectStreamConfig {
    public int audioBitrate = 48;
    public int audioChannels = 1;
    public AudioSampleRateType audioSampleRate = AudioSampleRateType.TYPE_44100;
    public int height = 0;
    public int videoBitrate = 400;
    public int videoFramerate = 15;
    public int videoGop = 30;
    public int width = 0;

    public enum AudioSampleRateType {
        TYPE_32000(32000),
        TYPE_44100(44100),
        TYPE_48000(OpusUtil.SAMPLE_RATE);
        
        private int value;

        private AudioSampleRateType(int i10) {
            this.value = i10;
        }

        public static int getValue(AudioSampleRateType audioSampleRateType) {
            return audioSampleRateType.value;
        }
    }
}
