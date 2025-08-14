package okhttp3.internal.cache;

import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import okio.a0;
import okio.e;
import okio.j;
import org.jetbrains.annotations.NotNull;

public class FaultHidingSink extends j {
    private boolean hasErrors;
    @NotNull
    private final Function1<IOException, Unit> onException;

    public FaultHidingSink(@NotNull a0 a0Var, @NotNull Function1<? super IOException, Unit> function1) {
        super(a0Var);
        this.onException = function1;
    }

    public void close() {
        if (!this.hasErrors) {
            try {
                super.close();
            } catch (IOException e10) {
                this.hasErrors = true;
                this.onException.invoke(e10);
            }
        }
    }

    public void flush() {
        if (!this.hasErrors) {
            try {
                super.flush();
            } catch (IOException e10) {
                this.hasErrors = true;
                this.onException.invoke(e10);
            }
        }
    }

    @NotNull
    public final Function1<IOException, Unit> getOnException() {
        return this.onException;
    }

    public void write(@NotNull e eVar, long j10) {
        if (this.hasErrors) {
            eVar.skip(j10);
            return;
        }
        try {
            super.write(eVar, j10);
        } catch (IOException e10) {
            this.hasErrors = true;
            this.onException.invoke(e10);
        }
    }
}
