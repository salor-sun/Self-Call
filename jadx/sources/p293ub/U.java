package p293ub;

import Qb.f;
import Ub.i;
import Yb.e;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p112hc.n;
import p126ic.N0;
import p126ic.S;
import p126ic.W;
import p251rb.InterfaceC2939m;
import p251rb.h0;
import p251rb.k0;
import p251rb.m0;
import p265sb.h;

/* JADX INFO: loaded from: classes2.dex */
public class U extends AbstractC3017h {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final Function1 f43928A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final List f43929B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f43930C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private U(InterfaceC2939m interfaceC2939m, h hVar, boolean z10, N0 n10, f fVar, int i10, h0 h0Var, Function1 function1, k0 k0Var, n nVar) {
        super(nVar, interfaceC2939m, hVar, fVar, n10, z10, i10, h0Var, k0Var);
        if (interfaceC2939m == null) {
            m0(19);
        }
        if (hVar == null) {
            m0(20);
        }
        if (n10 == null) {
            m0(21);
        }
        if (fVar == null) {
            m0(22);
        }
        if (h0Var == null) {
            m0(23);
        }
        if (k0Var == null) {
            m0(24);
        }
        if (nVar == null) {
            m0(25);
        }
        this.f43929B = new ArrayList(1);
        this.f43930C = false;
        this.f43928A = function1;
    }

    private void U0() {
        if (this.f43930C) {
            return;
        }
        throw new IllegalStateException("Type parameter descriptor is not initialized: " + b1());
    }

    private void V0() {
        if (this.f43930C) {
            throw new IllegalStateException("Type parameter descriptor is already initialized: " + b1());
        }
    }

    public static U W0(InterfaceC2939m interfaceC2939m, h hVar, boolean z10, N0 n10, f fVar, int i10, h0 h0Var, n nVar) {
        if (interfaceC2939m == null) {
            m0(6);
        }
        if (hVar == null) {
            m0(7);
        }
        if (n10 == null) {
            m0(8);
        }
        if (fVar == null) {
            m0(9);
        }
        if (h0Var == null) {
            m0(10);
        }
        if (nVar == null) {
            m0(11);
        }
        return X0(interfaceC2939m, hVar, z10, n10, fVar, i10, h0Var, null, k0.a.f42543a, nVar);
    }

    public static U X0(InterfaceC2939m interfaceC2939m, h hVar, boolean z10, N0 n10, f fVar, int i10, h0 h0Var, Function1 function1, k0 k0Var, n nVar) {
        if (interfaceC2939m == null) {
            m0(12);
        }
        if (hVar == null) {
            m0(13);
        }
        if (n10 == null) {
            m0(14);
        }
        if (fVar == null) {
            m0(15);
        }
        if (h0Var == null) {
            m0(16);
        }
        if (k0Var == null) {
            m0(17);
        }
        if (nVar == null) {
            m0(18);
        }
        return new U(interfaceC2939m, hVar, z10, n10, fVar, i10, h0Var, function1, k0Var, nVar);
    }

    public static m0 Y0(InterfaceC2939m interfaceC2939m, h hVar, boolean z10, N0 n10, f fVar, int i10, n nVar) {
        if (interfaceC2939m == null) {
            m0(0);
        }
        if (hVar == null) {
            m0(1);
        }
        if (n10 == null) {
            m0(2);
        }
        if (fVar == null) {
            m0(3);
        }
        if (nVar == null) {
            m0(4);
        }
        U uW0 = W0(interfaceC2939m, hVar, z10, n10, fVar, i10, h0.f42540a, nVar);
        uW0.T0(e.m(interfaceC2939m).z());
        uW0.c1();
        return uW0;
    }

    private void Z0(S s10) {
        if (W.a(s10)) {
            return;
        }
        this.f43929B.add(s10);
    }

    private String b1() {
        return getName() + " declared in " + i.m(b());
    }

    private static /* synthetic */ void m0(int i10) {
        String str = (i10 == 5 || i10 == 28) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 5 || i10 == 28) ? 2 : 3];
        switch (i10) {
            case 1:
            case 7:
            case 13:
            case 20:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 14:
            case 21:
                objArr[0] = "variance";
                break;
            case 3:
            case 9:
            case 15:
            case 22:
                objArr[0] = "name";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 11:
            case 18:
            case 25:
                objArr[0] = "storageManager";
                break;
            case 5:
            case 28:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
                break;
            case 6:
            case 12:
            case 19:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
            case 23:
                objArr[0] = "source";
                break;
            case 17:
                objArr[0] = "supertypeLoopsResolver";
                break;
            case 24:
                objArr[0] = "supertypeLoopsChecker";
                break;
            case 26:
                objArr[0] = "bound";
                break;
            case 27:
                objArr[0] = "type";
                break;
        }
        if (i10 == 5) {
            objArr[1] = "createWithDefaultBound";
        } else if (i10 != 28) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
        } else {
            objArr[1] = "resolveUpperBounds";
        }
        switch (i10) {
            case 5:
            case 28:
                break;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
            case 17:
            case 18:
                objArr[2] = "createForFurtherModification";
                break;
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
                objArr[2] = "<init>";
                break;
            case 26:
                objArr[2] = "addUpperBound";
                break;
            case 27:
                objArr[2] = "reportSupertypeLoopError";
                break;
            default:
                objArr[2] = "createWithDefaultBound";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 5 && i10 != 28) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p293ub.AbstractC3017h
    protected void R0(S s10) {
        if (s10 == null) {
            m0(27);
        }
        Function1 function1 = this.f43928A;
        if (function1 == null) {
            return;
        }
        function1.c(s10);
    }

    @Override // p293ub.AbstractC3017h
    protected List S0() {
        U0();
        List list = this.f43929B;
        if (list == null) {
            m0(28);
        }
        return list;
    }

    public void T0(S s10) {
        if (s10 == null) {
            m0(26);
        }
        V0();
        Z0(s10);
    }

    public boolean a1() {
        return this.f43930C;
    }

    public void c1() {
        V0();
        this.f43930C = true;
    }
}
