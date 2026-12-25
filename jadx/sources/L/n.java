package L;

import Na.AbstractC1190k;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class n extends AbstractC1190k implements J.d {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final d f8437r;

    public n(d dVar) {
        this.f8437r = dVar;
    }

    @Override // Na.AbstractC1181b
    public int b() {
        return this.f8437r.size();
    }

    @Override // Na.AbstractC1181b, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            return o((Map.Entry) obj);
        }
        return false;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new o(this.f8437r.v());
    }

    public boolean o(Map.Entry entry) {
        if (entry == null) {
            return false;
        }
        Object obj = this.f8437r.get(entry.getKey());
        if (obj != null) {
            return p026bb.n.c(obj, entry.getValue());
        }
        return entry.getValue() == null && this.f8437r.containsKey(entry.getKey());
    }
}
