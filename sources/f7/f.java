package f7;

public enum f {
    CLOSE,
    LOCKED,
    OPEN,
    PENDING,
    QUEUED,
    OFFLINE;

    public static f parse(int i10) {
        f[] values = values();
        return values.length > i10 ? values[i10] : CLOSE;
    }

    public static f parse(String str) {
        if (str == null) {
            return CLOSE;
        }
        f[] values = values();
        f fVar = CLOSE;
        for (f fVar2 : values) {
            if (fVar2.name().equalsIgnoreCase(str)) {
                fVar = fVar2;
            }
        }
        return fVar;
    }

    public static f parse(c cVar) {
        if (cVar == null) {
            return CLOSE;
        }
        return parse(cVar.name());
    }
}
