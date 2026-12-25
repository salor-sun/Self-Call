package F3;

import android.util.Log;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class z implements f, f.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final g f5392q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final f.a f5393r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private volatile int f5394s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private volatile c f5395t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private volatile Object f5396u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private volatile J3.n.a f5397v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private volatile d f5398w;

    class a implements com.bumptech.glide.load.data.d.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ J3.n.a f5399q;

        a(J3.n.a aVar) {
            this.f5399q = aVar;
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void c(Exception exc) {
            if (z.this.e(this.f5399q)) {
                z.this.i(this.f5399q, exc);
            }
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void e(Object obj) {
            if (z.this.e(this.f5399q)) {
                z.this.f(this.f5399q, obj);
            }
        }
    }

    z(g gVar, f.a aVar) {
        this.f5392q = gVar;
        this.f5393r = aVar;
    }

    private boolean c(Object obj) throws Throwable {
        Throwable th;
        long jB = Z3.g.b();
        boolean z10 = false;
        try {
            com.bumptech.glide.load.data.e eVarO = this.f5392q.o(obj);
            Object objA = eVarO.a();
            D3.d dVarQ = this.f5392q.q(objA);
            e eVar = new e(dVarQ, objA, this.f5392q.k());
            d dVar = new d(this.f5397v.f7844a, this.f5392q.p());
            H3.a aVarD = this.f5392q.d();
            aVarD.b(dVar, eVar);
            if (Log.isLoggable("SourceGenerator", 2)) {
                Log.v("SourceGenerator", "Finished encoding source to cache, key: " + dVar + ", data: " + obj + ", encoder: " + dVarQ + ", duration: " + Z3.g.a(jB));
            }
            if (aVarD.a(dVar) != null) {
                this.f5398w = dVar;
                this.f5395t = new c(Collections.singletonList(this.f5397v.f7844a), this.f5392q, this);
                this.f5397v.f7846c.b();
                return true;
            }
            if (Log.isLoggable("SourceGenerator", 3)) {
                Log.d("SourceGenerator", "Attempt to write: " + this.f5398w + ", data: " + obj + " to the disk cache failed, maybe the disk cache is disabled? Trying to decode the data directly...");
            }
            try {
                this.f5393r.a(this.f5397v.f7844a, eVarO.a(), this.f5397v.f7846c, this.f5397v.f7846c.d(), this.f5397v.f7844a);
                return false;
            } catch (Throwable th2) {
                th = th2;
                z10 = true;
                if (z10) {
                    throw th;
                }
                this.f5397v.f7846c.b();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private boolean d() {
        return this.f5394s < this.f5392q.g().size();
    }

    private void j(J3.n.a aVar) {
        this.f5397v.f7846c.f(this.f5392q.l(), new a(aVar));
    }

    @Override // F3.f.a
    public void a(D3.f fVar, Object obj, com.bumptech.glide.load.data.d dVar, D3.a aVar, D3.f fVar2) {
        this.f5393r.a(fVar, obj, dVar, this.f5397v.f7846c.d(), fVar);
    }

    @Override // F3.f
    public boolean b() {
        if (this.f5396u != null) {
            Object obj = this.f5396u;
            this.f5396u = null;
            try {
                if (!c(obj)) {
                    return true;
                }
            } catch (IOException e10) {
                if (Log.isLoggable("SourceGenerator", 3)) {
                    Log.d("SourceGenerator", "Failed to properly rewind or write data to cache", e10);
                }
            }
        }
        if (this.f5395t != null && this.f5395t.b()) {
            return true;
        }
        this.f5395t = null;
        this.f5397v = null;
        boolean z10 = false;
        while (!z10 && d()) {
            List listG = this.f5392q.g();
            int i10 = this.f5394s;
            this.f5394s = i10 + 1;
            this.f5397v = (J3.n.a) listG.get(i10);
            if (this.f5397v != null && (this.f5392q.e().c(this.f5397v.f7846c.d()) || this.f5392q.u(this.f5397v.f7846c.a()))) {
                j(this.f5397v);
                z10 = true;
            }
        }
        return z10;
    }

    @Override // F3.f
    public void cancel() {
        J3.n.a aVar = this.f5397v;
        if (aVar != null) {
            aVar.f7846c.cancel();
        }
    }

    boolean e(J3.n.a aVar) {
        J3.n.a aVar2 = this.f5397v;
        return aVar2 != null && aVar2 == aVar;
    }

    void f(J3.n.a aVar, Object obj) {
        j jVarE = this.f5392q.e();
        if (obj != null && jVarE.c(aVar.f7846c.d())) {
            this.f5396u = obj;
            this.f5393r.h();
        } else {
            f.a aVar2 = this.f5393r;
            D3.f fVar = aVar.f7844a;
            com.bumptech.glide.load.data.d dVar = aVar.f7846c;
            aVar2.a(fVar, obj, dVar, dVar.d(), this.f5398w);
        }
    }

    @Override // F3.f.a
    public void g(D3.f fVar, Exception exc, com.bumptech.glide.load.data.d dVar, D3.a aVar) {
        this.f5393r.g(fVar, exc, dVar, this.f5397v.f7846c.d());
    }

    @Override // F3.f.a
    public void h() {
        throw new UnsupportedOperationException();
    }

    void i(J3.n.a aVar, Exception exc) {
        f.a aVar2 = this.f5393r;
        d dVar = this.f5398w;
        com.bumptech.glide.load.data.d dVar2 = aVar.f7846c;
        aVar2.g(dVar, exc, dVar2, dVar2.d());
    }
}
