package androidx.camera.video.internal.encoder;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import i1.b;
import java.util.Objects;

@RequiresApi
public abstract class f1 implements e1 {

    /* renamed from: a  reason: collision with root package name */
    private final MediaCodecInfo f2993a;

    /* renamed from: b  reason: collision with root package name */
    protected final MediaCodecInfo.CodecCapabilities f2994b;

    f1(@NonNull MediaCodecInfo mediaCodecInfo, @NonNull String str) throws j1 {
        this.f2993a = mediaCodecInfo;
        try {
            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(str);
            Objects.requireNonNull(capabilitiesForType);
            MediaCodecInfo.CodecCapabilities codecCapabilities = capabilitiesForType;
            this.f2994b = capabilitiesForType;
        } catch (RuntimeException e10) {
            throw new j1("Unable to get CodecCapabilities for mime: " + str, e10);
        }
    }

    @NonNull
    static MediaCodecInfo g(@NonNull n nVar) throws j1 {
        MediaCodec a10 = new b().a(nVar.a());
        MediaCodecInfo codecInfo = a10.getCodecInfo();
        a10.release();
        return codecInfo;
    }
}
