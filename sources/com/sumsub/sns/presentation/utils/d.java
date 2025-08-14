package com.sumsub.sns.presentation.utils;

import com.plaid.internal.f;
import com.sumsub.sns.core.data.model.h;
import com.sumsub.sns.core.data.source.applicant.remote.g;
import com.sumsub.sns.core.data.source.applicant.remote.m;
import com.sumsub.sns.core.presentation.form.model.FormItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import sk.r;

@Metadata(bv = {}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0016\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001¨\u0006\u0005"}, d2 = {"Lcom/sumsub/sns/core/data/model/h$e;", "", "id", "Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "a", "idensic-mobile-sdk-internal_release"}, k = 2, mv = {1, 7, 1})
public final class d {
    public static /* synthetic */ FormItem a(h.e eVar, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        return a(eVar, str);
    }

    @NotNull
    public static final FormItem a(@NotNull h.e eVar, String str) {
        if (eVar instanceof h.e.a) {
            h.e.a aVar = (h.e.a) eVar;
            List<h.e.a.C0552a> h10 = aVar.h();
            ArrayList arrayList = new ArrayList(s.u(h10, 10));
            for (h.e.a.C0552a aVar2 : h10) {
                arrayList.add(new m(aVar2.c(), aVar2.d()));
            }
            g gVar = new g(str, aVar.i(), (String) null, (String) null, (Boolean) null, (String) null, (String) null, (String) null, (List) arrayList, (int) f.SDK_ASSET_ILLUSTRATION_ROUTING_NUMBER_CONFIRMED_CIRCLE_VALUE, (DefaultConstructorMarker) null);
            m mVar = (m) z.k0(arrayList, aVar.g());
            return new FormItem.SelectDropdown(gVar, "appdata", mVar != null ? mVar.e() : null, false, (CharSequence) null, 24, (DefaultConstructorMarker) null);
        } else if (eVar instanceof h.e.b) {
            return new FormItem.Description(((h.e.b) eVar).e().toString(), "appdata");
        } else {
            throw new r();
        }
    }
}
