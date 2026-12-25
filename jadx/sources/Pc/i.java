package Pc;

import Hc.t;
import Ma.D;
import Wc.C1571f;
import Wc.C1573h;
import Wc.InterfaceC1575j;
import Wc.Y;
import Wc.a0;
import Wc.b0;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final a f13072o = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f13073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f13074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f13075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f13076d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f13077e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f13078f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ArrayDeque f13079g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f13080h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final c f13081i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final b f13082j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final d f13083k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final d f13084l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Pc.b f13085m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private IOException f13086n;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public final class b implements Y {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private boolean f13087q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final C1573h f13088r = new C1573h();

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private t f13089s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private boolean f13090t;

        public b(boolean z10) {
            this.f13087q = z10;
        }

        private final void a(boolean z10) throws IOException {
            long jMin;
            boolean z11;
            i iVar = i.this;
            synchronized (iVar) {
                try {
                    iVar.s().v();
                    while (iVar.r() >= iVar.q() && !this.f13087q && !this.f13090t && iVar.h() == null) {
                        try {
                            iVar.D();
                        } catch (Throwable th) {
                            iVar.s().C();
                            throw th;
                        }
                    }
                    iVar.s().C();
                    iVar.c();
                    jMin = Math.min(iVar.q() - iVar.r(), this.f13088r.size());
                    iVar.B(iVar.r() + jMin);
                    z11 = z10 && jMin == this.f13088r.size();
                    D d10 = D.f10906a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            i.this.s().v();
            try {
                i.this.g().k1(i.this.j(), z11, this.f13088r, jMin);
            } finally {
                i.this.s().C();
            }
        }

        @Override // Wc.Y
        public void C(C1573h c1573h, long j10) throws IOException {
            p026bb.n.g(c1573h, "source");
            i iVar = i.this;
            if (!Ic.e.f7748h || !Thread.holdsLock(iVar)) {
                this.f13088r.C(c1573h, j10);
                while (this.f13088r.size() >= 16384) {
                    a(false);
                }
            } else {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + iVar);
            }
        }

        public final boolean b() {
            return this.f13090t;
        }

        @Override // Wc.Y, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            i iVar = i.this;
            if (Ic.e.f7748h && Thread.holdsLock(iVar)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + iVar);
            }
            i iVar2 = i.this;
            synchronized (iVar2) {
                if (this.f13090t) {
                    return;
                }
                boolean z10 = iVar2.h() == null;
                D d10 = D.f10906a;
                if (!i.this.o().f13087q) {
                    boolean z11 = this.f13088r.size() > 0;
                    if (this.f13089s != null) {
                        while (this.f13088r.size() > 0) {
                            a(false);
                        }
                        f fVarG = i.this.g();
                        int iJ = i.this.j();
                        t tVar = this.f13089s;
                        p026bb.n.d(tVar);
                        fVarG.l1(iJ, z10, Ic.e.P(tVar));
                    } else if (z11) {
                        while (this.f13088r.size() > 0) {
                            a(true);
                        }
                    } else if (z10) {
                        i.this.g().k1(i.this.j(), true, null, 0L);
                    }
                }
                synchronized (i.this) {
                    this.f13090t = true;
                    D d11 = D.f10906a;
                }
                i.this.g().flush();
                i.this.b();
            }
        }

        public final boolean e() {
            return this.f13087q;
        }

        @Override // Wc.Y, java.io.Flushable
        public void flush() throws IOException {
            i iVar = i.this;
            if (Ic.e.f7748h && Thread.holdsLock(iVar)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + iVar);
            }
            i iVar2 = i.this;
            synchronized (iVar2) {
                iVar2.c();
                D d10 = D.f10906a;
            }
            while (this.f13088r.size() > 0) {
                a(false);
                i.this.g().flush();
            }
        }

        @Override // Wc.Y
        public b0 g() {
            return i.this.s();
        }
    }

    public final class c implements a0 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final long f13092q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private boolean f13093r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final C1573h f13094s = new C1573h();

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final C1573h f13095t = new C1573h();

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private t f13096u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private boolean f13097v;

        public c(long j10, boolean z10) {
            this.f13092q = j10;
            this.f13093r = z10;
        }

        private final void o(long j10) {
            i iVar = i.this;
            if (!Ic.e.f7748h || !Thread.holdsLock(iVar)) {
                i.this.g().j1(j10);
                return;
            }
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + iVar);
        }

        public final boolean a() {
            return this.f13097v;
        }

        public final boolean b() {
            return this.f13093r;
        }

        @Override // Wc.a0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            long size;
            i iVar = i.this;
            synchronized (iVar) {
                this.f13097v = true;
                size = this.f13095t.size();
                this.f13095t.j();
                p026bb.n.e(iVar, "null cannot be cast to non-null type java.lang.Object");
                iVar.notifyAll();
                D d10 = D.f10906a;
            }
            if (size > 0) {
                o(size);
            }
            i.this.b();
        }

        public final void e(InterfaceC1575j interfaceC1575j, long j10) throws EOFException {
            boolean z10;
            boolean z11;
            p026bb.n.g(interfaceC1575j, "source");
            i iVar = i.this;
            if (Ic.e.f7748h && Thread.holdsLock(iVar)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + iVar);
            }
            long j11 = j10;
            while (j11 > 0) {
                synchronized (i.this) {
                    z10 = this.f13093r;
                    z11 = this.f13095t.size() + j11 > this.f13092q;
                    D d10 = D.f10906a;
                }
                if (z11) {
                    interfaceC1575j.skip(j11);
                    i.this.f(Pc.b.FLOW_CONTROL_ERROR);
                    return;
                }
                if (z10) {
                    interfaceC1575j.skip(j11);
                    return;
                }
                long jX = interfaceC1575j.x(this.f13094s, j11);
                if (jX == -1) {
                    throw new EOFException();
                }
                j11 -= jX;
                i iVar2 = i.this;
                synchronized (iVar2) {
                    try {
                        if (this.f13097v) {
                            this.f13094s.j();
                        } else {
                            boolean z12 = this.f13095t.size() == 0;
                            this.f13095t.K(this.f13094s);
                            if (z12) {
                                p026bb.n.e(iVar2, "null cannot be cast to non-null type java.lang.Object");
                                iVar2.notifyAll();
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            o(j10);
        }

        @Override // Wc.a0
        public b0 g() {
            return i.this.m();
        }

        public final void j(boolean z10) {
            this.f13093r = z10;
        }

        public final void m(t tVar) {
            this.f13096u = tVar;
        }

        @Override // Wc.a0
        public long x(C1573h c1573h, long j10) throws IOException {
            IOException iOExceptionI;
            boolean z10;
            long jX;
            p026bb.n.g(c1573h, "sink");
            long j11 = 0;
            if (j10 < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
            }
            while (true) {
                i iVar = i.this;
                synchronized (iVar) {
                    iVar.m().v();
                    try {
                        if (iVar.h() == null || this.f13093r) {
                            iOExceptionI = null;
                        } else {
                            iOExceptionI = iVar.i();
                            if (iOExceptionI == null) {
                                Pc.b bVarH = iVar.h();
                                p026bb.n.d(bVarH);
                                iOExceptionI = new n(bVarH);
                            }
                        }
                        if (this.f13097v) {
                            throw new IOException("stream closed");
                        }
                        z10 = false;
                        if (this.f13095t.size() > j11) {
                            C1573h c1573h2 = this.f13095t;
                            jX = c1573h2.x(c1573h, Math.min(j10, c1573h2.size()));
                            iVar.A(iVar.l() + jX);
                            long jL = iVar.l() - iVar.k();
                            if (iOExceptionI == null && jL >= iVar.g().x0().c() / 2) {
                                iVar.g().p1(iVar.j(), jL);
                                iVar.z(iVar.l());
                            }
                        } else {
                            if (!this.f13093r && iOExceptionI == null) {
                                iVar.D();
                                z10 = true;
                            }
                            jX = -1;
                        }
                        iVar.m().C();
                        D d10 = D.f10906a;
                    } catch (Throwable th) {
                        iVar.m().C();
                        throw th;
                    }
                    throw th;
                }
                if (!z10) {
                    if (jX != -1) {
                        return jX;
                    }
                    if (iOExceptionI == null) {
                        return -1L;
                    }
                    throw iOExceptionI;
                }
                j11 = 0;
            }
        }
    }

    public final class d extends C1571f {
        public d() {
        }

        @Override // Wc.C1571f
        protected void B() {
            i.this.f(Pc.b.CANCEL);
            i.this.g().d1();
        }

        public final void C() throws IOException {
            if (w()) {
                throw x(null);
            }
        }

        @Override // Wc.C1571f
        protected IOException x(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }
    }

    public i(int i10, f fVar, boolean z10, boolean z11, t tVar) {
        p026bb.n.g(fVar, "connection");
        this.f13073a = i10;
        this.f13074b = fVar;
        this.f13078f = fVar.B0().c();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f13079g = arrayDeque;
        this.f13081i = new c(fVar.x0().c(), z11);
        this.f13082j = new b(z10);
        this.f13083k = new d();
        this.f13084l = new d();
        if (tVar == null) {
            if (!t()) {
                throw new IllegalStateException("remotely-initiated streams should have headers");
            }
        } else {
            if (t()) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
            }
            arrayDeque.add(tVar);
        }
    }

    private final boolean e(Pc.b bVar, IOException iOException) {
        if (Ic.e.f7748h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            if (this.f13085m != null) {
                return false;
            }
            this.f13085m = bVar;
            this.f13086n = iOException;
            p026bb.n.e(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
            if (this.f13081i.b() && this.f13082j.e()) {
                return false;
            }
            D d10 = D.f10906a;
            this.f13074b.c1(this.f13073a);
            return true;
        }
    }

    public final void A(long j10) {
        this.f13075c = j10;
    }

    public final void B(long j10) {
        this.f13077e = j10;
    }

    public final synchronized t C() {
        Object objRemoveFirst;
        this.f13083k.v();
        while (this.f13079g.isEmpty() && this.f13085m == null) {
            try {
                D();
            } catch (Throwable th) {
                this.f13083k.C();
                throw th;
            }
        }
        this.f13083k.C();
        if (this.f13079g.isEmpty()) {
            IOException iOException = this.f13086n;
            if (iOException != null) {
                throw iOException;
            }
            Pc.b bVar = this.f13085m;
            p026bb.n.d(bVar);
            throw new n(bVar);
        }
        objRemoveFirst = this.f13079g.removeFirst();
        p026bb.n.f(objRemoveFirst, "headersQueue.removeFirst()");
        return (t) objRemoveFirst;
    }

    public final void D() throws InterruptedIOException {
        try {
            p026bb.n.e(this, "null cannot be cast to non-null type java.lang.Object");
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    public final b0 E() {
        return this.f13084l;
    }

    public final void a(long j10) {
        this.f13078f += j10;
        if (j10 > 0) {
            p026bb.n.e(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    public final void b() {
        boolean z10;
        boolean zU;
        if (Ic.e.f7748h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            try {
                z10 = !this.f13081i.b() && this.f13081i.a() && (this.f13082j.e() || this.f13082j.b());
                zU = u();
                D d10 = D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            d(Pc.b.CANCEL, null);
        } else {
            if (zU) {
                return;
            }
            this.f13074b.c1(this.f13073a);
        }
    }

    public final void c() throws IOException {
        if (this.f13082j.b()) {
            throw new IOException("stream closed");
        }
        if (this.f13082j.e()) {
            throw new IOException("stream finished");
        }
        if (this.f13085m != null) {
            IOException iOException = this.f13086n;
            if (iOException != null) {
                throw iOException;
            }
            Pc.b bVar = this.f13085m;
            p026bb.n.d(bVar);
            throw new n(bVar);
        }
    }

    public final void d(Pc.b bVar, IOException iOException) {
        p026bb.n.g(bVar, "rstStatusCode");
        if (e(bVar, iOException)) {
            this.f13074b.n1(this.f13073a, bVar);
        }
    }

    public final void f(Pc.b bVar) {
        p026bb.n.g(bVar, "errorCode");
        if (e(bVar, null)) {
            this.f13074b.o1(this.f13073a, bVar);
        }
    }

    public final f g() {
        return this.f13074b;
    }

    public final synchronized Pc.b h() {
        return this.f13085m;
    }

    public final IOException i() {
        return this.f13086n;
    }

    public final int j() {
        return this.f13073a;
    }

    public final long k() {
        return this.f13076d;
    }

    public final long l() {
        return this.f13075c;
    }

    public final d m() {
        return this.f13083k;
    }

    public final Y n() {
        synchronized (this) {
            try {
                if (!this.f13080h && !t()) {
                    throw new IllegalStateException("reply before requesting the sink");
                }
                D d10 = D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f13082j;
    }

    public final b o() {
        return this.f13082j;
    }

    public final c p() {
        return this.f13081i;
    }

    public final long q() {
        return this.f13078f;
    }

    public final long r() {
        return this.f13077e;
    }

    public final d s() {
        return this.f13084l;
    }

    public final boolean t() {
        return this.f13074b.b0() == ((this.f13073a & 1) == 1);
    }

    public final synchronized boolean u() {
        try {
            if (this.f13085m != null) {
                return false;
            }
            if (this.f13081i.b() || this.f13081i.a()) {
                if ((this.f13082j.e() || this.f13082j.b()) && this.f13080h) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final b0 v() {
        return this.f13083k;
    }

    public final void w(InterfaceC1575j interfaceC1575j, int i10) {
        p026bb.n.g(interfaceC1575j, "source");
        if (!Ic.e.f7748h || !Thread.holdsLock(this)) {
            this.f13081i.e(interfaceC1575j, i10);
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
    }

    public final void x(t tVar, boolean z10) {
        boolean zU;
        p026bb.n.g(tVar, "headers");
        if (Ic.e.f7748h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            try {
                if (this.f13080h && z10) {
                    this.f13081i.m(tVar);
                } else {
                    this.f13080h = true;
                    this.f13079g.add(tVar);
                }
                if (z10) {
                    this.f13081i.j(true);
                }
                zU = u();
                p026bb.n.e(this, "null cannot be cast to non-null type java.lang.Object");
                notifyAll();
                D d10 = D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zU) {
            return;
        }
        this.f13074b.c1(this.f13073a);
    }

    public final synchronized void y(Pc.b bVar) {
        p026bb.n.g(bVar, "errorCode");
        if (this.f13085m == null) {
            this.f13085m = bVar;
            p026bb.n.e(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    public final void z(long j10) {
        this.f13076d = j10;
    }
}
