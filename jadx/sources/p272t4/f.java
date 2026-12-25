package p272t4;

import java.util.List;
import p132j4.i;
import p132j4.k;
import p132j4.n;

/* JADX INFO: loaded from: classes.dex */
public class f implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f43224a;

    private class a extends p272t4.a {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f43225h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private c f43226i = null;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private c f43227j = null;

        /* JADX INFO: renamed from: t4.f$a$a, reason: collision with other inner class name */
        private class C0582a implements e {
            @Override // p272t4.e
            public void a(c cVar) {
                a.this.E(cVar);
            }

            @Override // p272t4.e
            public void b(c cVar) {
                if (cVar.b()) {
                    a.this.F(cVar);
                } else if (cVar.c()) {
                    a.this.E(cVar);
                }
            }

            @Override // p272t4.e
            public void c(c cVar) {
                a.this.s(Math.max(a.this.e(), cVar.e()));
            }

            private C0582a() {
            }

            @Override // p272t4.e
            public void d(c cVar) {
            }
        }

        public a() {
            if (H()) {
                return;
            }
            p(new RuntimeException("No data source supplier or supplier returned null."));
        }

        private void A(c cVar) {
            if (cVar != null) {
                cVar.close();
            }
        }

        private synchronized c B() {
            return this.f43227j;
        }

        private synchronized n C() {
            if (k() || this.f43225h >= f.this.f43224a.size()) {
                return null;
            }
            List list = f.this.f43224a;
            int i10 = this.f43225h;
            this.f43225h = i10 + 1;
            return (n) list.get(i10);
        }

        private void D(c cVar, boolean z10) {
            c cVar2;
            synchronized (this) {
                if (cVar == this.f43226i && cVar != (cVar2 = this.f43227j)) {
                    if (cVar2 == null || z10) {
                        this.f43227j = cVar;
                    } else {
                        cVar2 = null;
                    }
                    A(cVar2);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void E(c cVar) {
            if (z(cVar)) {
                if (cVar != B()) {
                    A(cVar);
                }
                if (H()) {
                    return;
                }
                q(cVar.d(), cVar.getExtras());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void F(c cVar) {
            D(cVar, cVar.c());
            if (cVar == B()) {
                u(null, cVar.c(), cVar.getExtras());
            }
        }

        private synchronized boolean G(c cVar) {
            if (k()) {
                return false;
            }
            this.f43226i = cVar;
            return true;
        }

        private boolean H() {
            n nVarC = C();
            c cVar = nVarC != null ? (c) nVarC.get() : null;
            if (!G(cVar) || cVar == null) {
                A(cVar);
                return false;
            }
            cVar.g(new C0582a(), p104h4.a.b());
            return true;
        }

        private synchronized boolean z(c cVar) {
            if (!k() && cVar == this.f43226i) {
                this.f43226i = null;
                return true;
            }
            return false;
        }

        @Override // p272t4.a, p272t4.c
        public synchronized Object a() {
            c cVarB;
            cVarB = B();
            return cVarB != null ? cVarB.a() : null;
        }

        @Override // p272t4.a, p272t4.c
        public synchronized boolean b() {
            c cVarB;
            cVarB = B();
            return cVarB != null && cVarB.b();
        }

        @Override // p272t4.a, p272t4.c
        public boolean close() {
            synchronized (this) {
                try {
                    if (!super.close()) {
                        return false;
                    }
                    c cVar = this.f43226i;
                    this.f43226i = null;
                    c cVar2 = this.f43227j;
                    this.f43227j = null;
                    A(cVar2);
                    A(cVar);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private f(List list) {
        k.c(!list.isEmpty(), "List of suppliers is empty!");
        this.f43224a = list;
    }

    public static f b(List list) {
        return new f(list);
    }

    @Override // p132j4.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public c get() {
        return new a();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            return i.a(this.f43224a, ((f) obj).f43224a);
        }
        return false;
    }

    public int hashCode() {
        return this.f43224a.hashCode();
    }

    public String toString() {
        return i.b(this).b("list", this.f43224a).toString();
    }
}
