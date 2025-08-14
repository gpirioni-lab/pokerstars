package e1;

import android.content.Context;
import android.media.AudioRecord$Builder;
import android.media.MediaCodecInfo;
import android.util.Range;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

@RequiresApi
public final class n {
    @NonNull
    public static Range<Integer>[] a(@NonNull MediaCodecInfo.AudioCapabilities audioCapabilities) {
        return audioCapabilities.getInputChannelCountRanges();
    }

    public static int b(@NonNull MediaCodecInfo.AudioCapabilities audioCapabilities) {
        return audioCapabilities.getMinInputChannelCount();
    }

    public static void c(@NonNull AudioRecord$Builder audioRecord$Builder, @NonNull Context context) {
        AudioRecord$Builder unused = audioRecord$Builder.setContext(context);
    }
}
