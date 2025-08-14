package p9;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.TextView;

public class c {

    /* renamed from: a  reason: collision with root package name */
    public static final String f27618a = "c";

    /* renamed from: b  reason: collision with root package name */
    private static final String[] f27619b = {"<b>", "</b>", "<i>", "</i>"};

    /* JADX INFO: finally extract failed */
    public static void a(TextView textView, Context context, AttributeSet attributeSet, int[] iArr, int i10) {
        Typeface typeface;
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, iArr, 0, 0);
        try {
            String string = obtainStyledAttributes.getString(i10);
            obtainStyledAttributes.recycle();
            if (!textView.isInEditMode() && !TextUtils.isEmpty(string)) {
                try {
                    if (string.toLowerCase().contains(".")) {
                        typeface = Typeface.createFromAsset(context.getAssets(), string);
                    } else {
                        typeface = Typeface.create(string, textView.getTypeface().getStyle());
                    }
                    textView.setTypeface(typeface, textView.getTypeface().getStyle());
                } catch (Exception e10) {
                    u7.c cVar = u7.c.f17176a;
                    String str = f27618a;
                    cVar.q(str, "applyCustomFont: Error setting custom font: " + string, e10);
                }
            }
        } catch (Throwable th2) {
            obtainStyledAttributes.recycle();
            throw th2;
        }
    }

    public static boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (String contains : f27619b) {
            if (str.contains(contains)) {
                return true;
            }
        }
        return false;
    }

    public static int c(String str) {
        int length = str.length();
        int i10 = 0;
        if (!d(str) || length >= 5) {
            return 0;
        }
        int i11 = 0;
        while (i10 < length) {
            if (d(str.charAt(i10) + "")) {
                i11++;
            } else if (i10 < length - 1) {
                int i12 = i10 + 1;
                if (Character.isSurrogatePair(str.charAt(i10), str.charAt(i12))) {
                    i11++;
                    i10 = i12;
                }
            }
            i10++;
        }
        return i11;
    }

    private static boolean d(String str) {
        return str.matches("(?:[🌀-🗿]|[🤀-🧿]|[😀-🙏]|[🚀-🛿]|[☀-⛿]️?|[✀-➿]️?|Ⓜ️?|[🇦-🇿]{1,2}|[🅰🅱🅾🅿🆎🆑-🆚]️?|[#*0-9]️?⃣|[↔-↙↩-↪]️?|[⬅-⬇⬛⬜⭐⭕]️?|[⤴⤵]️?|[〰〽]️?|[㊗㊙]️?|[🈁🈂🈚🈯🈲-🈺🉐🉑]️?|[‼⁉]️?|[▪▫▶◀◻-◾]️?|[©®]️?|[™ℹ]️?|🀄️?|🃏️?|[⌚⌛⌨⏏⏩-⏳⏸-⏺]️?)+");
    }

    public static void e(ImageView imageView, int i10) {
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setInterpolator(new LinearInterpolator());
        rotateAnimation.setFillEnabled(true);
        rotateAnimation.setFillAfter(true);
        rotateAnimation.setDuration(1000);
        rotateAnimation.setRepeatCount(-1);
        imageView.setImageResource(i10);
        imageView.startAnimation(rotateAnimation);
    }
}
