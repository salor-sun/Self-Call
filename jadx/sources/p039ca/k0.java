package p039ca;

import L9.c;
import expo.modules.kotlin.types.b;
import java.lang.ref.WeakReference;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class k0 extends AbstractC1986v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f27903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f27904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final WeakReference f27905c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f27906d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(Object obj, b bVar, c cVar) {
        super(null);
        n.g(obj, "unconvertedValue");
        n.g(bVar, "typeConverter");
        this.f27903a = obj;
        this.f27904b = bVar;
        this.f27905c = new WeakReference(cVar);
    }

    public final Object a() {
        if (this.f27906d == null) {
            this.f27906d = this.f27904b.a(this.f27903a, (c) this.f27905c.get(), true);
        }
        Object obj = this.f27906d;
        n.d(obj);
        return obj;
    }
}
