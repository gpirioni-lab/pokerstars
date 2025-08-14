package com.sumsub.sns.core.presentation.base.adapter;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/adapter/SNSHugeIconViewItem;", "Lcom/sumsub/sns/core/presentation/base/adapter/SNSDocumentItem;", "", "toString", "", "hashCode", "", "other", "", "equals", "iconKey", "Ljava/lang/String;", "getIconKey", "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public final class SNSHugeIconViewItem extends SNSDocumentItem {
    @NotNull
    private final String iconKey;

    public SNSHugeIconViewItem(@NotNull String str) {
        super(3);
        this.iconKey = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SNSHugeIconViewItem) && Intrinsics.a(this.iconKey, ((SNSHugeIconViewItem) obj).iconKey);
    }

    @NotNull
    public final String getIconKey() {
        return this.iconKey;
    }

    public int hashCode() {
        return this.iconKey.hashCode();
    }

    @NotNull
    public String toString() {
        return "SNSHugeIconViewItem(iconKey=" + this.iconKey + ')';
    }
}
