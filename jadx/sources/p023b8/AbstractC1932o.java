package p023b8;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: b8.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1932o extends AbstractC1933p implements Map {
    protected AbstractC1932o() {
    }

    @Override // java.util.Map
    public void clear() {
        g().clear();
    }

    public boolean containsKey(Object obj) {
        return g().containsKey(obj);
    }

    public Set entrySet() {
        return g().entrySet();
    }

    protected abstract Map g();

    public Object get(Object obj) {
        return g().get(obj);
    }

    protected boolean h(Object obj) {
        return C.b(this, obj);
    }

    public boolean isEmpty() {
        return g().isEmpty();
    }

    public Set keySet() {
        return g().keySet();
    }

    protected boolean m(Object obj) {
        return C.c(this, obj);
    }

    protected int n() {
        return U.d(entrySet());
    }

    @Override // java.util.Map
    public Object put(Object obj, Object obj2) {
        return g().put(obj, obj2);
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        g().putAll(map);
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        return g().remove(obj);
    }

    public int size() {
        return g().size();
    }

    @Override // java.util.Map
    public Collection values() {
        return g().values();
    }
}
