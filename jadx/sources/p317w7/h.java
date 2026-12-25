package p317w7;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class h extends i {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final transient int f44963t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final transient int f44964u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final /* synthetic */ i f44965v;

    h(i iVar, int i10, int i11) {
        Objects.requireNonNull(iVar);
        this.f44965v = iVar;
        this.f44963t = i10;
        this.f44964u = i11;
    }

    @Override // p317w7.d
    final Object[] a() {
        return this.f44965v.a();
    }

    @Override // p317w7.d
    final int b() {
        return this.f44965v.b() + this.f44963t;
    }

    @Override // p317w7.d
    final int f() {
        return this.f44965v.b() + this.f44963t + this.f44964u;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        s.b(i10, this.f44964u, "index");
        return this.f44965v.get(i10 + this.f44963t);
    }

    @Override // p317w7.i
    /* JADX INFO: renamed from: o */
    public final i subList(int i10, int i11) {
        s.d(i10, i11, this.f44964u);
        int i12 = this.f44963t;
        return this.f44965v.subList(i10 + i12, i11 + i12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f44964u;
    }

    @Override // p317w7.i, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }
}
