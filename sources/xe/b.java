package xe;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.util.DisplayMetrics;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class b extends SpannableStringBuilder {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f28874b = new a((DefaultConstructorMarker) null);

    /* renamed from: c  reason: collision with root package name */
    private static final float f28875c = 1.2857143f;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f28876a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public b(@NotNull Context context) {
        this.f28876a = context;
    }

    private final b a() {
        d(this, ".", 0, false, false, false, 28, (Object) null);
        return this;
    }

    public static /* synthetic */ b d(b bVar, CharSequence charSequence, Integer num, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        return bVar.c(charSequence, num, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? false : z11, (i10 & 16) != 0 ? false : z12);
    }

    @NotNull
    public final b b(@NotNull Drawable drawable) {
        float f10;
        DisplayMetrics displayMetrics = this.f28876a.getResources().getDisplayMetrics();
        if (drawable instanceof a) {
            f10 = 1.0f;
        } else {
            f10 = displayMetrics.scaledDensity / displayMetrics.density;
        }
        drawable.setBounds(0, 0, (int) (((float) drawable.getIntrinsicWidth()) * f10), (int) (((float) drawable.getIntrinsicHeight()) * f10));
        ImageSpan imageSpan = new ImageSpan(drawable, 1);
        SpannableString spannableString = new SpannableString(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
        spannableString.setSpan(imageSpan, 0, 1, 33);
        append(spannableString);
        a();
        return this;
    }

    @NotNull
    public final b c(@NotNull CharSequence charSequence, Integer num, boolean z10, boolean z11, boolean z12) {
        SpannableString spannableString = new SpannableString(charSequence);
        if (num != null) {
            spannableString.setSpan(new ForegroundColorSpan(num.intValue()), 0, charSequence.length(), 33);
        }
        if (z10) {
            spannableString.setSpan(new StyleSpan(1), 0, charSequence.length(), 33);
        }
        if (z11) {
            spannableString.setSpan(new RelativeSizeSpan(f28875c), 0, charSequence.length(), 33);
        }
        append(spannableString);
        if (z12) {
            append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
        }
        return this;
    }

    public final /* bridge */ char charAt(int i10) {
        return e(i10);
    }

    public /* bridge */ char e(int i10) {
        return super.charAt(i10);
    }

    public /* bridge */ int f() {
        return super.length();
    }

    public final /* bridge */ int length() {
        return f();
    }
}
