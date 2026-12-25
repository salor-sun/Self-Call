package expo.modules.kotlin.types;

import Na.AbstractC1199u;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.SingleType;
import p039ca.a0;
import p125ib.n;
import p125ib.p;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f35020a;

    public d(a0 a0Var, n nVar) {
        p026bb.n.g(a0Var, "converterProvider");
        p026bb.n.g(nVar, "innerType");
        n nVarC = ((p) AbstractC1199u.j0(nVar.n())).c();
        if (nVarC == null) {
            throw new IllegalArgumentException("The ValueOrUndefined type should contain the argument type.");
        }
        this.f35020a = a0Var.a(nVarC);
    }

    @Override // expo.modules.kotlin.types.b
    public boolean b() {
        return false;
    }

    @Override // expo.modules.kotlin.types.b
    public ExpectedType c() {
        return new ExpectedType(new SingleType(V9.a.f17987O, new ExpectedType[]{this.f35020a.c()}));
    }

    @Override // expo.modules.kotlin.types.b
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public ValueOrUndefined a(Object obj, L9.c cVar, boolean z10) {
        return obj instanceof ValueOrUndefined.b ? ValueOrUndefined.b.f35018b : new ValueOrUndefined.c(b.a.a(this.f35020a, obj, cVar, false, 4, null));
    }
}
