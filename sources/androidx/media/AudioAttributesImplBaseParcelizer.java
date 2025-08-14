package androidx.media;

import androidx.versionedparcelable.a;

public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(a aVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f6068a = aVar.p(audioAttributesImplBase.f6068a, 1);
        audioAttributesImplBase.f6069b = aVar.p(audioAttributesImplBase.f6069b, 2);
        audioAttributesImplBase.f6070c = aVar.p(audioAttributesImplBase.f6070c, 3);
        audioAttributesImplBase.f6071d = aVar.p(audioAttributesImplBase.f6071d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, a aVar) {
        aVar.x(false, false);
        aVar.F(audioAttributesImplBase.f6068a, 1);
        aVar.F(audioAttributesImplBase.f6069b, 2);
        aVar.F(audioAttributesImplBase.f6070c, 3);
        aVar.F(audioAttributesImplBase.f6071d, 4);
    }
}
