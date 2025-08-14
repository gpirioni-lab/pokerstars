package f8;

import com.liveperson.infra.messaging_ui.uicomponents.list.ChatMessageListRecyclerView;

public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ChatMessageListRecyclerView f18439a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f18440b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f18441c;

    public /* synthetic */ a(ChatMessageListRecyclerView chatMessageListRecyclerView, boolean z10, String str) {
        this.f18439a = chatMessageListRecyclerView;
        this.f18440b = z10;
        this.f18441c = str;
    }

    public final void run() {
        this.f18439a.t(this.f18440b, this.f18441c);
    }
}
