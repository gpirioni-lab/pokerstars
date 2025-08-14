package com.pokerstars.mpbba.impl.utils;

import android.content.Context;
import com.pokerstars.mpbba.impl.utils.ResourcesUtils;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import org.jetbrains.annotations.NotNull;
import sk.u;

@f(c = "com.pokerstars.mpbba.impl.utils.ResourcesUtils$readAssetFile$1$fileReaderData$1", f = "ResourcesUtils.kt", l = {}, m = "invokeSuspend")
final class ResourcesUtils$readAssetFile$1$fileReaderData$1 extends l implements Function2<m0, d<? super ResourcesUtils.FileReaderData>, Object> {
    final /* synthetic */ String $assetsFileName;
    final /* synthetic */ WeakReference<Context> $contextWeakReference;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ResourcesUtils$readAssetFile$1$fileReaderData$1(WeakReference<Context> weakReference, String str, d<? super ResourcesUtils$readAssetFile$1$fileReaderData$1> dVar) {
        super(2, dVar);
        this.$contextWeakReference = weakReference;
        this.$assetsFileName = str;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new ResourcesUtils$readAssetFile$1$fileReaderData$1(this.$contextWeakReference, this.$assetsFileName, dVar);
    }

    public final Object invoke(@NotNull m0 m0Var, d<? super ResourcesUtils.FileReaderData> dVar) {
        return ((ResourcesUtils$readAssetFile$1$fileReaderData$1) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        Object unused = d.f();
        if (this.label == 0) {
            u.b(obj);
            return ResourcesUtils.INSTANCE.readDataFromAssets(this.$contextWeakReference, this.$assetsFileName);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
