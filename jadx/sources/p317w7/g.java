package p317w7;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class g extends i {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final transient i f44962t;

    g(i iVar) {
        this.f44962t = iVar;
    }

    private final int z(int i10) {
        return (this.f44962t.size() - 1) - i10;
    }

    @Override // p317w7.i, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f44962t.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i10) {
        i iVar = this.f44962t;
        s.b(i10, iVar.size(), "index");
        return iVar.get(z(i10));
    }

    @Override // p317w7.i, java.util.List
    public final int indexOf(Object obj) {
        int iLastIndexOf = this.f44962t.lastIndexOf(obj);
        if (iLastIndexOf >= 0) {
            return z(iLastIndexOf);
        }
        return -1;
    }

    @Override // p317w7.i, java.util.List
    public final int lastIndexOf(Object obj) {
        int iIndexOf = this.f44962t.indexOf(obj);
        if (iIndexOf >= 0) {
            return z(iIndexOf);
        }
        return -1;
    }

    @Override // p317w7.i
    public final i n() {
        return this.f44962t;
    }

    @Override // p317w7.i
    /* JADX INFO: renamed from: o */
    public final i subList(int i10, int i11) {
        i iVar = this.f44962t;
        s.d(i10, i11, iVar.size());
        return iVar.subList(iVar.size() - i11, iVar.size() - i10).n();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f44962t.size();
    }

    @Override // p317w7.i, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }
}
