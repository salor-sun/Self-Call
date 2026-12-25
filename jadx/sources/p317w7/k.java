package p317w7;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class k extends i {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final i f44968v = new k(new Object[0], 0);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final transient Object[] f44969t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final transient int f44970u;

    k(Object[] objArr, int i10) {
        this.f44969t = objArr;
        this.f44970u = i10;
    }

    @Override // p317w7.d
    final Object[] a() {
        return this.f44969t;
    }

    @Override // p317w7.d
    final int b() {
        return 0;
    }

    @Override // p317w7.d
    final int f() {
        return this.f44970u;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        s.b(i10, this.f44970u, "index");
        Object obj = this.f44969t[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // p317w7.i, p317w7.d
    final int j(Object[] objArr, int i10) {
        Object[] objArr2 = this.f44969t;
        int i11 = this.f44970u;
        System.arraycopy(objArr2, 0, objArr, 0, i11);
        return i11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f44970u;
    }
}
