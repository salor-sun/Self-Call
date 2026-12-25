package Na;

import java.util.AbstractSet;
import java.util.Set;

/* JADX INFO: renamed from: Na.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1189j extends AbstractSet implements Set, p040cb.f {
    protected AbstractC1189j() {
    }

    public abstract int a();

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return a();
    }
}
