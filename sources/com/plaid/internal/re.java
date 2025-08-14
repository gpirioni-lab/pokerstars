package com.plaid.internal;

import com.plaid.internal.core.protos.link.channel.Channel$Message;
import com.plaid.internal.core.protos.link.workflow.primitives.SdkResult$SDKResult;
import com.plaid.link.result.LinkAccount;
import com.plaid.link.result.LinkAccountBalance;
import com.plaid.link.result.LinkAccountSubtype;
import com.plaid.link.result.LinkAccountVerificationStatus;
import com.plaid.link.result.LinkError;
import com.plaid.link.result.LinkErrorCode;
import com.plaid.link.result.LinkExit;
import com.plaid.link.result.LinkExitMetadata;
import com.plaid.link.result.LinkExitMetadataStatus;
import com.plaid.link.result.LinkInstitution;
import com.plaid.link.result.LinkResult;
import com.plaid.link.result.LinkSuccess;
import com.plaid.link.result.LinkSuccessMetadata;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class re {
    public static final LinkResult a(@NotNull Channel$Message.SDKResult sDKResult) {
        boolean z10;
        boolean z11;
        LinkInstitution linkInstitution = null;
        boolean z12 = false;
        if (sDKResult.getCallback() == SdkResult$SDKResult.b.SDK_RESULT_CALLBACK_SUCCESS) {
            ArrayList arrayList = new ArrayList();
            for (SdkResult$SDKResult.Metadata.Account account : sDKResult.getMetadata().getAccountsList()) {
                arrayList.add(new LinkAccount(account.getId(), account.getName(), account.getMask(), LinkAccountSubtype.Companion.convert(account.getSubtype(), account.getType()), LinkAccountVerificationStatus.Companion.convert(account.getVerificationStatus()), (LinkAccountBalance) null, 32, (DefaultConstructorMarker) null));
            }
            String institutionId = sDKResult.getMetadata().getInstitution().getInstitutionId();
            String name = sDKResult.getMetadata().getInstitution().getName();
            String linkSessionId = sDKResult.getMetadata().getLinkSessionId();
            String metadataJson = sDKResult.getMetadataJson();
            if (institutionId == null || institutionId.length() == 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (!z11) {
                if (name == null || name.length() == 0) {
                    z12 = true;
                }
                if (!z12) {
                    linkInstitution = new LinkInstitution(institutionId, name);
                }
            }
            return new LinkSuccess(sDKResult.getPublicToken(), new LinkSuccessMetadata(linkInstitution, arrayList, linkSessionId, metadataJson));
        } else if (sDKResult.getCallback() != SdkResult$SDKResult.b.SDK_RESULT_CALLBACK_ERROR) {
            return null;
        } else {
            String linkSessionId2 = sDKResult.getMetadata().getLinkSessionId();
            String institutionId2 = sDKResult.getMetadata().getInstitution().getInstitutionId();
            String name2 = sDKResult.getMetadata().getInstitution().getName();
            String requestId = sDKResult.getMetadata().getRequestId();
            LinkExitMetadataStatus fromString = LinkExitMetadataStatus.Companion.fromString(sDKResult.getMetadata().getStatus());
            String metadataJson2 = sDKResult.getMetadataJson();
            if (name2 == null || name2.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                if (institutionId2 == null || institutionId2.length() == 0) {
                    z12 = true;
                }
                if (!z12) {
                    linkInstitution = new LinkInstitution(name2, institutionId2);
                }
            }
            LinkExitMetadata linkExitMetadata = new LinkExitMetadata(fromString, linkInstitution, linkSessionId2, requestId, metadataJson2);
            String errorCode = sDKResult.getError().getErrorCode();
            return new LinkExit(new LinkError(LinkErrorCode.Companion.convert(errorCode), sDKResult.getError().getErrorMessage(), sDKResult.getError().getDisplayMessage(), sDKResult.getErrorJson()), linkExitMetadata);
        }
    }
}
