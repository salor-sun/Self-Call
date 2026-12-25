package Cb;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import p126ic.S;
import p224pc.s;
import p251rb.AbstractC2946u;
import p251rb.E;
import p251rb.InterfaceC2927a;
import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2939m;
import p251rb.InterfaceC2951z;
import p251rb.c0;
import p251rb.g0;
import p251rb.h0;
import p293ub.O;

/* JADX INFO: loaded from: classes2.dex */
public class e extends O implements Cb.a {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final InterfaceC2927a.InterfaceC0567a f2586W = new a();

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static final InterfaceC2927a.InterfaceC0567a f2587X = new b();

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private c f2588U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private final boolean f2589V;

    static class a implements InterfaceC2927a.InterfaceC0567a {
        a() {
        }
    }

    static class b implements InterfaceC2927a.InterfaceC0567a {
        b() {
        }
    }

    private enum c {
        NON_STABLE_DECLARED(false, false),
        STABLE_DECLARED(true, false),
        NON_STABLE_SYNTHESIZED(false, true),
        STABLE_SYNTHESIZED(true, true);


        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final boolean f2595q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final boolean f2596r;

        c(boolean z10, boolean z11) {
            this.f2595q = z10;
            this.f2596r = z11;
        }

        private static /* synthetic */ void a(int i10) {
            throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor$ParameterNamesStatus", "get"));
        }

        public static c f(boolean z10, boolean z11) {
            c cVar;
            if (z10) {
                cVar = z11 ? STABLE_SYNTHESIZED : STABLE_DECLARED;
            } else {
                cVar = z11 ? NON_STABLE_SYNTHESIZED : NON_STABLE_DECLARED;
            }
            if (cVar == null) {
                a(0);
            }
            return cVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected e(InterfaceC2939m interfaceC2939m, g0 g0Var, p265sb.h hVar, Qb.f fVar, InterfaceC2928b.a aVar, h0 h0Var, boolean z10) {
        super(interfaceC2939m, g0Var, hVar, fVar, aVar, h0Var);
        if (interfaceC2939m == null) {
            m0(0);
        }
        if (hVar == null) {
            m0(1);
        }
        if (fVar == null) {
            m0(2);
        }
        if (aVar == null) {
            m0(3);
        }
        if (h0Var == null) {
            m0(4);
        }
        this.f2588U = null;
        this.f2589V = z10;
    }

    private static /* synthetic */ void m0(int i10) {
        String str = (i10 == 13 || i10 == 18 || i10 == 21) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 13 || i10 == 18 || i10 == 21) ? 2 : 3];
        switch (i10) {
            case 1:
            case 6:
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                objArr[0] = "annotations";
                break;
            case 2:
            case 7:
                objArr[0] = "name";
                break;
            case 3:
            case 15:
                objArr[0] = "kind";
                break;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 8:
            case 17:
                objArr[0] = "source";
                break;
            case 5:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 9:
                objArr[0] = "contextReceiverParameters";
                break;
            case 10:
                objArr[0] = "typeParameters";
                break;
            case 11:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 12:
                objArr[0] = "visibility";
                break;
            case 13:
            case 18:
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
                break;
            case 14:
                objArr[0] = "newOwner";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i10 == 13) {
            objArr[1] = "initialize";
        } else if (i10 == 18) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i10 != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i10) {
            case 5:
            case 6:
            case 7:
            case 8:
                objArr[2] = "createJavaMethod";
                break;
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "initialize";
                break;
            case 13:
            case 18:
            case 21:
                break;
            case 14:
            case 15:
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
            case 17:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 13 && i10 != 18 && i10 != 21) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static e w1(InterfaceC2939m interfaceC2939m, p265sb.h hVar, Qb.f fVar, h0 h0Var, boolean z10) {
        if (interfaceC2939m == null) {
            m0(5);
        }
        if (hVar == null) {
            m0(6);
        }
        if (fVar == null) {
            m0(7);
        }
        if (h0Var == null) {
            m0(8);
        }
        return new e(interfaceC2939m, null, hVar, fVar, InterfaceC2928b.a.DECLARATION, h0Var, z10);
    }

    @Override // p293ub.AbstractC3027s
    public boolean X0() {
        return this.f2588U.f2595q;
    }

    @Override // p293ub.AbstractC3027s, p251rb.InterfaceC2927a
    public boolean l0() {
        return this.f2588U.f2596r;
    }

    @Override // p293ub.O
    public O v1(c0 c0Var, c0 c0Var2, List list, List list2, List list3, S s10, E e10, AbstractC2946u abstractC2946u, Map map) {
        if (list == null) {
            m0(9);
        }
        if (list2 == null) {
            m0(10);
        }
        if (list3 == null) {
            m0(11);
        }
        if (abstractC2946u == null) {
            m0(12);
        }
        O oV1 = super.v1(c0Var, c0Var2, list, list2, list3, s10, e10, abstractC2946u, map);
        m1(s.f41563a.a(oV1).a());
        if (oV1 == null) {
            m0(13);
        }
        return oV1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p293ub.O, p293ub.AbstractC3027s
    /* JADX INFO: renamed from: x1, reason: merged with bridge method [inline-methods] */
    public e v1(InterfaceC2939m interfaceC2939m, InterfaceC2951z interfaceC2951z, InterfaceC2928b.a aVar, Qb.f fVar, p265sb.h hVar, h0 h0Var) {
        if (interfaceC2939m == null) {
            m0(14);
        }
        if (aVar == null) {
            m0(15);
        }
        if (hVar == null) {
            m0(16);
        }
        if (h0Var == null) {
            m0(17);
        }
        g0 g0Var = (g0) interfaceC2951z;
        if (fVar == null) {
            fVar = getName();
        }
        e eVar = new e(interfaceC2939m, g0Var, hVar, fVar, aVar, h0Var, this.f2589V);
        eVar.z1(X0(), l0());
        return eVar;
    }

    @Override // Cb.a
    /* JADX INFO: renamed from: y1, reason: merged with bridge method [inline-methods] */
    public e L0(S s10, List list, S s11, Pair pair) {
        if (list == null) {
            m0(19);
        }
        if (s11 == null) {
            m0(20);
        }
        e eVar = (e) A().b(h.a(list, k(), this)).c(s11).r(s10 == null ? null : Ub.h.i(this, s10, p265sb.h.f43060m.b())).a().l().build();
        if (pair != null) {
            eVar.b1((InterfaceC2927a.InterfaceC0567a) pair.c(), pair.d());
        }
        if (eVar == null) {
            m0(21);
        }
        return eVar;
    }

    public void z1(boolean z10, boolean z11) {
        this.f2588U = c.f(z10, z11);
    }
}
