package com.sumsub.ml.core.pipeline.core;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B\u001b\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\f\u0010\rJ,\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\u0000\"\u0004\b\u0002\u0010\u00042\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0005J\u0015\u0010\u0007\u001a\u00028\u00012\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0004\b\u0007\u0010\tR \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/sumsub/ml/core/pipeline/core/a;", "Input", "Output", "", "NewOutput", "Lcom/sumsub/ml/core/pipeline/core/b;", "newStep", "a", "input", "(Ljava/lang/Object;)Ljava/lang/Object;", "Lcom/sumsub/ml/core/pipeline/core/b;", "currentStep", "<init>", "(Lcom/sumsub/ml/core/pipeline/core/b;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class a<Input, Output> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final b<Input, Output> f32563a;

    @Metadata(bv = {}, d1 = {"\u0000\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001J\u0017\u0010\u0003\u001a\u00028\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/sumsub/ml/core/pipeline/core/a$a", "Lcom/sumsub/ml/core/pipeline/core/b;", "input", "a", "(Ljava/lang/Object;)Ljava/lang/Object;", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.ml.core.pipeline.core.a$a  reason: collision with other inner class name */
    public static final class C0509a implements b<Input, NewOutput> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b<Output, NewOutput> f32564a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ a<Input, Output> f32565b;

        C0509a(b<Output, NewOutput> bVar, a<Input, Output> aVar) {
            this.f32564a = bVar;
            this.f32565b = aVar;
        }

        public NewOutput a(Input input) {
            return this.f32564a.a(this.f32565b.f32563a.a(input));
        }
    }

    public a(@NotNull b<Input, Output> bVar) {
        this.f32563a = bVar;
    }

    @NotNull
    public final <NewOutput> a<Input, NewOutput> a(@NotNull b<Output, NewOutput> bVar) {
        return new a<>(new C0509a(bVar, this));
    }

    public final Output a(Input input) {
        return this.f32563a.a(input);
    }
}
