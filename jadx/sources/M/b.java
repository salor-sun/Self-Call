package M;

import J.g;
import L.d;
import Na.AbstractC1190k;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class b extends AbstractC1190k implements g {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final a f9258u = new a(null);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f9259v = 8;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final b f9260w;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Object f9261r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Object f9262s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final d f9263t;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final g a() {
            return b.f9260w;
        }

        private a() {
        }
    }

    static {
        N.c cVar = N.c.f11065a;
        f9260w = new b(cVar, cVar, d.f8415t.a());
    }

    public b(Object obj, Object obj2, d dVar) {
        this.f9261r = obj;
        this.f9262s = obj2;
        this.f9263t = dVar;
    }

    @Override // java.util.Collection, java.util.Set, J.g
    public g add(Object obj) {
        if (this.f9263t.containsKey(obj)) {
            return this;
        }
        if (isEmpty()) {
            return new b(obj, obj, this.f9263t.x(obj, new M.a()));
        }
        Object obj2 = this.f9262s;
        Object obj3 = this.f9263t.get(obj2);
        n.d(obj3);
        return new b(this.f9261r, obj, this.f9263t.x(obj2, ((M.a) obj3).e(obj)).x(obj, new M.a(obj2)));
    }

    @Override // Na.AbstractC1181b
    public int b() {
        return this.f9263t.size();
    }

    @Override // Na.AbstractC1181b, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return this.f9263t.containsKey(obj);
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new c(this.f9261r, this.f9263t);
    }

    @Override // java.util.Collection, java.util.Set, J.g
    public g remove(Object obj) {
        M.a aVar = (M.a) this.f9263t.get(obj);
        if (aVar == null) {
            return this;
        }
        d dVarY = this.f9263t.y(obj);
        if (aVar.b()) {
            Object obj2 = dVarY.get(aVar.d());
            n.d(obj2);
            dVarY = dVarY.x(aVar.d(), ((M.a) obj2).e(aVar.c()));
        }
        if (aVar.a()) {
            Object obj3 = dVarY.get(aVar.c());
            n.d(obj3);
            dVarY = dVarY.x(aVar.c(), ((M.a) obj3).f(aVar.d()));
        }
        return new b(!aVar.b() ? aVar.c() : this.f9261r, !aVar.a() ? aVar.d() : this.f9262s, dVarY);
    }
}
