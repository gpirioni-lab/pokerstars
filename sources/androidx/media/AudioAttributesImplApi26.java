package androidx.media;

import android.media.AudioAttributes;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.media.AudioAttributesImplApi21;

@RequiresApi
public class AudioAttributesImplApi26 extends AudioAttributesImplApi21 {

    @RequiresApi
    static class a extends AudioAttributesImplApi21.a {
        a() {
        }

        @NonNull
        public AudioAttributesImpl build() {
            return new AudioAttributesImplApi26(this.f6067a.build());
        }
    }

    public AudioAttributesImplApi26() {
    }

    AudioAttributesImplApi26(AudioAttributes audioAttributes) {
        super(audioAttributes, -1);
    }
}
