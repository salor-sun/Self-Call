package M3;

import android.graphics.ImageDecoder;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class v implements D3.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1044e f9623a = new C1044e();

    @Override // D3.j
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public F3.v b(InputStream inputStream, int i10, int i11, D3.h hVar) {
        return this.f9623a.c(ImageDecoder.createSource(Z3.a.b(inputStream)), i10, i11, hVar);
    }

    @Override // D3.j
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(InputStream inputStream, D3.h hVar) {
        return true;
    }
}
