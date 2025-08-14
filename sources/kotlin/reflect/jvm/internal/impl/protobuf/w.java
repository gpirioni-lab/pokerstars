package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.List;

public class w extends RuntimeException {

    /* renamed from: a  reason: collision with root package name */
    private final List<String> f42779a = null;

    public w(q qVar) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public k a() {
        return new k(getMessage());
    }
}
