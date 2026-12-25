package p293ub;

import Qb.f;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import p027bc.k;
import p112hc.n;
import p126ic.C2557u;
import p126ic.v0;
import p140jc.g;
import p251rb.AbstractC2945t;
import p251rb.AbstractC2946u;
import p251rb.E;
import p251rb.EnumC2932f;
import p251rb.InterfaceC2930d;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2939m;
import p251rb.h0;
import p251rb.r0;
import p265sb.h;

/* JADX INFO: renamed from: ub.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3020k extends AbstractC3019j {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final v0 f43980A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private k f43981B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private Set f43982C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private InterfaceC2930d f43983D;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final E f43984y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final EnumC2932f f43985z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3020k(InterfaceC2939m interfaceC2939m, f fVar, E e10, EnumC2932f enumC2932f, Collection collection, h0 h0Var, boolean z10, n nVar) {
        super(nVar, interfaceC2939m, fVar, h0Var, z10);
        if (interfaceC2939m == null) {
            J0(0);
        }
        if (fVar == null) {
            J0(1);
        }
        if (e10 == null) {
            J0(2);
        }
        if (enumC2932f == null) {
            J0(3);
        }
        if (collection == null) {
            J0(4);
        }
        if (h0Var == null) {
            J0(5);
        }
        if (nVar == null) {
            J0(6);
        }
        this.f43984y = e10;
        this.f43985z = enumC2932f;
        this.f43980A = new C2557u(this, Collections.EMPTY_LIST, collection, nVar);
    }

    private static /* synthetic */ void J0(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
            case 17:
            case 18:
            case 19:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 12:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
            case 17:
            case 18:
            case 19:
                i11 = 2;
                break;
            case 12:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
                objArr[0] = "modality";
                break;
            case 3:
                objArr[0] = "kind";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                objArr[0] = "supertypes";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "storageManager";
                break;
            case 7:
                objArr[0] = "unsubstitutedMemberScope";
                break;
            case 8:
                objArr[0] = "constructors";
                break;
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
            case 17:
            case 18:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorImpl";
                break;
            case 12:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i10) {
            case 9:
                objArr[1] = "getAnnotations";
                break;
            case 10:
                objArr[1] = "getTypeConstructor";
                break;
            case 11:
                objArr[1] = "getConstructors";
                break;
            case 12:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorImpl";
                break;
            case 13:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 14:
                objArr[1] = "getStaticScope";
                break;
            case 15:
                objArr[1] = "getKind";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                objArr[1] = "getModality";
                break;
            case 17:
                objArr[1] = "getVisibility";
                break;
            case 18:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 19:
                objArr[1] = "getSealedSubclasses";
                break;
        }
        switch (i10) {
            case 7:
            case 8:
                objArr[2] = "initialize";
                break;
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
            case 17:
            case 18:
            case 19:
                break;
            case 12:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
            case 17:
            case 18:
            case 19:
                throw new IllegalStateException(str2);
            case 12:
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
        return false;
    }

    @Override // p251rb.InterfaceC2931e
    public InterfaceC2930d J() {
        return this.f43983D;
    }

    @Override // p251rb.InterfaceC2931e
    public boolean P0() {
        return false;
    }

    public final void R0(k kVar, Set set, InterfaceC2930d interfaceC2930d) {
        if (kVar == null) {
            J0(7);
        }
        if (set == null) {
            J0(8);
        }
        this.f43981B = kVar;
        this.f43982C = set;
        this.f43983D = interfaceC2930d;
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
        AbstractC2946u abstractC2946u = AbstractC2945t.f42552e;
        if (abstractC2946u == null) {
            J0(17);
        }
        return abstractC2946u;
    }

    @Override // p265sb.a
    public h getAnnotations() {
        h hVarB = h.f43060m.b();
        if (hVarB == null) {
            J0(9);
        }
        return hVarB;
    }

    @Override // p251rb.InterfaceC2931e
    public Collection i() {
        Set set = this.f43982C;
        if (set == null) {
            J0(11);
        }
        return set;
    }

    @Override // p251rb.InterfaceC2931e
    public boolean j0() {
        return false;
    }

    @Override // p251rb.InterfaceC2931e
    public EnumC2932f l() {
        EnumC2932f enumC2932f = this.f43985z;
        if (enumC2932f == null) {
            J0(15);
        }
        return enumC2932f;
    }

    @Override // p251rb.InterfaceC2934h
    public v0 n() {
        v0 v0Var = this.f43980A;
        if (v0Var == null) {
            J0(10);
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
            J0(14);
        }
        return bVar;
    }

    @Override // p251rb.InterfaceC2931e
    public InterfaceC2931e r0() {
        return null;
    }

    public String toString() {
        return "class " + getName();
    }

    @Override // p251rb.InterfaceC2931e, p251rb.InterfaceC2935i
    public List u() {
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            J0(18);
        }
        return list;
    }

    @Override // p251rb.InterfaceC2931e, p251rb.D
    public E w() {
        E e10 = this.f43984y;
        if (e10 == null) {
            J0(16);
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
            J0(12);
        }
        k kVar = this.f43981B;
        if (kVar == null) {
            J0(13);
        }
        return kVar;
    }

    @Override // p251rb.InterfaceC2931e
    public boolean z() {
        return false;
    }
}
