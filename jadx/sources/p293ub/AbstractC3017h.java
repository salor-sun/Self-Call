package p293ub;

import Qb.f;
import Ub.g;
import Yb.e;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p027bc.k;
import p027bc.x;
import p112hc.i;
import p112hc.n;
import p126ic.AbstractC2530d0;
import p126ic.AbstractC2553p;
import p126ic.N0;
import p126ic.S;
import p126ic.V;
import p126ic.r0;
import p126ic.v0;
import p154kc.l;
import p251rb.InterfaceC2934h;
import p251rb.InterfaceC2939m;
import p251rb.InterfaceC2941o;
import p251rb.h0;
import p251rb.k0;
import p251rb.m0;
import p265sb.h;

/* JADX INFO: renamed from: ub.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3017h extends AbstractC3023n implements m0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final N0 f43962u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f43963v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final int f43964w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final i f43965x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final i f43966y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final n f43967z;

    /* JADX INFO: renamed from: ub.h$a */
    class a implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ n f43968q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ k0 f43969r;

        a(n nVar, k0 k0Var) {
            this.f43968q = nVar;
            this.f43969r = k0Var;
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public v0 invoke() {
            return new c(AbstractC3017h.this, this.f43968q, this.f43969r);
        }
    }

    /* JADX INFO: renamed from: ub.h$b */
    class b implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ f f43971q;

        /* JADX INFO: renamed from: ub.h$b$a */
        class a implements p012ab.a {
            a() {
            }

            @Override // p012ab.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public k invoke() {
                return x.m("Scope for type parameter " + b.this.f43971q.f(), AbstractC3017h.this.getUpperBounds());
            }
        }

        b(f fVar) {
            this.f43971q = fVar;
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC2530d0 invoke() {
            return V.m(r0.f37907r.k(), AbstractC3017h.this.n(), Collections.EMPTY_LIST, false, new p027bc.i(new a()));
        }
    }

    /* JADX INFO: renamed from: ub.h$c */
    private class c extends AbstractC2553p {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final k0 f43974d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ AbstractC3017h f43975e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AbstractC3017h abstractC3017h, n nVar, k0 k0Var) {
            super(nVar);
            if (nVar == null) {
                I(0);
            }
            this.f43975e = abstractC3017h;
            this.f43974d = k0Var;
        }

        private static /* synthetic */ void I(int i10) {
            String str = (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 8) ? 2 : 3];
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                case 5:
                case 8:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
                    break;
                case 6:
                    objArr[0] = "type";
                    break;
                case 7:
                    objArr[0] = "supertypes";
                    break;
                case 9:
                    objArr[0] = "classifier";
                    break;
                default:
                    objArr[0] = "storageManager";
                    break;
            }
            if (i10 == 1) {
                objArr[1] = "computeSupertypes";
            } else if (i10 == 2) {
                objArr[1] = "getParameters";
            } else if (i10 == 3) {
                objArr[1] = "getDeclarationDescriptor";
            } else if (i10 == 4) {
                objArr[1] = "getBuiltIns";
            } else if (i10 == 5) {
                objArr[1] = "getSupertypeLoopChecker";
            } else if (i10 != 8) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
            } else {
                objArr[1] = "processSupertypesWithoutCycles";
            }
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                case 5:
                case 8:
                    break;
                case 6:
                    objArr[2] = "reportSupertypeLoopError";
                    break;
                case 7:
                    objArr[2] = "processSupertypesWithoutCycles";
                    break;
                case 9:
                    objArr[2] = "isSameClassifier";
                    break;
                default:
                    objArr[2] = "<init>";
                    break;
            }
            String str2 = String.format(str, objArr);
            if (i10 != 1 && i10 != 2 && i10 != 3 && i10 != 4 && i10 != 5 && i10 != 8) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        @Override // p126ic.AbstractC2553p
        protected void A(S s10) {
            if (s10 == null) {
                I(6);
            }
            this.f43975e.R0(s10);
        }

        @Override // p126ic.v0
        public List b() {
            List list = Collections.EMPTY_LIST;
            if (list == null) {
                I(2);
            }
            return list;
        }

        @Override // p126ic.AbstractC2558v
        protected boolean e(InterfaceC2934h interfaceC2934h) {
            if (interfaceC2934h == null) {
                I(9);
            }
            return (interfaceC2934h instanceof m0) && g.f17489a.m(this.f43975e, (m0) interfaceC2934h, true);
        }

        @Override // p126ic.AbstractC2553p
        protected Collection o() {
            List listS0 = this.f43975e.S0();
            if (listS0 == null) {
                I(1);
            }
            return listS0;
        }

        @Override // p126ic.v0
        public p209ob.i p() {
            p209ob.i iVarM = e.m(this.f43975e);
            if (iVarM == null) {
                I(4);
            }
            return iVarM;
        }

        @Override // p126ic.AbstractC2558v, p126ic.v0
        public InterfaceC2934h r() {
            AbstractC3017h abstractC3017h = this.f43975e;
            if (abstractC3017h == null) {
                I(3);
            }
            return abstractC3017h;
        }

        @Override // p126ic.v0
        public boolean s() {
            return true;
        }

        @Override // p126ic.AbstractC2553p
        protected S t() {
            return l.d(p154kc.k.f38637K, new String[0]);
        }

        public String toString() {
            return this.f43975e.getName().toString();
        }

        @Override // p126ic.AbstractC2553p
        protected k0 w() {
            k0 k0Var = this.f43974d;
            if (k0Var == null) {
                I(5);
            }
            return k0Var;
        }

        @Override // p126ic.AbstractC2553p
        protected List y(List list) {
            if (list == null) {
                I(7);
            }
            List listM0 = this.f43975e.M0(list);
            if (listM0 == null) {
                I(8);
            }
            return listM0;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected AbstractC3017h(n nVar, InterfaceC2939m interfaceC2939m, h hVar, f fVar, N0 n10, boolean z10, int i10, h0 h0Var, k0 k0Var) {
        super(interfaceC2939m, hVar, fVar, h0Var);
        if (nVar == null) {
            m0(0);
        }
        if (interfaceC2939m == null) {
            m0(1);
        }
        if (hVar == null) {
            m0(2);
        }
        if (fVar == null) {
            m0(3);
        }
        if (n10 == null) {
            m0(4);
        }
        if (h0Var == null) {
            m0(5);
        }
        if (k0Var == null) {
            m0(6);
        }
        this.f43962u = n10;
        this.f43963v = z10;
        this.f43964w = i10;
        this.f43965x = nVar.c(new a(nVar, k0Var));
        this.f43966y = nVar.c(new b(fVar));
        this.f43967z = nVar;
    }

    private static /* synthetic */ void m0(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 12:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                i11 = 2;
                break;
            case 12:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "containingDeclaration";
                break;
            case 2:
                objArr[0] = "annotations";
                break;
            case 3:
                objArr[0] = "name";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                objArr[0] = "variance";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "supertypeLoopChecker";
                break;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case 12:
                objArr[0] = "bounds";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        switch (i10) {
            case 7:
                objArr[1] = "getVariance";
                break;
            case 8:
                objArr[1] = "getUpperBounds";
                break;
            case 9:
                objArr[1] = "getTypeConstructor";
                break;
            case 10:
                objArr[1] = "getDefaultType";
                break;
            case 11:
                objArr[1] = "getOriginal";
                break;
            case 12:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case 13:
                objArr[1] = "processBoundsWithoutCycles";
                break;
            case 14:
                objArr[1] = "getStorageManager";
                break;
        }
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                break;
            case 12:
                objArr[2] = "processBoundsWithoutCycles";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                throw new IllegalStateException(str2);
            case 12:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // p251rb.m0
    public boolean C() {
        return this.f43963v;
    }

    protected List M0(List list) {
        if (list == null) {
            m0(12);
        }
        if (list == null) {
            m0(13);
        }
        return list;
    }

    @Override // p251rb.m0
    public n R() {
        n nVar = this.f43967z;
        if (nVar == null) {
            m0(14);
        }
        return nVar;
    }

    protected abstract void R0(S s10);

    protected abstract List S0();

    @Override // p251rb.InterfaceC2939m
    public Object U(InterfaceC2941o interfaceC2941o, Object obj) {
        return interfaceC2941o.j(this, obj);
    }

    @Override // p251rb.m0
    public boolean W() {
        return false;
    }

    @Override // p251rb.m0
    public int getIndex() {
        return this.f43964w;
    }

    @Override // p251rb.m0
    public List getUpperBounds() {
        List listM = ((c) n()).m();
        if (listM == null) {
            m0(8);
        }
        return listM;
    }

    @Override // p251rb.m0, p251rb.InterfaceC2934h
    public final v0 n() {
        v0 v0Var = (v0) this.f43965x.invoke();
        if (v0Var == null) {
            m0(9);
        }
        return v0Var;
    }

    @Override // p251rb.m0
    public N0 o() {
        N0 n10 = this.f43962u;
        if (n10 == null) {
            m0(7);
        }
        return n10;
    }

    @Override // p251rb.InterfaceC2934h
    public AbstractC2530d0 r() {
        AbstractC2530d0 abstractC2530d0 = (AbstractC2530d0) this.f43966y.invoke();
        if (abstractC2530d0 == null) {
            m0(10);
        }
        return abstractC2530d0;
    }

    @Override // p293ub.AbstractC3023n, p293ub.AbstractC3022m, p251rb.InterfaceC2939m
    public m0 a() {
        m0 m0Var = (m0) super.a();
        if (m0Var == null) {
            m0(11);
        }
        return m0Var;
    }
}
