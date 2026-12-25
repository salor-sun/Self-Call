package p039ca;

import L9.c;
import Ma.v;
import Na.AbstractC1199u;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.types.Either;
import expo.modules.kotlin.types.a;
import expo.modules.kotlin.types.b;
import java.util.List;
import p125ib.n;
import p125ib.p;

/* JADX INFO: loaded from: classes2.dex */
public final class A extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f27830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f27831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f27832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f27833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ExpectedType f27834e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ExpectedType f27835f;

    public A(a0 a0Var, n nVar) {
        p026bb.n.g(a0Var, "converterProvider");
        p026bb.n.g(nVar, "eitherType");
        p pVar = (p) AbstractC1199u.m0(nVar.n(), 0);
        n nVarC = pVar != null ? pVar.c() : null;
        if (nVarC == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        this.f27830a = nVarC;
        p pVar2 = (p) AbstractC1199u.m0(nVar.n(), 1);
        n nVarC2 = pVar2 != null ? pVar2.c() : null;
        if (nVarC2 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        this.f27831b = nVarC2;
        b bVarA = a0Var.a(nVarC);
        this.f27832c = bVarA;
        b bVarA2 = a0Var.a(nVarC2);
        this.f27833d = bVarA2;
        this.f27834e = bVarA.c();
        this.f27835f = bVarA2.c();
    }

    @Override // expo.modules.kotlin.types.a, expo.modules.kotlin.types.b
    public boolean b() {
        return false;
    }

    @Override // expo.modules.kotlin.types.b
    public ExpectedType c() {
        return ExpectedType.INSTANCE.f(this.f27834e, this.f27835f);
    }

    @Override // expo.modules.kotlin.types.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Either d(Object obj, c cVar, boolean z10) {
        p026bb.n.g(obj, "value");
        List listO = AbstractC1199u.o(this.f27830a, this.f27831b);
        return new Either(obj, AbstractC1199u.W0(C.d(obj, cVar, AbstractC1199u.o(v.a(this.f27834e, this.f27832c), v.a(this.f27835f, this.f27833d)), listO)), listO);
    }
}
