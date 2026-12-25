package E2;

import G1.AbstractC0879a;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public abstract class i extends K1.h implements k {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f4516o;

    class a extends p {
        a() {
        }

        @Override // K1.g
        public void x() {
            i.this.u(this);
        }
    }

    protected i(String str) {
        super(new o[2], new p[2]);
        this.f4516o = str;
        x(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // K1.h
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public final p k() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // K1.h
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public final l l(Throwable th) {
        return new l("Unexpected decode error", th);
    }

    protected abstract j C(byte[] bArr, int i10, boolean z10);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // K1.h
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public final l m(o oVar, p pVar, boolean z10) {
        try {
            ByteBuffer byteBuffer = (ByteBuffer) AbstractC0879a.e(oVar.f8131t);
            pVar.y(oVar.f8133v, C(byteBuffer.array(), byteBuffer.limit(), z10), oVar.f4532z);
            pVar.f8141t = false;
            return null;
        } catch (l e10) {
            return e10;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // K1.h
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public final o j() {
        return new o();
    }

    @Override // E2.k
    public void c(long j10) {
    }
}
