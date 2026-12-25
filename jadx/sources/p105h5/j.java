package p105h5;

import Ma.D;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p047d3.f;
import p048d4.d;
import p062e4.k;
import p174m4.h;
import p174m4.i;
import p174m4.l;
import p301v5.b;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f37131h = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Class f37132i = j.class;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f37133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f37134b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f37135c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Executor f37136d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f37137e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final t f37138f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final C f37139g;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public j(k kVar, i iVar, l lVar, Executor executor, Executor executor2, t tVar) {
        n.g(kVar, "fileCache");
        n.g(iVar, "pooledByteBufferFactory");
        n.g(lVar, "pooledByteStreams");
        n.g(executor, "readExecutor");
        n.g(executor2, "writeExecutor");
        n.g(tVar, "imageCacheStatsTracker");
        this.f37133a = kVar;
        this.f37134b = iVar;
        this.f37135c = lVar;
        this.f37136d = executor;
        this.f37137e = executor2;
        this.f37138f = tVar;
        C cD = C.d();
        n.f(cD, "getInstance(...)");
        this.f37139g = cD;
    }

    private final boolean g(d dVar) {
        p203o5.k kVarC = this.f37139g.c(dVar);
        if (kVarC != null) {
            kVarC.close();
            p146k4.a.y(f37132i, "Found image for %s in staging area", dVar.a());
            this.f37138f.d(dVar);
            return true;
        }
        p146k4.a.y(f37132i, "Did not find image for %s in staging area", dVar.a());
        this.f37138f.a(dVar);
        try {
            return this.f37133a.f(dVar);
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void i(Object obj, j jVar) {
        n.g(jVar, "this$0");
        Object objE = p217p5.a.e(obj, null);
        try {
            jVar.f37139g.a();
            jVar.f37133a.w();
            p217p5.a.f(objE);
            return null;
        } catch (Throwable th) {
            try {
                p217p5.a.c(obj, th);
                throw th;
            } catch (Throwable th2) {
                p217p5.a.f(objE);
                throw th2;
            }
        }
    }

    private final f l(d dVar, p203o5.k kVar) {
        p146k4.a.y(f37132i, "Found image for %s in staging area", dVar.a());
        this.f37138f.d(dVar);
        f fVarH = f.h(kVar);
        n.f(fVarH, "forResult(...)");
        return fVarH;
    }

    private final f n(final d dVar, final AtomicBoolean atomicBoolean) {
        try {
            final Object objD = p217p5.a.d("BufferedDiskCache_getAsync");
            return f.b(new Callable() { // from class: h5.f
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return j.o(objD, atomicBoolean, this, dVar);
                }
            }, this.f37136d);
        } catch (Exception e10) {
            p146k4.a.H(f37132i, e10, "Failed to schedule disk-cache read for %s", dVar.a());
            return f.g(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p203o5.k o(Object obj, AtomicBoolean atomicBoolean, j jVar, d dVar) {
        n.g(atomicBoolean, "$isCancelled");
        n.g(jVar, "this$0");
        n.g(dVar, "$key");
        Object objE = p217p5.a.e(obj, null);
        try {
            if (atomicBoolean.get()) {
                throw new CancellationException();
            }
            p203o5.k kVarC = jVar.f37139g.c(dVar);
            if (kVarC != null) {
                p146k4.a.y(f37132i, "Found image for %s in staging area", dVar.a());
                jVar.f37138f.d(dVar);
            } else {
                p146k4.a.y(f37132i, "Did not find image for %s in staging area", dVar.a());
                jVar.f37138f.a(dVar);
                try {
                    h hVarR = jVar.r(dVar);
                    if (hVarR == null) {
                        p217p5.a.f(objE);
                        return null;
                    }
                    p188n4.a aVarW = p188n4.a.W(hVarR);
                    n.f(aVarW, "of(...)");
                    try {
                        p203o5.k kVar = new p203o5.k(aVarW);
                        p188n4.a.E(aVarW);
                        kVarC = kVar;
                    } catch (Throwable th) {
                        p188n4.a.E(aVarW);
                        throw th;
                    }
                } catch (Exception unused) {
                    p217p5.a.f(objE);
                    return null;
                }
            }
            if (!Thread.interrupted()) {
                p217p5.a.f(objE);
                return kVarC;
            }
            p146k4.a.x(f37132i, "Host thread was interrupted, decreasing reference count");
            kVarC.close();
            throw new InterruptedException();
        } catch (Throwable th2) {
            try {
                p217p5.a.c(obj, th2);
                throw th2;
            } catch (Throwable th3) {
                p217p5.a.f(objE);
                throw th3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(Object obj, j jVar, d dVar, p203o5.k kVar) {
        n.g(jVar, "this$0");
        n.g(dVar, "$key");
        Object objE = p217p5.a.e(obj, null);
        try {
            jVar.u(dVar, kVar);
            C c10 = jVar.f37139g;
            n.d(kVar);
            c10.h(dVar, kVar);
            p203o5.k.e(kVar);
            p217p5.a.f(objE);
        } catch (Throwable th) {
            try {
                p217p5.a.c(obj, th);
                throw th;
            } catch (Throwable th2) {
                C c11 = jVar.f37139g;
                n.d(kVar);
                c11.h(dVar, kVar);
                p203o5.k.e(kVar);
                p217p5.a.f(objE);
                throw th2;
            }
        }
    }

    private final h r(d dVar) throws IOException {
        try {
            Class cls = f37132i;
            p146k4.a.y(cls, "Disk cache read for %s", dVar.a());
            p033c4.a aVarB = this.f37133a.b(dVar);
            if (aVarB == null) {
                p146k4.a.y(cls, "Disk cache miss for %s", dVar.a());
                this.f37138f.n(dVar);
                return null;
            }
            p146k4.a.y(cls, "Found entry in disk cache for %s", dVar.a());
            this.f37138f.i(dVar);
            InputStream inputStreamA = aVarB.a();
            try {
                h hVarB = this.f37134b.b(inputStreamA, (int) aVarB.size());
                inputStreamA.close();
                p146k4.a.y(cls, "Successful read from disk cache for %s", dVar.a());
                return hVarB;
            } catch (Throwable th) {
                inputStreamA.close();
                throw th;
            }
        } catch (IOException e10) {
            p146k4.a.H(f37132i, e10, "Exception reading from cache for %s", dVar.a());
            this.f37138f.h(dVar);
            throw e10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void t(Object obj, j jVar, d dVar) {
        n.g(jVar, "this$0");
        n.g(dVar, "$key");
        Object objE = p217p5.a.e(obj, null);
        try {
            jVar.f37139g.g(dVar);
            jVar.f37133a.d(dVar);
            p217p5.a.f(objE);
            return null;
        } catch (Throwable th) {
            try {
                p217p5.a.c(obj, th);
                throw th;
            } catch (Throwable th2) {
                p217p5.a.f(objE);
                throw th2;
            }
        }
    }

    private final void u(d dVar, final p203o5.k kVar) {
        Class cls = f37132i;
        p146k4.a.y(cls, "About to write to disk-cache for key %s", dVar.a());
        try {
            this.f37133a.a(dVar, new p048d4.j() { // from class: h5.i
                @Override // p048d4.j
                public final void a(OutputStream outputStream) {
                    j.v(kVar, this, outputStream);
                }
            });
            this.f37138f.f(dVar);
            p146k4.a.y(cls, "Successful disk-cache write for key %s", dVar.a());
        } catch (IOException e10) {
            p146k4.a.H(f37132i, e10, "Failed to write to disk-cache for key %s", dVar.a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(p203o5.k kVar, j jVar, OutputStream outputStream) {
        n.g(jVar, "this$0");
        n.g(outputStream, "os");
        n.d(kVar);
        InputStream inputStreamB = kVar.B();
        if (inputStreamB == null) {
            throw new IllegalStateException("Required value was null.");
        }
        jVar.f37135c.a(inputStreamB, outputStream);
    }

    public final void f(d dVar) {
        n.g(dVar, "key");
        this.f37133a.e(dVar);
    }

    public final f h() {
        this.f37139g.a();
        final Object objD = p217p5.a.d("BufferedDiskCache_clearAll");
        try {
            return f.b(new Callable() { // from class: h5.h
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return j.i(objD, this);
                }
            }, this.f37137e);
        } catch (Exception e10) {
            p146k4.a.H(f37132i, e10, "Failed to schedule disk-cache clear", new Object[0]);
            return f.g(e10);
        }
    }

    public final boolean j(d dVar) {
        n.g(dVar, "key");
        return this.f37139g.b(dVar) || this.f37133a.c(dVar);
    }

    public final boolean k(d dVar) {
        n.g(dVar, "key");
        if (j(dVar)) {
            return true;
        }
        return g(dVar);
    }

    public final f m(d dVar, AtomicBoolean atomicBoolean) {
        f fVarN;
        f fVarL;
        n.g(dVar, "key");
        n.g(atomicBoolean, "isCancelled");
        if (!b.d()) {
            p203o5.k kVarC = this.f37139g.c(dVar);
            return (kVarC == null || (fVarL = l(dVar, kVarC)) == null) ? n(dVar, atomicBoolean) : fVarL;
        }
        b.a("BufferedDiskCache#get");
        try {
            p203o5.k kVarC2 = this.f37139g.c(dVar);
            if (kVarC2 == null || (fVarN = l(dVar, kVarC2)) == null) {
                fVarN = n(dVar, atomicBoolean);
            }
            return fVarN;
        } finally {
            b.b();
        }
    }

    public final void p(final d dVar, p203o5.k kVar) {
        n.g(dVar, "key");
        n.g(kVar, "encodedImage");
        if (!b.d()) {
            if (!p203o5.k.a0(kVar)) {
                throw new IllegalStateException("Check failed.");
            }
            this.f37139g.f(dVar, kVar);
            final p203o5.k kVarB = p203o5.k.b(kVar);
            try {
                final Object objD = p217p5.a.d("BufferedDiskCache_putAsync");
                this.f37137e.execute(new Runnable() { // from class: h5.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        j.q(objD, this, dVar, kVarB);
                    }
                });
                return;
            } catch (Exception e10) {
                p146k4.a.H(f37132i, e10, "Failed to schedule disk-cache write for %s", dVar.a());
                this.f37139g.h(dVar, kVar);
                p203o5.k.e(kVarB);
                return;
            }
        }
        b.a("BufferedDiskCache#put");
        try {
            if (!p203o5.k.a0(kVar)) {
                throw new IllegalStateException("Check failed.");
            }
            this.f37139g.f(dVar, kVar);
            final p203o5.k kVarB2 = p203o5.k.b(kVar);
            try {
                final Object objD2 = p217p5.a.d("BufferedDiskCache_putAsync");
                this.f37137e.execute(new Runnable() { // from class: h5.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        j.q(objD2, this, dVar, kVarB2);
                    }
                });
            } catch (Exception e11) {
                p146k4.a.H(f37132i, e11, "Failed to schedule disk-cache write for %s", dVar.a());
                this.f37139g.h(dVar, kVar);
                p203o5.k.e(kVarB2);
            }
            D d10 = D.f10906a;
            b.b();
        } catch (Throwable th) {
            b.b();
            throw th;
        }
    }

    public final f s(final d dVar) {
        n.g(dVar, "key");
        this.f37139g.g(dVar);
        try {
            final Object objD = p217p5.a.d("BufferedDiskCache_remove");
            return f.b(new Callable() { // from class: h5.g
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return j.t(objD, this, dVar);
                }
            }, this.f37137e);
        } catch (Exception e10) {
            p146k4.a.H(f37132i, e10, "Failed to schedule disk-cache remove for %s", dVar.a());
            return f.g(e10);
        }
    }
}
