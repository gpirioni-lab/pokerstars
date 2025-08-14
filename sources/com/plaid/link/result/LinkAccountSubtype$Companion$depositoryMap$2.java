package com.plaid.link.result;

import com.plaid.link.result.LinkAccountSubtype;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.y;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "", "Lcom/plaid/link/result/LinkAccountSubtype$DEPOSITORY;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
public final class LinkAccountSubtype$Companion$depositoryMap$2 extends t implements Function0<Map<String, ? extends LinkAccountSubtype.DEPOSITORY>> {
    public static final LinkAccountSubtype$Companion$depositoryMap$2 INSTANCE = new LinkAccountSubtype$Companion$depositoryMap$2();

    public LinkAccountSubtype$Companion$depositoryMap$2() {
        super(0);
    }

    @NotNull
    public final Map<String, LinkAccountSubtype.DEPOSITORY> invoke() {
        LinkAccountSubtype.DEPOSITORY.ALL all = LinkAccountSubtype.DEPOSITORY.ALL.INSTANCE;
        LinkAccountSubtype.DEPOSITORY.CASH_MANAGEMENT cash_management = LinkAccountSubtype.DEPOSITORY.CASH_MANAGEMENT.INSTANCE;
        LinkAccountSubtype.DEPOSITORY.CD cd2 = LinkAccountSubtype.DEPOSITORY.CD.INSTANCE;
        LinkAccountSubtype.DEPOSITORY.CHECKING checking = LinkAccountSubtype.DEPOSITORY.CHECKING.INSTANCE;
        LinkAccountSubtype.DEPOSITORY.EBT ebt = LinkAccountSubtype.DEPOSITORY.EBT.INSTANCE;
        LinkAccountSubtype.DEPOSITORY.HSA hsa = LinkAccountSubtype.DEPOSITORY.HSA.INSTANCE;
        LinkAccountSubtype.DEPOSITORY.MONEY_MARKET money_market = LinkAccountSubtype.DEPOSITORY.MONEY_MARKET.INSTANCE;
        LinkAccountSubtype.DEPOSITORY.PAYPAL paypal = LinkAccountSubtype.DEPOSITORY.PAYPAL.INSTANCE;
        LinkAccountSubtype.DEPOSITORY.PREPAID prepaid = LinkAccountSubtype.DEPOSITORY.PREPAID.INSTANCE;
        LinkAccountSubtype.DEPOSITORY.SAVINGS savings = LinkAccountSubtype.DEPOSITORY.SAVINGS.INSTANCE;
        return n0.l(y.a(all.getJson(), all), y.a(cash_management.getJson(), cash_management), y.a(cd2.getJson(), cd2), y.a(checking.getJson(), checking), y.a(ebt.getJson(), ebt), y.a(hsa.getJson(), hsa), y.a(money_market.getJson(), money_market), y.a(paypal.getJson(), paypal), y.a(prepaid.getJson(), prepaid), y.a(savings.getJson(), savings));
    }
}
