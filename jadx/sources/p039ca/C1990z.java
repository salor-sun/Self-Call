package p039ca;

import L9.c;
import Ma.v;
import Na.AbstractC1199u;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.types.EitherOfThree;
import expo.modules.kotlin.types.a;
import expo.modules.kotlin.types.b;
import java.util.List;
import p125ib.n;
import p125ib.p;

/* JADX INFO: renamed from: ca.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1990z extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f27923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f27924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n f27925c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f27926d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f27927e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final b f27928f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ExpectedType f27929g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ExpectedType f27930h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ExpectedType f27931i;

    public C1990z(a0 a0Var, n nVar) {
        p026bb.n.g(a0Var, "converterProvider");
        p026bb.n.g(nVar, "eitherType");
        p pVar = (p) AbstractC1199u.m0(nVar.n(), 0);
        n nVarC = pVar != null ? pVar.c() : null;
        if (nVarC == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        this.f27923a = nVarC;
        p pVar2 = (p) AbstractC1199u.m0(nVar.n(), 1);
        n nVarC2 = pVar2 != null ? pVar2.c() : null;
        if (nVarC2 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        this.f27924b = nVarC2;
        p pVar3 = (p) AbstractC1199u.m0(nVar.n(), 2);
        n nVarC3 = pVar3 != null ? pVar3.c() : null;
        if (nVarC3 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        this.f27925c = nVarC3;
        b bVarA = a0Var.a(nVarC);
        this.f27926d = bVarA;
        b bVarA2 = a0Var.a(nVarC2);
        this.f27927e = bVarA2;
        b bVarA3 = a0Var.a(nVarC3);
        this.f27928f = bVarA3;
        this.f27929g = bVarA.c();
        this.f27930h = bVarA2.c();
        this.f27931i = bVarA3.c();
    }

    @Override // expo.modules.kotlin.types.a, expo.modules.kotlin.types.b
    public boolean b() {
        return false;
    }

    @Override // expo.modules.kotlin.types.b
    public ExpectedType c() {
        return ExpectedType.INSTANCE.f(this.f27929g, this.f27930h, this.f27931i);
    }

    @Override // expo.modules.kotlin.types.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public EitherOfThree d(Object obj, c cVar, boolean z10) {
        p026bb.n.g(obj, "value");
        List listO = AbstractC1199u.o(this.f27923a, this.f27924b, this.f27925c);
        return new EitherOfThree(obj, AbstractC1199u.W0(C.d(obj, cVar, AbstractC1199u.o(v.a(this.f27929g, this.f27926d), v.a(this.f27930h, this.f27927e), v.a(this.f27931i, this.f27928f)), listO)), listO);
    }
}
