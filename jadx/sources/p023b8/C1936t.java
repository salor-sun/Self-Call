package p023b8;

import java.io.Serializable;

/* JADX INFO: renamed from: b8.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C1936t extends AbstractC1922e implements Serializable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final Object f27266q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final Object f27267r;

    C1936t(Object obj, Object obj2) {
        this.f27266q = obj;
        this.f27267r = obj2;
    }

    @Override // p023b8.AbstractC1922e, java.util.Map.Entry
    public final Object getKey() {
        return this.f27266q;
    }

    @Override // p023b8.AbstractC1922e, java.util.Map.Entry
    public final Object getValue() {
        return this.f27267r;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }
}
