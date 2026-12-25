package p011aa;

import L9.x;
import L9.z;
import Ma.D;
import Ma.v;
import T9.A;
import T9.r;
import expo.modules.kotlin.jni.JavaScriptObject;
import expo.modules.kotlin.jni.JavaScriptWeakObject;
import expo.modules.kotlin.sharedobjects.SharedObject;
import expo.modules.kotlin.sharedobjects.SharedRef;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference f20020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f20021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map f20022c;

    public e(x xVar) {
        n.g(xVar, "runtimeContext");
        this.f20020a = z.a(xVar);
        this.f20021b = c.b(1);
        this.f20022c = new LinkedHashMap();
    }

    private final int c(int i10) throws A {
        if (this.f20022c.containsKey(c.a(i10)) || i10 == 0 || i10 >= this.f20021b) {
            return i10;
        }
        throw new A();
    }

    private final int d() {
        int i10;
        synchronized (this) {
            i10 = this.f20021b;
            this.f20021b = c.b(i10 + 1);
        }
        return i10;
    }

    public final int a(SharedObject sharedObject, JavaScriptObject javaScriptObject) throws T9.e {
        n.g(sharedObject, "native");
        n.g(javaScriptObject, "js");
        int iD = d();
        sharedObject.P(iD);
        JavaScriptObject.h(javaScriptObject, "__expo_shared_object_id__", iD, null, 4, null);
        x xVar = (x) this.f20020a.get();
        if (xVar == null) {
            throw new T9.e();
        }
        xVar.f().setNativeStateForSharedObject(iD, javaScriptObject);
        int iJ = sharedObject.j();
        if (iJ > 0) {
            javaScriptObject.setExternalMemoryPressure(iJ);
        }
        if (sharedObject instanceof SharedRef) {
            JavaScriptObject.i(javaScriptObject, "nativeRefType", ((SharedRef) sharedObject).getNativeRefType(), null, 4, null);
        }
        JavaScriptWeakObject javaScriptWeakObjectCreateWeak = javaScriptObject.createWeak();
        synchronized (this) {
            this.f20022c.put(c.a(iD), v.a(sharedObject, javaScriptWeakObjectCreateWeak));
            D d10 = D.f10906a;
        }
        if (sharedObject.getRuntimeContextHolder().get() == null) {
            sharedObject.M(z.a(xVar));
        }
        return iD;
    }

    public final void b(int i10) {
        Pair pair;
        synchronized (this) {
            pair = (Pair) this.f20022c.remove(c.a(i10));
        }
        if (pair != null) {
            SharedObject sharedObject = (SharedObject) pair.getFirst();
            sharedObject.P(c.b(0));
            sharedObject.S();
        }
    }

    public final JavaScriptObject e(SharedObject sharedObject) {
        JavaScriptObject javaScriptObjectLock;
        JavaScriptWeakObject javaScriptWeakObject;
        n.g(sharedObject, "native");
        synchronized (this) {
            Pair pair = (Pair) this.f20022c.get(c.a(sharedObject.B()));
            javaScriptObjectLock = (pair == null || (javaScriptWeakObject = (JavaScriptWeakObject) pair.d()) == null) ? null : javaScriptWeakObject.lock();
        }
        return javaScriptObjectLock;
    }

    public final SharedObject f(int i10) throws r {
        Pair pair = (Pair) this.f20022c.get(c.a(c(i10)));
        SharedObject sharedObject = pair != null ? (SharedObject) pair.c() : null;
        if (sharedObject != null) {
            return sharedObject;
        }
        throw new r();
    }

    public final SharedObject g(int i10) {
        SharedObject sharedObject;
        synchronized (this) {
            Pair pair = (Pair) this.f20022c.get(c.a(i10));
            sharedObject = pair != null ? (SharedObject) pair.c() : null;
        }
        return sharedObject;
    }

    public final JavaScriptWeakObject h(SharedObject sharedObject) {
        JavaScriptWeakObject javaScriptWeakObject;
        n.g(sharedObject, "nativeObject");
        synchronized (this) {
            Pair pair = (Pair) this.f20022c.get(c.a(sharedObject.B()));
            javaScriptWeakObject = pair != null ? (JavaScriptWeakObject) pair.d() : null;
        }
        return javaScriptWeakObject;
    }
}
