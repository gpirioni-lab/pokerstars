package androidx.media;

import android.media.AudioAttributes;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.media.AudioAttributesImpl;

@RequiresApi
public class AudioAttributesImplApi21 implements AudioAttributesImpl {

    /* renamed from: a  reason: collision with root package name */
    public AudioAttributes f6065a;

    /* renamed from: b  reason: collision with root package name */
    public int f6066b;

    @RequiresApi
    static class a implements AudioAttributesImpl.a {

        /* renamed from: a  reason: collision with root package name */
        final AudioAttributes.Builder f6067a = new AudioAttributes.Builder();

        a() {
        }

        @NonNull
        /* renamed from: b */
        public a a(int i10) {
            this.f6067a.setLegacyStreamType(i10);
            return this;
        }

        @NonNull
        public AudioAttributesImpl build() {
            return new AudioAttributesImplApi21(this.f6067a.build());
        }
    }

    public AudioAttributesImplApi21() {
        this.f6066b = -1;
    }

    public int a() {
        int i10 = this.f6066b;
        if (i10 != -1) {
            return i10;
        }
        return AudioAttributesCompat.b(false, b(), c());
    }

    public int b() {
        return this.f6065a.getFlags();
    }

    public int c() {
        return this.f6065a.getUsage();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplApi21)) {
            return false;
        }
        return this.f6065a.equals(((AudioAttributesImplApi21) obj).f6065a);
    }

    public int hashCode() {
        return this.f6065a.hashCode();
    }

    @NonNull
    public String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f6065a;
    }

    AudioAttributesImplApi21(AudioAttributes audioAttributes) {
        this(audioAttributes, -1);
    }

    AudioAttributesImplApi21(AudioAttributes audioAttributes, int i10) {
        this.f6065a = audioAttributes;
        this.f6066b = i10;
    }
}
