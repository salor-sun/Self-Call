package p105h5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p132j4.l;

/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final D f37141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LinkedHashMap f37142b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f37143c = 0;

    public m(D d10) {
        this.f37141a = d10;
    }

    private int g(Object obj) {
        if (obj == null) {
            return 0;
        }
        return this.f37141a.a(obj);
    }

    public synchronized boolean a(Object obj) {
        return this.f37142b.containsKey(obj);
    }

    public synchronized Object b(Object obj) {
        return this.f37142b.get(obj);
    }

    public synchronized int c() {
        return this.f37142b.size();
    }

    public synchronized Object d() {
        return this.f37142b.isEmpty() ? null : this.f37142b.keySet().iterator().next();
    }

    public synchronized ArrayList e(l lVar) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList(this.f37142b.entrySet().size());
            for (Map.Entry entry : this.f37142b.entrySet()) {
                if (lVar == null || lVar.apply(entry.getKey())) {
                    arrayList.add(entry);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public synchronized int f() {
        return this.f37143c;
    }

    public synchronized Object h(Object obj, Object obj2) {
        Object objRemove;
        objRemove = this.f37142b.remove(obj);
        this.f37143c -= g(objRemove);
        this.f37142b.put(obj, obj2);
        this.f37143c += g(obj2);
        return objRemove;
    }

    public synchronized Object i(Object obj) {
        Object objRemove;
        objRemove = this.f37142b.remove(obj);
        this.f37143c -= g(objRemove);
        return objRemove;
    }

    public synchronized ArrayList j(l lVar) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            Iterator it = this.f37142b.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (lVar == null || lVar.apply(entry.getKey())) {
                    arrayList.add(entry.getValue());
                    this.f37143c -= g(entry.getValue());
                    it.remove();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public synchronized void k() {
        if (this.f37142b.isEmpty()) {
            this.f37143c = 0;
        }
    }
}
