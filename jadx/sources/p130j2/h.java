package p130j2;

import G1.H;

/* JADX INFO: loaded from: classes.dex */
final class h implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38023a;

    private h(String str) {
        this.f38023a = str;
    }

    public static h a(H h10) {
        return new h(h10.J(h10.a()));
    }

    @Override // p130j2.a
    public int getType() {
        return 1852994675;
    }
}
