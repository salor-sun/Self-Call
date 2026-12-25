package Ab;

import Na.AbstractC1199u;
import java.util.List;
import p126ic.A0;
import p251rb.InterfaceC2927a;
import p251rb.InterfaceC2931e;
import p251rb.c0;
import p251rb.g0;
import p251rb.t0;

/* JADX INFO: renamed from: Ab.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0644q implements Ub.j {

    /* JADX INFO: renamed from: Ab.q$a */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f635a;

        static {
            int[] iArr = new int[Ub.o.i.a.values().length];
            try {
                iArr[Ub.o.i.a.OVERRIDABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f635a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p126ic.S d(t0 t0Var) {
        return t0Var.getType();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Ub.j
    public Ub.j.b a(InterfaceC2927a interfaceC2927a, InterfaceC2927a interfaceC2927a2, InterfaceC2931e interfaceC2931e) {
        p026bb.n.g(interfaceC2927a, "superDescriptor");
        p026bb.n.g(interfaceC2927a2, "subDescriptor");
        if (interfaceC2927a2 instanceof Cb.e) {
            Cb.e eVar = (Cb.e) interfaceC2927a2;
            List typeParameters = eVar.getTypeParameters();
            p026bb.n.f(typeParameters, "getTypeParameters(...)");
            if (typeParameters.isEmpty()) {
                Ub.o.i iVarW = Ub.o.w(interfaceC2927a, interfaceC2927a2);
                A0 a10 = null;
                Object[] objArr = 0;
                if ((iVarW != null ? iVarW.c() : null) != null) {
                    return Ub.j.b.UNKNOWN;
                }
                List listK = eVar.k();
                p026bb.n.f(listK, "getValueParameters(...)");
                p294uc.i iVarJ = p294uc.l.J(AbstractC1199u.Z(listK), C0643p.f634q);
                p126ic.S sE = eVar.e();
                p026bb.n.d(sE);
                p294uc.i iVarM = p294uc.l.M(iVarJ, sE);
                c0 c0VarT = eVar.T();
                for (p126ic.S s10 : p294uc.l.L(iVarM, AbstractC1199u.p(c0VarT != null ? c0VarT.getType() : null))) {
                    if (!s10.S0().isEmpty() && !(s10.X0() instanceof Fb.k)) {
                        return Ub.j.b.UNKNOWN;
                    }
                }
                InterfaceC2927a interfaceC2927aBuild = (InterfaceC2927a) interfaceC2927a.c(new Fb.i(a10, 1, objArr == true ? 1 : 0).c());
                if (interfaceC2927aBuild == null) {
                    return Ub.j.b.UNKNOWN;
                }
                if (interfaceC2927aBuild instanceof g0) {
                    g0 g0Var = (g0) interfaceC2927aBuild;
                    List typeParameters2 = g0Var.getTypeParameters();
                    p026bb.n.f(typeParameters2, "getTypeParameters(...)");
                    if (!typeParameters2.isEmpty()) {
                        interfaceC2927aBuild = g0Var.A().o(AbstractC1199u.l()).build();
                        p026bb.n.d(interfaceC2927aBuild);
                    }
                }
                Ub.o.i.a aVarC = Ub.o.f17503f.F(interfaceC2927aBuild, interfaceC2927a2, false).c();
                p026bb.n.f(aVarC, "getResult(...)");
                return a.f635a[aVarC.ordinal()] == 1 ? Ub.j.b.OVERRIDABLE : Ub.j.b.UNKNOWN;
            }
        }
        return Ub.j.b.UNKNOWN;
    }

    @Override // Ub.j
    public Ub.j.a b() {
        return Ub.j.a.SUCCESS_ONLY;
    }
}
