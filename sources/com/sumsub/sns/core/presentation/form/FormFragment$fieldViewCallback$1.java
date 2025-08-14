package com.sumsub.sns.core.presentation.form;

import com.sumsub.log.a;
import com.sumsub.sns.core.android.PickerLifecycleObserver;
import com.sumsub.sns.core.common.h;
import com.sumsub.sns.core.common.p;
import com.sumsub.sns.core.common.u;
import com.sumsub.sns.core.presentation.form.model.FormItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.n0;
import org.jetbrains.annotations.NotNull;
import wn.n;

@Metadata(bv = {}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u001a\u0010\u000b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0006H\u0016J \u0010\u000e\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00022\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\fH\u0016J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0006H\u0016¨\u0006\u0012"}, d2 = {"com/sumsub/sns/core/presentation/form/FormFragment$fieldViewCallback$1", "Lcom/sumsub/sns/core/presentation/form/FormFieldCallback;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "item", "", "check", "", "url", "onLinkClick", "field", "value", "onValueChanged", "", "values", "onValuesChanged", "onPickFileClick", "fileId", "onDeleteFileClick", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public final class FormFragment$fieldViewCallback$1 implements FormFieldCallback {
    final /* synthetic */ FormFragment this$0;

    FormFragment$fieldViewCallback$1(FormFragment formFragment) {
        this.this$0 = formFragment;
    }

    public void check(@NotNull FormItem formItem) {
    }

    public void onDeleteFileClick(@NotNull FormItem formItem, @NotNull String str) {
        a aVar = a.f32454a;
        String access$getLogTag = this.this$0.getLogTag();
        wg.a.d(aVar, access$getLogTag, "onDeleteFileClick: " + formItem + " -> " + str, (Throwable) null, 4, (Object) null);
        HostViewModel access$getHostViewModel = this.this$0.getHostViewModel();
        if (access$getHostViewModel != null) {
            access$getHostViewModel.onDeleteFiles(formItem, q.e(str));
        }
    }

    public void onLinkClick(@NotNull FormItem formItem, @NotNull String str) {
        p.a(this.this$0, str);
    }

    public void onPickFileClick(@NotNull FormItem formItem) {
        FieldId fieldId = new FieldId(formItem.getSectionId(), formItem.getItem().p());
        a aVar = a.f32454a;
        String access$getLogTag = this.this$0.getLogTag();
        wg.a.d(aVar, access$getLogTag, "onPickFileClick: " + fieldId, (Throwable) null, 4, (Object) null);
        zn.a a10 = u.a();
        String c10 = a10.c(n.c(a10.a(), n0.n(FieldId.class)), fieldId);
        PickerLifecycleObserver access$getObserver$p = this.this$0.observer;
        if (access$getObserver$p != null) {
            access$getObserver$p.a(c10);
        }
    }

    public /* synthetic */ void onValidatePhone(FormItem formItem, boolean z10, boolean z11) {
        ph.a.a(this, formItem, z10, z11);
    }

    public void onValueChanged(@NotNull FormItem formItem, String str) {
        if (!this.this$0.disableSubmitModelUpdates) {
            a aVar = a.f32454a;
            String access$getLogTag = this.this$0.getLogTag();
            wg.a.d(aVar, access$getLogTag, "onValueChanged: " + formItem.toShortString() + " -> " + str, (Throwable) null, 4, (Object) null);
            FormFragment formFragment = this.this$0;
            formFragment.itemErrorMap = h.a(formFragment.itemErrorMap, FormFragmentKt.getFieldId(formItem), null);
            ItemValueCache access$getItemValueCache = this.this$0.getItemValueCache();
            String sectionId = formItem.getSectionId();
            String str2 = "";
            if (sectionId == null) {
                sectionId = str2;
            }
            String p10 = formItem.getItem().p();
            if (p10 != null) {
                str2 = p10;
            }
            access$getItemValueCache.onValueChanged(sectionId, str2, str);
            HostViewModel access$getHostViewModel = this.this$0.getHostViewModel();
            if (access$getHostViewModel != null) {
                access$getHostViewModel.onFieldValueChanged(formItem, str);
            }
            if (!(formItem instanceof FormItem.Hidden)) {
                this.this$0.updateVisibleItems();
            }
        }
    }

    public void onValuesChanged(@NotNull FormItem formItem, List<String> list) {
        if (!this.this$0.disableSubmitModelUpdates) {
            a aVar = a.f32454a;
            String access$getLogTag = this.this$0.getLogTag();
            wg.a.d(aVar, access$getLogTag, "onValuesChanged: " + formItem.toShortString() + " -> " + list, (Throwable) null, 4, (Object) null);
            ItemValueCache access$getItemValueCache = this.this$0.getItemValueCache();
            String sectionId = formItem.getSectionId();
            String str = "";
            if (sectionId == null) {
                sectionId = str;
            }
            String p10 = formItem.getItem().p();
            if (p10 != null) {
                str = p10;
            }
            access$getItemValueCache.onValuesChanged(sectionId, str, list);
            HostViewModel access$getHostViewModel = this.this$0.getHostViewModel();
            if (access$getHostViewModel != null) {
                access$getHostViewModel.onFieldValuesChanged(formItem, list);
            }
            if (!(formItem instanceof FormItem.Hidden)) {
                this.this$0.updateVisibleItems();
            }
        }
    }
}
