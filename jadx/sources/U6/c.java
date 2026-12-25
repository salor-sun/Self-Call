package U6;

/* JADX INFO: loaded from: classes2.dex */
public class c extends e {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final int f17373m = e.a("ANMF");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f17374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f17375e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f17376f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f17377g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f17378h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    byte f17379i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    a f17380j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    i f17381k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    j f17382l;

    @Override // U6.e
    void b(V6.a aVar) {
        int iAvailable = aVar.available();
        this.f17374d = aVar.d();
        this.f17375e = aVar.d();
        this.f17376f = aVar.a();
        this.f17377g = aVar.a();
        this.f17378h = aVar.d();
        this.f17379i = aVar.peek();
        long j10 = iAvailable - this.f17391b;
        while (aVar.available() > j10) {
            e eVarC = m.c(aVar);
            if (eVarC instanceof a) {
                this.f17380j = (a) eVarC;
            } else if (eVarC instanceof i) {
                this.f17381k = (i) eVarC;
            } else if (eVarC instanceof j) {
                this.f17382l = (j) eVarC;
            }
        }
    }

    boolean d() {
        return (this.f17379i & 2) == 2;
    }

    boolean e() {
        return (this.f17379i & 1) == 1;
    }
}
