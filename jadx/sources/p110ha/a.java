package p110ha;

import L9.c;
import L9.e;
import L9.p;
import L9.u;
import Ma.D;
import android.content.Context;
import android.view.View;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;
import expo.modules.adapters.react.NativeModulesProxy;
import expo.modules.kotlin.views.b;
import expo.modules.kotlin.views.r;
import kotlin.jvm.functions.Function1;
import p026bb.n;
import p039ca.M;
import p039ca.N;
import p095g9.d;

/* JADX INFO: loaded from: classes2.dex */
public class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f37310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final View f37311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Function1 f37312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f37313d;

    public a(String str, View view, Function1 function1) {
        n.g(str, "name");
        n.g(view, "view");
        this.f37310a = str;
        this.f37311b = view;
        this.f37312c = function1;
    }

    private final WritableMap a(Object obj) {
        Object objB = M.b(M.f27847a, obj, null, false, 6, null);
        if ((objB instanceof D) || objB == null) {
            return null;
        }
        if (objB instanceof WritableMap) {
            return (WritableMap) objB;
        }
        WritableMap writableMapB = M.b.f27848a.b();
        N.b(writableMapB, "payload", objB);
        return writableMapB;
    }

    @Override // p110ha.b
    public void c(Object obj) {
        Context context = this.f37311b.getContext();
        n.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        NativeModulesProxy nativeModulesProxyA = u.a((ReactContext) context);
        if (nativeModulesProxyA == null) {
            return;
        }
        c cVarF = nativeModulesProxyA.getKotlinInteropModuleRegistry().f();
        if (!this.f37313d) {
            p pVarR = cVarF.r().h().r(this.f37311b.getClass());
            if (pVarR == null) {
                d.g(e.a(), "⚠️ Cannot get module holder for " + this.f37311b.getClass(), null, 2, null);
                return;
            }
            r rVarY = cVarF.r().h().y(pVarR, this.f37311b.getClass());
            b bVarC = rVarY != null ? rVarY.c() : null;
            if (bVarC == null) {
                d.g(e.a(), "⚠️ Cannot get callbacks for " + pVarR.g().getClass(), null, 2, null);
                return;
            }
            String[] strArrA = bVarC.a();
            int length = strArrA.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    d.g(e.a(), "⚠️ Event " + this.f37310a + " wasn't exported from " + pVarR.g().getClass(), null, 2, null);
                    return;
                }
                if (n.c(strArrA[i10], this.f37310a)) {
                    this.f37313d = true;
                    break;
                }
                i10++;
            }
        }
        S9.b bVarN = cVarF.n();
        if (bVarN != null) {
            View view = this.f37311b;
            String str = this.f37310a;
            WritableMap writableMapA = a(obj);
            Function1 function1 = this.f37312c;
            bVarN.f(view, str, writableMapA, function1 != null ? (Short) function1.c(obj) : null);
        }
    }
}
