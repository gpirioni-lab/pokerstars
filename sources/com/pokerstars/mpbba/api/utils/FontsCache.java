package com.pokerstars.mpbba.api.utils;

import android.content.Context;
import android.graphics.Typeface;
import androidx.core.content.res.h;
import com.pokerstars.mpsrv.impl.Log;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import sk.m;

public final class FontsCache {
    private final boolean collectStats;
    @NotNull
    private final m fontCache$delegate = o.a(FontsCache$fontCache$2.INSTANCE);
    @NotNull
    private final m statistics$delegate = o.a(FontsCache$statistics$2.INSTANCE);

    public static final class Stat {
        private int hit;
        private int miss;

        public final int getHit() {
            return this.hit;
        }

        public final int getMiss() {
            return this.miss;
        }

        public final void setHit(int i10) {
            this.hit = i10;
        }

        public final void setMiss(int i10) {
            this.miss = i10;
        }
    }

    private final HashMap<String, Typeface> getFontCache() {
        return (HashMap) this.fontCache$delegate.getValue();
    }

    private final HashMap<String, Stat> getStatistics() {
        return (HashMap) this.statistics$delegate.getValue();
    }

    private final Typeface getTypeFace(String str, Context context, int i10) {
        Typeface typeface = get(str);
        if (typeface != null) {
            return typeface;
        }
        Typeface h10 = h.h(context, i10);
        if (h10 == null) {
            h10 = Typeface.DEFAULT;
        }
        put(str, h10);
        return h10;
    }

    private final void logAllStats() {
        for (Map.Entry next : getStatistics().entrySet()) {
            logStatForFont((String) next.getKey(), (Stat) next.getValue());
        }
    }

    private final void logStatForFont(String str, Stat stat) {
        Log.Level level = Log.Level.DEBUG;
        int hit = stat.getHit();
        int miss = stat.getMiss();
        Log.log(level, "STAT", "FontsCache " + str + " hit - " + hit + " miss - " + miss, new Object[0]);
    }

    private final void stats(String str, Typeface typeface) {
        Stat stat = getStatistics().get(str);
        if (stat == null) {
            stat = new Stat();
        }
        if (typeface == null) {
            stat.setMiss(stat.getMiss() + 1);
        } else {
            stat.setHit(stat.getHit() + 1);
        }
        getStatistics().put(str, stat);
        logStatForFont(str, stat);
    }

    public final Typeface get(String str) {
        Typeface typeface;
        if (str != null) {
            typeface = getFontCache().get(str);
            if (this.collectStats) {
                stats(str, typeface);
            }
        } else {
            typeface = null;
        }
        return typeface;
    }

    public final void put(@NotNull String str, Typeface typeface) {
        if (typeface != null) {
            getFontCache().put(str, typeface);
        }
    }

    public final Typeface get(@NotNull Context context, int i10, @NotNull String str) {
        return getTypeFace(str, context, i10);
    }
}
