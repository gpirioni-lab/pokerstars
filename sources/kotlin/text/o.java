package kotlin.text;

import org.jetbrains.annotations.NotNull;

class o extends n {
    @NotNull
    public static StringBuilder j(@NotNull StringBuilder sb2, @NotNull String... strArr) {
        for (String append : strArr) {
            sb2.append(append);
        }
        return sb2;
    }
}
