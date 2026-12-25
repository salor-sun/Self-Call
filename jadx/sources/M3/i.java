package M3;

import android.graphics.ImageDecoder;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class i implements D3.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1044e f9570a = new C1044e();

    @Override // D3.j
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public F3.v b(ByteBuffer byteBuffer, int i10, int i11, D3.h hVar) {
        return this.f9570a.c(ImageDecoder.createSource(byteBuffer), i10, i11, hVar);
    }

    @Override // D3.j
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(ByteBuffer byteBuffer, D3.h hVar) {
        return true;
    }
}
