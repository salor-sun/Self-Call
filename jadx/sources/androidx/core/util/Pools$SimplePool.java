package androidx.core.util;

import p026bb.n;
import p073f1.e;

/* JADX INFO: loaded from: classes.dex */
public class Pools$SimplePool implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object[] f23346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f23347b;

    public Pools$SimplePool(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f23346a = new Object[i10];
    }

    private final boolean c(Object obj) {
        int i10 = this.f23347b;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f23346a[i11] == obj) {
                return true;
            }
        }
        return false;
    }

    @Override // p073f1.e
    public boolean a(Object obj) {
        n.g(obj, "instance");
        if (c(obj)) {
            throw new IllegalStateException("Already in the pool!");
        }
        int i10 = this.f23347b;
        Object[] objArr = this.f23346a;
        if (i10 >= objArr.length) {
            return false;
        }
        objArr[i10] = obj;
        this.f23347b = i10 + 1;
        return true;
    }

    @Override // p073f1.e
    public Object b() {
        int i10 = this.f23347b;
        if (i10 <= 0) {
            return null;
        }
        int i11 = i10 - 1;
        Object obj = this.f23346a[i11];
        n.e(obj, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
        this.f23346a[i11] = null;
        this.f23347b--;
        return obj;
    }
}
