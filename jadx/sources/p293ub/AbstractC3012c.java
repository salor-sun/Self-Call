package p293ub;

import Qb.f;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import p041cc.i;
import p126ic.G0;
import p126ic.N0;
import p126ic.S;
import p251rb.AbstractC2945t;
import p251rb.AbstractC2946u;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2941o;
import p251rb.W;
import p251rb.c0;
import p251rb.h0;
import p265sb.h;

/* JADX INFO: renamed from: ub.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3012c extends AbstractC3022m implements c0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC3012c(h hVar) {
        super(hVar, Qb.h.f13851i);
        if (hVar == null) {
            m0(0);
        }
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
            case 11:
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
            case 11:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "substitutor";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        switch (i10) {
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 5:
                objArr[1] = "getTypeParameters";
                break;
            case 6:
                objArr[1] = "getType";
                break;
            case 7:
                objArr[1] = "getValueParameters";
                break;
            case 8:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 9:
                objArr[1] = "getVisibility";
                break;
            case 10:
                objArr[1] = "getOriginal";
                break;
            case 11:
                objArr[1] = "getSource";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
        }
        switch (i10) {
            case 3:
                objArr[2] = "substitute";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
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
            case 11:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // p251rb.InterfaceC2927a
    public c0 Q() {
        return null;
    }

    @Override // p251rb.InterfaceC2927a
    public c0 T() {
        return null;
    }

    @Override // p251rb.InterfaceC2939m
    public Object U(InterfaceC2941o interfaceC2941o, Object obj) {
        return interfaceC2941o.g(this, obj);
    }

    @Override // p251rb.InterfaceC2927a
    public Collection d() {
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            m0(8);
        }
        return set;
    }

    @Override // p251rb.InterfaceC2927a
    public S e() {
        return getType();
    }

    @Override // p251rb.InterfaceC2943q
    public AbstractC2946u g() {
        AbstractC2946u abstractC2946u = AbstractC2945t.f42553f;
        if (abstractC2946u == null) {
            m0(9);
        }
        return abstractC2946u;
    }

    @Override // p251rb.s0
    public S getType() {
        S type = getValue().getType();
        if (type == null) {
            m0(6);
        }
        return type;
    }

    @Override // p251rb.InterfaceC2927a
    public List getTypeParameters() {
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            m0(5);
        }
        return list;
    }

    @Override // p251rb.InterfaceC2927a
    public List k() {
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            m0(7);
        }
        return list;
    }

    @Override // p251rb.InterfaceC2927a
    public boolean l0() {
        return false;
    }

    @Override // p251rb.InterfaceC2942p
    public h0 m() {
        h0 h0Var = h0.f42540a;
        if (h0Var == null) {
            m0(11);
        }
        return h0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC3012c(h hVar, f fVar) {
        super(hVar, fVar);
        if (hVar == null) {
            m0(1);
        }
        if (fVar == null) {
            m0(2);
        }
    }

    @Override // p251rb.j0
    public c0 c(G0 g10) {
        if (g10 == null) {
            m0(3);
        }
        if (!g10.k()) {
            S sP = b() instanceof InterfaceC2931e ? g10.p(getType(), N0.OUT_VARIANCE) : g10.p(getType(), N0.INVARIANT);
            if (sP == null) {
                return null;
            }
            if (sP != getType()) {
                return new N(b(), new i(sP), getAnnotations());
            }
        }
        return this;
    }

    @Override // p293ub.AbstractC3022m, p251rb.InterfaceC2939m
    /* JADX INFO: renamed from: J0, reason: merged with bridge method [inline-methods] */
    public W a() {
        return this;
    }
}
