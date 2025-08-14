package org.cocos2dx.lib;

import android.content.Context;
import android.graphics.Typeface;
import java.util.HashMap;

public class Cocos2dxTypefaces {
    private static final String ASSETS_PREFIX = "assets/";
    private static final HashMap<String, Typeface> sTypefaceCache = new HashMap<>();

    public static synchronized Typeface get(Context context, String str) {
        Typeface typeface;
        Typeface typeface2;
        synchronized (Cocos2dxTypefaces.class) {
            HashMap<String, Typeface> hashMap = sTypefaceCache;
            if (!hashMap.containsKey(str)) {
                if (str.startsWith("/")) {
                    typeface2 = Typeface.createFromFile(str);
                } else {
                    int i10 = 0;
                    if (str.startsWith(ASSETS_PREFIX)) {
                        i10 = 7;
                    }
                    typeface2 = Typeface.createFromAsset(context.getAssets(), str.substring(i10));
                }
                hashMap.put(str, typeface2);
            }
            typeface = hashMap.get(str);
        }
        return typeface;
    }
}
