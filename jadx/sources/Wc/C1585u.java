package Wc;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: renamed from: Wc.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1585u implements a0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final InterfaceC1575j f18399q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Inflater f18400r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f18401s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f18402t;

    public C1585u(InterfaceC1575j interfaceC1575j, Inflater inflater) {
        p026bb.n.g(interfaceC1575j, "source");
        p026bb.n.g(inflater, "inflater");
        this.f18399q = interfaceC1575j;
        this.f18400r = inflater;
    }

    private final void e() {
        int i10 = this.f18401s;
        if (i10 == 0) {
            return;
        }
        int remaining = i10 - this.f18400r.getRemaining();
        this.f18401s -= remaining;
        this.f18399q.skip(remaining);
    }

    public final long a(C1573h c1573h, long j10) throws IOException {
        p026bb.n.g(c1573h, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (this.f18402t) {
            throw new IllegalStateException("closed");
        }
        if (j10 == 0) {
            return 0L;
        }
        try {
            V vG0 = c1573h.G0(1);
            int iMin = (int) Math.min(j10, 8192 - vG0.f18307c);
            b();
            int iInflate = this.f18400r.inflate(vG0.f18305a, vG0.f18307c, iMin);
            e();
            if (iInflate > 0) {
                vG0.f18307c += iInflate;
                long j11 = iInflate;
                c1573h.v0(c1573h.size() + j11);
                return j11;
            }
            if (vG0.f18306b == vG0.f18307c) {
                c1573h.f18352q = vG0.b();
                W.b(vG0);
            }
            return 0L;
        } catch (DataFormatException e10) {
            throw new IOException(e10);
        }
    }

    public final boolean b() {
        if (!this.f18400r.needsInput()) {
            return false;
        }
        if (this.f18399q.t0()) {
            return true;
        }
        V v10 = this.f18399q.f().f18352q;
        p026bb.n.d(v10);
        int i10 = v10.f18307c;
        int i11 = v10.f18306b;
        int i12 = i10 - i11;
        this.f18401s = i12;
        this.f18400r.setInput(v10.f18305a, i11, i12);
        return false;
    }

    @Override // Wc.a0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f18402t) {
            return;
        }
        this.f18400r.end();
        this.f18402t = true;
        this.f18399q.close();
    }

    @Override // Wc.a0
    public b0 g() {
        return this.f18399q.g();
    }

    @Override // Wc.a0
    public long x(C1573h c1573h, long j10) throws IOException {
        p026bb.n.g(c1573h, "sink");
        do {
            long jA = a(c1573h, j10);
            if (jA > 0) {
                return jA;
            }
            if (this.f18400r.finished() || this.f18400r.needsDictionary()) {
                return -1L;
            }
        } while (!this.f18399q.t0());
        throw new EOFException("source exhausted prematurely");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1585u(a0 a0Var, Inflater inflater) {
        this(K.d(a0Var), inflater);
        p026bb.n.g(a0Var, "source");
        p026bb.n.g(inflater, "inflater");
    }
}
