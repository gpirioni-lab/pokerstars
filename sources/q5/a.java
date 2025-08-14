package q5;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.nio.ByteBuffer;

public interface a {

    /* renamed from: q5.a$a  reason: collision with other inner class name */
    public interface C0192a {
        void a(@NonNull Bitmap bitmap);

        @NonNull
        byte[] b(int i10);

        @NonNull
        Bitmap c(int i10, int i11, @NonNull Bitmap.Config config);

        @NonNull
        int[] d(int i10);

        void e(@NonNull byte[] bArr);

        void f(@NonNull int[] iArr);
    }

    int a();

    @Nullable
    Bitmap b();

    void c();

    void clear();

    int d();

    void e(@NonNull Bitmap.Config config);

    int f();

    void g();

    @NonNull
    ByteBuffer getData();

    int h();
}
