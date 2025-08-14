package com.sumsub.sns.core.common;

import com.sumsub.sns.core.data.model.SNSException;
import com.sumsub.sns.core.data.model.n;
import com.sumsub.sns.core.data.source.dynamic.b;
import java.io.IOException;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000 \n\u0002\u0010\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u001a\u0018\u0010\u0004\u001a\u00020\u0003*\u00020\u00052\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0002\u001a\u0016\u0010\u0004\u001a\u0004\u0018\u00010\b*\u0004\u0018\u00010\u00002\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\t"}, d2 = {"", "", "payload", "Lcom/sumsub/sns/core/data/model/n;", "a", "Lcom/sumsub/sns/core/data/model/SNSException$Api;", "Lcom/sumsub/sns/core/data/source/dynamic/b$c;", "strings", "", "idensic-mobile-sdk-internal-core_release"}, k = 2, mv = {1, 7, 1})
public final class m {
    public static final n a(@NotNull Throwable th2, Object obj) {
        boolean z10;
        n aVar;
        if (th2 instanceof SNSException.Api) {
            return a((SNSException.Api) th2, obj);
        }
        if (th2 instanceof IOException) {
            z10 = true;
        } else {
            z10 = th2 instanceof SNSException.Network;
        }
        if (z10) {
            aVar = new n.c(th2, obj);
        } else if (th2 instanceof CancellationException) {
            return null;
        } else {
            aVar = new n.a(th2, obj);
        }
        return aVar;
    }

    private static final n a(SNSException.Api api, Object obj) {
        Integer errorCode = api.getErrorCode();
        boolean z10 = false;
        if ((((((((((((((errorCode != null && errorCode.intValue() == 1000) || (errorCode != null && errorCode.intValue() == 1001)) || (errorCode != null && errorCode.intValue() == 1002)) || (errorCode != null && errorCode.intValue() == 1003)) || (errorCode != null && errorCode.intValue() == 1004)) || (errorCode != null && errorCode.intValue() == 1005)) || (errorCode != null && errorCode.intValue() == 1006)) || (errorCode != null && errorCode.intValue() == 1007)) || (errorCode != null && errorCode.intValue() == 2000)) || (errorCode != null && errorCode.intValue() == 2001)) || (errorCode != null && errorCode.intValue() == 2002)) || (errorCode != null && errorCode.intValue() == 2003)) || (errorCode != null && errorCode.intValue() == 2004)) || (errorCode != null && errorCode.intValue() == 2005)) {
            z10 = true;
        }
        if (z10) {
            return new n.d(api.getDescription(), api, obj);
        }
        return new n.a(api, obj);
    }

    public static final String a(Throwable th2, @NotNull b.c cVar) {
        if (th2 instanceof SNSException.Api) {
            return ((SNSException.Api) th2).getDescription();
        }
        if (th2 instanceof SNSException.Network) {
            return cVar.a("sns_oops_network_html");
        }
        return th2 instanceof SNSException.Unknown ? ((SNSException.Unknown) th2).getLocalizedMessage() : "Unknown exception";
    }
}
