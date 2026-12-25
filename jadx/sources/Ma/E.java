package Ma;

import java.io.Serializable;
import kotlin.Lazy;

/* JADX INFO: loaded from: classes2.dex */
public final class E implements Lazy, Serializable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private p012ab.a f10907q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Object f10908r;

    public E(p012ab.a aVar) {
        p026bb.n.g(aVar, "initializer");
        this.f10907q = aVar;
        this.f10908r = A.f10903a;
    }

    public boolean a() {
        return this.f10908r != A.f10903a;
    }

    @Override // kotlin.Lazy
    public Object getValue() {
        if (this.f10908r == A.f10903a) {
            p012ab.a aVar = this.f10907q;
            p026bb.n.d(aVar);
            this.f10908r = aVar.invoke();
            this.f10907q = null;
        }
        return this.f10908r;
    }

    public String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
