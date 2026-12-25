package p293ub;

import Qb.f;
import p112hc.n;
import p251rb.InterfaceC2939m;
import p251rb.h0;

/* JADX INFO: renamed from: ub.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3019j extends AbstractC3010a {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final InterfaceC2939m f43977v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final h0 f43978w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final boolean f43979x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected AbstractC3019j(n nVar, InterfaceC2939m interfaceC2939m, f fVar, h0 h0Var, boolean z10) {
        super(nVar, fVar);
        if (nVar == null) {
            J0(0);
        }
        if (interfaceC2939m == null) {
            J0(1);
        }
        if (fVar == null) {
            J0(2);
        }
        if (h0Var == null) {
            J0(3);
        }
        this.f43977v = interfaceC2939m;
        this.f43978w = h0Var;
        this.f43979x = z10;
    }

    private static /* synthetic */ void J0(int i10) {
        String str = (i10 == 4 || i10 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 4 || i10 == 5) ? 2 : 3];
        if (i10 == 1) {
            objArr[0] = "containingDeclaration";
        } else if (i10 == 2) {
            objArr[0] = "name";
        } else if (i10 == 3) {
            objArr[0] = "source";
        } else if (i10 == 4 || i10 == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[0] = "storageManager";
        }
        if (i10 == 4) {
            objArr[1] = "getContainingDeclaration";
        } else if (i10 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[1] = "getSource";
        }
        if (i10 != 4 && i10 != 5) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 4 && i10 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p251rb.InterfaceC2931e, p251rb.InterfaceC2940n, p251rb.InterfaceC2939m
    public InterfaceC2939m b() {
        InterfaceC2939m interfaceC2939m = this.f43977v;
        if (interfaceC2939m == null) {
            J0(4);
        }
        return interfaceC2939m;
    }

    @Override // p251rb.InterfaceC2942p
    public h0 m() {
        h0 h0Var = this.f43978w;
        if (h0Var == null) {
            J0(5);
        }
        return h0Var;
    }

    public boolean v() {
        return this.f43979x;
    }
}
