package com.sumsub.sns.core.data.source.applicant.remote;

import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¨\u0006\u0004"}, d2 = {"", "delimeter", "Lcom/sumsub/sns/core/data/source/applicant/remote/h;", "a", "idensic-mobile-sdk-internal-core_release"}, k = 2, mv = {1, 7, 1})
public final class i {
    public static final h a(@NotNull String str, @NotNull String str2) {
        List O0 = s.O0(str, new String[]{str2}, false, 0, 6, (Object) null);
        if (O0.size() == 2) {
            return new h((String) O0.get(0), (String) O0.get(1));
        }
        return null;
    }
}
