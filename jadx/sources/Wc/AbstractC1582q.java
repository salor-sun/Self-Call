package Wc;

/* JADX INFO: renamed from: Wc.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1582q implements Y {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Y f18391q;

    public AbstractC1582q(Y y10) {
        p026bb.n.g(y10, "delegate");
        this.f18391q = y10;
    }

    @Override // Wc.Y
    public void C(C1573h c1573h, long j10) {
        p026bb.n.g(c1573h, "source");
        this.f18391q.C(c1573h, j10);
    }

    @Override // Wc.Y, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f18391q.close();
    }

    @Override // Wc.Y, java.io.Flushable
    public void flush() {
        this.f18391q.flush();
    }

    @Override // Wc.Y
    public b0 g() {
        return this.f18391q.g();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.f18391q + ')';
    }
}
