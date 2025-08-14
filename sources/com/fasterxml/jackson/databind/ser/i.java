package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.databind.introspect.j;
import com.fasterxml.jackson.databind.introspect.l;
import com.fasterxml.jackson.databind.m;

public abstract class i extends l {
    private static final long serialVersionUID = 1;

    protected i(m mVar) {
        super(mVar);
    }

    protected i(j jVar) {
        super(jVar.getMetadata());
    }

    protected i(i iVar) {
        super((l) iVar);
    }
}
