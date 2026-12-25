package p245r5;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class u implements A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f42405a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f42406b = new k();

    private Object b(Object obj) {
        if (obj == null) {
            return obj;
        }
        synchronized (this) {
            this.f42405a.remove(obj);
        }
        return obj;
    }

    @Override // p245r5.A
    public Object get(int i10) {
        return b(this.f42406b.a(i10));
    }

    @Override // p245r5.A
    public Object pop() {
        return b(this.f42406b.f());
    }

    @Override // p245r5.A
    public void put(Object obj) {
        boolean zAdd;
        synchronized (this) {
            zAdd = this.f42405a.add(obj);
        }
        if (zAdd) {
            this.f42406b.e(a(obj), obj);
        }
    }
}
