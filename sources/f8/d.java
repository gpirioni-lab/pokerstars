package f8;

import com.liveperson.infra.messaging_ui.uicomponents.list.ChatMessageListRecyclerView;

public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ChatMessageListRecyclerView f18450a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f18451b;

    public /* synthetic */ d(ChatMessageListRecyclerView chatMessageListRecyclerView, String str) {
        this.f18450a = chatMessageListRecyclerView;
        this.f18451b = str;
    }

    public final void run() {
        this.f18450a.s(this.f18451b);
    }
}
