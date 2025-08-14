package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;

public interface q extends r {

    public interface a extends Cloneable, r {
        q build();

        a g(e eVar, g gVar) throws IOException;
    }

    void a(f fVar) throws IOException;

    s<? extends q> getParserForType();

    int getSerializedSize();

    a newBuilderForType();

    a toBuilder();
}
