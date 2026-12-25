package p039ca;

import L9.c;
import Na.AbstractC1199u;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.JavaScriptFunction;
import expo.modules.kotlin.types.a;
import p125ib.n;
import p125ib.p;

/* JADX INFO: loaded from: classes2.dex */
public final class O extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f27849a;

    public O(n nVar) {
        p026bb.n.g(nVar, "type");
        this.f27849a = nVar;
    }

    @Override // expo.modules.kotlin.types.a, expo.modules.kotlin.types.b
    public boolean b() {
        return false;
    }

    @Override // expo.modules.kotlin.types.b
    public ExpectedType c() {
        return new ExpectedType(V9.a.f17984L);
    }

    @Override // expo.modules.kotlin.types.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public JavaScriptFunction d(Object obj, c cVar, boolean z10) {
        p026bb.n.g(obj, "value");
        JavaScriptFunction javaScriptFunction = (JavaScriptFunction) obj;
        n nVarC = ((p) AbstractC1199u.j0(this.f27849a.n())).c();
        if (nVarC == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        javaScriptFunction.b(nVarC);
        return javaScriptFunction;
    }
}
