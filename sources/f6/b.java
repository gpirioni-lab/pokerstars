package f6;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import q5.a;
import v5.d;

public final class b implements a.C0192a {

    /* renamed from: a  reason: collision with root package name */
    private final d f11311a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final v5.b f11312b;

    public b(d dVar, @Nullable v5.b bVar) {
        this.f11311a = dVar;
        this.f11312b = bVar;
    }

    public void a(@NonNull Bitmap bitmap) {
        this.f11311a.b(bitmap);
    }

    @NonNull
    public byte[] b(int i10) {
        v5.b bVar = this.f11312b;
        if (bVar == null) {
            return new byte[i10];
        }
        return (byte[]) bVar.e(i10, byte[].class);
    }

    @NonNull
    public Bitmap c(int i10, int i11, @NonNull Bitmap.Config config) {
        return this.f11311a.e(i10, i11, config);
    }

    @NonNull
    public int[] d(int i10) {
        v5.b bVar = this.f11312b;
        if (bVar == null) {
            return new int[i10];
        }
        return (int[]) bVar.e(i10, int[].class);
    }

    public void e(@NonNull byte[] bArr) {
        v5.b bVar = this.f11312b;
        if (bVar != null) {
            bVar.put(bArr);
        }
    }

    public void f(@NonNull int[] iArr) {
        v5.b bVar = this.f11312b;
        if (bVar != null) {
            bVar.put(iArr);
        }
    }
}
