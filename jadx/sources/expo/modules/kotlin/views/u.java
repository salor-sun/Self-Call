package expo.modules.kotlin.views;

import android.view.View;
import expo.modules.kotlin.jni.ExpectedType;

/* JADX INFO: loaded from: classes2.dex */
public final class u extends expo.modules.kotlin.types.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p125ib.n f35066a;

    public u(p125ib.n nVar) {
        p026bb.n.g(nVar, "type");
        this.f35066a = nVar;
    }

    @Override // expo.modules.kotlin.types.a, expo.modules.kotlin.types.b
    public boolean b() {
        return false;
    }

    @Override // expo.modules.kotlin.types.b
    public ExpectedType c() {
        return new ExpectedType(V9.a.f17992u, V9.a.f17982J);
    }

    @Override // expo.modules.kotlin.types.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public View d(Object obj, L9.c cVar, boolean z10) throws T9.l, T9.g, T9.e {
        p026bb.n.g(obj, "value");
        if (cVar == null) {
            throw new T9.e();
        }
        cVar.e();
        int iIntValue = ((Integer) obj).intValue();
        View viewH = cVar.h(iIntValue);
        if (viewH != null) {
            return viewH;
        }
        p125ib.e eVarD = this.f35066a.d();
        p026bb.n.e(eVarD, "null cannot be cast to non-null type kotlin.reflect.KClass<*>");
        throw new T9.l((p125ib.d) eVarD, iIntValue);
    }
}
