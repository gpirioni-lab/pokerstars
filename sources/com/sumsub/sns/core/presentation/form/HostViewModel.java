package com.sumsub.sns.core.presentation.form;

import android.content.Context;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.sumsub.sns.core.presentation.form.model.FormItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import on.l0;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001:\u0003\u0019\u001a\u001bJ\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J \u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\bH\u0016J&\u0010\u0011\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\bH\u0016J\u001e\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\bH\u0016R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001cÀ\u0006\u0001"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/HostViewModel;", "", "Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "field", "", "value", "", "onFieldValueChanged", "", "values", "onFieldValuesChanged", "Landroid/content/Context;", "requireContext", "Lcom/sumsub/sns/core/presentation/form/FieldId;", "fieldId", "Landroid/net/Uri;", "listOf", "onPickedFiles", "item", "onDeleteFiles", "Lon/l0;", "Lcom/sumsub/sns/core/presentation/form/HostViewModel$FormViewState;", "getFormViewState", "()Lon/l0;", "formViewState", "FormViewState", "Page", "ValidationStrings", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public interface HostViewModel {

    @Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\b\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u001f\u0010 J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/HostViewModel$FormViewState;", "", "", "toString", "", "hashCode", "other", "", "equals", "currentPageIndex", "I", "getCurrentPageIndex", "()I", "", "Lcom/sumsub/sns/core/presentation/form/HostViewModel$Page;", "pages", "Ljava/util/List;", "getPages", "()Ljava/util/List;", "mimeTypes", "Ljava/lang/String;", "getMimeTypes", "()Ljava/lang/String;", "Lcom/sumsub/sns/core/presentation/form/HostViewModel$ValidationStrings;", "validationStrings", "Lcom/sumsub/sns/core/presentation/form/HostViewModel$ValidationStrings;", "getValidationStrings", "()Lcom/sumsub/sns/core/presentation/form/HostViewModel$ValidationStrings;", "getCurrentPage", "()Lcom/sumsub/sns/core/presentation/form/HostViewModel$Page;", "currentPage", "<init>", "(ILjava/util/List;Ljava/lang/String;Lcom/sumsub/sns/core/presentation/form/HostViewModel$ValidationStrings;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
    public static final class FormViewState {
        private final int currentPageIndex;
        private final String mimeTypes;
        @NotNull
        private final List<Page> pages;
        private final ValidationStrings validationStrings;

        public FormViewState(int i10, @NotNull List<Page> list, String str, ValidationStrings validationStrings2) {
            this.currentPageIndex = i10;
            this.pages = list;
            this.mimeTypes = str;
            this.validationStrings = validationStrings2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FormViewState)) {
                return false;
            }
            FormViewState formViewState = (FormViewState) obj;
            return this.currentPageIndex == formViewState.currentPageIndex && Intrinsics.a(this.pages, formViewState.pages) && Intrinsics.a(this.mimeTypes, formViewState.mimeTypes) && Intrinsics.a(this.validationStrings, formViewState.validationStrings);
        }

        public final Page getCurrentPage() {
            return (Page) z.k0(this.pages, this.currentPageIndex);
        }

        public final int getCurrentPageIndex() {
            return this.currentPageIndex;
        }

        public final String getMimeTypes() {
            return this.mimeTypes;
        }

        @NotNull
        public final List<Page> getPages() {
            return this.pages;
        }

        public final ValidationStrings getValidationStrings() {
            return this.validationStrings;
        }

        public int hashCode() {
            int hashCode = ((this.currentPageIndex * 31) + this.pages.hashCode()) * 31;
            String str = this.mimeTypes;
            int i10 = 0;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            ValidationStrings validationStrings2 = this.validationStrings;
            if (validationStrings2 != null) {
                i10 = validationStrings2.hashCode();
            }
            return hashCode2 + i10;
        }

        @NotNull
        public String toString() {
            return "FormViewState(currentPageIndex=" + this.currentPageIndex + ", pages=" + this.pages + ", mimeTypes=" + this.mimeTypes + ", validationStrings=" + this.validationStrings + ')';
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0010\u001a\u00020\u0004\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a¢\u0006\u0004\b \u0010!J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\n\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0010\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lcom/sumsub/sns/core/presentation/form/HostViewModel$Page;", "Landroid/os/Parcelable;", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "index", "I", "getIndex", "()I", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "subtitle", "getSubtitle", "", "Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "items", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
    public static final class Page implements Parcelable {
        @NotNull
        public static final Parcelable.Creator<Page> CREATOR = new Creator();
        private final int index;
        @NotNull
        private final List<FormItem> items;
        private final String subtitle;
        private final String title;

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Page> {
            @NotNull
            public final Page createFromParcel(@NotNull Parcel parcel) {
                int readInt = parcel.readInt();
                String readString = parcel.readString();
                String readString2 = parcel.readString();
                int readInt2 = parcel.readInt();
                ArrayList arrayList = new ArrayList(readInt2);
                for (int i10 = 0; i10 != readInt2; i10++) {
                    arrayList.add(parcel.readParcelable(Page.class.getClassLoader()));
                }
                return new Page(readInt, readString, readString2, arrayList);
            }

            @NotNull
            public final Page[] newArray(int i10) {
                return new Page[i10];
            }
        }

        public Page(int i10, String str, String str2, @NotNull List<? extends FormItem> list) {
            this.index = i10;
            this.title = str;
            this.subtitle = str2;
            this.items = list;
        }

        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Page)) {
                return false;
            }
            Page page = (Page) obj;
            return this.index == page.index && Intrinsics.a(this.title, page.title) && Intrinsics.a(this.subtitle, page.subtitle) && Intrinsics.a(this.items, page.items);
        }

        public final int getIndex() {
            return this.index;
        }

        @NotNull
        public final List<FormItem> getItems() {
            return this.items;
        }

        public final String getSubtitle() {
            return this.subtitle;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            int i10 = this.index * 31;
            String str = this.title;
            int i11 = 0;
            int hashCode = (i10 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.subtitle;
            if (str2 != null) {
                i11 = str2.hashCode();
            }
            return ((hashCode + i11) * 31) + this.items.hashCode();
        }

        @NotNull
        public String toString() {
            return "Page(index=" + this.index + ", title=" + this.title + ", subtitle=" + this.subtitle + ", items=" + this.items + ')';
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(this.index);
            parcel.writeString(this.title);
            parcel.writeString(this.subtitle);
            List<FormItem> list = this.items;
            parcel.writeInt(list.size());
            for (FormItem writeParcelable : list) {
                parcel.writeParcelable(writeParcelable, i10);
            }
        }
    }

    @NotNull
    l0<FormViewState> getFormViewState();

    void onDeleteFiles(@NotNull FormItem formItem, @NotNull List<String> list);

    void onFieldValueChanged(@NotNull FormItem formItem, String str);

    void onFieldValuesChanged(@NotNull FormItem formItem, List<String> list);

    void onPickedFiles(@NotNull Context context, @NotNull FieldId fieldId, @NotNull List<? extends Uri> list);

    @Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\n\u001a\u0004\b\f\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/HostViewModel$ValidationStrings;", "", "", "toString", "", "hashCode", "other", "", "equals", "isRequired", "Ljava/lang/String;", "()Ljava/lang/String;", "isNotValid", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
    public static final class ValidationStrings {
        private final String isNotValid;
        private final String isRequired;

        public ValidationStrings() {
            this((String) null, (String) null, 3, (DefaultConstructorMarker) null);
        }

        public ValidationStrings(String str, String str2) {
            this.isRequired = str;
            this.isNotValid = str2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ValidationStrings)) {
                return false;
            }
            ValidationStrings validationStrings = (ValidationStrings) obj;
            return Intrinsics.a(this.isRequired, validationStrings.isRequired) && Intrinsics.a(this.isNotValid, validationStrings.isNotValid);
        }

        public int hashCode() {
            String str = this.isRequired;
            int i10 = 0;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.isNotValid;
            if (str2 != null) {
                i10 = str2.hashCode();
            }
            return hashCode + i10;
        }

        public final String isNotValid() {
            return this.isNotValid;
        }

        public final String isRequired() {
            return this.isRequired;
        }

        @NotNull
        public String toString() {
            return "ValidationStrings(isRequired=" + this.isRequired + ", isNotValid=" + this.isNotValid + ')';
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ ValidationStrings(String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2);
        }
    }
}
