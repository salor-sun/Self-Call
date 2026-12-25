package L;

import Na.AbstractC1188i;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class f extends AbstractC1188i implements J.f.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private d f8423q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private N.e f8424r = new N.e();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private t f8425s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Object f8426t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f8427u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f8428v;

    public f(d dVar) {
        this.f8423q = dVar;
        this.f8425s = this.f8423q.v();
        this.f8428v = this.f8423q.size();
    }

    @Override // Na.AbstractC1188i
    public Set a() {
        return new h(this);
    }

    @Override // Na.AbstractC1188i
    public Set b() {
        return new j(this);
    }

    @Override // Na.AbstractC1188i
    public int c() {
        return this.f8428v;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        t tVarA = t.f8440e.a();
        p026bb.n.e(tVarA, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        this.f8425s = tVarA;
        r(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return this.f8425s.k(obj != null ? obj.hashCode() : 0, obj, 0);
    }

    @Override // Na.AbstractC1188i
    public Collection d() {
        return new l(this);
    }

    @Override // J.f.a
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public d build() {
        d dVar;
        if (this.f8425s == this.f8423q.v()) {
            dVar = this.f8423q;
        } else {
            this.f8424r = new N.e();
            dVar = new d(this.f8425s, size());
        }
        this.f8423q = dVar;
        return dVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        return this.f8425s.o(obj != null ? obj.hashCode() : 0, obj, 0);
    }

    public final int i() {
        return this.f8427u;
    }

    public final t m() {
        return this.f8425s;
    }

    public final N.e n() {
        return this.f8424r;
    }

    public final void o(int i10) {
        this.f8427u = i10;
    }

    public final void p(Object obj) {
        this.f8426t = obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        this.f8426t = null;
        this.f8425s = this.f8425s.D(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        return this.f8426t;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map map) {
        d dVarBuild = map instanceof d ? (d) map : null;
        if (dVarBuild == null) {
            f fVar = map instanceof f ? (f) map : null;
            dVarBuild = fVar != null ? fVar.build() : null;
        }
        if (dVarBuild == null) {
            super.putAll(map);
            return;
        }
        N.b bVar = new N.b(0, 1, null);
        int size = size();
        t tVar = this.f8425s;
        t tVarV = dVarBuild.v();
        p026bb.n.e(tVarV, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        this.f8425s = tVar.E(tVarV, 0, bVar, this);
        int size2 = (dVarBuild.size() + size) - bVar.a();
        if (size != size2) {
            r(size2);
        }
    }

    protected final void q(N.e eVar) {
        this.f8424r = eVar;
    }

    public void r(int i10) {
        this.f8428v = i10;
        this.f8427u++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        this.f8426t = null;
        t tVarG = this.f8425s.G(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (tVarG == null) {
            tVarG = t.f8440e.a();
            p026bb.n.e(tVarG, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        }
        this.f8425s = tVarG;
        return this.f8426t;
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int size = size();
        t tVarH = this.f8425s.H(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (tVarH == null) {
            tVarH = t.f8440e.a();
            p026bb.n.e(tVarH, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        }
        this.f8425s = tVarH;
        return size != size();
    }
}
