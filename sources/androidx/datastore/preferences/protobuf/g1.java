package androidx.datastore.preferences.protobuf;

import java.io.IOException;

interface g1<T> {
    void a(T t10, f1 f1Var, p pVar) throws IOException;

    void b(T t10, u1 u1Var) throws IOException;

    boolean equals(T t10, T t11);

    int getSerializedSize(T t10);

    int hashCode(T t10);

    boolean isInitialized(T t10);

    void makeImmutable(T t10);

    void mergeFrom(T t10, T t11);

    T newInstance();
}
