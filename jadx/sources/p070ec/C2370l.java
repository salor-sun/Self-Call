package p070ec;

import Lb.c;
import Lb.u;
import Lb.x;
import Na.X;
import Nb.d;
import Nb.h;
import Nb.i;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p098gc.C2450m;
import p209ob.o;
import p251rb.InterfaceC2931e;
import p251rb.N;
import p251rb.T;
import p251rb.h0;

/* JADX INFO: renamed from: ec.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2370l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f34734c = new b(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set f34735d = X.c(Qb.b.f13822d.c(o.a.f40929d.m()));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2372n f34736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1 f34737b;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ec.l$a */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Qb.b f34738a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C2367i f34739b;

        public a(Qb.b bVar, C2367i c2367i) {
            n.g(bVar, "classId");
            this.f34738a = bVar;
            this.f34739b = c2367i;
        }

        public final C2367i a() {
            return this.f34739b;
        }

        public final Qb.b b() {
            return this.f34738a;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && n.c(this.f34738a, ((a) obj).f34738a);
        }

        public int hashCode() {
            return this.f34738a.hashCode();
        }
    }

    /* JADX INFO: renamed from: ec.l$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Set a() {
            return C2370l.f34735d;
        }

        private b() {
        }
    }

    public C2370l(C2372n c2372n) {
        n.g(c2372n, "components");
        this.f34736a = c2372n;
        this.f34737b = c2372n.u().e(new C2369k(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC2931e c(C2370l c2370l, a aVar) {
        n.g(aVar, "key");
        return c2370l.d(aVar);
    }

    private final InterfaceC2931e d(a aVar) {
        Object next;
        C2374p c2374pA;
        N n10;
        Qb.b bVarB = aVar.b();
        Iterator it = this.f34736a.l().iterator();
        while (it.hasNext()) {
            InterfaceC2931e interfaceC2931eB = ((p279tb.b) it.next()).b(bVarB);
            if (interfaceC2931eB != null) {
                return interfaceC2931eB;
            }
        }
        if (f34735d.contains(bVarB)) {
            return null;
        }
        C2367i c2367iA = aVar.a();
        if (c2367iA == null && (c2367iA = this.f34736a.e().a(bVarB)) == null) {
            return null;
        }
        d dVarA = c2367iA.a();
        c cVarB = c2367iA.b();
        Nb.a aVarC = c2367iA.c();
        h0 h0VarD = c2367iA.d();
        Qb.b bVarE = bVarB.e();
        if (bVarE != null) {
            InterfaceC2931e interfaceC2931eF = f(this, bVarE, null, 2, null);
            C2450m c2450m = interfaceC2931eF instanceof C2450m ? (C2450m) interfaceC2931eF : null;
            if (c2450m == null || !c2450m.r1(bVarB.h())) {
                return null;
            }
            c2374pA = c2450m.k1();
        } else {
            Iterator it2 = T.c(this.f34736a.s(), bVarB.f()).iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                n10 = (N) next;
                if (!(n10 instanceof r)) {
                    break;
                }
            } while (!((r) n10).R0(bVarB.h()));
            N n11 = (N) next;
            if (n11 == null) {
                return null;
            }
            C2372n c2372n = this.f34736a;
            u uVarL1 = cVarB.l1();
            n.f(uVarL1, "getTypeTable(...)");
            h hVar = new h(uVarL1);
            i.a aVar2 = i.f11744b;
            x xVarN1 = cVarB.n1();
            n.f(xVarN1, "getVersionRequirementTable(...)");
            c2374pA = c2372n.a(n11, dVarA, hVar, aVar2.a(xVarN1), aVarC, null);
            aVarC = aVarC;
        }
        return new C2450m(c2374pA, cVarB, dVarA, aVarC, h0VarD);
    }

    public static /* synthetic */ InterfaceC2931e f(C2370l c2370l, Qb.b bVar, C2367i c2367i, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            c2367i = null;
        }
        return c2370l.e(bVar, c2367i);
    }

    public final InterfaceC2931e e(Qb.b bVar, C2367i c2367i) {
        n.g(bVar, "classId");
        return (InterfaceC2931e) this.f34737b.c(new a(bVar, c2367i));
    }
}
