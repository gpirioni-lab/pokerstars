package com.pokerstars.mf;

import androidx.annotation.NonNull;
import java.util.ArrayDeque;
import java.util.Iterator;
import we.j;

public abstract class i3<T> {

    /* renamed from: a  reason: collision with root package name */
    private ArrayDeque<T> f31225a = new ArrayDeque<>();

    /* renamed from: b  reason: collision with root package name */
    private boolean f31226b = false;

    public abstract class a {
        public a() {
        }

        public abstract void a(@NonNull T t10);
    }

    public void a(@NonNull T t10) {
        this.f31225a.addLast(t10);
    }

    public void b(@NonNull i3<T>.a aVar) {
        if (j.f(!this.f31226b) && !this.f31225a.isEmpty()) {
            this.f31226b = true;
            Iterator<T> it = this.f31225a.clone().iterator();
            while (it.hasNext()) {
                T next = it.next();
                if (next != null) {
                    try {
                        aVar.a(next);
                    } catch (Exception e10) {
                        j.a(e10.getMessage(), e10);
                    }
                }
            }
            ArrayDeque<T> arrayDeque = new ArrayDeque<>(this.f31225a.size());
            Iterator<T> it2 = this.f31225a.iterator();
            while (it2.hasNext()) {
                T next2 = it2.next();
                if (next2 != null) {
                    arrayDeque.add(next2);
                }
            }
            this.f31225a.clear();
            this.f31225a = arrayDeque;
            this.f31226b = false;
        }
    }

    public void c(@NonNull T t10) {
        if (this.f31225a.size() > 0) {
            ArrayDeque<T> arrayDeque = new ArrayDeque<>(this.f31225a.size());
            Iterator<T> it = this.f31225a.iterator();
            while (it.hasNext()) {
                T next = it.next();
                if (t10 != next) {
                    arrayDeque.add(next);
                }
            }
            this.f31225a.clear();
            this.f31225a = arrayDeque;
        }
    }
}
