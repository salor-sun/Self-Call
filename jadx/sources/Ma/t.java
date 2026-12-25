package Ma;

import java.io.Serializable;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
final class t implements Lazy, Serializable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private p012ab.a f10936q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private volatile Object f10937r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Object f10938s;

    public t(p012ab.a aVar, Object obj) {
        p026bb.n.g(aVar, "initializer");
        this.f10936q = aVar;
        this.f10937r = A.f10903a;
        this.f10938s = obj == null ? this : obj;
    }

    public boolean a() {
        return this.f10937r != A.f10903a;
    }

    @Override // kotlin.Lazy
    public Object getValue() {
        Object objInvoke;
        Object obj = this.f10937r;
        A a10 = A.f10903a;
        if (obj != a10) {
            return obj;
        }
        synchronized (this.f10938s) {
            objInvoke = this.f10937r;
            if (objInvoke == a10) {
                p012ab.a aVar = this.f10936q;
                p026bb.n.d(aVar);
                objInvoke = aVar.invoke();
                this.f10937r = objInvoke;
                this.f10936q = null;
            }
        }
        return objInvoke;
    }

    public String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }

    public /* synthetic */ t(p012ab.a aVar, Object obj, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, (i10 & 2) != 0 ? null : obj);
    }
}
