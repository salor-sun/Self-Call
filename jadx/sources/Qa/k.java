package Qa;

import Ma.q;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements e, Sa.e {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final a f13811r = new a(null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f13812s = AtomicReferenceFieldUpdater.newUpdater(k.class, Object.class, "result");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final e f13813q;
    private volatile Object result;

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public k(e eVar, Object obj) {
        n.g(eVar, "delegate");
        this.f13813q = eVar;
        this.result = obj;
    }

    @Override // Qa.e
    public void H(Object obj) {
        while (true) {
            Object obj2 = this.result;
            Ra.a aVar = Ra.a.UNDECIDED;
            if (obj2 == aVar) {
                if (androidx.concurrent.futures.b.a(f13812s, this, aVar, obj)) {
                    return;
                }
            } else {
                if (obj2 != Ra.b.e()) {
                    throw new IllegalStateException("Already resumed");
                }
                if (androidx.concurrent.futures.b.a(f13812s, this, Ra.b.e(), Ra.a.RESUMED)) {
                    this.f13813q.H(obj);
                    return;
                }
            }
        }
    }

    @Override // Qa.e
    public i a() {
        return this.f13813q.a();
    }

    public final Object c() throws Throwable {
        Object obj = this.result;
        Ra.a aVar = Ra.a.UNDECIDED;
        if (obj == aVar) {
            if (androidx.concurrent.futures.b.a(f13812s, this, aVar, Ra.b.e())) {
                return Ra.b.e();
            }
            obj = this.result;
        }
        if (obj == Ra.a.RESUMED) {
            return Ra.b.e();
        }
        if (obj instanceof q.b) {
            throw ((q.b) obj).f10930q;
        }
        return obj;
    }

    @Override // Sa.e
    public Sa.e f() {
        e eVar = this.f13813q;
        if (eVar instanceof Sa.e) {
            return (Sa.e) eVar;
        }
        return null;
    }

    public String toString() {
        return "SafeContinuation for " + this.f13813q;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k(e eVar) {
        this(eVar, Ra.a.UNDECIDED);
        n.g(eVar, "delegate");
    }
}
