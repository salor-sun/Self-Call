package p167lb;

import Na.F;
import Qb.f;
import Tb.n;
import java.io.IOException;
import java.util.List;
import p125ib.j;
import p126ic.S;
import p251rb.InterfaceC2927a;
import p251rb.InterfaceC2951z;
import p251rb.Z;
import p251rb.c0;
import p251rb.t0;

/* JADX INFO: loaded from: classes2.dex */
public final class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e1 f39048a = new e1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final n f39049b = n.f16886h;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f39050a;

        static {
            int[] iArr = new int[j.a.values().length];
            try {
                iArr[j.a.EXTENSION_RECEIVER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[j.a.INSTANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[j.a.VALUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f39050a = iArr;
        }
    }

    private e1() {
    }

    private final void c(StringBuilder sb2, c0 c0Var) {
        if (c0Var != null) {
            S type = c0Var.getType();
            p026bb.n.f(type, "getType(...)");
            sb2.append(l(type));
            sb2.append(".");
        }
    }

    private final void d(StringBuilder sb2, InterfaceC2927a interfaceC2927a) {
        c0 c0VarI = j1.i(interfaceC2927a);
        c0 c0VarT = interfaceC2927a.T();
        c(sb2, c0VarI);
        boolean z10 = (c0VarI == null || c0VarT == null) ? false : true;
        if (z10) {
            sb2.append("(");
        }
        c(sb2, c0VarT);
        if (z10) {
            sb2.append(")");
        }
    }

    private final String e(InterfaceC2927a interfaceC2927a) {
        if (interfaceC2927a instanceof Z) {
            return k((Z) interfaceC2927a);
        }
        if (interfaceC2927a instanceof InterfaceC2951z) {
            return f((InterfaceC2951z) interfaceC2927a);
        }
        throw new IllegalStateException(("Illegal callable: " + interfaceC2927a).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence g(t0 t0Var) {
        e1 e1Var = f39048a;
        S type = t0Var.getType();
        p026bb.n.f(type, "getType(...)");
        return e1Var.l(type);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence i(t0 t0Var) {
        e1 e1Var = f39048a;
        S type = t0Var.getType();
        p026bb.n.f(type, "getType(...)");
        return e1Var.l(type);
    }

    public final String f(InterfaceC2951z interfaceC2951z) throws IOException {
        p026bb.n.g(interfaceC2951z, "descriptor");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("fun ");
        e1 e1Var = f39048a;
        e1Var.d(sb2, interfaceC2951z);
        n nVar = f39049b;
        f name = interfaceC2951z.getName();
        p026bb.n.f(name, "getName(...)");
        sb2.append(nVar.R(name, true));
        List listK = interfaceC2951z.k();
        p026bb.n.f(listK, "getValueParameters(...)");
        F.q0(listK, sb2, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : "(", (124 & 8) == 0 ? ")" : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : c1.f39031q);
        sb2.append(": ");
        S sE = interfaceC2951z.e();
        p026bb.n.d(sE);
        sb2.append(e1Var.l(sE));
        return sb2.toString();
    }

    public final String h(InterfaceC2951z interfaceC2951z) throws IOException {
        p026bb.n.g(interfaceC2951z, "invoke");
        StringBuilder sb2 = new StringBuilder();
        e1 e1Var = f39048a;
        e1Var.d(sb2, interfaceC2951z);
        List listK = interfaceC2951z.k();
        p026bb.n.f(listK, "getValueParameters(...)");
        F.q0(listK, sb2, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : "(", (124 & 8) == 0 ? ")" : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : d1.f39045q);
        sb2.append(" -> ");
        S sE = interfaceC2951z.e();
        p026bb.n.d(sE);
        sb2.append(e1Var.l(sE));
        return sb2.toString();
    }

    public final String j(C2655y0 c2655y0) {
        p026bb.n.g(c2655y0, "parameter");
        StringBuilder sb2 = new StringBuilder();
        int i10 = a.f39050a[c2655y0.l().ordinal()];
        if (i10 == 1) {
            sb2.append("extension receiver parameter");
        } else if (i10 == 2) {
            sb2.append("instance parameter");
        } else {
            if (i10 != 3) {
                throw new Ma.n();
            }
            sb2.append("parameter #" + c2655y0.getIndex() + ' ' + c2655y0.getName());
        }
        sb2.append(" of ");
        sb2.append(f39048a.e(c2655y0.r().j0()));
        return sb2.toString();
    }

    public final String k(Z z10) {
        p026bb.n.g(z10, "descriptor");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(z10.S() ? "var " : "val ");
        e1 e1Var = f39048a;
        e1Var.d(sb2, z10);
        n nVar = f39049b;
        f name = z10.getName();
        p026bb.n.f(name, "getName(...)");
        sb2.append(nVar.R(name, true));
        sb2.append(": ");
        S type = z10.getType();
        p026bb.n.f(type, "getType(...)");
        sb2.append(e1Var.l(type));
        return sb2.toString();
    }

    public final String l(S s10) {
        p026bb.n.g(s10, "type");
        return f39049b.S(s10);
    }
}
