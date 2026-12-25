package Vc;

import Wc.C1573h;
import Wc.C1576k;
import Wc.C1577l;
import Wc.Y;
import java.io.Closeable;
import java.io.IOException;
import java.util.zip.Deflater;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements Closeable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f18031q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final C1573h f18032r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Deflater f18033s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final C1577l f18034t;

    public a(boolean z10) {
        this.f18031q = z10;
        C1573h c1573h = new C1573h();
        this.f18032r = c1573h;
        Deflater deflater = new Deflater(-1, true);
        this.f18033s = deflater;
        this.f18034t = new C1577l((Y) c1573h, deflater);
    }

    private final boolean b(C1573h c1573h, C1576k c1576k) {
        return c1573h.l0(c1573h.size() - ((long) c1576k.J()), c1576k);
    }

    public final void a(C1573h c1573h) throws IOException {
        n.g(c1573h, "buffer");
        if (this.f18032r.size() != 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (this.f18031q) {
            this.f18033s.reset();
        }
        this.f18034t.C(c1573h, c1573h.size());
        this.f18034t.flush();
        if (b(this.f18032r, b.f18035a)) {
            long size = this.f18032r.size() - ((long) 4);
            C1573h.a aVarO0 = C1573h.o0(this.f18032r, null, 1, null);
            try {
                aVarO0.e(size);
                Xa.c.a(aVarO0, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Xa.c.a(aVarO0, th);
                    throw th2;
                }
            }
        } else {
            this.f18032r.writeByte(0);
        }
        C1573h c1573h2 = this.f18032r;
        c1573h.C(c1573h2, c1573h2.size());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        this.f18034t.close();
    }
}
