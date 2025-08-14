package com.sumsub.sns.core.data.source.cache;

import android.content.Context;
import com.sumsub.log.a;
import com.sumsub.log.c;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.c1;
import ln.i;
import ln.m0;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\b\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"Lcom/sumsub/sns/core/data/source/cache/b;", "Lcom/sumsub/sns/core/data/source/cache/a;", "", "name", "Ljava/io/File;", "a", "(Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Landroid/content/Context;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class b implements a {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final Context f34288a;

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "Ljava/io/File;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.sns.core.data.source.cache.CacheRepositoryImpl$createNewFile$2", f = "CacheRepositoryImpl.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.sumsub.sns.core.data.source.cache.b$b  reason: collision with other inner class name */
    static final class C0571b extends l implements Function2<m0, d<? super File>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f34289a;

        /* renamed from: b  reason: collision with root package name */
        private /* synthetic */ Object f34290b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ b f34291c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ String f34292d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0571b(b bVar, String str, d<? super C0571b> dVar) {
            super(2, dVar);
            this.f34291c = bVar;
            this.f34292d = str;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, d<? super File> dVar) {
            return ((C0571b) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            C0571b bVar = new C0571b(this.f34291c, this.f34292d, dVar);
            bVar.f34290b = obj;
            return bVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f34289a == 0) {
                u.b(obj);
                m0 m0Var = (m0) this.f34290b;
                File file = new File(this.f34291c.f34288a.getCacheDir(), this.f34292d);
                try {
                    file.createNewFile();
                } catch (Exception e10) {
                    a aVar = a.f32454a;
                    String a10 = c.a(m0Var);
                    String message = e10.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    aVar.e(a10, message, e10);
                }
                return file;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public b(@NotNull Context context) {
        this.f34288a = context;
    }

    public Object a(@NotNull String str, @NotNull d<? super File> dVar) {
        return i.g(c1.b(), new C0571b(this, str, (d<? super C0571b>) null), dVar);
    }
}
