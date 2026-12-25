package p069eb;

import p026bb.n;
import p125ib.k;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f34638a;

    public b(Object obj) {
        this.f34638a = obj;
    }

    @Override // p069eb.d, p069eb.c
    public Object a(Object obj, k kVar) {
        n.g(kVar, "property");
        return this.f34638a;
    }

    @Override // p069eb.d
    public void b(Object obj, k kVar, Object obj2) {
        n.g(kVar, "property");
        Object obj3 = this.f34638a;
        if (d(kVar, obj3, obj2)) {
            this.f34638a = obj2;
            c(kVar, obj3, obj2);
        }
    }

    protected void c(k kVar, Object obj, Object obj2) {
        n.g(kVar, "property");
    }

    protected boolean d(k kVar, Object obj, Object obj2) {
        n.g(kVar, "property");
        return true;
    }

    public String toString() {
        return "ObservableProperty(value=" + this.f34638a + ')';
    }
}
