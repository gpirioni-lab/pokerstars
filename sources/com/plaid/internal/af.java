package com.plaid.internal;

import com.plaid.internal.core.protos.link.workflow.nodes.panes.UserSelectionPaneOuterClass$UserSelectionPane;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class af {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final UserSelectionPaneOuterClass$UserSelectionPane.Rendering.Selection f21501a;

    /* renamed from: b  reason: collision with root package name */
    public UserSelectionPaneOuterClass$UserSelectionPane.Actions.SubmitAction.Response f21502b;

    public af(@NotNull UserSelectionPaneOuterClass$UserSelectionPane.Rendering.Selection selection, UserSelectionPaneOuterClass$UserSelectionPane.Actions.SubmitAction.Response response) {
        this.f21501a = selection;
        this.f21502b = response;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof af)) {
            return false;
        }
        af afVar = (af) obj;
        return Intrinsics.a(this.f21501a, afVar.f21501a) && Intrinsics.a(this.f21502b, afVar.f21502b);
    }

    public int hashCode() {
        int hashCode = this.f21501a.hashCode() * 31;
        UserSelectionPaneOuterClass$UserSelectionPane.Actions.SubmitAction.Response response = this.f21502b;
        return hashCode + (response == null ? 0 : response.hashCode());
    }

    @NotNull
    public String toString() {
        StringBuilder a10 = da.a("SelectionWithResponses(selection=");
        a10.append(this.f21501a);
        a10.append(", response=");
        a10.append(this.f21502b);
        a10.append(')');
        return a10.toString();
    }
}
