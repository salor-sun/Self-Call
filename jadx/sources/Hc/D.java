package Hc;

import Na.AbstractC1199u;
import java.io.Closeable;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class D implements Closeable {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final long f6804A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final long f6805B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final Mc.c f6806C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private C0920d f6807D;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final B f6808q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final A f6809r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final String f6810s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f6811t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final s f6812u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final t f6813v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final E f6814w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final D f6815x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final D f6816y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final D f6817z;

    public D(B b10, A a10, String str, int i10, s sVar, t tVar, E e10, D d10, D d11, D d12, long j10, long j11, Mc.c cVar) {
        p026bb.n.g(b10, "request");
        p026bb.n.g(a10, "protocol");
        p026bb.n.g(str, "message");
        p026bb.n.g(tVar, "headers");
        this.f6808q = b10;
        this.f6809r = a10;
        this.f6810s = str;
        this.f6811t = i10;
        this.f6812u = sVar;
        this.f6813v = tVar;
        this.f6814w = e10;
        this.f6815x = d10;
        this.f6816y = d11;
        this.f6817z = d12;
        this.f6804A = j10;
        this.f6805B = j11;
        this.f6806C = cVar;
    }

    public static /* synthetic */ String P(D d10, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        return d10.M(str, str2);
    }

    public final Mc.c B() {
        return this.f6806C;
    }

    public final s E() {
        return this.f6812u;
    }

    public final String J(String str) {
        p026bb.n.g(str, "name");
        return P(this, str, null, 2, null);
    }

    public final String M(String str, String str2) {
        p026bb.n.g(str, "name");
        String strB = this.f6813v.b(str);
        return strB == null ? str2 : strB;
    }

    public final t S() {
        return this.f6813v;
    }

    public final boolean T() {
        int i10 = this.f6811t;
        if (i10 == 307 || i10 == 308) {
            return true;
        }
        switch (i10) {
            case 300:
            case 301:
            case 302:
            case 303:
                return true;
            default:
                return false;
        }
    }

    public final boolean U() {
        int i10 = this.f6811t;
        return 200 <= i10 && i10 < 300;
    }

    public final String W() {
        return this.f6810s;
    }

    public final D Y() {
        return this.f6815x;
    }

    public final E a() {
        return this.f6814w;
    }

    public final a a0() {
        return new a(this);
    }

    public final int b() {
        return this.f6811t;
    }

    public final D b0() {
        return this.f6817z;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        E e10 = this.f6814w;
        if (e10 == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed");
        }
        e10.close();
    }

    public final t e() {
        return this.f6813v;
    }

    public final B j() {
        return this.f6808q;
    }

    public final E m() {
        return this.f6814w;
    }

    public final C0920d o() {
        C0920d c0920d = this.f6807D;
        if (c0920d != null) {
            return c0920d;
        }
        C0920d c0920dB = C0920d.f6893n.b(this.f6813v);
        this.f6807D = c0920dB;
        return c0920dB;
    }

    public final A o0() {
        return this.f6809r;
    }

    public final long p0() {
        return this.f6805B;
    }

    public final B r0() {
        return this.f6808q;
    }

    public final D s() {
        return this.f6816y;
    }

    public String toString() {
        return "Response{protocol=" + this.f6809r + ", code=" + this.f6811t + ", message=" + this.f6810s + ", url=" + this.f6808q.n() + '}';
    }

    public final List u() {
        String str;
        t tVar = this.f6813v;
        int i10 = this.f6811t;
        if (i10 == 401) {
            str = "WWW-Authenticate";
        } else {
            if (i10 != 407) {
                return AbstractC1199u.l();
            }
            str = "Proxy-Authenticate";
        }
        return Nc.e.a(tVar, str);
    }

    public final long v0() {
        return this.f6804A;
    }

    public final int z() {
        return this.f6811t;
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private B f6818a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private A f6819b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f6820c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f6821d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private s f6822e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private t.a f6823f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private E f6824g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private D f6825h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private D f6826i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private D f6827j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f6828k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f6829l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private Mc.c f6830m;

        public a() {
            this.f6820c = -1;
            this.f6823f = new t.a();
        }

        private final void e(D d10) {
            if (d10 != null && d10.m() != null) {
                throw new IllegalArgumentException("priorResponse.body != null");
            }
        }

        private final void f(String str, D d10) {
            if (d10 != null) {
                if (d10.m() != null) {
                    throw new IllegalArgumentException((str + ".body != null").toString());
                }
                if (d10.Y() != null) {
                    throw new IllegalArgumentException((str + ".networkResponse != null").toString());
                }
                if (d10.s() != null) {
                    throw new IllegalArgumentException((str + ".cacheResponse != null").toString());
                }
                if (d10.b0() == null) {
                    return;
                }
                throw new IllegalArgumentException((str + ".priorResponse != null").toString());
            }
        }

        public a a(String str, String str2) {
            p026bb.n.g(str, "name");
            p026bb.n.g(str2, "value");
            this.f6823f.a(str, str2);
            return this;
        }

        public a b(E e10) {
            this.f6824g = e10;
            return this;
        }

        public D c() {
            int i10 = this.f6820c;
            if (i10 < 0) {
                throw new IllegalStateException(("code < 0: " + this.f6820c).toString());
            }
            B b10 = this.f6818a;
            if (b10 == null) {
                throw new IllegalStateException("request == null");
            }
            A a10 = this.f6819b;
            if (a10 == null) {
                throw new IllegalStateException("protocol == null");
            }
            String str = this.f6821d;
            if (str != null) {
                return new D(b10, a10, str, i10, this.f6822e, this.f6823f.e(), this.f6824g, this.f6825h, this.f6826i, this.f6827j, this.f6828k, this.f6829l, this.f6830m);
            }
            throw new IllegalStateException("message == null");
        }

        public a d(D d10) {
            f("cacheResponse", d10);
            this.f6826i = d10;
            return this;
        }

        public a g(int i10) {
            this.f6820c = i10;
            return this;
        }

        public final int h() {
            return this.f6820c;
        }

        public a i(s sVar) {
            this.f6822e = sVar;
            return this;
        }

        public a j(String str, String str2) {
            p026bb.n.g(str, "name");
            p026bb.n.g(str2, "value");
            this.f6823f.i(str, str2);
            return this;
        }

        public a k(t tVar) {
            p026bb.n.g(tVar, "headers");
            this.f6823f = tVar.p();
            return this;
        }

        public final void l(Mc.c cVar) {
            p026bb.n.g(cVar, "deferredTrailers");
            this.f6830m = cVar;
        }

        public a m(String str) {
            p026bb.n.g(str, "message");
            this.f6821d = str;
            return this;
        }

        public a n(D d10) {
            f("networkResponse", d10);
            this.f6825h = d10;
            return this;
        }

        public a o(D d10) {
            e(d10);
            this.f6827j = d10;
            return this;
        }

        public a p(A a10) {
            p026bb.n.g(a10, "protocol");
            this.f6819b = a10;
            return this;
        }

        public a q(long j10) {
            this.f6829l = j10;
            return this;
        }

        public a r(B b10) {
            p026bb.n.g(b10, "request");
            this.f6818a = b10;
            return this;
        }

        public a s(long j10) {
            this.f6828k = j10;
            return this;
        }

        public a(D d10) {
            p026bb.n.g(d10, "response");
            this.f6820c = -1;
            this.f6818a = d10.r0();
            this.f6819b = d10.o0();
            this.f6820c = d10.z();
            this.f6821d = d10.W();
            this.f6822e = d10.E();
            this.f6823f = d10.S().p();
            this.f6824g = d10.m();
            this.f6825h = d10.Y();
            this.f6826i = d10.s();
            this.f6827j = d10.b0();
            this.f6828k = d10.v0();
            this.f6829l = d10.p0();
            this.f6830m = d10.B();
        }
    }
}
