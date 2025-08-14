package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.InputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.a;
import kotlin.reflect.jvm.internal.impl.protobuf.q;

public abstract class b<MessageType extends q> implements s<MessageType> {

    /* renamed from: a  reason: collision with root package name */
    private static final g f42664a = g.c();

    private MessageType e(MessageType messagetype) throws k {
        if (messagetype == null || messagetype.isInitialized()) {
            return messagetype;
        }
        throw f(messagetype).a().i(messagetype);
    }

    private w f(MessageType messagetype) {
        if (messagetype instanceof a) {
            return ((a) messagetype).b();
        }
        return new w(messagetype);
    }

    /* renamed from: g */
    public MessageType d(InputStream inputStream, g gVar) throws k {
        return e(j(inputStream, gVar));
    }

    /* renamed from: h */
    public MessageType a(InputStream inputStream, g gVar) throws k {
        return e(k(inputStream, gVar));
    }

    /* renamed from: i */
    public MessageType b(d dVar, g gVar) throws k {
        return e(l(dVar, gVar));
    }

    public MessageType j(InputStream inputStream, g gVar) throws k {
        try {
            int read = inputStream.read();
            if (read == -1) {
                return null;
            }
            return k(new a.C0781a.C0782a(inputStream, e.B(read, inputStream)), gVar);
        } catch (IOException e10) {
            throw new k(e10.getMessage());
        }
    }

    public MessageType k(InputStream inputStream, g gVar) throws k {
        e g10 = e.g(inputStream);
        MessageType messagetype = (q) c(g10, gVar);
        try {
            g10.a(0);
            return messagetype;
        } catch (k e10) {
            throw e10.i(messagetype);
        }
    }

    public MessageType l(d dVar, g gVar) throws k {
        MessageType messagetype;
        try {
            e o10 = dVar.o();
            messagetype = (q) c(o10, gVar);
            o10.a(0);
            return messagetype;
        } catch (k e10) {
            throw e10.i(messagetype);
        } catch (k e11) {
            throw e11;
        }
    }
}
