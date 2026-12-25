package Hc;

import Na.AbstractC1199u;
import Na.X;
import Wc.AbstractC1582q;
import Wc.C1573h;
import Wc.C1576k;
import Wc.InterfaceC1574i;
import Wc.InterfaceC1575j;
import Wc.K;
import Wc.Y;
import Wc.a0;
import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: Hc.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0919c implements Closeable, Flushable {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final b f6861w = new b(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Kc.d f6862q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f6863r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f6864s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f6865t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f6866u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f6867v;

    /* JADX INFO: renamed from: Hc.c$a */
    private static final class a extends E {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final Kc.d.C0136d f6868r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final String f6869s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final String f6870t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final InterfaceC1575j f6871u;

        /* JADX INFO: renamed from: Hc.c$a$a, reason: collision with other inner class name */
        public static final class C0095a extends Wc.r {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ a f6872r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0095a(a0 a0Var, a aVar) {
                super(a0Var);
                this.f6872r = aVar;
            }

            @Override // Wc.r, Wc.a0, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                this.f6872r.s().close();
                super.close();
            }
        }

        public a(Kc.d.C0136d c0136d, String str, String str2) {
            p026bb.n.g(c0136d, "snapshot");
            this.f6868r = c0136d;
            this.f6869s = str;
            this.f6870t = str2;
            this.f6871u = K.d(new C0095a(c0136d.b(1), this));
        }

        @Override // Hc.E
        public InterfaceC1575j P0() {
            return this.f6871u;
        }

        @Override // Hc.E
        public long j() {
            String str = this.f6870t;
            if (str != null) {
                return Ic.e.X(str, -1L);
            }
            return -1L;
        }

        @Override // Hc.E
        public x m() {
            String str = this.f6869s;
            if (str != null) {
                return x.f7138e.c(str);
            }
            return null;
        }

        public final Kc.d.C0136d s() {
            return this.f6868r;
        }
    }

    /* JADX INFO: renamed from: Hc.c$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Set d(t tVar) {
            int size = tVar.size();
            TreeSet treeSet = null;
            for (int i10 = 0; i10 < size; i10++) {
                if (p308vc.q.y("Vary", tVar.n(i10), true)) {
                    String strR = tVar.r(i10);
                    if (treeSet == null) {
                        treeSet = new TreeSet(p308vc.q.A(p026bb.I.f27321a));
                    }
                    Iterator it = p308vc.q.I0(strR, new char[]{','}, false, 0, 6, null).iterator();
                    while (it.hasNext()) {
                        treeSet.add(p308vc.q.f1((String) it.next()).toString());
                    }
                }
            }
            return treeSet == null ? X.d() : treeSet;
        }

        private final t e(t tVar, t tVar2) {
            Set setD = d(tVar2);
            if (setD.isEmpty()) {
                return Ic.e.f7742b;
            }
            t.a aVar = new t.a();
            int size = tVar.size();
            for (int i10 = 0; i10 < size; i10++) {
                String strN = tVar.n(i10);
                if (setD.contains(strN)) {
                    aVar.a(strN, tVar.r(i10));
                }
            }
            return aVar.e();
        }

        public final boolean a(D d10) {
            p026bb.n.g(d10, "<this>");
            return d(d10.S()).contains("*");
        }

        public final String b(u uVar) {
            p026bb.n.g(uVar, "url");
            return C1576k.f18363t.g(uVar.toString()).C().q();
        }

        public final int c(InterfaceC1575j interfaceC1575j) throws IOException {
            p026bb.n.g(interfaceC1575j, "source");
            try {
                long jW0 = interfaceC1575j.w0();
                String strV = interfaceC1575j.V();
                if (jW0 >= 0 && jW0 <= 2147483647L && strV.length() <= 0) {
                    return (int) jW0;
                }
                throw new IOException("expected an int but was \"" + jW0 + strV + '\"');
            } catch (NumberFormatException e10) {
                throw new IOException(e10.getMessage());
            }
        }

        public final t f(D d10) {
            p026bb.n.g(d10, "<this>");
            D dY = d10.Y();
            p026bb.n.d(dY);
            return e(dY.r0().g(), d10.S());
        }

        public final boolean g(D d10, t tVar, B b10) {
            p026bb.n.g(d10, "cachedResponse");
            p026bb.n.g(tVar, "cachedRequest");
            p026bb.n.g(b10, "newRequest");
            Set<String> setD = d(d10.S());
            if ((setD instanceof Collection) && setD.isEmpty()) {
                return true;
            }
            for (String str : setD) {
                if (!p026bb.n.c(tVar.s(str), b10.h(str))) {
                    return false;
                }
            }
            return true;
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: Hc.c$d */
    private final class d implements Kc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Kc.d.b f6886a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Y f6887b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Y f6888c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f6889d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ C0919c f6890e;

        /* JADX INFO: renamed from: Hc.c$d$a */
        public static final class a extends AbstractC1582q {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ C0919c f6891r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ d f6892s;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C0919c c0919c, d dVar, Y y10) {
                super(y10);
                this.f6891r = c0919c;
                this.f6892s = dVar;
            }

            @Override // Wc.AbstractC1582q, Wc.Y, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                C0919c c0919c = this.f6891r;
                d dVar = this.f6892s;
                synchronized (c0919c) {
                    if (dVar.d()) {
                        return;
                    }
                    dVar.e(true);
                    c0919c.u(c0919c.j() + 1);
                    super.close();
                    this.f6892s.f6886a.b();
                }
            }
        }

        public d(C0919c c0919c, Kc.d.b bVar) {
            p026bb.n.g(bVar, "editor");
            this.f6890e = c0919c;
            this.f6886a = bVar;
            Y yF = bVar.f(1);
            this.f6887b = yF;
            this.f6888c = new a(c0919c, this, yF);
        }

        @Override // Kc.b
        public void a() {
            C0919c c0919c = this.f6890e;
            synchronized (c0919c) {
                if (this.f6889d) {
                    return;
                }
                this.f6889d = true;
                c0919c.s(c0919c.e() + 1);
                Ic.e.m(this.f6887b);
                try {
                    this.f6886a.a();
                } catch (IOException unused) {
                }
            }
        }

        @Override // Kc.b
        public Y b() {
            return this.f6888c;
        }

        public final boolean d() {
            return this.f6889d;
        }

        public final void e(boolean z10) {
            this.f6889d = z10;
        }
    }

    public C0919c(File file, long j10, Qc.a aVar) {
        p026bb.n.g(file, "directory");
        p026bb.n.g(aVar, "fileSystem");
        this.f6862q = new Kc.d(aVar, file, 201105, 2, j10, Lc.e.f9245i);
    }

    private final void a(Kc.d.b bVar) {
        if (bVar != null) {
            try {
                bVar.a();
            } catch (IOException unused) {
            }
        }
    }

    public final synchronized void B(Kc.c cVar) {
        try {
            p026bb.n.g(cVar, "cacheStrategy");
            this.f6867v++;
            if (cVar.b() != null) {
                this.f6865t++;
            } else if (cVar.a() != null) {
                this.f6866u++;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void E(D d10, D d11) {
        Kc.d.b bVarA;
        p026bb.n.g(d10, "cached");
        p026bb.n.g(d11, "network");
        C0096c c0096c = new C0096c(d11);
        E eM = d10.m();
        p026bb.n.e(eM, "null cannot be cast to non-null type okhttp3.Cache.CacheResponseBody");
        try {
            bVarA = ((a) eM).s().a();
            if (bVarA == null) {
                return;
            }
            try {
                c0096c.f(bVarA);
                bVarA.b();
            } catch (IOException unused) {
                a(bVarA);
            }
        } catch (IOException unused2) {
            bVarA = null;
        }
    }

    public final D b(B b10) {
        p026bb.n.g(b10, "request");
        try {
            Kc.d.C0136d c0136dP = this.f6862q.P(f6861w.b(b10.n()));
            if (c0136dP == null) {
                return null;
            }
            try {
                C0096c c0096c = new C0096c(c0136dP.b(0));
                D d10 = c0096c.d(c0136dP);
                if (c0096c.b(b10, d10)) {
                    return d10;
                }
                E eM = d10.m();
                if (eM != null) {
                    Ic.e.m(eM);
                }
                return null;
            } catch (IOException unused) {
                Ic.e.m(c0136dP);
                return null;
            }
        } catch (IOException unused2) {
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f6862q.close();
    }

    public final int e() {
        return this.f6864s;
    }

    @Override // java.io.Flushable
    public void flush() {
        this.f6862q.flush();
    }

    public final int j() {
        return this.f6863r;
    }

    public final Kc.b m(D d10) {
        Kc.d.b bVarM;
        p026bb.n.g(d10, "response");
        String strJ = d10.r0().j();
        if (Nc.f.f11754a.a(d10.r0().j())) {
            try {
                o(d10.r0());
            } catch (IOException unused) {
            }
            return null;
        }
        if (!p026bb.n.c(strJ, "GET")) {
            return null;
        }
        b bVar = f6861w;
        if (bVar.a(d10)) {
            return null;
        }
        C0096c c0096c = new C0096c(d10);
        try {
            bVarM = Kc.d.M(this.f6862q, bVar.b(d10.r0().n()), 0L, 2, null);
            if (bVarM == null) {
                return null;
            }
            try {
                c0096c.f(bVarM);
                return new d(this, bVarM);
            } catch (IOException unused2) {
                a(bVarM);
                return null;
            }
        } catch (IOException unused3) {
            bVarM = null;
        }
    }

    public final void o(B b10) {
        p026bb.n.g(b10, "request");
        this.f6862q.x0(f6861w.b(b10.n()));
    }

    public final void s(int i10) {
        this.f6864s = i10;
    }

    public final void u(int i10) {
        this.f6863r = i10;
    }

    public final synchronized void z() {
        this.f6866u++;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0919c(File file, long j10) {
        this(file, j10, Qc.a.f13963b);
        p026bb.n.g(file, "directory");
    }

    /* JADX INFO: renamed from: Hc.c$c, reason: collision with other inner class name */
    private static final class C0096c {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final a f6873k = new a(null);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f6874l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f6875m;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final u f6876a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final t f6877b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f6878c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final A f6879d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f6880e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f6881f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final t f6882g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final s f6883h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final long f6884i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final long f6885j;

        /* JADX INFO: renamed from: Hc.c$c$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        static {
            StringBuilder sb2 = new StringBuilder();
            Rc.j.a aVar = Rc.j.f15613a;
            sb2.append(aVar.g().g());
            sb2.append("-Sent-Millis");
            f6874l = sb2.toString();
            f6875m = aVar.g().g() + "-Received-Millis";
        }

        public C0096c(a0 a0Var) throws IOException {
            p026bb.n.g(a0Var, "rawSource");
            try {
                InterfaceC1575j interfaceC1575jD = K.d(a0Var);
                String strV = interfaceC1575jD.V();
                u uVarF = u.f7116k.f(strV);
                if (uVarF == null) {
                    IOException iOException = new IOException("Cache corruption for " + strV);
                    Rc.j.f15613a.g().k("cache corruption", 5, iOException);
                    throw iOException;
                }
                this.f6876a = uVarF;
                this.f6878c = interfaceC1575jD.V();
                t.a aVar = new t.a();
                int iC = C0919c.f6861w.c(interfaceC1575jD);
                for (int i10 = 0; i10 < iC; i10++) {
                    aVar.b(interfaceC1575jD.V());
                }
                this.f6877b = aVar.e();
                Nc.k kVarA = Nc.k.f11770d.a(interfaceC1575jD.V());
                this.f6879d = kVarA.f11771a;
                this.f6880e = kVarA.f11772b;
                this.f6881f = kVarA.f11773c;
                t.a aVar2 = new t.a();
                int iC2 = C0919c.f6861w.c(interfaceC1575jD);
                for (int i11 = 0; i11 < iC2; i11++) {
                    aVar2.b(interfaceC1575jD.V());
                }
                String str = f6874l;
                String strF = aVar2.f(str);
                String str2 = f6875m;
                String strF2 = aVar2.f(str2);
                aVar2.h(str);
                aVar2.h(str2);
                this.f6884i = strF != null ? Long.parseLong(strF) : 0L;
                this.f6885j = strF2 != null ? Long.parseLong(strF2) : 0L;
                this.f6882g = aVar2.e();
                if (a()) {
                    String strV2 = interfaceC1575jD.V();
                    if (strV2.length() > 0) {
                        throw new IOException("expected \"\" but was \"" + strV2 + '\"');
                    }
                    this.f6883h = s.f7105e.a(!interfaceC1575jD.t0() ? G.f6838r.a(interfaceC1575jD.V()) : G.SSL_3_0, C0925i.f6981b.b(interfaceC1575jD.V()), c(interfaceC1575jD), c(interfaceC1575jD));
                } else {
                    this.f6883h = null;
                }
                Ma.D d10 = Ma.D.f10906a;
                Xa.c.a(a0Var, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Xa.c.a(a0Var, th);
                    throw th2;
                }
            }
        }

        private final boolean a() {
            return p026bb.n.c(this.f6876a.q(), "https");
        }

        private final List c(InterfaceC1575j interfaceC1575j) throws IOException {
            int iC = C0919c.f6861w.c(interfaceC1575j);
            if (iC == -1) {
                return AbstractC1199u.l();
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(iC);
                for (int i10 = 0; i10 < iC; i10++) {
                    String strV = interfaceC1575j.V();
                    C1573h c1573h = new C1573h();
                    C1576k c1576kD = C1576k.f18363t.d(strV);
                    if (c1576kD == null) {
                        throw new IOException("Corrupt certificate in cache entry");
                    }
                    c1573h.S0(c1576kD);
                    arrayList.add(certificateFactory.generateCertificate(c1573h.q()));
                }
                return arrayList;
            } catch (CertificateException e10) {
                throw new IOException(e10.getMessage());
            }
        }

        private final void e(InterfaceC1574i interfaceC1574i, List list) throws IOException {
            try {
                interfaceC1574i.h0(list.size()).writeByte(10);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    byte[] encoded = ((Certificate) it.next()).getEncoded();
                    C1576k.a aVar = C1576k.f18363t;
                    p026bb.n.f(encoded, "bytes");
                    interfaceC1574i.O(C1576k.a.j(aVar, encoded, 0, 0, 3, null).f()).writeByte(10);
                }
            } catch (CertificateEncodingException e10) {
                throw new IOException(e10.getMessage());
            }
        }

        public final boolean b(B b10, D d10) {
            p026bb.n.g(b10, "request");
            p026bb.n.g(d10, "response");
            return p026bb.n.c(this.f6876a, b10.n()) && p026bb.n.c(this.f6878c, b10.j()) && C0919c.f6861w.g(d10, this.f6877b, b10);
        }

        public final D d(Kc.d.C0136d c0136d) {
            p026bb.n.g(c0136d, "snapshot");
            String strB = this.f6882g.b("Content-Type");
            String strB2 = this.f6882g.b("Content-Length");
            return new D.a().r(new B.a().l(this.f6876a).g(this.f6878c, null).f(this.f6877b).b()).p(this.f6879d).g(this.f6880e).m(this.f6881f).k(this.f6882g).b(new a(c0136d, strB, strB2)).i(this.f6883h).s(this.f6884i).q(this.f6885j).c();
        }

        public final void f(Kc.d.b bVar) throws IOException {
            p026bb.n.g(bVar, "editor");
            InterfaceC1574i interfaceC1574iC = K.c(bVar.f(0));
            try {
                interfaceC1574iC.O(this.f6876a.toString()).writeByte(10);
                interfaceC1574iC.O(this.f6878c).writeByte(10);
                interfaceC1574iC.h0(this.f6877b.size()).writeByte(10);
                int size = this.f6877b.size();
                for (int i10 = 0; i10 < size; i10++) {
                    interfaceC1574iC.O(this.f6877b.n(i10)).O(": ").O(this.f6877b.r(i10)).writeByte(10);
                }
                interfaceC1574iC.O(new Nc.k(this.f6879d, this.f6880e, this.f6881f).toString()).writeByte(10);
                interfaceC1574iC.h0(this.f6882g.size() + 2).writeByte(10);
                int size2 = this.f6882g.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    interfaceC1574iC.O(this.f6882g.n(i11)).O(": ").O(this.f6882g.r(i11)).writeByte(10);
                }
                interfaceC1574iC.O(f6874l).O(": ").h0(this.f6884i).writeByte(10);
                interfaceC1574iC.O(f6875m).O(": ").h0(this.f6885j).writeByte(10);
                if (a()) {
                    interfaceC1574iC.writeByte(10);
                    s sVar = this.f6883h;
                    p026bb.n.d(sVar);
                    interfaceC1574iC.O(sVar.a().c()).writeByte(10);
                    e(interfaceC1574iC, this.f6883h.d());
                    e(interfaceC1574iC, this.f6883h.c());
                    interfaceC1574iC.O(this.f6883h.e().f()).writeByte(10);
                }
                Ma.D d10 = Ma.D.f10906a;
                Xa.c.a(interfaceC1574iC, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Xa.c.a(interfaceC1574iC, th);
                    throw th2;
                }
            }
        }

        public C0096c(D d10) {
            p026bb.n.g(d10, "response");
            this.f6876a = d10.r0().n();
            this.f6877b = C0919c.f6861w.f(d10);
            this.f6878c = d10.r0().j();
            this.f6879d = d10.o0();
            this.f6880e = d10.z();
            this.f6881f = d10.W();
            this.f6882g = d10.S();
            this.f6883h = d10.E();
            this.f6884i = d10.v0();
            this.f6885j = d10.p0();
        }
    }
}
