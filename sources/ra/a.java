package ra;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import na.b;
import org.jetbrains.annotations.NotNull;
import sk.z;

@Metadata(bv = {}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ0\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¨\u0006\u0010"}, d2 = {"Lra/a;", "", "Landroid/widget/TextView;", "textView", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "customViewResId", "", "customViewFontAttributeResId", "", "a", "<init>", "()V", "datepicker_release"}, k = 1, mv = {1, 4, 0})
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final a f27793a = new a();

    private a() {
    }

    /* JADX INFO: finally extract failed */
    public final void a(@NotNull TextView textView, @NotNull Context context, AttributeSet attributeSet, @NotNull int[] iArr, int i10) {
        Typeface typeface;
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, iArr, 0, 0);
        try {
            String string = obtainStyledAttributes.getString(i10);
            obtainStyledAttributes.recycle();
            if (!textView.isInEditMode() && !TextUtils.isEmpty(string)) {
                if (string == null) {
                    try {
                        Intrinsics.j();
                    } catch (Exception unused) {
                        return;
                    }
                }
                Locale e10 = b.f27147a.e(context);
                if (string != null) {
                    if (s.W(string.toLowerCase(e10), ".", false, 2, (Object) null)) {
                        typeface = Typeface.createFromAsset(context.getAssets(), string);
                    } else {
                        typeface = Typeface.create(string, textView.getTypeface().getStyle());
                    }
                    textView.setTypeface(typeface, textView.getTypeface().getStyle());
                    return;
                }
                throw new z("null cannot be cast to non-null type java.lang.String");
            }
        } catch (Throwable th2) {
            obtainStyledAttributes.recycle();
            throw th2;
        }
    }
}
