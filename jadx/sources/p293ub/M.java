package p293ub;

import Qb.f;
import Yb.e;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p126ic.AbstractC2530d0;
import p126ic.S;
import p251rb.AbstractC2946u;
import p251rb.E;
import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2941o;
import p251rb.Z;
import p251rb.b0;
import p251rb.h0;
import p251rb.t0;
import p265sb.h;

/* JADX INFO: loaded from: classes2.dex */
public class M extends J implements b0 {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private t0 f43914C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final b0 f43915D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M(Z z10, h hVar, E e10, AbstractC2946u abstractC2946u, boolean z11, boolean z12, boolean z13, InterfaceC2928b.a aVar, b0 b0Var, h0 h0Var) {
        super(e10, abstractC2946u, z10, hVar, f.o("<set-" + z10.getName() + ">"), z11, z12, z13, aVar, h0Var);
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
        this.f43915D = b0Var != null ? b0Var : this;
    }

    public static V V0(b0 b0Var, S s10, h hVar) {
        if (b0Var == null) {
            m0(7);
        }
        if (s10 == null) {
            m0(8);
        }
        if (hVar == null) {
            m0(9);
        }
        return new V(b0Var, null, 0, hVar, Qb.h.f13857o, s10, false, false, false, null, h0.f42540a);
    }

    private static /* synthetic */ void m0(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 10:
            case 11:
            case 12:
            case 13:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 10:
            case 11:
            case 12:
            case 13:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 9:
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
                objArr[0] = "parameter";
                break;
            case 7:
                objArr[0] = "setterDescriptor";
                break;
            case 8:
                objArr[0] = "type";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
            default:
                objArr[0] = "correspondingProperty";
                break;
        }
        switch (i10) {
            case 10:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 11:
                objArr[1] = "getValueParameters";
                break;
            case 12:
                objArr[1] = "getReturnType";
                break;
            case 13:
                objArr[1] = "getOriginal";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
        }
        switch (i10) {
            case 6:
                objArr[2] = "initialize";
                break;
            case 7:
            case 8:
            case 9:
                objArr[2] = "createSetterParameter";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 10:
            case 11:
            case 12:
            case 13:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // p251rb.InterfaceC2939m
    public Object U(InterfaceC2941o interfaceC2941o, Object obj) {
        return interfaceC2941o.l(this, obj);
    }

    @Override // p293ub.AbstractC3023n, p293ub.AbstractC3022m, p251rb.InterfaceC2939m
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public b0 a() {
        b0 b0Var = this.f43915D;
        if (b0Var == null) {
            m0(13);
        }
        return b0Var;
    }

    public void X0(t0 t0Var) {
        if (t0Var == null) {
            m0(6);
        }
        this.f43914C = t0Var;
    }

    @Override // p251rb.InterfaceC2951z, p251rb.InterfaceC2928b, p251rb.InterfaceC2927a
    public Collection d() {
        Collection collectionR0 = super.R0(false);
        if (collectionR0 == null) {
            m0(10);
        }
        return collectionR0;
    }

    @Override // p251rb.InterfaceC2927a
    public S e() {
        AbstractC2530d0 abstractC2530d0A0 = e.m(this).a0();
        if (abstractC2530d0A0 == null) {
            m0(12);
        }
        return abstractC2530d0A0;
    }

    @Override // p251rb.InterfaceC2927a
    public List k() {
        t0 t0Var = this.f43914C;
        if (t0Var == null) {
            throw new IllegalStateException();
        }
        List listSingletonList = Collections.singletonList(t0Var);
        if (listSingletonList == null) {
            m0(11);
        }
        return listSingletonList;
    }
}
