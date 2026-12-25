package Cb;

import Ib.s0;
import Na.AbstractC1199u;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.List;
import kotlin.Pair;
import p126ic.S;
import p209ob.i;
import p251rb.AbstractC2946u;
import p251rb.C2936j;
import p251rb.E;
import p251rb.InterfaceC2927a;
import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2939m;
import p251rb.Z;
import p251rb.b0;
import p251rb.h0;
import p251rb.t0;
import p293ub.K;
import p293ub.L;
import p293ub.M;

/* JADX INFO: loaded from: classes2.dex */
public class f extends K implements a {

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private final boolean f2597S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private final Pair f2598T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private S f2599U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected f(InterfaceC2939m interfaceC2939m, p265sb.h hVar, E e10, AbstractC2946u abstractC2946u, boolean z10, Qb.f fVar, h0 h0Var, Z z11, InterfaceC2928b.a aVar, boolean z12, Pair pair) {
        super(interfaceC2939m, z11, hVar, e10, abstractC2946u, z10, fVar, aVar, h0Var, false, false, false, false, false, false);
        if (interfaceC2939m == null) {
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
        if (fVar == null) {
            m0(4);
        }
        if (h0Var == null) {
            m0(5);
        }
        if (aVar == null) {
            m0(6);
        }
        this.f2599U = null;
        this.f2597S = z12;
        this.f2598T = pair;
    }

    private static /* synthetic */ void m0(int i10) {
        String str = i10 != 21 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i10 != 21 ? 3 : 2];
        switch (i10) {
            case 1:
            case 8:
                objArr[0] = "annotations";
                break;
            case 2:
            case 9:
                objArr[0] = "modality";
                break;
            case 3:
            case 10:
                objArr[0] = "visibility";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 11:
                objArr[0] = "name";
                break;
            case 5:
            case 12:
            case 18:
                objArr[0] = "source";
                break;
            case 6:
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                objArr[0] = "kind";
                break;
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 13:
                objArr[0] = "newOwner";
                break;
            case 14:
                objArr[0] = "newModality";
                break;
            case 15:
                objArr[0] = "newVisibility";
                break;
            case 17:
                objArr[0] = "newName";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
                break;
            case 22:
                objArr[0] = "inType";
                break;
        }
        if (i10 != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "create";
                break;
            case 13:
            case 14:
            case 15:
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
            case 17:
            case 18:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            case 21:
                break;
            case 22:
                objArr[2] = "setInType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 == 21) {
            throw new IllegalStateException(str2);
        }
    }

    public static f m1(InterfaceC2939m interfaceC2939m, p265sb.h hVar, E e10, AbstractC2946u abstractC2946u, boolean z10, Qb.f fVar, h0 h0Var, boolean z11) {
        if (interfaceC2939m == null) {
            m0(7);
        }
        if (hVar == null) {
            m0(8);
        }
        if (e10 == null) {
            m0(9);
        }
        if (abstractC2946u == null) {
            m0(10);
        }
        if (fVar == null) {
            m0(11);
        }
        if (h0Var == null) {
            m0(12);
        }
        return new f(interfaceC2939m, hVar, e10, abstractC2946u, z10, fVar, h0Var, null, InterfaceC2928b.a.DECLARATION, z11, null);
    }

    @Override // p293ub.K, p251rb.InterfaceC2927a
    public Object E0(InterfaceC2927a.InterfaceC0567a interfaceC0567a) {
        Pair pair = this.f2598T;
        if (pair == null || !((InterfaceC2927a.InterfaceC0567a) pair.c()).equals(interfaceC0567a)) {
            return null;
        }
        return this.f2598T.d();
    }

    @Override // Cb.a
    public a L0(S s10, List list, S s11, Pair pair) {
        L l10;
        M m10;
        if (list == null) {
            m0(19);
        }
        if (s11 == null) {
            m0(20);
        }
        Z zA = a() == this ? null : a();
        f fVar = new f(b(), getAnnotations(), w(), g(), S(), getName(), m(), zA, l(), this.f2597S, pair);
        L lY0 = h();
        if (lY0 != null) {
            L l11 = new L(fVar, lY0.getAnnotations(), lY0.w(), lY0.g(), lY0.L(), lY0.v(), lY0.z(), l(), zA == null ? null : zA.h(), lY0.m());
            l11.T0(lY0.v0());
            l11.W0(s11);
            l10 = l11;
        } else {
            l10 = null;
        }
        b0 b0VarJ = j();
        if (b0VarJ != null) {
            m10 = new M(fVar, b0VarJ.getAnnotations(), b0VarJ.w(), b0VarJ.g(), b0VarJ.L(), b0VarJ.v(), b0VarJ.z(), l(), zA == null ? null : zA.j(), b0VarJ.m());
            m10.T0(m10.v0());
            m10.X0((t0) b0VarJ.k().get(0));
        } else {
            m10 = null;
        }
        fVar.c1(l10, m10, A0(), V());
        fVar.h1(d1());
        p012ab.a aVar = this.f43943x;
        if (aVar != null) {
            fVar.R0(this.f43942w, aVar);
        }
        fVar.I0(d());
        fVar.i1(s11, getTypeParameters(), Q(), s10 != null ? Ub.h.i(this, s10, p265sb.h.f43060m.b()) : null, AbstractC1199u.l());
        return fVar;
    }

    @Override // p293ub.K
    protected K W0(InterfaceC2939m interfaceC2939m, E e10, AbstractC2946u abstractC2946u, Z z10, InterfaceC2928b.a aVar, Qb.f fVar, h0 h0Var) {
        if (interfaceC2939m == null) {
            m0(13);
        }
        if (e10 == null) {
            m0(14);
        }
        if (abstractC2946u == null) {
            m0(15);
        }
        if (aVar == null) {
            m0(16);
        }
        if (fVar == null) {
            m0(17);
        }
        if (h0Var == null) {
            m0(18);
        }
        return new f(interfaceC2939m, getAnnotations(), e10, abstractC2946u, S(), fVar, h0Var, z10, aVar, this.f2597S, this.f2598T);
    }

    @Override // p293ub.K, p251rb.u0
    public boolean g0() {
        S type = getType();
        if (this.f2597S && C2936j.a(type)) {
            return !s0.i(type) || i.w0(type);
        }
        return false;
    }

    @Override // p293ub.K
    public void g1(S s10) {
        if (s10 == null) {
            m0(22);
        }
        this.f2599U = s10;
    }

    @Override // p293ub.X, p251rb.InterfaceC2927a
    public boolean l0() {
        return false;
    }
}
