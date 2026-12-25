package M6;

import com.github.penfeizhou.animation.io.Reader;
import com.github.penfeizhou.animation.io.c;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public class a extends c {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ByteBuffer f9652q;

    public a(Reader reader) {
        super(reader);
        this.f9652q = null;
    }

    public ByteBuffer a() {
        if (this.f9652q == null) {
            int iAvailable = available();
            byte[] bArr = new byte[iAvailable];
            read(bArr, 0, iAvailable);
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(iAvailable);
            this.f9652q = byteBufferAllocateDirect;
            byteBufferAllocateDirect.put(bArr);
        }
        this.f9652q.flip();
        return this.f9652q;
    }
}
