package com.geocomply.internal;

import com.geocomply.client.Error;
import com.geocomply.client.fromCode;
import com.geocomply.interfaces.ILogger;
import java.io.InputStream;

public interface isMyIpServiceRunning {
    Object CancelReason(InputStream inputStream, Error error, String str, fromCode fromcode, ILogger iLogger);
}
