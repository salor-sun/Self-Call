package Q6;

import com.github.penfeizhou.animation.io.e;
import java.nio.IntBuffer;

/* JADX INFO: loaded from: classes2.dex */
public class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected IntBuffer f13755a;

    public a() {
        c(10240);
    }

    public IntBuffer a() {
        return this.f13755a;
    }

    public int[] b() {
        return this.f13755a.array();
    }

    public void c(int i10) {
        IntBuffer intBuffer = this.f13755a;
        if (intBuffer == null || i10 > intBuffer.capacity()) {
            this.f13755a = IntBuffer.allocate(i10);
        }
        this.f13755a.clear();
        this.f13755a.limit(i10);
        this.f13755a.position(0);
    }

    @Override // com.github.penfeizhou.animation.io.e
    public void close() {
    }
}
