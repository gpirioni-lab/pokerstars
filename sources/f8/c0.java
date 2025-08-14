package f8;

import com.liveperson.infra.messaging_ui.uicomponents.list.ChatMessageListRecyclerView;
import com.liveperson.infra.messaging_ui.uicomponents.list.n;

public final /* synthetic */ class c0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n.e f18448a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ChatMessageListRecyclerView f18449b;

    public /* synthetic */ c0(n.e eVar, ChatMessageListRecyclerView chatMessageListRecyclerView) {
        this.f18448a = eVar;
        this.f18449b = chatMessageListRecyclerView;
    }

    public final void run() {
        this.f18448a.q(this.f18449b);
    }
}
