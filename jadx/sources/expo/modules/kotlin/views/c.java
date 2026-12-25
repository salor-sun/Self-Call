package expo.modules.kotlin.views;

import Ma.D;
import T9.x;
import android.view.View;
import com.facebook.react.bridge.Dynamic;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import kotlin.jvm.functions.Function2;
import p026bb.E;
import p039ca.C1967b;

/* JADX INFO: loaded from: classes2.dex */
public class c extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Function2 f35027c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f35028d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String str, C1967b c1967b, Function2 function2) {
        super(str, c1967b);
        p026bb.n.g(str, "name");
        p026bb.n.g(c1967b, "propType");
        p026bb.n.g(function2, "setter");
        this.f35027c = function2;
        this.f35028d = c1967b.g().f();
    }

    @Override // expo.modules.kotlin.views.a
    public void c(Dynamic dynamic, View view, L9.c cVar) throws x {
        CodedException unexpectedException;
        p026bb.n.g(dynamic, "prop");
        p026bb.n.g(view, "onView");
        try {
            this.f35027c.w(view, C1967b.c(b(), dynamic, cVar, false, 4, null));
            D d10 = D.f10906a;
        } catch (Throwable th) {
            if (th instanceof CodedException) {
                unexpectedException = (CodedException) th;
            } else if (th instanceof p053d9.a) {
                p053d9.a aVar = (p053d9.a) th;
                String strA = aVar.a();
                p026bb.n.f(strA, "getCode(...)");
                unexpectedException = new CodedException(strA, aVar.getMessage(), aVar.getCause());
            } else {
                unexpectedException = new UnexpectedException(th);
            }
            throw new x(a(), E.b(view.getClass()), unexpectedException);
        }
    }
}
