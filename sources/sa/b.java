package sa;

import e7.c;
import x8.a;
import x8.c;

public class b extends c {

    /* renamed from: a  reason: collision with root package name */
    private final j0 f27971a;

    b(j0 j0Var) {
        this.f27971a = j0Var;
    }

    /* access modifiers changed from: protected */
    public a a(String str) {
        if ("cqm.ExConversationChangeNotification".equals(str)) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("FLOW_RESPONSES_GeneralMessagingResponseHandler", "Creating general response - ExConversationChangeNotification - for message type :" + str);
            return e7.b.a(this.f27971a);
        }
        c.a aVar = e7.c.f18403c;
        if (str.equals(aVar.b())) {
            u7.c cVar2 = u7.c.f17176a;
            cVar2.a("FLOW_RESPONSES_GeneralMessagingResponseHandler", "Creating general response - MessagingEventNotification - for message type :" + str);
            return aVar.a(this.f27971a);
        }
        u7.c cVar3 = u7.c.f17176a;
        r7.a aVar2 = r7.a.ERR_000000BC;
        cVar3.d("FLOW_RESPONSES_GeneralMessagingResponseHandler", aVar2, "Couldn't find general response for message type :" + str);
        return null;
    }
}
