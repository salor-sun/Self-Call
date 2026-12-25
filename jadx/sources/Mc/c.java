package Mc;

import Hc.B;
import Hc.C;
import Hc.D;
import Hc.E;
import Hc.r;
import Wc.AbstractC1582q;
import Wc.C1573h;
import Wc.K;
import Wc.Y;
import Wc.a0;
import java.io.IOException;
import java.net.ProtocolException;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f10968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r f10969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f10970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Nc.d f10971d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f10972e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f10973f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final f f10974g;

    private final class a extends AbstractC1582q {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final long f10975r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f10976s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private long f10977t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private boolean f10978u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ c f10979v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(c cVar, Y y10, long j10) {
            super(y10);
            n.g(y10, "delegate");
            this.f10979v = cVar;
            this.f10975r = j10;
        }

        private final IOException a(IOException iOException) {
            if (this.f10976s) {
                return iOException;
            }
            this.f10976s = true;
            return this.f10979v.a(this.f10977t, false, true, iOException);
        }

        @Override // Wc.AbstractC1582q, Wc.Y
        public void C(C1573h c1573h, long j10) throws IOException {
            n.g(c1573h, "source");
            if (this.f10978u) {
                throw new IllegalStateException("closed");
            }
            long j11 = this.f10975r;
            if (j11 == -1 || this.f10977t + j10 <= j11) {
                try {
                    super.C(c1573h, j10);
                    this.f10977t += j10;
                    return;
                } catch (IOException e10) {
                    throw a(e10);
                }
            }
            throw new ProtocolException("expected " + this.f10975r + " bytes but received " + (this.f10977t + j10));
        }

        @Override // Wc.AbstractC1582q, Wc.Y, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f10978u) {
                return;
            }
            this.f10978u = true;
            long j10 = this.f10975r;
            if (j10 != -1 && this.f10977t != j10) {
                throw new ProtocolException("unexpected end of stream");
            }
            try {
                super.close();
                a(null);
            } catch (IOException e10) {
                throw a(e10);
            }
        }

        @Override // Wc.AbstractC1582q, Wc.Y, java.io.Flushable
        public void flush() throws IOException {
            try {
                super.flush();
            } catch (IOException e10) {
                throw a(e10);
            }
        }
    }

    public final class b extends Wc.r {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final long f10980r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private long f10981s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private boolean f10982t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private boolean f10983u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private boolean f10984v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ c f10985w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(c cVar, a0 a0Var, long j10) {
            super(a0Var);
            n.g(a0Var, "delegate");
            this.f10985w = cVar;
            this.f10980r = j10;
            this.f10982t = true;
            if (j10 == 0) {
                b(null);
            }
        }

        public final IOException b(IOException iOException) {
            if (this.f10983u) {
                return iOException;
            }
            this.f10983u = true;
            if (iOException == null && this.f10982t) {
                this.f10982t = false;
                this.f10985w.i().w(this.f10985w.g());
            }
            return this.f10985w.a(this.f10981s, true, false, iOException);
        }

        @Override // Wc.r, Wc.a0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f10984v) {
                return;
            }
            this.f10984v = true;
            try {
                super.close();
                b(null);
            } catch (IOException e10) {
                throw b(e10);
            }
        }

        @Override // Wc.r, Wc.a0
        public long x(C1573h c1573h, long j10) throws IOException {
            n.g(c1573h, "sink");
            if (this.f10984v) {
                throw new IllegalStateException("closed");
            }
            try {
                long jX = a().x(c1573h, j10);
                if (this.f10982t) {
                    this.f10982t = false;
                    this.f10985w.i().w(this.f10985w.g());
                }
                if (jX == -1) {
                    b(null);
                    return -1L;
                }
                long j11 = this.f10981s + jX;
                long j12 = this.f10980r;
                if (j12 != -1 && j11 > j12) {
                    throw new ProtocolException("expected " + this.f10980r + " bytes but received " + j11);
                }
                this.f10981s = j11;
                if (j11 == j12) {
                    b(null);
                }
                return jX;
            } catch (IOException e10) {
                throw b(e10);
            }
        }
    }

    public c(e eVar, r rVar, d dVar, Nc.d dVar2) {
        n.g(eVar, "call");
        n.g(rVar, "eventListener");
        n.g(dVar, "finder");
        n.g(dVar2, "codec");
        this.f10968a = eVar;
        this.f10969b = rVar;
        this.f10970c = dVar;
        this.f10971d = dVar2;
        this.f10974g = dVar2.c();
    }

    private final void u(IOException iOException) {
        this.f10973f = true;
        this.f10970c.h(iOException);
        this.f10971d.c().H(this.f10968a, iOException);
    }

    public final IOException a(long j10, boolean z10, boolean z11, IOException iOException) {
        if (iOException != null) {
            u(iOException);
        }
        if (z11) {
            if (iOException != null) {
                this.f10969b.s(this.f10968a, iOException);
            } else {
                this.f10969b.q(this.f10968a, j10);
            }
        }
        if (z10) {
            if (iOException != null) {
                this.f10969b.x(this.f10968a, iOException);
            } else {
                this.f10969b.v(this.f10968a, j10);
            }
        }
        return this.f10968a.u(this, z11, z10, iOException);
    }

    public final void b() {
        this.f10971d.cancel();
    }

    public final Y c(B b10, boolean z10) {
        n.g(b10, "request");
        this.f10972e = z10;
        C c10 = b10.c();
        n.d(c10);
        long jA = c10.a();
        this.f10969b.r(this.f10968a);
        return new a(this, this.f10971d.g(b10, jA), jA);
    }

    public final void d() {
        this.f10971d.cancel();
        this.f10968a.u(this, true, true, null);
    }

    public final void e() throws IOException {
        try {
            this.f10971d.a();
        } catch (IOException e10) {
            this.f10969b.s(this.f10968a, e10);
            u(e10);
            throw e10;
        }
    }

    public final void f() throws IOException {
        try {
            this.f10971d.f();
        } catch (IOException e10) {
            this.f10969b.s(this.f10968a, e10);
            u(e10);
            throw e10;
        }
    }

    public final e g() {
        return this.f10968a;
    }

    public final f h() {
        return this.f10974g;
    }

    public final r i() {
        return this.f10969b;
    }

    public final d j() {
        return this.f10970c;
    }

    public final boolean k() {
        return this.f10973f;
    }

    public final boolean l() {
        return !n.c(this.f10970c.d().l().h(), this.f10974g.A().a().l().h());
    }

    public final boolean m() {
        return this.f10972e;
    }

    public final Vc.d.AbstractC0260d n() {
        this.f10968a.B();
        return this.f10971d.c().x(this);
    }

    public final void o() {
        this.f10971d.c().z();
    }

    public final void p() {
        this.f10968a.u(this, true, false, null);
    }

    public final E q(D d10) throws IOException {
        n.g(d10, "response");
        try {
            String strP = D.P(d10, "Content-Type", null, 2, null);
            long jD = this.f10971d.d(d10);
            return new Nc.h(strP, jD, K.d(new b(this, this.f10971d.b(d10), jD)));
        } catch (IOException e10) {
            this.f10969b.x(this.f10968a, e10);
            u(e10);
            throw e10;
        }
    }

    public final D.a r(boolean z10) throws IOException {
        try {
            D.a aVarE = this.f10971d.e(z10);
            if (aVarE == null) {
                return aVarE;
            }
            aVarE.l(this);
            return aVarE;
        } catch (IOException e10) {
            this.f10969b.x(this.f10968a, e10);
            u(e10);
            throw e10;
        }
    }

    public final void s(D d10) {
        n.g(d10, "response");
        this.f10969b.y(this.f10968a, d10);
    }

    public final void t() {
        this.f10969b.z(this.f10968a);
    }

    public final void v() {
        a(-1L, true, true, null);
    }

    public final void w(B b10) throws IOException {
        n.g(b10, "request");
        try {
            this.f10969b.u(this.f10968a);
            this.f10971d.h(b10);
            this.f10969b.t(this.f10968a, b10);
        } catch (IOException e10) {
            this.f10969b.s(this.f10968a, e10);
            u(e10);
            throw e10;
        }
    }
}
