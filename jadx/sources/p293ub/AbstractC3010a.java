package p293ub;

import Qb.f;
import Yb.e;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p012ab.a;
import p027bc.k;
import p027bc.t;
import p112hc.i;
import p112hc.n;
import p126ic.AbstractC2530d0;
import p126ic.E0;
import p126ic.G0;
import p126ic.J0;
import p126ic.V;
import p140jc.g;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;
import p251rb.InterfaceC2941o;
import p251rb.c0;
import p251rb.l0;

/* JADX INFO: renamed from: ub.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3010a extends z {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final f f43944r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected final i f43945s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final i f43946t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final i f43947u;

    /* JADX INFO: renamed from: ub.a$a, reason: collision with other inner class name */
    class C0594a implements a {

        /* JADX INFO: renamed from: ub.a$a$a, reason: collision with other inner class name */
        class C0595a implements Function1 {
            C0595a() {
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public AbstractC2530d0 c(g gVar) {
                InterfaceC2934h interfaceC2934hF = gVar.f(AbstractC3010a.this);
                if (interfaceC2934hF == null) {
                    return (AbstractC2530d0) AbstractC3010a.this.f43945s.invoke();
                }
                if (interfaceC2934hF instanceof l0) {
                    return V.c((l0) interfaceC2934hF, J0.g(interfaceC2934hF.n().b()));
                }
                return interfaceC2934hF instanceof z ? J0.u(interfaceC2934hF.n().q(gVar), ((z) interfaceC2934hF).x0(gVar), this) : interfaceC2934hF.r();
            }
        }

        C0594a() {
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC2530d0 invoke() {
            AbstractC3010a abstractC3010a = AbstractC3010a.this;
            return J0.v(abstractC3010a, abstractC3010a.b0(), new C0595a());
        }
    }

    /* JADX INFO: renamed from: ub.a$b */
    class b implements a {
        b() {
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public k invoke() {
            return new p027bc.g(AbstractC3010a.this.b0());
        }
    }

    /* JADX INFO: renamed from: ub.a$c */
    class c implements a {
        c() {
        }

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c0 invoke() {
            return new C3028t(AbstractC3010a.this);
        }
    }

    public AbstractC3010a(n nVar, f fVar) {
        if (nVar == null) {
            J0(0);
        }
        if (fVar == null) {
            J0(1);
        }
        this.f43944r = fVar;
        this.f43945s = nVar.c(new C0594a());
        this.f43946t = nVar.c(new b());
        this.f43947u = nVar.c(new c());
    }

    private static /* synthetic */ void J0(int i10) {
        String str = (i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 6 || i10 == 9 || i10 == 12 || i10 == 14 || i10 == 16 || i10 == 17 || i10 == 19 || i10 == 20) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 6 || i10 == 9 || i10 == 12 || i10 == 14 || i10 == 16 || i10 == 17 || i10 == 19 || i10 == 20) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
            case 3:
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 5:
            case 6:
            case 9:
            case 12:
            case 14:
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
            case 17:
            case 19:
            case 20:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
                break;
            case 7:
            case 13:
                objArr[0] = "typeArguments";
                break;
            case 8:
            case 11:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 10:
            case 15:
                objArr[0] = "typeSubstitution";
                break;
            case 18:
                objArr[0] = "substitutor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i10 == 2) {
            objArr[1] = "getName";
        } else if (i10 == 3) {
            objArr[1] = "getOriginal";
        } else if (i10 == 4) {
            objArr[1] = "getUnsubstitutedInnerClassesScope";
        } else if (i10 == 5) {
            objArr[1] = "getThisAsReceiverParameter";
        } else if (i10 == 6) {
            objArr[1] = "getContextReceivers";
        } else if (i10 == 9 || i10 == 12 || i10 == 14 || i10 == 16) {
            objArr[1] = "getMemberScope";
        } else if (i10 == 17) {
            objArr[1] = "getUnsubstitutedMemberScope";
        } else if (i10 == 19) {
            objArr[1] = "substitute";
        } else if (i10 != 20) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
        } else {
            objArr[1] = "getDefaultType";
        }
        switch (i10) {
            case 2:
            case 3:
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 5:
            case 6:
            case 9:
            case 12:
            case 14:
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
            case 17:
            case 19:
            case 20:
                break;
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
                objArr[2] = "getMemberScope";
                break;
            case 18:
                objArr[2] = "substitute";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 2 && i10 != 3 && i10 != 4 && i10 != 5 && i10 != 6 && i10 != 9 && i10 != 12 && i10 != 14 && i10 != 16 && i10 != 17 && i10 != 19 && i10 != 20) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p251rb.j0
    /* JADX INFO: renamed from: M0 */
    public InterfaceC2931e c(G0 g10) {
        if (g10 == null) {
            J0(18);
        }
        return g10.k() ? this : new C3033y(this, g10);
    }

    @Override // p251rb.InterfaceC2931e
    public c0 Q0() {
        c0 c0Var = (c0) this.f43947u.invoke();
        if (c0Var == null) {
            J0(5);
        }
        return c0Var;
    }

    @Override // p251rb.InterfaceC2939m
    public Object U(InterfaceC2941o interfaceC2941o, Object obj) {
        return interfaceC2941o.h(this, obj);
    }

    @Override // p251rb.InterfaceC2931e
    public k Y() {
        k kVar = (k) this.f43946t.invoke();
        if (kVar == null) {
            J0(4);
        }
        return kVar;
    }

    @Override // p251rb.InterfaceC2931e
    public k b0() {
        k kVarX0 = x0(e.r(Ub.i.g(this)));
        if (kVarX0 == null) {
            J0(17);
        }
        return kVarX0;
    }

    @Override // p251rb.InterfaceC2931e
    public List d0() {
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            J0(6);
        }
        return list;
    }

    @Override // p251rb.InterfaceC2931e
    public k e0(E0 e10) {
        if (e10 == null) {
            J0(15);
        }
        k kVarM0 = m0(e10, e.r(Ub.i.g(this)));
        if (kVarM0 == null) {
            J0(16);
        }
        return kVarM0;
    }

    @Override // p251rb.J
    public f getName() {
        f fVar = this.f43944r;
        if (fVar == null) {
            J0(2);
        }
        return fVar;
    }

    @Override // p293ub.z
    public k m0(E0 e10, g gVar) {
        if (e10 == null) {
            J0(10);
        }
        if (gVar == null) {
            J0(11);
        }
        if (!e10.f()) {
            return new t(x0(gVar), G0.g(e10));
        }
        k kVarX0 = x0(gVar);
        if (kVarX0 == null) {
            J0(12);
        }
        return kVarX0;
    }

    @Override // p251rb.InterfaceC2931e, p251rb.InterfaceC2934h
    public AbstractC2530d0 r() {
        AbstractC2530d0 abstractC2530d0 = (AbstractC2530d0) this.f43945s.invoke();
        if (abstractC2530d0 == null) {
            J0(20);
        }
        return abstractC2530d0;
    }

    @Override // p251rb.InterfaceC2939m
    public InterfaceC2931e a() {
        return this;
    }
}
