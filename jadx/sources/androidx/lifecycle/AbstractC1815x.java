package androidx.lifecycle;

import java.util.Map;

/* JADX INFO: renamed from: androidx.lifecycle.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1815x {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final Object f24274k = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f24275a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p197o.b f24276b = new p197o.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f24277c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f24278d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Object f24279e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    volatile Object f24280f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f24281g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f24282h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f24283i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Runnable f24284j;

    /* JADX INFO: renamed from: androidx.lifecycle.x$a */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (AbstractC1815x.this.f24275a) {
                obj = AbstractC1815x.this.f24280f;
                AbstractC1815x.this.f24280f = AbstractC1815x.f24274k;
            }
            AbstractC1815x.this.i(obj);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.x$b */
    private class b extends c {
        b(A a10) {
            super(a10);
        }

        @Override // androidx.lifecycle.AbstractC1815x.c
        boolean c() {
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.x$c */
    private abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final A f24287a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f24288b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f24289c = -1;

        c(A a10) {
            this.f24287a = a10;
        }

        void a(boolean z10) {
            if (z10 == this.f24288b) {
                return;
            }
            this.f24288b = z10;
            AbstractC1815x.this.b(z10 ? 1 : -1);
            if (this.f24288b) {
                AbstractC1815x.this.d(this);
            }
        }

        void b() {
        }

        abstract boolean c();
    }

    public AbstractC1815x() {
        Object obj = f24274k;
        this.f24280f = obj;
        this.f24284j = new a();
        this.f24279e = obj;
        this.f24281g = -1;
    }

    static void a(String str) {
        if (p183n.c.f().b()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    private void c(c cVar) {
        if (cVar.f24288b) {
            if (!cVar.c()) {
                cVar.a(false);
                return;
            }
            int i10 = cVar.f24289c;
            int i11 = this.f24281g;
            if (i10 >= i11) {
                return;
            }
            cVar.f24289c = i11;
            cVar.f24287a.a(this.f24279e);
        }
    }

    void b(int i10) {
        int i11 = this.f24277c;
        this.f24277c = i10 + i11;
        if (this.f24278d) {
            return;
        }
        this.f24278d = true;
        while (true) {
            try {
                int i12 = this.f24277c;
                if (i11 == i12) {
                    this.f24278d = false;
                    return;
                }
                boolean z10 = i11 == 0 && i12 > 0;
                boolean z11 = i11 > 0 && i12 == 0;
                if (z10) {
                    f();
                } else if (z11) {
                    g();
                }
                i11 = i12;
            } catch (Throwable th) {
                this.f24278d = false;
                throw th;
            }
        }
    }

    void d(c cVar) {
        if (this.f24282h) {
            this.f24283i = true;
            return;
        }
        this.f24282h = true;
        do {
            this.f24283i = false;
            if (cVar != null) {
                c(cVar);
                cVar = null;
            } else {
                o.b.d dVarF = this.f24276b.f();
                while (dVarF.hasNext()) {
                    c((c) ((Map.Entry) dVarF.next()).getValue());
                    if (this.f24283i) {
                        break;
                    }
                }
            }
        } while (this.f24283i);
        this.f24282h = false;
    }

    public void e(A a10) {
        a("observeForever");
        b bVar = new b(a10);
        if (((c) this.f24276b.o(a10, bVar)) != null) {
            return;
        }
        bVar.a(true);
    }

    protected void f() {
    }

    protected void g() {
    }

    public void h(A a10) {
        a("removeObserver");
        c cVar = (c) this.f24276b.p(a10);
        if (cVar == null) {
            return;
        }
        cVar.b();
        cVar.a(false);
    }

    protected void i(Object obj) {
        a("setValue");
        this.f24281g++;
        this.f24279e = obj;
        d(null);
    }
}
