package U3;

import D3.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f17360a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f17361b = new HashMap();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f17362a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Class f17363b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final j f17364c;

        public a(Class cls, Class cls2, j jVar) {
            this.f17362a = cls;
            this.f17363b = cls2;
            this.f17364c = jVar;
        }

        public boolean a(Class cls, Class cls2) {
            return this.f17362a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f17363b);
        }
    }

    private synchronized List c(String str) {
        List arrayList;
        try {
            if (!this.f17360a.contains(str)) {
                this.f17360a.add(str);
            }
            arrayList = (List) this.f17361b.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.f17361b.put(str, arrayList);
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public synchronized void a(String str, j jVar, Class cls, Class cls2) {
        c(str).add(new a(cls, cls2, jVar));
    }

    public synchronized List b(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = this.f17360a.iterator();
        while (it.hasNext()) {
            List<a> list = (List) this.f17361b.get((String) it.next());
            if (list != null) {
                for (a aVar : list) {
                    if (aVar.a(cls, cls2)) {
                        arrayList.add(aVar.f17364c);
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized List d(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = this.f17360a.iterator();
        while (it.hasNext()) {
            List<a> list = (List) this.f17361b.get((String) it.next());
            if (list != null) {
                for (a aVar : list) {
                    if (aVar.a(cls, cls2) && !arrayList.contains(aVar.f17363b)) {
                        arrayList.add(aVar.f17363b);
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized void e(String str, j jVar, Class cls, Class cls2) {
        c(str).add(0, new a(cls, cls2, jVar));
    }

    public synchronized void f(List list) {
        try {
            ArrayList<String> arrayList = new ArrayList(this.f17360a);
            this.f17360a.clear();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.f17360a.add((String) it.next());
            }
            for (String str : arrayList) {
                if (!list.contains(str)) {
                    this.f17360a.add(str);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
