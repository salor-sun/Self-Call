package U9;

import com.facebook.react.bridge.BaseJavaModule;
import kotlin.jvm.functions.Function1;
import p039ca.C1967b;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends s {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(String str, C1967b[] c1967bArr, Function1 function1) {
        super(str, c1967bArr, function1);
        p026bb.n.g(str, "name");
        p026bb.n.g(c1967bArr, "desiredArgsTypes");
        p026bb.n.g(function1, "body");
    }

    @Override // U9.s, U9.e
    public void s(Object[] objArr, L9.s sVar, L9.c cVar) {
        p026bb.n.g(objArr, "args");
        p026bb.n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
        p026bb.n.g(cVar, "appContext");
        sVar.a(((Boolean) u().c(a.c(this, objArr, cVar, false, 4, null))).booleanValue());
    }
}
