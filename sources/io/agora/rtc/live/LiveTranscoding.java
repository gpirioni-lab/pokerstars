package io.agora.rtc.live;

import com.google.android.exoplayer2.audio.OpusUtil;
import io.agora.rtc.video.AgoraImage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class LiveTranscoding {
    public static final String LBHQ = "lbhq";
    public static final String VEO = "veo";
    private Map<String, Boolean> advancedFeatures = new HashMap();
    public int audioBitrate = 48;
    public int audioChannels = 1;
    public AudioCodecProfileType audioCodecProfile = AudioCodecProfileType.LC_AAC;
    public AudioSampleRateType audioSampleRate = AudioSampleRateType.TYPE_44100;
    @Deprecated
    public int backgroundColor = -16777216;
    public AgoraImage backgroundImage = new AgoraImage();
    public int height = 640;
    @Deprecated
    public boolean lowLatency = false;
    @Deprecated
    public String metadata = null;
    private Map<Integer, TranscodingUser> transcodingUsers = new HashMap();
    public String userConfigExtraInfo = null;
    @Deprecated
    public int userCount;
    public int videoBitrate = 400;
    public VideoCodecProfileType videoCodecProfile = VideoCodecProfileType.HIGH;
    public VideoCodecType videoCodecType = VideoCodecType.H264;
    public int videoFramerate = 15;
    public int videoGop = 30;
    public AgoraImage watermark = new AgoraImage();
    public int width = 360;

    public enum AudioCodecProfileType {
        LC_AAC(0),
        HE_AAC(1);
        
        private int value;

        private AudioCodecProfileType(int i10) {
            this.value = i10;
        }

        public static int getValue(AudioCodecProfileType audioCodecProfileType) {
            return audioCodecProfileType.value;
        }
    }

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

    public static class TranscodingUser {
        public float alpha = 1.0f;
        public int audioChannel;
        public int height;
        public int uid;
        public int width;

        /* renamed from: x  reason: collision with root package name */
        public int f38862x;

        /* renamed from: y  reason: collision with root package name */
        public int f38863y;
        public int zOrder;
    }

    public enum VideoCodecProfileType {
        BASELINE(66),
        MAIN(77),
        HIGH(100);
        
        private int value;

        private VideoCodecProfileType(int i10) {
            this.value = i10;
        }

        public static int getValue(VideoCodecProfileType videoCodecProfileType) {
            return videoCodecProfileType.value;
        }
    }

    public enum VideoCodecType {
        H264(1),
        H265(2);
        
        private int value;

        private VideoCodecType(int i10) {
            this.value = i10;
        }

        public static int getValue(VideoCodecType videoCodecType) {
            return videoCodecType.value;
        }
    }

    public int addUser(TranscodingUser transcodingUser) {
        int i10;
        if (transcodingUser == null || (i10 = transcodingUser.uid) == 0) {
            return -2;
        }
        this.transcodingUsers.put(Integer.valueOf(i10), transcodingUser);
        this.userCount = this.transcodingUsers.size();
        return 0;
    }

    public Map<String, Boolean> getAdvancedFeatures() {
        return this.advancedFeatures;
    }

    public int getBackgroundColor() {
        return this.backgroundColor;
    }

    @Deprecated
    public int getBlue() {
        return this.backgroundColor & 255;
    }

    @Deprecated
    public int getGreen() {
        return (this.backgroundColor >> 8) & 255;
    }

    @Deprecated
    public int getRed() {
        return (this.backgroundColor >> 16) & 255;
    }

    public int getUserCount() {
        return this.transcodingUsers.size();
    }

    public final ArrayList<TranscodingUser> getUsers() {
        return new ArrayList<>(this.transcodingUsers.values());
    }

    public int removeUser(int i10) {
        if (!this.transcodingUsers.containsKey(Integer.valueOf(i10))) {
            return -2;
        }
        this.transcodingUsers.remove(Integer.valueOf(i10));
        this.userCount = this.transcodingUsers.size();
        return 0;
    }

    public void setAdvancedFeatures(String str, Boolean bool) {
        this.advancedFeatures.put(str, bool);
    }

    public void setBackgroundColor(int i10) {
        this.backgroundColor = i10;
    }

    @Deprecated
    public void setBlue(int i10) {
        int i11 = i10 << 0;
        this.backgroundColor = i11 | (getRed() << 16) | (getGreen() << 8);
    }

    @Deprecated
    public void setGreen(int i10) {
        int i11 = i10 << 8;
        this.backgroundColor = i11 | (getRed() << 16) | (getBlue() << 0);
    }

    @Deprecated
    public void setRed(int i10) {
        this.backgroundColor = (i10 << 16) | (getGreen() << 8) | (getBlue() << 0);
    }

    public void setUsers(ArrayList<TranscodingUser> arrayList) {
        this.transcodingUsers.clear();
        if (arrayList != null) {
            Iterator<TranscodingUser> it = arrayList.iterator();
            while (it.hasNext()) {
                TranscodingUser next = it.next();
                this.transcodingUsers.put(Integer.valueOf(next.uid), next);
            }
        }
        this.userCount = this.transcodingUsers.size();
    }

    public void setBackgroundColor(int i10, int i11, int i12) {
        this.backgroundColor = (i10 << 16) | (i11 << 8) | (i12 << 0);
    }

    public void setUsers(Map<Integer, TranscodingUser> map) {
        this.transcodingUsers.clear();
        if (map != null) {
            this.transcodingUsers.putAll(map);
        }
        this.userCount = this.transcodingUsers.size();
    }
}
