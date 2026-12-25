package p293ub;

import p041cc.e;
import p041cc.g;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2939m;
import p265sb.h;

/* JADX INFO: renamed from: ub.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3028t extends AbstractC3012c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final InterfaceC2931e f44061s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final e f44062t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3028t(InterfaceC2931e interfaceC2931e) {
        super(h.f43060m.b());
        if (interfaceC2931e == null) {
            m0(0);
        }
        this.f44061s = interfaceC2931e;
        this.f44062t = new e(interfaceC2931e, null);
    }

    private static /* synthetic */ void m0(int i10) {
        String str = (i10 == 1 || i10 == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 1 || i10 == 2) ? 2 : 3];
        if (i10 == 1 || i10 == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
        } else if (i10 != 3) {
            objArr[0] = "descriptor";
        } else {
            objArr[0] = "newOwner";
        }
        if (i10 == 1) {
            objArr[1] = "getValue";
        } else if (i10 != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "copy";
            }
        }
        String str2 = String.format(str, objArr);
        if (i10 != 1 && i10 != 2) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p251rb.InterfaceC2939m
    public InterfaceC2939m b() {
        InterfaceC2931e interfaceC2931e = this.f44061s;
        if (interfaceC2931e == null) {
            m0(2);
        }
        return interfaceC2931e;
    }

    @Override // p251rb.c0
    public g getValue() {
        e eVar = this.f44062t;
        if (eVar == null) {
            m0(1);
        }
        return eVar;
    }

    @Override // p293ub.AbstractC3022m
    public String toString() {
        return "class " + this.f44061s.getName() + "::this";
    }
}
