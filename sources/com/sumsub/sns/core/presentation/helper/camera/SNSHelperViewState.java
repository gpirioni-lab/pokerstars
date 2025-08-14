package com.sumsub.sns.core.presentation.helper.camera;

import com.sumsub.sns.core.presentation.intro.SNSIntro;
import com.sumsub.sns.core.presentation.intro.SNSStepInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0001\u0003\u0006\u0007\b¨\u0006\t"}, d2 = {"Lcom/sumsub/sns/core/presentation/helper/camera/SNSHelperViewState;", "", "()V", "BriefDetails", "Intro", "InvalidValue", "Lcom/sumsub/sns/core/presentation/helper/camera/SNSHelperViewState$BriefDetails;", "Lcom/sumsub/sns/core/presentation/helper/camera/SNSHelperViewState$Intro;", "Lcom/sumsub/sns/core/presentation/helper/camera/SNSHelperViewState$InvalidValue;", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class SNSHelperViewState {

    @Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\b\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\u000f\u001a\u00020\n\u0012\u0006\u0010\u0011\u001a\u00020\n\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u0017\u0010\u0011\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u0012\u0010\u000eR\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/sumsub/sns/core/presentation/helper/camera/SNSHelperViewState$BriefDetails;", "Lcom/sumsub/sns/core/presentation/helper/camera/SNSHelperViewState;", "", "toString", "", "hashCode", "", "other", "", "equals", "", "title", "Ljava/lang/CharSequence;", "getTitle", "()Ljava/lang/CharSequence;", "brief", "getBrief", "details", "getDetails", "Lcom/sumsub/sns/core/presentation/intro/SNSStepInfo;", "stepInfo", "Lcom/sumsub/sns/core/presentation/intro/SNSStepInfo;", "getStepInfo", "()Lcom/sumsub/sns/core/presentation/intro/SNSStepInfo;", "countryCode", "Ljava/lang/String;", "getCountryCode", "()Ljava/lang/String;", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lcom/sumsub/sns/core/presentation/intro/SNSStepInfo;Ljava/lang/String;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
    public static final class BriefDetails extends SNSHelperViewState {
        @NotNull
        private final CharSequence brief;
        private final String countryCode;
        @NotNull
        private final CharSequence details;
        @NotNull
        private final SNSStepInfo stepInfo;
        @NotNull
        private final CharSequence title;

        public BriefDetails(@NotNull CharSequence charSequence, @NotNull CharSequence charSequence2, @NotNull CharSequence charSequence3, @NotNull SNSStepInfo sNSStepInfo, String str) {
            super((DefaultConstructorMarker) null);
            this.title = charSequence;
            this.brief = charSequence2;
            this.details = charSequence3;
            this.stepInfo = sNSStepInfo;
            this.countryCode = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BriefDetails)) {
                return false;
            }
            BriefDetails briefDetails = (BriefDetails) obj;
            return Intrinsics.a(this.title, briefDetails.title) && Intrinsics.a(this.brief, briefDetails.brief) && Intrinsics.a(this.details, briefDetails.details) && Intrinsics.a(this.stepInfo, briefDetails.stepInfo) && Intrinsics.a(this.countryCode, briefDetails.countryCode);
        }

        @NotNull
        public final CharSequence getBrief() {
            return this.brief;
        }

        public final String getCountryCode() {
            return this.countryCode;
        }

        @NotNull
        public final CharSequence getDetails() {
            return this.details;
        }

        @NotNull
        public final SNSStepInfo getStepInfo() {
            return this.stepInfo;
        }

        @NotNull
        public final CharSequence getTitle() {
            return this.title;
        }

        public int hashCode() {
            int hashCode = ((((((this.title.hashCode() * 31) + this.brief.hashCode()) * 31) + this.details.hashCode()) * 31) + this.stepInfo.hashCode()) * 31;
            String str = this.countryCode;
            return hashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "BriefDetails(title=" + this.title + ", brief=" + this.brief + ", details=" + this.details + ", stepInfo=" + this.stepInfo + ", countryCode=" + this.countryCode + ')';
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/sumsub/sns/core/presentation/helper/camera/SNSHelperViewState$Intro;", "Lcom/sumsub/sns/core/presentation/helper/camera/SNSHelperViewState;", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/sumsub/sns/core/presentation/intro/SNSIntro;", "intro", "Lcom/sumsub/sns/core/presentation/intro/SNSIntro;", "getIntro", "()Lcom/sumsub/sns/core/presentation/intro/SNSIntro;", "countryCode", "Ljava/lang/String;", "getCountryCode", "()Ljava/lang/String;", "<init>", "(Lcom/sumsub/sns/core/presentation/intro/SNSIntro;Ljava/lang/String;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
    public static final class Intro extends SNSHelperViewState {
        private final String countryCode;
        @NotNull
        private final SNSIntro intro;

        public Intro(@NotNull SNSIntro sNSIntro, String str) {
            super((DefaultConstructorMarker) null);
            this.intro = sNSIntro;
            this.countryCode = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Intro)) {
                return false;
            }
            Intro intro2 = (Intro) obj;
            return Intrinsics.a(this.intro, intro2.intro) && Intrinsics.a(this.countryCode, intro2.countryCode);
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
            return hashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "Intro(intro=" + this.intro + ", countryCode=" + this.countryCode + ')';
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/sumsub/sns/core/presentation/helper/camera/SNSHelperViewState$InvalidValue;", "Lcom/sumsub/sns/core/presentation/helper/camera/SNSHelperViewState;", "()V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class InvalidValue extends SNSHelperViewState {
        @NotNull
        public static final InvalidValue INSTANCE = new InvalidValue();

        private InvalidValue() {
            super((DefaultConstructorMarker) null);
        }
    }

    private SNSHelperViewState() {
    }

    public /* synthetic */ SNSHelperViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
