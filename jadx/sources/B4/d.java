package B4;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f1283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1285c;

    public d() {
        a();
    }

    public void a() {
        this.f1283a = false;
        this.f1284b = 4;
        c();
    }

    public void b() {
        this.f1285c++;
    }

    public void c() {
        this.f1285c = 0;
    }

    public void d(boolean z10) {
        this.f1283a = z10;
    }

    public boolean e() {
        return this.f1283a && this.f1285c < this.f1284b;
    }
}
