package com.plaid.link.result;

import com.plaid.link.result.LinkAccountType;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.y;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "", "Lcom/plaid/link/result/LinkAccountType;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
public final class LinkAccountType$Companion$jsonToObject$2 extends t implements Function0<Map<String, ? extends LinkAccountType>> {
    public static final LinkAccountType$Companion$jsonToObject$2 INSTANCE = new LinkAccountType$Companion$jsonToObject$2();

    public LinkAccountType$Companion$jsonToObject$2() {
        super(0);
    }

    @NotNull
    public final Map<String, LinkAccountType> invoke() {
        LinkAccountType.CREDIT credit = LinkAccountType.CREDIT.INSTANCE;
        LinkAccountType.DEPOSITORY depository = LinkAccountType.DEPOSITORY.INSTANCE;
        LinkAccountType.INVESTMENT investment = LinkAccountType.INVESTMENT.INSTANCE;
        LinkAccountType.LOAN loan = LinkAccountType.LOAN.INSTANCE;
        LinkAccountType.OTHER other = LinkAccountType.OTHER.INSTANCE;
        return n0.l(y.a(credit.getJson(), credit), y.a(depository.getJson(), depository), y.a(investment.getJson(), investment), y.a(loan.getJson(), loan), y.a(other.getJson(), other));
    }
}
