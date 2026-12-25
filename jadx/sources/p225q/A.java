package p225q;

import java.util.Map;
import p040cb.a;

/* JADX INFO: loaded from: classes.dex */
final class A implements Map.Entry, a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Object f41636q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Object f41637r;

    public A(Object obj, Object obj2) {
        this.f41636q = obj;
        this.f41637r = obj2;
    }

    @Override // java.util.Map.Entry
    public Object getKey() {
        return this.f41636q;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return this.f41637r;
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
