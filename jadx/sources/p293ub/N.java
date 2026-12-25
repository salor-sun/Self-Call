package p293ub;

import Qb.f;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import p041cc.g;
import p251rb.InterfaceC2939m;
import p265sb.h;

/* JADX INFO: loaded from: classes2.dex */
public class N extends AbstractC3012c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final InterfaceC2939m f43916s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private g f43917t;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public N(InterfaceC2939m interfaceC2939m, g gVar, h hVar) {
        this(interfaceC2939m, gVar, hVar, Qb.h.f13851i);
        if (interfaceC2939m == null) {
            m0(0);
        }
        if (gVar == null) {
            m0(1);
        }
        if (hVar == null) {
            m0(2);
        }
    }

    private static /* synthetic */ void m0(int i10) {
        String str = (i10 == 7 || i10 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 7 || i10 == 8) ? 2 : 3];
        switch (i10) {
            case 1:
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                objArr[0] = "value";
                break;
            case 2:
            case 5:
                objArr[0] = "annotations";
                break;
            case 3:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 6:
                objArr[0] = "name";
                break;
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
                break;
            case 9:
                objArr[0] = "newOwner";
                break;
            case 10:
                objArr[0] = "outType";
                break;
        }
        if (i10 == 7) {
            objArr[1] = "getValue";
        } else if (i10 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        switch (i10) {
            case 7:
            case 8:
                break;
            case 9:
                objArr[2] = "copy";
                break;
            case 10:
                objArr[2] = "setOutType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 7 && i10 != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p251rb.InterfaceC2939m
    public InterfaceC2939m b() {
        InterfaceC2939m interfaceC2939m = this.f43916s;
        if (interfaceC2939m == null) {
            m0(8);
        }
        return interfaceC2939m;
    }

    @Override // p251rb.c0
    public g getValue() {
        g gVar = this.f43917t;
        if (gVar == null) {
            m0(7);
        }
        return gVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N(InterfaceC2939m interfaceC2939m, g gVar, h hVar, f fVar) {
        super(hVar, fVar);
        if (interfaceC2939m == null) {
            m0(3);
        }
        if (gVar == null) {
            m0(4);
        }
        if (hVar == null) {
            m0(5);
        }
        if (fVar == null) {
            m0(6);
        }
        this.f43916s = interfaceC2939m;
        this.f43917t = gVar;
    }
}
