package f8;

import com.liveperson.infra.messaging_ui.uicomponents.list.ChatMessageListRecyclerView;

public final /* synthetic */ class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ChatMessageListRecyclerView f18456a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f18457b;

    public /* synthetic */ f(ChatMessageListRecyclerView chatMessageListRecyclerView, String str) {
        this.f18456a = chatMessageListRecyclerView;
        this.f18457b = str;
    }

    public final void run() {
        this.f18456a.q(this.f18457b);
    }
}
