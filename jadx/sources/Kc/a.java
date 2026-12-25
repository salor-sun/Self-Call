package Kc;

import Hc.A;
import Hc.B;
import Hc.C0919c;
import Hc.D;
import Hc.E;
import Hc.InterfaceC0921e;
import Hc.r;
import Hc.t;
import Hc.v;
import Nc.f;
import Nc.h;
import Wc.C1573h;
import Wc.InterfaceC1574i;
import Wc.InterfaceC1575j;
import Wc.K;
import Wc.Y;
import Wc.a0;
import Wc.b0;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0135a f8329b = new C0135a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0919c f8330a;

    /* JADX INFO: renamed from: Kc.a$a, reason: collision with other inner class name */
    public static final class C0135a {
        public /* synthetic */ C0135a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final t c(t tVar, t tVar2) {
            t.a aVar = new t.a();
            int size = tVar.size();
            for (int i10 = 0; i10 < size; i10++) {
                String strN = tVar.n(i10);
                String strR = tVar.r(i10);
                if ((!q.y("Warning", strN, true) || !q.N(strR, "1", false, 2, null)) && (d(strN) || !e(strN) || tVar2.b(strN) == null)) {
                    aVar.c(strN, strR);
                }
            }
            int size2 = tVar2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                String strN2 = tVar2.n(i11);
                if (!d(strN2) && e(strN2)) {
                    aVar.c(strN2, tVar2.r(i11));
                }
            }
            return aVar.e();
        }

        private final boolean d(String str) {
            return q.y("Content-Length", str, true) || q.y("Content-Encoding", str, true) || q.y("Content-Type", str, true);
        }

        private final boolean e(String str) {
            return (q.y("Connection", str, true) || q.y("Keep-Alive", str, true) || q.y("Proxy-Authenticate", str, true) || q.y("Proxy-Authorization", str, true) || q.y("TE", str, true) || q.y("Trailers", str, true) || q.y("Transfer-Encoding", str, true) || q.y("Upgrade", str, true)) ? false : true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final D f(D d10) {
            return (d10 != null ? d10.m() : null) != null ? d10.a0().b(null).c() : d10;
        }

        private C0135a() {
        }
    }

    public static final class b implements a0 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private boolean f8331q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ InterfaceC1575j f8332r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Kc.b f8333s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ InterfaceC1574i f8334t;

        b(InterfaceC1575j interfaceC1575j, Kc.b bVar, InterfaceC1574i interfaceC1574i) {
            this.f8332r = interfaceC1575j;
            this.f8333s = bVar;
            this.f8334t = interfaceC1574i;
        }

        @Override // Wc.a0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!this.f8331q && !Ic.e.s(this, 100, TimeUnit.MILLISECONDS)) {
                this.f8331q = true;
                this.f8333s.a();
            }
            this.f8332r.close();
        }

        @Override // Wc.a0
        public b0 g() {
            return this.f8332r.g();
        }

        @Override // Wc.a0
        public long x(C1573h c1573h, long j10) throws IOException {
            n.g(c1573h, "sink");
            try {
                long jX = this.f8332r.x(c1573h, j10);
                if (jX != -1) {
                    c1573h.B(this.f8334t.f(), c1573h.size() - jX, jX);
                    this.f8334t.G();
                    return jX;
                }
                if (!this.f8331q) {
                    this.f8331q = true;
                    this.f8334t.close();
                }
                return -1L;
            } catch (IOException e10) {
                if (this.f8331q) {
                    throw e10;
                }
                this.f8331q = true;
                this.f8333s.a();
                throw e10;
            }
        }
    }

    public a(C0919c c0919c) {
        this.f8330a = c0919c;
    }

    private final D b(Kc.b bVar, D d10) {
        if (bVar == null) {
            return d10;
        }
        Y yB = bVar.b();
        E eM = d10.m();
        n.d(eM);
        b bVar2 = new b(eM.P0(), bVar, K.c(yB));
        return d10.a0().b(new h(D.P(d10, "Content-Type", null, 2, null), d10.m().j(), K.d(bVar2))).c();
    }

    @Override // Hc.v
    public D a(v.a aVar) {
        r rVarN;
        E eM;
        E eM2;
        E eM3;
        n.g(aVar, "chain");
        InterfaceC0921e interfaceC0921eCall = aVar.call();
        C0919c c0919c = this.f8330a;
        D dB = c0919c != null ? c0919c.b(aVar.b()) : null;
        c cVarB = new c.b(System.currentTimeMillis(), aVar.b(), dB).b();
        B b10 = cVarB.b();
        D dA = cVarB.a();
        C0919c c0919c2 = this.f8330a;
        if (c0919c2 != null) {
            c0919c2.B(cVarB);
        }
        Mc.e eVar = interfaceC0921eCall instanceof Mc.e ? (Mc.e) interfaceC0921eCall : null;
        if (eVar == null || (rVarN = eVar.n()) == null) {
            rVarN = r.f7104b;
        }
        if (dB != null && dA == null && (eM3 = dB.m()) != null) {
            Ic.e.m(eM3);
        }
        if (b10 == null && dA == null) {
            D dC = new D.a().r(aVar.b()).p(A.HTTP_1_1).g(504).m("Unsatisfiable Request (only-if-cached)").b(Ic.e.f7743c).s(-1L).q(System.currentTimeMillis()).c();
            rVarN.A(interfaceC0921eCall, dC);
            return dC;
        }
        if (b10 == null) {
            n.d(dA);
            D dC2 = dA.a0().d(f8329b.f(dA)).c();
            rVarN.b(interfaceC0921eCall, dC2);
            return dC2;
        }
        if (dA != null) {
            rVarN.a(interfaceC0921eCall, dA);
        } else if (this.f8330a != null) {
            rVarN.c(interfaceC0921eCall);
        }
        try {
            D dA2 = aVar.a(b10);
            if (dA2 == null && dB != null && (eM2 = dB.m()) != null) {
                Ic.e.m(eM2);
            }
            if (dA != null) {
                if (dA2 != null && dA2.z() == 304) {
                    D.a aVarA0 = dA.a0();
                    C0135a c0135a = f8329b;
                    D dC3 = aVarA0.k(c0135a.c(dA.S(), dA2.S())).s(dA2.v0()).q(dA2.p0()).d(c0135a.f(dA)).n(c0135a.f(dA2)).c();
                    E eM4 = dA2.m();
                    n.d(eM4);
                    eM4.close();
                    C0919c c0919c3 = this.f8330a;
                    n.d(c0919c3);
                    c0919c3.z();
                    this.f8330a.E(dA, dC3);
                    rVarN.b(interfaceC0921eCall, dC3);
                    return dC3;
                }
                E eM5 = dA.m();
                if (eM5 != null) {
                    Ic.e.m(eM5);
                }
            }
            n.d(dA2);
            D.a aVarA1 = dA2.a0();
            C0135a c0135a2 = f8329b;
            D dC4 = aVarA1.d(c0135a2.f(dA)).n(c0135a2.f(dA2)).c();
            if (this.f8330a != null) {
                if (Nc.e.b(dC4) && c.f8335c.a(dC4, b10)) {
                    D dB2 = b(this.f8330a.m(dC4), dC4);
                    if (dA != null) {
                        rVarN.c(interfaceC0921eCall);
                    }
                    return dB2;
                }
                if (f.f11754a.a(b10.j())) {
                    try {
                        this.f8330a.o(b10);
                    } catch (IOException unused) {
                    }
                }
            }
            return dC4;
        } catch (Throwable th) {
            if (dB != null && (eM = dB.m()) != null) {
                Ic.e.m(eM);
            }
            throw th;
        }
    }
}
