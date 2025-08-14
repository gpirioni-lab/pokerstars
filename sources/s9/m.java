package s9;

public enum m {
    NONE,
    VERSION_1;
    
    private static final m[] values = null;

    static {
        values = values();
    }

    public static m fromInt(int i10) {
        if (i10 >= 0) {
            m[] mVarArr = values;
            if (i10 < mVarArr.length) {
                return mVarArr[i10];
            }
        }
        return VERSION_1;
    }
}
