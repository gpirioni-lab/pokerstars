package com.bumptech.glide.request;

public interface d {

    public enum a {
        RUNNING(false),
        PAUSED(false),
        CLEARED(false),
        SUCCESS(true),
        FAILED(true);
        
        private final boolean isComplete;

        private a(boolean z10) {
            this.isComplete = z10;
        }

        /* access modifiers changed from: package-private */
        public boolean isComplete() {
            return this.isComplete;
        }
    }

    boolean a();

    boolean b(c cVar);

    boolean c(c cVar);

    void e(c cVar);

    void i(c cVar);

    boolean j(c cVar);
}
