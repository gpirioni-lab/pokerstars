package com.pokerstars.mpbba.impl.utils;

import android.content.Context;
import com.pokerstars.mpbba.impl.utils.ResourcesUtils;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.c1;
import ln.i;
import ln.j0;
import ln.m0;
import org.jetbrains.annotations.NotNull;
import sk.u;

@f(c = "com.pokerstars.mpbba.impl.utils.ResourcesUtils$readAssetFile$1", f = "ResourcesUtils.kt", l = {27}, m = "invokeSuspend")
final class ResourcesUtils$readAssetFile$1 extends l implements Function2<m0, d<? super Unit>, Object> {
    final /* synthetic */ String $assetsFileName;
    final /* synthetic */ WeakReference<Context> $contextWeakReference;
    final /* synthetic */ WeakReference<ResourcesUtils.FileReaderListener> $listenerWeakReference;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ResourcesUtils$readAssetFile$1(WeakReference<ResourcesUtils.FileReaderListener> weakReference, WeakReference<Context> weakReference2, String str, d<? super ResourcesUtils$readAssetFile$1> dVar) {
        super(2, dVar);
        this.$listenerWeakReference = weakReference;
        this.$contextWeakReference = weakReference2;
        this.$assetsFileName = str;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new ResourcesUtils$readAssetFile$1(this.$listenerWeakReference, this.$contextWeakReference, this.$assetsFileName, dVar);
    }

    public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
        return ((ResourcesUtils$readAssetFile$1) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        Object f10 = d.f();
        int i10 = this.label;
        if (i10 == 0) {
            u.b(obj);
            j0 b10 = c1.b();
            ResourcesUtils$readAssetFile$1$fileReaderData$1 resourcesUtils$readAssetFile$1$fileReaderData$1 = new ResourcesUtils$readAssetFile$1$fileReaderData$1(this.$contextWeakReference, this.$assetsFileName, (d<? super ResourcesUtils$readAssetFile$1$fileReaderData$1>) null);
            this.label = 1;
            obj = i.g(b10, resourcesUtils$readAssetFile$1$fileReaderData$1, this);
            if (obj == f10) {
                return f10;
            }
        } else if (i10 == 1) {
            u.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResourcesUtils.FileReaderData fileReaderData = (ResourcesUtils.FileReaderData) obj;
        ResourcesUtils.FileReaderListener fileReaderListener = this.$listenerWeakReference.get();
        if (fileReaderListener != null) {
            if (fileReaderData.getException() != null) {
                fileReaderListener.onError(fileReaderData.getException());
            } else {
                fileReaderListener.onResult(fileReaderData.getValue());
            }
        }
        return Unit.f39065a;
    }
}
