package Pc;

import Ma.D;
import Wc.C1573h;
import Wc.C1576k;
import Wc.InterfaceC1574i;
import Wc.InterfaceC1575j;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.B;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements Closeable {

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public static final b f12974S = new b(null);

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private static final m f12975T;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final Lc.d f12976A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final Pc.l f12977B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private long f12978C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private long f12979D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private long f12980E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private long f12981F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private long f12982G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private long f12983H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final m f12984I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private m f12985J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private long f12986K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private long f12987L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private long f12988M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private long f12989N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private final Socket f12990O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private final Pc.j f12991P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private final d f12992Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private final Set f12993R;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f12994q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final c f12995r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Map f12996s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final String f12997t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f12998u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f12999v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f13000w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Lc.e f13001x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Lc.d f13002y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Lc.d f13003z;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f13004a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Lc.e f13005b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Socket f13006c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f13007d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public InterfaceC1575j f13008e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public InterfaceC1574i f13009f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private c f13010g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Pc.l f13011h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f13012i;

        public a(boolean z10, Lc.e eVar) {
            p026bb.n.g(eVar, "taskRunner");
            this.f13004a = z10;
            this.f13005b = eVar;
            this.f13010g = c.f13014b;
            this.f13011h = Pc.l.f13116b;
        }

        public final f a() {
            return new f(this);
        }

        public final boolean b() {
            return this.f13004a;
        }

        public final String c() {
            String str = this.f13007d;
            if (str != null) {
                return str;
            }
            p026bb.n.t("connectionName");
            return null;
        }

        public final c d() {
            return this.f13010g;
        }

        public final int e() {
            return this.f13012i;
        }

        public final Pc.l f() {
            return this.f13011h;
        }

        public final InterfaceC1574i g() {
            InterfaceC1574i interfaceC1574i = this.f13009f;
            if (interfaceC1574i != null) {
                return interfaceC1574i;
            }
            p026bb.n.t("sink");
            return null;
        }

        public final Socket h() {
            Socket socket = this.f13006c;
            if (socket != null) {
                return socket;
            }
            p026bb.n.t("socket");
            return null;
        }

        public final InterfaceC1575j i() {
            InterfaceC1575j interfaceC1575j = this.f13008e;
            if (interfaceC1575j != null) {
                return interfaceC1575j;
            }
            p026bb.n.t("source");
            return null;
        }

        public final Lc.e j() {
            return this.f13005b;
        }

        public final a k(c cVar) {
            p026bb.n.g(cVar, "listener");
            this.f13010g = cVar;
            return this;
        }

        public final a l(int i10) {
            this.f13012i = i10;
            return this;
        }

        public final void m(String str) {
            p026bb.n.g(str, "<set-?>");
            this.f13007d = str;
        }

        public final void n(InterfaceC1574i interfaceC1574i) {
            p026bb.n.g(interfaceC1574i, "<set-?>");
            this.f13009f = interfaceC1574i;
        }

        public final void o(Socket socket) {
            p026bb.n.g(socket, "<set-?>");
            this.f13006c = socket;
        }

        public final void p(InterfaceC1575j interfaceC1575j) {
            p026bb.n.g(interfaceC1575j, "<set-?>");
            this.f13008e = interfaceC1575j;
        }

        public final a q(Socket socket, String str, InterfaceC1575j interfaceC1575j, InterfaceC1574i interfaceC1574i) {
            String str2;
            p026bb.n.g(socket, "socket");
            p026bb.n.g(str, "peerName");
            p026bb.n.g(interfaceC1575j, "source");
            p026bb.n.g(interfaceC1574i, "sink");
            o(socket);
            if (this.f13004a) {
                str2 = Ic.e.f7749i + ' ' + str;
            } else {
                str2 = "MockWebServer " + str;
            }
            m(str2);
            p(interfaceC1575j);
            n(interfaceC1574i);
            return this;
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final m a() {
            return f.f12975T;
        }

        private b() {
        }
    }

    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f13013a = new b(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f13014b = new a();

        public static final class a extends c {
            a() {
            }

            @Override // Pc.f.c
            public void b(Pc.i iVar) {
                p026bb.n.g(iVar, "stream");
                iVar.d(Pc.b.REFUSED_STREAM, null);
            }
        }

        public static final class b {
            public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private b() {
            }
        }

        public void a(f fVar, m mVar) {
            p026bb.n.g(fVar, "connection");
            p026bb.n.g(mVar, "settings");
        }

        public abstract void b(Pc.i iVar);
    }

    public static final class e extends Lc.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ f f13027e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f13028f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ C1573h f13029g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f13030h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ boolean f13031i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, boolean z10, f fVar, int i10, C1573h c1573h, int i11, boolean z11) {
            super(str, z10);
            this.f13027e = fVar;
            this.f13028f = i10;
            this.f13029g = c1573h;
            this.f13030h = i11;
            this.f13031i = z11;
        }

        @Override // Lc.a
        public long f() {
            try {
                boolean zA = this.f13027e.f12977B.a(this.f13028f, this.f13029g, this.f13030h, this.f13031i);
                if (zA) {
                    this.f13027e.Q0().E(this.f13028f, Pc.b.CANCEL);
                }
                if (!zA && !this.f13031i) {
                    return -1L;
                }
                synchronized (this.f13027e) {
                    this.f13027e.f12993R.remove(Integer.valueOf(this.f13028f));
                }
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }

    /* JADX INFO: renamed from: Pc.f$f, reason: collision with other inner class name */
    public static final class C0190f extends Lc.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ f f13032e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f13033f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ List f13034g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f13035h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0190f(String str, boolean z10, f fVar, int i10, List list, boolean z11) {
            super(str, z10);
            this.f13032e = fVar;
            this.f13033f = i10;
            this.f13034g = list;
            this.f13035h = z11;
        }

        @Override // Lc.a
        public long f() {
            boolean zD = this.f13032e.f12977B.d(this.f13033f, this.f13034g, this.f13035h);
            if (zD) {
                try {
                    this.f13032e.Q0().E(this.f13033f, Pc.b.CANCEL);
                } catch (IOException unused) {
                    return -1L;
                }
            }
            if (!zD && !this.f13035h) {
                return -1L;
            }
            synchronized (this.f13032e) {
                this.f13032e.f12993R.remove(Integer.valueOf(this.f13033f));
            }
            return -1L;
        }
    }

    public static final class g extends Lc.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ f f13036e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f13037f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ List f13038g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, boolean z10, f fVar, int i10, List list) {
            super(str, z10);
            this.f13036e = fVar;
            this.f13037f = i10;
            this.f13038g = list;
        }

        @Override // Lc.a
        public long f() {
            if (!this.f13036e.f12977B.c(this.f13037f, this.f13038g)) {
                return -1L;
            }
            try {
                this.f13036e.Q0().E(this.f13037f, Pc.b.CANCEL);
                synchronized (this.f13036e) {
                    this.f13036e.f12993R.remove(Integer.valueOf(this.f13037f));
                }
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }

    public static final class h extends Lc.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ f f13039e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f13040f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Pc.b f13041g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, boolean z10, f fVar, int i10, Pc.b bVar) {
            super(str, z10);
            this.f13039e = fVar;
            this.f13040f = i10;
            this.f13041g = bVar;
        }

        @Override // Lc.a
        public long f() {
            this.f13039e.f12977B.b(this.f13040f, this.f13041g);
            synchronized (this.f13039e) {
                this.f13039e.f12993R.remove(Integer.valueOf(this.f13040f));
                D d10 = D.f10906a;
            }
            return -1L;
        }
    }

    public static final class i extends Lc.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ f f13042e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, boolean z10, f fVar) {
            super(str, z10);
            this.f13042e = fVar;
        }

        @Override // Lc.a
        public long f() {
            this.f13042e.m1(false, 2, 0);
            return -1L;
        }
    }

    public static final class j extends Lc.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ f f13043e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f13044f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str, f fVar, long j10) {
            super(str, false, 2, null);
            this.f13043e = fVar;
            this.f13044f = j10;
        }

        @Override // Lc.a
        public long f() {
            boolean z10;
            synchronized (this.f13043e) {
                if (this.f13043e.f12979D < this.f13043e.f12978C) {
                    z10 = true;
                } else {
                    this.f13043e.f12978C++;
                    z10 = false;
                }
            }
            if (z10) {
                this.f13043e.a0(null);
                return -1L;
            }
            this.f13043e.m1(false, 1, 0);
            return this.f13044f;
        }
    }

    public static final class k extends Lc.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ f f13045e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f13046f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Pc.b f13047g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, boolean z10, f fVar, int i10, Pc.b bVar) {
            super(str, z10);
            this.f13045e = fVar;
            this.f13046f = i10;
            this.f13047g = bVar;
        }

        @Override // Lc.a
        public long f() {
            try {
                this.f13045e.n1(this.f13046f, this.f13047g);
                return -1L;
            } catch (IOException e10) {
                this.f13045e.a0(e10);
                return -1L;
            }
        }
    }

    public static final class l extends Lc.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ f f13048e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f13049f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ long f13050g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(String str, boolean z10, f fVar, int i10, long j10) {
            super(str, z10);
            this.f13048e = fVar;
            this.f13049f = i10;
            this.f13050g = j10;
        }

        @Override // Lc.a
        public long f() {
            try {
                this.f13048e.Q0().M(this.f13049f, this.f13050g);
                return -1L;
            } catch (IOException e10) {
                this.f13048e.a0(e10);
                return -1L;
            }
        }
    }

    static {
        m mVar = new m();
        mVar.h(7, 65535);
        mVar.h(5, 16384);
        f12975T = mVar;
    }

    public f(a aVar) {
        p026bb.n.g(aVar, "builder");
        boolean zB = aVar.b();
        this.f12994q = zB;
        this.f12995r = aVar.d();
        this.f12996s = new LinkedHashMap();
        String strC = aVar.c();
        this.f12997t = strC;
        this.f12999v = aVar.b() ? 3 : 2;
        Lc.e eVarJ = aVar.j();
        this.f13001x = eVarJ;
        Lc.d dVarI = eVarJ.i();
        this.f13002y = dVarI;
        this.f13003z = eVarJ.i();
        this.f12976A = eVarJ.i();
        this.f12977B = aVar.f();
        m mVar = new m();
        if (aVar.b()) {
            mVar.h(7, 16777216);
        }
        this.f12984I = mVar;
        m mVar2 = f12975T;
        this.f12985J = mVar2;
        this.f12989N = mVar2.c();
        this.f12990O = aVar.h();
        this.f12991P = new Pc.j(aVar.g(), zB);
        this.f12992Q = new d(this, new Pc.h(aVar.i(), zB));
        this.f12993R = new LinkedHashSet();
        if (aVar.e() != 0) {
            long nanos = TimeUnit.MILLISECONDS.toNanos(aVar.e());
            dVarI.i(new j(strC + " ping", this, nanos), nanos);
        }
    }

    private final Pc.i V0(int i10, List list, boolean z10) throws Throwable {
        Throwable th;
        boolean z11 = !z10;
        synchronized (this.f12991P) {
            try {
                try {
                    synchronized (this) {
                        try {
                            if (this.f12999v > 1073741823) {
                                try {
                                    g1(Pc.b.REFUSED_STREAM);
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            }
                            try {
                                if (this.f13000w) {
                                    throw new Pc.a();
                                }
                                int i11 = this.f12999v;
                                this.f12999v = i11 + 2;
                                Pc.i iVar = new Pc.i(i11, this, z11, false, null);
                                boolean z12 = !z10 || this.f12988M >= this.f12989N || iVar.r() >= iVar.q();
                                if (iVar.u()) {
                                    this.f12996s.put(Integer.valueOf(i11), iVar);
                                }
                                D d10 = D.f10906a;
                                if (i10 == 0) {
                                    this.f12991P.s(z11, i11, list);
                                } else {
                                    if (this.f12994q) {
                                        throw new IllegalArgumentException("client streams shouldn't have associated stream IDs");
                                    }
                                    this.f12991P.B(i10, i11, list);
                                }
                                if (z12) {
                                    this.f12991P.flush();
                                }
                                return iVar;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                        }
                        th = th;
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a0(IOException iOException) {
        Pc.b bVar = Pc.b.PROTOCOL_ERROR;
        Y(bVar, bVar, iOException);
    }

    public static /* synthetic */ void i1(f fVar, boolean z10, Lc.e eVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            eVar = Lc.e.f9245i;
        }
        fVar.h1(z10, eVar);
    }

    public final m B0() {
        return this.f12985J;
    }

    public final synchronized Pc.i G0(int i10) {
        return (Pc.i) this.f12996s.get(Integer.valueOf(i10));
    }

    public final Map M0() {
        return this.f12996s;
    }

    public final long N0() {
        return this.f12989N;
    }

    public final Pc.j Q0() {
        return this.f12991P;
    }

    public final synchronized boolean R0(long j10) {
        if (this.f13000w) {
            return false;
        }
        return this.f12981F >= this.f12980E || j10 < this.f12983H;
    }

    public final Pc.i W0(List list, boolean z10) {
        p026bb.n.g(list, "requestHeaders");
        return V0(0, list, z10);
    }

    public final void X0(int i10, InterfaceC1575j interfaceC1575j, int i11, boolean z10) {
        p026bb.n.g(interfaceC1575j, "source");
        C1573h c1573h = new C1573h();
        long j10 = i11;
        interfaceC1575j.g0(j10);
        interfaceC1575j.x(c1573h, j10);
        this.f13003z.i(new e(this.f12997t + '[' + i10 + "] onData", true, this, i10, c1573h, i11, z10), 0L);
    }

    public final void Y(Pc.b bVar, Pc.b bVar2, IOException iOException) {
        int i10;
        Object[] array;
        p026bb.n.g(bVar, "connectionCode");
        p026bb.n.g(bVar2, "streamCode");
        if (Ic.e.f7748h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        try {
            g1(bVar);
        } catch (IOException unused) {
        }
        synchronized (this) {
            try {
                if (this.f12996s.isEmpty()) {
                    array = null;
                } else {
                    array = this.f12996s.values().toArray(new Pc.i[0]);
                    this.f12996s.clear();
                }
                D d10 = D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
        Pc.i[] iVarArr = (Pc.i[]) array;
        if (iVarArr != null) {
            for (Pc.i iVar : iVarArr) {
                try {
                    iVar.d(bVar2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.f12991P.close();
        } catch (IOException unused3) {
        }
        try {
            this.f12990O.close();
        } catch (IOException unused4) {
        }
        this.f13002y.n();
        this.f13003z.n();
        this.f12976A.n();
    }

    public final void Y0(int i10, List list, boolean z10) {
        p026bb.n.g(list, "requestHeaders");
        this.f13003z.i(new C0190f(this.f12997t + '[' + i10 + "] onHeaders", true, this, i10, list, z10), 0L);
    }

    public final void Z0(int i10, List list) throws Throwable {
        Throwable th;
        p026bb.n.g(list, "requestHeaders");
        synchronized (this) {
            try {
                if (!this.f12993R.contains(Integer.valueOf(i10))) {
                    this.f12993R.add(Integer.valueOf(i10));
                    this.f13003z.i(new g(this.f12997t + '[' + i10 + "] onRequest", true, this, i10, list), 0L);
                    return;
                }
                try {
                    o1(i10, Pc.b.PROTOCOL_ERROR);
                    return;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
            throw th;
        }
    }

    public final void a1(int i10, Pc.b bVar) {
        p026bb.n.g(bVar, "errorCode");
        this.f13003z.i(new h(this.f12997t + '[' + i10 + "] onReset", true, this, i10, bVar), 0L);
    }

    public final boolean b0() {
        return this.f12994q;
    }

    public final boolean b1(int i10) {
        return i10 != 0 && (i10 & 1) == 0;
    }

    public final synchronized Pc.i c1(int i10) {
        Pc.i iVar;
        iVar = (Pc.i) this.f12996s.remove(Integer.valueOf(i10));
        p026bb.n.e(this, "null cannot be cast to non-null type java.lang.Object");
        notifyAll();
        return iVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Y(Pc.b.NO_ERROR, Pc.b.CANCEL, null);
    }

    public final void d1() {
        synchronized (this) {
            long j10 = this.f12981F;
            long j11 = this.f12980E;
            if (j10 < j11) {
                return;
            }
            this.f12980E = j11 + 1;
            this.f12983H = System.nanoTime() + ((long) 1000000000);
            D d10 = D.f10906a;
            this.f13002y.i(new i(this.f12997t + " ping", true, this), 0L);
        }
    }

    public final void e1(int i10) {
        this.f12998u = i10;
    }

    public final void f1(m mVar) {
        p026bb.n.g(mVar, "<set-?>");
        this.f12985J = mVar;
    }

    public final void flush() {
        this.f12991P.flush();
    }

    public final void g1(Pc.b bVar) {
        p026bb.n.g(bVar, "statusCode");
        synchronized (this.f12991P) {
            B b10 = new B();
            synchronized (this) {
                if (this.f13000w) {
                    return;
                }
                this.f13000w = true;
                int i10 = this.f12998u;
                b10.f27315q = i10;
                D d10 = D.f10906a;
                this.f12991P.o(i10, bVar, Ic.e.f7741a);
            }
        }
    }

    public final void h1(boolean z10, Lc.e eVar) {
        p026bb.n.g(eVar, "taskRunner");
        if (z10) {
            this.f12991P.b();
            this.f12991P.J(this.f12984I);
            int iC = this.f12984I.c();
            if (iC != 65535) {
                this.f12991P.M(0, iC - 65535);
            }
        }
        eVar.i().i(new Lc.c(this.f12997t, true, this.f12992Q), 0L);
    }

    public final synchronized void j1(long j10) {
        long j11 = this.f12986K + j10;
        this.f12986K = j11;
        long j12 = j11 - this.f12987L;
        if (j12 >= this.f12984I.c() / 2) {
            p1(0, j12);
            this.f12987L += j12;
        }
    }

    public final void k1(int i10, boolean z10, C1573h c1573h, long j10) {
        long j11;
        long j12;
        int iMin;
        long j13;
        if (j10 == 0) {
            this.f12991P.e(z10, i10, c1573h, 0);
            return;
        }
        while (j10 > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        try {
                            j11 = this.f12988M;
                            j12 = this.f12989N;
                            if (j11 >= j12) {
                                if (!this.f12996s.containsKey(Integer.valueOf(i10))) {
                                    throw new IOException("stream closed");
                                }
                                p026bb.n.e(this, "null cannot be cast to non-null type java.lang.Object");
                                wait();
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    throw th;
                }
                iMin = Math.min((int) Math.min(j10, j12 - j11), this.f12991P.u());
                j13 = iMin;
                this.f12988M += j13;
                D d10 = D.f10906a;
            }
            j10 -= j13;
            this.f12991P.e(z10 && j10 == 0, i10, c1573h, iMin);
        }
    }

    public final void l1(int i10, boolean z10, List list) {
        p026bb.n.g(list, "alternating");
        this.f12991P.s(z10, i10, list);
    }

    public final void m1(boolean z10, int i10, int i11) {
        try {
            this.f12991P.z(z10, i10, i11);
        } catch (IOException e10) {
            a0(e10);
        }
    }

    public final void n1(int i10, Pc.b bVar) {
        p026bb.n.g(bVar, "statusCode");
        this.f12991P.E(i10, bVar);
    }

    public final String o0() {
        return this.f12997t;
    }

    public final void o1(int i10, Pc.b bVar) {
        p026bb.n.g(bVar, "errorCode");
        this.f13002y.i(new k(this.f12997t + '[' + i10 + "] writeSynReset", true, this, i10, bVar), 0L);
    }

    public final int p0() {
        return this.f12998u;
    }

    public final void p1(int i10, long j10) {
        this.f13002y.i(new l(this.f12997t + '[' + i10 + "] windowUpdate", true, this, i10, j10), 0L);
    }

    public final c r0() {
        return this.f12995r;
    }

    public final int v0() {
        return this.f12999v;
    }

    public final m x0() {
        return this.f12984I;
    }

    public final class d implements Pc.h.c, p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Pc.h f13015q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ f f13016r;

        public static final class a extends Lc.a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ f f13017e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ p026bb.D f13018f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, boolean z10, f fVar, p026bb.D d10) {
                super(str, z10);
                this.f13017e = fVar;
                this.f13018f = d10;
            }

            @Override // Lc.a
            public long f() {
                this.f13017e.r0().a(this.f13017e, (m) this.f13018f.f27317q);
                return -1L;
            }
        }

        public static final class b extends Lc.a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ f f13019e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ Pc.i f13020f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, boolean z10, f fVar, Pc.i iVar) {
                super(str, z10);
                this.f13019e = fVar;
                this.f13020f = iVar;
            }

            @Override // Lc.a
            public long f() {
                try {
                    this.f13019e.r0().b(this.f13020f);
                    return -1L;
                } catch (IOException e10) {
                    Rc.j.f15613a.g().k("Http2Connection.Listener failure for " + this.f13019e.o0(), 4, e10);
                    try {
                        this.f13020f.d(Pc.b.PROTOCOL_ERROR, e10);
                        return -1L;
                    } catch (IOException unused) {
                        return -1L;
                    }
                }
            }
        }

        public static final class c extends Lc.a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ f f13021e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ int f13022f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ int f13023g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str, boolean z10, f fVar, int i10, int i11) {
                super(str, z10);
                this.f13021e = fVar;
                this.f13022f = i10;
                this.f13023g = i11;
            }

            @Override // Lc.a
            public long f() {
                this.f13021e.m1(true, this.f13022f, this.f13023g);
                return -1L;
            }
        }

        /* JADX INFO: renamed from: Pc.f$d$d, reason: collision with other inner class name */
        public static final class C0189d extends Lc.a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ d f13024e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ boolean f13025f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ m f13026g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0189d(String str, boolean z10, d dVar, boolean z11, m mVar) {
                super(str, z10);
                this.f13024e = dVar;
                this.f13025f = z11;
                this.f13026g = mVar;
            }

            @Override // Lc.a
            public long f() {
                this.f13024e.o(this.f13025f, this.f13026g);
                return -1L;
            }
        }

        public d(f fVar, Pc.h hVar) {
            p026bb.n.g(hVar, "reader");
            this.f13016r = fVar;
            this.f13015q = hVar;
        }

        @Override // Pc.h.c
        public void a(int i10, Pc.b bVar) {
            p026bb.n.g(bVar, "errorCode");
            if (this.f13016r.b1(i10)) {
                this.f13016r.a1(i10, bVar);
                return;
            }
            Pc.i iVarC1 = this.f13016r.c1(i10);
            if (iVarC1 != null) {
                iVarC1.y(bVar);
            }
        }

        @Override // Pc.h.c
        public void b(int i10, Pc.b bVar, C1576k c1576k) {
            int i11;
            Object[] array;
            p026bb.n.g(bVar, "errorCode");
            p026bb.n.g(c1576k, "debugData");
            c1576k.J();
            f fVar = this.f13016r;
            synchronized (fVar) {
                array = fVar.M0().values().toArray(new Pc.i[0]);
                fVar.f13000w = true;
                D d10 = D.f10906a;
            }
            for (Pc.i iVar : (Pc.i[]) array) {
                if (iVar.j() > i10 && iVar.t()) {
                    iVar.y(Pc.b.REFUSED_STREAM);
                    this.f13016r.c1(iVar.j());
                }
            }
        }

        @Override // Pc.h.c
        public void d(boolean z10, int i10, int i11, List list) {
            p026bb.n.g(list, "headerBlock");
            if (this.f13016r.b1(i10)) {
                this.f13016r.Y0(i10, list, z10);
                return;
            }
            f fVar = this.f13016r;
            synchronized (fVar) {
                Pc.i iVarG0 = fVar.G0(i10);
                if (iVarG0 != null) {
                    D d10 = D.f10906a;
                    iVarG0.x(Ic.e.Q(list), z10);
                    return;
                }
                if (fVar.f13000w) {
                    return;
                }
                if (i10 <= fVar.p0()) {
                    return;
                }
                if (i10 % 2 == fVar.v0() % 2) {
                    return;
                }
                Pc.i iVar = new Pc.i(i10, fVar, false, z10, Ic.e.Q(list));
                fVar.e1(i10);
                fVar.M0().put(Integer.valueOf(i10), iVar);
                fVar.f13001x.i().i(new b(fVar.o0() + '[' + i10 + "] onStream", true, fVar, iVar), 0L);
            }
        }

        @Override // Pc.h.c
        public void e(int i10, long j10) {
            if (i10 == 0) {
                f fVar = this.f13016r;
                synchronized (fVar) {
                    fVar.f12989N = fVar.N0() + j10;
                    p026bb.n.e(fVar, "null cannot be cast to non-null type java.lang.Object");
                    fVar.notifyAll();
                    D d10 = D.f10906a;
                }
                return;
            }
            Pc.i iVarG0 = this.f13016r.G0(i10);
            if (iVarG0 != null) {
                synchronized (iVarG0) {
                    iVarG0.a(j10);
                    D d11 = D.f10906a;
                }
            }
        }

        @Override // Pc.h.c
        public void f(boolean z10, int i10, InterfaceC1575j interfaceC1575j, int i11) {
            p026bb.n.g(interfaceC1575j, "source");
            if (this.f13016r.b1(i10)) {
                this.f13016r.X0(i10, interfaceC1575j, i11, z10);
                return;
            }
            Pc.i iVarG0 = this.f13016r.G0(i10);
            if (iVarG0 == null) {
                this.f13016r.o1(i10, Pc.b.PROTOCOL_ERROR);
                long j10 = i11;
                this.f13016r.j1(j10);
                interfaceC1575j.skip(j10);
                return;
            }
            iVarG0.w(interfaceC1575j, i11);
            if (z10) {
                iVarG0.x(Ic.e.f7742b, true);
            }
        }

        @Override // Pc.h.c
        public void i(int i10, int i11, List list) throws Throwable {
            p026bb.n.g(list, "requestHeaders");
            this.f13016r.Z0(i11, list);
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() throws Throwable {
            s();
            return D.f10906a;
        }

        @Override // Pc.h.c
        public void l(boolean z10, m mVar) {
            p026bb.n.g(mVar, "settings");
            this.f13016r.f13002y.i(new C0189d(this.f13016r.o0() + " applyAndAckSettings", true, this, z10, mVar), 0L);
        }

        @Override // Pc.h.c
        public void m(boolean z10, int i10, int i11) {
            if (!z10) {
                this.f13016r.f13002y.i(new c(this.f13016r.o0() + " ping", true, this.f13016r, i10, i11), 0L);
                return;
            }
            f fVar = this.f13016r;
            synchronized (fVar) {
                try {
                    if (i10 == 1) {
                        fVar.f12979D++;
                    } else if (i10 != 2) {
                        if (i10 == 3) {
                            fVar.f12982G++;
                            p026bb.n.e(fVar, "null cannot be cast to non-null type java.lang.Object");
                            fVar.notifyAll();
                        }
                        D d10 = D.f10906a;
                    } else {
                        fVar.f12981F++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void o(boolean z10, m mVar) {
            long jC;
            int i10;
            Pc.i[] iVarArr;
            p026bb.n.g(mVar, "settings");
            p026bb.D d10 = new p026bb.D();
            Pc.j jVarQ0 = this.f13016r.Q0();
            f fVar = this.f13016r;
            synchronized (jVarQ0) {
                synchronized (fVar) {
                    try {
                        m mVarB0 = fVar.B0();
                        if (!z10) {
                            m mVar2 = new m();
                            mVar2.g(mVarB0);
                            mVar2.g(mVar);
                            mVar = mVar2;
                        }
                        d10.f27317q = mVar;
                        jC = ((long) mVar.c()) - ((long) mVarB0.c());
                        iVarArr = (jC == 0 || fVar.M0().isEmpty()) ? null : (Pc.i[]) fVar.M0().values().toArray(new Pc.i[0]);
                        fVar.f1((m) d10.f27317q);
                        fVar.f12976A.i(new a(fVar.o0() + " onSettings", true, fVar, d10), 0L);
                        D d11 = D.f10906a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                try {
                    fVar.Q0().a((m) d10.f27317q);
                } catch (IOException e10) {
                    fVar.a0(e10);
                }
                D d12 = D.f10906a;
            }
            if (iVarArr != null) {
                for (Pc.i iVar : iVarArr) {
                    synchronized (iVar) {
                        iVar.a(jC);
                        D d13 = D.f10906a;
                    }
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [Pc.b] */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v5, types: [Pc.h, java.io.Closeable] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public void s() throws Throwable {
            Pc.b bVar;
            Pc.b bVar2 = Pc.b.INTERNAL_ERROR;
            IOException e10 = null;
            try {
                try {
                    this.f13015q.e(this);
                    while (this.f13015q.b(false, this)) {
                    }
                    Pc.b bVar3 = Pc.b.NO_ERROR;
                    try {
                        this.f13016r.Y(bVar3, Pc.b.CANCEL, null);
                        bVar = bVar3;
                    } catch (IOException e11) {
                        e10 = e11;
                        Pc.b bVar4 = Pc.b.PROTOCOL_ERROR;
                        f fVar = this.f13016r;
                        fVar.Y(bVar4, bVar4, e10);
                        bVar = fVar;
                    }
                } catch (Throwable th) {
                    th = th;
                    this.f13016r.Y(bVar, bVar2, e10);
                    Ic.e.m(this.f13015q);
                    throw th;
                }
            } catch (IOException e12) {
                e10 = e12;
            } catch (Throwable th2) {
                th = th2;
                bVar = bVar2;
                this.f13016r.Y(bVar, bVar2, e10);
                Ic.e.m(this.f13015q);
                throw th;
            }
            bVar2 = this.f13015q;
            Ic.e.m(bVar2);
        }

        @Override // Pc.h.c
        public void k() {
        }

        @Override // Pc.h.c
        public void n(int i10, int i11, int i12, boolean z10) {
        }
    }
}
