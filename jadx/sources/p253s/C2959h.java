package p253s;

import G.InterfaceC0877z0;
import G.W1;
import p012ab.a;

/* JADX INFO: renamed from: s.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2959h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final V f42690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f42691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f42692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f42693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final InterfaceC0877z0 f42694e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private AbstractC2968q f42695f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f42696g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f42697h = Long.MIN_VALUE;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final InterfaceC0877z0 f42698i;

    public C2959h(Object obj, V v10, AbstractC2968q abstractC2968q, long j10, Object obj2, long j11, boolean z10, a aVar) {
        this.f42690a = v10;
        this.f42691b = obj2;
        this.f42692c = j11;
        this.f42693d = aVar;
        this.f42694e = W1.d(obj, null, 2, null);
        this.f42695f = r.e(abstractC2968q);
        this.f42696g = j10;
        this.f42698i = W1.d(Boolean.valueOf(z10), null, 2, null);
    }

    public final void a() {
        j(false);
        this.f42693d.invoke();
    }

    public final long b() {
        return this.f42697h;
    }

    public final long c() {
        return this.f42696g;
    }

    public final long d() {
        return this.f42692c;
    }

    public final Object e() {
        return this.f42694e.getValue();
    }

    public final AbstractC2968q f() {
        return this.f42695f;
    }

    public final boolean g() {
        return ((Boolean) this.f42698i.getValue()).booleanValue();
    }

    public final void h(long j10) {
        this.f42697h = j10;
    }

    public final void i(long j10) {
        this.f42696g = j10;
    }

    public final void j(boolean z10) {
        this.f42698i.setValue(Boolean.valueOf(z10));
    }

    public final void k(Object obj) {
        this.f42694e.setValue(obj);
    }

    public final void l(AbstractC2968q abstractC2968q) {
        this.f42695f = abstractC2968q;
    }
}
