package p011aa;

import Ma.D;
import expo.modules.kotlin.jni.JavaScriptObject;
import java.util.LinkedHashMap;
import java.util.Map;
import p012ab.a;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map f20018a = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public static final D c(b bVar, Class cls) {
        bVar.d(cls);
        return D.f10906a;
    }

    private final void d(Class cls) {
        this.f20018a.remove(cls);
    }

    public final void b(final Class cls, JavaScriptObject javaScriptObject) {
        n.g(cls, "native");
        n.g(javaScriptObject, "js");
        javaScriptObject.d(new a() { // from class: aa.a
            @Override // p012ab.a
            public final Object invoke() {
                return b.c(this.f20016q, cls);
            }
        });
        this.f20018a.put(cls, javaScriptObject);
    }

    public final JavaScriptObject e(Class cls) {
        n.g(cls, "native");
        return (JavaScriptObject) this.f20018a.get(cls);
    }
}
