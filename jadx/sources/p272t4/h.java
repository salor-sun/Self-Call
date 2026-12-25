package p272t4;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import p132j4.i;
import p132j4.k;
import p132j4.n;

/* JADX INFO: loaded from: classes.dex */
public class h implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f43230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f43231b;

    private h(List list, boolean z10) {
        k.c(!list.isEmpty(), "List of suppliers is empty!");
        this.f43230a = list;
        this.f43231b = z10;
    }

    public static h c(List list, boolean z10) {
        return new h(list, z10);
    }

    @Override // p132j4.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public c get() {
        return new a();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            return i.a(this.f43230a, ((h) obj).f43230a);
        }
        return false;
    }

    public int hashCode() {
        return this.f43230a.hashCode();
    }

    public String toString() {
        return i.b(this).b("list", this.f43230a).toString();
    }

    private class a extends p272t4.a {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private ArrayList f43232h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f43233i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f43234j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private AtomicInteger f43235k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private Throwable f43236l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private Map f43237m;

        public a() {
            if (h.this.f43231b) {
                return;
            }
            A();
        }

        private void A() {
            if (this.f43235k != null) {
                return;
            }
            synchronized (this) {
                try {
                    if (this.f43235k == null) {
                        this.f43235k = new AtomicInteger(0);
                        int size = h.this.f43230a.size();
                        this.f43234j = size;
                        this.f43233i = size;
                        this.f43232h = new ArrayList(size);
                        for (int i10 = 0; i10 < size; i10++) {
                            c cVar = (c) ((n) h.this.f43230a.get(i10)).get();
                            this.f43232h.add(cVar);
                            cVar.g(new C0583a(i10), p104h4.a.b());
                            if (cVar.b()) {
                                break;
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private synchronized c B(int i10) {
            c cVar;
            ArrayList arrayList = this.f43232h;
            cVar = null;
            if (arrayList != null && i10 < arrayList.size()) {
                cVar = (c) this.f43232h.set(i10, null);
            }
            return cVar;
        }

        private synchronized c C(int i10) {
            ArrayList arrayList;
            arrayList = this.f43232h;
            return (arrayList == null || i10 >= arrayList.size()) ? null : (c) this.f43232h.get(i10);
        }

        private synchronized c D() {
            return C(this.f43233i);
        }

        private void E() {
            Throwable th;
            if (this.f43235k.incrementAndGet() != this.f43234j || (th = this.f43236l) == null) {
                return;
            }
            q(th, this.f43237m);
        }

        private void F(int i10, c cVar, boolean z10) {
            synchronized (this) {
                try {
                    int i11 = this.f43233i;
                    if (cVar == C(i10) && i10 != this.f43233i) {
                        if (D() == null || (z10 && i10 < this.f43233i)) {
                            this.f43233i = i10;
                        } else {
                            i10 = i11;
                        }
                        while (i11 > i10) {
                            z(B(i11));
                            i11--;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void G(int i10, c cVar) {
            z(I(i10, cVar));
            if (i10 == 0) {
                this.f43236l = cVar.d();
                this.f43237m = cVar.getExtras();
            }
            E();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void H(int i10, c cVar) {
            F(i10, cVar, cVar.c());
            if (cVar == D()) {
                u(null, i10 == 0 && cVar.c(), cVar.getExtras());
            }
            E();
        }

        private synchronized c I(int i10, c cVar) {
            if (cVar == D()) {
                return null;
            }
            if (cVar != C(i10)) {
                return cVar;
            }
            return B(i10);
        }

        private void z(c cVar) {
            if (cVar != null) {
                cVar.close();
            }
        }

        @Override // p272t4.a, p272t4.c
        public synchronized Object a() {
            c cVarD;
            try {
                if (h.this.f43231b) {
                    A();
                }
                cVarD = D();
            } catch (Throwable th) {
                throw th;
            }
            return cVarD != null ? cVarD.a() : null;
        }

        @Override // p272t4.a, p272t4.c
        public synchronized boolean b() {
            c cVarD;
            try {
                if (h.this.f43231b) {
                    A();
                }
                cVarD = D();
            } catch (Throwable th) {
                throw th;
            }
            return cVarD != null && cVarD.b();
        }

        @Override // p272t4.a, p272t4.c
        public boolean close() {
            if (h.this.f43231b) {
                A();
            }
            synchronized (this) {
                try {
                    if (!super.close()) {
                        return false;
                    }
                    ArrayList arrayList = this.f43232h;
                    this.f43232h = null;
                    if (arrayList == null) {
                        return true;
                    }
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        z((c) arrayList.get(i10));
                    }
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: t4.h$a$a, reason: collision with other inner class name */
        private class C0583a implements e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f43239a;

            public C0583a(int i10) {
                this.f43239a = i10;
            }

            @Override // p272t4.e
            public void a(c cVar) {
                a.this.G(this.f43239a, cVar);
            }

            @Override // p272t4.e
            public void b(c cVar) {
                if (cVar.b()) {
                    a.this.H(this.f43239a, cVar);
                } else if (cVar.c()) {
                    a.this.G(this.f43239a, cVar);
                }
            }

            @Override // p272t4.e
            public void c(c cVar) {
                if (this.f43239a == 0) {
                    a.this.s(cVar.e());
                }
            }

            @Override // p272t4.e
            public void d(c cVar) {
            }
        }
    }
}
