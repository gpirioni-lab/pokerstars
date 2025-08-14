package al;

import java.io.BufferedReader;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

final class l implements Sequence<String> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final BufferedReader f29250a;

    public static final class a implements Iterator<String>, dl.a {

        /* renamed from: a  reason: collision with root package name */
        private String f29251a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f29252b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ l f29253c;

        a(l lVar) {
            this.f29253c = lVar;
        }

        @NotNull
        /* renamed from: b */
        public String next() {
            if (hasNext()) {
                String str = this.f29251a;
                this.f29251a = null;
                return str;
            }
            throw new NoSuchElementException();
        }

        public boolean hasNext() {
            if (this.f29251a == null && !this.f29252b) {
                String readLine = this.f29253c.f29250a.readLine();
                this.f29251a = readLine;
                if (readLine == null) {
                    this.f29252b = true;
                }
            }
            if (this.f29251a != null) {
                return true;
            }
            return false;
        }

        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public l(@NotNull BufferedReader bufferedReader) {
        this.f29250a = bufferedReader;
    }

    @NotNull
    public Iterator<String> iterator() {
        return new a(this);
    }
}
