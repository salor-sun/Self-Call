package E5;

import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class b implements p073f1.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object[] f4574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4575b;

    public b(int i10) {
        this.f4574a = new Object[i10];
    }

    @Override // p073f1.e
    public synchronized boolean a(Object obj) {
        n.g(obj, "instance");
        int i10 = this.f4575b;
        Object[] objArr = this.f4574a;
        if (i10 == objArr.length) {
            return false;
        }
        objArr[i10] = obj;
        this.f4575b = i10 + 1;
        return true;
    }

    @Override // p073f1.e
    public synchronized Object b() {
        int i10 = this.f4575b;
        if (i10 == 0) {
            return null;
        }
        int i11 = i10 - 1;
        this.f4575b = i11;
        Object obj = this.f4574a[i11];
        n.e(obj, "null cannot be cast to non-null type T of com.facebook.react.common.ClearableSynchronizedPool");
        this.f4574a[i11] = null;
        return obj;
    }

    public final synchronized void c() {
        try {
            int i10 = this.f4575b;
            for (int i11 = 0; i11 < i10; i11++) {
                this.f4574a[i11] = null;
            }
            this.f4575b = 0;
        } catch (Throwable th) {
            throw th;
        }
    }
}
