package com.sumsub.sns.core.widget.autocompletePhone.bottomsheet;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.w;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.textfield.TextInputLayout;
import com.sumsub.sns.core.R$drawable;
import com.sumsub.sns.core.R$id;
import com.sumsub.sns.core.R$layout;
import com.sumsub.sns.core.common.b0;
import com.sumsub.sns.core.data.listener.SNSIconHandler;
import com.sumsub.sns.core.presentation.base.adapter.decorator.DividersItemDecoration;
import com.sumsub.sns.core.presentation.helper.ThemeHelper;
import com.sumsub.sns.core.theme.SNSColorElement;
import com.sumsub.sns.core.theme.SNSMetricElement;
import com.sumsub.sns.core.theme.SNSTypographyElement;
import com.sumsub.sns.core.theme.d;
import com.sumsub.sns.core.widget.SNSBottomSheetView;
import com.sumsub.sns.core.widget.SNSToolbarView;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import th.a;
import th.b;
import th.c;

@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\b\b\u0016\u0018\u0000 72\u00020\u0001:\u0006789:;<B\u0005¢\u0006\u0002\u0010\u0002J$\u0010\u0014\u001a\u00020\u00152\n\u0010\u0016\u001a\u00060\u0017R\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u001aH\u0015J\u0014\u0010\u001b\u001a\u00060\u0017R\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0017\u0010\u001e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001f\u001a\u00020 H\u0014¢\u0006\u0002\u0010!J\b\u0010\"\u001a\u00020\u0006H\u0002J\u0010\u0010#\u001a\u00020\u00152\u0006\u0010$\u001a\u00020%H\u0016J\u0012\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J&\u0010*\u001a\u0004\u0018\u00010 2\u0006\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u001d2\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\u0010\u0010.\u001a\u00020\u00152\u0006\u0010$\u001a\u00020%H\u0016J\u001a\u0010/\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020 2\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\u0010\u00100\u001a\u00020\u00152\u0006\u00101\u001a\u000202H\u0002J\u001b\u00103\u001a\u00020\u000f*\u00020\u001a2\b\u00104\u001a\u0004\u0018\u000105H\u0000¢\u0006\u0002\b6R\u000e\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u00068BX\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000f8BX\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8BX\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011¨\u0006="}, d2 = {"Lcom/sumsub/sns/core/widget/autocompletePhone/bottomsheet/SNSPickerDialog;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "()V", "internalPickerCallback", "Lcom/sumsub/sns/core/widget/autocompletePhone/bottomsheet/SNSPickerDialog$PickerCallBack;", "itemLayoutId", "", "getItemLayoutId", "()I", "pickerCallBack", "getPickerCallBack", "()Lcom/sumsub/sns/core/widget/autocompletePhone/bottomsheet/SNSPickerDialog$PickerCallBack;", "setPickerCallBack", "(Lcom/sumsub/sns/core/widget/autocompletePhone/bottomsheet/SNSPickerDialog$PickerCallBack;)V", "showSearch", "", "getShowSearch", "()Z", "sortAlphabetically", "getSortAlphabetically", "bindItemViewHolder", "", "holder", "Lcom/sumsub/sns/core/widget/autocompletePhone/bottomsheet/SNSPickerDialog$PickerItemViewHolder;", "position", "item", "Lcom/sumsub/sns/core/widget/autocompletePhone/bottomsheet/SNSPickerDialog$Item;", "createItemViewHolder", "parentView", "Landroid/view/ViewGroup;", "getThemeBackgroundColor", "view", "Landroid/view/View;", "(Landroid/view/View;)Ljava/lang/Integer;", "getWindowHeight", "onCancel", "dialog", "Landroid/content/DialogInterface;", "onCreateDialog", "Landroid/app/Dialog;", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "onDismiss", "onViewCreated", "setupFullHeight", "bottomSheetDialog", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "isEligibleForQuery", "query", "", "isEligibleForQuery$idensic_mobile_sdk_ui_release", "Companion", "DiffCallBack", "Item", "ItemAdapter", "PickerCallBack", "PickerItemViewHolder", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class SNSPickerDialog extends BottomSheetDialogFragment {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @NotNull
    private final PickerCallBack internalPickerCallback = new SNSPickerDialog$internalPickerCallback$1(this);
    private PickerCallBack pickerCallBack;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0000XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0000XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0000XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0000XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0000XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0000XT¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004¨\u0006\r"}, d2 = {"Lcom/sumsub/sns/core/widget/autocompletePhone/bottomsheet/SNSPickerDialog$Companion;", "", "", "EXTRA_ITEMS", "Ljava/lang/String;", "EXTRA_ITEM_LAYOUT_ID", "EXTRA_REQUEST_KEY", "EXTRA_RESULT_KEY", "EXTRA_SHOW_SEARCH", "EXTRA_SORT", "TAG", "<init>", "()V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B#\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/sumsub/sns/core/widget/autocompletePhone/bottomsheet/SNSPickerDialog$DiffCallBack;", "Landroidx/recyclerview/widget/h$b;", "", "getOldListSize", "getNewListSize", "oldItemPosition", "newItemPosition", "", "areItemsTheSame", "areContentsTheSame", "", "Lcom/sumsub/sns/core/widget/autocompletePhone/bottomsheet/SNSPickerDialog$Item;", "oldList", "Ljava/util/List;", "newList", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
    private static final class DiffCallBack extends h.b {
        @NotNull
        private final List<Item> newList;
        @NotNull
        private final List<Item> oldList;

        public DiffCallBack(@NotNull List<Item> list, @NotNull List<Item> list2) {
            this.oldList = list;
            this.newList = list2;
        }

        public boolean areContentsTheSame(int i10, int i11) {
            return Intrinsics.a(this.oldList.get(i10), this.newList.get(i11));
        }

        public boolean areItemsTheSame(int i10, int i11) {
            return Intrinsics.a(this.oldList.get(i10), this.newList.get(i11));
        }

        public int getNewListSize() {
            return this.newList.size();
        }

        public int getOldListSize() {
            return this.oldList.size();
        }
    }

    @Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\n\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/sumsub/sns/core/widget/autocompletePhone/bottomsheet/SNSPickerDialog$Item;", "Landroid/os/Parcelable;", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "id", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "title", "getTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
    public static final class Item implements Parcelable {
        @NotNull
        public static final Parcelable.Creator<Item> CREATOR = new Creator();
        @NotNull

        /* renamed from: id  reason: collision with root package name */
        private final String f34812id;
        @NotNull
        private final String title;

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Item> {
            @NotNull
            public final Item createFromParcel(@NotNull Parcel parcel) {
                return new Item(parcel.readString(), parcel.readString());
            }

            @NotNull
            public final Item[] newArray(int i10) {
                return new Item[i10];
            }
        }

        public Item(@NotNull String str, @NotNull String str2) {
            this.f34812id = str;
            this.title = str2;
        }

        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Item)) {
                return false;
            }
            Item item = (Item) obj;
            return Intrinsics.a(this.f34812id, item.f34812id) && Intrinsics.a(this.title, item.title);
        }

        @NotNull
        public final String getId() {
            return this.f34812id;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (this.f34812id.hashCode() * 31) + this.title.hashCode();
        }

        @NotNull
        public String toString() {
            return "Item(id=" + this.f34812id + ", title=" + this.title + ')';
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeString(this.f34812id);
            parcel.writeString(this.title);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\b\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00030\u00012\u00020\u0004B7\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0016\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\b\u0012\u00060\u0002R\u00020\u00030\u0018¢\u0006\u0004\b!\u0010\"J\u001c\u0010\t\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u001c\u0010\r\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0007H\u0016J\b\u0010\u000e\u001a\u00020\u0007H\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016R\u001c\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R$\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\b\u0012\u00060\u0002R\u00020\u00030\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00120\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00120\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lcom/sumsub/sns/core/widget/autocompletePhone/bottomsheet/SNSPickerDialog$ItemAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/sumsub/sns/core/widget/autocompletePhone/bottomsheet/SNSPickerDialog$PickerItemViewHolder;", "Lcom/sumsub/sns/core/widget/autocompletePhone/bottomsheet/SNSPickerDialog;", "Landroid/widget/Filterable;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "holder", "position", "", "onBindViewHolder", "getItemCount", "Landroid/widget/Filter;", "getFilter", "", "Lcom/sumsub/sns/core/widget/autocompletePhone/bottomsheet/SNSPickerDialog$Item;", "items", "[Lcom/sumsub/sns/core/widget/autocompletePhone/bottomsheet/SNSPickerDialog$Item;", "Ljava/text/Collator;", "collator", "Ljava/text/Collator;", "Lkotlin/Function1;", "itemViewHolderFactory", "Lkotlin/jvm/functions/Function1;", "Ljava/util/Comparator;", "itemComparator", "Ljava/util/Comparator;", "", "filteredItems", "Ljava/util/List;", "<init>", "(Lcom/sumsub/sns/core/widget/autocompletePhone/bottomsheet/SNSPickerDialog;[Lcom/sumsub/sns/core/widget/autocompletePhone/bottomsheet/SNSPickerDialog$Item;Ljava/text/Collator;Lkotlin/jvm/functions/Function1;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
    private final class ItemAdapter extends RecyclerView.h<PickerItemViewHolder> implements Filterable {
        @NotNull
        private final Collator collator;
        /* access modifiers changed from: private */
        @NotNull
        public final List<Item> filteredItems;
        /* access modifiers changed from: private */
        @NotNull
        public final Comparator<Item> itemComparator;
        @NotNull
        private final Function1<ViewGroup, PickerItemViewHolder> itemViewHolderFactory;
        /* access modifiers changed from: private */
        public final Item[] items;

        public ItemAdapter(Item[] itemArr, @NotNull Collator collator2, @NotNull Function1<? super ViewGroup, PickerItemViewHolder> function1) {
            this.items = itemArr;
            this.collator = collator2;
            this.itemViewHolderFactory = function1;
            a aVar = new a(this);
            this.itemComparator = aVar;
            ArrayList arrayList = new ArrayList();
            if (itemArr != null) {
                boolean unused = w.A(arrayList, itemArr);
            }
            if (SNSPickerDialog.this.getSortAlphabetically()) {
                Collections.sort(arrayList, aVar);
            }
            this.filteredItems = arrayList;
        }

        /* access modifiers changed from: private */
        /* renamed from: itemComparator$lambda-0  reason: not valid java name */
        public static final int m60itemComparator$lambda0(ItemAdapter itemAdapter, Item item, Item item2) {
            return itemAdapter.collator.compare(item.getTitle(), item2.getTitle());
        }

        @NotNull
        public Filter getFilter() {
            return new SNSPickerDialog$ItemAdapter$getFilter$1(this, SNSPickerDialog.this);
        }

        public int getItemCount() {
            return this.filteredItems.size();
        }

        public void onBindViewHolder(@NotNull PickerItemViewHolder pickerItemViewHolder, int i10) {
            pickerItemViewHolder.bind(i10, this.filteredItems.get(i10));
        }

        @NotNull
        public PickerItemViewHolder onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
            return this.itemViewHolderFactory.invoke(viewGroup);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/sumsub/sns/core/widget/autocompletePhone/bottomsheet/SNSPickerDialog$PickerCallBack;", "", "onCancel", "", "onDialogClose", "onDismiss", "onItemSelected", "item", "Lcom/sumsub/sns/core/widget/autocompletePhone/bottomsheet/SNSPickerDialog$Item;", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface PickerCallBack {
        void onCancel();

        void onDialogClose();

        void onDismiss();

        void onItemSelected(@NotNull Item item);
    }

    @Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\f"}, d2 = {"Lcom/sumsub/sns/core/widget/autocompletePhone/bottomsheet/SNSPickerDialog$PickerItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "", "position", "Lcom/sumsub/sns/core/widget/autocompletePhone/bottomsheet/SNSPickerDialog$Item;", "item", "", "bind", "Landroid/view/View;", "itemView", "<init>", "(Lcom/sumsub/sns/core/widget/autocompletePhone/bottomsheet/SNSPickerDialog;Landroid/view/View;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
    protected final class PickerItemViewHolder extends RecyclerView.f0 {
        public PickerItemViewHolder(@NotNull View view) {
            super(view);
        }

        public final void bind(int i10, @NotNull Item item) {
            SNSPickerDialog.this.bindItemViewHolder(this, i10, item);
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: bindItemViewHolder$lambda-10  reason: not valid java name */
    public static final void m57bindItemViewHolder$lambda10(SNSPickerDialog sNSPickerDialog, Item item, View view) {
        sNSPickerDialog.internalPickerCallback.onItemSelected(item);
    }

    /* access modifiers changed from: private */
    public final PickerItemViewHolder createItemViewHolder(ViewGroup viewGroup) {
        Integer color;
        RippleDrawable rippleDrawable;
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(getItemLayoutId(), viewGroup, false);
        ThemeHelper themeHelper = ThemeHelper.INSTANCE;
        d customTheme = themeHelper.getCustomTheme();
        if (!(customTheme == null || (color = themeHelper.getColor(customTheme, SNSColorElement.LIST_SELECTED_ITEM_BACKGROUND, themeHelper.isDarkTheme(inflate))) == null)) {
            int intValue = color.intValue();
            Drawable background = inflate.getBackground();
            if (background instanceof RippleDrawable) {
                rippleDrawable = (RippleDrawable) background;
            } else {
                rippleDrawable = null;
            }
            if (rippleDrawable != null) {
                rippleDrawable.setColor(ColorStateList.valueOf(intValue));
            }
        }
        return new PickerItemViewHolder(inflate);
    }

    private final int getItemLayoutId() {
        return requireArguments().getInt("extra_item_layout_id");
    }

    private final boolean getShowSearch() {
        return requireArguments().getBoolean("extra_show_search", true);
    }

    /* access modifiers changed from: private */
    public final boolean getSortAlphabetically() {
        return requireArguments().getBoolean("extra_sort", true);
    }

    private final int getWindowHeight() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        requireActivity().getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    /* access modifiers changed from: private */
    /* renamed from: onCreateDialog$lambda-0  reason: not valid java name */
    public static final void m58onCreateDialog$lambda0(SNSPickerDialog sNSPickerDialog, DialogInterface dialogInterface) {
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogInterface;
        if (sNSPickerDialog.getShowSearch()) {
            sNSPickerDialog.setupFullHeight(bottomSheetDialog);
        } else {
            BottomSheetBehavior.from((FrameLayout) bottomSheetDialog.findViewById(R$id.design_bottom_sheet)).setFitToContents(true);
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: onViewCreated$lambda-4  reason: not valid java name */
    public static final void m59onViewCreated$lambda4(SNSPickerDialog sNSPickerDialog, View view) {
        PickerCallBack pickerCallBack2 = sNSPickerDialog.pickerCallBack;
        if (pickerCallBack2 != null) {
            pickerCallBack2.onDialogClose();
        }
        sNSPickerDialog.dismiss();
    }

    private final void setupFullHeight(BottomSheetDialog bottomSheetDialog) {
        MaterialShapeDrawable materialShapeDrawable;
        SNSBottomSheetView sNSBottomSheetView;
        Float metricDimension;
        FrameLayout frameLayout = (FrameLayout) bottomSheetDialog.findViewById(R$id.design_bottom_sheet);
        BottomSheetBehavior from = BottomSheetBehavior.from(frameLayout);
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        int windowHeight = getWindowHeight();
        if (layoutParams != null) {
            layoutParams.height = windowHeight;
        }
        frameLayout.setLayoutParams(layoutParams);
        Integer themeBackgroundColor = getThemeBackgroundColor(frameLayout);
        if (themeBackgroundColor != null) {
            int intValue = themeBackgroundColor.intValue();
            Drawable background = frameLayout.getBackground();
            if (background instanceof MaterialShapeDrawable) {
                materialShapeDrawable = (MaterialShapeDrawable) background;
            } else {
                materialShapeDrawable = null;
            }
            if (materialShapeDrawable != null) {
                ThemeHelper themeHelper = ThemeHelper.INSTANCE;
                d customTheme = themeHelper.getCustomTheme();
                if (!(customTheme == null || (metricDimension = themeHelper.getMetricDimension(customTheme, SNSMetricElement.BOTTOM_SHEET_CORNER_RADIUS)) == null)) {
                    materialShapeDrawable.setCornerSize(metricDimension.floatValue());
                }
                materialShapeDrawable.setFillColor(ColorStateList.valueOf(intValue));
                View findViewById = frameLayout.findViewById(R$id.sns_bottom_sheet);
                if (findViewById instanceof SNSBottomSheetView) {
                    sNSBottomSheetView = (SNSBottomSheetView) findViewById;
                } else {
                    sNSBottomSheetView = null;
                }
                if (sNSBottomSheetView != null) {
                    sNSBottomSheetView.setBackground((Drawable) null);
                }
            } else {
                frameLayout.setBackgroundColor(0);
            }
        }
        from.setState(3);
    }

    /* access modifiers changed from: protected */
    public void bindItemViewHolder(@NotNull PickerItemViewHolder pickerItemViewHolder, int i10, @NotNull Item item) {
        View view = pickerItemViewHolder.itemView;
        ((TextView) view.findViewById(16908308)).setText(item.getTitle());
        view.setOnClickListener(new c(this, item));
    }

    public final PickerCallBack getPickerCallBack() {
        return this.pickerCallBack;
    }

    /* access modifiers changed from: protected */
    public Integer getThemeBackgroundColor(@NotNull View view) {
        ThemeHelper themeHelper = ThemeHelper.INSTANCE;
        d customTheme = themeHelper.getCustomTheme();
        if (customTheme != null) {
            return themeHelper.getColor(customTheme, SNSColorElement.BOTTOM_SHEET_BACKGROUND, themeHelper.isDarkTheme(view));
        }
        return null;
    }

    public final boolean isEligibleForQuery$idensic_mobile_sdk_ui_release(@NotNull Item item, CharSequence charSequence) {
        boolean z10;
        if (charSequence == null || charSequence.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return true;
        }
        return s.U(item.getTitle(), charSequence, true);
    }

    public void onCancel(@NotNull DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        PickerCallBack pickerCallBack2 = this.pickerCallBack;
        if (pickerCallBack2 != null) {
            pickerCallBack2.onCancel();
        }
    }

    @NotNull
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog onCreateDialog = super.onCreateDialog(bundle);
        onCreateDialog.setOnShowListener(new b(this));
        return onCreateDialog;
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i10;
        if (getShowSearch()) {
            i10 = R$layout.sns_picker_dialog;
        } else {
            i10 = R$layout.sns_picker_dialog_no_search;
        }
        return layoutInflater.inflate(i10, viewGroup, false);
    }

    public void onDismiss(@NotNull DialogInterface dialogInterface) {
        PickerCallBack pickerCallBack2 = this.pickerCallBack;
        if (pickerCallBack2 != null) {
            pickerCallBack2.onDismiss();
        }
        super.onDismiss(dialogInterface);
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        Item[] itemArr;
        boolean z10;
        EditText editText;
        EditText editText2;
        float f10;
        float f11;
        EditText editText3;
        Parcelable[] parcelableArray;
        super.onViewCreated(view, bundle);
        SNSToolbarView sNSToolbarView = (SNSToolbarView) view.findViewById(R$id.sns_toolbar);
        if (sNSToolbarView != null) {
            Drawable onResolveIcon = b0.f33428a.getIconHandler().onResolveIcon(requireContext(), SNSIconHandler.SNSCommonIcons.CLOSE.getImageName());
            if (onResolveIcon == null) {
                onResolveIcon = androidx.core.content.res.h.f(requireContext().getResources(), R$drawable.sns_ic_close, requireContext().getTheme());
            }
            sNSToolbarView.setCloseButtonDrawable(onResolveIcon);
        }
        if (sNSToolbarView != null) {
            sNSToolbarView.setOnCloseButtonClickListener(new a(this));
        }
        TextInputLayout textInputLayout = (TextInputLayout) view.findViewById(R$id.sns_editor_layout);
        ViewGroup.LayoutParams layoutParams = null;
        w.a(this).b(new SNSPickerDialog$onViewCreated$2(this, textInputLayout, (kotlin.coroutines.d<? super SNSPickerDialog$onViewCreated$2>) null));
        if (textInputLayout != null) {
            Drawable onResolveIcon2 = b0.f33428a.getIconHandler().onResolveIcon(requireContext(), SNSIconHandler.SNSCommonIcons.SEARCH.getImageName());
            if (onResolveIcon2 == null) {
                onResolveIcon2 = androidx.core.content.res.h.f(requireContext().getResources(), R$drawable.sns_ic_search, requireContext().getTheme());
            }
            textInputLayout.setStartIconDrawable(onResolveIcon2);
        }
        Bundle arguments = getArguments();
        boolean z11 = false;
        if (arguments == null || (parcelableArray = arguments.getParcelableArray("extra_items")) == null) {
            itemArr = null;
        } else {
            ArrayList arrayList = new ArrayList();
            for (Parcelable parcelable : parcelableArray) {
                if (parcelable instanceof Item) {
                    arrayList.add(parcelable);
                }
            }
            itemArr = (Item[]) arrayList.toArray(new Item[0]);
        }
        ItemAdapter itemAdapter = new ItemAdapter(itemArr, Collator.getInstance(b0.f33428a.getLocale()), new SNSPickerDialog$onViewCreated$adapter$1(this));
        if (!(textInputLayout == null || (editText3 = textInputLayout.getEditText()) == null)) {
            editText3.addTextChangedListener(new SNSPickerDialog$onViewCreated$$inlined$doOnTextChanged$1(itemAdapter, textInputLayout));
        }
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R$id.sns_list);
        if (recyclerView != null) {
            recyclerView.getLayoutManager();
        }
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(requireContext(), 1, false));
        }
        if (recyclerView != null) {
            recyclerView.setAdapter(itemAdapter);
        }
        if (!getShowSearch()) {
            if (recyclerView != null) {
                layoutParams = recyclerView.getLayoutParams();
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = 0;
                recyclerView.setLayoutParams(layoutParams);
            }
        }
        ThemeHelper themeHelper = ThemeHelper.INSTANCE;
        d customTheme = themeHelper.getCustomTheme();
        if (customTheme != null) {
            SNSColorElement sNSColorElement = SNSColorElement.LIST_SEPARATOR;
            if (recyclerView != null) {
                z10 = themeHelper.isDarkTheme(recyclerView);
            } else {
                z10 = false;
            }
            Integer color = themeHelper.getColor(customTheme, sNSColorElement, z10);
            Float metricDimension = themeHelper.getMetricDimension(customTheme, SNSMetricElement.LIST_SEPARATOR_HEIGHT);
            if (!(color == null || recyclerView == null)) {
                Float metricDimension2 = themeHelper.getMetricDimension(customTheme, SNSMetricElement.LIST_SEPARATOR_MARGIN_LEFT);
                float f12 = 0.0f;
                if (metricDimension2 != null) {
                    f10 = metricDimension2.floatValue();
                } else {
                    f10 = 0.0f;
                }
                Float metricDimension3 = themeHelper.getMetricDimension(customTheme, SNSMetricElement.LIST_SEPARATOR_MARGIN_RIGHT);
                if (metricDimension3 != null) {
                    f12 = metricDimension3.floatValue();
                }
                if (metricDimension != null) {
                    f11 = metricDimension.floatValue();
                } else {
                    f11 = (float) com.sumsub.sns.core.common.h.a(1);
                }
                recyclerView.addItemDecoration(new DividersItemDecoration(f10, f12, f11, color.intValue()));
            }
            SNSColorElement sNSColorElement2 = SNSColorElement.FIELD_PLACEHOLDER;
            if (recyclerView != null) {
                z11 = themeHelper.isDarkTheme(recyclerView);
            }
            Integer color2 = themeHelper.getColor(customTheme, sNSColorElement2, z11);
            if (color2 != null) {
                int intValue = color2.intValue();
                if (!(textInputLayout == null || (editText2 = textInputLayout.getEditText()) == null)) {
                    editText2.setHintTextColor(intValue);
                }
            }
            if (textInputLayout != null && (editText = textInputLayout.getEditText()) != null) {
                themeHelper.applyTheme(editText, SNSTypographyElement.SUBTITLE2, SNSColorElement.FIELD_CONTENT);
            }
        }
    }

    public final void setPickerCallBack(PickerCallBack pickerCallBack2) {
        this.pickerCallBack = pickerCallBack2;
    }
}
