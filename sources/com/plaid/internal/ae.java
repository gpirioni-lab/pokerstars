package com.plaid.internal;

import com.plaid.internal.core.protos.link.workflow.nodes.panes.UserInputPaneOuterClass$UserInputPane;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class ae {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final UserInputPaneOuterClass$UserInputPane.Rendering.Prompt f21499a;

    /* renamed from: b  reason: collision with root package name */
    public String f21500b;

    public ae(@NotNull UserInputPaneOuterClass$UserInputPane.Rendering.Prompt prompt, String str) {
        this.f21499a = prompt;
        this.f21500b = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ae)) {
            return false;
        }
        ae aeVar = (ae) obj;
        return Intrinsics.a(this.f21499a, aeVar.f21499a) && Intrinsics.a(this.f21500b, aeVar.f21500b);
    }

    public int hashCode() {
        int hashCode = this.f21499a.hashCode() * 31;
        String str = this.f21500b;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        StringBuilder a10 = da.a("PromptWithOutput(prompt=");
        a10.append(this.f21499a);
        a10.append(", output=");
        a10.append(this.f21500b);
        a10.append(')');
        return a10.toString();
    }
}
