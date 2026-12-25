package O;

import G.D;
import G.J;
import G.R0;
import G.h2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class k extends L.d implements R0 {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final b f11795w = new b(null);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f11796x = 8;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final k f11797y;

    public static final class a extends L.f implements R0.a {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private k f11798w;

        public a(k kVar) {
            super(kVar);
            this.f11798w = kVar;
        }

        @Override // L.f, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsKey(Object obj) {
            if (obj instanceof D) {
                return t((D) obj);
            }
            return false;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsValue(Object obj) {
            if (obj instanceof h2) {
                return v((h2) obj);
            }
            return false;
        }

        @Override // L.f, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object get(Object obj) {
            if (obj instanceof D) {
                return w((D) obj);
            }
            return null;
        }

        @Override // java.util.Map
        public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
            return !(obj instanceof D) ? obj2 : x((D) obj, (h2) obj2);
        }

        @Override // L.f, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object remove(Object obj) {
            if (obj instanceof D) {
                return y((D) obj);
            }
            return null;
        }

        @Override // L.f
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public k build() {
            k kVar;
            if (m() == this.f11798w.v()) {
                kVar = this.f11798w;
            } else {
                q(new N.e());
                kVar = new k(m(), size());
            }
            this.f11798w = kVar;
            return kVar;
        }

        public /* bridge */ boolean t(D d10) {
            return super.containsKey(d10);
        }

        public /* bridge */ boolean v(h2 h2Var) {
            return super.containsValue(h2Var);
        }

        public /* bridge */ h2 w(D d10) {
            return (h2) super.get(d10);
        }

        public /* bridge */ h2 x(D d10, h2 h2Var) {
            return (h2) super.getOrDefault(d10, h2Var);
        }

        public /* bridge */ h2 y(D d10) {
            return (h2) super.remove(d10);
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final k a() {
            return k.f11797y;
        }

        private b() {
        }
    }

    static {
        L.t tVarA = L.t.f8440e.a();
        p026bb.n.e(tVarA, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<androidx.compose.runtime.CompositionLocal<kotlin.Any?>, androidx.compose.runtime.ValueHolder<kotlin.Any?>>");
        f11797y = new k(tVarA, 0);
    }

    public k(L.t tVar, int i10) {
        super(tVar, i10);
    }

    @Override // L.d
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public a builder() {
        return new a(this);
    }

    public /* bridge */ boolean B(D d10) {
        return super.containsKey(d10);
    }

    public /* bridge */ boolean C(h2 h2Var) {
        return super.containsValue(h2Var);
    }

    public /* bridge */ h2 E(D d10) {
        return (h2) super.get(d10);
    }

    public /* bridge */ h2 F(D d10, h2 h2Var) {
        return (h2) super.getOrDefault(d10, h2Var);
    }

    @Override // G.I
    public Object a(D d10) {
        return J.b(this, d10);
    }

    @Override // L.d, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof D) {
            return B((D) obj);
        }
        return false;
    }

    @Override // Na.AbstractC1185f, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof h2) {
            return C((h2) obj);
        }
        return false;
    }

    @Override // L.d, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (obj instanceof D) {
            return E((D) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof D) ? obj2 : F((D) obj, (h2) obj2);
    }

    @Override // G.R0
    public R0 j(D d10, h2 h2Var) {
        L.t.b bVarP = v().P(d10.hashCode(), d10, h2Var, 0);
        return bVarP == null ? this : new k(bVarP.a(), size() + bVarP.b());
    }
}
