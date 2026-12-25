package Na;

import java.util.AbstractCollection;
import java.util.Collection;

/* JADX INFO: renamed from: Na.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1186g extends AbstractCollection implements Collection, p040cb.b {
    protected AbstractC1186g() {
    }

    public abstract int a();

    @Override // java.util.AbstractCollection, java.util.Collection
    public final /* bridge */ int size() {
        return a();
    }
}
