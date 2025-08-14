package com.sumsub.sns.core.presentation.base.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.sumsub.sns.core.common.b0;
import com.sumsub.sns.core.data.model.DocumentType;
import com.sumsub.sns.core.presentation.base.adapter.SNSDocumentViewTypeInfo;
import com.sumsub.sns.core.widget.SNSStepState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u001a\u001a\u00020\f\u0012\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\"\u0010#J\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\t\u0010\u0007\u001a\u00020\u0006HÖ\u0001J\t\u0010\t\u001a\u00020\bHÖ\u0001J\u0013\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\u001a\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0017\u0010\u001e\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006$"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/adapter/SNSDocumentViewItem;", "Lcom/sumsub/sns/core/presentation/base/adapter/SNSDocumentItem;", "Landroid/content/Context;", "context", "Landroid/graphics/drawable/Drawable;", "resolveIcon", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/sumsub/sns/core/widget/SNSStepState;", "state", "Lcom/sumsub/sns/core/widget/SNSStepState;", "getState", "()Lcom/sumsub/sns/core/widget/SNSStepState;", "", "title", "Ljava/lang/CharSequence;", "getTitle", "()Ljava/lang/CharSequence;", "subtitle", "getSubtitle", "isClickable", "Z", "()Z", "Lcom/sumsub/sns/core/presentation/base/adapter/SNSDocumentViewTypeInfo;", "typeInfo", "Lcom/sumsub/sns/core/presentation/base/adapter/SNSDocumentViewTypeInfo;", "getTypeInfo", "()Lcom/sumsub/sns/core/presentation/base/adapter/SNSDocumentViewTypeInfo;", "<init>", "(Lcom/sumsub/sns/core/widget/SNSStepState;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZLcom/sumsub/sns/core/presentation/base/adapter/SNSDocumentViewTypeInfo;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public final class SNSDocumentViewItem extends SNSDocumentItem {
    private final boolean isClickable;
    @NotNull
    private final SNSStepState state;
    private final CharSequence subtitle;
    @NotNull
    private final CharSequence title;
    @NotNull
    private final SNSDocumentViewTypeInfo typeInfo;

    public SNSDocumentViewItem(@NotNull SNSStepState sNSStepState, @NotNull CharSequence charSequence, CharSequence charSequence2, boolean z10, @NotNull SNSDocumentViewTypeInfo sNSDocumentViewTypeInfo) {
        super(1);
        this.state = sNSStepState;
        this.title = charSequence;
        this.subtitle = charSequence2;
        this.isClickable = z10;
        this.typeInfo = sNSDocumentViewTypeInfo;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SNSDocumentViewItem)) {
            return false;
        }
        SNSDocumentViewItem sNSDocumentViewItem = (SNSDocumentViewItem) obj;
        return this.state == sNSDocumentViewItem.state && Intrinsics.a(this.title, sNSDocumentViewItem.title) && Intrinsics.a(this.subtitle, sNSDocumentViewItem.subtitle) && this.isClickable == sNSDocumentViewItem.isClickable && Intrinsics.a(this.typeInfo, sNSDocumentViewItem.typeInfo);
    }

    @NotNull
    public final SNSStepState getState() {
        return this.state;
    }

    public final CharSequence getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final CharSequence getTitle() {
        return this.title;
    }

    @NotNull
    public final SNSDocumentViewTypeInfo getTypeInfo() {
        return this.typeInfo;
    }

    public int hashCode() {
        int hashCode = ((this.state.hashCode() * 31) + this.title.hashCode()) * 31;
        CharSequence charSequence = this.subtitle;
        int hashCode2 = (hashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        boolean z10 = this.isClickable;
        if (z10) {
            z10 = true;
        }
        return ((hashCode2 + (z10 ? 1 : 0)) * 31) + this.typeInfo.hashCode();
    }

    public final boolean isClickable() {
        return this.isClickable;
    }

    public final Drawable resolveIcon(@NotNull Context context) {
        if (this.typeInfo.getType() == SNSDocumentViewTypeInfo.Type.VIDEO_IDENTIFICATION) {
            return b0.f33428a.getIconHandler().onResolveIcon(context, new DocumentType("VIDEO_IDENT").b());
        }
        return b0.f33428a.getIconHandler().onResolveIcon(context, this.typeInfo.getDocument().getType().b());
    }

    @NotNull
    public String toString() {
        return "SNSDocumentViewItem(state=" + this.state + ", title=" + this.title + ", subtitle=" + this.subtitle + ", isClickable=" + this.isClickable + ", typeInfo=" + this.typeInfo + ')';
    }
}
