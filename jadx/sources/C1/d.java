package C1;

import Ma.D;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f2395a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f2396b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f2397c = new LinkedHashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f2398d;

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                p199o1.b.a(autoCloseable);
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    public final void d(String str, AutoCloseable autoCloseable) {
        AutoCloseable autoCloseable2;
        n.g(str, "key");
        n.g(autoCloseable, "closeable");
        if (this.f2398d) {
            f(autoCloseable);
            return;
        }
        synchronized (this.f2395a) {
            autoCloseable2 = (AutoCloseable) this.f2396b.put(str, autoCloseable);
        }
        f(autoCloseable2);
    }

    public final void e() {
        if (this.f2398d) {
            return;
        }
        this.f2398d = true;
        synchronized (this.f2395a) {
            try {
                Iterator it = this.f2396b.values().iterator();
                while (it.hasNext()) {
                    f((AutoCloseable) it.next());
                }
                Iterator it2 = this.f2397c.iterator();
                while (it2.hasNext()) {
                    f((AutoCloseable) it2.next());
                }
                this.f2397c.clear();
                D d10 = D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final AutoCloseable g(String str) {
        AutoCloseable autoCloseable;
        n.g(str, "key");
        synchronized (this.f2395a) {
            autoCloseable = (AutoCloseable) this.f2396b.get(str);
        }
        return autoCloseable;
    }
}
