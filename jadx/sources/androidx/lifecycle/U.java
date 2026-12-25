package androidx.lifecycle;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f24226a = new LinkedHashMap();

    public final void a() {
        Iterator it = this.f24226a.values().iterator();
        while (it.hasNext()) {
            ((S) it.next()).b();
        }
        this.f24226a.clear();
    }

    public final S b(String str) {
        p026bb.n.g(str, "key");
        return (S) this.f24226a.get(str);
    }

    public final Set c() {
        return new HashSet(this.f24226a.keySet());
    }

    public final void d(String str, S s10) {
        p026bb.n.g(str, "key");
        p026bb.n.g(s10, "viewModel");
        S s11 = (S) this.f24226a.put(str, s10);
        if (s11 != null) {
            s11.b();
        }
    }
}
