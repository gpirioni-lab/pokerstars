package f8;

import com.liveperson.infra.messaging_ui.uicomponents.list.ChatMessageListRecyclerView;

public final /* synthetic */ class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ChatMessageListRecyclerView f18453a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f18454b;

    public /* synthetic */ e(ChatMessageListRecyclerView chatMessageListRecyclerView, String str) {
        this.f18453a = chatMessageListRecyclerView;
        this.f18454b = str;
    }

    public final void run() {
        this.f18453a.r(this.f18454b);
    }
}
