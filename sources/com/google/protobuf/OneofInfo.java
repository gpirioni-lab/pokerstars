package com.google.protobuf;

import java.lang.reflect.Field;

@CheckReturnValue
final class OneofInfo {
    private final Field caseField;

    /* renamed from: id  reason: collision with root package name */
    private final int f17997id;
    private final Field valueField;

    public OneofInfo(int i10, Field field, Field field2) {
        this.f17997id = i10;
        this.caseField = field;
        this.valueField = field2;
    }

    public Field getCaseField() {
        return this.caseField;
    }

    public int getId() {
        return this.f17997id;
    }

    public Field getValueField() {
        return this.valueField;
    }
}
