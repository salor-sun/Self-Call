package Wc;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: Wc.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C1586v implements a0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final InputStream f18403q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final b0 f18404r;

    public C1586v(InputStream inputStream, b0 b0Var) {
        p026bb.n.g(inputStream, "input");
        p026bb.n.g(b0Var, "timeout");
        this.f18403q = inputStream;
        this.f18404r = b0Var;
    }

    @Override // Wc.a0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f18403q.close();
    }

    @Override // Wc.a0
    public b0 g() {
        return this.f18404r;
    }

    public String toString() {
        return "source(" + this.f18403q + ')';
    }

    @Override // Wc.a0
    public long x(C1573h c1573h, long j10) throws IOException {
        p026bb.n.g(c1573h, "sink");
        if (j10 == 0) {
            return 0L;
        }
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        try {
            this.f18404r.f();
            V vG0 = c1573h.G0(1);
            int i10 = this.f18403q.read(vG0.f18305a, vG0.f18307c, (int) Math.min(j10, 8192 - vG0.f18307c));
            if (i10 != -1) {
                vG0.f18307c += i10;
                long j11 = i10;
                c1573h.v0(c1573h.size() + j11);
                return j11;
            }
            if (vG0.f18306b != vG0.f18307c) {
                return -1L;
            }
            c1573h.f18352q = vG0.b();
            W.b(vG0);
            return -1L;
        } catch (AssertionError e10) {
            if (K.e(e10)) {
                throw new IOException(e10);
            }
            throw e10;
        }
    }
}
