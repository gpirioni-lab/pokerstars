package com.geocomply.internal;

import java.util.ArrayList;
import java.util.List;

public final class CancelReason {
    private boolean getCode = false;
    private List<put> valueOf = new ArrayList();

    public final List<put> CancelReason() {
        return this.valueOf;
    }

    public final void valueOf(List<put> list) {
        this.getCode = true;
        this.valueOf = list;
    }

    public final void values() {
        this.getCode = false;
    }

    public final boolean valueOf() {
        return this.getCode;
    }
}
