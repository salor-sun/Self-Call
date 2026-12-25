package Lc;

import Ma.D;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f9238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f9239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f9240c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f9241d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f9242e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f9243f;

    public d(e eVar, String str) {
        n.g(eVar, "taskRunner");
        n.g(str, "name");
        this.f9238a = eVar;
        this.f9239b = str;
        this.f9242e = new ArrayList();
    }

    public static /* synthetic */ void j(d dVar, a aVar, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        dVar.i(aVar, j10);
    }

    public final void a() {
        if (Ic.e.f7748h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this.f9238a) {
            try {
                if (b()) {
                    this.f9238a.h(this);
                }
                D d10 = D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean b() {
        a aVar = this.f9241d;
        if (aVar != null) {
            n.d(aVar);
            if (aVar.a()) {
                this.f9243f = true;
            }
        }
        boolean z10 = false;
        for (int size = this.f9242e.size() - 1; -1 < size; size--) {
            if (((a) this.f9242e.get(size)).a()) {
                a aVar2 = (a) this.f9242e.get(size);
                if (e.f9244h.a().isLoggable(Level.FINE)) {
                    b.c(aVar2, this, "canceled");
                }
                this.f9242e.remove(size);
                z10 = true;
            }
        }
        return z10;
    }

    public final a c() {
        return this.f9241d;
    }

    public final boolean d() {
        return this.f9243f;
    }

    public final List e() {
        return this.f9242e;
    }

    public final String f() {
        return this.f9239b;
    }

    public final boolean g() {
        return this.f9240c;
    }

    public final e h() {
        return this.f9238a;
    }

    public final void i(a aVar, long j10) {
        n.g(aVar, "task");
        synchronized (this.f9238a) {
            if (!this.f9240c) {
                if (k(aVar, j10, false)) {
                    this.f9238a.h(this);
                }
                D d10 = D.f10906a;
            } else if (aVar.a()) {
                if (e.f9244h.a().isLoggable(Level.FINE)) {
                    b.c(aVar, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                if (e.f9244h.a().isLoggable(Level.FINE)) {
                    b.c(aVar, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    public final boolean k(a aVar, long j10, boolean z10) {
        String str;
        n.g(aVar, "task");
        aVar.e(this);
        long jA = this.f9238a.g().a();
        long j11 = jA + j10;
        int iIndexOf = this.f9242e.indexOf(aVar);
        if (iIndexOf != -1) {
            if (aVar.c() <= j11) {
                if (e.f9244h.a().isLoggable(Level.FINE)) {
                    b.c(aVar, this, "already scheduled");
                }
                return false;
            }
            this.f9242e.remove(iIndexOf);
        }
        aVar.g(j11);
        if (e.f9244h.a().isLoggable(Level.FINE)) {
            if (z10) {
                str = "run again after " + b.b(j11 - jA);
            } else {
                str = "scheduled after " + b.b(j11 - jA);
            }
            b.c(aVar, this, str);
        }
        Iterator it = this.f9242e.iterator();
        int size = 0;
        while (true) {
            if (!it.hasNext()) {
                size = -1;
                break;
            }
            if (((a) it.next()).c() - jA > j10) {
                break;
            }
            size++;
        }
        if (size == -1) {
            size = this.f9242e.size();
        }
        this.f9242e.add(size, aVar);
        return size == 0;
    }

    public final void l(a aVar) {
        this.f9241d = aVar;
    }

    public final void m(boolean z10) {
        this.f9243f = z10;
    }

    public final void n() {
        if (Ic.e.f7748h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this.f9238a) {
            try {
                this.f9240c = true;
                if (b()) {
                    this.f9238a.h(this);
                }
                D d10 = D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        return this.f9239b;
    }
}
