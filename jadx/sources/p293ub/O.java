package p293ub;

import Qb.f;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p126ic.S;
import p251rb.AbstractC2946u;
import p251rb.E;
import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2939m;
import p251rb.InterfaceC2951z;
import p251rb.c0;
import p251rb.g0;
import p251rb.h0;
import p265sb.h;

/* JADX INFO: loaded from: classes2.dex */
public class O extends AbstractC3027s implements g0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected O(InterfaceC2939m interfaceC2939m, g0 g0Var, h hVar, f fVar, InterfaceC2928b.a aVar, h0 h0Var) {
        super(interfaceC2939m, g0Var, hVar, fVar, aVar, h0Var);
        if (interfaceC2939m == null) {
            m0(0);
        }
        if (hVar == null) {
            m0(1);
        }
        if (fVar == null) {
            m0(2);
        }
        if (aVar == null) {
            m0(3);
        }
        if (h0Var == null) {
            m0(4);
        }
    }

    private static /* synthetic */ void m0(int i10) {
        String str = (i10 == 13 || i10 == 18 || i10 == 23 || i10 == 24 || i10 == 29 || i10 == 30) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 13 || i10 == 18 || i10 == 23 || i10 == 24 || i10 == 29 || i10 == 30) ? 2 : 3];
        switch (i10) {
            case 1:
            case 6:
            case 27:
                objArr[0] = "annotations";
                break;
            case 2:
            case 7:
                objArr[0] = "name";
                break;
            case 3:
            case 8:
            case 26:
                objArr[0] = "kind";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 9:
            case 28:
                objArr[0] = "source";
                break;
            case 5:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 15:
            case 20:
                objArr[0] = "typeParameters";
                break;
            case 11:
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
            case 21:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 12:
            case 17:
            case 22:
                objArr[0] = "visibility";
                break;
            case 13:
            case 18:
            case 23:
            case 24:
            case 29:
            case 30:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
                break;
            case 14:
            case 19:
                objArr[0] = "contextReceiverParameters";
                break;
            case 25:
                objArr[0] = "newOwner";
                break;
        }
        if (i10 == 13 || i10 == 18 || i10 == 23) {
            objArr[1] = "initialize";
        } else if (i10 == 24) {
            objArr[1] = "getOriginal";
        } else if (i10 == 29) {
            objArr[1] = "copy";
        } else if (i10 != 30) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
        } else {
            objArr[1] = "newCopyBuilder";
        }
        switch (i10) {
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                objArr[2] = "create";
                break;
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
                objArr[2] = "initialize";
                break;
            case 13:
            case 18:
            case 23:
            case 24:
            case 29:
            case 30:
                break;
            case 25:
            case 26:
            case 27:
            case 28:
                objArr[2] = "createSubstitutedCopy";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 13 && i10 != 18 && i10 != 23 && i10 != 24 && i10 != 29 && i10 != 30) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static O s1(InterfaceC2939m interfaceC2939m, h hVar, f fVar, InterfaceC2928b.a aVar, h0 h0Var) {
        if (interfaceC2939m == null) {
            m0(5);
        }
        if (hVar == null) {
            m0(6);
        }
        if (fVar == null) {
            m0(7);
        }
        if (aVar == null) {
            m0(8);
        }
        if (h0Var == null) {
            m0(9);
        }
        return new O(interfaceC2939m, null, hVar, fVar, aVar, h0Var);
    }

    @Override // p293ub.AbstractC3027s, p251rb.InterfaceC2951z, p251rb.g0
    public InterfaceC2951z.a A() {
        InterfaceC2951z.a aVarA = super.A();
        if (aVarA == null) {
            m0(30);
        }
        return aVarA;
    }

    @Override // p293ub.AbstractC3027s
    /* JADX INFO: renamed from: S0 */
    protected AbstractC3027s v1(InterfaceC2939m interfaceC2939m, InterfaceC2951z interfaceC2951z, InterfaceC2928b.a aVar, f fVar, h hVar, h0 h0Var) {
        if (interfaceC2939m == null) {
            m0(25);
        }
        if (aVar == null) {
            m0(26);
        }
        if (hVar == null) {
            m0(27);
        }
        if (h0Var == null) {
            m0(28);
        }
        g0 g0Var = (g0) interfaceC2951z;
        if (fVar == null) {
            fVar = getName();
        }
        return new O(interfaceC2939m, g0Var, hVar, fVar, aVar, h0Var);
    }

    @Override // p251rb.InterfaceC2928b
    /* JADX INFO: renamed from: r1 */
    public g0 O(InterfaceC2939m interfaceC2939m, E e10, AbstractC2946u abstractC2946u, InterfaceC2928b.a aVar, boolean z10) {
        g0 g0Var = (g0) super.R0(interfaceC2939m, e10, abstractC2946u, aVar, z10);
        if (g0Var == null) {
            m0(29);
        }
        return g0Var;
    }

    @Override // p293ub.AbstractC3027s, p293ub.AbstractC3023n, p293ub.AbstractC3022m, p251rb.InterfaceC2939m
    /* JADX INFO: renamed from: t1, reason: merged with bridge method [inline-methods] */
    public g0 a() {
        g0 g0Var = (g0) super.a();
        if (g0Var == null) {
            m0(24);
        }
        return g0Var;
    }

    @Override // p293ub.AbstractC3027s
    /* JADX INFO: renamed from: u1, reason: merged with bridge method [inline-methods] */
    public O Y0(c0 c0Var, c0 c0Var2, List list, List list2, List list3, S s10, E e10, AbstractC2946u abstractC2946u) {
        if (list == null) {
            m0(14);
        }
        if (list2 == null) {
            m0(15);
        }
        if (list3 == null) {
            m0(16);
        }
        if (abstractC2946u == null) {
            m0(17);
        }
        O oV1 = v1(c0Var, c0Var2, list, list2, list3, s10, e10, abstractC2946u, null);
        if (oV1 == null) {
            m0(18);
        }
        return oV1;
    }

    public O v1(c0 c0Var, c0 c0Var2, List list, List list2, List list3, S s10, E e10, AbstractC2946u abstractC2946u, Map map) {
        if (list == null) {
            m0(19);
        }
        if (list2 == null) {
            m0(20);
        }
        if (list3 == null) {
            m0(21);
        }
        if (abstractC2946u == null) {
            m0(22);
        }
        super.Y0(c0Var, c0Var2, list, list2, list3, s10, e10, abstractC2946u);
        if (map != null && !map.isEmpty()) {
            this.f44027T = new LinkedHashMap(map);
        }
        return this;
    }
}
