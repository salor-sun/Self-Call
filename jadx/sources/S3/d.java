package S3;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
final class d implements b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Context f16137q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final b.a f16138r;

    d(Context context, b.a aVar) {
        this.f16137q = context.getApplicationContext();
        this.f16138r = aVar;
    }

    private void i() {
        r.a(this.f16137q).d(this.f16138r);
    }

    private void l() {
        r.a(this.f16137q).e(this.f16138r);
    }

    @Override // S3.l
    public void a() {
        l();
    }

    @Override // S3.l
    public void c() {
        i();
    }

    @Override // S3.l
    public void d() {
    }
}
