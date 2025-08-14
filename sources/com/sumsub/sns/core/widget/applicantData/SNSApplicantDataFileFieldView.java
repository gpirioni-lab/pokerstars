package com.sumsub.sns.core.widget.applicantData;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.l2;
import com.sumsub.sns.core.R$attr;
import com.sumsub.sns.core.R$id;
import com.sumsub.sns.core.R$layout;
import com.sumsub.sns.core.R$style;
import com.sumsub.sns.core.R$styleable;
import com.sumsub.sns.core.common.b0;
import com.sumsub.sns.core.common.h;
import com.sumsub.sns.core.data.listener.SNSIconHandler;
import com.sumsub.sns.core.widget.SNSAddFileItemView;
import com.sumsub.sns.core.widget.SNSFileItemView;
import com.sumsub.sns.core.widget.SNSStepState;
import com.sumsub.sns.core.widget.SNSStepStateKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001>B1\b\u0007\u0012\u0006\u00106\u001a\u000205\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u000107\u0012\b\b\u0002\u0010:\u001a\u000209\u0012\b\b\u0002\u0010;\u001a\u000209¢\u0006\u0004\b<\u0010=J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002R*\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00078\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR6\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R*\u0010\u0016\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u00158\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR*\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001c8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R0\u0010%\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u0005\u0018\u00010#8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0016\u0010.\u001a\u0004\u0018\u00010+8BX\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-R(\u00101\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00078V@VX\u000e¢\u0006\f\u001a\u0004\b/\u0010\f\"\u0004\b0\u0010\u000eR(\u00104\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00078V@VX\u000e¢\u0006\f\u001a\u0004\b2\u0010\f\"\u0004\b3\u0010\u000e¨\u0006?"}, d2 = {"Lcom/sumsub/sns/core/widget/applicantData/SNSApplicantDataFileFieldView;", "Lcom/sumsub/sns/core/widget/applicantData/SNSApplicantDataBaseFieldView;", "", "Lcom/sumsub/sns/core/widget/applicantData/SNSApplicantDataFileFieldView$Attachment;", "items", "", "populateViewItems", "", "value", "pickFileLabel", "Ljava/lang/CharSequence;", "getPickFileLabel", "()Ljava/lang/CharSequence;", "setPickFileLabel", "(Ljava/lang/CharSequence;)V", "files", "Ljava/util/List;", "getFiles", "()Ljava/util/List;", "setFiles", "(Ljava/util/List;)V", "", "showPickFile", "Z", "getShowPickFile", "()Z", "setShowPickFile", "(Z)V", "Lkotlin/Function0;", "pickFileClickListener", "Lkotlin/jvm/functions/Function0;", "getPickFileClickListener", "()Lkotlin/jvm/functions/Function0;", "setPickFileClickListener", "(Lkotlin/jvm/functions/Function0;)V", "Lkotlin/Function1;", "", "deleteFileClickListener", "Lkotlin/jvm/functions/Function1;", "getDeleteFileClickListener", "()Lkotlin/jvm/functions/Function1;", "setDeleteFileClickListener", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", "getFilesView", "()Landroid/view/ViewGroup;", "filesView", "getError", "setError", "error", "getLabel", "setLabel", "label", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Attachment", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public final class SNSApplicantDataFileFieldView extends SNSApplicantDataBaseFieldView {
    private Function1<? super String, Unit> deleteFileClickListener;
    @NotNull
    private List<Attachment> files;
    private Function0<Unit> pickFileClickListener;
    @NotNull
    private CharSequence pickFileLabel;
    private boolean showPickFile;

    @Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/sumsub/sns/core/widget/applicantData/SNSApplicantDataFileFieldView$Attachment;", "", "", "toString", "", "hashCode", "other", "", "equals", "id", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "label", "getLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
    public static final class Attachment {
        @NotNull

        /* renamed from: id  reason: collision with root package name */
        private final String f34796id;
        private final String label;

        public Attachment(@NotNull String str, String str2) {
            this.f34796id = str;
            this.label = str2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Attachment)) {
                return false;
            }
            Attachment attachment = (Attachment) obj;
            return Intrinsics.a(this.f34796id, attachment.f34796id) && Intrinsics.a(this.label, attachment.label);
        }

        @NotNull
        public final String getId() {
            return this.f34796id;
        }

        public final String getLabel() {
            return this.label;
        }

        public int hashCode() {
            int hashCode = this.f34796id.hashCode() * 31;
            String str = this.label;
            return hashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "Attachment(id=" + this.f34796id + ", label=" + this.label + ')';
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SNSApplicantDataFileFieldView(Context context, AttributeSet attributeSet, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? R$attr.sns_applicantDataFileFieldViewStyle : i10, (i12 & 8) != 0 ? R$style.Widget_SNSApplicantDataFileFieldView : i11);
    }

    private final ViewGroup getFilesView() {
        return (ViewGroup) findViewById(R$id.sns_data_file);
    }

    private final void populateViewItems(List<Attachment> list) {
        ViewGroup filesView = getFilesView();
        if (filesView != null) {
            filesView.removeAllViews();
            Context context = filesView.getContext();
            if (context != null) {
                for (Attachment next : list) {
                    SNSFileItemView sNSFileItemView = new SNSFileItemView(context, (AttributeSet) null, 0, 0, 14, (DefaultConstructorMarker) null);
                    sNSFileItemView.setText(next.getLabel());
                    b0 b0Var = b0.f33428a;
                    sNSFileItemView.setStartIcon(b0Var.getIconHandler().onResolveIcon(context, SNSIconHandler.SNSCommonIcons.IMAGE.getImageName()));
                    sNSFileItemView.setEndIcon(b0Var.getIconHandler().onResolveIcon(context, SNSIconHandler.SNSCommonIcons.DELETE.getImageName()));
                    sNSFileItemView.setEndIconClickListener(new b(this, next));
                    filesView.addView(sNSFileItemView);
                }
                if (this.showPickFile) {
                    SNSAddFileItemView sNSAddFileItemView = new SNSAddFileItemView(context, (AttributeSet) null, 0, 0, 14, (DefaultConstructorMarker) null);
                    sNSAddFileItemView.setText(this.pickFileLabel);
                    sNSAddFileItemView.setStartIcon(b0.f33428a.getIconHandler().onResolveIcon(context, SNSIconHandler.SNSCommonIcons.ATTACHMENT.getImageName()));
                    sNSAddFileItemView.setOnClickListener(new c(this));
                    filesView.addView(sNSAddFileItemView);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: populateViewItems$lambda-6$lambda-5$lambda-4  reason: not valid java name */
    public static final void m44populateViewItems$lambda6$lambda5$lambda4(SNSApplicantDataFileFieldView sNSApplicantDataFileFieldView, Attachment attachment, View view) {
        Function1<? super String, Unit> function1 = sNSApplicantDataFileFieldView.deleteFileClickListener;
        if (function1 != null) {
            function1.invoke(attachment.getId());
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: populateViewItems$lambda-8$lambda-7  reason: not valid java name */
    public static final void m45populateViewItems$lambda8$lambda7(SNSApplicantDataFileFieldView sNSApplicantDataFileFieldView, View view) {
        Function0<Unit> function0 = sNSApplicantDataFileFieldView.pickFileClickListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final Function1<String, Unit> getDeleteFileClickListener() {
        return this.deleteFileClickListener;
    }

    public CharSequence getError() {
        TextView tvError = getTvError();
        if (tvError != null) {
            return tvError.getText();
        }
        return null;
    }

    @NotNull
    public final List<Attachment> getFiles() {
        return this.files;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r0 = r0.getText();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.CharSequence getLabel() {
        /*
            r1 = this;
            android.widget.TextView r0 = r1.getTvLabel$idensic_mobile_sdk_ui_release()
            if (r0 == 0) goto L_0x000c
            java.lang.CharSequence r0 = r0.getText()
            if (r0 != 0) goto L_0x000e
        L_0x000c:
            java.lang.String r0 = ""
        L_0x000e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.widget.applicantData.SNSApplicantDataFileFieldView.getLabel():java.lang.CharSequence");
    }

    public final Function0<Unit> getPickFileClickListener() {
        return this.pickFileClickListener;
    }

    @NotNull
    public final CharSequence getPickFileLabel() {
        return this.pickFileLabel;
    }

    public final boolean getShowPickFile() {
        return this.showPickFile;
    }

    public final void setDeleteFileClickListener(Function1<? super String, Unit> function1) {
        this.deleteFileClickListener = function1;
    }

    public void setError(CharSequence charSequence) {
        int childCount;
        boolean z10;
        SNSStepState sNSStepState;
        TextView tvError = getTvError();
        if (tvError != null) {
            h.a(tvError, charSequence);
        }
        ViewGroup filesView = getFilesView();
        if (filesView != null && (childCount = filesView.getChildCount()) > 0) {
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                View childAt = filesView.getChildAt(i10);
                if (charSequence == null || charSequence.length() == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    sNSStepState = SNSStepState.INIT;
                } else {
                    sNSStepState = SNSStepState.REJECTED;
                }
                SNSStepStateKt.setSnsStepState(childAt, sNSStepState);
                if (i11 < childCount) {
                    i10 = i11;
                } else {
                    return;
                }
            }
        }
    }

    public final void setFiles(@NotNull List<Attachment> list) {
        setError((CharSequence) null);
        populateViewItems(list);
        this.files = list;
    }

    public void setLabel(CharSequence charSequence) {
        TextView tvLabel$idensic_mobile_sdk_ui_release = getTvLabel$idensic_mobile_sdk_ui_release();
        if (tvLabel$idensic_mobile_sdk_ui_release != null) {
            h.a(tvLabel$idensic_mobile_sdk_ui_release, charSequence);
        }
    }

    public final void setPickFileClickListener(Function0<Unit> function0) {
        this.pickFileClickListener = function0;
    }

    public final void setPickFileLabel(@NotNull CharSequence charSequence) {
        Sequence<View> b10;
        View view;
        this.pickFileLabel = charSequence;
        ViewGroup filesView = getFilesView();
        if (filesView != null && (b10 = l2.b(filesView)) != null) {
            Iterator<View> it = b10.iterator();
            while (true) {
                if (!it.hasNext()) {
                    view = null;
                    break;
                }
                view = it.next();
                if (view instanceof SNSAddFileItemView) {
                    break;
                }
            }
            View view2 = view;
            if (view2 != null) {
                ((SNSAddFileItemView) view2).setText(charSequence);
            }
        }
    }

    public final void setShowPickFile(boolean z10) {
        this.showPickFile = z10;
        populateViewItems(this.files);
    }

    public SNSApplicantDataFileFieldView(@NotNull Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.pickFileLabel = "";
        this.files = r.j();
        this.showPickFile = true;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SNSApplicantDataFileFieldView, i10, i11);
        LayoutInflater.from(context).inflate(obtainStyledAttributes.getResourceId(R$styleable.SNSApplicantDataFileFieldView_sns_applicantDataFileFieldLayout, R$layout.sns_layout_applicant_data_file_field_view), this, true);
        obtainStyledAttributes.recycle();
        populateViewItems(r.j());
        onInitializationFinished();
    }
}
