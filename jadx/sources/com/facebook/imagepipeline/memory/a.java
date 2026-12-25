package com.facebook.imagepipeline.memory;

import android.util.SparseArray;
import android.util.SparseIntArray;
import java.util.Set;
import p132j4.k;
import p132j4.m;
import p132j4.p;
import p245r5.E;
import p245r5.F;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements p174m4.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f28694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final p174m4.d f28695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final E f28696c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final SparseArray f28697d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Set f28698e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f28699f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final C0389a f28700g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final C0389a f28701h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final F f28702i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f28703j;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.memory.a$a, reason: collision with other inner class name */
    static class C0389a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f28704a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f28705b;

        C0389a() {
        }

        public void a(int i10) {
            int i11;
            int i12 = this.f28705b;
            if (i12 < i10 || (i11 = this.f28704a) <= 0) {
                p146k4.a.N("com.facebook.imagepipeline.memory.BasePool.Counter", "Unexpected decrement of %d. Current numBytes = %d, count = %d", Integer.valueOf(i10), Integer.valueOf(this.f28705b), Integer.valueOf(this.f28704a));
            } else {
                this.f28704a = i11 - 1;
                this.f28705b = i12 - i10;
            }
        }

        public void b(int i10) {
            this.f28704a++;
            this.f28705b += i10;
        }
    }

    public static class b extends RuntimeException {
        public b(Object obj) {
            super("Invalid size: " + obj.toString());
        }
    }

    public static class c extends RuntimeException {
        public c(int i10, int i11, int i12, int i13) {
            super("Pool hard cap violation? Hard cap = " + i10 + " Used size = " + i11 + " Free size = " + i12 + " Request size = " + i13);
        }
    }

    public a(p174m4.d dVar, E e10, F f10) {
        this.f28694a = getClass();
        this.f28695b = (p174m4.d) k.g(dVar);
        E e11 = (E) k.g(e10);
        this.f28696c = e11;
        this.f28702i = (F) k.g(f10);
        this.f28697d = new SparseArray();
        if (e11.f42367f) {
            s();
        } else {
            w(new SparseIntArray(0));
        }
        this.f28698e = m.b();
        this.f28701h = new C0389a();
        this.f28700g = new C0389a();
    }

    private synchronized void j() {
        try {
            k.i(!u() || this.f28701h.f28705b == 0);
        } catch (Throwable th) {
            throw th;
        }
    }

    private void k(SparseIntArray sparseIntArray) {
        this.f28697d.clear();
        for (int i10 = 0; i10 < sparseIntArray.size(); i10++) {
            int iKeyAt = sparseIntArray.keyAt(i10);
            this.f28697d.put(iKeyAt, new com.facebook.imagepipeline.memory.b(q(iKeyAt), sparseIntArray.valueAt(i10), 0, this.f28696c.f42367f));
        }
    }

    private synchronized com.facebook.imagepipeline.memory.b n(int i10) {
        return (com.facebook.imagepipeline.memory.b) this.f28697d.get(i10);
    }

    private synchronized void s() {
        try {
            SparseIntArray sparseIntArray = this.f28696c.f42364c;
            if (sparseIntArray != null) {
                k(sparseIntArray);
                this.f28699f = false;
            } else {
                this.f28699f = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void w(SparseIntArray sparseIntArray) {
        try {
            k.g(sparseIntArray);
            this.f28697d.clear();
            SparseIntArray sparseIntArray2 = this.f28696c.f42364c;
            if (sparseIntArray2 != null) {
                for (int i10 = 0; i10 < sparseIntArray2.size(); i10++) {
                    int iKeyAt = sparseIntArray2.keyAt(i10);
                    this.f28697d.put(iKeyAt, new com.facebook.imagepipeline.memory.b(q(iKeyAt), sparseIntArray2.valueAt(i10), sparseIntArray.get(iKeyAt, 0), this.f28696c.f42367f));
                }
                this.f28699f = false;
            } else {
                this.f28699f = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void x() {
        if (p146k4.a.w(2)) {
            p146k4.a.B(this.f28694a, "Used = (%d, %d); Free = (%d, %d)", Integer.valueOf(this.f28700g.f28704a), Integer.valueOf(this.f28700g.f28705b), Integer.valueOf(this.f28701h.f28704a), Integer.valueOf(this.f28701h.f28705b));
        }
    }

    synchronized void A() {
        if (u()) {
            z(this.f28696c.f42363b);
        }
    }

    @Override // p174m4.f, p188n4.h
    public void a(Object obj) {
        k.g(obj);
        int iP = p(obj);
        int iQ = q(iP);
        synchronized (this) {
            try {
                com.facebook.imagepipeline.memory.b bVarN = n(iP);
                if (!this.f28698e.remove(obj)) {
                    p146k4.a.k(this.f28694a, "release (free, value unrecognized) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(obj)), Integer.valueOf(iP));
                    l(obj);
                    this.f28702i.b(iQ);
                } else if (bVarN == null || bVarN.f() || u() || !v(obj)) {
                    if (bVarN != null) {
                        bVarN.b();
                    }
                    if (p146k4.a.w(2)) {
                        p146k4.a.z(this.f28694a, "release (free) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(obj)), Integer.valueOf(iP));
                    }
                    l(obj);
                    this.f28700g.a(iQ);
                    this.f28702i.b(iQ);
                } else {
                    bVarN.h(obj);
                    this.f28701h.b(iQ);
                    this.f28700g.a(iQ);
                    this.f28702i.c(iQ);
                    if (p146k4.a.w(2)) {
                        p146k4.a.z(this.f28694a, "release (reuse) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(obj)), Integer.valueOf(iP));
                    }
                }
                x();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p174m4.f
    public Object get(int i10) throws Throwable {
        Object objH;
        Object objR;
        j();
        int iO = o(i10);
        synchronized (this) {
            try {
                com.facebook.imagepipeline.memory.b bVarM = m(iO);
                if (bVarM != null && (objR = r(bVarM)) != null) {
                    k.i(this.f28698e.add(objR));
                    int iP = p(objR);
                    int iQ = q(iP);
                    this.f28700g.b(iQ);
                    this.f28701h.a(iQ);
                    this.f28702i.e(iQ);
                    x();
                    if (p146k4.a.w(2)) {
                        p146k4.a.z(this.f28694a, "get (reuse) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(objR)), Integer.valueOf(iP));
                    }
                    return objR;
                }
                int iQ2 = q(iO);
                if (!i(iQ2)) {
                    throw new c(this.f28696c.f42362a, this.f28700g.f28705b, this.f28701h.f28705b, iQ2);
                }
                this.f28700g.b(iQ2);
                if (bVarM != null) {
                    bVarM.e();
                }
                try {
                    objH = h(iO);
                } catch (Throwable th) {
                    synchronized (this) {
                        try {
                            this.f28700g.a(iQ2);
                            com.facebook.imagepipeline.memory.b bVarM2 = m(iO);
                            if (bVarM2 != null) {
                                bVarM2.b();
                            }
                            p.c(th);
                            objH = null;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                synchronized (this) {
                    try {
                        k.i(this.f28698e.add(objH));
                        A();
                        this.f28702i.d(iQ2);
                        x();
                        if (p146k4.a.w(2)) {
                            p146k4.a.z(this.f28694a, "get (alloc) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(objH)), Integer.valueOf(iO));
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return objH;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    protected abstract Object h(int i10);

    synchronized boolean i(int i10) {
        if (this.f28703j) {
            return true;
        }
        E e10 = this.f28696c;
        int i11 = e10.f42362a;
        int i12 = this.f28700g.f28705b;
        if (i10 > i11 - i12) {
            this.f28702i.g();
            return false;
        }
        int i13 = e10.f42363b;
        if (i10 > i13 - (i12 + this.f28701h.f28705b)) {
            z(i13 - i10);
        }
        if (i10 <= i11 - (this.f28700g.f28705b + this.f28701h.f28705b)) {
            return true;
        }
        this.f28702i.g();
        return false;
    }

    protected abstract void l(Object obj);

    synchronized com.facebook.imagepipeline.memory.b m(int i10) {
        try {
            com.facebook.imagepipeline.memory.b bVar = (com.facebook.imagepipeline.memory.b) this.f28697d.get(i10);
            if (bVar == null && this.f28699f) {
                if (p146k4.a.w(2)) {
                    p146k4.a.y(this.f28694a, "creating new bucket %s", Integer.valueOf(i10));
                }
                com.facebook.imagepipeline.memory.b bVarY = y(i10);
                this.f28697d.put(i10, bVarY);
                return bVarY;
            }
            return bVar;
        } catch (Throwable th) {
            throw th;
        }
    }

    protected abstract int o(int i10);

    protected abstract int p(Object obj);

    protected abstract int q(int i10);

    protected synchronized Object r(com.facebook.imagepipeline.memory.b bVar) {
        return bVar.c();
    }

    protected void t() {
        this.f28695b.a(this);
        this.f28702i.f(this);
    }

    synchronized boolean u() {
        boolean z10;
        z10 = this.f28700g.f28705b + this.f28701h.f28705b > this.f28696c.f42363b;
        if (z10) {
            this.f28702i.a();
        }
        return z10;
    }

    protected boolean v(Object obj) {
        k.g(obj);
        return true;
    }

    com.facebook.imagepipeline.memory.b y(int i10) {
        return new com.facebook.imagepipeline.memory.b(q(i10), Integer.MAX_VALUE, 0, this.f28696c.f42367f);
    }

    synchronized void z(int i10) {
        try {
            int i11 = this.f28700g.f28705b;
            int i12 = this.f28701h.f28705b;
            int iMin = Math.min((i11 + i12) - i10, i12);
            if (iMin <= 0) {
                return;
            }
            if (p146k4.a.w(2)) {
                p146k4.a.A(this.f28694a, "trimToSize: TargetSize = %d; Initial Size = %d; Bytes to free = %d", Integer.valueOf(i10), Integer.valueOf(this.f28700g.f28705b + this.f28701h.f28705b), Integer.valueOf(iMin));
            }
            x();
            for (int i13 = 0; i13 < this.f28697d.size() && iMin > 0; i13++) {
                com.facebook.imagepipeline.memory.b bVar = (com.facebook.imagepipeline.memory.b) k.g((com.facebook.imagepipeline.memory.b) this.f28697d.valueAt(i13));
                while (iMin > 0) {
                    Object objG = bVar.g();
                    if (objG == null) {
                        break;
                    }
                    l(objG);
                    int i14 = bVar.f28706a;
                    iMin -= i14;
                    this.f28701h.a(i14);
                }
            }
            x();
            if (p146k4.a.w(2)) {
                p146k4.a.z(this.f28694a, "trimToSize: TargetSize = %d; Final Size = %d", Integer.valueOf(i10), Integer.valueOf(this.f28700g.f28705b + this.f28701h.f28705b));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public a(p174m4.d dVar, E e10, F f10, boolean z10) {
        this(dVar, e10, f10);
        this.f28703j = z10;
    }
}
