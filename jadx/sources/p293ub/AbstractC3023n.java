package p293ub;

import Qb.f;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import p251rb.InterfaceC2939m;
import p251rb.InterfaceC2940n;
import p251rb.InterfaceC2942p;
import p251rb.h0;
import p265sb.h;

/* JADX INFO: renamed from: ub.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3023n extends AbstractC3022m implements InterfaceC2940n {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final InterfaceC2939m f43989s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final h0 f43990t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected AbstractC3023n(InterfaceC2939m interfaceC2939m, h hVar, f fVar, h0 h0Var) {
        super(hVar, fVar);
        if (interfaceC2939m == null) {
            m0(0);
        }
        if (hVar == null) {
            m0(1);
        }
        if (fVar == null) {
            m0(2);
        }
        if (h0Var == null) {
            m0(3);
        }
        this.f43989s = interfaceC2939m;
        this.f43990t = h0Var;
    }

    private static /* synthetic */ void m0(int i10) {
        String str = (i10 == 4 || i10 == 5 || i10 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 4 || i10 == 5 || i10 == 6) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "source";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        if (i10 == 4) {
            objArr[1] = "getOriginal";
        } else if (i10 == 5) {
            objArr[1] = "getContainingDeclaration";
        } else if (i10 != 6) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i10 != 4 && i10 != 5 && i10 != 6) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 4 && i10 != 5 && i10 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p293ub.AbstractC3022m, p251rb.InterfaceC2939m
    /* JADX INFO: renamed from: J0, reason: merged with bridge method [inline-methods] */
    public InterfaceC2942p a() {
        InterfaceC2942p interfaceC2942p = (InterfaceC2942p) super.a();
        if (interfaceC2942p == null) {
            m0(4);
        }
        return interfaceC2942p;
    }

    public InterfaceC2939m b() {
        InterfaceC2939m interfaceC2939m = this.f43989s;
        if (interfaceC2939m == null) {
            m0(5);
        }
        return interfaceC2939m;
    }

    public h0 m() {
        h0 h0Var = this.f43990t;
        if (h0Var == null) {
            m0(6);
        }
        return h0Var;
    }
}
