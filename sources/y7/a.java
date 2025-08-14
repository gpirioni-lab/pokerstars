package y7;

import com.liveperson.infra.messaging_ui.ConversationActivity;

public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ConversationActivity f18936a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f18937b;

    public /* synthetic */ a(ConversationActivity conversationActivity, String str) {
        this.f18936a = conversationActivity;
        this.f18937b = str;
    }

    public final void run() {
        this.f18936a.Q(this.f18937b);
    }
}
