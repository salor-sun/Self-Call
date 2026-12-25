package Z3;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f19522a = new LinkedHashMap(100, 0.75f, true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f19523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f19524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f19525d;

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f19526a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f19527b;

        a(Object obj, int i10) {
            this.f19526a = obj;
            this.f19527b = i10;
        }
    }

    public h(long j10) {
        this.f19523b = j10;
        this.f19524c = j10;
    }

    private void f() {
        m(this.f19524c);
    }

    public void b() {
        m(0L);
    }

    public synchronized Object g(Object obj) {
        a aVar;
        aVar = (a) this.f19522a.get(obj);
        return aVar != null ? aVar.f19526a : null;
    }

    public synchronized long h() {
        return this.f19524c;
    }

    protected int i(Object obj) {
        return 1;
    }

    public synchronized Object k(Object obj, Object obj2) {
        int i10 = i(obj2);
        long j10 = i10;
        if (j10 >= this.f19524c) {
            j(obj, obj2);
            return null;
        }
        if (obj2 != null) {
            this.f19525d += j10;
        }
        a aVar = (a) this.f19522a.put(obj, obj2 == null ? null : new a(obj2, i10));
        if (aVar != null) {
            this.f19525d -= (long) aVar.f19527b;
            if (!aVar.f19526a.equals(obj2)) {
                j(obj, aVar.f19526a);
            }
        }
        f();
        return aVar != null ? aVar.f19526a : null;
    }

    public synchronized Object l(Object obj) {
        a aVar = (a) this.f19522a.remove(obj);
        if (aVar == null) {
            return null;
        }
        this.f19525d -= (long) aVar.f19527b;
        return aVar.f19526a;
    }

    protected synchronized void m(long j10) {
        while (this.f19525d > j10) {
            Iterator it = this.f19522a.entrySet().iterator();
            Map.Entry entry = (Map.Entry) it.next();
            a aVar = (a) entry.getValue();
            this.f19525d -= (long) aVar.f19527b;
            Object key = entry.getKey();
            it.remove();
            j(key, aVar.f19526a);
        }
    }

    protected void j(Object obj, Object obj2) {
    }
}
