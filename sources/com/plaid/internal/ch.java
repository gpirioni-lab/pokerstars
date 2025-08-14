package com.plaid.internal;

import com.plaid.internal.core.protos.link.api.Channel$LinkChannelFetchRequest;
import com.plaid.internal.core.protos.link.api.Channel$LinkChannelFetchResponse;
import com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventRequest;
import com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowEventResponse;
import com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowNextRequest;
import com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowNextResponse;
import com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowPollRequest;
import com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowPollResponse;
import com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowSearchRequest;
import com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowSearchResponse;
import com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowStartRequest;
import com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowStartResponse;
import kotlin.Metadata;
import kotlin.coroutines.d;
import org.jetbrains.annotations.NotNull;
import xo.a;
import xo.k;
import xo.o;

@Metadata(bv = {}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J)\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\u0003\u001a\u00020\bH§@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\nJ)\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u000bH§@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\rJ)\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u000eH§@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0010J)\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0011H§@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0013J)\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0014H§@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0016\u0002\u0004\n\u0002\b\u0019¨\u0006\u0017"}, d2 = {"Lcom/plaid/internal/ch;", "", "Lcom/plaid/internal/core/protos/link/api/Workflow$LinkWorkflowStartRequest;", "request", "Lcom/plaid/internal/m9;", "Lcom/plaid/internal/core/protos/link/api/Workflow$LinkWorkflowStartResponse;", "a", "(Lcom/plaid/internal/core/protos/link/api/Workflow$LinkWorkflowStartRequest;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/plaid/internal/core/protos/link/api/Workflow$LinkWorkflowNextRequest;", "Lcom/plaid/internal/core/protos/link/api/Workflow$LinkWorkflowNextResponse;", "(Lcom/plaid/internal/core/protos/link/api/Workflow$LinkWorkflowNextRequest;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/plaid/internal/core/protos/link/api/Workflow$LinkWorkflowEventRequest;", "Lcom/plaid/internal/core/protos/link/api/Workflow$LinkWorkflowEventResponse;", "(Lcom/plaid/internal/core/protos/link/api/Workflow$LinkWorkflowEventRequest;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/plaid/internal/core/protos/link/api/Workflow$LinkWorkflowSearchRequest;", "Lcom/plaid/internal/core/protos/link/api/Workflow$LinkWorkflowSearchResponse;", "(Lcom/plaid/internal/core/protos/link/api/Workflow$LinkWorkflowSearchRequest;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/plaid/internal/core/protos/link/api/Workflow$LinkWorkflowPollRequest;", "Lcom/plaid/internal/core/protos/link/api/Workflow$LinkWorkflowPollResponse;", "(Lcom/plaid/internal/core/protos/link/api/Workflow$LinkWorkflowPollRequest;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/plaid/internal/core/protos/link/api/Channel$LinkChannelFetchRequest;", "Lcom/plaid/internal/core/protos/link/api/Channel$LinkChannelFetchResponse;", "(Lcom/plaid/internal/core/protos/link/api/Channel$LinkChannelFetchRequest;Lkotlin/coroutines/d;)Ljava/lang/Object;", "link-sdk_release"}, k = 1, mv = {1, 6, 0})
public interface ch {
    @k({"Content-Type: application/x-protobuf", "Accept: application/x-protobuf,application/json"})
    @o("link/channel/fetch")
    Object a(@NotNull @a Channel$LinkChannelFetchRequest channel$LinkChannelFetchRequest, @NotNull d<? super m9<Channel$LinkChannelFetchResponse, ? extends Object>> dVar);

    @k({"Content-Type: application/x-protobuf", "Accept: application/x-protobuf,application/json"})
    @o("/link/workflow/event")
    Object a(@NotNull @a Workflow$LinkWorkflowEventRequest workflow$LinkWorkflowEventRequest, @NotNull d<? super m9<Workflow$LinkWorkflowEventResponse, ? extends Object>> dVar);

    @k({"Content-Type: application/x-protobuf", "Accept: application/x-protobuf,application/json"})
    @o("/link/workflow/next")
    Object a(@NotNull @a Workflow$LinkWorkflowNextRequest workflow$LinkWorkflowNextRequest, @NotNull d<? super m9<Workflow$LinkWorkflowNextResponse, ? extends Object>> dVar);

    @k({"Content-Type: application/x-protobuf", "Accept: application/x-protobuf,application/json"})
    @o("link/workflow/poll")
    Object a(@NotNull @a Workflow$LinkWorkflowPollRequest workflow$LinkWorkflowPollRequest, @NotNull d<? super m9<Workflow$LinkWorkflowPollResponse, ? extends Object>> dVar);

    @k({"Content-Type: application/x-protobuf", "Accept: application/x-protobuf,application/json"})
    @o("/link/workflow/search")
    Object a(@NotNull @a Workflow$LinkWorkflowSearchRequest workflow$LinkWorkflowSearchRequest, @NotNull d<? super m9<Workflow$LinkWorkflowSearchResponse, ? extends Object>> dVar);

    @k({"Content-Type: application/x-protobuf", "Accept: application/x-protobuf,application/json"})
    @o("/link/workflow/start")
    Object a(@NotNull @a Workflow$LinkWorkflowStartRequest workflow$LinkWorkflowStartRequest, @NotNull d<? super m9<Workflow$LinkWorkflowStartResponse, ? extends Object>> dVar);
}
