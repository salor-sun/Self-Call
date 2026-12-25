package F3;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
class e implements H3.a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final D3.d f5191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f5192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final D3.h f5193c;

    e(D3.d dVar, Object obj, D3.h hVar) {
        this.f5191a = dVar;
        this.f5192b = obj;
        this.f5193c = hVar;
    }

    @Override // H3.a.b
    public boolean a(File file) {
        return this.f5191a.b(this.f5192b, file, this.f5193c);
    }
}
