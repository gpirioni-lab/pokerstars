package g2;

import android.graphics.Typeface;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.i;
import androidx.text.emoji.flatbuffer.MetadataList;
import java.io.IOException;
import java.nio.ByteBuffer;

@RequiresApi
public final class g {

    /* renamed from: a  reason: collision with root package name */
    private final MetadataList f11493a;

    /* renamed from: b  reason: collision with root package name */
    private final char[] f11494b;

    /* renamed from: c  reason: collision with root package name */
    private final a f11495c = new a(1024);

    /* renamed from: d  reason: collision with root package name */
    private final Typeface f11496d;

    static class a {

        /* renamed from: a  reason: collision with root package name */
        private final SparseArray<a> f11497a;

        /* renamed from: b  reason: collision with root package name */
        private b f11498b;

        private a() {
            this(1);
        }

        /* access modifiers changed from: package-private */
        public a a(int i10) {
            SparseArray<a> sparseArray = this.f11497a;
            if (sparseArray == null) {
                return null;
            }
            return sparseArray.get(i10);
        }

        /* access modifiers changed from: package-private */
        public final b b() {
            return this.f11498b;
        }

        /* access modifiers changed from: package-private */
        public void c(@NonNull b bVar, int i10, int i11) {
            a a10 = a(bVar.b(i10));
            if (a10 == null) {
                a10 = new a();
                this.f11497a.put(bVar.b(i10), a10);
            }
            if (i11 > i10) {
                a10.c(bVar, i10 + 1, i11);
            } else {
                a10.f11498b = bVar;
            }
        }

        a(int i10) {
            this.f11497a = new SparseArray<>(i10);
        }
    }

    private g(@NonNull Typeface typeface, @NonNull MetadataList metadataList) {
        this.f11496d = typeface;
        this.f11493a = metadataList;
        this.f11494b = new char[(metadataList.d() * 2)];
        a(metadataList);
    }

    private void a(MetadataList metadataList) {
        int d10 = metadataList.d();
        for (int i10 = 0; i10 < d10; i10++) {
            b bVar = new b(this, i10);
            Character.toChars(bVar.f(), this.f11494b, i10 * 2);
            h(bVar);
        }
    }

    public static g b(@NonNull Typeface typeface, @NonNull ByteBuffer byteBuffer) throws IOException {
        return new g(typeface, f.b(byteBuffer));
    }

    public char[] c() {
        return this.f11494b;
    }

    public MetadataList d() {
        return this.f11493a;
    }

    /* access modifiers changed from: package-private */
    public int e() {
        return this.f11493a.e();
    }

    /* access modifiers changed from: package-private */
    public a f() {
        return this.f11495c;
    }

    /* access modifiers changed from: package-private */
    public Typeface g() {
        return this.f11496d;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public void h(@NonNull b bVar) {
        boolean z10;
        i.h(bVar, "emoji metadata cannot be null");
        if (bVar.c() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        i.b(z10, "invalid metadata codepoint length");
        this.f11495c.c(bVar, 0, bVar.c() - 1);
    }
}
