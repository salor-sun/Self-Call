package J3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class q implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f7851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p073f1.e f7852b;

    static class a implements com.bumptech.glide.load.data.d, com.bumptech.glide.load.data.d.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final List f7853q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final p073f1.e f7854r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f7855s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private com.bumptech.glide.h f7856t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private com.bumptech.glide.load.data.d.a f7857u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private List f7858v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private boolean f7859w;

        a(List list, p073f1.e eVar) {
            this.f7854r = eVar;
            Z3.k.c(list);
            this.f7853q = list;
            this.f7855s = 0;
        }

        private void g() {
            if (this.f7859w) {
                return;
            }
            if (this.f7855s < this.f7853q.size() - 1) {
                this.f7855s++;
                f(this.f7856t, this.f7857u);
            } else {
                Z3.k.d(this.f7858v);
                this.f7857u.c(new F3.q("Fetch failed", new ArrayList(this.f7858v)));
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public Class a() {
            return ((com.bumptech.glide.load.data.d) this.f7853q.get(0)).a();
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
            List list = this.f7858v;
            if (list != null) {
                this.f7854r.a(list);
            }
            this.f7858v = null;
            Iterator it = this.f7853q.iterator();
            while (it.hasNext()) {
                ((com.bumptech.glide.load.data.d) it.next()).b();
            }
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void c(Exception exc) {
            ((List) Z3.k.d(this.f7858v)).add(exc);
            g();
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
            this.f7859w = true;
            Iterator it = this.f7853q.iterator();
            while (it.hasNext()) {
                ((com.bumptech.glide.load.data.d) it.next()).cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public D3.a d() {
            return ((com.bumptech.glide.load.data.d) this.f7853q.get(0)).d();
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void e(Object obj) {
            if (obj != null) {
                this.f7857u.e(obj);
            } else {
                g();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public void f(com.bumptech.glide.h hVar, com.bumptech.glide.load.data.d.a aVar) {
            this.f7856t = hVar;
            this.f7857u = aVar;
            this.f7858v = (List) this.f7854r.b();
            ((com.bumptech.glide.load.data.d) this.f7853q.get(this.f7855s)).f(hVar, this);
            if (this.f7859w) {
                cancel();
            }
        }
    }

    q(List list, p073f1.e eVar) {
        this.f7851a = list;
        this.f7852b = eVar;
    }

    @Override // J3.n
    public n.a a(Object obj, int i10, int i11, D3.h hVar) {
        n.a aVarA;
        int size = this.f7851a.size();
        ArrayList arrayList = new ArrayList(size);
        D3.f fVar = null;
        for (int i12 = 0; i12 < size; i12++) {
            n nVar = (n) this.f7851a.get(i12);
            if (nVar.b(obj) && (aVarA = nVar.a(obj, i10, i11, hVar)) != null) {
                fVar = aVarA.f7844a;
                arrayList.add(aVarA.f7846c);
            }
        }
        if (arrayList.isEmpty() || fVar == null) {
            return null;
        }
        return new n.a(fVar, new a(arrayList, this.f7852b));
    }

    @Override // J3.n
    public boolean b(Object obj) {
        Iterator it = this.f7851a.iterator();
        while (it.hasNext()) {
            if (((n) it.next()).b(obj)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.f7851a.toArray()) + '}';
    }
}
