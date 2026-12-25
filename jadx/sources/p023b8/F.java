package p023b8;

import java.util.AbstractCollection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p009a8.l;
import p009a8.q;

/* JADX INFO: loaded from: classes2.dex */
public abstract class F {

    private static class a extends AbstractC1920c {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        transient q f27139w;

        a(Map map, q qVar) {
            super(map);
            this.f27139w = (q) l.j(qVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p023b8.AbstractC1921d
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public List r() {
            return (List) this.f27139w.get();
        }

        @Override // p023b8.AbstractC1923f
        Map d() {
            return t();
        }

        @Override // p023b8.AbstractC1923f
        Set f() {
            return u();
        }
    }

    static abstract class b extends AbstractCollection {
        b() {
        }

        abstract D a();

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            a().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return a().b(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return a().remove(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return a().size();
        }
    }

    static boolean a(D d10, Object obj) {
        if (obj == d10) {
            return true;
        }
        if (obj instanceof D) {
            return d10.asMap().equals(((D) obj).asMap());
        }
        return false;
    }

    public static InterfaceC1942z b(Map map, q qVar) {
        return new a(map, qVar);
    }
}
