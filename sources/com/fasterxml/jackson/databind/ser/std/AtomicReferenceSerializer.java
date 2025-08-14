package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.type.ReferenceType;
import com.fasterxml.jackson.databind.util.m;
import java.util.concurrent.atomic.AtomicReference;

public class AtomicReferenceSerializer extends ReferenceTypeSerializer<AtomicReference<?>> {
    private static final long serialVersionUID = 1;

    public AtomicReferenceSerializer(ReferenceType referenceType, boolean z10, TypeSerializer typeSerializer, h<Object> hVar) {
        super(referenceType, z10, typeSerializer, hVar);
    }

    public ReferenceTypeSerializer<AtomicReference<?>> u(Object obj, boolean z10) {
        return new AtomicReferenceSerializer(this, this.f10418d, this.f10419e, this.f10420f, this.f10421g, obj, z10);
    }

    /* access modifiers changed from: protected */
    public ReferenceTypeSerializer<AtomicReference<?>> v(c cVar, TypeSerializer typeSerializer, h<?> hVar, m mVar) {
        return new AtomicReferenceSerializer(this, cVar, typeSerializer, hVar, mVar, this.f10423i, this.f10424j);
    }

    protected AtomicReferenceSerializer(AtomicReferenceSerializer atomicReferenceSerializer, c cVar, TypeSerializer typeSerializer, h<?> hVar, m mVar, Object obj, boolean z10) {
        super(atomicReferenceSerializer, cVar, typeSerializer, hVar, mVar, obj, z10);
    }

    /* access modifiers changed from: protected */
    public Object _getReferenced(AtomicReference<?> atomicReference) {
        return atomicReference.get();
    }

    /* access modifiers changed from: protected */
    public Object _getReferencedIfPresent(AtomicReference<?> atomicReference) {
        return atomicReference.get();
    }

    /* access modifiers changed from: protected */
    public boolean _isValuePresent(AtomicReference<?> atomicReference) {
        return atomicReference.get() != null;
    }
}
