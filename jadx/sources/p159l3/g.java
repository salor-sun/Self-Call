package p159l3;

import Ma.D;

/* JADX INFO: loaded from: classes.dex */
public final class g implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f38736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f38737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f38738c = new Object();

    public g(j jVar, k kVar) {
        this.f38736a = jVar;
        this.f38737b = kVar;
    }

    @Override // p159l3.d
    public long a() {
        long jA;
        synchronized (this.f38738c) {
            jA = this.f38736a.a();
        }
        return jA;
    }

    @Override // p159l3.d
    public d.c b(d.b bVar) {
        d.c cVarB;
        synchronized (this.f38738c) {
            try {
                cVarB = this.f38736a.b(bVar);
                if (cVarB == null) {
                    cVarB = this.f38737b.b(bVar);
                }
                if (cVarB != null && !cVarB.b().b()) {
                    c(bVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVarB;
    }

    public boolean c(d.b bVar) {
        boolean z10;
        synchronized (this.f38738c) {
            z10 = this.f38736a.c(bVar) || this.f38737b.c(bVar);
        }
        return z10;
    }

    @Override // p159l3.d
    public void clear() {
        synchronized (this.f38738c) {
            this.f38736a.clear();
            this.f38737b.clear();
            D d10 = D.f10906a;
        }
    }

    @Override // p159l3.d
    public void d(long j10) {
        synchronized (this.f38738c) {
            this.f38736a.d(j10);
            D d10 = D.f10906a;
        }
    }

    @Override // p159l3.d
    public void e(d.b bVar, d.c cVar) {
        synchronized (this.f38738c) {
            long jA = cVar.b().a();
            if (jA < 0) {
                throw new IllegalStateException(("Image size must be non-negative: " + jA).toString());
            }
            this.f38736a.e(bVar, cVar.b(), cVar.a(), jA);
            D d10 = D.f10906a;
        }
    }
}
