package com.plaid.internal;

import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent;
import com.plaid.link.event.LinkEvent;
import com.plaid.link.event.LinkEventMetadata;
import com.plaid.link.event.LinkEventName;
import org.jetbrains.annotations.NotNull;

public final class oe {
    @NotNull
    public static final LinkEvent a(@NotNull Common$SDKEvent common$SDKEvent) {
        LinkEventMetadata linkEventMetadata;
        if (common$SDKEvent.hasMetadata()) {
            t7 t7Var = t7.f23303a;
            String brandName = common$SDKEvent.getMetadata().getBrandName();
            linkEventMetadata = t7.a(t7Var, common$SDKEvent.getMetadata().getErrorCode(), common$SDKEvent.getMetadata().getErrorMessage(), common$SDKEvent.getMetadata().getErrorType(), common$SDKEvent.getMetadata().getExitStatus(), common$SDKEvent.getMetadata().getInstitutionId(), common$SDKEvent.getMetadata().getInstitutionName(), common$SDKEvent.getMetadata().getInstitutionSearchQuery(), common$SDKEvent.getMetadata().getLinkSessionId(), common$SDKEvent.getMetadata().getMfaType(), common$SDKEvent.getMetadata().getRequestId(), common$SDKEvent.getMetadata().getTimestamp(), common$SDKEvent.getMetadata().getViewName(), brandName, common$SDKEvent.getMetadata().getSelection(), (String) null, (String) null, 49152);
        } else {
            linkEventMetadata = t7.a(t7.f23303a, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, "", (String) null, (String) null, "", (String) null, common$SDKEvent.getMetadata().getBrandName(), (String) null, (String) null, (String) null, 60287);
        }
        return new LinkEvent(LinkEventName.Companion.fromString$link_sdk_release(common$SDKEvent.getEventName()), linkEventMetadata);
    }
}
