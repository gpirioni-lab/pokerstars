package dk;

import to.c;
import xj.d;

public enum e implements d<c> {
    INSTANCE;

    public void accept(c cVar) throws Exception {
        cVar.request(Long.MAX_VALUE);
    }
}
