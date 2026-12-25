package p114i0;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class t extends CancellationException {
    public t(long j10) {
        super("Timed out waiting for " + j10 + " ms");
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(P.f37413a);
        return this;
    }
}
