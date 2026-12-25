package p105h5;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import p132j4.k;
import p132j4.l;
import p132j4.n;
import p188n4.h;

/* JADX INFO: loaded from: classes.dex */
public class w implements n, x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n.b f37160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final m f37161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final m f37162c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final D f37164e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final x.a f37165f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final n f37166g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected y f37167h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f37169j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f37170k;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Map f37163d = new WeakHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f37168i = SystemClock.uptimeMillis();

    class a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ D f37171a;

        a(D d10) {
            this.f37171a = d10;
        }

        @Override // p105h5.D
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int a(n.a aVar) {
            return w.this.f37169j ? aVar.f37150g : this.f37171a.a(aVar.f37145b.M());
        }
    }

    class b implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n.a f37173a;

        b(n.a aVar) {
            this.f37173a = aVar;
        }

        @Override // p188n4.h
        public void a(Object obj) {
            w.this.z(this.f37173a);
        }
    }

    public w(D d10, x.a aVar, n nVar, n.b bVar, boolean z10, boolean z11) {
        this.f37164e = d10;
        this.f37161b = new m(B(d10));
        this.f37162c = new m(B(d10));
        this.f37165f = aVar;
        this.f37166g = nVar;
        this.f37167h = (y) k.h((y) nVar.get(), "mMemoryCacheParamsSupplier returned null");
        this.f37160a = bVar;
        this.f37169j = z10;
        this.f37170k = z11;
    }

    private synchronized ArrayList A(int i10, int i11) {
        int iMax = Math.max(i10, 0);
        int iMax2 = Math.max(i11, 0);
        if (this.f37161b.c() <= iMax && this.f37161b.f() <= iMax2) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (true) {
            if (this.f37161b.c() <= iMax && this.f37161b.f() <= iMax2) {
                break;
            }
            Object objD = this.f37161b.d();
            if (objD == null) {
                if (!this.f37170k) {
                    throw new IllegalStateException(String.format("key is null, but exclusiveEntries count: %d, size: %d", Integer.valueOf(this.f37161b.c()), Integer.valueOf(this.f37161b.f())));
                }
                this.f37161b.k();
                break;
            }
            this.f37161b.i(objD);
            arrayList.add((n.a) this.f37162c.i(objD));
        }
        return arrayList;
    }

    private D B(D d10) {
        return new a(d10);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0021  */
    private synchronized boolean j(int i10) {
        boolean z10;
        if (i10 <= this.f37167h.f37179e) {
            z10 = l() <= this.f37167h.f37176b - 1 && m() <= this.f37167h.f37175a - i10;
        }
        return z10;
    }

    private synchronized void k(n.a aVar) {
        k.g(aVar);
        k.i(aVar.f37146c > 0);
        aVar.f37146c--;
    }

    private synchronized void n(n.a aVar) {
        k.g(aVar);
        k.i(!aVar.f37147d);
        aVar.f37146c++;
    }

    private synchronized void o(n.a aVar) {
        k.g(aVar);
        k.i(!aVar.f37147d);
        aVar.f37147d = true;
    }

    private synchronized void p(ArrayList arrayList) {
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                o((n.a) it.next());
            }
        }
    }

    private synchronized boolean q(n.a aVar) {
        if (aVar.f37147d || aVar.f37146c != 0) {
            return false;
        }
        this.f37161b.h(aVar.f37144a, aVar);
        return true;
    }

    private void r(ArrayList arrayList) {
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                p188n4.a.E(y((n.a) it.next()));
            }
        }
    }

    private static void t(n.a aVar) {
        n.b bVar;
        if (aVar == null || (bVar = aVar.f37148e) == null) {
            return;
        }
        bVar.a(aVar.f37144a, true);
    }

    private static void u(n.a aVar) {
        n.b bVar;
        if (aVar == null || (bVar = aVar.f37148e) == null) {
            return;
        }
        bVar.a(aVar.f37144a, false);
    }

    private void v(ArrayList arrayList) {
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                u((n.a) it.next());
            }
        }
    }

    private synchronized void w() {
        if (this.f37168i + this.f37167h.f37180f > SystemClock.uptimeMillis()) {
            return;
        }
        this.f37168i = SystemClock.uptimeMillis();
        this.f37167h = (y) k.h((y) this.f37166g.get(), "mMemoryCacheParamsSupplier returned null");
    }

    private synchronized p188n4.a x(n.a aVar) {
        n(aVar);
        return p188n4.a.a0(aVar.f37145b.M(), new b(aVar));
    }

    private synchronized p188n4.a y(n.a aVar) {
        k.g(aVar);
        return (aVar.f37147d && aVar.f37146c == 0) ? aVar.f37145b : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z(n.a aVar) {
        boolean zQ;
        p188n4.a aVarY;
        k.g(aVar);
        synchronized (this) {
            k(aVar);
            zQ = q(aVar);
            aVarY = y(aVar);
        }
        p188n4.a.E(aVarY);
        if (!zQ) {
            aVar = null;
        }
        t(aVar);
        w();
        s();
    }

    @Override // p105h5.x
    public void b(Object obj) {
        k.g(obj);
        synchronized (this) {
            try {
                n.a aVar = (n.a) this.f37161b.i(obj);
                if (aVar != null) {
                    this.f37161b.h(obj, aVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p105h5.x
    public int c(l lVar) {
        ArrayList arrayListJ;
        ArrayList arrayListJ2;
        synchronized (this) {
            arrayListJ = this.f37161b.j(lVar);
            arrayListJ2 = this.f37162c.j(lVar);
            p(arrayListJ2);
        }
        r(arrayListJ2);
        v(arrayListJ);
        w();
        s();
        return arrayListJ2.size();
    }

    @Override // p105h5.x
    public synchronized boolean contains(Object obj) {
        return this.f37162c.a(obj);
    }

    @Override // p105h5.n
    public p188n4.a d(Object obj, p188n4.a aVar, n.b bVar) {
        n.a aVar2;
        p188n4.a aVarX;
        p188n4.a aVarY;
        k.g(obj);
        k.g(aVar);
        w();
        synchronized (this) {
            try {
                aVar2 = (n.a) this.f37161b.i(obj);
                n.a aVar3 = (n.a) this.f37162c.i(obj);
                aVarX = null;
                if (aVar3 != null) {
                    o(aVar3);
                    aVarY = y(aVar3);
                } else {
                    aVarY = null;
                }
                int iA = this.f37164e.a(aVar.M());
                if (j(iA)) {
                    n.a aVarA = this.f37169j ? n.a.a(obj, aVar, iA, bVar) : n.a.b(obj, aVar, bVar);
                    this.f37162c.h(obj, aVarA);
                    aVarX = x(aVarA);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        p188n4.a.E(aVarY);
        u(aVar2);
        s();
        return aVarX;
    }

    @Override // p105h5.n
    public p188n4.a e(Object obj) {
        n.a aVar;
        boolean z10;
        p188n4.a aVar2;
        k.g(obj);
        synchronized (this) {
            try {
                aVar = (n.a) this.f37161b.i(obj);
                z10 = false;
                if (aVar != null) {
                    n.a aVar3 = (n.a) this.f37162c.i(obj);
                    k.g(aVar3);
                    k.i(aVar3.f37146c == 0);
                    aVar2 = aVar3.f37145b;
                    z10 = true;
                } else {
                    aVar2 = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            u(aVar);
        }
        return aVar2;
    }

    @Override // p105h5.x
    public p188n4.a f(Object obj, p188n4.a aVar) {
        return d(obj, aVar, this.f37160a);
    }

    @Override // p105h5.x
    public synchronized boolean g(l lVar) {
        return !this.f37162c.e(lVar).isEmpty();
    }

    @Override // p105h5.x
    public p188n4.a get(Object obj) {
        n.a aVar;
        p188n4.a aVarX;
        k.g(obj);
        synchronized (this) {
            try {
                aVar = (n.a) this.f37161b.i(obj);
                n.a aVar2 = (n.a) this.f37162c.b(obj);
                aVarX = aVar2 != null ? x(aVar2) : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        u(aVar);
        w();
        s();
        return aVarX;
    }

    public synchronized int l() {
        return this.f37162c.c() - this.f37161b.c();
    }

    public synchronized int m() {
        return this.f37162c.f() - this.f37161b.f();
    }

    public void s() {
        ArrayList arrayListA;
        synchronized (this) {
            y yVar = this.f37167h;
            int iMin = Math.min(yVar.f37178d, yVar.f37176b - l());
            y yVar2 = this.f37167h;
            arrayListA = A(iMin, Math.min(yVar2.f37177c, yVar2.f37175a - m()));
            p(arrayListA);
        }
        r(arrayListA);
        v(arrayListA);
    }
}
