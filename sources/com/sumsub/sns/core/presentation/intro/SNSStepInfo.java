package com.sumsub.sns.core.presentation.intro;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\n\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013¨\u0006\u001a"}, d2 = {"Lcom/sumsub/sns/core/presentation/intro/SNSStepInfo;", "Landroid/os/Parcelable;", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "step", "Ljava/lang/String;", "getStep", "()Ljava/lang/String;", "scene", "getScene", "documentType", "getDocumentType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public final class SNSStepInfo implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<SNSStepInfo> CREATOR = new Creator();
    private final String documentType;
    @NotNull
    private final String scene;
    @NotNull
    private final String step;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SNSStepInfo> {
        @NotNull
        public final SNSStepInfo createFromParcel(@NotNull Parcel parcel) {
            return new SNSStepInfo(parcel.readString(), parcel.readString(), parcel.readString());
        }

        @NotNull
        public final SNSStepInfo[] newArray(int i10) {
            return new SNSStepInfo[i10];
        }
    }

    public SNSStepInfo(@NotNull String str, @NotNull String str2, String str3) {
        this.step = str;
        this.scene = str2;
        this.documentType = str3;
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SNSStepInfo)) {
            return false;
        }
        SNSStepInfo sNSStepInfo = (SNSStepInfo) obj;
        return Intrinsics.a(this.step, sNSStepInfo.step) && Intrinsics.a(this.scene, sNSStepInfo.scene) && Intrinsics.a(this.documentType, sNSStepInfo.documentType);
    }

    public final String getDocumentType() {
        return this.documentType;
    }

    @NotNull
    public final String getScene() {
        return this.scene;
    }

    @NotNull
    public final String getStep() {
        return this.step;
    }

    public int hashCode() {
        int hashCode = ((this.step.hashCode() * 31) + this.scene.hashCode()) * 31;
        String str = this.documentType;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "SNSStepInfo(step=" + this.step + ", scene=" + this.scene + ", documentType=" + this.documentType + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        parcel.writeString(this.step);
        parcel.writeString(this.scene);
        parcel.writeString(this.documentType);
    }
}
