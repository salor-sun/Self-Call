package L;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class b implements Map.Entry, p040cb.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Object f8411q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Object f8412r;

    public b(Object obj, Object obj2) {
        this.f8411q = obj;
        this.f8412r = obj2;
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        Map.Entry entry = obj instanceof Map.Entry ? (Map.Entry) obj : null;
        return entry != null && p026bb.n.c(entry.getKey(), getKey()) && p026bb.n.c(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public Object getKey() {
        return this.f8411q;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return this.f8412r;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        Object key = getKey();
        int iHashCode = key != null ? key.hashCode() : 0;
        Object value = getValue();
        return iHashCode ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getKey());
        sb2.append('=');
        sb2.append(getValue());
        return sb2.toString();
    }
}
