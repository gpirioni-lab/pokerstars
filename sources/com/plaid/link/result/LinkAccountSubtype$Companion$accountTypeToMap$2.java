package com.plaid.link.result;

import com.plaid.link.result.LinkAccountSubtype;
import com.plaid.link.result.LinkAccountType;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.y;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00010\u0001H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "Lcom/plaid/link/result/LinkAccountType;", "", "Lcom/plaid/link/result/LinkAccountSubtype;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
public final class LinkAccountSubtype$Companion$accountTypeToMap$2 extends t implements Function0<Map<LinkAccountType, ? extends Map<String, ? extends LinkAccountSubtype>>> {
    public static final LinkAccountSubtype$Companion$accountTypeToMap$2 INSTANCE = new LinkAccountSubtype$Companion$accountTypeToMap$2();

    public LinkAccountSubtype$Companion$accountTypeToMap$2() {
        super(0);
    }

    @NotNull
    public final Map<LinkAccountType, Map<String, LinkAccountSubtype>> invoke() {
        LinkAccountType.CREDIT credit = LinkAccountType.CREDIT.INSTANCE;
        LinkAccountSubtype.Companion companion = LinkAccountSubtype.Companion;
        return n0.l(y.a(credit, companion.getCreditMap()), y.a(LinkAccountType.DEPOSITORY.INSTANCE, companion.getDepositoryMap()), y.a(LinkAccountType.INVESTMENT.INSTANCE, companion.getInvestmentMap()), y.a(LinkAccountType.LOAN.INSTANCE, companion.getLoanMap()));
    }
}
