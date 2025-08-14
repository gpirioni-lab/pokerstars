package com.urbanairship.http;

import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\bç\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J3\u0010\u0003\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00072\b\u0010\t\u001a\u0004\u0018\u00010\bH&¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/urbanairship/http/ResponseParser;", "T", "", "parseResponse", "status", "", "headers", "", "", "responseBody", "(ILjava/util/Map;Ljava/lang/String;)Ljava/lang/Object;", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface ResponseParser<T> {
    T parseResponse(int i10, @NotNull Map<String, String> map, String str) throws Exception;
}
