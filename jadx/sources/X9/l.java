package X9;

import U9.r;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.JNIFunctionBody;
import expo.modules.kotlin.jni.decorators.JSDecoratorsBridgingObject;
import java.util.List;
import p039ca.M;

/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f18668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r f18669b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final r f18670c;

    public l(String str, r rVar, r rVar2) {
        p026bb.n.g(str, "name");
        this.f18668a = str;
        this.f18669b = rVar;
        this.f18670c = rVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object d(l lVar, L9.c cVar, Object[] objArr) {
        p026bb.n.g(objArr, "args");
        return M.b(M.f27847a, lVar.f18669b.n(objArr, cVar), null, true, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object e(l lVar, L9.c cVar, Object[] objArr) {
        p026bb.n.g(objArr, "args");
        lVar.f18670c.n(objArr, cVar);
        return null;
    }

    public final void c(final L9.c cVar, JSDecoratorsBridgingObject jSDecoratorsBridgingObject) {
        ExpectedType[] expectedTypeArr;
        ExpectedType[] expectedTypeArr2;
        List listE;
        List listE2;
        p026bb.n.g(cVar, "appContext");
        p026bb.n.g(jSDecoratorsBridgingObject, "jsObject");
        JNIFunctionBody jNIFunctionBody = this.f18669b != null ? new JNIFunctionBody() { // from class: X9.j
            @Override // expo.modules.kotlin.jni.JNIFunctionBody
            public final Object invoke(Object[] objArr) {
                return l.d(this.f18664a, cVar, objArr);
            }
        } : null;
        JNIFunctionBody jNIFunctionBody2 = this.f18670c != null ? new JNIFunctionBody() { // from class: X9.k
            @Override // expo.modules.kotlin.jni.JNIFunctionBody
            public final Object invoke(Object[] objArr) {
                return l.e(this.f18666a, cVar, objArr);
            }
        } : null;
        String str = this.f18668a;
        r rVar = this.f18669b;
        boolean z10 = rVar != null && rVar.i();
        r rVar2 = this.f18669b;
        if (rVar2 == null || (listE2 = rVar2.e()) == null || (expectedTypeArr = (ExpectedType[]) listE2.toArray(new ExpectedType[0])) == null) {
            expectedTypeArr = new ExpectedType[0];
        }
        ExpectedType[] expectedTypeArr3 = expectedTypeArr;
        r rVar3 = this.f18670c;
        boolean z11 = rVar3 != null && rVar3.i();
        r rVar4 = this.f18670c;
        if (rVar4 == null || (listE = rVar4.e()) == null || (expectedTypeArr2 = (ExpectedType[]) listE.toArray(new ExpectedType[0])) == null) {
            expectedTypeArr2 = new ExpectedType[0];
        }
        jSDecoratorsBridgingObject.registerProperty(str, z10, expectedTypeArr3, jNIFunctionBody, z11, expectedTypeArr2, jNIFunctionBody2);
    }
}
