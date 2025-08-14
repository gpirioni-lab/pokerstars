package com.plaid.internal;

import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering;
import com.plaid.internal.j8;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class s4 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final j8.i f23254a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final Pane$PaneRendering f23255b;

    public s4(@NotNull j8.i iVar, @NotNull Pane$PaneRendering pane$PaneRendering) {
        this.f23254a = iVar;
        this.f23255b = pane$PaneRendering;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s4)) {
            return false;
        }
        s4 s4Var = (s4) obj;
        return Intrinsics.a(this.f23254a, s4Var.f23254a) && Intrinsics.a(this.f23255b, s4Var.f23255b);
    }

    public int hashCode() {
        return this.f23255b.hashCode() + (this.f23254a.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder a10 = da.a("ErrorStateWithRendering(state=");
        a10.append(this.f23254a);
        a10.append(", rendering=");
        a10.append(this.f23255b);
        a10.append(')');
        return a10.toString();
    }
}
