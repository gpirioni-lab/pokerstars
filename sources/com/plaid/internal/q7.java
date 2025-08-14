package com.plaid.internal;

import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneOutput;
import com.plaid.link.result.LinkResult;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.d;
import org.jetbrains.annotations.NotNull;

public interface q7 {
    Object a(@NotNull le leVar, @NotNull d<? super Unit> dVar);

    Object a(@NotNull Map<String, String> map, @NotNull d<? super Unit> dVar);

    Object a(@NotNull d<? super Unit> dVar);

    Object a(@NotNull Pane$PaneOutput[] pane$PaneOutputArr, @NotNull d<? super Unit> dVar);

    void a(@NotNull LinkResult linkResult);

    void a(@NotNull String str);

    Object b(@NotNull d<? super Unit> dVar);

    void b(@NotNull String str);
}
