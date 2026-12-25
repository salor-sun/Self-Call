package G3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f6297a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f6298b = new HashMap();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f6299a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f6300b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        a f6301c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        a f6302d;

        a() {
            this(null);
        }

        public void a(Object obj) {
            if (this.f6300b == null) {
                this.f6300b = new ArrayList();
            }
            this.f6300b.add(obj);
        }

        public Object b() {
            int iC = c();
            if (iC > 0) {
                return this.f6300b.remove(iC - 1);
            }
            return null;
        }

        public int c() {
            List list = this.f6300b;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        a(Object obj) {
            this.f6302d = this;
            this.f6301c = this;
            this.f6299a = obj;
        }
    }

    g() {
    }

    private void b(a aVar) {
        e(aVar);
        a aVar2 = this.f6297a;
        aVar.f6302d = aVar2;
        aVar.f6301c = aVar2.f6301c;
        g(aVar);
    }

    private void c(a aVar) {
        e(aVar);
        a aVar2 = this.f6297a;
        aVar.f6302d = aVar2.f6302d;
        aVar.f6301c = aVar2;
        g(aVar);
    }

    private static void e(a aVar) {
        a aVar2 = aVar.f6302d;
        aVar2.f6301c = aVar.f6301c;
        aVar.f6301c.f6302d = aVar2;
    }

    private static void g(a aVar) {
        aVar.f6301c.f6302d = aVar;
        aVar.f6302d.f6301c = aVar;
    }

    public Object a(l lVar) {
        a aVar = (a) this.f6298b.get(lVar);
        if (aVar == null) {
            aVar = new a(lVar);
            this.f6298b.put(lVar, aVar);
        } else {
            lVar.a();
        }
        b(aVar);
        return aVar.b();
    }

    public void d(l lVar, Object obj) {
        a aVar = (a) this.f6298b.get(lVar);
        if (aVar == null) {
            aVar = new a(lVar);
            c(aVar);
            this.f6298b.put(lVar, aVar);
        } else {
            lVar.a();
        }
        aVar.a(obj);
    }

    public Object f() {
        for (a aVar = this.f6297a.f6302d; !aVar.equals(this.f6297a); aVar = aVar.f6302d) {
            Object objB = aVar.b();
            if (objB != null) {
                return objB;
            }
            e(aVar);
            this.f6298b.remove(aVar.f6299a);
            ((l) aVar.f6299a).a();
        }
        return null;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("GroupedLinkedMap( ");
        a aVar = this.f6297a.f6301c;
        boolean z10 = false;
        while (!aVar.equals(this.f6297a)) {
            sb2.append('{');
            sb2.append(aVar.f6299a);
            sb2.append(':');
            sb2.append(aVar.c());
            sb2.append("}, ");
            aVar = aVar.f6301c;
            z10 = true;
        }
        if (z10) {
            sb2.delete(sb2.length() - 2, sb2.length());
        }
        sb2.append(" )");
        return sb2.toString();
    }
}
