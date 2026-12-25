package Q3;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public final class b implements A3.a.InterfaceC0000a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final G3.d f13633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final G3.b f13634b;

    public b(G3.d dVar, G3.b bVar) {
        this.f13633a = dVar;
        this.f13634b = bVar;
    }

    @Override // A3.a.InterfaceC0000a
    public void a(Bitmap bitmap) {
        this.f13633a.c(bitmap);
    }

    @Override // A3.a.InterfaceC0000a
    public byte[] b(int i10) {
        G3.b bVar = this.f13634b;
        return bVar == null ? new byte[i10] : (byte[]) bVar.c(i10, byte[].class);
    }

    @Override // A3.a.InterfaceC0000a
    public Bitmap c(int i10, int i11, Bitmap.Config config) {
        return this.f13633a.e(i10, i11, config);
    }

    @Override // A3.a.InterfaceC0000a
    public int[] d(int i10) {
        G3.b bVar = this.f13634b;
        return bVar == null ? new int[i10] : (int[]) bVar.c(i10, int[].class);
    }

    @Override // A3.a.InterfaceC0000a
    public void e(byte[] bArr) {
        G3.b bVar = this.f13634b;
        if (bVar == null) {
            return;
        }
        bVar.put(bArr);
    }

    @Override // A3.a.InterfaceC0000a
    public void f(int[] iArr) {
        G3.b bVar = this.f13634b;
        if (bVar == null) {
            return;
        }
        bVar.put(iArr);
    }
}
