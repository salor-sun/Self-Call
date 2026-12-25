package p239r;

import java.util.LinkedHashMap;
import java.util.Set;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedHashMap f42289a;

    public c(int i10, float f10) {
        this.f42289a = new LinkedHashMap(i10, f10, true);
    }

    public final Object a(Object obj) {
        n.g(obj, "key");
        return this.f42289a.get(obj);
    }

    public final Set b() {
        Set setEntrySet = this.f42289a.entrySet();
        n.f(setEntrySet, "<get-entries>(...)");
        return setEntrySet;
    }

    public final boolean c() {
        return this.f42289a.isEmpty();
    }

    public final Object d(Object obj, Object obj2) {
        n.g(obj, "key");
        n.g(obj2, "value");
        return this.f42289a.put(obj, obj2);
    }

    public final Object e(Object obj) {
        n.g(obj, "key");
        return this.f42289a.remove(obj);
    }
}
