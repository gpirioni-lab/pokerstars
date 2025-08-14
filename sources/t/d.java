package t;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.widget.TextView;
import androidx.core.view.n0;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import java.util.regex.Pattern;
import kotlin.Metadata;
import m.a;
import n.k;
import org.jetbrains.annotations.NotNull;
import r.c;
import r.m;
import r.o;
import r.v;

@Metadata(d1 = {"\u0000V\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u001a0\u0010\u0005\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u001a\u0014\u0010\f\u001a\u00020\u0001*\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0007\u001a\u001e\u0010\u000e\u001a\u00020\u0001*\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u001a\u0014\u0010\u0012\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0007\u001a\u001a\u0010\u0014\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0011\u001a.\u0010\u0017\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u001a\u001c\u0010\u001d\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u001a4\u0010 \u001a\u00020\u0001*\u00020\u00022\u0006\u0010!\u001a\u00020\"2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010#\u001a\u00020$\u001a.\u0010 \u001a\u00020\u0001*\u00020\u00022\u0006\u0010!\u001a\u00020\"2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010%\u001a\u00020$2\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u001a\u0014\u0010&\u001a\u00020\u0001*\u00020\u00022\b\u0010'\u001a\u0004\u0018\u00010\u0007\u001a\u0014\u0010(\u001a\u00020\u0001*\u00020\u00022\b\u0010)\u001a\u0004\u0018\u00010\u0007¨\u0006*"}, d2 = {"applyLinkUnderline", "", "Landroid/widget/TextView;", "globalUIProperty", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/OTGlobalUIProperty;", "applyTextPropertyFromButtonRules", "textColor", "", "buttonProperty", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/ButtonProperty;", "otConfiguration", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "renderHtmlText", "html", "setAdditionalDescText", "text", "visibility", "", "setCustomActionDescriptionForLink", "actionDescription", "setGravity", "layoutDirection", "textAlignment", "setLinkViewProperty", "linkProperty", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/LinkProperty;", "otGlobalUIProperty", "bannerData", "Lcom/onetrust/otpublishers/headless/UI/DataModels/BannerData;", "setOTTypeFace", "titleFontProperty", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/FontProperty;", "setProperty", "titleProperty", "Lcom/onetrust/otpublishers/headless/UI/UIProperty/TextProperty;", "applyingText", "", "isTitle", "setTextAlignmentIfNotNullOrEmpty", "alignment", "setTextSizeIfNotNullOrEmpty", "size", "OTPublishersHeadlessSDK_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class d {
    public static final void a(@NotNull TextView textView, String str) {
        boolean z10;
        String str2;
        Spanned spanned;
        if (str == null || str.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            OTLogger.a(3, "UIUtils", "renderHtmlText called with 'null' text content.");
            return;
        }
        Pattern compile = Pattern.compile(".*\\<[^>]+>.*", 32);
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        if (!compile.matcher(str2).matches()) {
            textView.setText(str);
            return;
        }
        OTLogger.a(3, "UIUtils", "Rendering html content");
        Context context = textView.getContext();
        if (Build.VERSION.SDK_INT >= 24) {
            spanned = Html.fromHtml(str, 0);
        } else {
            spanned = Html.fromHtml(str, (Html.ImageGetter) null, new k.a());
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spanned);
        for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, spanned.length(), URLSpan.class)) {
            spannableStringBuilder.setSpan(new b(context, uRLSpan), spannableStringBuilder.getSpanStart(uRLSpan), spannableStringBuilder.getSpanEnd(uRLSpan), spannableStringBuilder.getSpanFlags(uRLSpan));
            spannableStringBuilder.removeSpan(uRLSpan);
        }
        textView.setText(spannableStringBuilder);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public static void b(TextView textView, c cVar, String str, OTConfiguration oTConfiguration, boolean z10, int i10) {
        boolean z11;
        String str2 = null;
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            oTConfiguration = null;
        }
        if ((i10 & 8) != 0) {
            z10 = true;
        }
        m mVar = cVar.f13999a;
        d(textView, mVar, oTConfiguration);
        h(textView, mVar.f14060b);
        if (z10) {
            textView.setText(cVar.f14003e);
        }
        String str3 = cVar.f14001c;
        if (str3 == null || str3.length() == 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z11) {
            str2 = str3;
        }
        if (str2 != null) {
            str = str2;
        }
        textView.setTextColor(Color.parseColor(str));
        g(textView, cVar.f14000b);
    }

    public static final void c(@NotNull TextView textView, @NotNull c cVar, String str, boolean z10, OTConfiguration oTConfiguration) {
        boolean z11;
        m mVar = cVar.f13999a;
        d(textView, mVar, oTConfiguration);
        h(textView, mVar.f14060b);
        g(textView, cVar.f14000b);
        if (str == null || str.length() == 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z11) {
            textView.setTextColor(Color.parseColor(str));
        }
        n0.w0(textView, z10);
    }

    public static final void d(@NotNull TextView textView, @NotNull m mVar, OTConfiguration oTConfiguration) {
        boolean z10;
        Typeface typeface;
        Typeface typeface2;
        Typeface otTypeFaceMap;
        String str = mVar.f14062d;
        boolean z11 = false;
        if (str == null || str.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 || oTConfiguration == null || (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) == null) {
            int i10 = mVar.f14061c;
            if (i10 == -1 && (typeface2 = textView.getTypeface()) != null) {
                i10 = typeface2.getStyle();
            }
            String str2 = mVar.f14059a;
            if (str2 == null || str2.length() == 0) {
                z11 = true;
            }
            if (!z11) {
                typeface = Typeface.create(mVar.f14059a, i10);
            } else {
                typeface = Typeface.create(textView.getTypeface(), i10);
            }
            textView.setTypeface(typeface);
            return;
        }
        textView.setTypeface(otTypeFaceMap);
    }

    public static final void e(@NotNull TextView textView, @NotNull o oVar, v vVar, @NotNull a aVar, OTConfiguration oTConfiguration) {
        boolean z10;
        String str;
        boolean z11;
        c cVar = oVar.f14064a;
        String str2 = aVar.f12128l;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = cVar.f14001c;
        if (str3 == null || str3.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        String str4 = null;
        if (!(!z10)) {
            str3 = null;
        }
        if (str3 == null) {
            if (vVar != null) {
                str = vVar.f14110b;
            } else {
                str = null;
            }
            if (str == null || str.length() == 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (true ^ z11) {
                str4 = str;
            }
            if (str4 != null) {
                str2 = str4;
            }
        } else {
            str2 = str3;
        }
        c(textView, cVar, str2, false, oTConfiguration);
        f(textView, vVar);
    }

    public static final void f(@NotNull TextView textView, v vVar) {
        if (vVar == null || vVar.f14109a) {
            textView.setPaintFlags(textView.getPaintFlags() | 8);
        }
    }

    public static final void g(@NotNull TextView textView, String str) {
        boolean z10;
        boolean z11 = false;
        if (str == null || str.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            if ((textView.getContext().getApplicationInfo().flags & 4194304) != 0) {
                z11 = true;
            }
            if (!z11) {
                int layoutDirection = textView.getContext().getResources().getConfiguration().getLayoutDirection();
                int parseInt = Integer.parseInt(str);
                int i10 = 8388613;
                int i11 = 8388611;
                if (layoutDirection != 1) {
                    i10 = 8388611;
                    i11 = 8388613;
                }
                if (parseInt == 2) {
                    textView.setGravity(3);
                } else if (parseInt == 3) {
                    textView.setGravity(5);
                } else if (parseInt == 4) {
                    textView.setGravity(1);
                } else if (parseInt == 5) {
                    textView.setGravity(i10);
                } else if (parseInt == 6) {
                    textView.setGravity(i11);
                }
            } else {
                textView.setTextAlignment(Integer.parseInt(str));
            }
        }
    }

    public static final void h(@NotNull TextView textView, String str) {
        if (!(str == null || str.length() == 0)) {
            textView.setTextSize(Float.parseFloat(str));
        }
    }
}
