package J3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f7847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f7848b;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f7849a = new HashMap();

        /* JADX INFO: renamed from: J3.p$a$a, reason: collision with other inner class name */
        private static class C0117a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final List f7850a;

            public C0117a(List list) {
                this.f7850a = list;
            }
        }

        a() {
        }

        public void a() {
            this.f7849a.clear();
        }

        public List b(Class cls) {
            C0117a c0117a = (C0117a) this.f7849a.get(cls);
            if (c0117a == null) {
                return null;
            }
            return c0117a.f7850a;
        }

        public void c(Class cls, List list) {
            if (((C0117a) this.f7849a.put(cls, new C0117a(list))) == null) {
                return;
            }
            throw new IllegalStateException("Already cached loaders for model: " + cls);
        }
    }

    public p(p073f1.e eVar) {
        this(new r(eVar));
    }

    private static Class b(Object obj) {
        return obj.getClass();
    }

    private synchronized List e(Class cls) {
        List listB;
        listB = this.f7848b.b(cls);
        if (listB == null) {
            listB = Collections.unmodifiableList(this.f7847a.e(cls));
            this.f7848b.c(cls, listB);
        }
        return listB;
    }

    private void h(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((o) it.next()).e();
        }
    }

    public synchronized void a(Class cls, Class cls2, o oVar) {
        this.f7847a.b(cls, cls2, oVar);
        this.f7848b.a();
    }

    public synchronized List c(Class cls) {
        return this.f7847a.g(cls);
    }

    public List d(Object obj) {
        List listE = e(b(obj));
        if (listE.isEmpty()) {
            throw new com.bumptech.glide.i.c(obj);
        }
        int size = listE.size();
        List arrayList = Collections.EMPTY_LIST;
        boolean z10 = true;
        for (int i10 = 0; i10 < size; i10++) {
            n nVar = (n) listE.get(i10);
            if (nVar.b(obj)) {
                if (z10) {
                    arrayList = new ArrayList(size - i10);
                    z10 = false;
                }
                arrayList.add(nVar);
            }
        }
        if (arrayList.isEmpty()) {
            throw new com.bumptech.glide.i.c(obj, listE);
        }
        return arrayList;
    }

    public synchronized void f(Class cls, Class cls2, o oVar) {
        this.f7847a.i(cls, cls2, oVar);
        this.f7848b.a();
    }

    public synchronized void g(Class cls, Class cls2, o oVar) {
        h(this.f7847a.k(cls, cls2, oVar));
        this.f7848b.a();
    }

    private p(r rVar) {
        this.f7848b = new a();
        this.f7847a = rVar;
    }
}
