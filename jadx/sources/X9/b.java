package X9;

import expo.modules.kotlin.jni.JNINoArgsFunctionBody;
import expo.modules.kotlin.jni.decorators.JSDecoratorsBridgingObject;
import p039ca.M;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f18626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p012ab.a f18627b;

    public b(String str, p012ab.a aVar) {
        p026bb.n.g(str, "name");
        p026bb.n.g(aVar, "getter");
        this.f18626a = str;
        this.f18627b = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object c(b bVar) {
        return M.b(M.f27847a, bVar.f18627b.invoke(), null, false, 6, null);
    }

    public final void b(JSDecoratorsBridgingObject jSDecoratorsBridgingObject) {
        p026bb.n.g(jSDecoratorsBridgingObject, "jsObject");
        jSDecoratorsBridgingObject.registerConstant(this.f18626a, new JNINoArgsFunctionBody() { // from class: X9.a
            @Override // expo.modules.kotlin.jni.JNINoArgsFunctionBody
            public final Object invoke() {
                return b.c(this.f18625a);
            }
        });
    }
}
