package p293ub;

import Qb.f;
import Yb.e;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p041cc.c;
import p041cc.d;
import p126ic.C;
import p126ic.E0;
import p126ic.G0;
import p126ic.N0;
import p126ic.S;
import p251rb.AbstractC2945t;
import p251rb.AbstractC2946u;
import p251rb.E;
import p251rb.InterfaceC2927a;
import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2939m;
import p251rb.InterfaceC2941o;
import p251rb.InterfaceC2948w;
import p251rb.InterfaceC2951z;
import p251rb.Y;
import p251rb.Z;
import p251rb.a0;
import p251rb.b0;
import p251rb.c0;
import p251rb.h0;
import p251rb.t0;
import p265sb.h;
import p266sc.k;

/* JADX INFO: loaded from: classes2.dex */
public class K extends Y implements Z {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private Collection f43879A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final Z f43880B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final InterfaceC2928b.a f43881C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final boolean f43882D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final boolean f43883E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final boolean f43884F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final boolean f43885G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final boolean f43886H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final boolean f43887I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private List f43888J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private c0 f43889K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private c0 f43890L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private List f43891M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private L f43892N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private b0 f43893O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private boolean f43894P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private InterfaceC2948w f43895Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private InterfaceC2948w f43896R;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final E f43897y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private AbstractC2946u f43898z;

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private InterfaceC2939m f43899a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private E f43900b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private AbstractC2946u f43901c;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private InterfaceC2928b.a f43904f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private c0 f43907i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private f f43909k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private S f43910l;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Z f43902d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f43903e = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private E0 f43905g = E0.f37785b;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f43906h = true;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private List f43908j = null;

        public a() {
            this.f43899a = K.this.b();
            this.f43900b = K.this.w();
            this.f43901c = K.this.g();
            this.f43904f = K.this.l();
            this.f43907i = K.this.f43889K;
            this.f43909k = K.this.getName();
            this.f43910l = K.this.getType();
        }

        private static /* synthetic */ void a(int i10) {
            String str = (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 5 || i10 == 7 || i10 == 9 || i10 == 11 || i10 == 19 || i10 == 13 || i10 == 14 || i10 == 16 || i10 == 17) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i10 == 1 || i10 == 2 || i10 == 3 || i10 == 5 || i10 == 7 || i10 == 9 || i10 == 11 || i10 == 19 || i10 == 13 || i10 == 14 || i10 == 16 || i10 == 17) ? 2 : 3];
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case 5:
                case 7:
                case 9:
                case 11:
                case 13:
                case 14:
                case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                case 17:
                case 19:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    objArr[0] = "type";
                    break;
                case 6:
                    objArr[0] = "modality";
                    break;
                case 8:
                    objArr[0] = "visibility";
                    break;
                case 10:
                    objArr[0] = "kind";
                    break;
                case 12:
                    objArr[0] = "typeParameters";
                    break;
                case 15:
                    objArr[0] = "substitution";
                    break;
                case 18:
                    objArr[0] = "name";
                    break;
                default:
                    objArr[0] = "owner";
                    break;
            }
            if (i10 == 1) {
                objArr[1] = "setOwner";
            } else if (i10 == 2) {
                objArr[1] = "setOriginal";
            } else if (i10 == 3) {
                objArr[1] = "setPreserveSourceElement";
            } else if (i10 == 5) {
                objArr[1] = "setReturnType";
            } else if (i10 == 7) {
                objArr[1] = "setModality";
            } else if (i10 == 9) {
                objArr[1] = "setVisibility";
            } else if (i10 == 11) {
                objArr[1] = "setKind";
            } else if (i10 == 19) {
                objArr[1] = "setName";
            } else if (i10 == 13) {
                objArr[1] = "setTypeParameters";
            } else if (i10 == 14) {
                objArr[1] = "setDispatchReceiverParameter";
            } else if (i10 == 16) {
                objArr[1] = "setSubstitution";
            } else if (i10 != 17) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
            } else {
                objArr[1] = "setCopyOverrides";
            }
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case 5:
                case 7:
                case 9:
                case 11:
                case 13:
                case 14:
                case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                case 17:
                case 19:
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    objArr[2] = "setReturnType";
                    break;
                case 6:
                    objArr[2] = "setModality";
                    break;
                case 8:
                    objArr[2] = "setVisibility";
                    break;
                case 10:
                    objArr[2] = "setKind";
                    break;
                case 12:
                    objArr[2] = "setTypeParameters";
                    break;
                case 15:
                    objArr[2] = "setSubstitution";
                    break;
                case 18:
                    objArr[2] = "setName";
                    break;
                default:
                    objArr[2] = "setOwner";
                    break;
            }
            String str2 = String.format(str, objArr);
            if (i10 != 1 && i10 != 2 && i10 != 3 && i10 != 5 && i10 != 7 && i10 != 9 && i10 != 11 && i10 != 19 && i10 != 13 && i10 != 14 && i10 != 16 && i10 != 17) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        public Z n() {
            return K.this.X0(this);
        }

        a0 o() {
            Z z10 = this.f43902d;
            if (z10 == null) {
                return null;
            }
            return z10.h();
        }

        b0 p() {
            Z z10 = this.f43902d;
            if (z10 == null) {
                return null;
            }
            return z10.j();
        }

        public a q(boolean z10) {
            this.f43906h = z10;
            return this;
        }

        public a r(InterfaceC2928b.a aVar) {
            if (aVar == null) {
                a(10);
            }
            this.f43904f = aVar;
            return this;
        }

        public a s(E e10) {
            if (e10 == null) {
                a(6);
            }
            this.f43900b = e10;
            return this;
        }

        public a t(InterfaceC2928b interfaceC2928b) {
            this.f43902d = (Z) interfaceC2928b;
            return this;
        }

        public a u(InterfaceC2939m interfaceC2939m) {
            if (interfaceC2939m == null) {
                a(0);
            }
            this.f43899a = interfaceC2939m;
            return this;
        }

        public a v(E0 e10) {
            if (e10 == null) {
                a(15);
            }
            this.f43905g = e10;
            return this;
        }

        public a w(AbstractC2946u abstractC2946u) {
            if (abstractC2946u == null) {
                a(8);
            }
            this.f43901c = abstractC2946u;
            return this;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected K(InterfaceC2939m interfaceC2939m, Z z10, h hVar, E e10, AbstractC2946u abstractC2946u, boolean z11, f fVar, InterfaceC2928b.a aVar, h0 h0Var, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17) {
        super(interfaceC2939m, hVar, fVar, null, z11, h0Var);
        if (interfaceC2939m == null) {
            m0(0);
        }
        if (hVar == null) {
            m0(1);
        }
        if (e10 == null) {
            m0(2);
        }
        if (abstractC2946u == null) {
            m0(3);
        }
        if (fVar == null) {
            m0(4);
        }
        if (aVar == null) {
            m0(5);
        }
        if (h0Var == null) {
            m0(6);
        }
        this.f43879A = null;
        this.f43888J = Collections.EMPTY_LIST;
        this.f43897y = e10;
        this.f43898z = abstractC2946u;
        this.f43880B = z10 == null ? this : z10;
        this.f43881C = aVar;
        this.f43882D = z12;
        this.f43883E = z13;
        this.f43884F = z14;
        this.f43885G = z15;
        this.f43886H = z16;
        this.f43887I = z17;
    }

    public static K V0(InterfaceC2939m interfaceC2939m, h hVar, E e10, AbstractC2946u abstractC2946u, boolean z10, f fVar, InterfaceC2928b.a aVar, h0 h0Var, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16) {
        if (interfaceC2939m == null) {
            m0(7);
        }
        if (hVar == null) {
            m0(8);
        }
        if (e10 == null) {
            m0(9);
        }
        if (abstractC2946u == null) {
            m0(10);
        }
        if (fVar == null) {
            m0(11);
        }
        if (aVar == null) {
            m0(12);
        }
        if (h0Var == null) {
            m0(13);
        }
        return new K(interfaceC2939m, null, hVar, e10, abstractC2946u, z10, fVar, aVar, h0Var, z11, z12, z13, z14, z15, z16);
    }

    private h0 Z0(boolean z10, Z z11) {
        h0 h0VarM;
        if (z10) {
            if (z11 == null) {
                z11 = a();
            }
            h0VarM = z11.m();
        } else {
            h0VarM = h0.f42540a;
        }
        if (h0VarM == null) {
            m0(28);
        }
        return h0VarM;
    }

    private static InterfaceC2951z a1(G0 g10, Y y10) {
        if (g10 == null) {
            m0(30);
        }
        if (y10 == null) {
            m0(31);
        }
        if (y10.v0() != null) {
            return y10.v0().c(g10);
        }
        return null;
    }

    private static AbstractC2946u f1(AbstractC2946u abstractC2946u, InterfaceC2928b.a aVar) {
        return (aVar == InterfaceC2928b.a.FAKE_OVERRIDE && AbstractC2945t.g(abstractC2946u.f())) ? AbstractC2945t.f42555h : abstractC2946u;
    }

    private static c0 k1(G0 g10, Z z10, c0 c0Var) {
        S sP = g10.p(c0Var.getType(), N0.IN_VARIANCE);
        if (sP == null) {
            return null;
        }
        return new N(z10, new c(z10, sP, ((p041cc.f) c0Var.getValue()).a(), c0Var.getValue()), c0Var.getAnnotations());
    }

    private static c0 l1(G0 g10, Z z10, c0 c0Var) {
        S sP = g10.p(c0Var.getType(), N0.IN_VARIANCE);
        if (sP == null) {
            return null;
        }
        return new N(z10, new d(z10, sP, c0Var.getValue()), c0Var.getAnnotations());
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    private static /* synthetic */ void m0(int i10) {
        String str;
        int i11;
        if (i10 != 28 && i10 != 38 && i10 != 39 && i10 != 41 && i10 != 42) {
            switch (i10) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 28 && i10 != 38 && i10 != 39 && i10 != 41 && i10 != 42) {
            switch (i10) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                    i11 = 2;
                    break;
                default:
                    i11 = 3;
                    break;
            }
        } else {
            i11 = 2;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 8:
                objArr[0] = "annotations";
                break;
            case 2:
            case 9:
                objArr[0] = "modality";
                break;
            case 3:
            case 10:
            case 20:
                objArr[0] = "visibility";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 11:
                objArr[0] = "name";
                break;
            case 5:
            case 12:
            case 35:
                objArr[0] = "kind";
                break;
            case 6:
            case 13:
            case 37:
                objArr[0] = "source";
                break;
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 14:
                objArr[0] = "inType";
                break;
            case 15:
            case 17:
                objArr[0] = "outType";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
            case 18:
                objArr[0] = "typeParameters";
                break;
            case 19:
                objArr[0] = "contextReceiverParameters";
                break;
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 28:
            case 38:
            case 39:
            case 41:
            case 42:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl";
                break;
            case 27:
                objArr[0] = "originalSubstitutor";
                break;
            case 29:
                objArr[0] = "copyConfiguration";
                break;
            case 30:
                objArr[0] = "substitutor";
                break;
            case 31:
                objArr[0] = "accessorDescriptor";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                objArr[0] = "newOwner";
                break;
            case 33:
                objArr[0] = "newModality";
                break;
            case 34:
                objArr[0] = "newVisibility";
                break;
            case 36:
                objArr[0] = "newName";
                break;
            case 40:
                objArr[0] = "overriddenDescriptors";
                break;
        }
        if (i10 == 28) {
            objArr[1] = "getSourceToUseForCopy";
        } else if (i10 == 38) {
            objArr[1] = "getOriginal";
        } else if (i10 == 39) {
            objArr[1] = "getKind";
        } else if (i10 == 41) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i10 != 42) {
            switch (i10) {
                case 21:
                    objArr[1] = "getTypeParameters";
                    break;
                case 22:
                    objArr[1] = "getContextReceiverParameters";
                    break;
                case 23:
                    objArr[1] = "getReturnType";
                    break;
                case 24:
                    objArr[1] = "getModality";
                    break;
                case 25:
                    objArr[1] = "getVisibility";
                    break;
                case 26:
                    objArr[1] = "getAccessors";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl";
                    break;
            }
        } else {
            objArr[1] = "copy";
        }
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
                objArr[2] = "create";
                break;
            case 14:
                objArr[2] = "setInType";
                break;
            case 15:
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
            case 17:
            case 18:
            case 19:
                objArr[2] = "setType";
                break;
            case 20:
                objArr[2] = "setVisibility";
                break;
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 28:
            case 38:
            case 39:
            case 41:
            case 42:
                break;
            case 27:
                objArr[2] = "substitute";
                break;
            case 29:
                objArr[2] = "doSubstitute";
                break;
            case 30:
            case 31:
                objArr[2] = "getSubstitutedInitialSignatureDescriptor";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 40:
                objArr[2] = "setOverriddenDescriptors";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 28 && i10 != 38 && i10 != 39 && i10 != 41 && i10 != 42) {
            switch (i10) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    @Override // p251rb.Z
    public InterfaceC2948w A0() {
        return this.f43895Q;
    }

    @Override // p251rb.Z
    public List B() {
        ArrayList arrayList = new ArrayList(2);
        L l10 = this.f43892N;
        if (l10 != null) {
            arrayList.add(l10);
        }
        b0 b0Var = this.f43893O;
        if (b0Var != null) {
            arrayList.add(b0Var);
        }
        return arrayList;
    }

    @Override // p251rb.InterfaceC2927a
    public List B0() {
        List list = this.f43888J;
        if (list == null) {
            m0(22);
        }
        return list;
    }

    @Override // p251rb.u0
    public boolean C0() {
        return this.f43882D;
    }

    public Object E0(InterfaceC2927a.InterfaceC0567a interfaceC0567a) {
        return null;
    }

    @Override // p251rb.v0
    public boolean H() {
        return this.f43887I;
    }

    @Override // p251rb.InterfaceC2928b
    public void I0(Collection collection) {
        if (collection == null) {
            m0(40);
        }
        this.f43879A = collection;
    }

    @Override // p293ub.X, p251rb.InterfaceC2927a
    public c0 Q() {
        return this.f43889K;
    }

    @Override // p293ub.X, p251rb.InterfaceC2927a
    public c0 T() {
        return this.f43890L;
    }

    @Override // p251rb.InterfaceC2939m
    public Object U(InterfaceC2941o interfaceC2941o, Object obj) {
        return interfaceC2941o.f(this, obj);
    }

    @Override // p251rb.InterfaceC2928b
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public Z O(InterfaceC2939m interfaceC2939m, E e10, AbstractC2946u abstractC2946u, InterfaceC2928b.a aVar, boolean z10) {
        Z zN = e1().u(interfaceC2939m).t(null).s(e10).w(abstractC2946u).r(aVar).q(z10).n();
        if (zN == null) {
            m0(42);
        }
        return zN;
    }

    @Override // p251rb.Z
    public InterfaceC2948w V() {
        return this.f43896R;
    }

    protected K W0(InterfaceC2939m interfaceC2939m, E e10, AbstractC2946u abstractC2946u, Z z10, InterfaceC2928b.a aVar, f fVar, h0 h0Var) {
        if (interfaceC2939m == null) {
            m0(32);
        }
        if (e10 == null) {
            m0(33);
        }
        if (abstractC2946u == null) {
            m0(34);
        }
        if (aVar == null) {
            m0(35);
        }
        if (fVar == null) {
            m0(36);
        }
        if (h0Var == null) {
            m0(37);
        }
        return new K(interfaceC2939m, z10, getAnnotations(), e10, abstractC2946u, S(), fVar, aVar, h0Var, C0(), g0(), o0(), c0(), v(), H());
    }

    protected Z X0(a aVar) {
        c0 c0Var;
        p012ab.a aVar2;
        if (aVar == null) {
            m0(29);
        }
        K kW0 = W0(aVar.f43899a, aVar.f43900b, aVar.f43901c, aVar.f43902d, aVar.f43904f, aVar.f43909k, Z0(aVar.f43903e, aVar.f43902d));
        List typeParameters = aVar.f43908j == null ? getTypeParameters() : aVar.f43908j;
        ArrayList arrayList = new ArrayList(typeParameters.size());
        G0 g0B = C.b(typeParameters, aVar.f43905g, kW0, arrayList);
        S s10 = aVar.f43910l;
        S sP = g0B.p(s10, N0.OUT_VARIANCE);
        if (sP == null) {
            return null;
        }
        S sP2 = g0B.p(s10, N0.IN_VARIANCE);
        if (sP2 != null) {
            kW0.g1(sP2);
        }
        c0 c0Var2 = aVar.f43907i;
        if (c0Var2 != null) {
            c0 c0VarC = c0Var2.c(g0B);
            if (c0VarC == null) {
                return null;
            }
            c0Var = c0VarC;
        } else {
            c0Var = null;
        }
        c0 c0Var3 = this.f43890L;
        c0 c0VarL1 = c0Var3 != null ? l1(g0B, kW0, c0Var3) : null;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = this.f43888J.iterator();
        while (it.hasNext()) {
            c0 c0VarK1 = k1(g0B, kW0, (c0) it.next());
            if (c0VarK1 != null) {
                arrayList2.add(c0VarK1);
            }
        }
        kW0.i1(sP, arrayList, c0Var, c0VarL1, arrayList2);
        L l10 = this.f43892N == null ? null : new L(kW0, this.f43892N.getAnnotations(), aVar.f43900b, f1(this.f43892N.g(), aVar.f43904f), this.f43892N.L(), this.f43892N.v(), this.f43892N.z(), aVar.f43904f, aVar.o(), h0.f42540a);
        if (l10 != null) {
            S sE = this.f43892N.e();
            l10.T0(a1(g0B, this.f43892N));
            l10.W0(sE != null ? g0B.p(sE, N0.OUT_VARIANCE) : null);
        }
        M m10 = this.f43893O == null ? null : new M(kW0, this.f43893O.getAnnotations(), aVar.f43900b, f1(this.f43893O.g(), aVar.f43904f), this.f43893O.L(), this.f43893O.v(), this.f43893O.z(), aVar.f43904f, aVar.p(), h0.f42540a);
        if (m10 != null) {
            List listW0 = AbstractC3027s.W0(m10, this.f43893O.k(), g0B, false, false, null);
            if (listW0 == null) {
                kW0.h1(true);
                listW0 = Collections.singletonList(M.V0(m10, e.m(aVar.f43899a).I(), ((t0) this.f43893O.k().get(0)).getAnnotations()));
            }
            if (listW0.size() != 1) {
                throw new IllegalStateException();
            }
            m10.T0(a1(g0B, this.f43893O));
            m10.X0((t0) listW0.get(0));
        }
        InterfaceC2948w interfaceC2948w = this.f43895Q;
        r rVar = interfaceC2948w == null ? null : new r(interfaceC2948w.getAnnotations(), kW0);
        InterfaceC2948w interfaceC2948w2 = this.f43896R;
        kW0.c1(l10, m10, rVar, interfaceC2948w2 == null ? null : new r(interfaceC2948w2.getAnnotations(), kW0));
        if (aVar.f43906h) {
            k kVarB = k.b();
            Iterator it2 = d().iterator();
            while (it2.hasNext()) {
                kVarB.add(((Z) it2.next()).c(g0B));
            }
            kW0.I0(kVarB);
        }
        if (g0() && (aVar2 = this.f43943x) != null) {
            kW0.R0(this.f43942w, aVar2);
        }
        return kW0;
    }

    @Override // p251rb.Z
    /* JADX INFO: renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public L h() {
        return this.f43892N;
    }

    public void b1(L l10, b0 b0Var) {
        c1(l10, b0Var, null, null);
    }

    @Override // p251rb.D
    public boolean c0() {
        return this.f43885G;
    }

    public void c1(L l10, b0 b0Var, InterfaceC2948w interfaceC2948w, InterfaceC2948w interfaceC2948w2) {
        this.f43892N = l10;
        this.f43893O = b0Var;
        this.f43895Q = interfaceC2948w;
        this.f43896R = interfaceC2948w2;
    }

    @Override // p251rb.InterfaceC2927a
    public Collection d() {
        Collection collection = this.f43879A;
        if (collection == null) {
            collection = Collections.EMPTY_LIST;
        }
        if (collection == null) {
            m0(41);
        }
        return collection;
    }

    public boolean d1() {
        return this.f43894P;
    }

    @Override // p293ub.X, p251rb.InterfaceC2927a
    public S e() {
        S type = getType();
        if (type == null) {
            m0(23);
        }
        return type;
    }

    public a e1() {
        return new a();
    }

    @Override // p251rb.InterfaceC2943q
    public AbstractC2946u g() {
        AbstractC2946u abstractC2946u = this.f43898z;
        if (abstractC2946u == null) {
            m0(25);
        }
        return abstractC2946u;
    }

    public boolean g0() {
        return this.f43883E;
    }

    public void g1(S s10) {
        if (s10 == null) {
            m0(14);
        }
    }

    @Override // p293ub.X, p251rb.InterfaceC2927a
    public List getTypeParameters() {
        List list = this.f43891M;
        if (list != null) {
            return list;
        }
        throw new IllegalStateException("typeParameters == null for " + this);
    }

    public void h1(boolean z10) {
        this.f43894P = z10;
    }

    public void i1(S s10, List list, c0 c0Var, c0 c0Var2, List list2) {
        if (s10 == null) {
            m0(17);
        }
        if (list == null) {
            m0(18);
        }
        if (list2 == null) {
            m0(19);
        }
        M0(s10);
        this.f43891M = new ArrayList(list);
        this.f43890L = c0Var2;
        this.f43889K = c0Var;
        this.f43888J = list2;
    }

    @Override // p251rb.Z
    public b0 j() {
        return this.f43893O;
    }

    public void j1(AbstractC2946u abstractC2946u) {
        if (abstractC2946u == null) {
            m0(20);
        }
        this.f43898z = abstractC2946u;
    }

    @Override // p251rb.InterfaceC2928b
    public InterfaceC2928b.a l() {
        InterfaceC2928b.a aVar = this.f43881C;
        if (aVar == null) {
            m0(39);
        }
        return aVar;
    }

    @Override // p251rb.D
    public boolean o0() {
        return this.f43884F;
    }

    public boolean v() {
        return this.f43886H;
    }

    @Override // p251rb.D
    public E w() {
        E e10 = this.f43897y;
        if (e10 == null) {
            m0(24);
        }
        return e10;
    }

    @Override // p251rb.j0
    public Z c(G0 g10) {
        if (g10 == null) {
            m0(27);
        }
        return g10.k() ? this : e1().v(g10.j()).t(a()).n();
    }

    @Override // p293ub.AbstractC3023n, p293ub.AbstractC3022m, p251rb.InterfaceC2939m
    public Z a() {
        Z z10 = this.f43880B;
        Z zA = z10 == this ? this : z10.a();
        if (zA == null) {
            m0(38);
        }
        return zA;
    }
}
