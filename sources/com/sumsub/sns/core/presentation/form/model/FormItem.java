package com.sumsub.sns.core.presentation.form.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.plaid.internal.f;
import com.sumsub.sns.core.common.h;
import com.sumsub.sns.core.data.model.remote.c;
import com.sumsub.sns.core.data.source.applicant.remote.g;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 (2\u00020\u0001:\u0012)(*+,-./0123456789Be\b\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\"\u001a\u00020\u0015¢\u0006\u0004\b&\u0010'J\u0006\u0010\u0003\u001a\u00020\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016X\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\u00020\t8\u0016X\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0016X\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\bR\"\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00108\u0016X\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0016\u001a\u00020\u00158\u0016X\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0016X\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR$\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0006\u001a\u0004\b\u001f\u0010\b\"\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020\u00158\u0016X\u0004¢\u0006\f\n\u0004\b\"\u0010\u0017\u001a\u0004\b\"\u0010\u0018R\u0011\u0010$\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b#\u0010\bR\u0011\u0010%\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b%\u0010\u0018\u0001\u0011:;<=>?@ABCDEFGHIJ¨\u0006K"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "Landroid/os/Parcelable;", "", "toShortString", "toString", "sectionId", "Ljava/lang/String;", "getSectionId", "()Ljava/lang/String;", "Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "item", "Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "getItem", "()Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "value", "getValue", "", "values", "Ljava/util/List;", "getValues", "()Ljava/util/List;", "", "isEnabled", "Z", "()Z", "", "error", "Ljava/lang/CharSequence;", "getError", "()Ljava/lang/CharSequence;", "condition", "getCondition", "setCondition", "(Ljava/lang/String;)V", "isMultivalued", "getFormItemId", "formItemId", "isRequired", "<init>", "(Ljava/lang/String;Lcom/sumsub/sns/core/data/source/applicant/remote/g;Ljava/lang/String;Ljava/util/List;ZLjava/lang/CharSequence;Ljava/lang/String;Z)V", "Companion", "Bool", "CountrySelect", "Date", "DateTime", "Description", "FileAttachment", "Hidden", "MultiFileAttachments", "MultiSelect", "Phone", "Section", "Select", "SelectDropdown", "Subtitle", "Text", "TextArea", "Title", "Lcom/sumsub/sns/core/presentation/form/model/FormItem$Bool;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem$CountrySelect;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem$Date;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem$DateTime;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem$Description;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem$FileAttachment;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem$Hidden;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem$MultiFileAttachments;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem$MultiSelect;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem$Phone;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem$Section;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem$Select;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem$SelectDropdown;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem$Subtitle;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem$Text;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem$TextArea;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem$Title;", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public abstract class FormItem implements Parcelable {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    private String condition;
    private final CharSequence error;
    private final boolean isEnabled;
    private final boolean isMultivalued;
    @NotNull
    private final g item;
    private final String sectionId;
    private final String value;
    private final List<String> values;

    @Metadata(bv = {}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\b\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b!\u0010\"J5\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\t\u0010\n\u001a\u00020\u0004HÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u0011\u001a\u00020\u000bHÖ\u0001J\u0019\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000bHÖ\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0016X\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016X\u0004¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/model/FormItem$Bool;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "item", "", "sectionId", "value", "", "error", "copy", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "getItem", "()Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "Ljava/lang/String;", "getSectionId", "()Ljava/lang/String;", "getValue", "Ljava/lang/CharSequence;", "getError", "()Ljava/lang/CharSequence;", "<init>", "(Lcom/sumsub/sns/core/data/source/applicant/remote/g;Ljava/lang/String;Ljava/lang/String;Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
    public static final class Bool extends FormItem {
        @NotNull
        public static final Parcelable.Creator<Bool> CREATOR = new Creator();
        private final CharSequence error;
        @NotNull
        private final g item;
        @NotNull
        private final String sectionId;
        private final String value;

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Bool> {
            @NotNull
            public final Bool createFromParcel(@NotNull Parcel parcel) {
                return new Bool((g) parcel.readParcelable(Bool.class.getClassLoader()), parcel.readString(), parcel.readString(), (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel));
            }

            @NotNull
            public final Bool[] newArray(int i10) {
                return new Bool[i10];
            }
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Bool(g gVar, String str, String str2, CharSequence charSequence, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(gVar, str, str2, (i10 & 8) != 0 ? null : charSequence);
        }

        public static /* synthetic */ Bool copy$default(Bool bool, g gVar, String str, String str2, CharSequence charSequence, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                gVar = bool.getItem();
            }
            if ((i10 & 2) != 0) {
                str = bool.getSectionId();
            }
            if ((i10 & 4) != 0) {
                str2 = bool.getValue();
            }
            if ((i10 & 8) != 0) {
                charSequence = bool.getError();
            }
            return bool.copy(gVar, str, str2, charSequence);
        }

        @NotNull
        public final Bool copy(@NotNull g gVar, @NotNull String str, String str2, CharSequence charSequence) {
            return new Bool(gVar, str, str2, charSequence);
        }

        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Bool)) {
                return false;
            }
            Bool bool = (Bool) obj;
            return Intrinsics.a(getItem(), bool.getItem()) && Intrinsics.a(getSectionId(), bool.getSectionId()) && Intrinsics.a(getValue(), bool.getValue()) && Intrinsics.a(getError(), bool.getError());
        }

        public CharSequence getError() {
            return this.error;
        }

        @NotNull
        public g getItem() {
            return this.item;
        }

        @NotNull
        public String getSectionId() {
            return this.sectionId;
        }

        public String getValue() {
            return this.value;
        }

        public int hashCode() {
            int i10 = 0;
            int hashCode = ((((getItem().hashCode() * 31) + getSectionId().hashCode()) * 31) + (getValue() == null ? 0 : getValue().hashCode())) * 31;
            if (getError() != null) {
                i10 = getError().hashCode();
            }
            return hashCode + i10;
        }

        @NotNull
        public String toString() {
            return "Bool(item=" + getItem() + ", sectionId=" + getSectionId() + ", value=" + getValue() + ", error=" + getError() + ')';
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeParcelable(this.item, i10);
            parcel.writeString(this.sectionId);
            parcel.writeString(this.value);
            TextUtils.writeToParcel(this.error, parcel, i10);
        }

        public Bool(@NotNull g gVar, @NotNull String str, String str2, CharSequence charSequence) {
            super(str, gVar, (String) null, (List) null, false, (CharSequence) null, (String) null, false, f.SDK_ASSET_ILLUSTRATION_ROUTING_NUMBER_CONFIRMED_CIRCLE_VALUE, (DefaultConstructorMarker) null);
            this.item = gVar;
            this.sectionId = str;
            this.value = str2;
            this.error = charSequence;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/model/FormItem$Companion;", "", "()V", "TYPE_SECTION", "", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\b\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b%\u0010&J?\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001J\t\u0010\f\u001a\u00020\u0004HÖ\u0001J\t\u0010\u000e\u001a\u00020\rHÖ\u0001J\u0013\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0012\u001a\u00020\rHÖ\u0001J\u0019\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\rHÖ\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0016X\u0004¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b!\u0010\u001dR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0016X\u0004¢\u0006\f\n\u0004\b\n\u0010\"\u001a\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/model/FormItem$Date;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "item", "", "sectionId", "", "onlyPastDates", "value", "", "error", "copy", "toString", "", "hashCode", "", "other", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "getItem", "()Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "Ljava/lang/String;", "getSectionId", "()Ljava/lang/String;", "Z", "getOnlyPastDates", "()Z", "getValue", "Ljava/lang/CharSequence;", "getError", "()Ljava/lang/CharSequence;", "<init>", "(Lcom/sumsub/sns/core/data/source/applicant/remote/g;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
    public static final class Date extends FormItem {
        @NotNull
        public static final Parcelable.Creator<Date> CREATOR = new Creator();
        private final CharSequence error;
        @NotNull
        private final g item;
        private final boolean onlyPastDates;
        @NotNull
        private final String sectionId;
        private final String value;

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Date> {
            @NotNull
            public final Date createFromParcel(@NotNull Parcel parcel) {
                return new Date((g) parcel.readParcelable(Date.class.getClassLoader()), parcel.readString(), parcel.readInt() != 0, parcel.readString(), (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel));
            }

            @NotNull
            public final Date[] newArray(int i10) {
                return new Date[i10];
            }
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Date(g gVar, String str, boolean z10, String str2, CharSequence charSequence, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(gVar, str, (i10 & 4) != 0 ? false : z10, str2, (i10 & 16) != 0 ? null : charSequence);
        }

        public static /* synthetic */ Date copy$default(Date date, g gVar, String str, boolean z10, String str2, CharSequence charSequence, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                gVar = date.getItem();
            }
            if ((i10 & 2) != 0) {
                str = date.getSectionId();
            }
            String str3 = str;
            if ((i10 & 4) != 0) {
                z10 = date.onlyPastDates;
            }
            boolean z11 = z10;
            if ((i10 & 8) != 0) {
                str2 = date.getValue();
            }
            String str4 = str2;
            if ((i10 & 16) != 0) {
                charSequence = date.getError();
            }
            return date.copy(gVar, str3, z11, str4, charSequence);
        }

        @NotNull
        public final Date copy(@NotNull g gVar, @NotNull String str, boolean z10, String str2, CharSequence charSequence) {
            return new Date(gVar, str, z10, str2, charSequence);
        }

        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Date)) {
                return false;
            }
            Date date = (Date) obj;
            return Intrinsics.a(getItem(), date.getItem()) && Intrinsics.a(getSectionId(), date.getSectionId()) && this.onlyPastDates == date.onlyPastDates && Intrinsics.a(getValue(), date.getValue()) && Intrinsics.a(getError(), date.getError());
        }

        public CharSequence getError() {
            return this.error;
        }

        @NotNull
        public g getItem() {
            return this.item;
        }

        public final boolean getOnlyPastDates() {
            return this.onlyPastDates;
        }

        @NotNull
        public String getSectionId() {
            return this.sectionId;
        }

        public String getValue() {
            return this.value;
        }

        public int hashCode() {
            int hashCode = ((getItem().hashCode() * 31) + getSectionId().hashCode()) * 31;
            boolean z10 = this.onlyPastDates;
            if (z10) {
                z10 = true;
            }
            int i10 = 0;
            int hashCode2 = (((hashCode + (z10 ? 1 : 0)) * 31) + (getValue() == null ? 0 : getValue().hashCode())) * 31;
            if (getError() != null) {
                i10 = getError().hashCode();
            }
            return hashCode2 + i10;
        }

        @NotNull
        public String toString() {
            return "Date(item=" + getItem() + ", sectionId=" + getSectionId() + ", onlyPastDates=" + this.onlyPastDates + ", value=" + getValue() + ", error=" + getError() + ')';
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeParcelable(this.item, i10);
            parcel.writeString(this.sectionId);
            parcel.writeInt(this.onlyPastDates ? 1 : 0);
            parcel.writeString(this.value);
            TextUtils.writeToParcel(this.error, parcel, i10);
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public Date(@NotNull g gVar, @NotNull String str, boolean z10, String str2, CharSequence charSequence) {
            super(str, gVar, (String) null, (List) null, false, (CharSequence) null, (String) null, false, f.SDK_ASSET_ILLUSTRATION_ROUTING_NUMBER_CONFIRMED_CIRCLE_VALUE, (DefaultConstructorMarker) null);
            this.item = gVar;
            this.sectionId = str;
            this.onlyPastDates = z10;
            this.value = str2;
            this.error = charSequence;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\b\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b!\u0010\"J5\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\t\u0010\n\u001a\u00020\u0004HÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u0011\u001a\u00020\u000bHÖ\u0001J\u0019\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000bHÖ\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0016X\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016X\u0004¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/model/FormItem$DateTime;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "item", "", "sectionId", "value", "", "error", "copy", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "getItem", "()Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "Ljava/lang/String;", "getSectionId", "()Ljava/lang/String;", "getValue", "Ljava/lang/CharSequence;", "getError", "()Ljava/lang/CharSequence;", "<init>", "(Lcom/sumsub/sns/core/data/source/applicant/remote/g;Ljava/lang/String;Ljava/lang/String;Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
    public static final class DateTime extends FormItem {
        @NotNull
        public static final Parcelable.Creator<DateTime> CREATOR = new Creator();
        private final CharSequence error;
        @NotNull
        private final g item;
        @NotNull
        private final String sectionId;
        private final String value;

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class Creator implements Parcelable.Creator<DateTime> {
            @NotNull
            public final DateTime createFromParcel(@NotNull Parcel parcel) {
                return new DateTime((g) parcel.readParcelable(DateTime.class.getClassLoader()), parcel.readString(), parcel.readString(), (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel));
            }

            @NotNull
            public final DateTime[] newArray(int i10) {
                return new DateTime[i10];
            }
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ DateTime(g gVar, String str, String str2, CharSequence charSequence, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(gVar, str, str2, (i10 & 8) != 0 ? null : charSequence);
        }

        public static /* synthetic */ DateTime copy$default(DateTime dateTime, g gVar, String str, String str2, CharSequence charSequence, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                gVar = dateTime.getItem();
            }
            if ((i10 & 2) != 0) {
                str = dateTime.getSectionId();
            }
            if ((i10 & 4) != 0) {
                str2 = dateTime.getValue();
            }
            if ((i10 & 8) != 0) {
                charSequence = dateTime.getError();
            }
            return dateTime.copy(gVar, str, str2, charSequence);
        }

        @NotNull
        public final DateTime copy(@NotNull g gVar, @NotNull String str, String str2, CharSequence charSequence) {
            return new DateTime(gVar, str, str2, charSequence);
        }

        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DateTime)) {
                return false;
            }
            DateTime dateTime = (DateTime) obj;
            return Intrinsics.a(getItem(), dateTime.getItem()) && Intrinsics.a(getSectionId(), dateTime.getSectionId()) && Intrinsics.a(getValue(), dateTime.getValue()) && Intrinsics.a(getError(), dateTime.getError());
        }

        public CharSequence getError() {
            return this.error;
        }

        @NotNull
        public g getItem() {
            return this.item;
        }

        @NotNull
        public String getSectionId() {
            return this.sectionId;
        }

        public String getValue() {
            return this.value;
        }

        public int hashCode() {
            int i10 = 0;
            int hashCode = ((((getItem().hashCode() * 31) + getSectionId().hashCode()) * 31) + (getValue() == null ? 0 : getValue().hashCode())) * 31;
            if (getError() != null) {
                i10 = getError().hashCode();
            }
            return hashCode + i10;
        }

        @NotNull
        public String toString() {
            return "DateTime(item=" + getItem() + ", sectionId=" + getSectionId() + ", value=" + getValue() + ", error=" + getError() + ')';
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeParcelable(this.item, i10);
            parcel.writeString(this.sectionId);
            parcel.writeString(this.value);
            TextUtils.writeToParcel(this.error, parcel, i10);
        }

        public DateTime(@NotNull g gVar, @NotNull String str, String str2, CharSequence charSequence) {
            super(str, gVar, (String) null, (List) null, false, (CharSequence) null, (String) null, false, f.SDK_ASSET_ILLUSTRATION_ROUTING_NUMBER_CONFIRMED_CIRCLE_VALUE, (DefaultConstructorMarker) null);
            this.item = gVar;
            this.sectionId = str;
            this.value = str2;
            this.error = charSequence;
        }
    }

    @Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\n\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u00028\u0016X\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/model/FormItem$Description;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "text", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "sectionId", "getSectionId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
    public static final class Description extends FormItem {
        @NotNull
        public static final Parcelable.Creator<Description> CREATOR = new Creator();
        @NotNull
        private final String sectionId;
        private final String text;

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Description> {
            @NotNull
            public final Description createFromParcel(@NotNull Parcel parcel) {
                return new Description(parcel.readString(), parcel.readString());
            }

            @NotNull
            public final Description[] newArray(int i10) {
                return new Description[i10];
            }
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public Description(java.lang.String r14, @org.jetbrains.annotations.NotNull java.lang.String r15) {
            /*
                r13 = this;
                com.sumsub.sns.core.data.source.applicant.remote.g r12 = new com.sumsub.sns.core.data.source.applicant.remote.g
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "description_"
                r0.append(r1)
                com.sumsub.sns.core.presentation.form.model.FormItem$Companion r1 = com.sumsub.sns.core.presentation.form.model.FormItem.Companion
                java.lang.String r1 = com.sumsub.sns.core.common.h.a((java.lang.Object) r1)
                r0.append(r1)
                java.lang.String r1 = r0.toString()
                r3 = 0
                r4 = 0
                r5 = 0
                r6 = 0
                r7 = 0
                r8 = 0
                r9 = 0
                r10 = 508(0x1fc, float:7.12E-43)
                r11 = 0
                r0 = r12
                r2 = r14
                r0.<init>((java.lang.String) r1, (java.lang.String) r2, (java.lang.String) r3, (java.lang.String) r4, (java.lang.Boolean) r5, (java.lang.String) r6, (java.lang.String) r7, (java.lang.String) r8, (java.util.List) r9, (int) r10, (kotlin.jvm.internal.DefaultConstructorMarker) r11)
                r5 = 0
                r8 = 0
                r9 = 252(0xfc, float:3.53E-43)
                r10 = 0
                r0 = r13
                r1 = r15
                r2 = r12
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
                r13.text = r14
                r13.sectionId = r15
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.presentation.form.model.FormItem.Description.<init>(java.lang.String, java.lang.String):void");
        }

        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Description)) {
                return false;
            }
            Description description = (Description) obj;
            return Intrinsics.a(this.text, description.text) && Intrinsics.a(getSectionId(), description.getSectionId());
        }

        @NotNull
        public String getSectionId() {
            return this.sectionId;
        }

        public int hashCode() {
            String str = this.text;
            return ((str == null ? 0 : str.hashCode()) * 31) + getSectionId().hashCode();
        }

        @NotNull
        public String toString() {
            return "Description(text=" + this.text + ", sectionId=" + getSectionId() + ')';
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeString(this.text);
            parcel.writeString(this.sectionId);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\b\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b#\u0010$JA\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001J\t\u0010\u000b\u001a\u00020\u0004HÖ\u0001J\t\u0010\r\u001a\u00020\fHÖ\u0001J\u0013\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u0012\u001a\u00020\fHÖ\u0001J\u0019\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\fHÖ\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0016X\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001e\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0016X\u0004¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/model/FormItem$FileAttachment;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "item", "", "sectionId", "value", "hint", "", "error", "copy", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "getItem", "()Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "Ljava/lang/String;", "getSectionId", "()Ljava/lang/String;", "getValue", "getHint", "Ljava/lang/CharSequence;", "getError", "()Ljava/lang/CharSequence;", "<init>", "(Lcom/sumsub/sns/core/data/source/applicant/remote/g;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
    public static final class FileAttachment extends FormItem {
        @NotNull
        public static final Parcelable.Creator<FileAttachment> CREATOR = new Creator();
        private final CharSequence error;
        private final String hint;
        @NotNull
        private final g item;
        @NotNull
        private final String sectionId;
        private final String value;

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class Creator implements Parcelable.Creator<FileAttachment> {
            @NotNull
            public final FileAttachment createFromParcel(@NotNull Parcel parcel) {
                return new FileAttachment((g) parcel.readParcelable(FileAttachment.class.getClassLoader()), parcel.readString(), parcel.readString(), parcel.readString(), (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel));
            }

            @NotNull
            public final FileAttachment[] newArray(int i10) {
                return new FileAttachment[i10];
            }
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ FileAttachment(g gVar, String str, String str2, String str3, CharSequence charSequence, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(gVar, str, (i10 & 4) != 0 ? null : str2, str3, (i10 & 16) != 0 ? null : charSequence);
        }

        public static /* synthetic */ FileAttachment copy$default(FileAttachment fileAttachment, g gVar, String str, String str2, String str3, CharSequence charSequence, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                gVar = fileAttachment.getItem();
            }
            if ((i10 & 2) != 0) {
                str = fileAttachment.getSectionId();
            }
            String str4 = str;
            if ((i10 & 4) != 0) {
                str2 = fileAttachment.getValue();
            }
            String str5 = str2;
            if ((i10 & 8) != 0) {
                str3 = fileAttachment.hint;
            }
            String str6 = str3;
            if ((i10 & 16) != 0) {
                charSequence = fileAttachment.getError();
            }
            return fileAttachment.copy(gVar, str4, str5, str6, charSequence);
        }

        @NotNull
        public final FileAttachment copy(@NotNull g gVar, @NotNull String str, String str2, String str3, CharSequence charSequence) {
            return new FileAttachment(gVar, str, str2, str3, charSequence);
        }

        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FileAttachment)) {
                return false;
            }
            FileAttachment fileAttachment = (FileAttachment) obj;
            return Intrinsics.a(getItem(), fileAttachment.getItem()) && Intrinsics.a(getSectionId(), fileAttachment.getSectionId()) && Intrinsics.a(getValue(), fileAttachment.getValue()) && Intrinsics.a(this.hint, fileAttachment.hint) && Intrinsics.a(getError(), fileAttachment.getError());
        }

        public CharSequence getError() {
            return this.error;
        }

        public final String getHint() {
            return this.hint;
        }

        @NotNull
        public g getItem() {
            return this.item;
        }

        @NotNull
        public String getSectionId() {
            return this.sectionId;
        }

        public String getValue() {
            return this.value;
        }

        public int hashCode() {
            int i10 = 0;
            int hashCode = ((((getItem().hashCode() * 31) + getSectionId().hashCode()) * 31) + (getValue() == null ? 0 : getValue().hashCode())) * 31;
            String str = this.hint;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            if (getError() != null) {
                i10 = getError().hashCode();
            }
            return hashCode2 + i10;
        }

        @NotNull
        public String toString() {
            return "FileAttachment(item=" + getItem() + ", sectionId=" + getSectionId() + ", value=" + getValue() + ", hint=" + this.hint + ", error=" + getError() + ')';
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeParcelable(this.item, i10);
            parcel.writeString(this.sectionId);
            parcel.writeString(this.value);
            parcel.writeString(this.hint);
            TextUtils.writeToParcel(this.error, parcel, i10);
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public FileAttachment(@NotNull g gVar, @NotNull String str, String str2, String str3, CharSequence charSequence) {
            super(str, gVar, (String) null, (List) null, false, (CharSequence) null, (String) null, false, f.SDK_ASSET_ILLUSTRATION_ROUTING_NUMBER_CONFIRMED_CIRCLE_VALUE, (DefaultConstructorMarker) null);
            this.item = gVar;
            this.sectionId = str;
            this.value = str2;
            this.hint = str3;
            this.error = charSequence;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\n\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004HÖ\u0001R\u001a\u0010\u0010\u001a\u00020\u00028\u0016X\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0015\u001a\u00020\u00148\u0016X\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/model/FormItem$Hidden;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "sectionId", "Ljava/lang/String;", "getSectionId", "()Ljava/lang/String;", "Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "item", "Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "getItem", "()Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "<init>", "(Ljava/lang/String;Lcom/sumsub/sns/core/data/source/applicant/remote/g;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
    public static final class Hidden extends FormItem {
        @NotNull
        public static final Parcelable.Creator<Hidden> CREATOR = new Creator();
        @NotNull
        private final g item;
        @NotNull
        private final String sectionId;

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Hidden> {
            @NotNull
            public final Hidden createFromParcel(@NotNull Parcel parcel) {
                return new Hidden(parcel.readString(), (g) parcel.readParcelable(Hidden.class.getClassLoader()));
            }

            @NotNull
            public final Hidden[] newArray(int i10) {
                return new Hidden[i10];
            }
        }

        public Hidden(@NotNull String str, @NotNull g gVar) {
            super(str, gVar, (String) null, (List) null, false, (CharSequence) null, (String) null, false, f.SDK_ASSET_ILLUSTRATION_ROUTING_NUMBER_CONFIRMED_CIRCLE_VALUE, (DefaultConstructorMarker) null);
            this.sectionId = str;
            this.item = gVar;
        }

        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Hidden)) {
                return false;
            }
            Hidden hidden = (Hidden) obj;
            return Intrinsics.a(getSectionId(), hidden.getSectionId()) && Intrinsics.a(getItem(), hidden.getItem());
        }

        @NotNull
        public g getItem() {
            return this.item;
        }

        @NotNull
        public String getSectionId() {
            return this.sectionId;
        }

        public int hashCode() {
            return (getSectionId().hashCode() * 31) + getItem().hashCode();
        }

        @NotNull
        public String toString() {
            return "Hidden(sectionId=" + getSectionId() + ", item=" + getItem() + ')';
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeString(this.sectionId);
            parcel.writeParcelable(this.item, i10);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0013\b\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b)\u0010*JQ\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001J\t\u0010\u000e\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0010\u001a\u00020\u000fHÖ\u0001J\u0013\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0014\u001a\u00020\u000fHÖ\u0001J\u0019\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u000fHÖ\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00068\u0016X\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b#\u0010\u001fR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0016X\u0004¢\u0006\f\n\u0004\b\n\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010\f\u001a\u00020\u000b8\u0016X\u0004¢\u0006\f\n\u0004\b\f\u0010'\u001a\u0004\b\f\u0010(¨\u0006+"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/model/FormItem$MultiFileAttachments;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "item", "", "sectionId", "", "values", "hint", "", "error", "", "isMultivalued", "copy", "toString", "", "hashCode", "", "other", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "getItem", "()Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "Ljava/lang/String;", "getSectionId", "()Ljava/lang/String;", "Ljava/util/List;", "getValues", "()Ljava/util/List;", "getHint", "Ljava/lang/CharSequence;", "getError", "()Ljava/lang/CharSequence;", "Z", "()Z", "<init>", "(Lcom/sumsub/sns/core/data/source/applicant/remote/g;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/CharSequence;Z)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
    public static final class MultiFileAttachments extends FormItem {
        @NotNull
        public static final Parcelable.Creator<MultiFileAttachments> CREATOR = new Creator();
        private final CharSequence error;
        private final String hint;
        private final boolean isMultivalued;
        @NotNull
        private final g item;
        @NotNull
        private final String sectionId;
        private final List<String> values;

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class Creator implements Parcelable.Creator<MultiFileAttachments> {
            @NotNull
            public final MultiFileAttachments createFromParcel(@NotNull Parcel parcel) {
                return new MultiFileAttachments((g) parcel.readParcelable(MultiFileAttachments.class.getClassLoader()), parcel.readString(), parcel.createStringArrayList(), parcel.readString(), (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel), parcel.readInt() != 0);
            }

            @NotNull
            public final MultiFileAttachments[] newArray(int i10) {
                return new MultiFileAttachments[i10];
            }
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ MultiFileAttachments(g gVar, String str, List list, String str2, CharSequence charSequence, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(gVar, str, list, str2, (i10 & 16) != 0 ? null : charSequence, (i10 & 32) != 0 ? true : z10);
        }

        public static /* synthetic */ MultiFileAttachments copy$default(MultiFileAttachments multiFileAttachments, g gVar, String str, List<String> list, String str2, CharSequence charSequence, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                gVar = multiFileAttachments.getItem();
            }
            if ((i10 & 2) != 0) {
                str = multiFileAttachments.getSectionId();
            }
            String str3 = str;
            if ((i10 & 4) != 0) {
                list = multiFileAttachments.getValues();
            }
            List<String> list2 = list;
            if ((i10 & 8) != 0) {
                str2 = multiFileAttachments.hint;
            }
            String str4 = str2;
            if ((i10 & 16) != 0) {
                charSequence = multiFileAttachments.getError();
            }
            CharSequence charSequence2 = charSequence;
            if ((i10 & 32) != 0) {
                z10 = multiFileAttachments.isMultivalued();
            }
            return multiFileAttachments.copy(gVar, str3, list2, str4, charSequence2, z10);
        }

        @NotNull
        public final MultiFileAttachments copy(@NotNull g gVar, @NotNull String str, List<String> list, String str2, CharSequence charSequence, boolean z10) {
            return new MultiFileAttachments(gVar, str, list, str2, charSequence, z10);
        }

        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MultiFileAttachments)) {
                return false;
            }
            MultiFileAttachments multiFileAttachments = (MultiFileAttachments) obj;
            return Intrinsics.a(getItem(), multiFileAttachments.getItem()) && Intrinsics.a(getSectionId(), multiFileAttachments.getSectionId()) && Intrinsics.a(getValues(), multiFileAttachments.getValues()) && Intrinsics.a(this.hint, multiFileAttachments.hint) && Intrinsics.a(getError(), multiFileAttachments.getError()) && isMultivalued() == multiFileAttachments.isMultivalued();
        }

        public CharSequence getError() {
            return this.error;
        }

        public final String getHint() {
            return this.hint;
        }

        @NotNull
        public g getItem() {
            return this.item;
        }

        @NotNull
        public String getSectionId() {
            return this.sectionId;
        }

        public List<String> getValues() {
            return this.values;
        }

        public int hashCode() {
            int i10 = 0;
            int hashCode = ((((getItem().hashCode() * 31) + getSectionId().hashCode()) * 31) + (getValues() == null ? 0 : getValues().hashCode())) * 31;
            String str = this.hint;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            if (getError() != null) {
                i10 = getError().hashCode();
            }
            int i11 = (hashCode2 + i10) * 31;
            boolean isMultivalued2 = isMultivalued();
            if (isMultivalued2) {
                isMultivalued2 = true;
            }
            return i11 + (isMultivalued2 ? 1 : 0);
        }

        public boolean isMultivalued() {
            return this.isMultivalued;
        }

        @NotNull
        public String toString() {
            return "MultiFileAttachments(item=" + getItem() + ", sectionId=" + getSectionId() + ", values=" + getValues() + ", hint=" + this.hint + ", error=" + getError() + ", isMultivalued=" + isMultivalued() + ')';
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeParcelable(this.item, i10);
            parcel.writeString(this.sectionId);
            parcel.writeStringList(this.values);
            parcel.writeString(this.hint);
            TextUtils.writeToParcel(this.error, parcel, i10);
            parcel.writeInt(this.isMultivalued ? 1 : 0);
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public MultiFileAttachments(@NotNull g gVar, @NotNull String str, List<String> list, String str2, CharSequence charSequence, boolean z10) {
            super(str, gVar, (String) null, (List) null, false, (CharSequence) null, (String) null, false, f.SDK_ASSET_ILLUSTRATION_ROUTING_NUMBER_CONFIRMED_CIRCLE_VALUE, (DefaultConstructorMarker) null);
            this.item = gVar;
            this.sectionId = str;
            this.values = list;
            this.hint = str2;
            this.error = charSequence;
            this.isMultivalued = z10;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0012\b\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b'\u0010(JE\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001J\t\u0010\r\u001a\u00020\u0004HÖ\u0001J\t\u0010\u000f\u001a\u00020\u000eHÖ\u0001J\u0013\u0010\u0012\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0013\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u000eHÖ\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00068\u0016X\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010!R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0016X\u0004¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0004¢\u0006\f\n\u0004\b\u000b\u0010%\u001a\u0004\b\u000b\u0010&¨\u0006)"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/model/FormItem$MultiSelect;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "item", "", "sectionId", "", "values", "", "error", "", "isMultivalued", "copy", "toString", "", "hashCode", "", "other", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "getItem", "()Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "Ljava/lang/String;", "getSectionId", "()Ljava/lang/String;", "Ljava/util/List;", "getValues", "()Ljava/util/List;", "Ljava/lang/CharSequence;", "getError", "()Ljava/lang/CharSequence;", "Z", "()Z", "<init>", "(Lcom/sumsub/sns/core/data/source/applicant/remote/g;Ljava/lang/String;Ljava/util/List;Ljava/lang/CharSequence;Z)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
    public static final class MultiSelect extends FormItem {
        @NotNull
        public static final Parcelable.Creator<MultiSelect> CREATOR = new Creator();
        private final CharSequence error;
        private final boolean isMultivalued;
        @NotNull
        private final g item;
        @NotNull
        private final String sectionId;
        private final List<String> values;

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class Creator implements Parcelable.Creator<MultiSelect> {
            @NotNull
            public final MultiSelect createFromParcel(@NotNull Parcel parcel) {
                return new MultiSelect((g) parcel.readParcelable(MultiSelect.class.getClassLoader()), parcel.readString(), parcel.createStringArrayList(), (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel), parcel.readInt() != 0);
            }

            @NotNull
            public final MultiSelect[] newArray(int i10) {
                return new MultiSelect[i10];
            }
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ MultiSelect(g gVar, String str, List list, CharSequence charSequence, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(gVar, str, list, (i10 & 8) != 0 ? null : charSequence, (i10 & 16) != 0 ? true : z10);
        }

        public static /* synthetic */ MultiSelect copy$default(MultiSelect multiSelect, g gVar, String str, List<String> list, CharSequence charSequence, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                gVar = multiSelect.getItem();
            }
            if ((i10 & 2) != 0) {
                str = multiSelect.getSectionId();
            }
            String str2 = str;
            if ((i10 & 4) != 0) {
                list = multiSelect.getValues();
            }
            List<String> list2 = list;
            if ((i10 & 8) != 0) {
                charSequence = multiSelect.getError();
            }
            CharSequence charSequence2 = charSequence;
            if ((i10 & 16) != 0) {
                z10 = multiSelect.isMultivalued();
            }
            return multiSelect.copy(gVar, str2, list2, charSequence2, z10);
        }

        @NotNull
        public final MultiSelect copy(@NotNull g gVar, @NotNull String str, List<String> list, CharSequence charSequence, boolean z10) {
            return new MultiSelect(gVar, str, list, charSequence, z10);
        }

        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MultiSelect)) {
                return false;
            }
            MultiSelect multiSelect = (MultiSelect) obj;
            return Intrinsics.a(getItem(), multiSelect.getItem()) && Intrinsics.a(getSectionId(), multiSelect.getSectionId()) && Intrinsics.a(getValues(), multiSelect.getValues()) && Intrinsics.a(getError(), multiSelect.getError()) && isMultivalued() == multiSelect.isMultivalued();
        }

        public CharSequence getError() {
            return this.error;
        }

        @NotNull
        public g getItem() {
            return this.item;
        }

        @NotNull
        public String getSectionId() {
            return this.sectionId;
        }

        public List<String> getValues() {
            return this.values;
        }

        public int hashCode() {
            int i10 = 0;
            int hashCode = ((((getItem().hashCode() * 31) + getSectionId().hashCode()) * 31) + (getValues() == null ? 0 : getValues().hashCode())) * 31;
            if (getError() != null) {
                i10 = getError().hashCode();
            }
            int i11 = (hashCode + i10) * 31;
            boolean isMultivalued2 = isMultivalued();
            if (isMultivalued2) {
                isMultivalued2 = true;
            }
            return i11 + (isMultivalued2 ? 1 : 0);
        }

        public boolean isMultivalued() {
            return this.isMultivalued;
        }

        @NotNull
        public String toString() {
            return "MultiSelect(item=" + getItem() + ", sectionId=" + getSectionId() + ", values=" + getValues() + ", error=" + getError() + ", isMultivalued=" + isMultivalued() + ')';
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeParcelable(this.item, i10);
            parcel.writeString(this.sectionId);
            parcel.writeStringList(this.values);
            TextUtils.writeToParcel(this.error, parcel, i10);
            parcel.writeInt(this.isMultivalued ? 1 : 0);
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public MultiSelect(@NotNull g gVar, @NotNull String str, List<String> list, CharSequence charSequence, boolean z10) {
            super(str, gVar, (String) null, (List) null, false, (CharSequence) null, (String) null, false, f.SDK_ASSET_ILLUSTRATION_ROUTING_NUMBER_CONFIRMED_CIRCLE_VALUE, (DefaultConstructorMarker) null);
            this.item = gVar;
            this.sectionId = str;
            this.values = list;
            this.error = charSequence;
            this.isMultivalued = z10;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0016\b\b\u0018\u00002\u00020\u0001Bq\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006j\u0002`\u0007\u0012\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\u0006j\u0002`\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b1\u00102J\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006j\u0002`\u00072\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\u0006j\u0002`\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\t\u0010\u0013\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0014HÖ\u0001J\u0013\u0010\u0018\u001a\u00020\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0014HÖ\u0001J\u0019\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0014HÖ\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010$R'\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006j\u0002`\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b&\u0010'R'\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\u0006j\u0002`\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010%\u001a\u0004\b(\u0010'R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b)\u0010!R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010*\u001a\u0004\b+\u0010,R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0016X\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u001f\u001a\u0004\b-\u0010!R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0016X\u0004¢\u0006\f\n\u0004\b\u0011\u0010.\u001a\u0004\b/\u00100¨\u00063"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/model/FormItem$Phone;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "", "sectionId", "Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "item", "", "Lcom/sumsub/sns/core/data/model/CountryCodeToNameMap;", "countriesMap", "Lcom/sumsub/sns/core/data/model/remote/c;", "Lcom/sumsub/sns/core/data/model/PhoneCountryCodeWithMasks;", "phoneMaskMap", "defaultCountry", "", "skipInvalidValues", "value", "", "error", "copy", "toString", "", "hashCode", "", "other", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "Ljava/lang/String;", "getSectionId", "()Ljava/lang/String;", "Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "getItem", "()Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "Ljava/util/Map;", "getCountriesMap", "()Ljava/util/Map;", "getPhoneMaskMap", "getDefaultCountry", "Z", "getSkipInvalidValues", "()Z", "getValue", "Ljava/lang/CharSequence;", "getError", "()Ljava/lang/CharSequence;", "<init>", "(Ljava/lang/String;Lcom/sumsub/sns/core/data/source/applicant/remote/g;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
    public static final class Phone extends FormItem {
        @NotNull
        public static final Parcelable.Creator<Phone> CREATOR = new Creator();
        @NotNull
        private final Map<String, String> countriesMap;
        private final String defaultCountry;
        private final CharSequence error;
        @NotNull
        private final g item;
        @NotNull
        private final Map<String, c> phoneMaskMap;
        @NotNull
        private final String sectionId;
        private final boolean skipInvalidValues;
        private final String value;

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Phone> {
            @NotNull
            public final Phone createFromParcel(@NotNull Parcel parcel) {
                String readString = parcel.readString();
                g gVar = (g) parcel.readParcelable(Phone.class.getClassLoader());
                int readInt = parcel.readInt();
                LinkedHashMap linkedHashMap = new LinkedHashMap(readInt);
                for (int i10 = 0; i10 != readInt; i10++) {
                    linkedHashMap.put(parcel.readString(), parcel.readString());
                }
                int readInt2 = parcel.readInt();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(readInt2);
                for (int i11 = 0; i11 != readInt2; i11++) {
                    linkedHashMap2.put(parcel.readString(), parcel.readParcelable(Phone.class.getClassLoader()));
                }
                return new Phone(readString, gVar, linkedHashMap, linkedHashMap2, parcel.readString(), parcel.readInt() != 0, parcel.readString(), (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel));
            }

            @NotNull
            public final Phone[] newArray(int i10) {
                return new Phone[i10];
            }
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public /* synthetic */ Phone(java.lang.String r12, com.sumsub.sns.core.data.source.applicant.remote.g r13, java.util.Map r14, java.util.Map r15, java.lang.String r16, boolean r17, java.lang.String r18, java.lang.CharSequence r19, int r20, kotlin.jvm.internal.DefaultConstructorMarker r21) {
            /*
                r11 = this;
                r0 = r20
                r1 = r0 & 32
                if (r1 == 0) goto L_0x0009
                r1 = 0
                r8 = 0
                goto L_0x000b
            L_0x0009:
                r8 = r17
            L_0x000b:
                r0 = r0 & 128(0x80, float:1.794E-43)
                if (r0 == 0) goto L_0x0012
                r0 = 0
                r10 = r0
                goto L_0x0014
            L_0x0012:
                r10 = r19
            L_0x0014:
                r2 = r11
                r3 = r12
                r4 = r13
                r5 = r14
                r6 = r15
                r7 = r16
                r9 = r18
                r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.presentation.form.model.FormItem.Phone.<init>(java.lang.String, com.sumsub.sns.core.data.source.applicant.remote.g, java.util.Map, java.util.Map, java.lang.String, boolean, java.lang.String, java.lang.CharSequence, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }

        public static /* synthetic */ Phone copy$default(Phone phone, String str, g gVar, Map map, Map map2, String str2, boolean z10, String str3, CharSequence charSequence, int i10, Object obj) {
            Phone phone2 = phone;
            int i11 = i10;
            return phone.copy((i11 & 1) != 0 ? phone.getSectionId() : str, (i11 & 2) != 0 ? phone.getItem() : gVar, (i11 & 4) != 0 ? phone2.countriesMap : map, (i11 & 8) != 0 ? phone2.phoneMaskMap : map2, (i11 & 16) != 0 ? phone2.defaultCountry : str2, (i11 & 32) != 0 ? phone2.skipInvalidValues : z10, (i11 & 64) != 0 ? phone.getValue() : str3, (i11 & 128) != 0 ? phone.getError() : charSequence);
        }

        @NotNull
        public final Phone copy(@NotNull String str, @NotNull g gVar, @NotNull Map<String, String> map, @NotNull Map<String, c> map2, String str2, boolean z10, String str3, CharSequence charSequence) {
            return new Phone(str, gVar, map, map2, str2, z10, str3, charSequence);
        }

        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Phone)) {
                return false;
            }
            Phone phone = (Phone) obj;
            return Intrinsics.a(getSectionId(), phone.getSectionId()) && Intrinsics.a(getItem(), phone.getItem()) && Intrinsics.a(this.countriesMap, phone.countriesMap) && Intrinsics.a(this.phoneMaskMap, phone.phoneMaskMap) && Intrinsics.a(this.defaultCountry, phone.defaultCountry) && this.skipInvalidValues == phone.skipInvalidValues && Intrinsics.a(getValue(), phone.getValue()) && Intrinsics.a(getError(), phone.getError());
        }

        @NotNull
        public final Map<String, String> getCountriesMap() {
            return this.countriesMap;
        }

        public final String getDefaultCountry() {
            return this.defaultCountry;
        }

        public CharSequence getError() {
            return this.error;
        }

        @NotNull
        public g getItem() {
            return this.item;
        }

        @NotNull
        public final Map<String, c> getPhoneMaskMap() {
            return this.phoneMaskMap;
        }

        @NotNull
        public String getSectionId() {
            return this.sectionId;
        }

        public final boolean getSkipInvalidValues() {
            return this.skipInvalidValues;
        }

        public String getValue() {
            return this.value;
        }

        public int hashCode() {
            int hashCode = ((((((getSectionId().hashCode() * 31) + getItem().hashCode()) * 31) + this.countriesMap.hashCode()) * 31) + this.phoneMaskMap.hashCode()) * 31;
            String str = this.defaultCountry;
            int i10 = 0;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            boolean z10 = this.skipInvalidValues;
            if (z10) {
                z10 = true;
            }
            int hashCode3 = (((hashCode2 + (z10 ? 1 : 0)) * 31) + (getValue() == null ? 0 : getValue().hashCode())) * 31;
            if (getError() != null) {
                i10 = getError().hashCode();
            }
            return hashCode3 + i10;
        }

        @NotNull
        public String toString() {
            return "Phone(sectionId=" + getSectionId() + ", item=" + getItem() + ", countriesMap=" + this.countriesMap + ", phoneMaskMap=" + this.phoneMaskMap + ", defaultCountry=" + this.defaultCountry + ", skipInvalidValues=" + this.skipInvalidValues + ", value=" + getValue() + ", error=" + getError() + ')';
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeString(this.sectionId);
            parcel.writeParcelable(this.item, i10);
            Map<String, String> map = this.countriesMap;
            parcel.writeInt(map.size());
            for (Map.Entry next : map.entrySet()) {
                parcel.writeString((String) next.getKey());
                parcel.writeString((String) next.getValue());
            }
            Map<String, c> map2 = this.phoneMaskMap;
            parcel.writeInt(map2.size());
            for (Map.Entry next2 : map2.entrySet()) {
                parcel.writeString((String) next2.getKey());
                parcel.writeParcelable((Parcelable) next2.getValue(), i10);
            }
            parcel.writeString(this.defaultCountry);
            parcel.writeInt(this.skipInvalidValues ? 1 : 0);
            parcel.writeString(this.value);
            TextUtils.writeToParcel(this.error, parcel, i10);
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public Phone(@NotNull String str, @NotNull g gVar, @NotNull Map<String, String> map, @NotNull Map<String, c> map2, String str2, boolean z10, String str3, CharSequence charSequence) {
            super(str, gVar, (String) null, (List) null, false, (CharSequence) null, (String) null, false, f.SDK_ASSET_ILLUSTRATION_ROUTING_NUMBER_CONFIRMED_CIRCLE_VALUE, (DefaultConstructorMarker) null);
            this.sectionId = str;
            this.item = gVar;
            this.countriesMap = map;
            this.phoneMaskMap = map2;
            this.defaultCountry = str2;
            this.skipInvalidValues = z10;
            this.value = str3;
            this.error = charSequence;
        }
    }

    @Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\n\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004HÖ\u0001R\u001a\u0010\u0011\u001a\u00020\u00108\u0016X\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u00028\u0016X\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/model/FormItem$Section;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "item", "Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "getItem", "()Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "sectionId", "Ljava/lang/String;", "getSectionId", "()Ljava/lang/String;", "<init>", "(Lcom/sumsub/sns/core/data/source/applicant/remote/g;Ljava/lang/String;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
    public static final class Section extends FormItem {
        @NotNull
        public static final Parcelable.Creator<Section> CREATOR = new Creator();
        @NotNull
        private final g item;
        @NotNull
        private final String sectionId;

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Section> {
            @NotNull
            public final Section createFromParcel(@NotNull Parcel parcel) {
                return new Section((g) parcel.readParcelable(Section.class.getClassLoader()), parcel.readString());
            }

            @NotNull
            public final Section[] newArray(int i10) {
                return new Section[i10];
            }
        }

        public Section(@NotNull g gVar, @NotNull String str) {
            super(str, gVar, (String) null, (List) null, false, (CharSequence) null, (String) null, false, f.SDK_ASSET_ILLUSTRATION_ROUTING_NUMBER_CONFIRMED_CIRCLE_VALUE, (DefaultConstructorMarker) null);
            this.item = gVar;
            this.sectionId = str;
        }

        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Section)) {
                return false;
            }
            Section section = (Section) obj;
            return Intrinsics.a(getItem(), section.getItem()) && Intrinsics.a(getSectionId(), section.getSectionId());
        }

        @NotNull
        public g getItem() {
            return this.item;
        }

        @NotNull
        public String getSectionId() {
            return this.sectionId;
        }

        public int hashCode() {
            return (getItem().hashCode() * 31) + getSectionId().hashCode();
        }

        @NotNull
        public String toString() {
            return "Section(item=" + getItem() + ", sectionId=" + getSectionId() + ')';
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeParcelable(this.item, i10);
            parcel.writeString(this.sectionId);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\b\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b!\u0010\"J5\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\t\u0010\n\u001a\u00020\u0004HÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u0011\u001a\u00020\u000bHÖ\u0001J\u0019\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000bHÖ\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0016X\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016X\u0004¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/model/FormItem$Select;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "item", "", "sectionId", "value", "", "error", "copy", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "getItem", "()Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "Ljava/lang/String;", "getSectionId", "()Ljava/lang/String;", "getValue", "Ljava/lang/CharSequence;", "getError", "()Ljava/lang/CharSequence;", "<init>", "(Lcom/sumsub/sns/core/data/source/applicant/remote/g;Ljava/lang/String;Ljava/lang/String;Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
    public static final class Select extends FormItem {
        @NotNull
        public static final Parcelable.Creator<Select> CREATOR = new Creator();
        private final CharSequence error;
        @NotNull
        private final g item;
        @NotNull
        private final String sectionId;
        private final String value;

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Select> {
            @NotNull
            public final Select createFromParcel(@NotNull Parcel parcel) {
                return new Select((g) parcel.readParcelable(Select.class.getClassLoader()), parcel.readString(), parcel.readString(), (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel));
            }

            @NotNull
            public final Select[] newArray(int i10) {
                return new Select[i10];
            }
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Select(g gVar, String str, String str2, CharSequence charSequence, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(gVar, str, str2, (i10 & 8) != 0 ? null : charSequence);
        }

        public static /* synthetic */ Select copy$default(Select select, g gVar, String str, String str2, CharSequence charSequence, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                gVar = select.getItem();
            }
            if ((i10 & 2) != 0) {
                str = select.getSectionId();
            }
            if ((i10 & 4) != 0) {
                str2 = select.getValue();
            }
            if ((i10 & 8) != 0) {
                charSequence = select.getError();
            }
            return select.copy(gVar, str, str2, charSequence);
        }

        @NotNull
        public final Select copy(@NotNull g gVar, @NotNull String str, String str2, CharSequence charSequence) {
            return new Select(gVar, str, str2, charSequence);
        }

        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Select)) {
                return false;
            }
            Select select = (Select) obj;
            return Intrinsics.a(getItem(), select.getItem()) && Intrinsics.a(getSectionId(), select.getSectionId()) && Intrinsics.a(getValue(), select.getValue()) && Intrinsics.a(getError(), select.getError());
        }

        public CharSequence getError() {
            return this.error;
        }

        @NotNull
        public g getItem() {
            return this.item;
        }

        @NotNull
        public String getSectionId() {
            return this.sectionId;
        }

        public String getValue() {
            return this.value;
        }

        public int hashCode() {
            int i10 = 0;
            int hashCode = ((((getItem().hashCode() * 31) + getSectionId().hashCode()) * 31) + (getValue() == null ? 0 : getValue().hashCode())) * 31;
            if (getError() != null) {
                i10 = getError().hashCode();
            }
            return hashCode + i10;
        }

        @NotNull
        public String toString() {
            return "Select(item=" + getItem() + ", sectionId=" + getSectionId() + ", value=" + getValue() + ", error=" + getError() + ')';
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeParcelable(this.item, i10);
            parcel.writeString(this.sectionId);
            parcel.writeString(this.value);
            TextUtils.writeToParcel(this.error, parcel, i10);
        }

        public Select(@NotNull g gVar, @NotNull String str, String str2, CharSequence charSequence) {
            super(str, gVar, (String) null, (List) null, false, (CharSequence) null, (String) null, false, f.SDK_ASSET_ILLUSTRATION_ROUTING_NUMBER_CONFIRMED_CIRCLE_VALUE, (DefaultConstructorMarker) null);
            this.item = gVar;
            this.sectionId = str;
            this.value = str2;
            this.error = charSequence;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\b\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b$\u0010%J?\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001J\t\u0010\f\u001a\u00020\u0004HÖ\u0001J\t\u0010\u000e\u001a\u00020\rHÖ\u0001J\u0013\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0012\u001a\u00020\rHÖ\u0001J\u0019\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\rHÖ\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0016X\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001e\u0010\u001dR\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b\b\u0010 R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0016X\u0004¢\u0006\f\n\u0004\b\n\u0010!\u001a\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/model/FormItem$SelectDropdown;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "item", "", "sectionId", "value", "", "isEnabled", "", "error", "copy", "toString", "", "hashCode", "", "other", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "getItem", "()Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "Ljava/lang/String;", "getSectionId", "()Ljava/lang/String;", "getValue", "Z", "()Z", "Ljava/lang/CharSequence;", "getError", "()Ljava/lang/CharSequence;", "<init>", "(Lcom/sumsub/sns/core/data/source/applicant/remote/g;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/CharSequence;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
    public static final class SelectDropdown extends FormItem {
        @NotNull
        public static final Parcelable.Creator<SelectDropdown> CREATOR = new Creator();
        private final CharSequence error;
        private final boolean isEnabled;
        @NotNull
        private final g item;
        @NotNull
        private final String sectionId;
        private final String value;

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class Creator implements Parcelable.Creator<SelectDropdown> {
            @NotNull
            public final SelectDropdown createFromParcel(@NotNull Parcel parcel) {
                return new SelectDropdown((g) parcel.readParcelable(SelectDropdown.class.getClassLoader()), parcel.readString(), parcel.readString(), parcel.readInt() != 0, (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel));
            }

            @NotNull
            public final SelectDropdown[] newArray(int i10) {
                return new SelectDropdown[i10];
            }
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ SelectDropdown(g gVar, String str, String str2, boolean z10, CharSequence charSequence, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(gVar, str, str2, (i10 & 8) != 0 ? true : z10, (i10 & 16) != 0 ? null : charSequence);
        }

        public static /* synthetic */ SelectDropdown copy$default(SelectDropdown selectDropdown, g gVar, String str, String str2, boolean z10, CharSequence charSequence, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                gVar = selectDropdown.getItem();
            }
            if ((i10 & 2) != 0) {
                str = selectDropdown.getSectionId();
            }
            String str3 = str;
            if ((i10 & 4) != 0) {
                str2 = selectDropdown.getValue();
            }
            String str4 = str2;
            if ((i10 & 8) != 0) {
                z10 = selectDropdown.isEnabled();
            }
            boolean z11 = z10;
            if ((i10 & 16) != 0) {
                charSequence = selectDropdown.getError();
            }
            return selectDropdown.copy(gVar, str3, str4, z11, charSequence);
        }

        @NotNull
        public final SelectDropdown copy(@NotNull g gVar, @NotNull String str, String str2, boolean z10, CharSequence charSequence) {
            return new SelectDropdown(gVar, str, str2, z10, charSequence);
        }

        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SelectDropdown)) {
                return false;
            }
            SelectDropdown selectDropdown = (SelectDropdown) obj;
            return Intrinsics.a(getItem(), selectDropdown.getItem()) && Intrinsics.a(getSectionId(), selectDropdown.getSectionId()) && Intrinsics.a(getValue(), selectDropdown.getValue()) && isEnabled() == selectDropdown.isEnabled() && Intrinsics.a(getError(), selectDropdown.getError());
        }

        public CharSequence getError() {
            return this.error;
        }

        @NotNull
        public g getItem() {
            return this.item;
        }

        @NotNull
        public String getSectionId() {
            return this.sectionId;
        }

        public String getValue() {
            return this.value;
        }

        public int hashCode() {
            int i10 = 0;
            int hashCode = ((((getItem().hashCode() * 31) + getSectionId().hashCode()) * 31) + (getValue() == null ? 0 : getValue().hashCode())) * 31;
            boolean isEnabled2 = isEnabled();
            if (isEnabled2) {
                isEnabled2 = true;
            }
            int i11 = (hashCode + (isEnabled2 ? 1 : 0)) * 31;
            if (getError() != null) {
                i10 = getError().hashCode();
            }
            return i11 + i10;
        }

        public boolean isEnabled() {
            return this.isEnabled;
        }

        @NotNull
        public String toString() {
            return "SelectDropdown(item=" + getItem() + ", sectionId=" + getSectionId() + ", value=" + getValue() + ", isEnabled=" + isEnabled() + ", error=" + getError() + ')';
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeParcelable(this.item, i10);
            parcel.writeString(this.sectionId);
            parcel.writeString(this.value);
            parcel.writeInt(this.isEnabled ? 1 : 0);
            TextUtils.writeToParcel(this.error, parcel, i10);
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public SelectDropdown(@NotNull g gVar, @NotNull String str, String str2, boolean z10, CharSequence charSequence) {
            super(str, gVar, (String) null, (List) null, false, (CharSequence) null, (String) null, false, f.SDK_ASSET_ILLUSTRATION_ROUTING_NUMBER_CONFIRMED_CIRCLE_VALUE, (DefaultConstructorMarker) null);
            this.item = gVar;
            this.sectionId = str;
            this.value = str2;
            this.isEnabled = z10;
            this.error = charSequence;
        }
    }

    @Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\n\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u00028\u0016X\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/model/FormItem$Subtitle;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "text", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "sectionId", "getSectionId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
    public static final class Subtitle extends FormItem {
        @NotNull
        public static final Parcelable.Creator<Subtitle> CREATOR = new Creator();
        @NotNull
        private final String sectionId;
        private final String text;

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Subtitle> {
            @NotNull
            public final Subtitle createFromParcel(@NotNull Parcel parcel) {
                return new Subtitle(parcel.readString(), parcel.readString());
            }

            @NotNull
            public final Subtitle[] newArray(int i10) {
                return new Subtitle[i10];
            }
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public Subtitle(java.lang.String r14, @org.jetbrains.annotations.NotNull java.lang.String r15) {
            /*
                r13 = this;
                com.sumsub.sns.core.data.source.applicant.remote.g r12 = new com.sumsub.sns.core.data.source.applicant.remote.g
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "subtitle_"
                r0.append(r1)
                com.sumsub.sns.core.presentation.form.model.FormItem$Companion r1 = com.sumsub.sns.core.presentation.form.model.FormItem.Companion
                java.lang.String r1 = com.sumsub.sns.core.common.h.a((java.lang.Object) r1)
                r0.append(r1)
                java.lang.String r1 = r0.toString()
                r3 = 0
                r4 = 0
                r5 = 0
                r6 = 0
                r7 = 0
                r8 = 0
                r9 = 0
                r10 = 508(0x1fc, float:7.12E-43)
                r11 = 0
                r0 = r12
                r2 = r14
                r0.<init>((java.lang.String) r1, (java.lang.String) r2, (java.lang.String) r3, (java.lang.String) r4, (java.lang.Boolean) r5, (java.lang.String) r6, (java.lang.String) r7, (java.lang.String) r8, (java.util.List) r9, (int) r10, (kotlin.jvm.internal.DefaultConstructorMarker) r11)
                r5 = 0
                r8 = 0
                r9 = 252(0xfc, float:3.53E-43)
                r10 = 0
                r0 = r13
                r1 = r15
                r2 = r12
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
                r13.text = r14
                r13.sectionId = r15
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.presentation.form.model.FormItem.Subtitle.<init>(java.lang.String, java.lang.String):void");
        }

        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Subtitle)) {
                return false;
            }
            Subtitle subtitle = (Subtitle) obj;
            return Intrinsics.a(this.text, subtitle.text) && Intrinsics.a(getSectionId(), subtitle.getSectionId());
        }

        @NotNull
        public String getSectionId() {
            return this.sectionId;
        }

        public int hashCode() {
            String str = this.text;
            return ((str == null ? 0 : str.hashCode()) * 31) + getSectionId().hashCode();
        }

        @NotNull
        public String toString() {
            return "Subtitle(text=" + this.text + ", sectionId=" + getSectionId() + ')';
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeString(this.text);
            parcel.writeString(this.sectionId);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0013\b\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000b¢\u0006\u0004\b)\u0010*JQ\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000bHÆ\u0001J\t\u0010\u000e\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0010\u001a\u00020\u000fHÖ\u0001J\u0013\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0014\u001a\u00020\u000fHÖ\u0001J\u0019\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u000fHÖ\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0016X\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b \u0010\u001fR\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0004¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\b\u0010\"R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0016X\u0004¢\u0006\f\n\u0004\b\n\u0010#\u001a\u0004\b$\u0010%R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010&\u001a\u0004\b'\u0010(¨\u0006+"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/model/FormItem$Text;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "item", "", "sectionId", "value", "", "isEnabled", "", "error", "", "masks", "copy", "toString", "", "hashCode", "", "other", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "getItem", "()Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "Ljava/lang/String;", "getSectionId", "()Ljava/lang/String;", "getValue", "Z", "()Z", "Ljava/lang/CharSequence;", "getError", "()Ljava/lang/CharSequence;", "Ljava/util/List;", "getMasks", "()Ljava/util/List;", "<init>", "(Lcom/sumsub/sns/core/data/source/applicant/remote/g;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/CharSequence;Ljava/util/List;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
    public static final class Text extends FormItem {
        @NotNull
        public static final Parcelable.Creator<Text> CREATOR = new Creator();
        private final CharSequence error;
        private final boolean isEnabled;
        @NotNull
        private final g item;
        private final List<String> masks;
        @NotNull
        private final String sectionId;
        private final String value;

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Text> {
            @NotNull
            public final Text createFromParcel(@NotNull Parcel parcel) {
                return new Text((g) parcel.readParcelable(Text.class.getClassLoader()), parcel.readString(), parcel.readString(), parcel.readInt() != 0, (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel), parcel.createStringArrayList());
            }

            @NotNull
            public final Text[] newArray(int i10) {
                return new Text[i10];
            }
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Text(g gVar, String str, String str2, boolean z10, CharSequence charSequence, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(gVar, str, str2, (i10 & 8) != 0 ? true : z10, (i10 & 16) != 0 ? null : charSequence, (i10 & 32) != 0 ? null : list);
        }

        public static /* synthetic */ Text copy$default(Text text, g gVar, String str, String str2, boolean z10, CharSequence charSequence, List<String> list, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                gVar = text.getItem();
            }
            if ((i10 & 2) != 0) {
                str = text.getSectionId();
            }
            String str3 = str;
            if ((i10 & 4) != 0) {
                str2 = text.getValue();
            }
            String str4 = str2;
            if ((i10 & 8) != 0) {
                z10 = text.isEnabled();
            }
            boolean z11 = z10;
            if ((i10 & 16) != 0) {
                charSequence = text.getError();
            }
            CharSequence charSequence2 = charSequence;
            if ((i10 & 32) != 0) {
                list = text.masks;
            }
            return text.copy(gVar, str3, str4, z11, charSequence2, list);
        }

        @NotNull
        public final Text copy(@NotNull g gVar, @NotNull String str, String str2, boolean z10, CharSequence charSequence, List<String> list) {
            return new Text(gVar, str, str2, z10, charSequence, list);
        }

        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Text)) {
                return false;
            }
            Text text = (Text) obj;
            return Intrinsics.a(getItem(), text.getItem()) && Intrinsics.a(getSectionId(), text.getSectionId()) && Intrinsics.a(getValue(), text.getValue()) && isEnabled() == text.isEnabled() && Intrinsics.a(getError(), text.getError()) && Intrinsics.a(this.masks, text.masks);
        }

        public CharSequence getError() {
            return this.error;
        }

        @NotNull
        public g getItem() {
            return this.item;
        }

        public final List<String> getMasks() {
            return this.masks;
        }

        @NotNull
        public String getSectionId() {
            return this.sectionId;
        }

        public String getValue() {
            return this.value;
        }

        public int hashCode() {
            int i10 = 0;
            int hashCode = ((((getItem().hashCode() * 31) + getSectionId().hashCode()) * 31) + (getValue() == null ? 0 : getValue().hashCode())) * 31;
            boolean isEnabled2 = isEnabled();
            if (isEnabled2) {
                isEnabled2 = true;
            }
            int hashCode2 = (((hashCode + (isEnabled2 ? 1 : 0)) * 31) + (getError() == null ? 0 : getError().hashCode())) * 31;
            List<String> list = this.masks;
            if (list != null) {
                i10 = list.hashCode();
            }
            return hashCode2 + i10;
        }

        public boolean isEnabled() {
            return this.isEnabled;
        }

        @NotNull
        public String toString() {
            return "Text(item=" + getItem() + ", sectionId=" + getSectionId() + ", value=" + getValue() + ", isEnabled=" + isEnabled() + ", error=" + getError() + ", masks=" + this.masks + ')';
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeParcelable(this.item, i10);
            parcel.writeString(this.sectionId);
            parcel.writeString(this.value);
            parcel.writeInt(this.isEnabled ? 1 : 0);
            TextUtils.writeToParcel(this.error, parcel, i10);
            parcel.writeStringList(this.masks);
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public Text(@NotNull g gVar, @NotNull String str, String str2, boolean z10, CharSequence charSequence, List<String> list) {
            super(str, gVar, (String) null, (List) null, false, (CharSequence) null, (String) null, false, f.SDK_ASSET_ILLUSTRATION_ROUTING_NUMBER_CONFIRMED_CIRCLE_VALUE, (DefaultConstructorMarker) null);
            this.item = gVar;
            this.sectionId = str;
            this.value = str2;
            this.isEnabled = z10;
            this.error = charSequence;
            this.masks = list;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\b\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b!\u0010\"J5\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\t\u0010\n\u001a\u00020\u0004HÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u0011\u001a\u00020\u000bHÖ\u0001J\u0019\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000bHÖ\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0016X\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016X\u0004¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/model/FormItem$TextArea;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "item", "", "sectionId", "value", "", "error", "copy", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "getItem", "()Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "Ljava/lang/String;", "getSectionId", "()Ljava/lang/String;", "getValue", "Ljava/lang/CharSequence;", "getError", "()Ljava/lang/CharSequence;", "<init>", "(Lcom/sumsub/sns/core/data/source/applicant/remote/g;Ljava/lang/String;Ljava/lang/String;Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
    public static final class TextArea extends FormItem {
        @NotNull
        public static final Parcelable.Creator<TextArea> CREATOR = new Creator();
        private final CharSequence error;
        @NotNull
        private final g item;
        @NotNull
        private final String sectionId;
        private final String value;

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class Creator implements Parcelable.Creator<TextArea> {
            @NotNull
            public final TextArea createFromParcel(@NotNull Parcel parcel) {
                return new TextArea((g) parcel.readParcelable(TextArea.class.getClassLoader()), parcel.readString(), parcel.readString(), (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel));
            }

            @NotNull
            public final TextArea[] newArray(int i10) {
                return new TextArea[i10];
            }
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ TextArea(g gVar, String str, String str2, CharSequence charSequence, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(gVar, str, str2, (i10 & 8) != 0 ? null : charSequence);
        }

        public static /* synthetic */ TextArea copy$default(TextArea textArea, g gVar, String str, String str2, CharSequence charSequence, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                gVar = textArea.getItem();
            }
            if ((i10 & 2) != 0) {
                str = textArea.getSectionId();
            }
            if ((i10 & 4) != 0) {
                str2 = textArea.getValue();
            }
            if ((i10 & 8) != 0) {
                charSequence = textArea.getError();
            }
            return textArea.copy(gVar, str, str2, charSequence);
        }

        @NotNull
        public final TextArea copy(@NotNull g gVar, @NotNull String str, String str2, CharSequence charSequence) {
            return new TextArea(gVar, str, str2, charSequence);
        }

        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TextArea)) {
                return false;
            }
            TextArea textArea = (TextArea) obj;
            return Intrinsics.a(getItem(), textArea.getItem()) && Intrinsics.a(getSectionId(), textArea.getSectionId()) && Intrinsics.a(getValue(), textArea.getValue()) && Intrinsics.a(getError(), textArea.getError());
        }

        public CharSequence getError() {
            return this.error;
        }

        @NotNull
        public g getItem() {
            return this.item;
        }

        @NotNull
        public String getSectionId() {
            return this.sectionId;
        }

        public String getValue() {
            return this.value;
        }

        public int hashCode() {
            int i10 = 0;
            int hashCode = ((((getItem().hashCode() * 31) + getSectionId().hashCode()) * 31) + (getValue() == null ? 0 : getValue().hashCode())) * 31;
            if (getError() != null) {
                i10 = getError().hashCode();
            }
            return hashCode + i10;
        }

        @NotNull
        public String toString() {
            return "TextArea(item=" + getItem() + ", sectionId=" + getSectionId() + ", value=" + getValue() + ", error=" + getError() + ')';
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeParcelable(this.item, i10);
            parcel.writeString(this.sectionId);
            parcel.writeString(this.value);
            TextUtils.writeToParcel(this.error, parcel, i10);
        }

        public TextArea(@NotNull g gVar, @NotNull String str, String str2, CharSequence charSequence) {
            super(str, gVar, (String) null, (List) null, false, (CharSequence) null, (String) null, false, f.SDK_ASSET_ILLUSTRATION_ROUTING_NUMBER_CONFIRMED_CIRCLE_VALUE, (DefaultConstructorMarker) null);
            this.item = gVar;
            this.sectionId = str;
            this.value = str2;
            this.error = charSequence;
        }
    }

    @Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\n\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u00028\u0016X\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/model/FormItem$Title;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "text", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "sectionId", "getSectionId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
    public static final class Title extends FormItem {
        @NotNull
        public static final Parcelable.Creator<Title> CREATOR = new Creator();
        @NotNull
        private final String sectionId;
        private final String text;

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Title> {
            @NotNull
            public final Title createFromParcel(@NotNull Parcel parcel) {
                return new Title(parcel.readString(), parcel.readString());
            }

            @NotNull
            public final Title[] newArray(int i10) {
                return new Title[i10];
            }
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public Title(java.lang.String r14, @org.jetbrains.annotations.NotNull java.lang.String r15) {
            /*
                r13 = this;
                com.sumsub.sns.core.data.source.applicant.remote.g r12 = new com.sumsub.sns.core.data.source.applicant.remote.g
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "title_"
                r0.append(r1)
                com.sumsub.sns.core.presentation.form.model.FormItem$Companion r1 = com.sumsub.sns.core.presentation.form.model.FormItem.Companion
                java.lang.String r1 = com.sumsub.sns.core.common.h.a((java.lang.Object) r1)
                r0.append(r1)
                java.lang.String r1 = r0.toString()
                r3 = 0
                r4 = 0
                r5 = 0
                r6 = 0
                r7 = 0
                r8 = 0
                r9 = 0
                r10 = 508(0x1fc, float:7.12E-43)
                r11 = 0
                r0 = r12
                r2 = r14
                r0.<init>((java.lang.String) r1, (java.lang.String) r2, (java.lang.String) r3, (java.lang.String) r4, (java.lang.Boolean) r5, (java.lang.String) r6, (java.lang.String) r7, (java.lang.String) r8, (java.util.List) r9, (int) r10, (kotlin.jvm.internal.DefaultConstructorMarker) r11)
                r5 = 0
                r8 = 0
                r9 = 252(0xfc, float:3.53E-43)
                r10 = 0
                r0 = r13
                r1 = r15
                r2 = r12
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
                r13.text = r14
                r13.sectionId = r15
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.presentation.form.model.FormItem.Title.<init>(java.lang.String, java.lang.String):void");
        }

        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Title)) {
                return false;
            }
            Title title = (Title) obj;
            return Intrinsics.a(this.text, title.text) && Intrinsics.a(getSectionId(), title.getSectionId());
        }

        @NotNull
        public String getSectionId() {
            return this.sectionId;
        }

        public int hashCode() {
            String str = this.text;
            return ((str == null ? 0 : str.hashCode()) * 31) + getSectionId().hashCode();
        }

        @NotNull
        public String toString() {
            return "Title(text=" + this.text + ", sectionId=" + getSectionId() + ')';
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeString(this.text);
            parcel.writeString(this.sectionId);
        }
    }

    private FormItem(String str, g gVar, String str2, List<String> list, boolean z10, CharSequence charSequence, String str3, boolean z11) {
        this.sectionId = str;
        this.item = gVar;
        this.value = str2;
        this.values = list;
        this.isEnabled = z10;
        this.error = charSequence;
        this.condition = str3;
        this.isMultivalued = z11;
    }

    public /* synthetic */ FormItem(String str, g gVar, String str2, List list, boolean z10, CharSequence charSequence, String str3, boolean z11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, gVar, str2, list, z10, charSequence, str3, z11);
    }

    public String getCondition() {
        return this.condition;
    }

    public CharSequence getError() {
        return this.error;
    }

    @NotNull
    public final String getFormItemId() {
        String p10 = getItem().p();
        return p10 == null ? h.a((Object) this) : p10;
    }

    @NotNull
    public g getItem() {
        return this.item;
    }

    public String getSectionId() {
        return this.sectionId;
    }

    public String getValue() {
        return this.value;
    }

    public List<String> getValues() {
        return this.values;
    }

    public boolean isEnabled() {
        return this.isEnabled;
    }

    public boolean isMultivalued() {
        return this.isMultivalued;
    }

    public final boolean isRequired() {
        return Intrinsics.a(getItem().v(), Boolean.TRUE);
    }

    public void setCondition(String str) {
        this.condition = str;
    }

    @NotNull
    public final String toShortString() {
        boolean z10;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(h.a((Object) this));
        sb2.append(" (");
        sb2.append(getSectionId());
        sb2.append('.');
        sb2.append(getItem().p());
        sb2.append(", isRequired=");
        sb2.append(getItem().v());
        sb2.append(", hasValue=");
        String value2 = getValue();
        boolean z11 = false;
        if (value2 == null || value2.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        sb2.append(!z10);
        sb2.append("), hasValues=");
        List<String> values2 = getValues();
        if (values2 == null || values2.isEmpty()) {
            z11 = true;
        }
        sb2.append(!z11);
        sb2.append(')');
        return sb2.toString();
    }

    @NotNull
    public String toString() {
        return h.a((Object) this) + ", " + getSectionId() + '.' + getItem().p();
    }

    @Metadata(bv = {}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0013\b\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006j\u0002`\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b*\u0010+JY\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006j\u0002`\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fHÆ\u0001J\t\u0010\u000f\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0010HÖ\u0001J\u0013\u0010\u0014\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\u0019\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0010HÖ\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010 R'\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006j\u0002`\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010#R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0016X\u0004¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b$\u0010\u001dR\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0004¢\u0006\f\n\u0004\b\u000b\u0010%\u001a\u0004\b\u000b\u0010&R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0016X\u0004¢\u0006\f\n\u0004\b\r\u0010'\u001a\u0004\b(\u0010)¨\u0006,"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/model/FormItem$CountrySelect;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "", "sectionId", "Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "item", "", "Lcom/sumsub/sns/core/data/model/CountryCodeToNameMap;", "countriesMap", "value", "", "isEnabled", "", "error", "copy", "toString", "", "hashCode", "", "other", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "Ljava/lang/String;", "getSectionId", "()Ljava/lang/String;", "Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "getItem", "()Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "Ljava/util/Map;", "getCountriesMap", "()Ljava/util/Map;", "getValue", "Z", "()Z", "Ljava/lang/CharSequence;", "getError", "()Ljava/lang/CharSequence;", "<init>", "(Ljava/lang/String;Lcom/sumsub/sns/core/data/source/applicant/remote/g;Ljava/util/Map;Ljava/lang/String;ZLjava/lang/CharSequence;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
    public static final class CountrySelect extends FormItem {
        @NotNull
        public static final Parcelable.Creator<CountrySelect> CREATOR = new Creator();
        @NotNull
        private final Map<String, String> countriesMap;
        private final CharSequence error;
        private final boolean isEnabled;
        @NotNull
        private final g item;
        @NotNull
        private final String sectionId;
        private final String value;

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class Creator implements Parcelable.Creator<CountrySelect> {
            @NotNull
            public final CountrySelect createFromParcel(@NotNull Parcel parcel) {
                String readString = parcel.readString();
                g gVar = (g) parcel.readParcelable(CountrySelect.class.getClassLoader());
                int readInt = parcel.readInt();
                LinkedHashMap linkedHashMap = new LinkedHashMap(readInt);
                for (int i10 = 0; i10 != readInt; i10++) {
                    linkedHashMap.put(parcel.readString(), parcel.readString());
                }
                return new CountrySelect(readString, gVar, linkedHashMap, parcel.readString(), parcel.readInt() != 0, (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel));
            }

            @NotNull
            public final CountrySelect[] newArray(int i10) {
                return new CountrySelect[i10];
            }
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ CountrySelect(String str, g gVar, Map map, String str2, boolean z10, CharSequence charSequence, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, gVar, (i10 & 4) != 0 ? n0.i() : map, str2, (i10 & 16) != 0 ? true : z10, (i10 & 32) != 0 ? null : charSequence);
        }

        public static /* synthetic */ CountrySelect copy$default(CountrySelect countrySelect, String str, g gVar, Map<String, String> map, String str2, boolean z10, CharSequence charSequence, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = countrySelect.getSectionId();
            }
            if ((i10 & 2) != 0) {
                gVar = countrySelect.getItem();
            }
            g gVar2 = gVar;
            if ((i10 & 4) != 0) {
                map = countrySelect.countriesMap;
            }
            Map<String, String> map2 = map;
            if ((i10 & 8) != 0) {
                str2 = countrySelect.getValue();
            }
            String str3 = str2;
            if ((i10 & 16) != 0) {
                z10 = countrySelect.isEnabled();
            }
            boolean z11 = z10;
            if ((i10 & 32) != 0) {
                charSequence = countrySelect.getError();
            }
            return countrySelect.copy(str, gVar2, map2, str3, z11, charSequence);
        }

        @NotNull
        public final CountrySelect copy(@NotNull String str, @NotNull g gVar, @NotNull Map<String, String> map, String str2, boolean z10, CharSequence charSequence) {
            return new CountrySelect(str, gVar, map, str2, z10, charSequence);
        }

        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CountrySelect)) {
                return false;
            }
            CountrySelect countrySelect = (CountrySelect) obj;
            return Intrinsics.a(getSectionId(), countrySelect.getSectionId()) && Intrinsics.a(getItem(), countrySelect.getItem()) && Intrinsics.a(this.countriesMap, countrySelect.countriesMap) && Intrinsics.a(getValue(), countrySelect.getValue()) && isEnabled() == countrySelect.isEnabled() && Intrinsics.a(getError(), countrySelect.getError());
        }

        @NotNull
        public final Map<String, String> getCountriesMap() {
            return this.countriesMap;
        }

        public CharSequence getError() {
            return this.error;
        }

        @NotNull
        public g getItem() {
            return this.item;
        }

        @NotNull
        public String getSectionId() {
            return this.sectionId;
        }

        public String getValue() {
            return this.value;
        }

        public int hashCode() {
            int i10 = 0;
            int hashCode = ((((((getSectionId().hashCode() * 31) + getItem().hashCode()) * 31) + this.countriesMap.hashCode()) * 31) + (getValue() == null ? 0 : getValue().hashCode())) * 31;
            boolean isEnabled2 = isEnabled();
            if (isEnabled2) {
                isEnabled2 = true;
            }
            int i11 = (hashCode + (isEnabled2 ? 1 : 0)) * 31;
            if (getError() != null) {
                i10 = getError().hashCode();
            }
            return i11 + i10;
        }

        public boolean isEnabled() {
            return this.isEnabled;
        }

        @NotNull
        public String toString() {
            return "CountrySelect(sectionId=" + getSectionId() + ", item=" + getItem() + ", countriesMap=" + this.countriesMap + ", value=" + getValue() + ", isEnabled=" + isEnabled() + ", error=" + getError() + ')';
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeString(this.sectionId);
            parcel.writeParcelable(this.item, i10);
            Map<String, String> map = this.countriesMap;
            parcel.writeInt(map.size());
            for (Map.Entry next : map.entrySet()) {
                parcel.writeString((String) next.getKey());
                parcel.writeString((String) next.getValue());
            }
            parcel.writeString(this.value);
            parcel.writeInt(this.isEnabled ? 1 : 0);
            TextUtils.writeToParcel(this.error, parcel, i10);
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public CountrySelect(@NotNull String str, @NotNull g gVar, @NotNull Map<String, String> map, String str2, boolean z10, CharSequence charSequence) {
            super(str, gVar, (String) null, (List) null, false, (CharSequence) null, (String) null, false, f.SDK_ASSET_ILLUSTRATION_ROUTING_NUMBER_CONFIRMED_CIRCLE_VALUE, (DefaultConstructorMarker) null);
            this.sectionId = str;
            this.item = gVar;
            this.countriesMap = map;
            this.value = str2;
            this.isEnabled = z10;
            this.error = charSequence;
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ FormItem(java.lang.String r14, com.sumsub.sns.core.data.source.applicant.remote.g r15, java.lang.String r16, java.util.List r17, boolean r18, java.lang.CharSequence r19, java.lang.String r20, boolean r21, int r22, kotlin.jvm.internal.DefaultConstructorMarker r23) {
        /*
            r13 = this;
            r0 = r22
            r1 = r0 & 4
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r6 = r2
            goto L_0x000b
        L_0x0009:
            r6 = r16
        L_0x000b:
            r1 = r0 & 8
            if (r1 == 0) goto L_0x0011
            r7 = r2
            goto L_0x0013
        L_0x0011:
            r7 = r17
        L_0x0013:
            r1 = r0 & 16
            if (r1 == 0) goto L_0x001a
            r1 = 1
            r8 = 1
            goto L_0x001c
        L_0x001a:
            r8 = r18
        L_0x001c:
            r1 = r0 & 32
            if (r1 == 0) goto L_0x0022
            r9 = r2
            goto L_0x0024
        L_0x0022:
            r9 = r19
        L_0x0024:
            r1 = r0 & 64
            if (r1 == 0) goto L_0x002a
            r10 = r2
            goto L_0x002c
        L_0x002a:
            r10 = r20
        L_0x002c:
            r0 = r0 & 128(0x80, float:1.794E-43)
            if (r0 == 0) goto L_0x0033
            r0 = 0
            r11 = 0
            goto L_0x0035
        L_0x0033:
            r11 = r21
        L_0x0035:
            r12 = 0
            r3 = r13
            r4 = r14
            r5 = r15
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.presentation.form.model.FormItem.<init>(java.lang.String, com.sumsub.sns.core.data.source.applicant.remote.g, java.lang.String, java.util.List, boolean, java.lang.CharSequence, java.lang.String, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
