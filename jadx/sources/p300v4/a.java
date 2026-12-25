package p300v4;

import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f44604a = new a();

    private a() {
    }

    @Override // p300v4.b
    public boolean a(p286u4.a aVar) {
        n.g(aVar, "tag");
        return false;
    }

    @Override // p300v4.b
    public void b(p286u4.a aVar, String str) {
        n.g(aVar, "tag");
        n.g(str, "message");
    }

    @Override // p300v4.b
    public void c(p286u4.a aVar, String str, Object... objArr) {
        n.g(aVar, "tag");
        n.g(str, "message");
        n.g(objArr, "args");
    }
}
