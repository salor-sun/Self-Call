package U9;

import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.JNIFunctionBody;
import expo.modules.kotlin.jni.decorators.JSDecoratorsBridgingObject;
import kotlin.jvm.functions.Function1;
import p039ca.C1967b;
import p039ca.X;

/* JADX INFO: loaded from: classes2.dex */
public final class r extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final X f17473g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Function1 f17474h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(String str, C1967b[] c1967bArr, X x10, Function1 function1) {
        super(str, c1967bArr);
        p026bb.n.g(str, "name");
        p026bb.n.g(c1967bArr, "argTypes");
        p026bb.n.g(x10, "returnType");
        p026bb.n.g(function1, "body");
        this.f17473g = x10;
        this.f17474h = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object p(r rVar, String str, L9.c cVar, Object[] objArr) throws T9.o {
        CodedException unexpectedException;
        p026bb.n.g(objArr, "args");
        try {
            return rVar.f17473g.b(rVar.n(objArr, cVar));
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
            throw new T9.o(rVar.g(), str, unexpectedException);
        }
    }

    @Override // U9.a
    public void a(L9.c cVar, JSDecoratorsBridgingObject jSDecoratorsBridgingObject, String str) {
        p026bb.n.g(cVar, "appContext");
        p026bb.n.g(jSDecoratorsBridgingObject, "jsObject");
        p026bb.n.g(str, "moduleName");
        jSDecoratorsBridgingObject.registerSyncFunction(g(), i(), j(), (ExpectedType[]) e().toArray(new ExpectedType[0]), o(str, cVar));
    }

    public final Object n(Object[] objArr, L9.c cVar) {
        p026bb.n.g(objArr, "args");
        return this.f17474h.c(a.c(this, objArr, cVar, false, 4, null));
    }

    public final JNIFunctionBody o(final String str, final L9.c cVar) {
        p026bb.n.g(str, "moduleName");
        return new JNIFunctionBody() { // from class: U9.q
            @Override // expo.modules.kotlin.jni.JNIFunctionBody
            public final Object invoke(Object[] objArr) {
                return r.p(this.f17470a, str, cVar, objArr);
            }
        };
    }
}
