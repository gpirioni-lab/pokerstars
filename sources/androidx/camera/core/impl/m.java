package androidx.camera.core.impl;

import android.media.CamcorderProfile;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.auto.value.AutoValue;

@RequiresApi
@AutoValue
public abstract class m {

    /* renamed from: a  reason: collision with root package name */
    public static int f2319a = -1;

    @NonNull
    public static m a(@NonNull CamcorderProfile camcorderProfile) {
        return new c(camcorderProfile.duration, camcorderProfile.quality, camcorderProfile.fileFormat, camcorderProfile.videoCodec, camcorderProfile.videoBitRate, camcorderProfile.videoFrameRate, camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight, camcorderProfile.audioCodec, camcorderProfile.audioBitRate, camcorderProfile.audioSampleRate, camcorderProfile.audioChannels);
    }

    public abstract int b();

    public abstract int c();

    public abstract int d();

    @Nullable
    public String e() {
        switch (d()) {
            case 1:
                return MimeTypes.AUDIO_AMR_NB;
            case 2:
                return MimeTypes.AUDIO_AMR_WB;
            case 3:
            case 4:
            case 5:
                return MimeTypes.AUDIO_AAC;
            case 6:
                return MimeTypes.AUDIO_VORBIS;
            case 7:
                return MimeTypes.AUDIO_OPUS;
            default:
                return null;
        }
    }

    public abstract int f();

    public abstract int g();

    public abstract int h();

    public abstract int i();

    public int j() {
        int d10 = d();
        if (d10 == 3) {
            return 2;
        }
        if (d10 == 4) {
            return 5;
        }
        if (d10 != 5) {
            return f2319a;
        }
        return 39;
    }

    public abstract int k();

    public abstract int l();

    @Nullable
    public String m() {
        int l10 = l();
        if (l10 == 1) {
            return MimeTypes.VIDEO_H263;
        }
        if (l10 == 2) {
            return MimeTypes.VIDEO_H264;
        }
        if (l10 == 3) {
            return MimeTypes.VIDEO_MP4V;
        }
        if (l10 == 4) {
            return MimeTypes.VIDEO_VP8;
        }
        if (l10 != 5) {
            return null;
        }
        return MimeTypes.VIDEO_H265;
    }

    public abstract int n();

    public abstract int o();

    public abstract int p();
}
