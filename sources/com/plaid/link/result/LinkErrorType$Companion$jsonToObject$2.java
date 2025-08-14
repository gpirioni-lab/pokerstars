package com.plaid.link.result;

import com.plaid.link.result.LinkErrorType;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.y;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "", "Lcom/plaid/link/result/LinkErrorType;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
public final class LinkErrorType$Companion$jsonToObject$2 extends t implements Function0<Map<String, ? extends LinkErrorType>> {
    public static final LinkErrorType$Companion$jsonToObject$2 INSTANCE = new LinkErrorType$Companion$jsonToObject$2();

    public LinkErrorType$Companion$jsonToObject$2() {
        super(0);
    }

    @NotNull
    public final Map<String, LinkErrorType> invoke() {
        LinkErrorType.INVALID_REQUEST invalid_request = LinkErrorType.INVALID_REQUEST.INSTANCE;
        LinkErrorType.INVALID_INPUT invalid_input = LinkErrorType.INVALID_INPUT.INSTANCE;
        LinkErrorType.INSTITUTION_ERROR institution_error = LinkErrorType.INSTITUTION_ERROR.INSTANCE;
        LinkErrorType.RATE_LIMIT_EXCEEDED rate_limit_exceeded = LinkErrorType.RATE_LIMIT_EXCEEDED.INSTANCE;
        LinkErrorType.API_ERROR api_error = LinkErrorType.API_ERROR.INSTANCE;
        LinkErrorType.ITEM_ERROR item_error = LinkErrorType.ITEM_ERROR.INSTANCE;
        LinkErrorType.ASSET_REPORT_ERROR asset_report_error = LinkErrorType.ASSET_REPORT_ERROR.INSTANCE;
        LinkErrorType.RECAPTCHA_ERROR recaptcha_error = LinkErrorType.RECAPTCHA_ERROR.INSTANCE;
        LinkErrorType.OAUTH_ERROR oauth_error = LinkErrorType.OAUTH_ERROR.INSTANCE;
        LinkErrorType.PAYMENT_ERROR payment_error = LinkErrorType.PAYMENT_ERROR.INSTANCE;
        LinkErrorType.BANK_TRANSFER_ERROR bank_transfer_error = LinkErrorType.BANK_TRANSFER_ERROR.INSTANCE;
        LinkErrorType.DEPOSIT_SWITCH_ERROR deposit_switch_error = LinkErrorType.DEPOSIT_SWITCH_ERROR.INSTANCE;
        LinkErrorType.SANDBOX_ERROR sandbox_error = LinkErrorType.SANDBOX_ERROR.INSTANCE;
        return n0.l(y.a(invalid_request.getJson(), invalid_request), y.a(invalid_input.getJson(), invalid_input), y.a(institution_error.getJson(), institution_error), y.a(rate_limit_exceeded.getJson(), rate_limit_exceeded), y.a(api_error.getJson(), api_error), y.a(item_error.getJson(), item_error), y.a(asset_report_error.getJson(), asset_report_error), y.a(recaptcha_error.getJson(), recaptcha_error), y.a(oauth_error.getJson(), oauth_error), y.a(payment_error.getJson(), payment_error), y.a(bank_transfer_error.getJson(), bank_transfer_error), y.a(deposit_switch_error.getJson(), deposit_switch_error), y.a(sandbox_error.getJson(), sandbox_error));
    }
}
