package p259s5;

import android.os.Build;
import java.nio.ByteBuffer;
import p026bb.n;
import p073f1.f;
import p174m4.b;
import p245r5.D;
import p245r5.i;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f42849a = new e();

    private e() {
    }

    public static final d a(D d10, boolean z10, boolean z11, f fVar) {
        n.g(d10, "poolFactory");
        n.g(fVar, "platformDecoderOptions");
        if (Build.VERSION.SDK_INT >= 26) {
            i iVarB = d10.b();
            n.f(iVarB, "getBitmapPool(...)");
            return new c(iVarB, b(d10, z11), fVar);
        }
        i iVarB2 = d10.b();
        n.f(iVarB2, "getBitmapPool(...)");
        return new a(iVarB2, b(d10, z11), fVar);
    }

    public static final p073f1.e b(D d10, boolean z10) {
        n.g(d10, "poolFactory");
        if (z10) {
            b bVar = b.f39308a;
            n.f(bVar, "INSTANCE");
            return bVar;
        }
        int iE = d10.e();
        f fVar = new f(iE);
        for (int i10 = 0; i10 < iE; i10++) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(b.e());
            n.f(byteBufferAllocate, "allocate(...)");
            fVar.a(byteBufferAllocate);
        }
        return fVar;
    }
}
