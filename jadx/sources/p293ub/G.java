package p293ub;

import Qb.f;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p027bc.k;
import p112hc.n;
import p126ic.C2557u;
import p126ic.v0;
import p140jc.g;
import p251rb.AbstractC2946u;
import p251rb.E;
import p251rb.EnumC2932f;
import p251rb.InterfaceC2930d;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2939m;
import p251rb.InterfaceC2951z;
import p251rb.h0;
import p251rb.r0;
import p265sb.h;

/* JADX INFO: loaded from: classes2.dex */
public class G extends AbstractC3019j {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private E f43857A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private AbstractC2946u f43858B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private v0 f43859C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private List f43860D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final Collection f43861E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final n f43862F;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final EnumC2932f f43863y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final boolean f43864z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(InterfaceC2939m interfaceC2939m, EnumC2932f enumC2932f, boolean z10, boolean z11, f fVar, h0 h0Var, n nVar) {
        super(nVar, interfaceC2939m, fVar, h0Var, z11);
        if (interfaceC2939m == null) {
            J0(0);
        }
        if (enumC2932f == null) {
            J0(1);
        }
        if (fVar == null) {
            J0(2);
        }
        if (h0Var == null) {
            J0(3);
        }
        if (nVar == null) {
            J0(4);
        }
        this.f43861E = new ArrayList();
        this.f43862F = nVar;
        this.f43863y = enumC2932f;
        this.f43864z = z10;
    }

    private static /* synthetic */ void J0(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 6:
            case 9:
            case 12:
            case 14:
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                i11 = 2;
                break;
            case 6:
            case 9:
            case 12:
            case 14:
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "kind";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "source";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                objArr[0] = "storageManager";
                break;
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor";
                break;
            case 6:
                objArr[0] = "modality";
                break;
            case 9:
                objArr[0] = "visibility";
                break;
            case 12:
                objArr[0] = "supertype";
                break;
            case 14:
                objArr[0] = "typeParameters";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i10) {
            case 5:
                objArr[1] = "getAnnotations";
                break;
            case 6:
            case 9:
            case 12:
            case 14:
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor";
                break;
            case 7:
                objArr[1] = "getModality";
                break;
            case 8:
                objArr[1] = "getKind";
                break;
            case 10:
                objArr[1] = "getVisibility";
                break;
            case 11:
                objArr[1] = "getTypeConstructor";
                break;
            case 13:
                objArr[1] = "getConstructors";
                break;
            case 15:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 17:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 18:
                objArr[1] = "getStaticScope";
                break;
            case 19:
                objArr[1] = "getSealedSubclasses";
                break;
        }
        switch (i10) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                break;
            case 6:
                objArr[2] = "setModality";
                break;
            case 9:
                objArr[2] = "setVisibility";
                break;
            case 12:
                objArr[2] = "addSupertype";
                break;
            case 14:
                objArr[2] = "setTypeParameterDescriptors";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 5:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
            case 17:
            case 18:
            case 19:
                throw new IllegalStateException(str2);
            case 6:
            case 9:
            case 12:
            case 14:
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // p251rb.InterfaceC2931e
    public Collection E() {
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            J0(19);
        }
        return list;
    }

    @Override // p251rb.InterfaceC2935i
    public boolean F() {
        return this.f43864z;
    }

    @Override // p251rb.InterfaceC2931e
    public InterfaceC2930d J() {
        return null;
    }

    @Override // p251rb.InterfaceC2931e
    public boolean P0() {
        return false;
    }

    public void R0() {
        this.f43859C = new C2557u(this, this.f43860D, this.f43861E, this.f43862F);
        Iterator it = i().iterator();
        while (it.hasNext()) {
            ((C3018i) ((InterfaceC2951z) it.next())).n1(r());
        }
    }

    @Override // p251rb.InterfaceC2931e
    /* JADX INFO: renamed from: S0, reason: merged with bridge method [inline-methods] */
    public Set i() {
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            J0(13);
        }
        return set;
    }

    public void T0(E e10) {
        if (e10 == null) {
            J0(6);
        }
        this.f43857A = e10;
    }

    public void U0(List list) {
        if (list == null) {
            J0(14);
        }
        if (this.f43860D == null) {
            this.f43860D = new ArrayList(list);
            return;
        }
        throw new IllegalStateException("Type parameters are already set for " + getName());
    }

    public void V0(AbstractC2946u abstractC2946u) {
        if (abstractC2946u == null) {
            J0(9);
        }
        this.f43858B = abstractC2946u;
    }

    @Override // p251rb.InterfaceC2931e
    public r0 Z() {
        return null;
    }

    @Override // p251rb.D
    public boolean c0() {
        return false;
    }

    @Override // p251rb.InterfaceC2931e
    public boolean f0() {
        return false;
    }

    @Override // p251rb.InterfaceC2931e, p251rb.D, p251rb.InterfaceC2943q
    public AbstractC2946u g() {
        AbstractC2946u abstractC2946u = this.f43858B;
        if (abstractC2946u == null) {
            J0(10);
        }
        return abstractC2946u;
    }

    @Override // p265sb.a
    public h getAnnotations() {
        h hVarB = h.f43060m.b();
        if (hVarB == null) {
            J0(5);
        }
        return hVarB;
    }

    @Override // p251rb.InterfaceC2931e
    public boolean j0() {
        return false;
    }

    @Override // p251rb.InterfaceC2931e
    public EnumC2932f l() {
        EnumC2932f enumC2932f = this.f43863y;
        if (enumC2932f == null) {
            J0(8);
        }
        return enumC2932f;
    }

    @Override // p251rb.InterfaceC2934h
    public v0 n() {
        v0 v0Var = this.f43859C;
        if (v0Var == null) {
            J0(11);
        }
        return v0Var;
    }

    @Override // p251rb.D
    public boolean o0() {
        return false;
    }

    @Override // p251rb.InterfaceC2931e
    public k q0() {
        k.b bVar = k.b.f27407b;
        if (bVar == null) {
            J0(18);
        }
        return bVar;
    }

    @Override // p251rb.InterfaceC2931e
    public InterfaceC2931e r0() {
        return null;
    }

    public String toString() {
        return AbstractC3022m.x0(this);
    }

    @Override // p251rb.InterfaceC2931e, p251rb.InterfaceC2935i
    public List u() {
        List list = this.f43860D;
        if (list == null) {
            J0(15);
        }
        return list;
    }

    @Override // p251rb.InterfaceC2931e, p251rb.D
    public E w() {
        E e10 = this.f43857A;
        if (e10 == null) {
            J0(7);
        }
        return e10;
    }

    @Override // p251rb.InterfaceC2931e
    public boolean x() {
        return false;
    }

    @Override // p293ub.z
    public k x0(g gVar) {
        if (gVar == null) {
            J0(16);
        }
        k.b bVar = k.b.f27407b;
        if (bVar == null) {
            J0(17);
        }
        return bVar;
    }

    @Override // p251rb.InterfaceC2931e
    public boolean z() {
        return false;
    }
}
