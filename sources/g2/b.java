package g2;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.text.emoji.flatbuffer.MetadataItem;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

@RequiresApi
public class b {

    /* renamed from: d  reason: collision with root package name */
    private static final ThreadLocal<MetadataItem> f11454d = new ThreadLocal<>();

    /* renamed from: a  reason: collision with root package name */
    private final int f11455a;

    /* renamed from: b  reason: collision with root package name */
    private final g f11456b;

    /* renamed from: c  reason: collision with root package name */
    private volatile int f11457c = 0;

    b(@NonNull g gVar, int i10) {
        this.f11456b = gVar;
        this.f11455a = i10;
    }

    private MetadataItem g() {
        ThreadLocal<MetadataItem> threadLocal = f11454d;
        MetadataItem metadataItem = threadLocal.get();
        if (metadataItem == null) {
            metadataItem = new MetadataItem();
            threadLocal.set(metadataItem);
        }
        this.f11456b.d().c(metadataItem, this.f11455a);
        return metadataItem;
    }

    public void a(@NonNull Canvas canvas, float f10, float f11, @NonNull Paint paint) {
        Typeface g10 = this.f11456b.g();
        Typeface typeface = paint.getTypeface();
        paint.setTypeface(g10);
        Canvas canvas2 = canvas;
        canvas2.drawText(this.f11456b.c(), this.f11455a * 2, 2, f10, f11, paint);
        paint.setTypeface(typeface);
    }

    public int b(int i10) {
        return g().a(i10);
    }

    public int c() {
        return g().b();
    }

    public int d() {
        return this.f11457c;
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

    public void k(boolean z10) {
        this.f11457c = z10 ? 2 : 1;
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
