package com.plaid.link;

import com.plaid.internal.l4;
import com.plaid.internal.l9;
import com.plaid.link.event.LinkEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "event", "Lcom/plaid/link/event/LinkEvent;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
public final class Plaid$setLinkEventListener$1 extends t implements Function1<LinkEvent, Unit> {
    public final /* synthetic */ Function1<LinkEvent, Unit> $linkEventListener;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Plaid$setLinkEventListener$1(Function1<? super LinkEvent, Unit> function1) {
        super(1);
        this.$linkEventListener = function1;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((LinkEvent) obj);
        return Unit.f39065a;
    }

    public final void invoke(@NotNull LinkEvent linkEvent) {
        ((l4) Plaid.getComponent$link_sdk_release()).i().a(new l9(linkEvent.getEventName().getJson(), linkEvent.getMetadata().toMap()));
        this.$linkEventListener.invoke(linkEvent);
    }
}
