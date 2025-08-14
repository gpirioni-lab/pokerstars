package t2;

import android.os.Build;
import android.os.ext.SdkExtensions;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.PlaybackException;
import org.jetbrains.annotations.NotNull;

public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f15014a = new a();

    @RequiresApi
    /* renamed from: t2.a$a  reason: collision with other inner class name */
    private static final class C0202a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final C0202a f15015a = new C0202a();

        private C0202a() {
        }

        public final int a() {
            return SdkExtensions.getExtensionVersion(PlaybackException.CUSTOM_ERROR_CODE_BASE);
        }
    }

    private a() {
    }

    public final int a() {
        if (Build.VERSION.SDK_INT >= 30) {
            return C0202a.f15015a.a();
        }
        return 0;
    }
}
