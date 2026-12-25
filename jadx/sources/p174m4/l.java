package p174m4;

import java.io.InputStream;
import java.io.OutputStream;
import p132j4.k;

/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f39321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f39322b;

    public l(a aVar) {
        this(aVar, 16384);
    }

    public long a(InputStream inputStream, OutputStream outputStream) {
        byte[] bArr = (byte[]) this.f39322b.get(this.f39321a);
        long j10 = 0;
        while (true) {
            try {
                int i10 = inputStream.read(bArr, 0, this.f39321a);
                if (i10 == -1) {
                    this.f39322b.a(bArr);
                    return j10;
                }
                outputStream.write(bArr, 0, i10);
                j10 += (long) i10;
            } catch (Throwable th) {
                this.f39322b.a(bArr);
                throw th;
            }
        }
    }

    public l(a aVar, int i10) {
        k.b(Boolean.valueOf(i10 > 0));
        this.f39321a = i10;
        this.f39322b = aVar;
    }
}
