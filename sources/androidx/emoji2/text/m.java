package androidx.emoji2.text;

import android.graphics.Typeface;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.core.os.q;
import androidx.core.util.i;
import androidx.emoji2.text.flatbuffer.MetadataList;
import java.io.IOException;
import java.nio.ByteBuffer;

@RequiresApi
public final class m {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final MetadataList f5442a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final char[] f5443b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final a f5444c = new a(1024);
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private final Typeface f5445d;

    static class a {

        /* renamed from: a  reason: collision with root package name */
        private final SparseArray<a> f5446a;

        /* renamed from: b  reason: collision with root package name */
        private g f5447b;

        private a() {
            this(1);
        }

        /* access modifiers changed from: package-private */
        public a a(int i10) {
            SparseArray<a> sparseArray = this.f5446a;
            if (sparseArray == null) {
                return null;
            }
            return sparseArray.get(i10);
        }

        /* access modifiers changed from: package-private */
        public final g b() {
            return this.f5447b;
        }

        /* access modifiers changed from: package-private */
        public void c(@NonNull g gVar, int i10, int i11) {
            a a10 = a(gVar.b(i10));
            if (a10 == null) {
                a10 = new a();
                this.f5446a.put(gVar.b(i10), a10);
            }
            if (i11 > i10) {
                a10.c(gVar, i10 + 1, i11);
            } else {
                a10.f5447b = gVar;
            }
        }

        a(int i10) {
            this.f5446a = new SparseArray<>(i10);
        }
    }

    private m(@NonNull Typeface typeface, @NonNull MetadataList metadataList) {
        this.f5445d = typeface;
        this.f5442a = metadataList;
        this.f5443b = new char[(metadataList.d() * 2)];
        a(metadataList);
    }

    private void a(MetadataList metadataList) {
        int d10 = metadataList.d();
        for (int i10 = 0; i10 < d10; i10++) {
            g gVar = new g(this, i10);
            Character.toChars(gVar.f(), this.f5443b, i10 * 2);
            h(gVar);
        }
    }

    @NonNull
    public static m b(@NonNull Typeface typeface, @NonNull ByteBuffer byteBuffer) throws IOException {
        try {
            q.a("EmojiCompat.MetadataRepo.create");
            return new m(typeface, l.b(byteBuffer));
        } finally {
            q.b();
        }
    }

    @NonNull
    public char[] c() {
        return this.f5443b;
    }

    @NonNull
    public MetadataList d() {
        return this.f5442a;
    }

    /* access modifiers changed from: package-private */
    public int e() {
        return this.f5442a.e();
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public a f() {
        return this.f5444c;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Typeface g() {
        return this.f5445d;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public void h(@NonNull g gVar) {
        boolean z10;
        i.h(gVar, "emoji metadata cannot be null");
        if (gVar.c() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        i.b(z10, "invalid metadata codepoint length");
        this.f5444c.c(gVar, 0, gVar.c() - 1);
    }
}
