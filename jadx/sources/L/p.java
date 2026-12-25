package L;

import Na.AbstractC1190k;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class p extends AbstractC1190k implements J.d {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final d f8438r;

    public p(d dVar) {
        this.f8438r = dVar;
    }

    @Override // Na.AbstractC1181b
    public int b() {
        return this.f8438r.size();
    }

    @Override // Na.AbstractC1181b, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return this.f8438r.containsKey(obj);
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new q(this.f8438r.v());
    }
}
