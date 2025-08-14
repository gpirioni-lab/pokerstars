package com.sumsub.sns.core.common;

import com.sumsub.sns.core.data.model.remote.n;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import sk.y;

@Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002J\u001a\u0010\u0007\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003R\"\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/sumsub/sns/core/common/w0;", "", "", "", "Lcom/sumsub/sns/core/data/model/remote/n;", "tinInfo", "", "a", "tin", "country", "", "Lkotlin/text/Regex;", "Ljava/util/Map;", "formats", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class w0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private Map<String, Regex> f33555a = n0.i();

    public final boolean a(@NotNull String str, String str2) {
        Object obj;
        if (str2 == null || (obj = str2.toUpperCase(Locale.ROOT)) == null) {
            obj = Boolean.TRUE;
        }
        Regex regex = this.f33555a.get(obj);
        if (regex != null) {
            return regex.g(str);
        }
        return true;
    }

    public final void a(@NotNull Map<String, n> map) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry next : map.entrySet()) {
            String d10 = ((n) next.getValue()).d();
            Pair a10 = d10 != null ? y.a(((String) next.getKey()).toUpperCase(Locale.ROOT), new Regex(d10)) : null;
            if (a10 != null) {
                arrayList.add(a10);
            }
        }
        this.f33555a = n0.t(arrayList);
    }
}
