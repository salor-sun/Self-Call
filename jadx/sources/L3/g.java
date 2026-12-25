package L3;

import F3.v;
import Z3.k;

/* JADX INFO: loaded from: classes.dex */
public class g implements v {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected final Object f8553q;

    public g(Object obj) {
        this.f8553q = k.d(obj);
    }

    @Override // F3.v
    public final int a() {
        return 1;
    }

    @Override // F3.v
    public Class b() {
        return this.f8553q.getClass();
    }

    @Override // F3.v
    public final Object get() {
        return this.f8553q;
    }

    @Override // F3.v
    public void recycle() {
    }
}
