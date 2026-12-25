package U9;

import com.facebook.react.bridge.BaseJavaModule;
import kotlin.jvm.functions.Function2;
import p039ca.C1967b;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Function2 f17449h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(String str, C1967b[] c1967bArr, Function2 function2) {
        super(str, c1967bArr);
        p026bb.n.g(str, "name");
        p026bb.n.g(c1967bArr, "desiredArgsTypes");
        p026bb.n.g(function2, "body");
        this.f17449h = function2;
    }

    @Override // U9.e
    public void s(Object[] objArr, L9.s sVar, L9.c cVar) {
        p026bb.n.g(objArr, "args");
        p026bb.n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
        p026bb.n.g(cVar, "appContext");
        this.f17449h.w(a.c(this, objArr, cVar, false, 4, null), sVar);
    }
}
