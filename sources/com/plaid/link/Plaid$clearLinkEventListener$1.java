package com.plaid.link;

import com.plaid.link.event.LinkEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/plaid/link/event/LinkEvent;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
public final class Plaid$clearLinkEventListener$1 extends t implements Function1<LinkEvent, Unit> {
    public static final Plaid$clearLinkEventListener$1 INSTANCE = new Plaid$clearLinkEventListener$1();

    public Plaid$clearLinkEventListener$1() {
        super(1);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((LinkEvent) obj);
        return Unit.f39065a;
    }

    public final void invoke(@NotNull LinkEvent linkEvent) {
    }
}
