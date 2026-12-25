package p256s2;

import D1.H;
import G1.AbstractC0879a;
import java.nio.ByteBuffer;
import java.util.Arrays;
import p228q2.c;

/* JADX INFO: loaded from: classes.dex */
public final class b extends c {
    @Override // p228q2.c
    protected H b(p228q2.b bVar, ByteBuffer byteBuffer) {
        return new H(c(new G1.H(byteBuffer.array(), byteBuffer.limit())));
    }

    public a c(G1.H h10) {
        return new a((String) AbstractC0879a.e(h10.G()), (String) AbstractC0879a.e(h10.G()), h10.F(), h10.F(), Arrays.copyOfRange(h10.f(), h10.g(), h10.j()));
    }
}
