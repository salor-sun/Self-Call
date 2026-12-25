package Wc;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes2.dex */
final class P implements Y {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final OutputStream f18285q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final b0 f18286r;

    public P(OutputStream outputStream, b0 b0Var) {
        p026bb.n.g(outputStream, "out");
        p026bb.n.g(b0Var, "timeout");
        this.f18285q = outputStream;
        this.f18286r = b0Var;
    }

    @Override // Wc.Y
    public void C(C1573h c1573h, long j10) throws IOException {
        p026bb.n.g(c1573h, "source");
        AbstractC1570e.b(c1573h.size(), 0L, j10);
        while (j10 > 0) {
            this.f18286r.f();
            V v10 = c1573h.f18352q;
            p026bb.n.d(v10);
            int iMin = (int) Math.min(j10, v10.f18307c - v10.f18306b);
            this.f18285q.write(v10.f18305a, v10.f18306b, iMin);
            v10.f18306b += iMin;
            long j11 = iMin;
            j10 -= j11;
            c1573h.v0(c1573h.size() - j11);
            if (v10.f18306b == v10.f18307c) {
                c1573h.f18352q = v10.b();
                W.b(v10);
            }
        }
    }

    @Override // Wc.Y, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f18285q.close();
    }

    @Override // Wc.Y, java.io.Flushable
    public void flush() throws IOException {
        this.f18285q.flush();
    }

    @Override // Wc.Y
    public b0 g() {
        return this.f18286r;
    }

    public String toString() {
        return "sink(" + this.f18285q + ')';
    }
}
