package androidx.datastore.preferences.protobuf;

import java.io.IOException;

public interface r0 extends s0 {

    public interface a extends s0, Cloneable {
        r0 build();

        r0 buildPartial();

        a d(r0 r0Var);
    }

    void a(k kVar) throws IOException;

    z0<? extends r0> getParserForType();

    int getSerializedSize();

    a newBuilderForType();

    a toBuilder();

    h toByteString();
}
