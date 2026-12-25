package p170m0;

import G.I1;
import G.InterfaceC0868w0;
import G.InterfaceC0874y0;
import G.InterfaceC0877z0;
import G.T0;
import G.W1;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.layout.q;

/* JADX INFO: loaded from: classes.dex */
public final class C {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final o f39193f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final o f39194g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0877z0 f39188a = W1.d(Boolean.TRUE, null, 2, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0877z0 f39189b = W1.d(Boolean.FALSE, null, 2, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC0868w0 f39190c = T0.a(0.0f);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final InterfaceC0874y0 f39191d = I1.a(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final InterfaceC0868w0 f39192e = T0.a(1.0f);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f39195h = B.a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f39196i = B.a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f39197j = B.a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f39198k = B.a();

    public C(String str) {
        this.f39193f = q.a(str + " source");
        this.f39194g = q.a(str + " target");
    }

    public final long a() {
        return this.f39195h;
    }

    public final long b() {
        return this.f39196i;
    }

    public o c() {
        return this.f39193f;
    }

    public final long d() {
        return this.f39197j;
    }

    public o e() {
        return this.f39194g;
    }

    public final long f() {
        return this.f39198k;
    }

    public boolean g() {
        return ((Boolean) this.f39189b.getValue()).booleanValue();
    }

    public void h(float f10) {
        this.f39192e.j(f10);
    }

    public void i(boolean z10) {
        this.f39189b.setValue(Boolean.valueOf(z10));
    }

    public final void j(long j10) {
        this.f39195h = j10;
    }

    public void k(long j10) {
        this.f39191d.k(j10);
    }

    public void l(float f10) {
        this.f39190c.j(f10);
    }

    public final void m(long j10) {
        this.f39196i = j10;
    }

    public final void n(long j10) {
        this.f39197j = j10;
    }

    public final void o(long j10) {
        this.f39198k = j10;
    }

    public void p(boolean z10) {
        this.f39188a.setValue(Boolean.valueOf(z10));
    }
}
