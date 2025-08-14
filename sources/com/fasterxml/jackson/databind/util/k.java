package com.fasterxml.jackson.databind.util;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.concurrent.ConcurrentHashMap;

public class k<K, V> implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    protected final transient int f10631a;

    /* renamed from: b  reason: collision with root package name */
    protected final transient ConcurrentHashMap<K, V> f10632b;

    /* renamed from: c  reason: collision with root package name */
    protected transient int f10633c;

    public k(int i10, int i11) {
        this.f10632b = new ConcurrentHashMap<>(i10, 0.8f, 4);
        this.f10631a = i11;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        this.f10633c = objectInputStream.readInt();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(this.f10633c);
    }

    public void a() {
        this.f10632b.clear();
    }

    public V b(Object obj) {
        return this.f10632b.get(obj);
    }

    public V c(K k10, V v10) {
        if (this.f10632b.size() >= this.f10631a) {
            synchronized (this) {
                if (this.f10632b.size() >= this.f10631a) {
                    a();
                }
            }
        }
        return this.f10632b.put(k10, v10);
    }

    public V d(K k10, V v10) {
        if (this.f10632b.size() >= this.f10631a) {
            synchronized (this) {
                if (this.f10632b.size() >= this.f10631a) {
                    a();
                }
            }
        }
        return this.f10632b.putIfAbsent(k10, v10);
    }

    /* access modifiers changed from: protected */
    public Object readResolve() {
        int i10 = this.f10633c;
        return new k(i10, i10);
    }
}
