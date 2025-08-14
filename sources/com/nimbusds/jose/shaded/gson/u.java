package com.nimbusds.jose.shaded.gson;

import ad.f;
import ed.b;
import java.io.IOException;

public abstract class u<T> {

    class a extends u<T> {
        a() {
        }

        public void c(b bVar, T t10) throws IOException {
            if (t10 == null) {
                bVar.X();
            } else {
                u.this.c(bVar, t10);
            }
        }
    }

    public final u<T> a() {
        return new a();
    }

    public final i b(T t10) {
        try {
            f fVar = new f();
            c(fVar, t10);
            return fVar.b1();
        } catch (IOException e10) {
            throw new j((Throwable) e10);
        }
    }

    public abstract void c(b bVar, T t10) throws IOException;
}
