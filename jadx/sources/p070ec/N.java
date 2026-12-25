package p070ec;

import Lb.c;
import Nb.d;
import Nb.h;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p251rb.h0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f34673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f34674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h0 f34675c;

    public static final class a extends N {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final c f34676d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final a f34677e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Qb.b f34678f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final c.EnumC0143c f34679g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f34680h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final boolean f34681i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(c cVar, d dVar, h hVar, h0 h0Var, a aVar) {
            super(dVar, hVar, h0Var, null);
            n.g(cVar, "classProto");
            n.g(dVar, "nameResolver");
            n.g(hVar, "typeTable");
            this.f34676d = cVar;
            this.f34677e = aVar;
            this.f34678f = L.a(dVar, cVar.I0());
            c.EnumC0143c enumC0143c = (c.EnumC0143c) Nb.b.f11711f.d(cVar.H0());
            this.f34679g = enumC0143c == null ? c.EnumC0143c.CLASS : enumC0143c;
            Boolean boolD = Nb.b.f11712g.d(cVar.H0());
            n.f(boolD, "get(...)");
            this.f34680h = boolD.booleanValue();
            Boolean boolD2 = Nb.b.f11713h.d(cVar.H0());
            n.f(boolD2, "get(...)");
            this.f34681i = boolD2.booleanValue();
        }

        @Override // p070ec.N
        public Qb.c a() {
            return this.f34678f.a();
        }

        public final Qb.b e() {
            return this.f34678f;
        }

        public final c f() {
            return this.f34676d;
        }

        public final c.EnumC0143c g() {
            return this.f34679g;
        }

        public final a h() {
            return this.f34677e;
        }

        public final boolean i() {
            return this.f34680h;
        }
    }

    public static final class b extends N {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Qb.c f34682d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Qb.c cVar, d dVar, h hVar, h0 h0Var) {
            super(dVar, hVar, h0Var, null);
            n.g(cVar, "fqName");
            n.g(dVar, "nameResolver");
            n.g(hVar, "typeTable");
            this.f34682d = cVar;
        }

        @Override // p070ec.N
        public Qb.c a() {
            return this.f34682d;
        }
    }

    public /* synthetic */ N(d dVar, h hVar, h0 h0Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(dVar, hVar, h0Var);
    }

    public abstract Qb.c a();

    public final d b() {
        return this.f34673a;
    }

    public final h0 c() {
        return this.f34675c;
    }

    public final h d() {
        return this.f34674b;
    }

    public String toString() {
        return getClass().getSimpleName() + ": " + a();
    }

    private N(d dVar, h hVar, h0 h0Var) {
        this.f34673a = dVar;
        this.f34674b = hVar;
        this.f34675c = h0Var;
    }
}
