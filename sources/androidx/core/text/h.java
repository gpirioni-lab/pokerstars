package androidx.core.text;

import android.os.Build;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.util.c;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

public class h implements Spannable {

    /* renamed from: d  reason: collision with root package name */
    private static final Object f4625d = new Object();
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final Spannable f4626a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final a f4627b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final PrecomputedText f4628c;

    @NonNull
    public a a() {
        return this.f4627b;
    }

    @RequiresApi
    @Nullable
    public PrecomputedText b() {
        Spannable spannable = this.f4626a;
        if (spannable instanceof PrecomputedText) {
            return (PrecomputedText) spannable;
        }
        return null;
    }

    public char charAt(int i10) {
        return this.f4626a.charAt(i10);
    }

    public int getSpanEnd(Object obj) {
        return this.f4626a.getSpanEnd(obj);
    }

    public int getSpanFlags(Object obj) {
        return this.f4626a.getSpanFlags(obj);
    }

    public int getSpanStart(Object obj) {
        return this.f4626a.getSpanStart(obj);
    }

    public <T> T[] getSpans(int i10, int i11, Class<T> cls) {
        if (Build.VERSION.SDK_INT >= 29) {
            return this.f4628c.getSpans(i10, i11, cls);
        }
        return this.f4626a.getSpans(i10, i11, cls);
    }

    public int length() {
        return this.f4626a.length();
    }

    public int nextSpanTransition(int i10, int i11, Class cls) {
        return this.f4626a.nextSpanTransition(i10, i11, cls);
    }

    public void removeSpan(Object obj) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
        } else if (Build.VERSION.SDK_INT >= 29) {
            this.f4628c.removeSpan(obj);
        } else {
            this.f4626a.removeSpan(obj);
        }
    }

    public void setSpan(Object obj, int i10, int i11, int i12) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
        } else if (Build.VERSION.SDK_INT >= 29) {
            this.f4628c.setSpan(obj, i10, i11, i12);
        } else {
            this.f4626a.setSpan(obj, i10, i11, i12);
        }
    }

    public CharSequence subSequence(int i10, int i11) {
        return this.f4626a.subSequence(i10, i11);
    }

    @NonNull
    public String toString() {
        return this.f4626a.toString();
    }

    public static final class a {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final TextPaint f4629a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final TextDirectionHeuristic f4630b;

        /* renamed from: c  reason: collision with root package name */
        private final int f4631c;

        /* renamed from: d  reason: collision with root package name */
        private final int f4632d;

        /* renamed from: e  reason: collision with root package name */
        final PrecomputedText.Params f4633e;

        /* renamed from: androidx.core.text.h$a$a  reason: collision with other inner class name */
        public static class C0049a {
            @NonNull

            /* renamed from: a  reason: collision with root package name */
            private final TextPaint f4634a;

            /* renamed from: b  reason: collision with root package name */
            private TextDirectionHeuristic f4635b;

            /* renamed from: c  reason: collision with root package name */
            private int f4636c;

            /* renamed from: d  reason: collision with root package name */
            private int f4637d;

            public C0049a(@NonNull TextPaint textPaint) {
                this.f4634a = textPaint;
                if (Build.VERSION.SDK_INT >= 23) {
                    this.f4636c = 1;
                    this.f4637d = 1;
                } else {
                    this.f4637d = 0;
                    this.f4636c = 0;
                }
                this.f4635b = TextDirectionHeuristics.FIRSTSTRONG_LTR;
            }

            @NonNull
            public a a() {
                return new a(this.f4634a, this.f4635b, this.f4636c, this.f4637d);
            }

            @RequiresApi
            public C0049a b(int i10) {
                this.f4636c = i10;
                return this;
            }

            @RequiresApi
            public C0049a c(int i10) {
                this.f4637d = i10;
                return this;
            }

            @RequiresApi
            public C0049a d(@NonNull TextDirectionHeuristic textDirectionHeuristic) {
                this.f4635b = textDirectionHeuristic;
                return this;
            }
        }

        a(@NonNull TextPaint textPaint, @NonNull TextDirectionHeuristic textDirectionHeuristic, int i10, int i11) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.f4633e = new PrecomputedText.Params.Builder(textPaint).setBreakStrategy(i10).setHyphenationFrequency(i11).setTextDirection(textDirectionHeuristic).build();
            } else {
                this.f4633e = null;
            }
            this.f4629a = textPaint;
            this.f4630b = textDirectionHeuristic;
            this.f4631c = i10;
            this.f4632d = i11;
        }

        public boolean a(@NonNull a aVar) {
            int i10 = Build.VERSION.SDK_INT;
            if ((i10 >= 23 && (this.f4631c != aVar.b() || this.f4632d != aVar.c())) || this.f4629a.getTextSize() != aVar.e().getTextSize() || this.f4629a.getTextScaleX() != aVar.e().getTextScaleX() || this.f4629a.getTextSkewX() != aVar.e().getTextSkewX() || this.f4629a.getLetterSpacing() != aVar.e().getLetterSpacing() || !TextUtils.equals(this.f4629a.getFontFeatureSettings(), aVar.e().getFontFeatureSettings()) || this.f4629a.getFlags() != aVar.e().getFlags()) {
                return false;
            }
            if (i10 >= 24) {
                if (!this.f4629a.getTextLocales().equals(aVar.e().getTextLocales())) {
                    return false;
                }
            } else if (!this.f4629a.getTextLocale().equals(aVar.e().getTextLocale())) {
                return false;
            }
            if (this.f4629a.getTypeface() == null) {
                if (aVar.e().getTypeface() != null) {
                    return false;
                }
                return true;
            } else if (!this.f4629a.getTypeface().equals(aVar.e().getTypeface())) {
                return false;
            } else {
                return true;
            }
        }

        @RequiresApi
        public int b() {
            return this.f4631c;
        }

        @RequiresApi
        public int c() {
            return this.f4632d;
        }

        @RequiresApi
        @Nullable
        public TextDirectionHeuristic d() {
            return this.f4630b;
        }

        @NonNull
        public TextPaint e() {
            return this.f4629a;
        }

        public boolean equals(@Nullable Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (a(aVar) && this.f4630b == aVar.d()) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            if (Build.VERSION.SDK_INT >= 24) {
                return c.b(Float.valueOf(this.f4629a.getTextSize()), Float.valueOf(this.f4629a.getTextScaleX()), Float.valueOf(this.f4629a.getTextSkewX()), Float.valueOf(this.f4629a.getLetterSpacing()), Integer.valueOf(this.f4629a.getFlags()), this.f4629a.getTextLocales(), this.f4629a.getTypeface(), Boolean.valueOf(this.f4629a.isElegantTextHeight()), this.f4630b, Integer.valueOf(this.f4631c), Integer.valueOf(this.f4632d));
            }
            return c.b(Float.valueOf(this.f4629a.getTextSize()), Float.valueOf(this.f4629a.getTextScaleX()), Float.valueOf(this.f4629a.getTextSkewX()), Float.valueOf(this.f4629a.getLetterSpacing()), Integer.valueOf(this.f4629a.getFlags()), this.f4629a.getTextLocale(), this.f4629a.getTypeface(), Boolean.valueOf(this.f4629a.isElegantTextHeight()), this.f4630b, Integer.valueOf(this.f4631c), Integer.valueOf(this.f4632d));
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder(StyleConstants.SpecialSymbols.PLACEHOLDER_START);
            sb2.append("textSize=" + this.f4629a.getTextSize());
            sb2.append(", textScaleX=" + this.f4629a.getTextScaleX());
            sb2.append(", textSkewX=" + this.f4629a.getTextSkewX());
            int i10 = Build.VERSION.SDK_INT;
            sb2.append(", letterSpacing=" + this.f4629a.getLetterSpacing());
            sb2.append(", elegantTextHeight=" + this.f4629a.isElegantTextHeight());
            if (i10 >= 24) {
                sb2.append(", textLocale=" + this.f4629a.getTextLocales());
            } else {
                sb2.append(", textLocale=" + this.f4629a.getTextLocale());
            }
            sb2.append(", typeface=" + this.f4629a.getTypeface());
            if (i10 >= 26) {
                sb2.append(", variationSettings=" + this.f4629a.getFontVariationSettings());
            }
            sb2.append(", textDir=" + this.f4630b);
            sb2.append(", breakStrategy=" + this.f4631c);
            sb2.append(", hyphenationFrequency=" + this.f4632d);
            sb2.append(StyleConstants.SpecialSymbols.PLACEHOLDER_END);
            return sb2.toString();
        }

        @RequiresApi
        public a(@NonNull PrecomputedText.Params params) {
            this.f4629a = params.getTextPaint();
            this.f4630b = params.getTextDirection();
            this.f4631c = params.getBreakStrategy();
            this.f4632d = params.getHyphenationFrequency();
            this.f4633e = Build.VERSION.SDK_INT < 29 ? null : params;
        }
    }
}
