package com.sumsub.sns.core.presentation.support;

import android.graphics.drawable.Drawable;
import com.sumsub.sns.core.data.model.SNSSupportItem;
import com.sumsub.sns.core.data.source.dynamic.b;
import com.sumsub.sns.core.data.source.extensions.a;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import com.sumsub.sns.core.widget.SNSStepState;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u000f\u0010B\u001f\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0003\u001a\u00020\u0002H\u0014J\b\u0010\u0005\u001a\u00020\u0004H\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/sumsub/sns/core/presentation/support/SNSSupportViewModel;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel;", "Lcom/sumsub/sns/core/presentation/support/SNSSupportViewModel$ViewState;", "getDefaultState", "", "onPrepared", "Lcom/sumsub/sns/core/data/source/extensions/a;", "extensionProvider", "Lcom/sumsub/sns/core/data/source/extensions/a;", "Lcom/sumsub/sns/core/data/source/common/a;", "commonRepository", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "dataRepository", "<init>", "(Lcom/sumsub/sns/core/data/source/extensions/a;Lcom/sumsub/sns/core/data/source/common/a;Lcom/sumsub/sns/core/data/source/dynamic/b;)V", "SupportItem", "ViewState", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public final class SNSSupportViewModel extends SNSViewModel<ViewState> {
    /* access modifiers changed from: private */
    @NotNull
    public final a extensionProvider;

    @Metadata(bv = {}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\t\b\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001f\u0010 J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001c¨\u0006!"}, d2 = {"Lcom/sumsub/sns/core/presentation/support/SNSSupportViewModel$SupportItem;", "", "", "toString", "", "hashCode", "other", "", "equals", "Lcom/sumsub/sns/core/data/model/SNSSupportItem;", "item", "Lcom/sumsub/sns/core/data/model/SNSSupportItem;", "getItem", "()Lcom/sumsub/sns/core/data/model/SNSSupportItem;", "Lcom/sumsub/sns/core/widget/SNSStepState;", "stepState", "Lcom/sumsub/sns/core/widget/SNSStepState;", "getStepState", "()Lcom/sumsub/sns/core/widget/SNSStepState;", "Landroid/graphics/drawable/Drawable;", "icon", "Landroid/graphics/drawable/Drawable;", "getIcon", "()Landroid/graphics/drawable/Drawable;", "", "title", "Ljava/lang/CharSequence;", "getTitle", "()Ljava/lang/CharSequence;", "subtitle", "getSubtitle", "<init>", "(Lcom/sumsub/sns/core/data/model/SNSSupportItem;Lcom/sumsub/sns/core/widget/SNSStepState;Landroid/graphics/drawable/Drawable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
    public static final class SupportItem {
        private final Drawable icon;
        @NotNull
        private final SNSSupportItem item;
        @NotNull
        private final SNSStepState stepState;
        private final CharSequence subtitle;
        private final CharSequence title;

        public SupportItem(@NotNull SNSSupportItem sNSSupportItem, @NotNull SNSStepState sNSStepState, Drawable drawable, CharSequence charSequence, CharSequence charSequence2) {
            this.item = sNSSupportItem;
            this.stepState = sNSStepState;
            this.icon = drawable;
            this.title = charSequence;
            this.subtitle = charSequence2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SupportItem)) {
                return false;
            }
            SupportItem supportItem = (SupportItem) obj;
            return Intrinsics.a(this.item, supportItem.item) && this.stepState == supportItem.stepState && Intrinsics.a(this.icon, supportItem.icon) && Intrinsics.a(this.title, supportItem.title) && Intrinsics.a(this.subtitle, supportItem.subtitle);
        }

        public final Drawable getIcon() {
            return this.icon;
        }

        @NotNull
        public final SNSSupportItem getItem() {
            return this.item;
        }

        @NotNull
        public final SNSStepState getStepState() {
            return this.stepState;
        }

        public final CharSequence getSubtitle() {
            return this.subtitle;
        }

        public final CharSequence getTitle() {
            return this.title;
        }

        public int hashCode() {
            int hashCode = ((this.item.hashCode() * 31) + this.stepState.hashCode()) * 31;
            Drawable drawable = this.icon;
            int i10 = 0;
            int hashCode2 = (hashCode + (drawable == null ? 0 : drawable.hashCode())) * 31;
            CharSequence charSequence = this.title;
            int hashCode3 = (hashCode2 + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
            CharSequence charSequence2 = this.subtitle;
            if (charSequence2 != null) {
                i10 = charSequence2.hashCode();
            }
            return hashCode3 + i10;
        }

        @NotNull
        public String toString() {
            return "SupportItem(item=" + this.item + ", stepState=" + this.stepState + ", icon=" + this.icon + ", title=" + this.title + ", subtitle=" + this.subtitle + ')';
        }
    }

    public SNSSupportViewModel(@NotNull a aVar, @NotNull com.sumsub.sns.core.data.source.common.a aVar2, @NotNull b bVar) {
        super(aVar2, bVar);
        this.extensionProvider = aVar;
    }

    /* access modifiers changed from: protected */
    public void onPrepared() {
        super.onPrepared();
        SNSViewModel.updateState$default(this, false, new SNSSupportViewModel$onPrepared$1(this, (d<? super SNSSupportViewModel$onPrepared$1>) null), 1, (Object) null);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public ViewState getDefaultState() {
        return new ViewState((CharSequence) null, (CharSequence) null, (List) null, 7, (DefaultConstructorMarker) null);
    }

    @Metadata(bv = {}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\b\u0018\u00002\u00020\u0001B/\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0018\u0010\u0019J1\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/sumsub/sns/core/presentation/support/SNSSupportViewModel$ViewState;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;", "", "title", "subtitle", "", "Lcom/sumsub/sns/core/presentation/support/SNSSupportViewModel$SupportItem;", "supportItems", "copy", "", "toString", "", "hashCode", "", "other", "", "equals", "Ljava/lang/CharSequence;", "getTitle", "()Ljava/lang/CharSequence;", "getSubtitle", "Ljava/util/List;", "getSupportItems", "()Ljava/util/List;", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/util/List;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
    public static final class ViewState implements SNSViewModel.SNSViewModelState {
        private final CharSequence subtitle;
        @NotNull
        private final List<SupportItem> supportItems;
        private final CharSequence title;

        public ViewState() {
            this((CharSequence) null, (CharSequence) null, (List) null, 7, (DefaultConstructorMarker) null);
        }

        public ViewState(CharSequence charSequence, CharSequence charSequence2, @NotNull List<SupportItem> list) {
            this.title = charSequence;
            this.subtitle = charSequence2;
            this.supportItems = list;
        }

        @NotNull
        public final ViewState copy(CharSequence charSequence, CharSequence charSequence2, @NotNull List<SupportItem> list) {
            return new ViewState(charSequence, charSequence2, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ViewState)) {
                return false;
            }
            ViewState viewState = (ViewState) obj;
            return Intrinsics.a(this.title, viewState.title) && Intrinsics.a(this.subtitle, viewState.subtitle) && Intrinsics.a(this.supportItems, viewState.supportItems);
        }

        public final CharSequence getSubtitle() {
            return this.subtitle;
        }

        @NotNull
        public final List<SupportItem> getSupportItems() {
            return this.supportItems;
        }

        public final CharSequence getTitle() {
            return this.title;
        }

        public int hashCode() {
            CharSequence charSequence = this.title;
            int i10 = 0;
            int hashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
            CharSequence charSequence2 = this.subtitle;
            if (charSequence2 != null) {
                i10 = charSequence2.hashCode();
            }
            return ((hashCode + i10) * 31) + this.supportItems.hashCode();
        }

        @NotNull
        public String toString() {
            return "ViewState(title=" + this.title + ", subtitle=" + this.subtitle + ", supportItems=" + this.supportItems + ')';
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ ViewState(CharSequence charSequence, CharSequence charSequence2, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : charSequence, (i10 & 2) != 0 ? null : charSequence2, (i10 & 4) != 0 ? r.j() : list);
        }
    }
}
