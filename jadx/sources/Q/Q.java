package Q;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class Q extends S implements Iterator, p040cb.a {

    public static final class a implements Map.Entry, cb.e.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Object f13175q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private Object f13176r;

        a() {
            Map.Entry entryI = Q.this.i();
            p026bb.n.d(entryI);
            this.f13175q = entryI.getKey();
            Map.Entry entryI2 = Q.this.i();
            p026bb.n.d(entryI2);
            this.f13176r = entryI2.getValue();
        }

        public void a(Object obj) {
            this.f13176r = obj;
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f13175q;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f13176r;
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            Q q10 = Q.this;
            if (q10.m().i() != ((S) q10).f13180s) {
                throw new ConcurrentModificationException();
            }
            Object value = getValue();
            q10.m().put(getKey(), obj);
            a(obj);
            return value;
        }
    }

    public Q(H h10, Iterator it) {
        super(h10, it);
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Map.Entry next() {
        d();
        if (i() != null) {
            return new a();
        }
        throw new IllegalStateException();
    }
}
