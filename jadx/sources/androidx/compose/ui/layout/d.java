package androidx.compose.ui.layout;

import Na.AbstractC1193n;

/* JADX INFO: loaded from: classes.dex */
final class d implements o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o[] f21955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y f21956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f21957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final y f21958e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f21959f;

    public d(o[] oVarArr) {
        this.f21955b = oVarArr;
        y.a aVar = y.f22075b;
        int length = oVarArr.length;
        y[] yVarArr = new y[length];
        for (int i10 = 0; i10 < length; i10++) {
            yVarArr[i10] = this.f21955b[i10].a();
        }
        this.f21956c = aVar.b(yVarArr);
        c.a aVar2 = c.f21952b;
        int length2 = this.f21955b.length;
        c[] cVarArr = new c[length2];
        for (int i11 = 0; i11 < length2; i11++) {
            cVarArr[i11] = this.f21955b[i11].b();
        }
        this.f21957d = aVar2.a(cVarArr);
        y.a aVar3 = y.f22075b;
        int length3 = this.f21955b.length;
        y[] yVarArr2 = new y[length3];
        for (int i12 = 0; i12 < length3; i12++) {
            yVarArr2[i12] = this.f21955b[i12].c();
        }
        this.f21958e = aVar3.c(yVarArr2);
        c.a aVar4 = c.f21952b;
        int length4 = this.f21955b.length;
        c[] cVarArr2 = new c[length4];
        for (int i13 = 0; i13 < length4; i13++) {
            cVarArr2[i13] = this.f21955b[i13].d();
        }
        this.f21959f = aVar4.b(cVarArr2);
    }

    @Override // androidx.compose.ui.layout.o
    public y a() {
        return this.f21956c;
    }

    @Override // androidx.compose.ui.layout.o
    public c b() {
        return this.f21957d;
    }

    @Override // androidx.compose.ui.layout.o
    public y c() {
        return this.f21958e;
    }

    @Override // androidx.compose.ui.layout.o
    public c d() {
        return this.f21959f;
    }

    public String toString() {
        return AbstractC1193n.n0(this.f21955b, null, "innermostOf(", ")", 0, null, null, 57, null);
    }
}
