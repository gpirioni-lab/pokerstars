package com.sumsub.sns.core.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00042\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Lcom/sumsub/sns/core/data/model/t;", "Landroid/os/Parcelable;", "<init>", "()V", "a", "b", "c", "Lcom/sumsub/sns/core/data/model/t$b;", "Lcom/sumsub/sns/core/data/model/t$c;", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public abstract class t implements Parcelable {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f34117a = new a((DefaultConstructorMarker) null);

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/t$a;", "", "", "EXTRA_RESULT", "Ljava/lang/String;", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private t() {
    }

    public /* synthetic */ t(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00132\u00020\u00012\u00020\u0002:\u0001\rB\u0011\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0012J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0016R\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0014"}, d2 = {"Lcom/sumsub/sns/core/data/model/t$c;", "Lcom/sumsub/sns/core/data/model/t;", "Landroid/os/Parcelable;", "Landroid/os/Parcel;", "parcel", "", "flags", "", "writeToParcel", "describeContents", "Lcom/sumsub/sns/core/data/model/SNSLivenessReason;", "c", "Lcom/sumsub/sns/core/data/model/SNSLivenessReason;", "a", "()Lcom/sumsub/sns/core/data/model/SNSLivenessReason;", "reason", "<init>", "(Lcom/sumsub/sns/core/data/model/SNSLivenessReason;)V", "(Landroid/os/Parcel;)V", "CREATOR", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class c extends t {
        @NotNull
        public static final a CREATOR = new a((DefaultConstructorMarker) null);
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final SNSLivenessReason f34122c;

        @Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u001f\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0005\u0010\t¨\u0006\f"}, d2 = {"Lcom/sumsub/sns/core/data/model/t$c$a;", "Landroid/os/Parcelable$Creator;", "Lcom/sumsub/sns/core/data/model/t$c;", "Landroid/os/Parcel;", "parcel", "a", "", "size", "", "(I)[Lcom/sumsub/sns/core/data/model/t$c;", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        public static final class a implements Parcelable.Creator<c> {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            /* renamed from: a */
            public c createFromParcel(@NotNull Parcel parcel) {
                return new c(parcel);
            }

            @NotNull
            /* renamed from: a */
            public c[] newArray(int i10) {
                return new c[i10];
            }
        }

        public c(@NotNull SNSLivenessReason sNSLivenessReason) {
            super((DefaultConstructorMarker) null);
            this.f34122c = sNSLivenessReason;
        }

        @NotNull
        public final SNSLivenessReason a() {
            return this.f34122c;
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeSerializable(this.f34122c);
        }

        public c(@NotNull Parcel parcel) {
            super((DefaultConstructorMarker) null);
            this.f34122c = (SNSLivenessReason) parcel.readSerializable();
        }
    }

    @Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000  2\u00020\u00012\u00020\u0002:\u0001\u001aB1\b\u0016\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u0016\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u001d\u0010\u001eB\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u001d\u0010\u001fJ\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0016R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u0017\u0010\u0016\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000b\u0010\u0015R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006!"}, d2 = {"Lcom/sumsub/sns/core/data/model/t$b;", "Lcom/sumsub/sns/core/data/model/t;", "Landroid/os/Parcelable;", "Landroid/os/Parcel;", "parcel", "", "flags", "", "writeToParcel", "describeContents", "", "c", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "id", "d", "type", "Lcom/sumsub/sns/core/data/model/SNSLivenessReason;", "e", "Lcom/sumsub/sns/core/data/model/SNSLivenessReason;", "()Lcom/sumsub/sns/core/data/model/SNSLivenessReason;", "reason", "Lcom/sumsub/sns/core/data/model/AnswerType;", "f", "Lcom/sumsub/sns/core/data/model/AnswerType;", "a", "()Lcom/sumsub/sns/core/data/model/AnswerType;", "answer", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/sumsub/sns/core/data/model/SNSLivenessReason;Ljava/lang/String;)V", "(Landroid/os/Parcel;)V", "CREATOR", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends t {
        @NotNull
        public static final a CREATOR = new a((DefaultConstructorMarker) null);

        /* renamed from: c  reason: collision with root package name */
        private final String f34118c;

        /* renamed from: d  reason: collision with root package name */
        private final String f34119d;
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        private final SNSLivenessReason f34120e;

        /* renamed from: f  reason: collision with root package name */
        private final AnswerType f34121f;

        @Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u001f\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0005\u0010\t¨\u0006\f"}, d2 = {"Lcom/sumsub/sns/core/data/model/t$b$a;", "Landroid/os/Parcelable$Creator;", "Lcom/sumsub/sns/core/data/model/t$b;", "Landroid/os/Parcel;", "parcel", "a", "", "size", "", "(I)[Lcom/sumsub/sns/core/data/model/t$b;", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        public static final class a implements Parcelable.Creator<b> {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            /* renamed from: a */
            public b createFromParcel(@NotNull Parcel parcel) {
                return new b(parcel);
            }

            @NotNull
            /* renamed from: a */
            public b[] newArray(int i10) {
                return new b[i10];
            }
        }

        public b(String str, String str2, @NotNull SNSLivenessReason sNSLivenessReason, String str3) {
            super((DefaultConstructorMarker) null);
            this.f34118c = str;
            this.f34119d = str2;
            this.f34120e = sNSLivenessReason;
            this.f34121f = AnswerType.Companion.a(str3);
        }

        @NotNull
        public final SNSLivenessReason c() {
            return this.f34120e;
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            String str;
            parcel.writeString(this.f34118c);
            parcel.writeString(this.f34119d);
            parcel.writeSerializable(this.f34120e);
            AnswerType answerType = this.f34121f;
            if (answerType != null) {
                str = answerType.getValue();
            } else {
                str = null;
            }
            parcel.writeString(str);
        }

        public b(@NotNull Parcel parcel) {
            super((DefaultConstructorMarker) null);
            this.f34118c = parcel.readString();
            this.f34119d = parcel.readString();
            this.f34120e = (SNSLivenessReason) parcel.readSerializable();
            this.f34121f = AnswerType.Companion.a(parcel.readString());
        }
    }
}
