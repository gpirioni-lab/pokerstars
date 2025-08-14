package fa;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.TextView;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import u9.i;
import u9.j;
import w9.c;
import x9.a;
import y9.d;

public class b {
    /* JADX INFO: finally extract failed */
    public static void a(TextView textView, Context context, AttributeSet attributeSet, int[] iArr, int i10) {
        Typeface typeface;
        TypedArray e10 = e(context, attributeSet, iArr);
        try {
            String string = e10.getString(i10);
            e10.recycle();
            if (!textView.isInEditMode() && !TextUtils.isEmpty(string)) {
                try {
                    if (string.toLowerCase().contains(".")) {
                        typeface = Typeface.createFromAsset(context.getAssets(), string);
                    } else {
                        typeface = Typeface.create(string, textView.getTypeface().getStyle());
                    }
                    textView.setTypeface(typeface, textView.getTypeface().getStyle());
                } catch (Exception unused) {
                }
            }
        } catch (Throwable th2) {
            e10.recycle();
            throw th2;
        }
    }

    public static String b(Context context, int i10, String str) {
        StringBuilder sb2 = new StringBuilder();
        String string = context.getResources().getString(j.lp_accessibility_quick_reply_content_message);
        String string2 = context.getResources().getString(j.lp_accessibility_quick_reply_first_element, new Object[]{str});
        String quantityString = context.getResources().getQuantityString(i.lpmessaging_ui_quick_replies_count, i10, new Object[]{Integer.valueOf(i10)});
        sb2.append(string);
        sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
        sb2.append(quantityString);
        sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
        sb2.append(string2);
        return sb2.toString();
    }

    public static String c(Context context, d dVar) {
        String str;
        c cVar = dVar.g().get(0);
        if (cVar instanceof a) {
            a aVar = (a) cVar;
            if (!aVar.f().isEmpty()) {
                str = aVar.f();
            } else {
                str = aVar.q();
            }
        } else {
            str = null;
        }
        return b(context, dVar.g().size(), str);
    }

    public static int d(float f10) {
        return Math.round(TypedValue.applyDimension(1, f10, Resources.getSystem().getDisplayMetrics()));
    }

    private static TypedArray e(Context context, AttributeSet attributeSet, int[] iArr) {
        return context.getTheme().obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    public static float f(Object obj, float f10) {
        if (obj == null) {
            return f10;
        }
        try {
            return Float.valueOf(obj.toString()).floatValue();
        } catch (NumberFormatException e10) {
            ba.a aVar = ba.a.f20422b;
            aVar.c("UIUtils", "Exception parsing + numberAsObject: " + e10);
            return f10;
        }
    }
}
