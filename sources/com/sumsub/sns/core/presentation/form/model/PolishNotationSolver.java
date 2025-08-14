package com.sumsub.sns.core.presentation.form.model;

import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.y;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\t2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000bH\u0002J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0005H\u0002J\u000e\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0005J9\u0010\u0013\u001a\n \u0014*\u0004\u0018\u00010\u00070\u0007*\b\u0012\u0004\u0012\u00020\u00070\u00152\u0018\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0002\u0010\u0016R,\u0010\u0003\u001a \u0012\u0004\u0012\u00020\u0005\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00060\u0004X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/model/PolishNotationSolver;", "", "()V", "operationMap", "", "", "Lkotlin/Function2;", "", "convertToPN", "Ljava/util/ArrayList;", "expression", "", "getPriority", "", "op", "isBool", "token", "polishCalculate", "expr", "execute", "kotlin.jvm.PlatformType", "Ljava/util/Stack;", "(Ljava/util/Stack;Lkotlin/jvm/functions/Function2;)Ljava/lang/Boolean;", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PolishNotationSolver {
    @NotNull
    private final Map<String, Function2<Boolean, Boolean, Boolean>> operationMap = n0.l(y.a("&&", PolishNotationSolver$operationMap$1.INSTANCE), y.a("||", PolishNotationSolver$operationMap$2.INSTANCE));

    private final ArrayList<String> convertToPN(List<String> list) {
        ArrayList<String> arrayList = new ArrayList<>();
        if (list != null && !list.isEmpty()) {
            Stack stack = new Stack();
            int size = list.size() - 1;
            if (size >= 0) {
                while (true) {
                    int i10 = size - 1;
                    String str = list.get(size);
                    if (isBool(str)) {
                        arrayList.add(str);
                    } else if (Intrinsics.a(str, "(")) {
                        while (!((String) stack.peek()).equals(")")) {
                            arrayList.add(stack.pop());
                        }
                        stack.pop();
                    } else if (Intrinsics.a(str, ")")) {
                        stack.push(str);
                    } else {
                        while (!stack.isEmpty() && getPriority((String) stack.peek()) >= getPriority(str)) {
                            arrayList.add(stack.pop());
                        }
                        stack.push(str);
                    }
                    if (i10 < 0) {
                        break;
                    }
                    size = i10;
                }
            }
            while (!stack.isEmpty()) {
                arrayList.add(stack.pop());
            }
        }
        return arrayList;
    }

    private final Boolean execute(Stack<Boolean> stack, Function2<? super Boolean, ? super Boolean, Boolean> function2) {
        return stack.push(function2.invoke(stack.pop(), stack.pop()));
    }

    private final int getPriority(String str) {
        int hashCode = str.hashCode();
        if (hashCode != 41) {
            if (hashCode == 1216) {
                return !str.equals("&&") ? 3 : 1;
            }
            if (hashCode == 3968 && str.equals("||")) {
                return 2;
            }
        } else if (str.equals(")")) {
            return 0;
        }
    }

    private final boolean isBool(String str) {
        return s.m1(str) != null;
    }

    public final boolean polishCalculate(@NotNull String str) {
        String r02 = z.r0(convertToPN(s.O0(s.n1(str).toString(), new String[]{StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX}, false, 0, 6, (Object) null)), StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        if (r02 == null) {
            return false;
        }
        Stack stack = new Stack();
        for (String str2 : s.O0(r02, new String[]{StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX}, false, 0, 6, (Object) null)) {
            Function2 function2 = this.operationMap.get(str2);
            if (function2 != null) {
                execute(stack, function2);
            } else {
                stack.push(Boolean.valueOf(Boolean.parseBoolean(str2)));
            }
        }
        return ((Boolean) stack.pop()).booleanValue();
    }
}
