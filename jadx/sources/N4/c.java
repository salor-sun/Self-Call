package N4;

import Ma.D;
import android.graphics.Bitmap;
import android.util.SparseArray;
import java.util.concurrent.ExecutorService;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p091g5.d f11446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final L4.c f11447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Bitmap.Config f11448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ExecutorService f11449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Class f11450e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final SparseArray f11451f;

    private final class a implements Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final K4.a f11452q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final L4.b f11453r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final int f11454s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final int f11455t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ c f11456u;

        public a(c cVar, K4.a aVar, L4.b bVar, int i10, int i11) {
            n.g(aVar, "animationBackend");
            n.g(bVar, "bitmapFrameCache");
            this.f11456u = cVar;
            this.f11452q = aVar;
            this.f11453r = bVar;
            this.f11454s = i10;
            this.f11455t = i11;
        }

        private final boolean a(int i10, int i11) {
            p188n4.a aVarH;
            int i12 = 2;
            try {
                if (i11 == 1) {
                    aVarH = this.f11453r.h(i10, this.f11452q.e(), this.f11452q.c());
                } else {
                    if (i11 != 2) {
                        p188n4.a.E(null);
                        return false;
                    }
                    aVarH = this.f11456u.f11446a.b(this.f11452q.e(), this.f11452q.c(), this.f11456u.f11448c);
                    i12 = -1;
                }
                p188n4.a aVar = aVarH;
                boolean zB = b(i10, aVar, i11);
                p188n4.a.E(aVar);
                return (zB || i12 == -1) ? zB : a(i10, i12);
            } catch (RuntimeException e10) {
                p146k4.a.F(this.f11456u.f11450e, "Failed to create frame bitmap", e10);
                return false;
            } finally {
                p188n4.a.E(null);
            }
        }

        private final boolean b(int i10, p188n4.a aVar, int i11) {
            if (p188n4.a.U(aVar) && aVar != null) {
                L4.c cVar = this.f11456u.f11447b;
                Object objM = aVar.M();
                n.f(objM, "get(...)");
                if (cVar.a(i10, (Bitmap) objM)) {
                    p146k4.a.y(this.f11456u.f11450e, "Frame %d ready.", Integer.valueOf(i10));
                    synchronized (this.f11456u.f11451f) {
                        this.f11453r.g(i10, aVar, i11);
                        D d10 = D.f10906a;
                    }
                    return true;
                }
            }
            return false;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (this.f11453r.e(this.f11454s)) {
                    p146k4.a.y(this.f11456u.f11450e, "Frame %d is cached already.", Integer.valueOf(this.f11454s));
                    SparseArray sparseArray = this.f11456u.f11451f;
                    c cVar = this.f11456u;
                    synchronized (sparseArray) {
                        cVar.f11451f.remove(this.f11455t);
                        D d10 = D.f10906a;
                    }
                    return;
                }
                if (a(this.f11454s, 1)) {
                    p146k4.a.y(this.f11456u.f11450e, "Prepared frame %d.", Integer.valueOf(this.f11454s));
                } else {
                    p146k4.a.k(this.f11456u.f11450e, "Could not prepare frame %d.", Integer.valueOf(this.f11454s));
                }
                SparseArray sparseArray2 = this.f11456u.f11451f;
                c cVar2 = this.f11456u;
                synchronized (sparseArray2) {
                    cVar2.f11451f.remove(this.f11455t);
                    D d11 = D.f10906a;
                }
            } catch (Throwable th) {
                SparseArray sparseArray3 = this.f11456u.f11451f;
                c cVar3 = this.f11456u;
                synchronized (sparseArray3) {
                    cVar3.f11451f.remove(this.f11455t);
                    D d12 = D.f10906a;
                    throw th;
                }
            }
        }
    }

    public c(p091g5.d dVar, L4.c cVar, Bitmap.Config config, ExecutorService executorService) {
        n.g(dVar, "platformBitmapFactory");
        n.g(cVar, "bitmapFrameRenderer");
        n.g(config, "bitmapConfig");
        n.g(executorService, "executorService");
        this.f11446a = dVar;
        this.f11447b = cVar;
        this.f11448c = config;
        this.f11449d = executorService;
        this.f11450e = c.class;
        this.f11451f = new SparseArray();
    }

    private final int g(K4.a aVar, int i10) {
        return (aVar.hashCode() * 31) + i10;
    }

    @Override // N4.b
    public boolean a(L4.b bVar, K4.a aVar, int i10) throws Throwable {
        Throwable th;
        n.g(bVar, "bitmapFrameCache");
        n.g(aVar, "animationBackend");
        int iG = g(aVar, i10);
        synchronized (this.f11451f) {
            try {
                try {
                    if (this.f11451f.get(iG) != null) {
                        p146k4.a.y(this.f11450e, "Already scheduled decode job for frame %d", Integer.valueOf(i10));
                        return true;
                    }
                    if (bVar.e(i10)) {
                        p146k4.a.y(this.f11450e, "Frame %d is cached already.", Integer.valueOf(i10));
                        return true;
                    }
                    try {
                        a aVar2 = new a(this, aVar, bVar, i10, iG);
                        this.f11451f.put(iG, aVar2);
                        this.f11449d.execute(aVar2);
                        D d10 = D.f10906a;
                        return true;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
            }
            th = th;
            throw th;
        }
    }
}
