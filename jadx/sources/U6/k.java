package U6;

/* JADX INFO: loaded from: classes2.dex */
public class k extends e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final int f17397g = e.a("VP8X");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    byte f17398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17399e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17400f;

    @Override // U6.e
    void b(V6.a aVar) {
        this.f17398d = aVar.peek();
        aVar.skip(3L);
        this.f17399e = aVar.a();
        this.f17400f = aVar.a();
    }

    boolean d() {
        return (this.f17398d & 16) == 16;
    }

    boolean e() {
        return (this.f17398d & 2) == 2;
    }
}
