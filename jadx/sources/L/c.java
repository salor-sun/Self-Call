package L;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class c extends b implements Map.Entry, cb.e.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final i f8413s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Object f8414t;

    public c(i iVar, Object obj, Object obj2) {
        super(obj, obj2);
        this.f8413s = iVar;
        this.f8414t = obj2;
    }

    public void a(Object obj) {
        this.f8414t = obj;
    }

    @Override // L.b, java.util.Map.Entry
    public Object getValue() {
        return this.f8414t;
    }

    @Override // L.b, java.util.Map.Entry
    public Object setValue(Object obj) {
        Object value = getValue();
        a(obj);
        this.f8413s.b(getKey(), obj);
        return value;
    }
}
