package com.sumsub.sns.core.presentation.helper;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import com.sumsub.sns.core.common.b0;
import com.sumsub.sns.core.common.h;
import com.sumsub.sns.core.theme.ImageElementName;
import com.sumsub.sns.core.theme.SNSColorElement;
import com.sumsub.sns.core.theme.SNSCustomizationTheme;
import com.sumsub.sns.core.theme.SNSJsonCustomization;
import com.sumsub.sns.core.theme.SNSMetricElement;
import com.sumsub.sns.core.theme.SNSThemeMetric$TextAlignment;
import com.sumsub.sns.core.theme.SNSTypographyElement;
import com.sumsub.sns.core.theme.b;
import com.sumsub.sns.core.theme.d;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b(\u0010)J\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J#\u0010\t\u001a\u0004\u0018\u00010\b*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u0004\u0018\u00010\r*\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0014\u0010\u0011\u001a\u0004\u0018\u00010\u0010*\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bJ\u0014\u0010\u0013\u001a\u0004\u0018\u00010\u0012*\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bJ\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0002*\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0004J\u0012\u0010\u001b\u001a\u00020\u001a*\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0010J\u001b\u0010\u001d\u001a\u0004\u0018\u00010\b*\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u0004\u0018\u00010\r2\u0006\u0010\u001f\u001a\u00020\u000b¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001f\u001a\u00020\u000bJ\u0010\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010#\u001a\u00020\u0010R\u0015\u0010&\u001a\u00020\u0006*\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006*"}, d2 = {"Lcom/sumsub/sns/core/presentation/helper/ThemeHelper;", "", "Lcom/sumsub/sns/core/theme/d;", "getCustomTheme", "Lcom/sumsub/sns/core/theme/SNSColorElement;", "color", "", "isDark", "", "getColor", "(Lcom/sumsub/sns/core/theme/d;Lcom/sumsub/sns/core/theme/SNSColorElement;Z)Ljava/lang/Integer;", "Lcom/sumsub/sns/core/theme/SNSMetricElement;", "name", "", "getMetricDimension", "(Lcom/sumsub/sns/core/theme/d;Lcom/sumsub/sns/core/theme/SNSMetricElement;)Ljava/lang/Float;", "", "getMetricStyle", "Lcom/sumsub/sns/core/theme/b$e;", "getMetricSize", "Landroid/widget/TextView;", "Lcom/sumsub/sns/core/theme/SNSTypographyElement;", "typographyElementName", "colorElementName", "applyTheme", "alignment", "", "applyThemeGravity", "Landroid/view/View;", "getThemeColor", "(Landroid/view/View;Lcom/sumsub/sns/core/theme/SNSColorElement;)Ljava/lang/Integer;", "metric", "getThemeMetricDimension", "(Lcom/sumsub/sns/core/theme/SNSMetricElement;)Ljava/lang/Float;", "getThemeMetricSize", "key", "Landroid/graphics/drawable/Drawable;", "getImageForIconHandler", "isDarkTheme", "(Landroid/view/View;)Z", "<init>", "()V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public final class ThemeHelper {
    @NotNull
    public static final ThemeHelper INSTANCE = new ThemeHelper();

    private ThemeHelper() {
    }

    public final d applyTheme(@NotNull TextView textView, @NotNull SNSTypographyElement sNSTypographyElement, @NotNull SNSColorElement sNSColorElement) {
        b.g gVar;
        d customTheme = getCustomTheme();
        if (customTheme == null) {
            return null;
        }
        Map<String, b.g> d10 = customTheme.d();
        if (!(d10 == null || (gVar = d10.get(sNSTypographyElement.getValue())) == null)) {
            Typeface h10 = gVar.h();
            if (h10 != null) {
                textView.setTypeface(h10);
            }
            textView.setTextSize((float) gVar.g());
        }
        ThemeHelper themeHelper = INSTANCE;
        Integer color = themeHelper.getColor(customTheme, sNSColorElement, themeHelper.isDarkTheme(textView));
        if (color != null) {
            textView.setTextColor(color.intValue());
        }
        Integer color2 = themeHelper.getColor(customTheme, SNSColorElement.CONTENT_LINK, themeHelper.isDarkTheme(textView));
        if (color2 == null) {
            return customTheme;
        }
        textView.setLinkTextColor(color2.intValue());
        return customTheme;
    }

    public final void applyThemeGravity(@NotNull TextView textView, @NotNull String str) {
        if (Intrinsics.a(str, SNSThemeMetric$TextAlignment.LEFT.getValue())) {
            textView.setGravity(8388611);
        } else if (Intrinsics.a(str, SNSThemeMetric$TextAlignment.RIGHT.getValue())) {
            textView.setGravity(8388613);
        } else if (Intrinsics.a(str, SNSThemeMetric$TextAlignment.CENTER.getValue())) {
            textView.setGravity(17);
        }
    }

    public final Integer getColor(@NotNull d dVar, @NotNull SNSColorElement sNSColorElement, boolean z10) {
        b.a aVar;
        Map<String, b.a> a10 = dVar.a();
        if (a10 == null || (aVar = a10.get(sNSColorElement.getValue())) == null) {
            return null;
        }
        return z10 ? aVar.c() : aVar.d();
    }

    public final d getCustomTheme() {
        SNSJsonCustomization customization = b0.f33428a.getCustomization();
        SNSCustomizationTheme theme = customization != null ? customization.getTheme() : null;
        if (theme instanceof d) {
            return (d) theme;
        }
        return null;
    }

    public final Drawable getImageForIconHandler(@NotNull String str) {
        b bVar;
        b.c cVar;
        Bitmap e10;
        b bVar2;
        b.d dVar;
        Map<String, b.c> b10;
        b.c cVar2;
        Bitmap e11;
        d customTheme = getCustomTheme();
        if (customTheme == null) {
            return null;
        }
        if (r.R(str, "DocType/", false, 2, (Object) null)) {
            String lowerCase = s.a1(str, "/", (String) null, 2, (Object) null).toLowerCase(Locale.ROOT);
            Map<String, b> b11 = customTheme.b();
            if (b11 != null) {
                bVar2 = b11.get(ImageElementName.VERIFICATION_STEP_ICONS.getValue());
            } else {
                bVar2 = null;
            }
            if (bVar2 instanceof b.d) {
                dVar = (b.d) bVar2;
            } else {
                dVar = null;
            }
            if (dVar == null || (b10 = dVar.b()) == null || (cVar2 = b10.get(lowerCase)) == null || (e11 = cVar2.e()) == null) {
                return null;
            }
            return new BitmapDrawable(e11);
        } else if (!r.R(str, "picture", false, 2, (Object) null) && !r.R(str, "icon", false, 2, (Object) null)) {
            return null;
        } else {
            Map<String, b> b12 = customTheme.b();
            if (b12 != null) {
                bVar = b12.get(str);
            } else {
                bVar = null;
            }
            if (bVar instanceof b.c) {
                cVar = (b.c) bVar;
            } else {
                cVar = null;
            }
            if (cVar == null || (e10 = cVar.e()) == null) {
                return null;
            }
            return new BitmapDrawable(e10);
        }
    }

    public final Float getMetricDimension(@NotNull d dVar, @NotNull SNSMetricElement sNSMetricElement) {
        b bVar;
        b.C0586b bVar2;
        Float b10;
        Map<String, b> c10 = dVar.c();
        if (c10 != null) {
            bVar = c10.get(sNSMetricElement.getValue());
        } else {
            bVar = null;
        }
        if (bVar instanceof b.C0586b) {
            bVar2 = (b.C0586b) bVar;
        } else {
            bVar2 = null;
        }
        if (bVar2 == null || (b10 = bVar2.b()) == null) {
            return null;
        }
        return Float.valueOf(b10.floatValue() * Resources.getSystem().getDisplayMetrics().scaledDensity);
    }

    public final b.e getMetricSize(@NotNull d dVar, @NotNull SNSMetricElement sNSMetricElement) {
        Map<String, b> c10 = dVar.c();
        b bVar = c10 != null ? c10.get(sNSMetricElement.getValue()) : null;
        if (bVar instanceof b.e) {
            return (b.e) bVar;
        }
        return null;
    }

    public final String getMetricStyle(@NotNull d dVar, @NotNull SNSMetricElement sNSMetricElement) {
        Map<String, b> c10 = dVar.c();
        b bVar = c10 != null ? c10.get(sNSMetricElement.getValue()) : null;
        b.f fVar = bVar instanceof b.f ? (b.f) bVar : null;
        if (fVar != null) {
            return fVar.b();
        }
        return null;
    }

    public final Integer getThemeColor(@NotNull View view, @NotNull SNSColorElement sNSColorElement) {
        d customTheme = getCustomTheme();
        if (customTheme != null) {
            return getColor(customTheme, sNSColorElement, isDarkTheme(view));
        }
        return null;
    }

    public final Float getThemeMetricDimension(@NotNull SNSMetricElement sNSMetricElement) {
        d customTheme = getCustomTheme();
        if (customTheme != null) {
            return getMetricDimension(customTheme, sNSMetricElement);
        }
        return null;
    }

    public final b.e getThemeMetricSize(@NotNull SNSMetricElement sNSMetricElement) {
        d customTheme = getCustomTheme();
        if (customTheme != null) {
            return getMetricSize(customTheme, sNSMetricElement);
        }
        return null;
    }

    public final boolean isDarkTheme(@NotNull View view) {
        return h.a(view.getResources().getConfiguration());
    }
}
