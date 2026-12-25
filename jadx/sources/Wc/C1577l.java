package Wc;

import java.io.IOException;
import java.util.zip.Deflater;

/* JADX INFO: renamed from: Wc.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1577l implements Y {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final InterfaceC1574i f18368q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Deflater f18369r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f18370s;

    public C1577l(InterfaceC1574i interfaceC1574i, Deflater deflater) {
        p026bb.n.g(interfaceC1574i, "sink");
        p026bb.n.g(deflater, "deflater");
        this.f18368q = interfaceC1574i;
        this.f18369r = deflater;
    }

    private final void a(boolean z10) throws IOException {
        V vG0;
        int iDeflate;
        C1573h c1573hF = this.f18368q.f();
        while (true) {
            vG0 = c1573hF.G0(1);
            if (z10) {
                try {
                    Deflater deflater = this.f18369r;
                    byte[] bArr = vG0.f18305a;
                    int i10 = vG0.f18307c;
                    iDeflate = deflater.deflate(bArr, i10, 8192 - i10, 2);
                } catch (NullPointerException e10) {
                    throw new IOException("Deflater already closed", e10);
                }
            } else {
                Deflater deflater2 = this.f18369r;
                byte[] bArr2 = vG0.f18305a;
                int i11 = vG0.f18307c;
                iDeflate = deflater2.deflate(bArr2, i11, 8192 - i11);
            }
            if (iDeflate > 0) {
                vG0.f18307c += iDeflate;
                c1573hF.v0(c1573hF.size() + ((long) iDeflate));
                this.f18368q.G();
            } else if (this.f18369r.needsInput()) {
                break;
            }
        }
        if (vG0.f18306b == vG0.f18307c) {
            c1573hF.f18352q = vG0.b();
            W.b(vG0);
        }
    }

    @Override // Wc.Y
    public void C(C1573h c1573h, long j10) throws IOException {
        p026bb.n.g(c1573h, "source");
        AbstractC1570e.b(c1573h.size(), 0L, j10);
        while (j10 > 0) {
            V v10 = c1573h.f18352q;
            p026bb.n.d(v10);
            int iMin = (int) Math.min(j10, v10.f18307c - v10.f18306b);
            this.f18369r.setInput(v10.f18305a, v10.f18306b, iMin);
            a(false);
            long j11 = iMin;
            c1573h.v0(c1573h.size() - j11);
            int i10 = v10.f18306b + iMin;
            v10.f18306b = i10;
            if (i10 == v10.f18307c) {
                c1573h.f18352q = v10.b();
                W.b(v10);
            }
            j10 -= j11;
        }
    }

    public final void b() throws IOException {
        this.f18369r.finish();
        a(false);
    }

    @Override // Wc.Y, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f18370s) {
            return;
        }
        b();
        th = null;
        try {
            this.f18369r.end();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        try {
            this.f18368q.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.f18370s = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // Wc.Y, java.io.Flushable
    public void flush() throws IOException {
        a(true);
        this.f18368q.flush();
    }

    @Override // Wc.Y
    public b0 g() {
        return this.f18368q.g();
    }

    public String toString() {
        return "DeflaterSink(" + this.f18368q + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1577l(Y y10, Deflater deflater) {
        this(K.c(y10), deflater);
        p026bb.n.g(y10, "sink");
        p026bb.n.g(deflater, "deflater");
    }
}
