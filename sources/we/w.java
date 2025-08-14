package we;

import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.TypefaceSpan;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class w extends TypefaceSpan {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f28800b = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Typeface f28801a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final void b(Paint paint, Typeface typeface) {
            int i10;
            if (typeface != null) {
                Typeface typeface2 = paint.getTypeface();
                if (typeface2 != null) {
                    i10 = typeface2.getStyle();
                } else {
                    i10 = 0;
                }
                int i11 = i10 & (~typeface.getStyle());
                if ((i11 & 1) != 0) {
                    paint.setFakeBoldText(true);
                }
                if ((i11 & 2) != 0) {
                    paint.setTextSkewX(-0.25f);
                }
                paint.setTypeface(typeface);
            }
        }
    }

    public w(String str, Typeface typeface) {
        super(str);
        this.f28801a = typeface;
    }

    public void updateDrawState(@NotNull TextPaint textPaint) {
        f28800b.b(textPaint, this.f28801a);
    }

    public void updateMeasureState(@NotNull TextPaint textPaint) {
        f28800b.b(textPaint, this.f28801a);
    }
}
