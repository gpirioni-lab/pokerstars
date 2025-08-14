package com.sumsub.sns.core.domain.base;

import com.sumsub.log.c;
import com.sumsub.sns.core.common.b0;
import com.sumsub.sns.core.data.listener.SNSErrorHandler;
import com.sumsub.sns.core.data.model.SNSApplicantNotFoundException;
import com.sumsub.sns.core.data.model.SNSException;
import com.sumsub.sns.core.data.model.SNSSDKState;
import com.sumsub.sns.core.data.source.common.a;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001a\u0010\u0004\u001a\u00060\u0001j\u0002`\u0002*\u00020\u00002\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002¨\u0006\u0005"}, d2 = {"Lcom/sumsub/sns/core/data/source/common/a;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "a", "idensic-mobile-sdk-internal-core_release"}, k = 2, mv = {1, 7, 1})
public final class d {
    @NotNull
    public static final Exception a(@NotNull a aVar, @NotNull Exception exc) {
        SNSSDKState sNSSDKState;
        if (exc instanceof SNSException) {
            SNSException sNSException = (SNSException) exc;
            if (sNSException instanceof SNSException.Api) {
                Integer code = ((SNSException.Api) exc).getCode();
                if (code != null && code.intValue() == 401) {
                    sNSSDKState = SNSSDKState.Failed.Unauthorized.INSTANCE;
                } else {
                    sNSSDKState = new SNSSDKState.Failed.Unknown(exc);
                }
                aVar.a(sNSSDKState);
            } else if (sNSException instanceof SNSException.Unknown) {
                aVar.a((SNSSDKState) new SNSSDKState.Failed.Unknown(exc));
            } else if (sNSException instanceof SNSException.Network) {
                aVar.a((SNSSDKState) new SNSSDKState.Failed.NetworkError(exc));
            }
            try {
                SNSErrorHandler errorHandler = b0.f33428a.getErrorHandler();
                if (errorHandler != null) {
                    errorHandler.onError((SNSException) exc);
                }
            } catch (Exception e10) {
                com.sumsub.log.a aVar2 = com.sumsub.log.a.f32454a;
                String a10 = c.a(aVar);
                String message = e10.getMessage();
                if (message == null) {
                    message = "";
                }
                aVar2.e(a10, message, e10);
            }
        } else if (exc instanceof SNSApplicantNotFoundException) {
            aVar.a((SNSSDKState) new SNSSDKState.Failed.ApplicantNotFound(exc));
        }
        return exc;
    }
}
