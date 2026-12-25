package Vc;

import Hc.A;
import Hc.B;
import Hc.D;
import Hc.H;
import Hc.I;
import Hc.InterfaceC0921e;
import Hc.InterfaceC0922f;
import Hc.r;
import Hc.z;
import Na.AbstractC1199u;
import Wc.C1576k;
import Wc.InterfaceC1574i;
import Wc.InterfaceC1575j;
import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements H, Vc.g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B f18042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final I f18043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Random f18044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f18045d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Vc.e f18046e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f18047f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f18048g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private InterfaceC0921e f18049h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Lc.a f18050i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Vc.g f18051j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Vc.h f18052k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Lc.d f18053l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f18054m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private AbstractC0260d f18055n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final ArrayDeque f18056o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final ArrayDeque f18057p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f18058q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f18059r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f18060s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f18061t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f18062u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f18063v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f18064w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f18065x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f18066y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final b f18041z = new b(null);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final List f18040A = AbstractC1199u.e(A.HTTP_1_1);

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f18067a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C1576k f18068b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f18069c;

        public a(int i10, C1576k c1576k, long j10) {
            this.f18067a = i10;
            this.f18068b = c1576k;
            this.f18069c = j10;
        }

        public final long a() {
            return this.f18069c;
        }

        public final int b() {
            return this.f18067a;
        }

        public final C1576k c() {
            return this.f18068b;
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f18070a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C1576k f18071b;

        public c(int i10, C1576k c1576k) {
            n.g(c1576k, "data");
            this.f18070a = i10;
            this.f18071b = c1576k;
        }

        public final C1576k a() {
            return this.f18071b;
        }

        public final int b() {
            return this.f18070a;
        }
    }

    /* JADX INFO: renamed from: Vc.d$d, reason: collision with other inner class name */
    public static abstract class AbstractC0260d implements Closeable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final boolean f18072q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final InterfaceC1575j f18073r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final InterfaceC1574i f18074s;

        public AbstractC0260d(boolean z10, InterfaceC1575j interfaceC1575j, InterfaceC1574i interfaceC1574i) {
            n.g(interfaceC1575j, "source");
            n.g(interfaceC1574i, "sink");
            this.f18072q = z10;
            this.f18073r = interfaceC1575j;
            this.f18074s = interfaceC1574i;
        }

        public final boolean a() {
            return this.f18072q;
        }

        public final InterfaceC1574i b() {
            return this.f18074s;
        }

        public final InterfaceC1575j e() {
            return this.f18073r;
        }
    }

    private final class e extends Lc.a {
        public e() {
            super(d.this.f18054m + " writer", false, 2, null);
        }

        @Override // Lc.a
        public long f() {
            try {
                return d.this.w() ? 0L : -1L;
            } catch (IOException e10) {
                d.this.p(e10, null);
                return -1L;
            }
        }
    }

    public static final class f implements InterfaceC0922f {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ B f18077r;

        f(B b10) {
            this.f18077r = b10;
        }

        @Override // Hc.InterfaceC0922f
        public void e(InterfaceC0921e interfaceC0921e, IOException iOException) {
            n.g(interfaceC0921e, "call");
            n.g(iOException, "e");
            d.this.p(iOException, null);
        }

        @Override // Hc.InterfaceC0922f
        public void m(InterfaceC0921e interfaceC0921e, D d10) throws Throwable {
            n.g(interfaceC0921e, "call");
            n.g(d10, "response");
            Mc.c cVarB = d10.B();
            try {
                d.this.m(d10, cVarB);
                n.d(cVarB);
                AbstractC0260d abstractC0260dN = cVarB.n();
                Vc.e eVarA = Vc.e.f18081g.a(d10.S());
                d.this.f18046e = eVarA;
                if (!d.this.s(eVarA)) {
                    d dVar = d.this;
                    synchronized (dVar) {
                        dVar.f18057p.clear();
                        dVar.f(1010, "unexpected Sec-WebSocket-Extensions in response header");
                    }
                }
                try {
                    d.this.r(Ic.e.f7749i + " WebSocket " + this.f18077r.n().o(), abstractC0260dN);
                    d.this.q().f(d.this, d10);
                    d.this.t();
                } catch (Exception e10) {
                    d.this.p(e10, null);
                }
            } catch (IOException e11) {
                d.this.p(e11, d10);
                Ic.e.m(d10);
                if (cVarB != null) {
                    cVarB.v();
                }
            }
        }
    }

    public static final class g extends Lc.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ d f18078e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f18079f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, d dVar, long j10) {
            super(str, false, 2, null);
            this.f18078e = dVar;
            this.f18079f = j10;
        }

        @Override // Lc.a
        public long f() {
            this.f18078e.x();
            return this.f18079f;
        }
    }

    public static final class h extends Lc.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ d f18080e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, boolean z10, d dVar) {
            super(str, z10);
            this.f18080e = dVar;
        }

        @Override // Lc.a
        public long f() {
            this.f18080e.l();
            return -1L;
        }
    }

    public d(Lc.e eVar, B b10, I i10, Random random, long j10, Vc.e eVar2, long j11) {
        n.g(eVar, "taskRunner");
        n.g(b10, "originalRequest");
        n.g(i10, "listener");
        n.g(random, "random");
        this.f18042a = b10;
        this.f18043b = i10;
        this.f18044c = random;
        this.f18045d = j10;
        this.f18046e = eVar2;
        this.f18047f = j11;
        this.f18053l = eVar.i();
        this.f18056o = new ArrayDeque();
        this.f18057p = new ArrayDeque();
        this.f18060s = -1;
        if (!n.c("GET", b10.j())) {
            throw new IllegalArgumentException(("Request must be GET: " + b10.j()).toString());
        }
        C1576k.a aVar = C1576k.f18363t;
        byte[] bArr = new byte[16];
        random.nextBytes(bArr);
        Ma.D d10 = Ma.D.f10906a;
        this.f18048g = C1576k.a.j(aVar, bArr, 0, 0, 3, null).f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean s(Vc.e eVar) {
        if (!eVar.f18087f && eVar.f18083b == null) {
            return eVar.f18085d == null || new p111hb.f(8, 15).e(eVar.f18085d.intValue());
        }
        return false;
    }

    private final void u() {
        if (!Ic.e.f7748h || Thread.holdsLock(this)) {
            Lc.a aVar = this.f18050i;
            if (aVar != null) {
                Lc.d.j(this.f18053l, aVar, 0L, 2, null);
                return;
            }
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
    }

    private final synchronized boolean v(C1576k c1576k, int i10) {
        if (!this.f18062u && !this.f18059r) {
            if (this.f18058q + ((long) c1576k.J()) > 16777216) {
                f(1001, null);
                return false;
            }
            this.f18058q += (long) c1576k.J();
            this.f18057p.add(new c(i10, c1576k));
            u();
            return true;
        }
        return false;
    }

    @Override // Vc.g.a
    public void a(String str) {
        n.g(str, "text");
        this.f18043b.e(this, str);
    }

    @Override // Vc.g.a
    public synchronized void b(C1576k c1576k) {
        try {
            n.g(c1576k, "payload");
            if (!this.f18062u && (!this.f18059r || !this.f18057p.isEmpty())) {
                this.f18056o.add(c1576k);
                u();
                this.f18064w++;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // Vc.g.a
    public synchronized void c(C1576k c1576k) {
        n.g(c1576k, "payload");
        this.f18065x++;
        this.f18066y = false;
    }

    @Override // Hc.H
    public boolean d(C1576k c1576k) {
        n.g(c1576k, "bytes");
        return v(c1576k, 2);
    }

    @Override // Vc.g.a
    public void e(C1576k c1576k) {
        n.g(c1576k, "bytes");
        this.f18043b.d(this, c1576k);
    }

    @Override // Hc.H
    public boolean f(int i10, String str) {
        return n(i10, str, 60000L);
    }

    @Override // Vc.g.a
    public void g(int i10, String str) {
        AbstractC0260d abstractC0260d;
        Vc.g gVar;
        Vc.h hVar;
        n.g(str, "reason");
        if (i10 == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        synchronized (this) {
            try {
                if (this.f18060s != -1) {
                    throw new IllegalStateException("already closed");
                }
                this.f18060s = i10;
                this.f18061t = str;
                abstractC0260d = null;
                if (this.f18059r && this.f18057p.isEmpty()) {
                    AbstractC0260d abstractC0260d2 = this.f18055n;
                    this.f18055n = null;
                    gVar = this.f18051j;
                    this.f18051j = null;
                    hVar = this.f18052k;
                    this.f18052k = null;
                    this.f18053l.n();
                    abstractC0260d = abstractC0260d2;
                } else {
                    gVar = null;
                    hVar = null;
                }
                Ma.D d10 = Ma.D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            this.f18043b.b(this, i10, str);
            if (abstractC0260d != null) {
                this.f18043b.a(this, i10, str);
            }
        } finally {
            if (abstractC0260d != null) {
                Ic.e.m(abstractC0260d);
            }
            if (gVar != null) {
                Ic.e.m(gVar);
            }
            if (hVar != null) {
                Ic.e.m(hVar);
            }
        }
    }

    public void l() {
        InterfaceC0921e interfaceC0921e = this.f18049h;
        n.d(interfaceC0921e);
        interfaceC0921e.cancel();
    }

    public final void m(D d10, Mc.c cVar) throws ProtocolException {
        n.g(d10, "response");
        if (d10.z() != 101) {
            throw new ProtocolException("Expected HTTP 101 response but was '" + d10.z() + ' ' + d10.W() + '\'');
        }
        String strP = D.P(d10, "Connection", null, 2, null);
        if (!q.y("Upgrade", strP, true)) {
            throw new ProtocolException("Expected 'Connection' header value 'Upgrade' but was '" + strP + '\'');
        }
        String strP2 = D.P(d10, "Upgrade", null, 2, null);
        if (!q.y("websocket", strP2, true)) {
            throw new ProtocolException("Expected 'Upgrade' header value 'websocket' but was '" + strP2 + '\'');
        }
        String strP3 = D.P(d10, "Sec-WebSocket-Accept", null, 2, null);
        String strF = C1576k.f18363t.g(this.f18048g + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").H().f();
        if (n.c(strF, strP3)) {
            if (cVar == null) {
                throw new ProtocolException("Web Socket exchange missing: bad interceptor?");
            }
            return;
        }
        throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + strF + "' but was '" + strP3 + '\'');
    }

    public final synchronized boolean n(int i10, String str, long j10) {
        C1576k c1576kG;
        try {
            Vc.f.f18088a.c(i10);
            if (str != null) {
                c1576kG = C1576k.f18363t.g(str);
                if (c1576kG.J() > 123) {
                    throw new IllegalArgumentException(("reason.size() > 123: " + str).toString());
                }
            } else {
                c1576kG = null;
            }
            if (!this.f18062u && !this.f18059r) {
                this.f18059r = true;
                this.f18057p.add(new a(i10, c1576kG, j10));
                u();
                return true;
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void o(z zVar) {
        n.g(zVar, "client");
        if (this.f18042a.f("Sec-WebSocket-Extensions") != null) {
            p(new ProtocolException("Request header not permitted: 'Sec-WebSocket-Extensions'"), null);
            return;
        }
        z zVarC = zVar.E().h(r.f7104b).O(f18040A).c();
        B b10 = this.f18042a.k().e("Upgrade", "websocket").e("Connection", "Upgrade").e("Sec-WebSocket-Key", this.f18048g).e("Sec-WebSocket-Version", "13").e("Sec-WebSocket-Extensions", "permessage-deflate").b();
        Mc.e eVar = new Mc.e(zVarC, b10, true);
        this.f18049h = eVar;
        n.d(eVar);
        eVar.P(new f(b10));
    }

    public final void p(Exception exc, D d10) {
        n.g(exc, "e");
        synchronized (this) {
            if (this.f18062u) {
                return;
            }
            this.f18062u = true;
            AbstractC0260d abstractC0260d = this.f18055n;
            this.f18055n = null;
            Vc.g gVar = this.f18051j;
            this.f18051j = null;
            Vc.h hVar = this.f18052k;
            this.f18052k = null;
            this.f18053l.n();
            Ma.D d11 = Ma.D.f10906a;
            try {
                this.f18043b.c(this, exc, d10);
            } finally {
                if (abstractC0260d != null) {
                    Ic.e.m(abstractC0260d);
                }
                if (gVar != null) {
                    Ic.e.m(gVar);
                }
                if (hVar != null) {
                    Ic.e.m(hVar);
                }
            }
        }
    }

    public final I q() {
        return this.f18043b;
    }

    public final void r(String str, AbstractC0260d abstractC0260d) throws Throwable {
        Throwable th;
        n.g(str, "name");
        n.g(abstractC0260d, "streams");
        Vc.e eVar = this.f18046e;
        n.d(eVar);
        synchronized (this) {
            try {
                this.f18054m = str;
                this.f18055n = abstractC0260d;
                this.f18052k = new Vc.h(abstractC0260d.a(), abstractC0260d.b(), this.f18044c, eVar.f18082a, eVar.a(abstractC0260d.a()), this.f18047f);
                this.f18050i = new e();
                long j10 = this.f18045d;
                if (j10 != 0) {
                    try {
                        long nanos = TimeUnit.MILLISECONDS.toNanos(j10);
                        this.f18053l.i(new g(str + " ping", this, nanos), nanos);
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
                if (!this.f18057p.isEmpty()) {
                    u();
                }
                Ma.D d10 = Ma.D.f10906a;
                this.f18051j = new Vc.g(abstractC0260d.a(), abstractC0260d.e(), this, eVar.f18082a, eVar.a(!abstractC0260d.a()));
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    @Override // Hc.H
    public boolean send(String str) {
        n.g(str, "text");
        return v(C1576k.f18363t.g(str), 1);
    }

    public final void t() {
        while (this.f18060s == -1) {
            Vc.g gVar = this.f18051j;
            n.d(gVar);
            gVar.a();
        }
    }

    public final boolean w() {
        String str;
        Vc.g gVar;
        Vc.h hVar;
        int i10;
        AbstractC0260d abstractC0260d;
        synchronized (this) {
            try {
                if (this.f18062u) {
                    return false;
                }
                Vc.h hVar2 = this.f18052k;
                Object objPoll = this.f18056o.poll();
                Object obj = null;
                if (objPoll == null) {
                    Object objPoll2 = this.f18057p.poll();
                    if (objPoll2 instanceof a) {
                        i10 = this.f18060s;
                        str = this.f18061t;
                        if (i10 != -1) {
                            abstractC0260d = this.f18055n;
                            this.f18055n = null;
                            gVar = this.f18051j;
                            this.f18051j = null;
                            hVar = this.f18052k;
                            this.f18052k = null;
                            this.f18053l.n();
                        } else {
                            long jA = ((a) objPoll2).a();
                            this.f18053l.i(new h(this.f18054m + " cancel", true, this), TimeUnit.MILLISECONDS.toNanos(jA));
                            abstractC0260d = null;
                            gVar = null;
                            hVar = null;
                        }
                    } else {
                        if (objPoll2 == null) {
                            return false;
                        }
                        str = null;
                        gVar = null;
                        hVar = null;
                        i10 = -1;
                        abstractC0260d = null;
                    }
                    obj = objPoll2;
                } else {
                    str = null;
                    gVar = null;
                    hVar = null;
                    i10 = -1;
                    abstractC0260d = null;
                }
                Ma.D d10 = Ma.D.f10906a;
                try {
                    if (objPoll != null) {
                        n.d(hVar2);
                        hVar2.m((C1576k) objPoll);
                    } else if (obj instanceof c) {
                        c cVar = (c) obj;
                        n.d(hVar2);
                        hVar2.e(cVar.b(), cVar.a());
                        synchronized (this) {
                            this.f18058q -= (long) cVar.a().J();
                        }
                    } else {
                        if (!(obj instanceof a)) {
                            throw new AssertionError();
                        }
                        a aVar = (a) obj;
                        n.d(hVar2);
                        hVar2.a(aVar.b(), aVar.c());
                        if (abstractC0260d != null) {
                            I i11 = this.f18043b;
                            n.d(str);
                            i11.a(this, i10, str);
                        }
                    }
                    if (abstractC0260d != null) {
                        Ic.e.m(abstractC0260d);
                    }
                    if (gVar != null) {
                        Ic.e.m(gVar);
                    }
                    if (hVar != null) {
                        Ic.e.m(hVar);
                    }
                    return true;
                } catch (Throwable th) {
                    if (abstractC0260d != null) {
                        Ic.e.m(abstractC0260d);
                    }
                    if (gVar != null) {
                        Ic.e.m(gVar);
                    }
                    if (hVar != null) {
                        Ic.e.m(hVar);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void x() {
        synchronized (this) {
            try {
                if (this.f18062u) {
                    return;
                }
                Vc.h hVar = this.f18052k;
                if (hVar == null) {
                    return;
                }
                int i10 = this.f18066y ? this.f18063v : -1;
                this.f18063v++;
                this.f18066y = true;
                Ma.D d10 = Ma.D.f10906a;
                if (i10 == -1) {
                    try {
                        hVar.j(C1576k.f18364u);
                        return;
                    } catch (IOException e10) {
                        p(e10, null);
                        return;
                    }
                }
                p(new SocketTimeoutException("sent ping but didn't receive pong within " + this.f18045d + "ms (after " + (i10 - 1) + " successful ping/pongs)"), null);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
