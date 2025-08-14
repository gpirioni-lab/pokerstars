package com.sumsub.sns.presentation.screen.questionnary.model;

import com.sumsub.sns.core.presentation.form.FieldId;
import com.sumsub.sns.core.presentation.form.HostViewModel;
import com.sumsub.sns.core.presentation.form.model.FormItem;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002\"\u0018\u0010\u0003\u001a\u00020\u0002*\u00020\u00048@X\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"", "Lcom/sumsub/sns/core/presentation/form/HostViewModel$Page;", "Lcom/sumsub/sns/core/presentation/form/FieldId;", "fieldId", "Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "a", "(Lcom/sumsub/sns/core/presentation/form/model/FormItem;)Lcom/sumsub/sns/core/presentation/form/FieldId;", "idensic-mobile-sdk-internal_release"}, k = 2, mv = {1, 7, 1})
public final class f {
    public static final FormItem a(@NotNull List<HostViewModel.Page> list, @NotNull FieldId fieldId) {
        T t10;
        Iterator<HostViewModel.Page> it = list.iterator();
        do {
            t10 = null;
            if (!it.hasNext()) {
                break;
            }
            Iterator<T> it2 = it.next().getItems().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                T next = it2.next();
                if (Intrinsics.a(a((FormItem) next), fieldId)) {
                    t10 = next;
                    break;
                }
            }
            t10 = (FormItem) t10;
        } while (t10 == null);
        return t10;
    }

    @NotNull
    public static final FieldId a(@NotNull FormItem formItem) {
        String sectionId = formItem.getSectionId();
        String str = "";
        if (sectionId == null) {
            sectionId = str;
        }
        String p10 = formItem.getItem().p();
        if (p10 != null) {
            str = p10;
        }
        return new FieldId(sectionId, str);
    }
}
