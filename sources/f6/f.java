package f6;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import b6.e;
import com.bumptech.glide.b;
import java.security.MessageDigest;
import r5.l;
import u5.v;

public class f implements l<c> {

    /* renamed from: b  reason: collision with root package name */
    private final l<Bitmap> f11325b;

    /* JADX WARNING: type inference failed for: r1v0, types: [r5.l<android.graphics.Bitmap>, java.lang.Object] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public f(r5.l<android.graphics.Bitmap> r1) {
        /*
            r0 = this;
            r0.<init>()
            java.lang.Object r1 = n6.j.d(r1)
            r5.l r1 = (r5.l) r1
            r0.f11325b = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f6.f.<init>(r5.l):void");
    }

    @NonNull
    public v<c> a(@NonNull Context context, @NonNull v<c> vVar, int i10, int i11) {
        c cVar = vVar.get();
        e eVar = new e(cVar.e(), b.c(context).f());
        v<Bitmap> a10 = this.f11325b.a(context, eVar, i10, i11);
        if (!eVar.equals(a10)) {
            eVar.a();
        }
        cVar.m(this.f11325b, a10.get());
        return vVar;
    }

    public void b(@NonNull MessageDigest messageDigest) {
        this.f11325b.b(messageDigest);
    }

    public boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f11325b.equals(((f) obj).f11325b);
        }
        return false;
    }

    public int hashCode() {
        return this.f11325b.hashCode();
    }
}
