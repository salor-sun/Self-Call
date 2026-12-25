package p293ub;

import Qb.f;
import Wb.g;
import p012ab.a;
import p112hc.j;
import p126ic.S;
import p251rb.InterfaceC2939m;
import p251rb.h0;
import p265sb.h;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Y extends X {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f43941v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected j f43942w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected a f43943x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y(InterfaceC2939m interfaceC2939m, h hVar, f fVar, S s10, boolean z10, h0 h0Var) {
        super(interfaceC2939m, hVar, fVar, s10, h0Var);
        if (interfaceC2939m == null) {
            m0(0);
        }
        if (hVar == null) {
            m0(1);
        }
        if (fVar == null) {
            m0(2);
        }
        if (h0Var == null) {
            m0(3);
        }
        this.f43941v = z10;
    }

    private static /* synthetic */ void m0(int i10) {
        Object[] objArr = new Object[3];
        if (i10 == 1) {
            objArr[0] = "annotations";
        } else if (i10 == 2) {
            objArr[0] = "name";
        } else if (i10 == 3) {
            objArr[0] = "source";
        } else if (i10 == 4 || i10 == 5) {
            objArr[0] = "compileTimeInitializerFactory";
        } else {
            objArr[0] = "containingDeclaration";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorWithInitializerImpl";
        if (i10 == 4) {
            objArr[2] = "setCompileTimeInitializerFactory";
        } else if (i10 != 5) {
            objArr[2] = "<init>";
        } else {
            objArr[2] = "setCompileTimeInitializer";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public void R0(j jVar, a aVar) {
        if (aVar == null) {
            m0(5);
        }
        this.f43943x = aVar;
        if (jVar == null) {
            jVar = (j) aVar.invoke();
        }
        this.f43942w = jVar;
    }

    @Override // p251rb.u0
    public boolean S() {
        return this.f43941v;
    }

    public void S0(a aVar) {
        if (aVar == null) {
            m0(4);
        }
        R0(null, aVar);
    }

    @Override // p251rb.u0
    public g s0() {
        j jVar = this.f43942w;
        if (jVar != null) {
            return (g) jVar.invoke();
        }
        return null;
    }
}
