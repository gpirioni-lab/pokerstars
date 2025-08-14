package com.plaid.internal;

import com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest;
import java.util.Collection;
import kotlin.Unit;
import kotlin.coroutines.d;
import org.jetbrains.annotations.NotNull;

public interface r8 {
    Object a(@NotNull Workflow$LinkWorkflowEventRequest.Event event, @NotNull d<? super Unit> dVar);

    Object a(@NotNull Collection<Workflow$LinkWorkflowEventRequest.Event> collection, @NotNull d<? super Unit> dVar);

    Object a(@NotNull d<? super Collection<Workflow$LinkWorkflowEventRequest.Event>> dVar);
}
