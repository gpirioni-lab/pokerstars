package com.plaid.internal;

import com.plaid.internal.core.protos.link.channel.Channel$Message;
import com.plaid.link.event.LinkEvent;
import com.plaid.link.result.LinkResult;
import org.jetbrains.annotations.NotNull;

public interface fa {
    void a();

    void a(@NotNull Channel$Message.SDKResult sDKResult);

    void a(@NotNull LinkEvent linkEvent);

    void a(@NotNull LinkResult linkResult);
}
