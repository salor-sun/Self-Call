package p293ub;

import Qb.f;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.Collections;
import java.util.List;
import p126ic.S;
import p251rb.InterfaceC2939m;
import p251rb.c0;
import p251rb.h0;
import p251rb.u0;
import p265sb.h;

/* JADX INFO: loaded from: classes2.dex */
public abstract class X extends AbstractC3023n implements u0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected S f43940u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X(InterfaceC2939m interfaceC2939m, h hVar, f fVar, S s10, h0 h0Var) {
        super(interfaceC2939m, hVar, fVar, h0Var);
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
        this.f43940u = s10;
    }

    private static /* synthetic */ void m0(int i10) {
        String str;
        int i11;
        switch (i10) {
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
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
            case 7:
            case 8:
            case 9:
            case 10:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i10) {
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                objArr[1] = "getType";
                break;
            case 5:
                objArr[1] = "getOriginal";
                break;
            case 6:
                objArr[1] = "getValueParameters";
                break;
            case 7:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 8:
                objArr[1] = "getTypeParameters";
                break;
            case 9:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 10:
                objArr[1] = "getReturnType";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
        }
        switch (i10) {
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public void M0(S s10) {
        this.f43940u = s10;
    }

    public c0 Q() {
        return null;
    }

    public c0 T() {
        return null;
    }

    public S e() {
        S type = getType();
        if (type == null) {
            m0(10);
        }
        return type;
    }

    @Override // p251rb.s0
    public S getType() {
        S s10 = this.f43940u;
        if (s10 == null) {
            m0(4);
        }
        return s10;
    }

    public List getTypeParameters() {
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            m0(8);
        }
        return list;
    }

    @Override // p251rb.InterfaceC2927a
    public List k() {
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            m0(6);
        }
        return list;
    }

    public boolean l0() {
        return false;
    }
}
