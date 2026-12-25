package Wb;

import Na.AbstractC1199u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p126ic.AbstractC2530d0;
import p126ic.B0;
import p126ic.D0;
import p126ic.N0;
import p126ic.S;
import p126ic.V;
import p126ic.W;
import p126ic.r0;
import p251rb.AbstractC2950y;
import p251rb.H;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;
import p251rb.m0;

/* JADX INFO: loaded from: classes2.dex */
public final class s extends g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f18276b = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final g a(S s10) {
            p026bb.n.g(s10, "argumentType");
            if (W.a(s10)) {
                return null;
            }
            S type = s10;
            int i10 = 0;
            while (p209ob.i.d0(type)) {
                type = ((B0) AbstractC1199u.I0(type.S0())).getType();
                p026bb.n.f(type, "getType(...)");
                i10++;
            }
            InterfaceC2934h interfaceC2934hR = type.U0().r();
            if (interfaceC2934hR instanceof InterfaceC2931e) {
                Qb.b bVarN = Yb.e.n(interfaceC2934hR);
                return bVarN == null ? new s(new b.a(s10)) : new s(bVarN, i10);
            }
            if (interfaceC2934hR instanceof m0) {
                return new s(Qb.b.f13822d.c(ob.o.a.f40925b.m()), 0);
            }
            return null;
        }

        private a() {
        }
    }

    public static abstract class b {

        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final S f18277a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(S s10) {
                super(null);
                p026bb.n.g(s10, "type");
                this.f18277a = s10;
            }

            public final S a() {
                return this.f18277a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && p026bb.n.c(this.f18277a, ((a) obj).f18277a);
            }

            public int hashCode() {
                return this.f18277a.hashCode();
            }

            public String toString() {
                return "LocalClass(type=" + this.f18277a + ')';
            }
        }

        /* JADX INFO: renamed from: Wb.s$b$b, reason: collision with other inner class name */
        public static final class C0267b extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final f f18278a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0267b(f fVar) {
                super(null);
                p026bb.n.g(fVar, "value");
                this.f18278a = fVar;
            }

            public final int a() {
                return this.f18278a.c();
            }

            public final Qb.b b() {
                return this.f18278a.d();
            }

            public final f c() {
                return this.f18278a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0267b) && p026bb.n.c(this.f18278a, ((C0267b) obj).f18278a);
            }

            public int hashCode() {
                return this.f18278a.hashCode();
            }

            public String toString() {
                return "NormalClass(value=" + this.f18278a + ')';
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(b bVar) {
        super(bVar);
        p026bb.n.g(bVar, "value");
    }

    @Override // Wb.g
    public S a(H h10) {
        p026bb.n.g(h10, "module");
        r0 r0VarK = r0.f37907r.k();
        InterfaceC2931e interfaceC2931eF = h10.p().F();
        p026bb.n.f(interfaceC2931eF, "getKClass(...)");
        return V.h(r0VarK, interfaceC2931eF, AbstractC1199u.e(new D0(c(h10))));
    }

    public final S c(H h10) {
        p026bb.n.g(h10, "module");
        b bVar = (b) b();
        if (bVar instanceof b.a) {
            return ((b.a) b()).a();
        }
        if (!(bVar instanceof b.C0267b)) {
            throw new Ma.n();
        }
        f fVarC = ((b.C0267b) b()).c();
        Qb.b bVarA = fVarC.a();
        int iB = fVarC.b();
        InterfaceC2931e interfaceC2931eB = AbstractC2950y.b(h10, bVarA);
        if (interfaceC2931eB == null) {
            return p154kc.l.d(p154kc.k.f38696x, bVarA.toString(), String.valueOf(iB));
        }
        AbstractC2530d0 abstractC2530d0R = interfaceC2931eB.r();
        p026bb.n.f(abstractC2530d0R, "getDefaultType(...)");
        S sD = p196nc.d.D(abstractC2530d0R);
        for (int i10 = 0; i10 < iB; i10++) {
            sD = h10.p().m(N0.INVARIANT, sD);
            p026bb.n.f(sD, "getArrayType(...)");
        }
        return sD;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public s(f fVar) {
        this(new b.C0267b(fVar));
        p026bb.n.g(fVar, "value");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public s(Qb.b bVar, int i10) {
        this(new f(bVar, i10));
        p026bb.n.g(bVar, "classId");
    }
}
