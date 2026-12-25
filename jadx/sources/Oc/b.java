package Oc;

import Hc.B;
import Hc.D;
import Hc.t;
import Hc.u;
import Hc.z;
import Nc.i;
import Nc.k;
import Wc.C1573h;
import Wc.C1583s;
import Wc.InterfaceC1574i;
import Wc.InterfaceC1575j;
import Wc.Y;
import Wc.a0;
import Wc.b0;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Nc.d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final d f12497h = new d(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z f12498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Mc.f f12499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC1575j f12500c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final InterfaceC1574i f12501d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f12502e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Oc.a f12503f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private t f12504g;

    private abstract class a implements a0 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final C1583s f12505q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private boolean f12506r;

        public a() {
            this.f12505q = new C1583s(b.this.f12500c.g());
        }

        protected final boolean a() {
            return this.f12506r;
        }

        public final void b() {
            if (b.this.f12502e == 6) {
                return;
            }
            if (b.this.f12502e == 5) {
                b.this.r(this.f12505q);
                b.this.f12502e = 6;
            } else {
                throw new IllegalStateException("state: " + b.this.f12502e);
            }
        }

        protected final void e(boolean z10) {
            this.f12506r = z10;
        }

        @Override // Wc.a0
        public b0 g() {
            return this.f12505q;
        }

        @Override // Wc.a0
        public long x(C1573h c1573h, long j10) throws IOException {
            n.g(c1573h, "sink");
            try {
                return b.this.f12500c.x(c1573h, j10);
            } catch (IOException e10) {
                b.this.c().z();
                b();
                throw e10;
            }
        }
    }

    /* JADX INFO: renamed from: Oc.b$b, reason: collision with other inner class name */
    private final class C0185b implements Y {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final C1583s f12508q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private boolean f12509r;

        public C0185b() {
            this.f12508q = new C1583s(b.this.f12501d.g());
        }

        @Override // Wc.Y
        public void C(C1573h c1573h, long j10) {
            n.g(c1573h, "source");
            if (this.f12509r) {
                throw new IllegalStateException("closed");
            }
            if (j10 == 0) {
                return;
            }
            b.this.f12501d.E0(j10);
            b.this.f12501d.O("\r\n");
            b.this.f12501d.C(c1573h, j10);
            b.this.f12501d.O("\r\n");
        }

        @Override // Wc.Y, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() {
            if (this.f12509r) {
                return;
            }
            this.f12509r = true;
            b.this.f12501d.O("0\r\n\r\n");
            b.this.r(this.f12508q);
            b.this.f12502e = 3;
        }

        @Override // Wc.Y, java.io.Flushable
        public synchronized void flush() {
            if (this.f12509r) {
                return;
            }
            b.this.f12501d.flush();
        }

        @Override // Wc.Y
        public b0 g() {
            return this.f12508q;
        }
    }

    private final class c extends a {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final u f12511t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private long f12512u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private boolean f12513v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ b f12514w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(b bVar, u uVar) {
            super();
            n.g(uVar, "url");
            this.f12514w = bVar;
            this.f12511t = uVar;
            this.f12512u = -1L;
            this.f12513v = true;
        }

        private final void j() throws ProtocolException {
            if (this.f12512u != -1) {
                this.f12514w.f12500c.V();
            }
            try {
                this.f12512u = this.f12514w.f12500c.U0();
                String string = q.f1(this.f12514w.f12500c.V()).toString();
                if (this.f12512u < 0 || (string.length() > 0 && !q.N(string, ";", false, 2, null))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f12512u + string + '\"');
                }
                if (this.f12512u == 0) {
                    this.f12513v = false;
                    b bVar = this.f12514w;
                    bVar.f12504g = bVar.f12503f.a();
                    z zVar = this.f12514w.f12498a;
                    n.d(zVar);
                    Hc.n nVarR = zVar.r();
                    u uVar = this.f12511t;
                    t tVar = this.f12514w.f12504g;
                    n.d(tVar);
                    Nc.e.f(nVarR, uVar, tVar);
                    b();
                }
            } catch (NumberFormatException e10) {
                throw new ProtocolException(e10.getMessage());
            }
        }

        @Override // Wc.a0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (a()) {
                return;
            }
            if (this.f12513v && !Ic.e.s(this, 100, TimeUnit.MILLISECONDS)) {
                this.f12514w.c().z();
                b();
            }
            e(true);
        }

        @Override // Oc.b.a, Wc.a0
        public long x(C1573h c1573h, long j10) throws IOException {
            n.g(c1573h, "sink");
            if (j10 < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
            }
            if (a()) {
                throw new IllegalStateException("closed");
            }
            if (!this.f12513v) {
                return -1L;
            }
            long j11 = this.f12512u;
            if (j11 == 0 || j11 == -1) {
                j();
                if (!this.f12513v) {
                    return -1L;
                }
            }
            long jX = super.x(c1573h, Math.min(j10, this.f12512u));
            if (jX != -1) {
                this.f12512u -= jX;
                return jX;
            }
            this.f12514w.c().z();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            b();
            throw protocolException;
        }
    }

    public static final class d {
        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private d() {
        }
    }

    private final class e extends a {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private long f12515t;

        public e(long j10) {
            super();
            this.f12515t = j10;
            if (j10 == 0) {
                b();
            }
        }

        @Override // Wc.a0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (a()) {
                return;
            }
            if (this.f12515t != 0 && !Ic.e.s(this, 100, TimeUnit.MILLISECONDS)) {
                b.this.c().z();
                b();
            }
            e(true);
        }

        @Override // Oc.b.a, Wc.a0
        public long x(C1573h c1573h, long j10) throws IOException {
            n.g(c1573h, "sink");
            if (j10 < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
            }
            if (a()) {
                throw new IllegalStateException("closed");
            }
            long j11 = this.f12515t;
            if (j11 == 0) {
                return -1L;
            }
            long jX = super.x(c1573h, Math.min(j11, j10));
            if (jX == -1) {
                b.this.c().z();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                b();
                throw protocolException;
            }
            long j12 = this.f12515t - jX;
            this.f12515t = j12;
            if (j12 == 0) {
                b();
            }
            return jX;
        }
    }

    private final class f implements Y {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final C1583s f12517q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private boolean f12518r;

        public f() {
            this.f12517q = new C1583s(b.this.f12501d.g());
        }

        @Override // Wc.Y
        public void C(C1573h c1573h, long j10) {
            n.g(c1573h, "source");
            if (this.f12518r) {
                throw new IllegalStateException("closed");
            }
            Ic.e.l(c1573h.size(), 0L, j10);
            b.this.f12501d.C(c1573h, j10);
        }

        @Override // Wc.Y, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f12518r) {
                return;
            }
            this.f12518r = true;
            b.this.r(this.f12517q);
            b.this.f12502e = 3;
        }

        @Override // Wc.Y, java.io.Flushable
        public void flush() {
            if (this.f12518r) {
                return;
            }
            b.this.f12501d.flush();
        }

        @Override // Wc.Y
        public b0 g() {
            return this.f12517q;
        }
    }

    private final class g extends a {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private boolean f12520t;

        public g() {
            super();
        }

        @Override // Wc.a0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (a()) {
                return;
            }
            if (!this.f12520t) {
                b();
            }
            e(true);
        }

        @Override // Oc.b.a, Wc.a0
        public long x(C1573h c1573h, long j10) throws IOException {
            n.g(c1573h, "sink");
            if (j10 < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
            }
            if (a()) {
                throw new IllegalStateException("closed");
            }
            if (this.f12520t) {
                return -1L;
            }
            long jX = super.x(c1573h, j10);
            if (jX != -1) {
                return jX;
            }
            this.f12520t = true;
            b();
            return -1L;
        }
    }

    public b(z zVar, Mc.f fVar, InterfaceC1575j interfaceC1575j, InterfaceC1574i interfaceC1574i) {
        n.g(fVar, "connection");
        n.g(interfaceC1575j, "source");
        n.g(interfaceC1574i, "sink");
        this.f12498a = zVar;
        this.f12499b = fVar;
        this.f12500c = interfaceC1575j;
        this.f12501d = interfaceC1574i;
        this.f12503f = new Oc.a(interfaceC1575j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r(C1583s c1583s) {
        b0 b0VarI = c1583s.i();
        c1583s.j(b0.f18324e);
        b0VarI.a();
        b0VarI.b();
    }

    private final boolean s(B b10) {
        return q.y("chunked", b10.f("Transfer-Encoding"), true);
    }

    private final boolean t(D d10) {
        return q.y("chunked", D.P(d10, "Transfer-Encoding", null, 2, null), true);
    }

    private final Y u() {
        if (this.f12502e == 1) {
            this.f12502e = 2;
            return new C0185b();
        }
        throw new IllegalStateException(("state: " + this.f12502e).toString());
    }

    private final a0 v(u uVar) {
        if (this.f12502e == 4) {
            this.f12502e = 5;
            return new c(this, uVar);
        }
        throw new IllegalStateException(("state: " + this.f12502e).toString());
    }

    private final a0 w(long j10) {
        if (this.f12502e == 4) {
            this.f12502e = 5;
            return new e(j10);
        }
        throw new IllegalStateException(("state: " + this.f12502e).toString());
    }

    private final Y x() {
        if (this.f12502e == 1) {
            this.f12502e = 2;
            return new f();
        }
        throw new IllegalStateException(("state: " + this.f12502e).toString());
    }

    private final a0 y() {
        if (this.f12502e == 4) {
            this.f12502e = 5;
            c().z();
            return new g();
        }
        throw new IllegalStateException(("state: " + this.f12502e).toString());
    }

    public final void A(t tVar, String str) {
        n.g(tVar, "headers");
        n.g(str, "requestLine");
        if (this.f12502e != 0) {
            throw new IllegalStateException(("state: " + this.f12502e).toString());
        }
        this.f12501d.O(str).O("\r\n");
        int size = tVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f12501d.O(tVar.n(i10)).O(": ").O(tVar.r(i10)).O("\r\n");
        }
        this.f12501d.O("\r\n");
        this.f12502e = 1;
    }

    @Override // Nc.d
    public void a() {
        this.f12501d.flush();
    }

    @Override // Nc.d
    public a0 b(D d10) {
        n.g(d10, "response");
        if (!Nc.e.b(d10)) {
            return w(0L);
        }
        if (t(d10)) {
            return v(d10.r0().n());
        }
        long jV = Ic.e.v(d10);
        return jV != -1 ? w(jV) : y();
    }

    @Override // Nc.d
    public Mc.f c() {
        return this.f12499b;
    }

    @Override // Nc.d
    public void cancel() {
        c().d();
    }

    @Override // Nc.d
    public long d(D d10) {
        n.g(d10, "response");
        if (!Nc.e.b(d10)) {
            return 0L;
        }
        if (t(d10)) {
            return -1L;
        }
        return Ic.e.v(d10);
    }

    @Override // Nc.d
    public D.a e(boolean z10) {
        int i10 = this.f12502e;
        if (i10 != 1 && i10 != 2 && i10 != 3) {
            throw new IllegalStateException(("state: " + this.f12502e).toString());
        }
        try {
            k kVarA = k.f11770d.a(this.f12503f.b());
            D.a aVarK = new D.a().p(kVarA.f11771a).g(kVarA.f11772b).m(kVarA.f11773c).k(this.f12503f.a());
            if (z10 && kVarA.f11772b == 100) {
                return null;
            }
            int i11 = kVarA.f11772b;
            if (i11 == 100) {
                this.f12502e = 3;
                return aVarK;
            }
            if (102 > i11 || i11 >= 200) {
                this.f12502e = 4;
                return aVarK;
            }
            this.f12502e = 3;
            return aVarK;
        } catch (EOFException e10) {
            throw new IOException("unexpected end of stream on " + c().A().a().l().o(), e10);
        }
    }

    @Override // Nc.d
    public void f() {
        this.f12501d.flush();
    }

    @Override // Nc.d
    public Y g(B b10, long j10) throws ProtocolException {
        n.g(b10, "request");
        if (b10.c() != null && b10.c().d()) {
            throw new ProtocolException("Duplex connections are not supported for HTTP/1");
        }
        if (s(b10)) {
            return u();
        }
        if (j10 != -1) {
            return x();
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    @Override // Nc.d
    public void h(B b10) {
        n.g(b10, "request");
        i iVar = i.f11767a;
        Proxy.Type type = c().A().b().type();
        n.f(type, "connection.route().proxy.type()");
        A(b10.g(), iVar.a(b10, type));
    }

    public final void z(D d10) {
        n.g(d10, "response");
        long jV = Ic.e.v(d10);
        if (jV == -1) {
            return;
        }
        a0 a0VarW = w(jV);
        Ic.e.M(a0VarW, Integer.MAX_VALUE, TimeUnit.MILLISECONDS);
        a0VarW.close();
    }
}
