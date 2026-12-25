package p039ca;

import expo.modules.kotlin.jni.JavaScriptTypedArray;
import kotlin.jvm.functions.Function1;
import p025ba.j;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class f0 extends AbstractC1972g {
    public f0() {
        super(new Function1() { // from class: ca.e0
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return f0.h((JavaScriptTypedArray) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j h(JavaScriptTypedArray javaScriptTypedArray) {
        n.g(javaScriptTypedArray, "it");
        return javaScriptTypedArray;
    }

    @Override // p039ca.AbstractC1972g, expo.modules.kotlin.types.a, expo.modules.kotlin.types.b
    public boolean b() {
        return true;
    }
}
