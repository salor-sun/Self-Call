package Wc;

import java.io.EOFException;

/* JADX INFO: renamed from: Wc.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1572g implements Y {
    @Override // Wc.Y
    public void C(C1573h c1573h, long j10) throws EOFException {
        p026bb.n.g(c1573h, "source");
        c1573h.skip(j10);
    }

    @Override // Wc.Y
    public b0 g() {
        return b0.f18324e;
    }

    @Override // Wc.Y, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // Wc.Y, java.io.Flushable
    public void flush() {
    }
}
