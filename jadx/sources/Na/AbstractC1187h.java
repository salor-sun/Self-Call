package Na;

import java.util.AbstractList;
import java.util.List;

/* JADX INFO: renamed from: Na.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1187h extends AbstractList implements List, p040cb.d {
    protected AbstractC1187h() {
    }

    public abstract int a();

    public abstract Object b(int i10);

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ Object remove(int i10) {
        return b(i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return a();
    }
}
