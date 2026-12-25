package S9;

import L9.p;
import L9.x;
import Na.AbstractC1193n;
import android.os.Bundle;
import expo.modules.kotlin.jni.JNIUtils;
import expo.modules.kotlin.jni.JavaScriptModuleObject_;
import java.lang.ref.WeakReference;
import java.util.Map;
import p026bb.n;
import p039ca.N;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p f16249c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(p pVar, p081f9.a aVar, WeakReference weakReference) {
        super(aVar, weakReference);
        n.g(pVar, "moduleHolder");
        n.g(aVar, "legacyEventEmitter");
        n.g(weakReference, "reactContextHolder");
        this.f16249c = pVar;
    }

    private final void d(String str) {
        String[] strArrA;
        g gVarD = this.f16249c.e().d();
        if (gVarD == null || (strArrA = gVarD.a()) == null || !AbstractC1193n.M(strArrA, str)) {
            throw new IllegalArgumentException(("Unsupported event: " + str + ".").toString());
        }
    }

    private final void e(String str, Map map) throws Exception {
        x xVarF = this.f16249c.g().f();
        JavaScriptModuleObject_ javaScriptModuleObject_I = this.f16249c.i();
        if (javaScriptModuleObject_I == null) {
            return;
        }
        try {
            JNIUtils.INSTANCE.a(javaScriptModuleObject_I, xVarF.f(), str, map);
        } catch (Exception e10) {
            if (javaScriptModuleObject_I.b()) {
                throw e10;
            }
        }
    }

    @Override // S9.h, p081f9.a
    public void a(String str, Bundle bundle) throws Exception {
        n.g(str, "eventName");
        d(str);
        e(str, bundle != null ? N.t(bundle) : null);
    }

    @Override // S9.h, S9.b
    public void b(String str, Map map) throws Exception {
        n.g(str, "eventName");
        d(str);
        e(str, map != null ? N.u(map) : null);
    }
}
