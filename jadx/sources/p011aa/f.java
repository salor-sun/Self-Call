package p011aa;

import L9.c;
import T9.e;
import com.facebook.react.bridge.Dynamic;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.sharedobjects.SharedObject;
import expo.modules.kotlin.types.a;
import p125ib.n;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f20023a;

    public f(n nVar) {
        p026bb.n.g(nVar, "type");
        this.f20023a = nVar;
    }

    @Override // expo.modules.kotlin.types.a, expo.modules.kotlin.types.b
    public boolean b() {
        return false;
    }

    @Override // expo.modules.kotlin.types.b
    public ExpectedType c() {
        return new ExpectedType(V9.a.f17983K, V9.a.f17992u);
    }

    @Override // expo.modules.kotlin.types.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public SharedObject d(Object obj, c cVar, boolean z10) throws e {
        p026bb.n.g(obj, "value");
        int iB = c.b(obj instanceof Dynamic ? ((Dynamic) obj).asInt() : ((Integer) obj).intValue());
        if (cVar == null) {
            throw new e();
        }
        SharedObject sharedObjectF = c.f(iB, cVar.r());
        p026bb.n.e(sharedObjectF, "null cannot be cast to non-null type T of expo.modules.kotlin.sharedobjects.SharedObjectTypeConverter");
        return sharedObjectF;
    }
}
