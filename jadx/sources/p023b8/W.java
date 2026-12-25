package p023b8;

import java.util.Iterator;
import p009a8.l;

/* JADX INFO: loaded from: classes2.dex */
abstract class W implements Iterator {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final Iterator f27178q;

    W(Iterator it) {
        this.f27178q = (Iterator) l.j(it);
    }

    abstract Object a(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f27178q.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return a(this.f27178q.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f27178q.remove();
    }
}
