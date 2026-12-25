package L;

import Na.AbstractC1181b;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class r extends AbstractC1181b implements J.b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final d f8439q;

    public r(d dVar) {
        this.f8439q = dVar;
    }

    @Override // Na.AbstractC1181b
    public int b() {
        return this.f8439q.size();
    }

    @Override // Na.AbstractC1181b, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return this.f8439q.containsValue(obj);
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new s(this.f8439q.v());
    }
}
