package Q;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class U extends S implements Iterator, p040cb.a {
    public U(H h10, Iterator it) {
        super(h10, it);
    }

    @Override // java.util.Iterator
    public Object next() {
        Map.Entry entryN = n();
        if (entryN == null) {
            throw new IllegalStateException();
        }
        d();
        return entryN.getValue();
    }
}
