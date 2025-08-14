package com.urbanairship.http;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import org.jetbrains.annotations.NotNull;
import sk.t;

@Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J*\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002ø\u0001\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002H¦@ø\u0001\u0002¢\u0006\u0004\b\n\u0010\u0006\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Lcom/urbanairship/http/AuthTokenProvider;", "", "", "identifier", "Lsk/t;", "fetchToken-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "fetchToken", "token", "", "expireToken", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public interface AuthTokenProvider {
    Object expireToken(@NotNull String str, @NotNull d<? super Unit> dVar);

    /* renamed from: fetchToken-gIAlu-s  reason: not valid java name */
    Object m80fetchTokengIAlus(@NotNull String str, @NotNull d<? super t<String>> dVar);
}
