package androidx.camera.video.internal.encoder;

import android.media.MediaCodecInfo;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.Objects;

@RequiresApi
public class b extends f1 {

    /* renamed from: c  reason: collision with root package name */
    private final MediaCodecInfo.AudioCapabilities f2893c;

    b(@NonNull MediaCodecInfo mediaCodecInfo, @NonNull String str) throws j1 {
        super(mediaCodecInfo, str);
        MediaCodecInfo.AudioCapabilities audioCapabilities = this.f2994b.getAudioCapabilities();
        Objects.requireNonNull(audioCapabilities);
        MediaCodecInfo.AudioCapabilities audioCapabilities2 = audioCapabilities;
        this.f2893c = audioCapabilities;
    }
}
