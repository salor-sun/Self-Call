package J3;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final c f7860e = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final n f7861f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f7862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f7863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f7864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p073f1.e f7865d;

    private static class a implements n {
        a() {
        }

        @Override // J3.n
        public n.a a(Object obj, int i10, int i11, D3.h hVar) {
            return null;
        }

        @Override // J3.n
        public boolean b(Object obj) {
            return false;
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f7866a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Class f7867b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final o f7868c;

        public b(Class cls, Class cls2, o oVar) {
            this.f7866a = cls;
            this.f7867b = cls2;
            this.f7868c = oVar;
        }

        public boolean a(Class cls) {
            return this.f7866a.isAssignableFrom(cls);
        }

        public boolean b(Class cls, Class cls2) {
            return a(cls) && this.f7867b.isAssignableFrom(cls2);
        }
    }

    static class c {
        c() {
        }

        public q a(List list, p073f1.e eVar) {
            return new q(list, eVar);
        }
    }

    public r(p073f1.e eVar) {
        this(eVar, f7860e);
    }

    private void a(Class cls, Class cls2, o oVar, boolean z10) {
        b bVar = new b(cls, cls2, oVar);
        List list = this.f7862a;
        list.add(z10 ? list.size() : 0, bVar);
    }

    private n c(b bVar) {
        return (n) Z3.k.d(bVar.f7868c.c(this));
    }

    private static n f() {
        return f7861f;
    }

    private o h(b bVar) {
        return bVar.f7868c;
    }

    synchronized void b(Class cls, Class cls2, o oVar) {
        a(cls, cls2, oVar, true);
    }

    public synchronized n d(Class cls, Class cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z10 = false;
            for (b bVar : this.f7862a) {
                if (this.f7864c.contains(bVar)) {
                    z10 = true;
                } else if (bVar.b(cls, cls2)) {
                    this.f7864c.add(bVar);
                    arrayList.add(c(bVar));
                    this.f7864c.remove(bVar);
                }
            }
            if (arrayList.size() > 1) {
                return this.f7863b.a(arrayList, this.f7865d);
            }
            if (arrayList.size() == 1) {
                return (n) arrayList.get(0);
            }
            if (!z10) {
                throw new com.bumptech.glide.i.c(cls, cls2);
            }
            return f();
        } catch (Throwable th) {
            this.f7864c.clear();
            throw th;
        }
    }

    synchronized List e(Class cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (b bVar : this.f7862a) {
                if (!this.f7864c.contains(bVar) && bVar.a(cls)) {
                    this.f7864c.add(bVar);
                    arrayList.add(c(bVar));
                    this.f7864c.remove(bVar);
                }
            }
        } catch (Throwable th) {
            this.f7864c.clear();
            throw th;
        }
        return arrayList;
    }

    synchronized List g(Class cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (b bVar : this.f7862a) {
            if (!arrayList.contains(bVar.f7867b) && bVar.a(cls)) {
                arrayList.add(bVar.f7867b);
            }
        }
        return arrayList;
    }

    synchronized void i(Class cls, Class cls2, o oVar) {
        a(cls, cls2, oVar, false);
    }

    synchronized List j(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = this.f7862a.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (bVar.b(cls, cls2)) {
                it.remove();
                arrayList.add(h(bVar));
            }
        }
        return arrayList;
    }

    synchronized List k(Class cls, Class cls2, o oVar) {
        List listJ;
        listJ = j(cls, cls2);
        b(cls, cls2, oVar);
        return listJ;
    }

    r(p073f1.e eVar, c cVar) {
        this.f7862a = new ArrayList();
        this.f7864c = new HashSet();
        this.f7865d = eVar;
        this.f7863b = cVar;
    }
}
