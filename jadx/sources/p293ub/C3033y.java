package p293ub;

import Na.AbstractC1199u;
import Qb.f;
import Ub.i;
import Yb.e;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p027bc.k;
import p027bc.t;
import p126ic.AbstractC2530d0;
import p126ic.C;
import p126ic.C2557u;
import p126ic.C2560x;
import p126ic.E0;
import p126ic.G0;
import p126ic.J0;
import p126ic.N0;
import p126ic.S;
import p126ic.V;
import p126ic.v0;
import p140jc.g;
import p251rb.AbstractC2946u;
import p251rb.E;
import p251rb.EnumC2932f;
import p251rb.InterfaceC2930d;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2939m;
import p251rb.InterfaceC2941o;
import p251rb.c0;
import p251rb.h0;
import p251rb.m0;
import p251rb.r0;
import p265sb.h;

/* JADX INFO: renamed from: ub.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3033y extends z {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final z f44072r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final G0 f44073s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private G0 f44074t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private List f44075u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private List f44076v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private v0 f44077w;

    /* JADX INFO: renamed from: ub.y$a */
    class a implements Function1 {
        a() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean c(m0 m0Var) {
            return Boolean.valueOf(!m0Var.W());
        }
    }

    /* JADX INFO: renamed from: ub.y$b */
    class b implements Function1 {
        b() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC2530d0 c(AbstractC2530d0 abstractC2530d0) {
            return C3033y.this.T0(abstractC2530d0);
        }
    }

    public C3033y(z zVar, G0 g10) {
        this.f44072r = zVar;
        this.f44073s = g10;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0051  */
    /* JADX WARN: Code duplicated, block: B:35:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x005b  */
    private static /* synthetic */ void J0(int i10) {
        String str = (i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6 || i10 == 8 || i10 == 10 || i10 == 13 || i10 == 23) ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[(i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6 || i10 == 8 || i10 == 10 || i10 == 13 || i10 == 23) ? 3 : 2];
        if (i10 == 2) {
            objArr[0] = "typeArguments";
        } else if (i10 == 3) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i10 == 5) {
            objArr[0] = "typeSubstitution";
        } else if (i10 == 6) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i10 == 8) {
            objArr[0] = "typeArguments";
        } else if (i10 == 10) {
            objArr[0] = "typeSubstitution";
        } else if (i10 == 13) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i10 != 23) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
        } else {
            objArr[0] = "substitutor";
        }
        switch (i10) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 10:
            case 13:
            case 23:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 7:
            case 9:
            case 11:
                objArr[1] = "getMemberScope";
                break;
            case 12:
            case 14:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 15:
                objArr[1] = "getStaticScope";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                objArr[1] = "getDefaultType";
                break;
            case 17:
                objArr[1] = "getContextReceivers";
                break;
            case 18:
                objArr[1] = "getConstructors";
                break;
            case 19:
                objArr[1] = "getAnnotations";
                break;
            case 20:
                objArr[1] = "getName";
                break;
            case 21:
                objArr[1] = "getOriginal";
                break;
            case 22:
                objArr[1] = "getContainingDeclaration";
                break;
            case 24:
                objArr[1] = "substitute";
                break;
            case 25:
                objArr[1] = "getKind";
                break;
            case 26:
                objArr[1] = "getModality";
                break;
            case 27:
                objArr[1] = "getVisibility";
                break;
            case 28:
                objArr[1] = "getUnsubstitutedInnerClassesScope";
                break;
            case 29:
                objArr[1] = "getSource";
                break;
            case 30:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 31:
                objArr[1] = "getSealedSubclasses";
                break;
            default:
                objArr[1] = "getTypeConstructor";
                break;
        }
        if (i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6 || i10 == 8 || i10 == 10) {
            objArr[2] = "getMemberScope";
        } else if (i10 == 13) {
            objArr[2] = "getUnsubstitutedMemberScope";
        } else if (i10 == 23) {
            objArr[2] = "substitute";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 2 && i10 != 3 && i10 != 5 && i10 != 6 && i10 != 8 && i10 != 10 && i10 != 13 && i10 != 23) {
            throw new IllegalStateException(str2);
        }
        throw new IllegalArgumentException(str2);
    }

    private G0 R0() {
        if (this.f44074t == null) {
            if (this.f44073s.k()) {
                this.f44074t = this.f44073s;
            } else {
                List listB = this.f44072r.n().b();
                this.f44075u = new ArrayList(listB.size());
                this.f44074t = C.b(listB, this.f44073s.j(), this, this.f44075u);
                this.f44076v = AbstractC1199u.f0(this.f44075u, new a());
            }
        }
        return this.f44074t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AbstractC2530d0 T0(AbstractC2530d0 abstractC2530d0) {
        return (abstractC2530d0 == null || this.f44073s.k()) ? abstractC2530d0 : (AbstractC2530d0) R0().p(abstractC2530d0, N0.INVARIANT);
    }

    @Override // p251rb.InterfaceC2931e
    public Collection E() {
        Collection collectionE = this.f44072r.E();
        if (collectionE == null) {
            J0(31);
        }
        return collectionE;
    }

    @Override // p251rb.InterfaceC2935i
    public boolean F() {
        return this.f44072r.F();
    }

    @Override // p251rb.InterfaceC2931e
    public InterfaceC2930d J() {
        return this.f44072r.J();
    }

    @Override // p251rb.InterfaceC2931e
    public boolean P0() {
        return this.f44072r.P0();
    }

    @Override // p251rb.InterfaceC2931e
    public c0 Q0() {
        throw new UnsupportedOperationException();
    }

    @Override // p251rb.j0
    /* JADX INFO: renamed from: S0, reason: merged with bridge method [inline-methods] */
    public InterfaceC2931e c(G0 g10) {
        if (g10 == null) {
            J0(23);
        }
        return g10.k() ? this : new C3033y(this, G0.h(g10.j(), R0().j()));
    }

    @Override // p251rb.InterfaceC2939m
    public Object U(InterfaceC2941o interfaceC2941o, Object obj) {
        return interfaceC2941o.h(this, obj);
    }

    @Override // p251rb.InterfaceC2931e
    public k Y() {
        k kVarY = this.f44072r.Y();
        if (kVarY == null) {
            J0(28);
        }
        return kVarY;
    }

    @Override // p251rb.InterfaceC2931e
    public r0 Z() {
        r0 r0VarZ = this.f44072r.Z();
        if (r0VarZ == null) {
            return null;
        }
        return r0VarZ.b(new b());
    }

    @Override // p251rb.InterfaceC2931e, p251rb.InterfaceC2940n, p251rb.InterfaceC2939m
    public InterfaceC2939m b() {
        InterfaceC2939m interfaceC2939mB = this.f44072r.b();
        if (interfaceC2939mB == null) {
            J0(22);
        }
        return interfaceC2939mB;
    }

    @Override // p251rb.InterfaceC2931e
    public k b0() {
        k kVarX0 = x0(e.r(i.g(this.f44072r)));
        if (kVarX0 == null) {
            J0(12);
        }
        return kVarX0;
    }

    @Override // p251rb.D
    public boolean c0() {
        return this.f44072r.c0();
    }

    @Override // p251rb.InterfaceC2931e
    public List d0() {
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            J0(17);
        }
        return list;
    }

    @Override // p251rb.InterfaceC2931e
    public k e0(E0 e10) {
        if (e10 == null) {
            J0(10);
        }
        k kVarM0 = m0(e10, e.r(i.g(this)));
        if (kVarM0 == null) {
            J0(11);
        }
        return kVarM0;
    }

    @Override // p251rb.InterfaceC2931e
    public boolean f0() {
        return this.f44072r.f0();
    }

    @Override // p251rb.InterfaceC2931e, p251rb.D, p251rb.InterfaceC2943q
    public AbstractC2946u g() {
        AbstractC2946u abstractC2946uG = this.f44072r.g();
        if (abstractC2946uG == null) {
            J0(27);
        }
        return abstractC2946uG;
    }

    @Override // p265sb.a
    public h getAnnotations() {
        h annotations = this.f44072r.getAnnotations();
        if (annotations == null) {
            J0(19);
        }
        return annotations;
    }

    @Override // p251rb.J
    public f getName() {
        f name = this.f44072r.getName();
        if (name == null) {
            J0(20);
        }
        return name;
    }

    @Override // p251rb.InterfaceC2931e
    public Collection i() {
        Collection<InterfaceC2930d> collectionI = this.f44072r.i();
        ArrayList arrayList = new ArrayList(collectionI.size());
        for (InterfaceC2930d interfaceC2930d : collectionI) {
            arrayList.add(((InterfaceC2930d) interfaceC2930d.A().p(interfaceC2930d.a()).d(interfaceC2930d.w()).s(interfaceC2930d.g()).h(interfaceC2930d.l()).m(false).build()).c(R0()));
        }
        return arrayList;
    }

    @Override // p251rb.InterfaceC2931e
    public boolean j0() {
        return this.f44072r.j0();
    }

    @Override // p251rb.InterfaceC2931e
    public EnumC2932f l() {
        EnumC2932f enumC2932fL = this.f44072r.l();
        if (enumC2932fL == null) {
            J0(25);
        }
        return enumC2932fL;
    }

    @Override // p251rb.InterfaceC2942p
    public h0 m() {
        h0 h0Var = h0.f42540a;
        if (h0Var == null) {
            J0(29);
        }
        return h0Var;
    }

    @Override // p293ub.z
    public k m0(E0 e10, g gVar) {
        if (e10 == null) {
            J0(5);
        }
        if (gVar == null) {
            J0(6);
        }
        k kVarM0 = this.f44072r.m0(e10, gVar);
        if (!this.f44073s.k()) {
            return new t(kVarM0, R0());
        }
        if (kVarM0 == null) {
            J0(7);
        }
        return kVarM0;
    }

    @Override // p251rb.InterfaceC2934h
    public v0 n() {
        v0 v0VarN = this.f44072r.n();
        if (this.f44073s.k()) {
            if (v0VarN == null) {
                J0(0);
            }
            return v0VarN;
        }
        if (this.f44077w == null) {
            G0 g0R0 = R0();
            Collection collectionM = v0VarN.m();
            ArrayList arrayList = new ArrayList(collectionM.size());
            Iterator it = collectionM.iterator();
            while (it.hasNext()) {
                arrayList.add(g0R0.p((S) it.next(), N0.INVARIANT));
            }
            this.f44077w = new C2557u(this, this.f44075u, arrayList, p112hc.f.f37333e);
        }
        v0 v0Var = this.f44077w;
        if (v0Var == null) {
            J0(1);
        }
        return v0Var;
    }

    @Override // p251rb.D
    public boolean o0() {
        return this.f44072r.o0();
    }

    @Override // p251rb.InterfaceC2931e
    public k q0() {
        k kVarQ0 = this.f44072r.q0();
        if (kVarQ0 == null) {
            J0(15);
        }
        return kVarQ0;
    }

    @Override // p251rb.InterfaceC2931e, p251rb.InterfaceC2934h
    public AbstractC2530d0 r() {
        AbstractC2530d0 abstractC2530d0M = V.m(C2560x.f37939a.a(getAnnotations(), null, null), n(), J0.g(n().b()), false, b0());
        if (abstractC2530d0M == null) {
            J0(16);
        }
        return abstractC2530d0M;
    }

    @Override // p251rb.InterfaceC2931e
    public InterfaceC2931e r0() {
        return this.f44072r.r0();
    }

    @Override // p251rb.InterfaceC2931e, p251rb.InterfaceC2935i
    public List u() {
        R0();
        List list = this.f44076v;
        if (list == null) {
            J0(30);
        }
        return list;
    }

    @Override // p251rb.D
    public boolean v() {
        return this.f44072r.v();
    }

    @Override // p251rb.InterfaceC2931e, p251rb.D
    public E w() {
        E eW = this.f44072r.w();
        if (eW == null) {
            J0(26);
        }
        return eW;
    }

    @Override // p251rb.InterfaceC2931e
    public boolean x() {
        return this.f44072r.x();
    }

    @Override // p293ub.z
    public k x0(g gVar) {
        if (gVar == null) {
            J0(13);
        }
        k kVarX0 = this.f44072r.x0(gVar);
        if (!this.f44073s.k()) {
            return new t(kVarX0, R0());
        }
        if (kVarX0 == null) {
            J0(14);
        }
        return kVarX0;
    }

    @Override // p251rb.InterfaceC2931e
    public boolean z() {
        return this.f44072r.z();
    }

    @Override // p251rb.InterfaceC2939m
    public InterfaceC2931e a() {
        InterfaceC2931e interfaceC2931eA = this.f44072r.a();
        if (interfaceC2931eA == null) {
            J0(21);
        }
        return interfaceC2931eA;
    }
}
