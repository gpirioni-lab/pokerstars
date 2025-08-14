package fj;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class d {
    @Nullable
    public String a(@NonNull f fVar) {
        String name = fVar.name();
        if ("br".equals(name)) {
            return "\n";
        }
        if ("img".equals(name)) {
            String str = fVar.c().get("alt");
            if (str == null || str.length() == 0) {
                return "￼";
            }
            return str;
        } else if ("iframe".equals(name)) {
            return " ";
        } else {
            return null;
        }
    }
}
