package com.fasterxml.jackson.core.util;

import java.io.Serializable;

public class k implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    private final char f9368a;

    /* renamed from: b  reason: collision with root package name */
    private final char f9369b;

    /* renamed from: c  reason: collision with root package name */
    private final char f9370c;

    public k() {
        this(':', ',', ',');
    }

    public static k a() {
        return new k();
    }

    public char b() {
        return this.f9370c;
    }

    public char c() {
        return this.f9369b;
    }

    public char d() {
        return this.f9368a;
    }

    public k(char c10, char c11, char c12) {
        this.f9368a = c10;
        this.f9369b = c11;
        this.f9370c = c12;
    }
}
