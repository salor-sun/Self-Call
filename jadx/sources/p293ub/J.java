package p293ub;

import Qb.f;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p126ic.G0;
import p251rb.AbstractC2946u;
import p251rb.E;
import p251rb.InterfaceC2927a;
import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2939m;
import p251rb.InterfaceC2940n;
import p251rb.InterfaceC2951z;
import p251rb.Y;
import p251rb.Z;
import p251rb.c0;
import p251rb.h0;
import p265sb.h;

/* JADX INFO: loaded from: classes2.dex */
public abstract class J extends AbstractC3023n implements Y {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private AbstractC2946u f43871A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private InterfaceC2951z f43872B;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f43873u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f43874v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final E f43875w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Z f43876x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final boolean f43877y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final InterfaceC2928b.a f43878z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(E e10, AbstractC2946u abstractC2946u, Z z10, h hVar, f fVar, boolean z11, boolean z12, boolean z13, InterfaceC2928b.a aVar, h0 h0Var) {
        super(z10.b(), hVar, fVar, h0Var);
        if (e10 == null) {
            m0(0);
        }
        if (abstractC2946u == null) {
            m0(1);
        }
        if (z10 == null) {
            m0(2);
        }
        if (hVar == null) {
            m0(3);
        }
        if (fVar == null) {
            m0(4);
        }
        if (h0Var == null) {
            m0(5);
        }
        this.f43872B = null;
        this.f43875w = e10;
        this.f43871A = abstractC2946u;
        this.f43876x = z10;
        this.f43873u = z11;
        this.f43874v = z12;
        this.f43877y = z13;
        this.f43878z = aVar;
    }

    private static /* synthetic */ void m0(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 7:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                i11 = 2;
                break;
            case 7:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "visibility";
                break;
            case 2:
                objArr[0] = "correspondingProperty";
                break;
            case 3:
                objArr[0] = "annotations";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                objArr[0] = "name";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            case 7:
                objArr[0] = "substitutor";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                objArr[0] = "overriddenDescriptors";
                break;
            default:
                objArr[0] = "modality";
                break;
        }
        switch (i10) {
            case 6:
                objArr[1] = "getKind";
                break;
            case 7:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            case 8:
                objArr[1] = "substitute";
                break;
            case 9:
                objArr[1] = "getTypeParameters";
                break;
            case 10:
                objArr[1] = "getModality";
                break;
            case 11:
                objArr[1] = "getVisibility";
                break;
            case 12:
                objArr[1] = "getCorrespondingVariable";
                break;
            case 13:
                objArr[1] = "getCorrespondingProperty";
                break;
            case 14:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 15:
                objArr[1] = "getOverriddenDescriptors";
                break;
        }
        switch (i10) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                break;
            case 7:
                objArr[2] = "substitute";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                objArr[2] = "setOverriddenDescriptors";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                throw new IllegalStateException(str2);
            case 7:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // p251rb.InterfaceC2927a
    public List B0() {
        List listB0 = a0().B0();
        if (listB0 == null) {
            m0(14);
        }
        return listB0;
    }

    @Override // p251rb.InterfaceC2927a
    public Object E0(InterfaceC2927a.InterfaceC0567a interfaceC0567a) {
        return null;
    }

    @Override // p251rb.InterfaceC2951z
    public boolean H0() {
        return false;
    }

    @Override // p251rb.InterfaceC2951z
    public boolean I() {
        return false;
    }

    @Override // p251rb.InterfaceC2928b
    public void I0(Collection collection) {
        if (collection == null) {
            m0(16);
        }
    }

    @Override // p251rb.InterfaceC2951z
    public boolean K0() {
        return false;
    }

    @Override // p251rb.Y
    public boolean L() {
        return this.f43873u;
    }

    @Override // p251rb.InterfaceC2928b
    /* JADX INFO: renamed from: M0, reason: merged with bridge method [inline-methods] */
    public Y O(InterfaceC2939m interfaceC2939m, E e10, AbstractC2946u abstractC2946u, InterfaceC2928b.a aVar, boolean z10) {
        throw new UnsupportedOperationException("Accessors must be copied by the corresponding property");
    }

    @Override // p251rb.InterfaceC2951z
    public boolean N0() {
        return false;
    }

    @Override // p251rb.InterfaceC2927a
    public c0 Q() {
        return a0().Q();
    }

    protected Collection R0(boolean z10) {
        ArrayList arrayList = new ArrayList(0);
        for (Z z11 : a0().d()) {
            InterfaceC2940n interfaceC2940nH = z10 ? z11.h() : z11.j();
            if (interfaceC2940nH != null) {
                arrayList.add(interfaceC2940nH);
            }
        }
        return arrayList;
    }

    public void S0(boolean z10) {
        this.f43873u = z10;
    }

    @Override // p251rb.InterfaceC2927a
    public c0 T() {
        return a0().T();
    }

    public void T0(InterfaceC2951z interfaceC2951z) {
        this.f43872B = interfaceC2951z;
    }

    public void U0(AbstractC2946u abstractC2946u) {
        this.f43871A = abstractC2946u;
    }

    @Override // p251rb.Y
    public Z a0() {
        Z z10 = this.f43876x;
        if (z10 == null) {
            m0(13);
        }
        return z10;
    }

    @Override // p251rb.j0
    public InterfaceC2951z c(G0 g10) {
        if (g10 == null) {
            m0(7);
        }
        return this;
    }

    @Override // p251rb.D
    public boolean c0() {
        return false;
    }

    @Override // p251rb.InterfaceC2943q
    public AbstractC2946u g() {
        AbstractC2946u abstractC2946u = this.f43871A;
        if (abstractC2946u == null) {
            m0(11);
        }
        return abstractC2946u;
    }

    @Override // p251rb.InterfaceC2927a
    public List getTypeParameters() {
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            m0(9);
        }
        return list;
    }

    @Override // p251rb.InterfaceC2928b
    public InterfaceC2928b.a l() {
        InterfaceC2928b.a aVar = this.f43878z;
        if (aVar == null) {
            m0(6);
        }
        return aVar;
    }

    @Override // p251rb.InterfaceC2927a
    public boolean l0() {
        return false;
    }

    @Override // p251rb.D
    public boolean o0() {
        return false;
    }

    @Override // p251rb.InterfaceC2951z
    public boolean p0() {
        return false;
    }

    @Override // p251rb.InterfaceC2951z
    public boolean s() {
        return false;
    }

    @Override // p251rb.D
    public boolean v() {
        return this.f43874v;
    }

    @Override // p251rb.InterfaceC2951z
    public InterfaceC2951z v0() {
        return this.f43872B;
    }

    @Override // p251rb.D
    public E w() {
        E e10 = this.f43875w;
        if (e10 == null) {
            m0(10);
        }
        return e10;
    }

    @Override // p251rb.InterfaceC2951z
    public boolean z() {
        return this.f43877y;
    }
}
