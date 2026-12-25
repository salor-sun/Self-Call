package Bc;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends CancellationException {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final transient Object f2176q;

    public a(Object obj) {
        super("Flow was aborted, no more elements needed");
        this.f2176q = obj;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
