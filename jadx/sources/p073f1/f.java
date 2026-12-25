package p073f1;

import androidx.core.util.Pools$SimplePool;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public class f extends Pools$SimplePool {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f35164c;

    public f(int i10) {
        super(i10);
        this.f35164c = new Object();
    }

    @Override // androidx.core.util.Pools$SimplePool, p073f1.e
    public boolean a(Object obj) {
        boolean zA;
        n.g(obj, "instance");
        synchronized (this.f35164c) {
            zA = super.a(obj);
        }
        return zA;
    }

    @Override // androidx.core.util.Pools$SimplePool, p073f1.e
    public Object b() {
        Object objB;
        synchronized (this.f35164c) {
            objB = super.b();
        }
        return objB;
    }
}
