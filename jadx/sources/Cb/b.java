package Cb;

import Na.AbstractC1199u;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.List;
import kotlin.Pair;
import p126ic.S;
import p251rb.InterfaceC2927a;
import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2939m;
import p251rb.InterfaceC2951z;
import p251rb.h0;
import p293ub.C3018i;

/* JADX INFO: loaded from: classes2.dex */
public class b extends C3018i implements a {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private Boolean f2581V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private Boolean f2582W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected b(InterfaceC2931e interfaceC2931e, b bVar, p265sb.h hVar, boolean z10, InterfaceC2928b.a aVar, h0 h0Var) {
        super(interfaceC2931e, bVar, hVar, z10, aVar, h0Var);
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
        this.f2581V = null;
        this.f2582W = null;
    }

    public static b A1(InterfaceC2931e interfaceC2931e, p265sb.h hVar, boolean z10, h0 h0Var) {
        if (interfaceC2931e == null) {
            m0(4);
        }
        if (hVar == null) {
            m0(5);
        }
        if (h0Var == null) {
            m0(6);
        }
        return new b(interfaceC2931e, null, hVar, z10, InterfaceC2928b.a.DECLARATION, h0Var);
    }

    private static /* synthetic */ void m0(int i10) {
        String str = (i10 == 11 || i10 == 18) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 11 || i10 == 18) ? 2 : 3];
        switch (i10) {
            case 1:
            case 5:
            case 9:
            case 15:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 13:
                objArr[0] = "kind";
                break;
            case 3:
            case 6:
            case 10:
                objArr[0] = "source";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 7:
            case 12:
                objArr[0] = "newOwner";
                break;
            case 11:
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
                break;
            case 14:
                objArr[0] = "sourceElement";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 17:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i10 == 11) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i10 != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i10) {
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 5:
            case 6:
                objArr[2] = "createJavaConstructor";
                break;
            case 7:
            case 8:
            case 9:
            case 10:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 11:
            case 18:
                break;
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[2] = "createDescriptor";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
            case 17:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 11 && i10 != 18) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p293ub.C3018i
    /* JADX INFO: renamed from: B1, reason: merged with bridge method [inline-methods] */
    public b v1(InterfaceC2939m interfaceC2939m, InterfaceC2951z interfaceC2951z, InterfaceC2928b.a aVar, Qb.f fVar, p265sb.h hVar, h0 h0Var) {
        if (interfaceC2939m == null) {
            m0(7);
        }
        if (aVar == null) {
            m0(8);
        }
        if (hVar == null) {
            m0(9);
        }
        if (h0Var == null) {
            m0(10);
        }
        if (aVar == InterfaceC2928b.a.DECLARATION || aVar == InterfaceC2928b.a.SYNTHESIZED) {
            b bVarZ1 = z1((InterfaceC2931e) interfaceC2939m, (b) interfaceC2951z, aVar, h0Var, hVar);
            bVarZ1.f1(X0());
            bVarZ1.g1(l0());
            return bVarZ1;
        }
        throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + interfaceC2939m + "\nkind: " + aVar);
    }

    @Override // Cb.a
    /* JADX INFO: renamed from: C1, reason: merged with bridge method [inline-methods] */
    public b L0(S s10, List list, S s11, Pair pair) {
        if (list == null) {
            m0(16);
        }
        if (s11 == null) {
            m0(17);
        }
        b bVarV1 = v1(b(), null, l(), null, getAnnotations(), m());
        bVarV1.Y0(s10 == null ? null : Ub.h.i(bVarV1, s10, p265sb.h.f43060m.b()), Q(), AbstractC1199u.l(), getTypeParameters(), h.a(list, k(), bVarV1), s11, w(), g());
        if (pair != null) {
            bVarV1.b1((InterfaceC2927a.InterfaceC0567a) pair.c(), pair.d());
        }
        return bVarV1;
    }

    @Override // p293ub.AbstractC3027s
    public boolean X0() {
        return this.f2581V.booleanValue();
    }

    @Override // p293ub.AbstractC3027s
    public void f1(boolean z10) {
        this.f2581V = Boolean.valueOf(z10);
    }

    @Override // p293ub.AbstractC3027s
    public void g1(boolean z10) {
        this.f2582W = Boolean.valueOf(z10);
    }

    @Override // p293ub.AbstractC3027s, p251rb.InterfaceC2927a
    public boolean l0() {
        return this.f2582W.booleanValue();
    }

    protected b z1(InterfaceC2931e interfaceC2931e, b bVar, InterfaceC2928b.a aVar, h0 h0Var, p265sb.h hVar) {
        if (interfaceC2931e == null) {
            m0(12);
        }
        if (aVar == null) {
            m0(13);
        }
        if (h0Var == null) {
            m0(14);
        }
        if (hVar == null) {
            m0(15);
        }
        return new b(interfaceC2931e, bVar, hVar, this.f43976U, aVar, h0Var);
    }
}
