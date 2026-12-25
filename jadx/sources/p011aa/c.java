package p011aa;

import L9.x;
import expo.modules.kotlin.jni.JavaScriptObject;
import expo.modules.kotlin.jni.JavaScriptWeakObject;
import expo.modules.kotlin.sharedobjects.SharedObject;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f20019a;

    private /* synthetic */ c(int i10) {
        this.f20019a = i10;
    }

    public static final /* synthetic */ c a(int i10) {
        return new c(i10);
    }

    public static boolean c(int i10, Object obj) {
        return (obj instanceof c) && i10 == ((c) obj).j();
    }

    public static int d(int i10) {
        return Integer.hashCode(i10);
    }

    public static final JavaScriptObject e(int i10, x xVar) {
        n.g(xVar, "runtimeContext");
        SharedObject sharedObjectG = g(i10, xVar);
        if (sharedObjectG == null) {
            return null;
        }
        return xVar.i().e(sharedObjectG);
    }

    public static final SharedObject f(int i10, x xVar) {
        n.g(xVar, "runtimeContext");
        return xVar.i().f(i10);
    }

    public static final SharedObject g(int i10, x xVar) {
        n.g(xVar, "runtimeContext");
        return xVar.i().g(i10);
    }

    public static String h(int i10) {
        return "SharedObjectId(value=" + i10 + ")";
    }

    public static final JavaScriptWeakObject i(int i10, x xVar) {
        n.g(xVar, "runtimeContext");
        SharedObject sharedObjectG = g(i10, xVar);
        if (sharedObjectG == null) {
            return null;
        }
        return xVar.i().h(sharedObjectG);
    }

    public boolean equals(Object obj) {
        return c(this.f20019a, obj);
    }

    public int hashCode() {
        return d(this.f20019a);
    }

    public final /* synthetic */ int j() {
        return this.f20019a;
    }

    public String toString() {
        return h(this.f20019a);
    }

    public static int b(int i10) {
        return i10;
    }
}
