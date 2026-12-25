package p039ca;

import L9.c;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.JavaScriptTypedArray;
import expo.modules.kotlin.types.a;
import kotlin.jvm.functions.Function1;
import p025ba.j;
import p026bb.n;

/* JADX INFO: renamed from: ca.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1972g extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Function1 f27896a;

    public AbstractC1972g(Function1 function1) {
        n.g(function1, "typedArrayWrapper");
        this.f27896a = function1;
    }

    @Override // expo.modules.kotlin.types.a, expo.modules.kotlin.types.b
    public boolean b() {
        return false;
    }

    @Override // expo.modules.kotlin.types.b
    public ExpectedType c() {
        return new ExpectedType(V9.a.f17977E);
    }

    @Override // expo.modules.kotlin.types.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public j d(Object obj, c cVar, boolean z10) {
        n.g(obj, "value");
        return f((JavaScriptTypedArray) obj);
    }

    public final j f(JavaScriptTypedArray javaScriptTypedArray) {
        n.g(javaScriptTypedArray, "value");
        return (j) this.f27896a.c(javaScriptTypedArray);
    }
}
