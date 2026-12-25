package p293ub;

import Qb.f;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import p126ic.G0;
import p251rb.AbstractC2946u;
import p251rb.E;
import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2930d;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2938l;
import p251rb.InterfaceC2939m;
import p251rb.InterfaceC2941o;
import p251rb.InterfaceC2951z;
import p251rb.c0;
import p251rb.h0;
import p265sb.h;

/* JADX INFO: renamed from: ub.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3018i extends AbstractC3027s implements InterfaceC2930d {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    protected final boolean f43976U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected C3018i(InterfaceC2931e interfaceC2931e, InterfaceC2938l interfaceC2938l, h hVar, boolean z10, InterfaceC2928b.a aVar, h0 h0Var) {
        super(interfaceC2931e, interfaceC2938l, hVar, Qb.h.f13852j, aVar, h0Var);
        if (interfaceC2931e == null) {
            m0(0);
        }
        if (hVar == null) {
            m0(1);
        }
        if (aVar == null) {
            m0(2);
        }
        if (h0Var == null) {
            m0(3);
        }
        this.f43976U = z10;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000e  */
    private static /* synthetic */ void m0(int i10) {
        String str;
        int i11;
        if (i10 != 21 && i10 != 27) {
            switch (i10) {
                case 15:
                case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                case 17:
                case 18:
                case 19:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 21 && i10 != 27) {
            switch (i10) {
                case 15:
                case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                case 17:
                case 18:
                case 19:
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
            case 5:
            case 8:
            case 25:
                objArr[0] = "annotations";
                break;
            case 2:
            case 24:
                objArr[0] = "kind";
                break;
            case 3:
            case 6:
            case 9:
            case 26:
                objArr[0] = "source";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 13:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 11:
            case 14:
                objArr[0] = "visibility";
                break;
            case 12:
                objArr[0] = "typeParameterDescriptors";
                break;
            case 15:
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
            case 17:
            case 18:
            case 19:
            case 21:
            case 27:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl";
                break;
            case 20:
                objArr[0] = "originalSubstitutor";
                break;
            case 22:
                objArr[0] = "overriddenDescriptors";
                break;
            case 23:
                objArr[0] = "newOwner";
                break;
        }
        if (i10 == 21) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i10 != 27) {
            switch (i10) {
                case 15:
                case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                    objArr[1] = "calculateContextReceiverParameters";
                    break;
                case 17:
                    objArr[1] = "getContainingDeclaration";
                    break;
                case 18:
                    objArr[1] = "getConstructedClass";
                    break;
                case 19:
                    objArr[1] = "getOriginal";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl";
                    break;
            }
        } else {
            objArr[1] = "copy";
        }
        switch (i10) {
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 5:
            case 6:
                objArr[2] = "create";
                break;
            case 7:
            case 8:
            case 9:
                objArr[2] = "createSynthesized";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
                objArr[2] = "initialize";
                break;
            case 15:
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
            case 17:
            case 18:
            case 19:
            case 21:
            case 27:
                break;
            case 20:
                objArr[2] = "substitute";
                break;
            case 22:
                objArr[2] = "setOverriddenDescriptors";
                break;
            case 23:
            case 24:
            case 25:
            case 26:
                objArr[2] = "createSubstitutedCopy";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 21 && i10 != 27) {
            switch (i10) {
                case 15:
                case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                case 17:
                case 18:
                case 19:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    private List r1() {
        InterfaceC2931e interfaceC2931eB = b();
        if (interfaceC2931eB.d0().isEmpty()) {
            List list = Collections.EMPTY_LIST;
            if (list == null) {
                m0(16);
            }
            return list;
        }
        List listD0 = interfaceC2931eB.d0();
        if (listD0 == null) {
            m0(15);
        }
        return listD0;
    }

    public static C3018i u1(InterfaceC2931e interfaceC2931e, h hVar, boolean z10, h0 h0Var) {
        if (interfaceC2931e == null) {
            m0(4);
        }
        if (hVar == null) {
            m0(5);
        }
        if (h0Var == null) {
            m0(6);
        }
        return new C3018i(interfaceC2931e, null, hVar, z10, InterfaceC2928b.a.DECLARATION, h0Var);
    }

    @Override // p293ub.AbstractC3027s, p251rb.InterfaceC2928b
    public void I0(Collection collection) {
        if (collection == null) {
            m0(22);
        }
    }

    @Override // p293ub.AbstractC3027s, p251rb.InterfaceC2939m
    public Object U(InterfaceC2941o interfaceC2941o, Object obj) {
        return interfaceC2941o.k(this, obj);
    }

    @Override // p293ub.AbstractC3027s, p251rb.InterfaceC2951z, p251rb.InterfaceC2928b, p251rb.InterfaceC2927a
    public Collection d() {
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            m0(21);
        }
        return set;
    }

    @Override // p251rb.InterfaceC2938l
    public boolean h0() {
        return this.f43976U;
    }

    @Override // p251rb.InterfaceC2938l
    public InterfaceC2931e i0() {
        InterfaceC2931e interfaceC2931eB = b();
        if (interfaceC2931eB == null) {
            m0(18);
        }
        return interfaceC2931eB;
    }

    public c0 s1() {
        InterfaceC2931e interfaceC2931eB = b();
        if (!interfaceC2931eB.F()) {
            return null;
        }
        InterfaceC2939m interfaceC2939mB = interfaceC2931eB.b();
        if (interfaceC2939mB instanceof InterfaceC2931e) {
            return ((InterfaceC2931e) interfaceC2939mB).Q0();
        }
        return null;
    }

    @Override // p251rb.InterfaceC2928b
    /* JADX INFO: renamed from: t1, reason: merged with bridge method [inline-methods] */
    public InterfaceC2930d O(InterfaceC2939m interfaceC2939m, E e10, AbstractC2946u abstractC2946u, InterfaceC2928b.a aVar, boolean z10) {
        InterfaceC2930d interfaceC2930d = (InterfaceC2930d) super.R0(interfaceC2939m, e10, abstractC2946u, aVar, z10);
        if (interfaceC2930d == null) {
            m0(27);
        }
        return interfaceC2930d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p293ub.AbstractC3027s
    public C3018i v1(InterfaceC2939m interfaceC2939m, InterfaceC2951z interfaceC2951z, InterfaceC2928b.a aVar, f fVar, h hVar, h0 h0Var) {
        if (interfaceC2939m == null) {
            m0(23);
        }
        if (aVar == null) {
            m0(24);
        }
        if (hVar == null) {
            m0(25);
        }
        if (h0Var == null) {
            m0(26);
        }
        InterfaceC2928b.a aVar2 = InterfaceC2928b.a.DECLARATION;
        if (aVar == aVar2 || aVar == InterfaceC2928b.a.SYNTHESIZED) {
            return new C3018i((InterfaceC2931e) interfaceC2939m, this, hVar, this.f43976U, aVar2, h0Var);
        }
        throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + interfaceC2939m + "\nkind: " + aVar);
    }

    @Override // p293ub.AbstractC3023n, p251rb.InterfaceC2939m
    /* JADX INFO: renamed from: w1, reason: merged with bridge method [inline-methods] */
    public InterfaceC2931e b() {
        InterfaceC2931e interfaceC2931e = (InterfaceC2931e) super.b();
        if (interfaceC2931e == null) {
            m0(17);
        }
        return interfaceC2931e;
    }

    public C3018i x1(List list, AbstractC2946u abstractC2946u) {
        if (list == null) {
            m0(13);
        }
        if (abstractC2946u == null) {
            m0(14);
        }
        y1(list, abstractC2946u, b().u());
        return this;
    }

    public C3018i y1(List list, AbstractC2946u abstractC2946u, List list2) {
        if (list == null) {
            m0(10);
        }
        if (abstractC2946u == null) {
            m0(11);
        }
        if (list2 == null) {
            m0(12);
        }
        super.Y0(null, s1(), r1(), list2, list, null, E.FINAL, abstractC2946u);
        return this;
    }

    @Override // p293ub.AbstractC3027s, p251rb.InterfaceC2951z, p251rb.j0
    public InterfaceC2930d c(G0 g10) {
        if (g10 == null) {
            m0(20);
        }
        return (InterfaceC2930d) super.c(g10);
    }

    @Override // p293ub.AbstractC3027s, p293ub.AbstractC3023n, p293ub.AbstractC3022m, p251rb.InterfaceC2939m
    public InterfaceC2930d a() {
        InterfaceC2930d interfaceC2930d = (InterfaceC2930d) super.a();
        if (interfaceC2930d == null) {
            m0(19);
        }
        return interfaceC2930d;
    }
}
