package K1;

import G1.AbstractC0879a;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public abstract class h implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Thread f8142a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f[] f8146e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final g[] f8147f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f8148g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f8149h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private f f8150i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private e f8151j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f8152k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f8153l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f8154m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f8143b = new Object();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f8155n = -9223372036854775807L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayDeque f8144c = new ArrayDeque();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayDeque f8145d = new ArrayDeque();

    class a extends Thread {
        a(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            h.this.w();
        }
    }

    protected h(f[] fVarArr, g[] gVarArr) {
        this.f8146e = fVarArr;
        this.f8148g = fVarArr.length;
        for (int i10 = 0; i10 < this.f8148g; i10++) {
            this.f8146e[i10] = j();
        }
        this.f8147f = gVarArr;
        this.f8149h = gVarArr.length;
        for (int i11 = 0; i11 < this.f8149h; i11++) {
            this.f8147f[i11] = k();
        }
        a aVar = new a("ExoPlayer:SimpleDecoder");
        this.f8142a = aVar;
        aVar.start();
    }

    private boolean i() {
        return !this.f8144c.isEmpty() && this.f8149h > 0;
    }

    private boolean n() {
        e eVarL;
        synchronized (this.f8143b) {
            while (!this.f8153l && !i()) {
                try {
                    this.f8143b.wait();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f8153l) {
                return false;
            }
            f fVar = (f) this.f8144c.removeFirst();
            g[] gVarArr = this.f8147f;
            int i10 = this.f8149h - 1;
            this.f8149h = i10;
            g gVar = gVarArr[i10];
            boolean z10 = this.f8152k;
            this.f8152k = false;
            if (fVar.o()) {
                gVar.j(4);
            } else {
                gVar.f8139r = fVar.f8133v;
                if (fVar.p()) {
                    gVar.j(134217728);
                }
                if (!q(fVar.f8133v)) {
                    gVar.f8141t = true;
                }
                try {
                    eVarL = m(fVar, gVar, z10);
                } catch (OutOfMemoryError e10) {
                    eVarL = l(e10);
                } catch (RuntimeException e11) {
                    eVarL = l(e11);
                }
                if (eVarL != null) {
                    synchronized (this.f8143b) {
                        this.f8151j = eVarL;
                    }
                    return false;
                }
            }
            synchronized (this.f8143b) {
                try {
                    if (this.f8152k) {
                        gVar.x();
                    } else if (gVar.f8141t) {
                        this.f8154m++;
                        gVar.x();
                    } else {
                        gVar.f8140s = this.f8154m;
                        this.f8154m = 0;
                        this.f8145d.addLast(gVar);
                    }
                    t(fVar);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return true;
        }
    }

    private void r() {
        if (i()) {
            this.f8143b.notify();
        }
    }

    private void s() throws e {
        e eVar = this.f8151j;
        if (eVar != null) {
            throw eVar;
        }
    }

    private void t(f fVar) {
        fVar.l();
        f[] fVarArr = this.f8146e;
        int i10 = this.f8148g;
        this.f8148g = i10 + 1;
        fVarArr[i10] = fVar;
    }

    private void v(g gVar) {
        gVar.l();
        g[] gVarArr = this.f8147f;
        int i10 = this.f8149h;
        this.f8149h = i10 + 1;
        gVarArr[i10] = gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w() {
        do {
            try {
            } catch (InterruptedException e10) {
                throw new IllegalStateException(e10);
            }
        } while (n());
    }

    @Override // K1.d
    public void a() {
        synchronized (this.f8143b) {
            this.f8153l = true;
            this.f8143b.notify();
        }
        try {
            this.f8142a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    @Override // K1.d
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final void d(f fVar) {
        synchronized (this.f8143b) {
            s();
            AbstractC0879a.a(fVar == this.f8150i);
            this.f8144c.addLast(fVar);
            r();
            this.f8150i = null;
        }
    }

    @Override // K1.d
    public final void f(long j10) {
        synchronized (this.f8143b) {
            try {
                AbstractC0879a.g(this.f8148g == this.f8146e.length || this.f8152k);
                this.f8155n = j10;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // K1.d
    public final void flush() {
        synchronized (this.f8143b) {
            try {
                this.f8152k = true;
                this.f8154m = 0;
                f fVar = this.f8150i;
                if (fVar != null) {
                    t(fVar);
                    this.f8150i = null;
                }
                while (!this.f8144c.isEmpty()) {
                    t((f) this.f8144c.removeFirst());
                }
                while (!this.f8145d.isEmpty()) {
                    ((g) this.f8145d.removeFirst()).x();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected abstract f j();

    protected abstract g k();

    protected abstract e l(Throwable th);

    protected abstract e m(f fVar, g gVar, boolean z10);

    @Override // K1.d
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public final f g() {
        f fVar;
        synchronized (this.f8143b) {
            s();
            AbstractC0879a.g(this.f8150i == null);
            int i10 = this.f8148g;
            if (i10 == 0) {
                fVar = null;
            } else {
                f[] fVarArr = this.f8146e;
                int i11 = i10 - 1;
                this.f8148g = i11;
                fVar = fVarArr[i11];
            }
            this.f8150i = fVar;
        }
        return fVar;
    }

    @Override // K1.d
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final g b() {
        synchronized (this.f8143b) {
            try {
                s();
                if (this.f8145d.isEmpty()) {
                    return null;
                }
                return (g) this.f8145d.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final boolean q(long j10) {
        boolean z10;
        synchronized (this.f8143b) {
            long j11 = this.f8155n;
            z10 = j11 == -9223372036854775807L || j10 >= j11;
        }
        return z10;
    }

    protected void u(g gVar) {
        synchronized (this.f8143b) {
            v(gVar);
            r();
        }
    }

    protected final void x(int i10) {
        AbstractC0879a.g(this.f8148g == this.f8146e.length);
        for (f fVar : this.f8146e) {
            fVar.y(i10);
        }
    }
}
