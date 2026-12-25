package Sb;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class l implements Iterator {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Iterator f16331q;

    public l(Iterator it) {
        this.f16331q = it;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Map.Entry next() {
        Map.Entry entry = (Map.Entry) this.f16331q.next();
        entry.getValue();
        return entry;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f16331q.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        this.f16331q.remove();
    }
}
