package i3;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.versionedparcelable.ParcelImpl;
import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;

public class a {
    private a() {
    }

    public static <T extends b> T a(Parcelable parcelable) {
        if (parcelable instanceof ParcelImpl) {
            return ((ParcelImpl) parcelable).a();
        }
        throw new IllegalArgumentException("Invalid parcel");
    }

    @Nullable
    public static <T extends b> T b(@NonNull Bundle bundle, @NonNull String str) {
        try {
            Bundle bundle2 = (Bundle) bundle.getParcelable(str);
            if (bundle2 == null) {
                return null;
            }
            bundle2.setClassLoader(a.class.getClassLoader());
            return a(bundle2.getParcelable(CmcdHeadersFactory.OBJECT_TYPE_AUDIO_ONLY));
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public static void c(@NonNull Bundle bundle, @NonNull String str, @Nullable b bVar) {
        if (bVar != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putParcelable(CmcdHeadersFactory.OBJECT_TYPE_AUDIO_ONLY, d(bVar));
            bundle.putParcelable(str, bundle2);
        }
    }

    public static Parcelable d(b bVar) {
        return new ParcelImpl(bVar);
    }
}
