package com.google.protobuf;

import com.google.protobuf.BytesValue;
import com.google.protobuf.BytesValueKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a \u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\bø\u0001\u0000\u001a$\u0010\u0006\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\bø\u0001\u0000\u0002\u0007\n\u0005\b20\u0001¨\u0006\u0007"}, d2 = {"Lkotlin/Function1;", "Lcom/google/protobuf/BytesValueKt$Dsl;", "", "block", "Lcom/google/protobuf/BytesValue;", "bytesValue", "copy", "protobuf-kotlin-lite"}, k = 2, mv = {1, 5, 1})
public final class BytesValueKtKt {
    public static final /* synthetic */ BytesValue bytesValue(Function1 function1) {
        BytesValueKt.Dsl _create = BytesValueKt.Dsl.Companion._create(BytesValue.newBuilder());
        function1.invoke(_create);
        return _create._build();
    }

    @NotNull
    public static final BytesValue copy(@NotNull BytesValue bytesValue, @NotNull Function1<? super BytesValueKt.Dsl, Unit> function1) {
        BytesValueKt.Dsl _create = BytesValueKt.Dsl.Companion._create((BytesValue.Builder) bytesValue.toBuilder());
        function1.invoke(_create);
        return _create._build();
    }
}
