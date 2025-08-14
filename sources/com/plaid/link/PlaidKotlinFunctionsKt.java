package com.plaid.link;

import com.plaid.link.configuration.LinkPublicKeyConfiguration;
import com.plaid.link.configuration.LinkTokenConfiguration;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

@Metadata(bv = {}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001a\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000\u001a\u001a\u0010\b\u001a\u00020\u00072\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00020\u0000¨\u0006\t"}, d2 = {"Lkotlin/Function1;", "Lcom/plaid/link/configuration/LinkPublicKeyConfiguration$Builder;", "", "initializer", "Lcom/plaid/link/configuration/LinkPublicKeyConfiguration;", "linkConfiguration", "Lcom/plaid/link/configuration/LinkTokenConfiguration$Builder;", "Lcom/plaid/link/configuration/LinkTokenConfiguration;", "linkTokenConfiguration", "link-sdk_release"}, k = 2, mv = {1, 6, 0})
public final class PlaidKotlinFunctionsKt {
    public static final /* synthetic */ LinkPublicKeyConfiguration linkConfiguration(Function1 function1) {
        LinkPublicKeyConfiguration.Builder builder = new LinkPublicKeyConfiguration.Builder();
        function1.invoke(builder);
        return builder.build();
    }

    public static final /* synthetic */ LinkTokenConfiguration linkTokenConfiguration(Function1 function1) {
        LinkTokenConfiguration.Builder builder = new LinkTokenConfiguration.Builder();
        function1.invoke(builder);
        return builder.build();
    }
}
