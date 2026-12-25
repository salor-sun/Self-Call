package Cc;

/* JADX INFO: renamed from: Cc.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0709g extends RuntimeException {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final transient Qa.i f2622q;

    public C0709g(Qa.i iVar) {
        this.f2622q = iVar;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public String getLocalizedMessage() {
        return this.f2622q.toString();
    }
}
