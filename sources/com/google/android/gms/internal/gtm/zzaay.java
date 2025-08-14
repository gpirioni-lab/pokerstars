package com.google.android.gms.internal.gtm;

public enum zzaay implements zzxl {
    RT_DEFAULT(0),
    RT_OBSOLETE(1),
    RT_WEEK(10),
    RT_MONTH(20),
    RT_5_WEEKS(21),
    RT_QUARTER(30),
    RT_HALF_A_YEAR(40),
    RT_YEAR(50),
    RT_16_MONTHS(58),
    RT_YEAR_AND_A_HALF(60),
    RT_2_YEARS(70),
    RT_3_YEARS(80),
    RT_ARCHIVAL(1000);
    
    private static final zzxm zzn = null;
    private final int zzp;

    static {
        zzn = new zzaaw();
    }

    private zzaay(int i10) {
        this.zzp = i10;
    }

    public static zzaay zzb(int i10) {
        if (i10 == 0) {
            return RT_DEFAULT;
        }
        if (i10 == 1) {
            return RT_OBSOLETE;
        }
        if (i10 == 10) {
            return RT_WEEK;
        }
        if (i10 == 30) {
            return RT_QUARTER;
        }
        if (i10 == 40) {
            return RT_HALF_A_YEAR;
        }
        if (i10 == 50) {
            return RT_YEAR;
        }
        if (i10 == 58) {
            return RT_16_MONTHS;
        }
        if (i10 == 60) {
            return RT_YEAR_AND_A_HALF;
        }
        if (i10 == 70) {
            return RT_2_YEARS;
        }
        if (i10 == 80) {
            return RT_3_YEARS;
        }
        if (i10 == 1000) {
            return RT_ARCHIVAL;
        }
        if (i10 == 20) {
            return RT_MONTH;
        }
        if (i10 != 21) {
            return null;
        }
        return RT_5_WEEKS;
    }

    public final String toString() {
        return Integer.toString(this.zzp);
    }

    public final int zza() {
        return this.zzp;
    }
}
