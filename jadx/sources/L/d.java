package L;

import Na.AbstractC1185f;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public class d extends AbstractC1185f implements J.f {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final a f8415t = new a(null);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f8416u = 8;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final d f8417v = new d(t.f8440e.a(), 0);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final t f8418r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f8419s;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final d a() {
            d dVar = d.f8417v;
            p026bb.n.e(dVar, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf>");
            return dVar;
        }

        private a() {
        }
    }

    public d(t tVar, int i10) {
        this.f8418r = tVar;
        this.f8419s = i10;
    }

    private final J.d s() {
        return new n(this);
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.f8418r.k(obj != null ? obj.hashCode() : 0, obj, 0);
    }

    @Override // Na.AbstractC1185f
    public final Set d() {
        return s();
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return this.f8418r.o(obj != null ? obj.hashCode() : 0, obj, 0);
    }

    @Override // Na.AbstractC1185f
    public int i() {
        return this.f8419s;
    }

    @Override // J.f
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public f builder() {
        return new f(this);
    }

    @Override // Na.AbstractC1185f
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public J.d g() {
        return new p(this);
    }

    public final t v() {
        return this.f8418r;
    }

    @Override // Na.AbstractC1185f
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public J.b m() {
        return new r(this);
    }

    public d x(Object obj, Object obj2) {
        t.b bVarP = this.f8418r.P(obj != null ? obj.hashCode() : 0, obj, obj2, 0);
        return bVarP == null ? this : new d(bVarP.a(), size() + bVarP.b());
    }

    public d y(Object obj) {
        t tVarQ = this.f8418r.Q(obj != null ? obj.hashCode() : 0, obj, 0);
        if (this.f8418r == tVarQ) {
            return this;
        }
        return tVarQ == null ? f8415t.a() : new d(tVarQ, size() - 1);
    }
}
