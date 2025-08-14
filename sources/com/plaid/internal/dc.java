package com.plaid.internal;

import java.io.File;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import org.jetbrains.annotations.NotNull;
import sk.u;

@f(c = "com.plaid.core.storage.PlaidDirectoryStorage$createFile$2", f = "PlaidDirectoryStorage.kt", l = {}, m = "invokeSuspend")
public final class dc extends l implements Function2<m0, d<? super File>, Object> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ec f22011a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f22012b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public dc(ec ecVar, String str, d<? super dc> dVar) {
        super(2, dVar);
        this.f22011a = ecVar;
        this.f22012b = str;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new dc(this.f22011a, this.f22012b, dVar);
    }

    public Object invoke(Object obj, Object obj2) {
        m0 m0Var = (m0) obj;
        return new dc(this.f22011a, this.f22012b, (d) obj2).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        Object unused = d.f();
        u.b(obj);
        File file = this.f22011a.f22103a;
        String str = this.f22012b;
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, str);
        if (!file2.exists()) {
            file2.createNewFile();
        } else {
            file2.delete();
            file2.createNewFile();
        }
        return file2;
    }
}
