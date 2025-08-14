package com.sumsub.sns.core.presentation.intro;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u001a\u0010\u001bJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\n\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/sumsub/sns/core/presentation/intro/SNSIntro;", "Landroid/os/Parcelable;", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "Lcom/sumsub/sns/core/presentation/intro/SNSStepInfo;", "stepInfo", "Lcom/sumsub/sns/core/presentation/intro/SNSStepInfo;", "getStepInfo", "()Lcom/sumsub/sns/core/presentation/intro/SNSStepInfo;", "Lcom/sumsub/sns/core/presentation/intro/SNSIntroScreenInfo;", "screenInfo", "Lcom/sumsub/sns/core/presentation/intro/SNSIntroScreenInfo;", "getScreenInfo", "()Lcom/sumsub/sns/core/presentation/intro/SNSIntroScreenInfo;", "<init>", "(Lcom/sumsub/sns/core/presentation/intro/SNSStepInfo;Lcom/sumsub/sns/core/presentation/intro/SNSIntroScreenInfo;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public final class SNSIntro implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<SNSIntro> CREATOR = new Creator();
    @NotNull
    private final SNSIntroScreenInfo screenInfo;
    @NotNull
    private final SNSStepInfo stepInfo;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SNSIntro> {
        @NotNull
        public final SNSIntro createFromParcel(@NotNull Parcel parcel) {
            return new SNSIntro(SNSStepInfo.CREATOR.createFromParcel(parcel), SNSIntroScreenInfo.CREATOR.createFromParcel(parcel));
        }

        @NotNull
        public final SNSIntro[] newArray(int i10) {
            return new SNSIntro[i10];
        }
    }

    public SNSIntro(@NotNull SNSStepInfo sNSStepInfo, @NotNull SNSIntroScreenInfo sNSIntroScreenInfo) {
        this.stepInfo = sNSStepInfo;
        this.screenInfo = sNSIntroScreenInfo;
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SNSIntro)) {
            return false;
        }
        SNSIntro sNSIntro = (SNSIntro) obj;
        return Intrinsics.a(this.stepInfo, sNSIntro.stepInfo) && Intrinsics.a(this.screenInfo, sNSIntro.screenInfo);
    }

    @NotNull
    public final SNSIntroScreenInfo getScreenInfo() {
        return this.screenInfo;
    }

    @NotNull
    public final SNSStepInfo getStepInfo() {
        return this.stepInfo;
    }

    public int hashCode() {
        return (this.stepInfo.hashCode() * 31) + this.screenInfo.hashCode();
    }

    @NotNull
    public String toString() {
        return "SNSIntro(stepInfo=" + this.stepInfo + ", screenInfo=" + this.screenInfo + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        this.stepInfo.writeToParcel(parcel, i10);
        this.screenInfo.writeToParcel(parcel, i10);
    }
}
