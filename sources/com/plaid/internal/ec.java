package com.plaid.internal;

import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.c1;
import ln.i;
import ln.m0;
import org.jetbrains.annotations.NotNull;
import sk.u;

public final class ec implements sd {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final File f22103a;

    @f(c = "com.plaid.core.storage.PlaidDirectoryStorage$listFileNames$2", f = "PlaidDirectoryStorage.kt", l = {}, m = "invokeSuspend")
    public static final class a extends l implements Function2<m0, kotlin.coroutines.d<? super List<? extends String>>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ec f22104a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(ec ecVar, kotlin.coroutines.d<? super a> dVar) {
            super(2, dVar);
            this.f22104a = ecVar;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new a(this.f22104a, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new a(this.f22104a, (kotlin.coroutines.d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            ArrayList arrayList;
            List<File> r02;
            Object unused = d.f();
            u.b(obj);
            File[] listFiles = this.f22104a.f22103a.listFiles();
            if (listFiles == null || (r02 = m.r0(listFiles)) == null) {
                arrayList = null;
            } else {
                ArrayList arrayList2 = new ArrayList(s.u(r02, 10));
                for (File name : r02) {
                    arrayList2.add(name.getName());
                }
                arrayList = arrayList2;
            }
            if (arrayList == null) {
                return r.j();
            }
            return arrayList;
        }
    }

    @f(c = "com.plaid.core.storage.PlaidDirectoryStorage$loadData$2", f = "PlaidDirectoryStorage.kt", l = {}, m = "invokeSuspend")
    public static final class b extends l implements Function2<m0, kotlin.coroutines.d<? super String>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ec f22105a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f22106b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(ec ecVar, String str, kotlin.coroutines.d<? super b> dVar) {
            super(2, dVar);
            this.f22105a = ecVar;
            this.f22106b = str;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new b(this.f22105a, this.f22106b, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new b(this.f22105a, this.f22106b, (kotlin.coroutines.d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            u.b(obj);
            File file = this.f22105a.f22103a;
            String str = this.f22106b;
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, str);
            if (!file2.exists()) {
                file2.createNewFile();
            }
            return i.b(file2, (Charset) null, 1, (Object) null);
        }
    }

    @f(c = "com.plaid.core.storage.PlaidDirectoryStorage$removeData$2", f = "PlaidDirectoryStorage.kt", l = {}, m = "invokeSuspend")
    public static final class c extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ec f22107a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f22108b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(ec ecVar, String str, kotlin.coroutines.d<? super c> dVar) {
            super(2, dVar);
            this.f22107a = ecVar;
            this.f22108b = str;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new c(this.f22107a, this.f22108b, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new c(this.f22107a, this.f22108b, (kotlin.coroutines.d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            u.b(obj);
            File file = new File(this.f22107a.f22103a.toString(), this.f22108b);
            if (file.exists()) {
                file.delete();
            }
            return Unit.f39065a;
        }
    }

    @f(c = "com.plaid.core.storage.PlaidDirectoryStorage$saveData$2", f = "PlaidDirectoryStorage.kt", l = {}, m = "invokeSuspend")
    public static final class d extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ec f22109a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f22110b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ String f22111c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(ec ecVar, String str, String str2, kotlin.coroutines.d<? super d> dVar) {
            super(2, dVar);
            this.f22109a = ecVar;
            this.f22110b = str;
            this.f22111c = str2;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new d(this.f22109a, this.f22110b, this.f22111c, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new d(this.f22109a, this.f22110b, this.f22111c, (kotlin.coroutines.d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            u.b(obj);
            File file = this.f22109a.f22103a;
            String str = this.f22110b;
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
            i.e(file2, this.f22111c, (Charset) null, 2, (Object) null);
            return Unit.f39065a;
        }
    }

    public ec(@NotNull File file, @NotNull String str) {
        this.f22103a = new File(file, str);
    }

    public Object a(@NotNull String str, @NotNull String str2, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
        Object g10 = i.g(c1.b(), new d(this, str, str2, (kotlin.coroutines.d<? super d>) null), dVar);
        return g10 == d.f() ? g10 : Unit.f39065a;
    }

    public Object b(@NotNull String str, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
        Object g10 = i.g(c1.b(), new c(this, str, (kotlin.coroutines.d<? super c>) null), dVar);
        return g10 == d.f() ? g10 : Unit.f39065a;
    }

    public Object a(@NotNull String str, @NotNull kotlin.coroutines.d<? super String> dVar) {
        return i.g(c1.b(), new b(this, str, (kotlin.coroutines.d<? super b>) null), dVar);
    }

    public Object a(@NotNull kotlin.coroutines.d<? super List<String>> dVar) {
        return i.g(c1.b(), new a(this, (kotlin.coroutines.d<? super a>) null), dVar);
    }
}
