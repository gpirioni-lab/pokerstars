package oh;

import android.view.View;
import com.sumsub.sns.core.presentation.base.adapter.SNSDocumentItem;
import com.sumsub.sns.core.presentation.base.adapter.holders.SNSDocumentViewHolder;

public final /* synthetic */ class a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SNSDocumentViewHolder f39407a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SNSDocumentItem f39408b;

    public /* synthetic */ a(SNSDocumentViewHolder sNSDocumentViewHolder, SNSDocumentItem sNSDocumentItem) {
        this.f39407a = sNSDocumentViewHolder;
        this.f39408b = sNSDocumentItem;
    }

    public final void onClick(View view) {
        SNSDocumentViewHolder.m20bind$lambda1$lambda0(this.f39407a, this.f39408b, view);
    }
}
