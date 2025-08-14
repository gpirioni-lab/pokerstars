package com.arasthel.spannedgridlayoutmanager;

import kotlin.Metadata;

@Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/arasthel/spannedgridlayoutmanager/b;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "", "errorSize", "maxSpanSize", "<init>", "(II)V", "spannedgridlayoutmanager_release"}, k = 1, mv = {1, 4, 0})
public final class b extends RuntimeException {
    public b(int i10, int i11) {
        super("Invalid item span size: " + i10 + ". Span size must be in the range: (1..." + i11 + ')');
    }
}
