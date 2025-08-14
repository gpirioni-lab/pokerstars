package kotlin.jvm.functions;

import sk.g;

public interface Function2<P1, P2, R> extends g<R> {
    R invoke(P1 p12, P2 p22);
}
