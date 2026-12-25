package N8;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f11480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p012ab.a f11481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p012ab.a f11482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f11483d;

    public c(Object obj, p012ab.a aVar, p012ab.a aVar2, long j10) {
        p026bb.n.g(obj, "lock");
        p026bb.n.g(aVar, "current");
        p026bb.n.g(aVar2, "source");
        this.f11480a = obj;
        this.f11481b = aVar;
        this.f11482c = aVar2;
        this.f11483d = j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d() {
        return true;
    }

    private final boolean e() {
        Object objInvoke = this.f11482c.invoke();
        if (objInvoke == null) {
            return false;
        }
        a aVar = (a) this.f11481b.invoke();
        return aVar.a() == objInvoke && aVar.b() == this.f11483d;
    }

    public final Object b(p012ab.a aVar) {
        Object objInvoke;
        p026bb.n.g(aVar, "block");
        synchronized (this.f11480a) {
            objInvoke = !e() ? null : aVar.invoke();
        }
        return objInvoke;
    }

    public final boolean c(p012ab.a aVar) {
        p026bb.n.g(aVar, "block");
        boolean zC = p026bb.n.c(b(new p012ab.a() { // from class: N8.b
            @Override // p012ab.a
            public final Object invoke() {
                return Boolean.valueOf(c.d());
            }
        }), Boolean.TRUE);
        if (zC) {
            aVar.invoke();
        }
        return zC;
    }
}
