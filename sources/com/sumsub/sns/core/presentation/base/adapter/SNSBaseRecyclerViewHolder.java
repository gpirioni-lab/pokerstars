package com.sumsub.sns.core.presentation.base.adapter;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00028\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\n\u001a\u00020\tH\u0004¨\u0006\u000f"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/adapter/SNSBaseRecyclerViewHolder;", "T", "Landroidx/recyclerview/widget/RecyclerView$f0;", "item", "", "itemCount", "", "bind", "(Ljava/lang/Object;I)V", "Landroid/content/Context;", "getContext", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public abstract class SNSBaseRecyclerViewHolder<T> extends RecyclerView.f0 {
    public SNSBaseRecyclerViewHolder(@NotNull View view) {
        super(view);
    }

    public abstract void bind(T t10, int i10);

    /* access modifiers changed from: protected */
    @NotNull
    public final Context getContext() {
        return this.itemView.getContext();
    }
}
