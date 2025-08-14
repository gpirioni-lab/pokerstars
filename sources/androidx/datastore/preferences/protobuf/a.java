package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.a;
import androidx.datastore.preferences.protobuf.a.C0063a;
import androidx.datastore.preferences.protobuf.h;
import androidx.datastore.preferences.protobuf.r0;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public abstract class a<MessageType extends a<MessageType, BuilderType>, BuilderType extends C0063a<MessageType, BuilderType>> implements r0 {
    protected int memoizedHashCode = 0;

    /* renamed from: androidx.datastore.preferences.protobuf.a$a  reason: collision with other inner class name */
    public static abstract class C0063a<MessageType extends a<MessageType, BuilderType>, BuilderType extends C0063a<MessageType, BuilderType>> implements r0.a {
        protected static <T> void b(Iterable<T> iterable, List<? super T> list) {
            a0.a(iterable);
            if (iterable instanceof g0) {
                List<?> underlyingElements = ((g0) iterable).getUnderlyingElements();
                g0 g0Var = (g0) list;
                int size = list.size();
                for (Object next : underlyingElements) {
                    if (next == null) {
                        String str = "Element at index " + (g0Var.size() - size) + " is null.";
                        for (int size2 = g0Var.size() - 1; size2 >= size; size2--) {
                            g0Var.remove(size2);
                        }
                        throw new NullPointerException(str);
                    } else if (next instanceof h) {
                        g0Var.A((h) next);
                    } else {
                        g0Var.add((String) next);
                    }
                }
            } else if (iterable instanceof a1) {
                list.addAll((Collection) iterable);
            } else {
                c(iterable, list);
            }
        }

        private static <T> void c(Iterable<T> iterable, List<? super T> list) {
            if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
                ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
            }
            int size = list.size();
            for (T next : iterable) {
                if (next == null) {
                    String str = "Element at index " + (list.size() - size) + " is null.";
                    for (int size2 = list.size() - 1; size2 >= size; size2--) {
                        list.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                list.add(next);
            }
        }

        protected static m1 h(r0 r0Var) {
            return new m1(r0Var);
        }

        /* access modifiers changed from: protected */
        public abstract BuilderType e(MessageType messagetype);

        /* renamed from: f */
        public BuilderType d(r0 r0Var) {
            if (getDefaultInstanceForType().getClass().isInstance(r0Var)) {
                return e((a) r0Var);
            }
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
    }

    protected static <T> void b(Iterable<T> iterable, List<? super T> list) {
        C0063a.b(iterable, list);
    }

    private String f(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    /* access modifiers changed from: package-private */
    public int c() {
        throw new UnsupportedOperationException();
    }

    /* access modifiers changed from: package-private */
    public int e(g1 g1Var) {
        int c10 = c();
        if (c10 != -1) {
            return c10;
        }
        int serializedSize = g1Var.getSerializedSize(this);
        h(serializedSize);
        return serializedSize;
    }

    /* access modifiers changed from: package-private */
    public m1 g() {
        return new m1(this);
    }

    /* access modifiers changed from: package-private */
    public void h(int i10) {
        throw new UnsupportedOperationException();
    }

    public void i(OutputStream outputStream) throws IOException {
        k f02 = k.f0(outputStream, k.I(getSerializedSize()));
        a(f02);
        f02.c0();
    }

    public h toByteString() {
        try {
            h.C0064h n10 = h.n(getSerializedSize());
            a(n10.b());
            return n10.a();
        } catch (IOException e10) {
            throw new RuntimeException(f("ByteString"), e10);
        }
    }
}
