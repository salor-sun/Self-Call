package p293ub;

import Qb.f;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p126ic.S;
import p251rb.AbstractC2946u;
import p251rb.E;
import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2941o;
import p251rb.Z;
import p251rb.a0;
import p251rb.h0;
import p265sb.h;

/* JADX INFO: loaded from: classes2.dex */
public class L extends J implements a0 {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private S f43912C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final a0 f43913D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(Z z10, h hVar, E e10, AbstractC2946u abstractC2946u, boolean z11, boolean z12, boolean z13, InterfaceC2928b.a aVar, a0 a0Var, h0 h0Var) {
        super(e10, abstractC2946u, z10, hVar, f.o("<get-" + z10.getName() + ">"), z11, z12, z13, aVar, h0Var);
        if (z10 == null) {
            m0(0);
        }
        if (hVar == null) {
            m0(1);
        }
        if (e10 == null) {
            m0(2);
        }
        if (abstractC2946u == null) {
            m0(3);
        }
        if (aVar == null) {
            m0(4);
        }
        if (h0Var == null) {
            m0(5);
        }
        this.f43913D = a0Var != null ? a0Var : this;
    }

    private static /* synthetic */ void m0(int i10) {
        String str = (i10 == 6 || i10 == 7 || i10 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 6 || i10 == 7 || i10 == 8) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "modality";
                break;
            case 3:
                objArr[0] = "visibility";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                objArr[0] = "kind";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
                break;
            default:
                objArr[0] = "correspondingProperty";
                break;
        }
        if (i10 == 6) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i10 == 7) {
            objArr[1] = "getValueParameters";
        } else if (i10 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
        } else {
            objArr[1] = "getOriginal";
        }
        if (i10 != 6 && i10 != 7 && i10 != 8) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 6 && i10 != 7 && i10 != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p251rb.InterfaceC2939m
    public Object U(InterfaceC2941o interfaceC2941o, Object obj) {
        return interfaceC2941o.b(this, obj);
    }

    @Override // p293ub.AbstractC3023n, p293ub.AbstractC3022m, p251rb.InterfaceC2939m
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public a0 a() {
        a0 a0Var = this.f43913D;
        if (a0Var == null) {
            m0(8);
        }
        return a0Var;
    }

    public void W0(S s10) {
        if (s10 == null) {
            s10 = a0().getType();
        }
        this.f43912C = s10;
    }

    @Override // p251rb.InterfaceC2951z, p251rb.InterfaceC2928b, p251rb.InterfaceC2927a
    public Collection d() {
        Collection collectionR0 = super.R0(true);
        if (collectionR0 == null) {
            m0(6);
        }
        return collectionR0;
    }

    @Override // p251rb.InterfaceC2927a
    public S e() {
        return this.f43912C;
    }

    @Override // p251rb.InterfaceC2927a
    public List k() {
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            m0(7);
        }
        return list;
    }
}
