package p293ub;

import Qb.f;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import p112hc.n;
import p126ic.N0;
import p251rb.InterfaceC2939m;
import p251rb.h0;
import p251rb.k0;
import p265sb.h;

/* JADX INFO: renamed from: ub.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3011b extends AbstractC3017h {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC3011b(n nVar, InterfaceC2939m interfaceC2939m, h hVar, f fVar, N0 n10, boolean z10, int i10, h0 h0Var, k0 k0Var) {
        super(nVar, interfaceC2939m, hVar, fVar, n10, z10, i10, h0Var, k0Var);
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
    }

    private static /* synthetic */ void m0(int i10) {
        Object[] objArr = new Object[3];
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
            default:
                objArr[0] = "storageManager";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractLazyTypeParameterDescriptor";
        objArr[2] = "<init>";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // p293ub.AbstractC3022m
    public String toString() {
        String str = "";
        String str2 = C() ? "reified " : "";
        if (o() != N0.INVARIANT) {
            str = o() + " ";
        }
        return String.format("%s%s%s", str2, str, getName());
    }
}
