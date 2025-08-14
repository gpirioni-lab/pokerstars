package androidx.media;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.media.AudioAttributesImpl;
import java.util.Arrays;

public class AudioAttributesImplBase implements AudioAttributesImpl {

    /* renamed from: a  reason: collision with root package name */
    public int f6068a;

    /* renamed from: b  reason: collision with root package name */
    public int f6069b;

    /* renamed from: c  reason: collision with root package name */
    public int f6070c;

    /* renamed from: d  reason: collision with root package name */
    public int f6071d;

    static class a implements AudioAttributesImpl.a {

        /* renamed from: a  reason: collision with root package name */
        private int f6072a = 0;

        /* renamed from: b  reason: collision with root package name */
        private int f6073b = 0;

        /* renamed from: c  reason: collision with root package name */
        private int f6074c = 0;

        /* renamed from: d  reason: collision with root package name */
        private int f6075d = -1;

        a() {
        }

        private a b(int i10) {
            switch (i10) {
                case 0:
                    this.f6073b = 1;
                    break;
                case 1:
                    break;
                case 2:
                    this.f6073b = 4;
                    break;
                case 3:
                    this.f6073b = 2;
                    break;
                case 4:
                    this.f6073b = 4;
                    break;
                case 5:
                    this.f6073b = 4;
                    break;
                case 6:
                    this.f6073b = 1;
                    this.f6074c |= 4;
                    break;
                case 7:
                    this.f6074c = 1 | this.f6074c;
                    break;
                case 8:
                    this.f6073b = 4;
                    break;
                case 9:
                    this.f6073b = 4;
                    break;
                case 10:
                    this.f6073b = 1;
                    break;
                default:
                    Log.e("AudioAttributesCompat", "Invalid stream type " + i10 + " for AudioAttributesCompat");
                    break;
            }
            this.f6073b = 4;
            this.f6072a = AudioAttributesImplBase.e(i10);
            return this;
        }

        @NonNull
        public AudioAttributesImpl build() {
            return new AudioAttributesImplBase(this.f6073b, this.f6074c, this.f6072a, this.f6075d);
        }

        @NonNull
        /* renamed from: c */
        public a a(int i10) {
            if (i10 != 10) {
                this.f6075d = i10;
                return b(i10);
            }
            throw new IllegalArgumentException("STREAM_ACCESSIBILITY is not a legacy stream type that was used for audio playback");
        }
    }

    public AudioAttributesImplBase() {
        this.f6068a = 0;
        this.f6069b = 0;
        this.f6070c = 0;
        this.f6071d = -1;
    }

    static int e(int i10) {
        switch (i10) {
            case 0:
                return 2;
            case 1:
            case 7:
                return 13;
            case 2:
                return 6;
            case 3:
                return 1;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 2;
            case 8:
                return 3;
            case 10:
                return 11;
            default:
                return 0;
        }
    }

    public int a() {
        int i10 = this.f6071d;
        if (i10 != -1) {
            return i10;
        }
        return AudioAttributesCompat.b(false, this.f6070c, this.f6068a);
    }

    public int b() {
        return this.f6069b;
    }

    public int c() {
        int i10 = this.f6070c;
        int a10 = a();
        if (a10 == 6) {
            i10 |= 4;
        } else if (a10 == 7) {
            i10 |= 1;
        }
        return i10 & 273;
    }

    public int d() {
        return this.f6068a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        if (this.f6069b == audioAttributesImplBase.b() && this.f6070c == audioAttributesImplBase.c() && this.f6068a == audioAttributesImplBase.d() && this.f6071d == audioAttributesImplBase.f6071d) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f6069b), Integer.valueOf(this.f6070c), Integer.valueOf(this.f6068a), Integer.valueOf(this.f6071d)});
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("AudioAttributesCompat:");
        if (this.f6071d != -1) {
            sb2.append(" stream=");
            sb2.append(this.f6071d);
            sb2.append(" derived");
        }
        sb2.append(" usage=");
        sb2.append(AudioAttributesCompat.c(this.f6068a));
        sb2.append(" content=");
        sb2.append(this.f6069b);
        sb2.append(" flags=0x");
        sb2.append(Integer.toHexString(this.f6070c).toUpperCase());
        return sb2.toString();
    }

    AudioAttributesImplBase(int i10, int i11, int i12, int i13) {
        this.f6069b = i10;
        this.f6070c = i11;
        this.f6068a = i12;
        this.f6071d = i13;
    }
}
