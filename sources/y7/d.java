package y7;

import com.liveperson.infra.messaging_ui.ConversationActivity;

public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ConversationActivity f18940a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f18941b;

    public /* synthetic */ d(ConversationActivity conversationActivity, String str) {
        this.f18940a = conversationActivity;
        this.f18941b = str;
    }

    public final void run() {
        this.f18940a.U(this.f18941b);
    }
}
