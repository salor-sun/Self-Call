package Mc;

import Hc.B;
import Hc.C0917a;
import Hc.C0923g;
import Hc.D;
import Hc.InterfaceC0921e;
import Hc.InterfaceC0922f;
import Hc.p;
import Hc.r;
import Hc.u;
import Hc.z;
import Ma.AbstractC1151c;
import Na.AbstractC1199u;
import Wc.C1571f;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements InterfaceC0921e {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f10996A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private Mc.c f10997B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f10998C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f10999D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f11000E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private volatile boolean f11001F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private volatile Mc.c f11002G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private volatile f f11003H;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final z f11004q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final B f11005r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f11006s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final g f11007t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final r f11008u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final c f11009v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final AtomicBoolean f11010w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Object f11011x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private d f11012y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private f f11013z;

    public final class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final InterfaceC0922f f11014q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private volatile AtomicInteger f11015r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ e f11016s;

        public a(e eVar, InterfaceC0922f interfaceC0922f) {
            n.g(interfaceC0922f, "responseCallback");
            this.f11016s = eVar;
            this.f11014q = interfaceC0922f;
            this.f11015r = new AtomicInteger(0);
        }

        public final void a(ExecutorService executorService) {
            n.g(executorService, "executorService");
            p pVarT = this.f11016s.l().t();
            if (Ic.e.f7748h && Thread.holdsLock(pVarT)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + pVarT);
            }
            try {
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e10) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e10);
                    this.f11016s.v(interruptedIOException);
                    this.f11014q.e(this.f11016s, interruptedIOException);
                    this.f11016s.l().t().g(this);
                }
            } catch (Throwable th) {
                this.f11016s.l().t().g(this);
                throw th;
            }
        }

        public final e b() {
            return this.f11016s;
        }

        public final AtomicInteger c() {
            return this.f11015r;
        }

        public final String d() {
            return this.f11016s.q().n().h();
        }

        public final void e(a aVar) {
            n.g(aVar, "other");
            this.f11015r = aVar.f11015r;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z10;
            Throwable th;
            IOException e10;
            p pVarT;
            String str = "OkHttp " + this.f11016s.w();
            e eVar = this.f11016s;
            Thread threadCurrentThread = Thread.currentThread();
            String name = threadCurrentThread.getName();
            threadCurrentThread.setName(str);
            try {
                eVar.f11009v.v();
                try {
                    try {
                        z10 = true;
                        try {
                            this.f11014q.m(eVar, eVar.r());
                            pVarT = eVar.l().t();
                        } catch (IOException e11) {
                            e10 = e11;
                            if (z10) {
                                Rc.j.f15613a.g().k("Callback failure for " + eVar.D(), 4, e10);
                            } else {
                                this.f11014q.e(eVar, e10);
                            }
                            pVarT = eVar.l().t();
                        } catch (Throwable th2) {
                            th = th2;
                            eVar.cancel();
                            if (!z10) {
                                IOException iOException = new IOException("canceled due to " + th);
                                AbstractC1151c.a(iOException, th);
                                this.f11014q.e(eVar, iOException);
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        eVar.l().t().g(this);
                        throw th3;
                    }
                } catch (IOException e12) {
                    z10 = false;
                    e10 = e12;
                } catch (Throwable th4) {
                    z10 = false;
                    th = th4;
                }
                pVarT.g(this);
                threadCurrentThread.setName(name);
            } catch (Throwable th5) {
                threadCurrentThread.setName(name);
                throw th5;
            }
        }
    }

    public static final class b extends WeakReference {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f11017a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(e eVar, Object obj) {
            super(eVar);
            n.g(eVar, "referent");
            this.f11017a = obj;
        }

        public final Object a() {
            return this.f11017a;
        }
    }

    public static final class c extends C1571f {
        c() {
        }

        @Override // Wc.C1571f
        protected void B() {
            e.this.cancel();
        }
    }

    public e(z zVar, B b10, boolean z10) {
        n.g(zVar, "client");
        n.g(b10, "originalRequest");
        this.f11004q = zVar;
        this.f11005r = b10;
        this.f11006s = z10;
        this.f11007t = zVar.p().a();
        this.f11008u = zVar.v().a(this);
        c cVar = new c();
        cVar.g(zVar.l(), TimeUnit.MILLISECONDS);
        this.f11009v = cVar;
        this.f11010w = new AtomicBoolean();
        this.f11000E = true;
    }

    private final IOException C(IOException iOException) {
        if (this.f10996A || !this.f11009v.w()) {
            return iOException;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String D() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(J() ? "canceled " : "");
        sb2.append(this.f11006s ? "web socket" : "call");
        sb2.append(" to ");
        sb2.append(w());
        return sb2.toString();
    }

    private final IOException f(IOException iOException) {
        Socket socketX;
        boolean z10 = Ic.e.f7748h;
        if (z10 && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        f fVar = this.f11013z;
        if (fVar != null) {
            if (z10 && Thread.holdsLock(fVar)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + fVar);
            }
            synchronized (fVar) {
                socketX = x();
            }
            if (this.f11013z == null) {
                if (socketX != null) {
                    Ic.e.n(socketX);
                }
                this.f11008u.l(this, fVar);
            } else if (socketX != null) {
                throw new IllegalStateException("Check failed.");
            }
        }
        IOException iOExceptionC = C(iOException);
        if (iOException == null) {
            this.f11008u.d(this);
            return iOExceptionC;
        }
        r rVar = this.f11008u;
        n.d(iOExceptionC);
        rVar.e(this, iOExceptionC);
        return iOExceptionC;
    }

    private final void g() {
        this.f11011x = Rc.j.f15613a.g().i("response.body().close()");
        this.f11008u.f(this);
    }

    private final C0917a i(u uVar) {
        SSLSocketFactory sSLSocketFactoryQ;
        HostnameVerifier hostnameVerifierA;
        C0923g c0923gN;
        if (uVar.i()) {
            sSLSocketFactoryQ = this.f11004q.Q();
            hostnameVerifierA = this.f11004q.A();
            c0923gN = this.f11004q.n();
        } else {
            sSLSocketFactoryQ = null;
            hostnameVerifierA = null;
            c0923gN = null;
        }
        return new C0917a(uVar.h(), uVar.m(), this.f11004q.u(), this.f11004q.O(), sSLSocketFactoryQ, hostnameVerifierA, c0923gN, this.f11004q.K(), this.f11004q.I(), this.f11004q.H(), this.f11004q.q(), this.f11004q.L());
    }

    public final void A(f fVar) {
        this.f11003H = fVar;
    }

    public final void B() {
        if (this.f10996A) {
            throw new IllegalStateException("Check failed.");
        }
        this.f10996A = true;
        this.f11009v.w();
    }

    @Override // Hc.InterfaceC0921e
    public boolean J() {
        return this.f11001F;
    }

    @Override // Hc.InterfaceC0921e
    public void P(InterfaceC0922f interfaceC0922f) {
        n.g(interfaceC0922f, "responseCallback");
        if (!this.f11010w.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        g();
        this.f11004q.t().b(new a(this, interfaceC0922f));
    }

    @Override // Hc.InterfaceC0921e
    public D a() {
        if (!this.f11010w.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        this.f11009v.v();
        g();
        try {
            this.f11004q.t().c(this);
            return r();
        } finally {
            this.f11004q.t().h(this);
        }
    }

    @Override // Hc.InterfaceC0921e
    public B b() {
        return this.f11005r;
    }

    @Override // Hc.InterfaceC0921e
    public void cancel() {
        if (this.f11001F) {
            return;
        }
        this.f11001F = true;
        Mc.c cVar = this.f11002G;
        if (cVar != null) {
            cVar.b();
        }
        f fVar = this.f11003H;
        if (fVar != null) {
            fVar.d();
        }
        this.f11008u.g(this);
    }

    public final void e(f fVar) {
        n.g(fVar, "connection");
        if (!Ic.e.f7748h || Thread.holdsLock(fVar)) {
            if (this.f11013z != null) {
                throw new IllegalStateException("Check failed.");
            }
            this.f11013z = fVar;
            fVar.n().add(new b(this, this.f11011x));
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + fVar);
    }

    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public e clone() {
        return new e(this.f11004q, this.f11005r, this.f11006s);
    }

    public final void j(B b10, boolean z10) {
        n.g(b10, "request");
        if (this.f10997B != null) {
            throw new IllegalStateException("Check failed.");
        }
        synchronized (this) {
            if (this.f10999D) {
                throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
            }
            if (this.f10998C) {
                throw new IllegalStateException("Check failed.");
            }
            Ma.D d10 = Ma.D.f10906a;
        }
        if (z10) {
            this.f11012y = new d(this.f11007t, i(b10.n()), this, this.f11008u);
        }
    }

    public final void k(boolean z10) {
        Mc.c cVar;
        synchronized (this) {
            if (!this.f11000E) {
                throw new IllegalStateException("released");
            }
            Ma.D d10 = Ma.D.f10906a;
        }
        if (z10 && (cVar = this.f11002G) != null) {
            cVar.d();
        }
        this.f10997B = null;
    }

    public final z l() {
        return this.f11004q;
    }

    public final f m() {
        return this.f11013z;
    }

    public final r n() {
        return this.f11008u;
    }

    public final boolean o() {
        return this.f11006s;
    }

    public final Mc.c p() {
        return this.f10997B;
    }

    public final B q() {
        return this.f11005r;
    }

    public final D r() {
        ArrayList arrayList = new ArrayList();
        AbstractC1199u.B(arrayList, this.f11004q.B());
        arrayList.add(new Nc.j(this.f11004q));
        arrayList.add(new Nc.a(this.f11004q.r()));
        arrayList.add(new Kc.a(this.f11004q.k()));
        arrayList.add(Mc.a.f10963a);
        if (!this.f11006s) {
            AbstractC1199u.B(arrayList, this.f11004q.D());
        }
        arrayList.add(new Nc.b(this.f11006s));
        try {
            try {
                D dA = new Nc.g(this, arrayList, 0, null, this.f11005r, this.f11004q.o(), this.f11004q.M(), this.f11004q.S()).a(this.f11005r);
                if (J()) {
                    Ic.e.m(dA);
                    throw new IOException("Canceled");
                }
                v(null);
                return dA;
            } catch (IOException e10) {
                IOException iOExceptionV = v(e10);
                n.e(iOExceptionV, "null cannot be cast to non-null type kotlin.Throwable");
                throw iOExceptionV;
            }
        } catch (Throwable th) {
            if (0 == 0) {
                v(null);
            }
            throw th;
        }
    }

    public final Mc.c t(Nc.g gVar) throws IOException {
        n.g(gVar, "chain");
        synchronized (this) {
            if (!this.f11000E) {
                throw new IllegalStateException("released");
            }
            if (this.f10999D) {
                throw new IllegalStateException("Check failed.");
            }
            if (this.f10998C) {
                throw new IllegalStateException("Check failed.");
            }
            Ma.D d10 = Ma.D.f10906a;
        }
        d dVar = this.f11012y;
        n.d(dVar);
        Mc.c cVar = new Mc.c(this, this.f11008u, dVar, dVar.a(this.f11004q, gVar));
        this.f10997B = cVar;
        this.f11002G = cVar;
        synchronized (this) {
            this.f10998C = true;
            this.f10999D = true;
        }
        if (this.f11001F) {
            throw new IOException("Canceled");
        }
        return cVar;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0021 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:8:0x0012, B:17:0x0021, B:19:0x0025, B:20:0x0027, B:22:0x002c, B:27:0x0035, B:29:0x0039, B:34:0x0042, B:14:0x001b), top: B:46:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0025 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:8:0x0012, B:17:0x0021, B:19:0x0025, B:20:0x0027, B:22:0x002c, B:27:0x0035, B:29:0x0039, B:34:0x0042, B:14:0x001b), top: B:46:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0032  */
    public final IOException u(Mc.c cVar, boolean z10, boolean z11, IOException iOException) {
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        n.g(cVar, "exchange");
        if (n.c(cVar, this.f11002G)) {
            synchronized (this) {
                z12 = false;
                if (z10) {
                    try {
                        if (this.f10998C) {
                            if (z10) {
                                this.f10998C = false;
                            }
                            if (z11) {
                                this.f10999D = false;
                            }
                            z14 = this.f10998C;
                            if (z14) {
                                z15 = false;
                            } else {
                                z15 = false;
                            }
                            if (!z14) {
                                z12 = true;
                            }
                            z13 = z12;
                            z12 = z15;
                        } else if (z11 || !this.f10999D) {
                            z13 = false;
                        } else {
                            if (z10) {
                                this.f10998C = false;
                            }
                            if (z11) {
                                this.f10999D = false;
                            }
                            z14 = this.f10998C;
                            if (z14 || this.f10999D) {
                                z15 = false;
                            } else {
                                z15 = true;
                            }
                            if (!z14 && !this.f10999D && !this.f11000E) {
                                z12 = true;
                            }
                            z13 = z12;
                            z12 = z15;
                        }
                        Ma.D d10 = Ma.D.f10906a;
                    } catch (Throwable th) {
                        throw th;
                    }
                } else {
                    if (z11) {
                    }
                    z13 = false;
                    Ma.D d11 = Ma.D.f10906a;
                }
            }
            if (z12) {
                this.f11002G = null;
                f fVar = this.f11013z;
                if (fVar != null) {
                    fVar.s();
                }
            }
            if (z13) {
                return f(iOException);
            }
        }
        return iOException;
    }

    public final IOException v(IOException iOException) {
        boolean z10;
        synchronized (this) {
            try {
                z10 = false;
                if (this.f11000E) {
                    this.f11000E = false;
                    if (!this.f10998C && !this.f10999D) {
                        z10 = true;
                    }
                }
                Ma.D d10 = Ma.D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10 ? f(iOException) : iOException;
    }

    public final String w() {
        return this.f11005r.n().o();
    }

    public final Socket x() {
        f fVar = this.f11013z;
        n.d(fVar);
        if (Ic.e.f7748h && !Thread.holdsLock(fVar)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + fVar);
        }
        List listN = fVar.n();
        Iterator it = listN.iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            }
            if (n.c(((Reference) it.next()).get(), this)) {
                break;
            }
            i10++;
        }
        if (i10 == -1) {
            throw new IllegalStateException("Check failed.");
        }
        listN.remove(i10);
        this.f11013z = null;
        if (listN.isEmpty()) {
            fVar.C(System.nanoTime());
            if (this.f11007t.c(fVar)) {
                return fVar.E();
            }
        }
        return null;
    }

    public final boolean y() {
        d dVar = this.f11012y;
        n.d(dVar);
        return dVar.e();
    }
}
