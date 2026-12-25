package M;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public class c implements Iterator, p040cb.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Object f9264q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Map f9265r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f9266s;

    public c(Object obj, Map map) {
        this.f9264q = obj;
        this.f9265r = map;
    }

    private final void a() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f9266s < this.f9265r.size();
    }

    @Override // java.util.Iterator
    public Object next() {
        a();
        Object obj = this.f9264q;
        this.f9266s++;
        Object obj2 = this.f9265r.get(obj);
        if (obj2 != null) {
            this.f9264q = ((a) obj2).c();
            return obj;
        }
        throw new ConcurrentModificationException("Hash code of an element (" + obj + ") has changed after it was added to the persistent set.");
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
