package p023b8;

import java.util.Objects;
import p009a8.l;

/* JADX INFO: loaded from: classes2.dex */
class N extends AbstractC1937u {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final AbstractC1937u f27147u = new N(new Object[0], 0);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final transient Object[] f27148s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final transient int f27149t;

    N(Object[] objArr, int i10) {
        this.f27148s = objArr;
        this.f27149t = i10;
    }

    @Override // p023b8.AbstractC1937u, p023b8.AbstractC1935s
    int b(Object[] objArr, int i10) {
        System.arraycopy(this.f27148s, 0, objArr, i10, this.f27149t);
        return i10 + this.f27149t;
    }

    @Override // p023b8.AbstractC1935s
    Object[] f() {
        return this.f27148s;
    }

    @Override // java.util.List
    public Object get(int i10) {
        l.h(i10, this.f27149t);
        Object obj = this.f27148s[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // p023b8.AbstractC1935s
    int j() {
        return this.f27149t;
    }

    @Override // p023b8.AbstractC1935s
    int n() {
        return 0;
    }

    @Override // p023b8.AbstractC1935s
    boolean o() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f27149t;
    }
}
