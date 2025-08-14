package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.r0;

public abstract class b<MessageType extends r0> implements z0<MessageType> {

    /* renamed from: a  reason: collision with root package name */
    private static final p f4996a = p.b();

    private MessageType c(MessageType messagetype) throws b0 {
        if (messagetype == null || messagetype.isInitialized()) {
            return messagetype;
        }
        throw d(messagetype).a().i(messagetype);
    }

    private m1 d(MessageType messagetype) {
        if (messagetype instanceof a) {
            return ((a) messagetype).g();
        }
        return new m1(messagetype);
    }

    /* renamed from: e */
    public MessageType a(h hVar, p pVar) throws b0 {
        return c(f(hVar, pVar));
    }

    public MessageType f(h hVar, p pVar) throws b0 {
        MessageType messagetype;
        try {
            i o10 = hVar.o();
            messagetype = (r0) b(o10, pVar);
            o10.a(0);
            return messagetype;
        } catch (b0 e10) {
            throw e10.i(messagetype);
        } catch (b0 e11) {
            throw e11;
        }
    }
}
