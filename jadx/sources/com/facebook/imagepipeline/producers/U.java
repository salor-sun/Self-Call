package com.facebook.imagepipeline.producers;

import android.util.Pair;
import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes.dex */
public abstract class U implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map f28836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d0 f28837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f28838c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f28839d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f28840e;

    class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f28841a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final CopyOnWriteArraySet f28842b = p132j4.m.a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Closeable f28843c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f28844d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f28845e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private C2020e f28846f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private b f28847g;

        /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.U$a$a, reason: collision with other inner class name */
        class C0390a extends AbstractC2021f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Pair f28849a;

            C0390a(Pair pair) {
                this.f28849a = pair;
            }

            @Override // com.facebook.imagepipeline.producers.AbstractC2021f, com.facebook.imagepipeline.producers.f0
            public void a() {
                C2020e.d(a.this.r());
            }

            @Override // com.facebook.imagepipeline.producers.f0
            public void b() {
                boolean zRemove;
                List list;
                C2020e c2020e;
                List listT;
                List listR;
                synchronized (a.this) {
                    try {
                        zRemove = a.this.f28842b.remove(this.f28849a);
                        list = null;
                        if (!zRemove) {
                            c2020e = null;
                            listT = null;
                        } else if (a.this.f28842b.isEmpty()) {
                            c2020e = a.this.f28846f;
                            listT = null;
                        } else {
                            List listS = a.this.s();
                            listT = a.this.t();
                            listR = a.this.r();
                            c2020e = null;
                            list = listS;
                        }
                        listR = listT;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                C2020e.f(list);
                C2020e.g(listT);
                C2020e.d(listR);
                if (c2020e != null) {
                    if (!U.this.f28838c || c2020e.M()) {
                        c2020e.h();
                    } else {
                        C2020e.g(c2020e.p(p119i5.f.LOW));
                    }
                }
                if (zRemove) {
                    ((InterfaceC2029n) this.f28849a.first).b();
                }
            }

            @Override // com.facebook.imagepipeline.producers.AbstractC2021f, com.facebook.imagepipeline.producers.f0
            public void c() {
                C2020e.g(a.this.t());
            }

            @Override // com.facebook.imagepipeline.producers.AbstractC2021f, com.facebook.imagepipeline.producers.f0
            public void d() {
                C2020e.f(a.this.s());
            }
        }

        private class b extends AbstractC2018c {
            @Override // com.facebook.imagepipeline.producers.AbstractC2018c
            protected void g() {
                try {
                    if (p301v5.b.d()) {
                        p301v5.b.a("MultiplexProducer#onCancellation");
                    }
                    a.this.m(this);
                } finally {
                    if (p301v5.b.d()) {
                        p301v5.b.b();
                    }
                }
            }

            @Override // com.facebook.imagepipeline.producers.AbstractC2018c
            protected void h(Throwable th) {
                try {
                    if (p301v5.b.d()) {
                        p301v5.b.a("MultiplexProducer#onFailure");
                    }
                    a.this.n(this, th);
                } finally {
                    if (p301v5.b.d()) {
                        p301v5.b.b();
                    }
                }
            }

            @Override // com.facebook.imagepipeline.producers.AbstractC2018c
            protected void j(float f10) {
                try {
                    if (p301v5.b.d()) {
                        p301v5.b.a("MultiplexProducer#onProgressUpdate");
                    }
                    a.this.p(this, f10);
                } finally {
                    if (p301v5.b.d()) {
                        p301v5.b.b();
                    }
                }
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.facebook.imagepipeline.producers.AbstractC2018c
            /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
            public void i(Closeable closeable, int i10) {
                try {
                    if (p301v5.b.d()) {
                        p301v5.b.a("MultiplexProducer#onNewResult");
                    }
                    a.this.o(this, closeable, i10);
                } finally {
                    if (p301v5.b.d()) {
                        p301v5.b.b();
                    }
                }
            }

            private b() {
            }
        }

        public a(Object obj) {
            this.f28841a = obj;
        }

        private void g(Pair pair, e0 e0Var) {
            e0Var.b(new C0390a(pair));
        }

        private void i(Closeable closeable) {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (IOException e10) {
                    throw new RuntimeException(e10);
                }
            }
        }

        private synchronized boolean j() {
            Iterator it = this.f28842b.iterator();
            while (it.hasNext()) {
                if (((e0) ((Pair) it.next()).second).z()) {
                    return true;
                }
            }
            return false;
        }

        private synchronized boolean k() {
            Iterator it = this.f28842b.iterator();
            while (it.hasNext()) {
                if (!((e0) ((Pair) it.next()).second).M()) {
                    return false;
                }
            }
            return true;
        }

        private synchronized p119i5.f l() {
            p119i5.f fVarF;
            fVarF = p119i5.f.LOW;
            Iterator it = this.f28842b.iterator();
            while (it.hasNext()) {
                fVarF = p119i5.f.f(fVarF, ((e0) ((Pair) it.next()).second).B());
            }
            return fVarF;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void q(p244r4.e eVar) {
            synchronized (this) {
                try {
                    p132j4.k.b(Boolean.valueOf(this.f28846f == null));
                    p132j4.k.b(Boolean.valueOf(this.f28847g == null));
                    if (this.f28842b.isEmpty()) {
                        U.this.k(this.f28841a, this);
                        return;
                    }
                    e0 e0Var = (e0) ((Pair) this.f28842b.iterator().next()).second;
                    C2020e c2020e = new C2020e(e0Var.E(), e0Var.getId(), e0Var.u(), e0Var.a(), e0Var.S(), k(), j(), l(), e0Var.e());
                    this.f28846f = c2020e;
                    c2020e.J(e0Var.getExtras());
                    if (eVar.f()) {
                        this.f28846f.o("started_as_prefetch", Boolean.valueOf(eVar.a()));
                    }
                    b bVar = new b();
                    this.f28847g = bVar;
                    U.this.f28837b.b(bVar, this.f28846f);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized List r() {
            C2020e c2020e = this.f28846f;
            if (c2020e == null) {
                return null;
            }
            return c2020e.l(j());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized List s() {
            C2020e c2020e = this.f28846f;
            if (c2020e == null) {
                return null;
            }
            return c2020e.n(k());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized List t() {
            C2020e c2020e = this.f28846f;
            if (c2020e == null) {
                return null;
            }
            return c2020e.p(l());
        }

        public boolean h(InterfaceC2029n interfaceC2029n, e0 e0Var) {
            Pair pairCreate = Pair.create(interfaceC2029n, e0Var);
            synchronized (this) {
                try {
                    if (U.this.i(this.f28841a) != this) {
                        return false;
                    }
                    this.f28842b.add(pairCreate);
                    List listS = s();
                    List listT = t();
                    List listR = r();
                    Closeable closeableG = this.f28843c;
                    float f10 = this.f28844d;
                    int i10 = this.f28845e;
                    C2020e.f(listS);
                    C2020e.g(listT);
                    C2020e.d(listR);
                    synchronized (pairCreate) {
                        try {
                            synchronized (this) {
                                try {
                                    if (closeableG != this.f28843c) {
                                        closeableG = null;
                                    } else if (closeableG != null) {
                                        closeableG = U.this.g(closeableG);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            if (closeableG != null) {
                                if (f10 > 0.0f) {
                                    interfaceC2029n.d(f10);
                                }
                                interfaceC2029n.c(closeableG, i10);
                                i(closeableG);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    g(pairCreate, e0Var);
                    return true;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }

        public void m(b bVar) {
            synchronized (this) {
                try {
                    if (this.f28847g != bVar) {
                        return;
                    }
                    this.f28847g = null;
                    this.f28846f = null;
                    i(this.f28843c);
                    this.f28843c = null;
                    q(p244r4.e.UNSET);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void n(b bVar, Throwable th) {
            synchronized (this) {
                try {
                    if (this.f28847g != bVar) {
                        return;
                    }
                    this.f28842b.clear();
                    U.this.k(this.f28841a, this);
                    i(this.f28843c);
                    this.f28843c = null;
                    for (Pair pair : this.f28842b) {
                        synchronized (pair) {
                            try {
                                ((e0) pair.second).u().k((e0) pair.second, U.this.f28839d, th, null);
                                C2020e c2020e = this.f28846f;
                                if (c2020e != null) {
                                    ((e0) pair.second).J(c2020e.getExtras());
                                }
                                ((InterfaceC2029n) pair.first).a(th);
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }

        public void o(b bVar, Closeable closeable, int i10) {
            synchronized (this) {
                try {
                    if (this.f28847g != bVar) {
                        return;
                    }
                    i(this.f28843c);
                    this.f28843c = null;
                    int size = this.f28842b.size();
                    if (AbstractC2018c.f(i10)) {
                        this.f28843c = U.this.g(closeable);
                        this.f28845e = i10;
                    } else {
                        this.f28842b.clear();
                        U.this.k(this.f28841a, this);
                    }
                    for (Pair pair : this.f28842b) {
                        synchronized (pair) {
                            try {
                                if (AbstractC2018c.e(i10)) {
                                    ((e0) pair.second).u().j((e0) pair.second, U.this.f28839d, null);
                                    C2020e c2020e = this.f28846f;
                                    if (c2020e != null) {
                                        ((e0) pair.second).J(c2020e.getExtras());
                                    }
                                    ((e0) pair.second).o(U.this.f28840e, Integer.valueOf(size));
                                }
                                ((InterfaceC2029n) pair.first).c(closeable, i10);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public void p(b bVar, float f10) {
            synchronized (this) {
                try {
                    if (this.f28847g != bVar) {
                        return;
                    }
                    this.f28844d = f10;
                    for (Pair pair : this.f28842b) {
                        synchronized (pair) {
                            ((InterfaceC2029n) pair.first).d(f10);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    protected U(d0 d0Var, String str, String str2) {
        this(d0Var, str, str2, false);
    }

    private synchronized a h(Object obj) {
        a aVar;
        aVar = new a(obj);
        this.f28836a.put(obj, aVar);
        return aVar;
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void b(InterfaceC2029n interfaceC2029n, e0 e0Var) {
        a aVarI;
        boolean z10;
        try {
            if (p301v5.b.d()) {
                p301v5.b.a("MultiplexProducer#produceResults");
            }
            e0Var.u().d(e0Var, this.f28839d);
            Object objJ = j(e0Var);
            do {
                synchronized (this) {
                    try {
                        aVarI = i(objJ);
                        if (aVarI == null) {
                            aVarI = h(objJ);
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } while (!aVarI.h(interfaceC2029n, e0Var));
            if (z10) {
                aVarI.q(p244r4.e.g(e0Var.M()));
            }
            if (p301v5.b.d()) {
                p301v5.b.b();
            }
        } catch (Throwable th2) {
            if (p301v5.b.d()) {
                p301v5.b.b();
            }
            throw th2;
        }
    }

    protected abstract Closeable g(Closeable closeable);

    protected synchronized a i(Object obj) {
        return (a) this.f28836a.get(obj);
    }

    protected abstract Object j(e0 e0Var);

    protected synchronized void k(Object obj, a aVar) {
        if (this.f28836a.get(obj) == aVar) {
            this.f28836a.remove(obj);
        }
    }

    protected U(d0 d0Var, String str, String str2, boolean z10) {
        this.f28837b = d0Var;
        this.f28836a = new HashMap();
        this.f28838c = z10;
        this.f28839d = str;
        this.f28840e = str2;
    }
}
