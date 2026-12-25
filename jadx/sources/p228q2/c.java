package p228q2;

import D1.H;
import G1.AbstractC0879a;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements a {
    @Override // p228q2.a
    public final H a(b bVar) {
        ByteBuffer byteBuffer = (ByteBuffer) AbstractC0879a.e(bVar.f8131t);
        AbstractC0879a.a(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return b(bVar, byteBuffer);
    }

    protected abstract H b(b bVar, ByteBuffer byteBuffer);
}
