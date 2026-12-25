package p039ca;

import L9.c;
import Ma.v;
import Na.AbstractC1199u;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.types.EitherOfFour;
import expo.modules.kotlin.types.a;
import expo.modules.kotlin.types.b;
import p125ib.n;
import p125ib.p;

/* JADX INFO: renamed from: ca.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1989y extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f27911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f27912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n f27913c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n f27914d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f27915e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final b f27916f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b f27917g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final b f27918h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ExpectedType f27919i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ExpectedType f27920j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final ExpectedType f27921k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final ExpectedType f27922l;

    public C1989y(a0 a0Var, n nVar) {
        p026bb.n.g(a0Var, "converterProvider");
        p026bb.n.g(nVar, "eitherType");
        p pVar = (p) AbstractC1199u.m0(nVar.n(), 0);
        n nVarC = pVar != null ? pVar.c() : null;
        if (nVarC == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        this.f27911a = nVarC;
        p pVar2 = (p) AbstractC1199u.m0(nVar.n(), 1);
        n nVarC2 = pVar2 != null ? pVar2.c() : null;
        if (nVarC2 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        this.f27912b = nVarC2;
        p pVar3 = (p) AbstractC1199u.m0(nVar.n(), 2);
        n nVarC3 = pVar3 != null ? pVar3.c() : null;
        if (nVarC3 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        this.f27913c = nVarC3;
        p pVar4 = (p) AbstractC1199u.m0(nVar.n(), 3);
        n nVarC4 = pVar4 != null ? pVar4.c() : null;
        if (nVarC4 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        this.f27914d = nVarC4;
        b bVarA = a0Var.a(nVarC);
        this.f27915e = bVarA;
        b bVarA2 = a0Var.a(nVarC2);
        this.f27916f = bVarA2;
        b bVarA3 = a0Var.a(nVarC3);
        this.f27917g = bVarA3;
        b bVarA4 = a0Var.a(nVarC4);
        this.f27918h = bVarA4;
        this.f27919i = bVarA.c();
        this.f27920j = bVarA2.c();
        this.f27921k = bVarA3.c();
        this.f27922l = bVarA4.c();
    }

    @Override // expo.modules.kotlin.types.a, expo.modules.kotlin.types.b
    public boolean b() {
        return false;
    }

    @Override // expo.modules.kotlin.types.b
    public ExpectedType c() {
        return ExpectedType.INSTANCE.f(this.f27919i, this.f27920j, this.f27921k, this.f27922l);
    }

    @Override // expo.modules.kotlin.types.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public EitherOfFour d(Object obj, c cVar, boolean z10) {
        p026bb.n.g(obj, "value");
        return new EitherOfFour(obj, AbstractC1199u.W0(C.d(obj, cVar, AbstractC1199u.o(v.a(this.f27919i, this.f27915e), v.a(this.f27920j, this.f27916f), v.a(this.f27921k, this.f27917g), v.a(this.f27922l, this.f27918h)), AbstractC1199u.o(this.f27911a, this.f27912b, this.f27913c, this.f27914d))), AbstractC1199u.o(this.f27911a, this.f27912b, this.f27913c, this.f27914d));
    }
}
