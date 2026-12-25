package Ma;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
final class s implements Lazy, Serializable {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final a f10931t = new a(null);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f10932u = AtomicReferenceFieldUpdater.newUpdater(s.class, Object.class, "r");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private volatile p012ab.a f10933q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private volatile Object f10934r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Object f10935s;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public s(p012ab.a aVar) {
        p026bb.n.g(aVar, "initializer");
        this.f10933q = aVar;
        A a10 = A.f10903a;
        this.f10934r = a10;
        this.f10935s = a10;
    }

    public boolean a() {
        return this.f10934r != A.f10903a;
    }

    @Override // kotlin.Lazy
    public Object getValue() {
        Object obj = this.f10934r;
        A a10 = A.f10903a;
        if (obj != a10) {
            return obj;
        }
        p012ab.a aVar = this.f10933q;
        if (aVar != null) {
            Object objInvoke = aVar.invoke();
            if (androidx.concurrent.futures.b.a(f10932u, this, a10, objInvoke)) {
                this.f10933q = null;
                return objInvoke;
            }
        }
        return this.f10934r;
    }

    public String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
