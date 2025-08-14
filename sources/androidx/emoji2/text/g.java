package androidx.emoji2.text;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.emoji2.text.flatbuffer.MetadataItem;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

@RequiresApi
public class g {

    /* renamed from: d  reason: collision with root package name */
    private static final ThreadLocal<MetadataItem> f5405d = new ThreadLocal<>();

    /* renamed from: a  reason: collision with root package name */
    private final int f5406a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final m f5407b;

    /* renamed from: c  reason: collision with root package name */
    private volatile int f5408c = 0;

    g(@NonNull m mVar, int i10) {
        this.f5407b = mVar;
        this.f5406a = i10;
    }

    private MetadataItem g() {
        ThreadLocal<MetadataItem> threadLocal = f5405d;
        MetadataItem metadataItem = threadLocal.get();
        if (metadataItem == null) {
            metadataItem = new MetadataItem();
            threadLocal.set(metadataItem);
        }
        this.f5407b.d().c(metadataItem, this.f5406a);
        return metadataItem;
    }

    public void a(@NonNull Canvas canvas, float f10, float f11, @NonNull Paint paint) {
        Typeface g10 = this.f5407b.g();
        Typeface typeface = paint.getTypeface();
        paint.setTypeface(g10);
        Canvas canvas2 = canvas;
        canvas2.drawText(this.f5407b.c(), this.f5406a * 2, 2, f10, f11, paint);
        paint.setTypeface(typeface);
    }

    public int b(int i10) {
        return g().a(i10);
    }

    public int c() {
        return g().b();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public int d() {
        return this.f5408c;
    }

    public short e() {
        return g().d();
    }

    public int f() {
        return g().e();
    }

    public short h() {
        return g().f();
    }

    public short i() {
        return g().g();
    }

    public boolean j() {
        return g().c();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public void k(boolean z10) {
        this.f5408c = z10 ? 2 : 1;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append(", id:");
        sb2.append(Integer.toHexString(f()));
        sb2.append(", codepoints:");
        int c10 = c();
        for (int i10 = 0; i10 < c10; i10++) {
            sb2.append(Integer.toHexString(b(i10)));
            sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
        }
        return sb2.toString();
    }
}
