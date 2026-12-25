package R6;

import D3.h;
import D3.j;
import F3.v;
import U6.m;
import com.github.penfeizhou.animation.io.d;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public class c implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f15460a;

    public c(j jVar) {
        this.f15460a = jVar;
    }

    private static byte[] e(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int i10 = inputStream.read(bArr);
                if (i10 == -1) {
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i10);
            }
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // D3.j
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public v b(InputStream inputStream, int i10, int i11, h hVar) {
        byte[] bArrE = e(inputStream);
        if (bArrE == null) {
            return null;
        }
        return this.f15460a.b(ByteBuffer.wrap(bArrE), i10, i11, hVar);
    }

    @Override // D3.j
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(InputStream inputStream, h hVar) {
        if (!((Boolean) hVar.c(a.f15452b)).booleanValue() && m.a(new d(inputStream))) {
            return true;
        }
        if (!((Boolean) hVar.c(a.f15453c)).booleanValue() && I6.d.a(new d(inputStream))) {
            return true;
        }
        if (((Boolean) hVar.c(a.f15451a)).booleanValue() || !P6.h.b(new d(inputStream))) {
            return !((Boolean) hVar.c(a.f15455e)).booleanValue() && L6.c.a(new d(inputStream));
        }
        return true;
    }
}
