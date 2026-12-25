package I1;

import G1.AbstractC0879a;
import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class A implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f7360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f7361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Uri f7362c = Uri.EMPTY;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map f7363d = Collections.EMPTY_MAP;

    public A(f fVar) {
        this.f7360a = (f) AbstractC0879a.e(fVar);
    }

    @Override // I1.f
    public void close() {
        this.f7360a.close();
    }

    @Override // I1.f
    public Uri f() {
        return this.f7360a.f();
    }

    @Override // I1.f
    public long g(n nVar) {
        this.f7362c = nVar.f7408a;
        this.f7363d = Collections.EMPTY_MAP;
        try {
            return this.f7360a.g(nVar);
        } finally {
            Uri uriF = f();
            if (uriF != null) {
                this.f7362c = uriF;
            }
            this.f7363d = h();
        }
    }

    @Override // I1.f
    public Map h() {
        return this.f7360a.h();
    }

    @Override // I1.f
    public void i(B b10) {
        AbstractC0879a.e(b10);
        this.f7360a.i(b10);
    }

    public long p() {
        return this.f7361b;
    }

    public Uri q() {
        return this.f7362c;
    }

    public Map r() {
        return this.f7363d;
    }

    @Override // D1.InterfaceC0730l
    public int read(byte[] bArr, int i10, int i11) {
        int i12 = this.f7360a.read(bArr, i10, i11);
        if (i12 != -1) {
            this.f7361b += (long) i12;
        }
        return i12;
    }

    public void s() {
        this.f7361b = 0L;
    }
}
