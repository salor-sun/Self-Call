package Wc;

/* JADX INFO: loaded from: classes2.dex */
public abstract class r implements a0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final a0 f18392q;

    public r(a0 a0Var) {
        p026bb.n.g(a0Var, "delegate");
        this.f18392q = a0Var;
    }

    public final a0 a() {
        return this.f18392q;
    }

    @Override // Wc.a0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f18392q.close();
    }

    @Override // Wc.a0
    public b0 g() {
        return this.f18392q.g();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.f18392q + ')';
    }

    @Override // Wc.a0
    public long x(C1573h c1573h, long j10) {
        p026bb.n.g(c1573h, "sink");
        return this.f18392q.x(c1573h, j10);
    }
}
