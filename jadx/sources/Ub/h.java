package Ub;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.Collections;
import java.util.List;
import p126ic.AbstractC2530d0;
import p126ic.D0;
import p126ic.N0;
import p126ic.S;
import p126ic.V;
import p126ic.r0;
import p251rb.AbstractC2945t;
import p251rb.AbstractC2946u;
import p251rb.E;
import p251rb.H;
import p251rb.InterfaceC2927a;
import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2951z;
import p251rb.Z;
import p251rb.c0;
import p251rb.g0;
import p251rb.h0;
import p293ub.C3018i;
import p293ub.K;
import p293ub.L;
import p293ub.M;
import p293ub.N;
import p293ub.O;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h {

    private static class a extends C3018i {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC2931e interfaceC2931e, h0 h0Var, boolean z10) {
            super(interfaceC2931e, null, p265sb.h.f43060m.b(), true, InterfaceC2928b.a.DECLARATION, h0Var);
            if (interfaceC2931e == null) {
                m0(0);
            }
            if (h0Var == null) {
                m0(1);
            }
            x1(Collections.EMPTY_LIST, i.k(interfaceC2931e, z10));
        }

        private static /* synthetic */ void m0(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "containingClass";
            } else {
                objArr[0] = "source";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory$DefaultClassConstructorDescriptor";
            objArr[2] = "<init>";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }
    }

    private static /* synthetic */ void a(int i10) {
        String str = (i10 == 12 || i10 == 23 || i10 == 25) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 12 || i10 == 23 || i10 == 25) ? 2 : 3];
        switch (i10) {
            case 1:
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 8:
            case 14:
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
            case 18:
            case 31:
            case 33:
            case 35:
                objArr[0] = "annotations";
                break;
            case 2:
            case 5:
            case 9:
                objArr[0] = "parameterAnnotations";
                break;
            case 3:
            case 7:
            case 13:
            case 15:
            case 17:
            default:
                objArr[0] = "propertyDescriptor";
                break;
            case 6:
            case 11:
            case 19:
                objArr[0] = "sourceElement";
                break;
            case 10:
                objArr[0] = "visibility";
                break;
            case 12:
            case 23:
            case 25:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
                break;
            case 20:
                objArr[0] = "containingClass";
                break;
            case 21:
                objArr[0] = "source";
                break;
            case 22:
            case 24:
            case 26:
                objArr[0] = "enumClass";
                break;
            case 27:
            case 28:
            case 29:
                objArr[0] = "descriptor";
                break;
            case 30:
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
            case 34:
                objArr[0] = "owner";
                break;
        }
        if (i10 == 12) {
            objArr[1] = "createSetter";
        } else if (i10 == 23) {
            objArr[1] = "createEnumValuesMethod";
        } else if (i10 != 25) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
        } else {
            objArr[1] = "createEnumValueOfMethod";
        }
        switch (i10) {
            case 3:
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "createSetter";
                break;
            case 12:
            case 23:
            case 25:
                break;
            case 13:
            case 14:
                objArr[2] = "createDefaultGetter";
                break;
            case 15:
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
            case 17:
            case 18:
            case 19:
                objArr[2] = "createGetter";
                break;
            case 20:
            case 21:
                objArr[2] = "createPrimaryConstructorForObject";
                break;
            case 22:
                objArr[2] = "createEnumValuesMethod";
                break;
            case 24:
                objArr[2] = "createEnumValueOfMethod";
                break;
            case 26:
                objArr[2] = "createEnumEntriesProperty";
                break;
            case 27:
                objArr[2] = "isEnumValuesMethod";
                break;
            case 28:
                objArr[2] = "isEnumValueOfMethod";
                break;
            case 29:
                objArr[2] = "isEnumSpecialMethod";
                break;
            case 30:
            case 31:
                objArr[2] = "createExtensionReceiverParameterForCallable";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
            case 33:
                objArr[2] = "createContextReceiverParameterForCallable";
                break;
            case 34:
            case 35:
                objArr[2] = "createContextReceiverParameterForClass";
                break;
            default:
                objArr[2] = "createDefaultSetter";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 12 && i10 != 23 && i10 != 25) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static c0 b(InterfaceC2927a interfaceC2927a, S s10, Qb.f fVar, p265sb.h hVar, int i10) {
        if (interfaceC2927a == null) {
            a(32);
        }
        if (hVar == null) {
            a(33);
        }
        if (s10 == null) {
            return null;
        }
        return new N(interfaceC2927a, new p041cc.c(interfaceC2927a, s10, fVar, null), hVar, Qb.g.a(i10));
    }

    public static c0 c(InterfaceC2931e interfaceC2931e, S s10, Qb.f fVar, p265sb.h hVar, int i10) {
        if (interfaceC2931e == null) {
            a(34);
        }
        if (hVar == null) {
            a(35);
        }
        if (s10 == null) {
            return null;
        }
        return new N(interfaceC2931e, new p041cc.b(interfaceC2931e, s10, fVar, null), hVar, Qb.g.a(i10));
    }

    public static L d(Z z10, p265sb.h hVar) {
        if (z10 == null) {
            a(13);
        }
        if (hVar == null) {
            a(14);
        }
        return j(z10, hVar, true, false, false);
    }

    public static M e(Z z10, p265sb.h hVar, p265sb.h hVar2) {
        if (z10 == null) {
            a(0);
        }
        if (hVar == null) {
            a(1);
        }
        if (hVar2 == null) {
            a(2);
        }
        return n(z10, hVar, hVar2, true, false, false, z10.m());
    }

    public static Z f(InterfaceC2931e interfaceC2931e) {
        if (interfaceC2931e == null) {
            a(26);
        }
        H hG = i.g(interfaceC2931e);
        InterfaceC2931e interfaceC2931eA = v.a(hG).a(hG);
        if (interfaceC2931eA == null) {
            return null;
        }
        sb.h.a aVar = p265sb.h.f43060m;
        p265sb.h hVarB = aVar.b();
        E e10 = E.FINAL;
        AbstractC2946u abstractC2946u = AbstractC2945t.f42552e;
        Qb.f fVar = p209ob.o.f40853e;
        InterfaceC2928b.a aVar2 = InterfaceC2928b.a.SYNTHESIZED;
        K kV0 = K.V0(interfaceC2931e, hVarB, e10, abstractC2946u, false, fVar, aVar2, interfaceC2931e.m(), false, false, false, false, false, false);
        L l10 = new L(kV0, aVar.b(), e10, abstractC2946u, false, false, false, aVar2, null, interfaceC2931e.m());
        kV0.b1(l10, null);
        AbstractC2530d0 abstractC2530d0I = V.i(r0.f37907r.k(), interfaceC2931eA.n(), Collections.singletonList(new D0(interfaceC2931e.r())), false);
        List list = Collections.EMPTY_LIST;
        kV0.i1(abstractC2530d0I, list, null, null, list);
        l10.W0(kV0.e());
        return kV0;
    }

    public static g0 g(InterfaceC2931e interfaceC2931e) {
        if (interfaceC2931e == null) {
            a(24);
        }
        sb.h.a aVar = p265sb.h.f43060m;
        O oS1 = O.s1(interfaceC2931e, aVar.b(), p209ob.o.f40854f, InterfaceC2928b.a.SYNTHESIZED, interfaceC2931e.m());
        p293ub.V v10 = new p293ub.V(oS1, null, 0, aVar.b(), Qb.f.l("value"), Yb.e.m(interfaceC2931e).X(), false, false, false, null, interfaceC2931e.m());
        List list = Collections.EMPTY_LIST;
        O oU1 = oS1.Y0(null, null, list, list, Collections.singletonList(v10), interfaceC2931e.r(), E.FINAL, AbstractC2945t.f42552e);
        if (oU1 == null) {
            a(25);
        }
        return oU1;
    }

    public static g0 h(InterfaceC2931e interfaceC2931e) {
        if (interfaceC2931e == null) {
            a(22);
        }
        O oS1 = O.s1(interfaceC2931e, p265sb.h.f43060m.b(), p209ob.o.f40852d, InterfaceC2928b.a.SYNTHESIZED, interfaceC2931e.m());
        List list = Collections.EMPTY_LIST;
        O oU1 = oS1.Y0(null, null, list, list, list, Yb.e.m(interfaceC2931e).m(N0.INVARIANT, interfaceC2931e.r()), E.FINAL, AbstractC2945t.f42552e);
        if (oU1 == null) {
            a(23);
        }
        return oU1;
    }

    public static c0 i(InterfaceC2927a interfaceC2927a, S s10, p265sb.h hVar) {
        if (interfaceC2927a == null) {
            a(30);
        }
        if (hVar == null) {
            a(31);
        }
        if (s10 == null) {
            return null;
        }
        return new N(interfaceC2927a, new p041cc.d(interfaceC2927a, s10, null), hVar);
    }

    public static L j(Z z10, p265sb.h hVar, boolean z11, boolean z12, boolean z13) {
        if (z10 == null) {
            a(15);
        }
        if (hVar == null) {
            a(16);
        }
        return k(z10, hVar, z11, z12, z13, z10.m());
    }

    public static L k(Z z10, p265sb.h hVar, boolean z11, boolean z12, boolean z13, h0 h0Var) {
        if (z10 == null) {
            a(17);
        }
        if (hVar == null) {
            a(18);
        }
        if (h0Var == null) {
            a(19);
        }
        return new L(z10, hVar, z10.w(), z10.g(), z11, z12, z13, InterfaceC2928b.a.DECLARATION, null, h0Var);
    }

    public static C3018i l(InterfaceC2931e interfaceC2931e, h0 h0Var) {
        if (interfaceC2931e == null) {
            a(20);
        }
        if (h0Var == null) {
            a(21);
        }
        return new a(interfaceC2931e, h0Var, false);
    }

    public static M m(Z z10, p265sb.h hVar, p265sb.h hVar2, boolean z11, boolean z12, boolean z13, AbstractC2946u abstractC2946u, h0 h0Var) {
        if (z10 == null) {
            a(7);
        }
        if (hVar == null) {
            a(8);
        }
        if (hVar2 == null) {
            a(9);
        }
        if (abstractC2946u == null) {
            a(10);
        }
        if (h0Var == null) {
            a(11);
        }
        M m10 = new M(z10, hVar, z10.w(), abstractC2946u, z11, z12, z13, InterfaceC2928b.a.DECLARATION, null, h0Var);
        m10.X0(M.V0(m10, z10.getType(), hVar2));
        return m10;
    }

    public static M n(Z z10, p265sb.h hVar, p265sb.h hVar2, boolean z11, boolean z12, boolean z13, h0 h0Var) {
        if (z10 == null) {
            a(3);
        }
        if (hVar == null) {
            a(4);
        }
        if (hVar2 == null) {
            a(5);
        }
        if (h0Var == null) {
            a(6);
        }
        return m(z10, hVar, hVar2, z11, z12, z13, z10.g(), h0Var);
    }

    private static boolean o(InterfaceC2951z interfaceC2951z) {
        if (interfaceC2951z == null) {
            a(29);
        }
        return interfaceC2951z.l() == InterfaceC2928b.a.SYNTHESIZED && i.A(interfaceC2951z.b());
    }

    public static boolean p(InterfaceC2951z interfaceC2951z) {
        if (interfaceC2951z == null) {
            a(28);
        }
        return interfaceC2951z.getName().equals(p209ob.o.f40854f) && o(interfaceC2951z);
    }

    public static boolean q(InterfaceC2951z interfaceC2951z) {
        if (interfaceC2951z == null) {
            a(27);
        }
        return interfaceC2951z.getName().equals(p209ob.o.f40852d) && o(interfaceC2951z);
    }
}
