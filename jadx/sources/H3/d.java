package H3;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public abstract class d implements H3.a.InterfaceC0086a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f6681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f6682b;

    public interface a {
        File a();
    }

    public d(a aVar, long j10) {
        this.f6681a = j10;
        this.f6682b = aVar;
    }

    @Override // H3.a.InterfaceC0086a
    public H3.a build() {
        File fileA = this.f6682b.a();
        if (fileA == null) {
            return null;
        }
        if (fileA.isDirectory() || fileA.mkdirs()) {
            return e.c(fileA, this.f6681a);
        }
        return null;
    }
}
