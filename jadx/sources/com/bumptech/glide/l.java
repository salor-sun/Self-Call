package com.bumptech.glide;

import S3.p;
import S3.q;
import S3.s;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class l implements ComponentCallbacks2, S3.l {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final V3.f f28390C = (V3.f) V3.f.j0(Bitmap.class).R();

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final V3.f f28391D = (V3.f) V3.f.j0(Q3.c.class).R();

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final V3.f f28392E = (V3.f) ((V3.f) V3.f.k0(F3.j.f5273c).V(h.LOW)).d0(true);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f28393A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f28394B;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected final c f28395q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected final Context f28396r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final S3.j f28397s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final q f28398t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final p f28399u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final s f28400v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Runnable f28401w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final S3.b f28402x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final CopyOnWriteArrayList f28403y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private V3.f f28404z;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l lVar = l.this;
            lVar.f28397s.b(lVar);
        }
    }

    private class b implements S3.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final q f28406a;

        b(q qVar) {
            this.f28406a = qVar;
        }

        @Override // S3.b.a
        public void a(boolean z10) {
            if (z10) {
                synchronized (l.this) {
                    this.f28406a.e();
                }
            }
        }
    }

    public l(c cVar, S3.j jVar, p pVar, Context context) {
        this(cVar, jVar, pVar, new q(), cVar.h(), context);
    }

    private void C(W3.d dVar) {
        boolean zB = B(dVar);
        V3.c cVarB = dVar.b();
        if (zB || this.f28395q.q(dVar) || cVarB == null) {
            return;
        }
        dVar.m(null);
        cVarB.clear();
    }

    private synchronized void q() {
        try {
            Iterator it = this.f28400v.l().iterator();
            while (it.hasNext()) {
                p((W3.d) it.next());
            }
            this.f28400v.i();
        } catch (Throwable th) {
            throw th;
        }
    }

    synchronized void A(W3.d dVar, V3.c cVar) {
        this.f28400v.n(dVar);
        this.f28398t.g(cVar);
    }

    synchronized boolean B(W3.d dVar) {
        V3.c cVarB = dVar.b();
        if (cVarB == null) {
            return true;
        }
        if (!this.f28398t.a(cVarB)) {
            return false;
        }
        this.f28400v.o(dVar);
        dVar.m(null);
        return true;
    }

    @Override // S3.l
    public synchronized void a() {
        try {
            this.f28400v.a();
            if (this.f28394B) {
                q();
            } else {
                x();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // S3.l
    public synchronized void c() {
        y();
        this.f28400v.c();
    }

    @Override // S3.l
    public synchronized void d() {
        this.f28400v.d();
        q();
        this.f28398t.b();
        this.f28397s.a(this);
        this.f28397s.a(this.f28402x);
        Z3.l.w(this.f28401w);
        this.f28395q.t(this);
    }

    public k i(Class cls) {
        return new k(this.f28395q, this, cls, this.f28396r);
    }

    public k l() {
        return i(Bitmap.class).c(f28390C);
    }

    public k n() {
        return i(Drawable.class);
    }

    public k o() {
        return i(File.class).c(V3.f.m0(true));
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i10) {
        if (i10 == 60 && this.f28393A) {
            w();
        }
    }

    public void p(W3.d dVar) {
        if (dVar == null) {
            return;
        }
        C(dVar);
    }

    List r() {
        return this.f28403y;
    }

    synchronized V3.f s() {
        return this.f28404z;
    }

    m t(Class cls) {
        return this.f28395q.j().d(cls);
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.f28398t + ", treeNode=" + this.f28399u + "}";
    }

    public k u(Object obj) {
        return n().w0(obj);
    }

    public synchronized void v() {
        this.f28398t.c();
    }

    public synchronized void w() {
        v();
        Iterator it = this.f28399u.a().iterator();
        while (it.hasNext()) {
            ((l) it.next()).v();
        }
    }

    public synchronized void x() {
        this.f28398t.d();
    }

    public synchronized void y() {
        this.f28398t.f();
    }

    protected synchronized void z(V3.f fVar) {
        this.f28404z = (V3.f) ((V3.f) fVar.clone()).d();
    }

    l(c cVar, S3.j jVar, p pVar, q qVar, S3.c cVar2, Context context) {
        this.f28400v = new s();
        a aVar = new a();
        this.f28401w = aVar;
        this.f28395q = cVar;
        this.f28397s = jVar;
        this.f28399u = pVar;
        this.f28398t = qVar;
        this.f28396r = context;
        S3.b bVarA = cVar2.a(context.getApplicationContext(), new b(qVar));
        this.f28402x = bVarA;
        cVar.p(this);
        if (Z3.l.r()) {
            Z3.l.v(aVar);
        } else {
            jVar.b(this);
        }
        jVar.b(bVarA);
        this.f28403y = new CopyOnWriteArrayList(cVar.j().b());
        z(cVar.j().c());
    }
}
