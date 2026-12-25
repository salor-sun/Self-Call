package Mc;

import Hc.C0917a;
import Ma.D;
import java.lang.ref.Reference;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f11043f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f11045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lc.d f11046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f11047d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ConcurrentLinkedQueue f11048e;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public static final class b extends Lc.a {
        b(String str) {
            super(str, false, 2, null);
        }

        @Override // Lc.a
        public long f() {
            return g.this.b(System.nanoTime());
        }
    }

    public g(Lc.e eVar, int i10, long j10, TimeUnit timeUnit) {
        n.g(eVar, "taskRunner");
        n.g(timeUnit, "timeUnit");
        this.f11044a = i10;
        this.f11045b = timeUnit.toNanos(j10);
        this.f11046c = eVar.i();
        this.f11047d = new b(Ic.e.f7749i + " ConnectionPool");
        this.f11048e = new ConcurrentLinkedQueue();
        if (j10 > 0) {
            return;
        }
        throw new IllegalArgumentException(("keepAliveDuration <= 0: " + j10).toString());
    }

    private final int d(f fVar, long j10) {
        if (Ic.e.f7748h && !Thread.holdsLock(fVar)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + fVar);
        }
        List listN = fVar.n();
        int i10 = 0;
        while (i10 < listN.size()) {
            Reference reference = (Reference) listN.get(i10);
            if (reference.get() != null) {
                i10++;
            } else {
                n.e(reference, "null cannot be cast to non-null type okhttp3.internal.connection.RealCall.CallReference");
                Rc.j.f15613a.g().m("A connection to " + fVar.A().a().l() + " was leaked. Did you forget to close a response body?", ((e.b) reference).a());
                listN.remove(i10);
                fVar.D(true);
                if (listN.isEmpty()) {
                    fVar.C(j10 - this.f11045b);
                    return 0;
                }
            }
        }
        return listN.size();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0033 A[SYNTHETIC] */
    public final boolean a(C0917a c0917a, e eVar, List list, boolean z10) {
        n.g(c0917a, "address");
        n.g(eVar, "call");
        for (f fVar : this.f11048e) {
            n.f(fVar, "connection");
            synchronized (fVar) {
                if (z10) {
                    try {
                        if (fVar.v()) {
                            if (fVar.t(c0917a, list)) {
                                eVar.e(fVar);
                                return true;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } else if (fVar.t(c0917a, list)) {
                    eVar.e(fVar);
                    return true;
                }
                D d10 = D.f10906a;
            }
        }
        return false;
    }

    public final long b(long j10) {
        int i10 = 0;
        long j11 = Long.MIN_VALUE;
        f fVar = null;
        int i11 = 0;
        for (f fVar2 : this.f11048e) {
            n.f(fVar2, "connection");
            synchronized (fVar2) {
                if (d(fVar2, j10) > 0) {
                    i11++;
                } else {
                    i10++;
                    long jO = j10 - fVar2.o();
                    if (jO > j11) {
                        fVar = fVar2;
                        j11 = jO;
                    }
                    D d10 = D.f10906a;
                }
            }
        }
        long j12 = this.f11045b;
        if (j11 < j12 && i10 <= this.f11044a) {
            if (i10 > 0) {
                return j12 - j11;
            }
            if (i11 > 0) {
                return j12;
            }
            return -1L;
        }
        n.d(fVar);
        synchronized (fVar) {
            if (!fVar.n().isEmpty()) {
                return 0L;
            }
            if (fVar.o() + j11 != j10) {
                return 0L;
            }
            fVar.D(true);
            this.f11048e.remove(fVar);
            Ic.e.n(fVar.E());
            if (this.f11048e.isEmpty()) {
                this.f11046c.a();
            }
            return 0L;
        }
    }

    public final boolean c(f fVar) {
        n.g(fVar, "connection");
        if (Ic.e.f7748h && !Thread.holdsLock(fVar)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + fVar);
        }
        if (!fVar.p() && this.f11044a != 0) {
            Lc.d.j(this.f11046c, this.f11047d, 0L, 2, null);
            return false;
        }
        fVar.D(true);
        this.f11048e.remove(fVar);
        if (this.f11048e.isEmpty()) {
            this.f11046c.a();
        }
        return true;
    }

    public final void e(f fVar) {
        n.g(fVar, "connection");
        if (!Ic.e.f7748h || Thread.holdsLock(fVar)) {
            this.f11048e.add(fVar);
            Lc.d.j(this.f11046c, this.f11047d, 0L, 2, null);
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + fVar);
    }
}
