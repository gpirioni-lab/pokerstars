package com.sumsub.sns.core.presentation.intro;

import android.content.Context;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.sumsub.sns.core.R$dimen;
import com.sumsub.sns.core.common.b0;
import com.sumsub.sns.core.common.h;
import com.sumsub.sns.core.data.source.extensions.a;
import com.sumsub.sns.core.presentation.base.adapter.SNSDocumentItem;
import com.sumsub.sns.core.presentation.base.adapter.SNSDocumentListAdapter;
import com.sumsub.sns.core.presentation.helper.ThemeHelper;
import com.sumsub.sns.core.theme.SNSMetricElement;
import com.sumsub.sns.core.theme.SNSThemeMetric$TextAlignment;
import com.sumsub.sns.core.theme.d;
import com.sumsub.sns.core.widget.SNSH1TextView;
import com.sumsub.sns.core.widget.SNSIntroItemView;
import com.sumsub.sns.core.widget.SNSIntroLivenessItemView;
import com.sumsub.sns.core.widget.SNSStepState;
import com.sumsub.sns.core.widget.SNSStepStateKt;
import com.sumsub.sns.core.widget.SNSSubtitle2TextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0017\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\t\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J&\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nJ\u0006\u0010\u000f\u001a\u00020\u000eJ\u0006\u0010\u0011\u001a\u00020\u0010R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/sumsub/sns/core/presentation/intro/SNSIntroHelper;", "", "Landroid/content/Context;", "context", "Landroid/view/View;", "getTitle", "getSubtitle", "getSingleIntro", "getDoIntro", "getDontIntro", "", "Lcom/sumsub/sns/core/presentation/base/adapter/SNSDocumentItem;", "documentList", "getContent", "Landroid/text/Spanned;", "getButtonText", "", "hasResources", "Lcom/sumsub/sns/core/data/source/extensions/a;", "extensionProvider", "Lcom/sumsub/sns/core/data/source/extensions/a;", "Lcom/sumsub/sns/core/presentation/intro/SNSIntro;", "intro", "Lcom/sumsub/sns/core/presentation/intro/SNSIntro;", "<init>", "(Lcom/sumsub/sns/core/data/source/extensions/a;Lcom/sumsub/sns/core/presentation/intro/SNSIntro;)V", "Companion", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public final class SNSIntroHelper {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @NotNull
    private final a extensionProvider;
    @NotNull
    private final SNSIntro intro;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lcom/sumsub/sns/core/presentation/intro/SNSIntroHelper$Companion;", "", "()V", "Instructions", "IntroScene", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {

        @Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/sumsub/sns/core/presentation/intro/SNSIntroHelper$Companion$Instructions;", "", "", "toString", "", "hashCode", "other", "", "equals", "Lcom/sumsub/sns/core/presentation/intro/SNSIntro;", "intro", "Lcom/sumsub/sns/core/presentation/intro/SNSIntro;", "getIntro", "()Lcom/sumsub/sns/core/presentation/intro/SNSIntro;", "countryCode", "Ljava/lang/String;", "getCountryCode", "()Ljava/lang/String;", "cancelOnBackPressed", "Z", "getCancelOnBackPressed", "()Z", "<init>", "(Lcom/sumsub/sns/core/presentation/intro/SNSIntro;Ljava/lang/String;Z)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
        public static final class Instructions {
            private final boolean cancelOnBackPressed;
            private final String countryCode;
            @NotNull
            private final SNSIntro intro;

            public Instructions(@NotNull SNSIntro sNSIntro, String str, boolean z10) {
                this.intro = sNSIntro;
                this.countryCode = str;
                this.cancelOnBackPressed = z10;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Instructions)) {
                    return false;
                }
                Instructions instructions = (Instructions) obj;
                return Intrinsics.a(this.intro, instructions.intro) && Intrinsics.a(this.countryCode, instructions.countryCode) && this.cancelOnBackPressed == instructions.cancelOnBackPressed;
            }

            public final boolean getCancelOnBackPressed() {
                return this.cancelOnBackPressed;
            }

            public final String getCountryCode() {
                return this.countryCode;
            }

            @NotNull
            public final SNSIntro getIntro() {
                return this.intro;
            }

            public int hashCode() {
                int hashCode = this.intro.hashCode() * 31;
                String str = this.countryCode;
                int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
                boolean z10 = this.cancelOnBackPressed;
                if (z10) {
                    z10 = true;
                }
                return hashCode2 + (z10 ? 1 : 0);
            }

            @NotNull
            public String toString() {
                return "Instructions(intro=" + this.intro + ", countryCode=" + this.countryCode + ", cancelOnBackPressed=" + this.cancelOnBackPressed + ')';
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, d2 = {"Lcom/sumsub/sns/core/presentation/intro/SNSIntroHelper$Companion$IntroScene;", "", "sceneName", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getSceneName", "()Ljava/lang/String;", "FACESCAN", "VIDEOSELFIE", "PHOTOSELFIE", "SCAN_FRONTSIDE", "SCAN_BACKSIDE", "DATA", "CONFIRMATION", "QUESTIONNAIRE", "VIDEO_IDENT", "GEO", "MRTD_PREPARING", "MRTD_SCANNING", "MRTD_SCANNED", "MRTD_FAILED", "PORTRAIT_SELFIE", "EKYC", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public enum IntroScene {
            FACESCAN("facescan"),
            VIDEOSELFIE("videoSelfie"),
            PHOTOSELFIE("photoSelfie"),
            SCAN_FRONTSIDE("scan_frontSide"),
            SCAN_BACKSIDE("scan_backSide"),
            DATA("data"),
            CONFIRMATION("confirmation"),
            QUESTIONNAIRE("questionnaire"),
            VIDEO_IDENT("videoident"),
            GEO("geolocation"),
            MRTD_PREPARING("mrtd_preparing"),
            MRTD_SCANNING("mrtd_scanning"),
            MRTD_SCANNED("mrtd_scanned"),
            MRTD_FAILED("mrtd_failed"),
            PORTRAIT_SELFIE("portraitSelfie"),
            EKYC("ekyc");
            
            @NotNull
            private final String sceneName;

            private IntroScene(String str) {
                this.sceneName = str;
            }

            @NotNull
            public final String getSceneName() {
                return this.sceneName;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public SNSIntroHelper(@NotNull a aVar, @NotNull SNSIntro sNSIntro) {
        this.extensionProvider = aVar;
        this.intro = sNSIntro;
    }

    public static /* synthetic */ List getContent$default(SNSIntroHelper sNSIntroHelper, Context context, List list, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            list = null;
        }
        return sNSIntroHelper.getContent(context, list);
    }

    private final View getDoIntro(Context context) {
        SNSIntroItem doIntro = this.intro.getScreenInfo().getDoIntro();
        if (doIntro == null) {
            return null;
        }
        SNSIntroItemView sNSIntroItemView = new SNSIntroItemView(context, (AttributeSet) null, 0, 0, 14, (DefaultConstructorMarker) null);
        sNSIntroItemView.setTitle(h.a((CharSequence) doIntro.getTitle(), context));
        sNSIntroItemView.setSubtitle(h.a((CharSequence) doIntro.getSubTitle(), context));
        sNSIntroItemView.setIconStart(b0.f33428a.getIconHandler().onResolveIcon(context, doIntro.getIconKey()));
        SNSStepStateKt.setSnsStepState(sNSIntroItemView, SNSStepState.APPROVED);
        return sNSIntroItemView;
    }

    private final View getDontIntro(Context context) {
        SNSIntroItem doNotIntro = this.intro.getScreenInfo().getDoNotIntro();
        if (doNotIntro == null) {
            return null;
        }
        SNSIntroItemView sNSIntroItemView = new SNSIntroItemView(context, (AttributeSet) null, 0, 0, 14, (DefaultConstructorMarker) null);
        sNSIntroItemView.setTitle(h.a((CharSequence) doNotIntro.getTitle(), context));
        sNSIntroItemView.setSubtitle(h.a((CharSequence) doNotIntro.getSubTitle(), context));
        sNSIntroItemView.setIconStart(b0.f33428a.getIconHandler().onResolveIcon(context, doNotIntro.getIconKey()));
        SNSStepStateKt.setSnsStepState(sNSIntroItemView, SNSStepState.REJECTED);
        return sNSIntroItemView;
    }

    private final View getSingleIntro(Context context) {
        SNSIntroItem singleIntro = this.intro.getScreenInfo().getSingleIntro();
        if (singleIntro == null) {
            return null;
        }
        SNSIntroLivenessItemView sNSIntroLivenessItemView = new SNSIntroLivenessItemView(context, (AttributeSet) null, 0, 0, 14, (DefaultConstructorMarker) null);
        sNSIntroLivenessItemView.setTitle(h.a((CharSequence) singleIntro.getTitle(), context));
        sNSIntroLivenessItemView.setSubtitle(h.a((CharSequence) singleIntro.getSubTitle(), context));
        sNSIntroLivenessItemView.setIconStart(b0.f33428a.getIconHandler().onResolveIcon(context, singleIntro.getIconKey()));
        return sNSIntroLivenessItemView;
    }

    private final View getSubtitle(Context context) {
        boolean z10;
        String str;
        String subTitle = this.intro.getScreenInfo().getSubTitle();
        if (subTitle.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        SNSSubtitle2TextView sNSSubtitle2TextView = null;
        if (!z10) {
            subTitle = null;
        }
        if (subTitle != null) {
            sNSSubtitle2TextView = new SNSSubtitle2TextView(context, (AttributeSet) null, 0, 0, 14, (DefaultConstructorMarker) null);
            sNSSubtitle2TextView.setText(h.a((CharSequence) subTitle, context));
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.sns_margin_small);
            sNSSubtitle2TextView.setPadding(dimensionPixelSize, 0, dimensionPixelSize, dimensionPixelSize);
            ThemeHelper themeHelper = ThemeHelper.INSTANCE;
            d customTheme = themeHelper.getCustomTheme();
            if (customTheme == null || (str = themeHelper.getMetricStyle(customTheme, SNSMetricElement.SCREEN_HEADER_ALIGNMENT)) == null) {
                str = SNSThemeMetric$TextAlignment.CENTER.getValue();
            }
            themeHelper.applyThemeGravity(sNSSubtitle2TextView, str);
        }
        return sNSSubtitle2TextView;
    }

    private final View getTitle(Context context) {
        boolean z10;
        String str;
        String title = this.intro.getScreenInfo().getTitle();
        if (title.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        SNSH1TextView sNSH1TextView = null;
        if (!z10) {
            title = null;
        }
        if (title != null) {
            sNSH1TextView = new SNSH1TextView(context, (AttributeSet) null, 0, 0, 14, (DefaultConstructorMarker) null);
            sNSH1TextView.setText(h.a((CharSequence) title, context));
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.sns_margin_small);
            sNSH1TextView.setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
            ThemeHelper themeHelper = ThemeHelper.INSTANCE;
            d customTheme = themeHelper.getCustomTheme();
            if (customTheme == null || (str = themeHelper.getMetricStyle(customTheme, SNSMetricElement.SCREEN_HEADER_ALIGNMENT)) == null) {
                str = SNSThemeMetric$TextAlignment.CENTER.getValue();
            }
            themeHelper.applyThemeGravity(sNSH1TextView, str);
        }
        return sNSH1TextView;
    }

    @NotNull
    public final Spanned getButtonText() {
        a aVar = this.extensionProvider;
        String buttonText = this.intro.getScreenInfo().getButtonText();
        if (buttonText == null) {
            buttonText = "";
        }
        return aVar.a(buttonText);
    }

    @NotNull
    public final List<View> getContent(@NotNull Context context, List<? extends SNSDocumentItem> list) {
        if (list != null) {
            RecyclerView recyclerView = new RecyclerView(context);
            SNSDocumentListAdapter sNSDocumentListAdapter = new SNSDocumentListAdapter(new SNSIntroHelper$getContent$1());
            sNSDocumentListAdapter.setResources(list);
            recyclerView.setAdapter(sNSDocumentListAdapter);
            recyclerView.setLayoutManager(new LinearLayoutManager(context));
            return r.o(getTitle(context), getSubtitle(context), recyclerView);
        }
        return r.o(getTitle(context), getSubtitle(context), getSingleIntro(context), getDoIntro(context), getDontIntro(context));
    }

    public final boolean hasResources() {
        boolean z10;
        if (b0.f33428a.getInstructionsViewHandler() == null) {
            if (this.intro.getScreenInfo().getTitle().length() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return true;
            }
            return false;
        }
        return true;
    }
}
