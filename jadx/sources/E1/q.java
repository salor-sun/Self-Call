package E1;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public abstract class q implements o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected o.a f4463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected o.a f4464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private o.a f4465d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private o.a f4466e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ByteBuffer f4467f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ByteBuffer f4468g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f4469h;

    public q() {
        ByteBuffer byteBuffer = o.f4456a;
        this.f4467f = byteBuffer;
        this.f4468g = byteBuffer;
        o.a aVar = o.a.f4457e;
        this.f4465d = aVar;
        this.f4466e = aVar;
        this.f4463b = aVar;
        this.f4464c = aVar;
    }

    protected final boolean a() {
        return this.f4468g.hasRemaining();
    }

    @Override // E1.o
    public boolean b() {
        return this.f4466e != o.a.f4457e;
    }

    @Override // E1.o
    public boolean c() {
        return this.f4469h && this.f4468g == o.f4456a;
    }

    @Override // E1.o
    public ByteBuffer d() {
        ByteBuffer byteBuffer = this.f4468g;
        this.f4468g = o.f4456a;
        return byteBuffer;
    }

    @Override // E1.o
    public final o.a e(o.a aVar) {
        this.f4465d = aVar;
        this.f4466e = h(aVar);
        return b() ? this.f4466e : o.a.f4457e;
    }

    @Override // E1.o
    public final void flush() {
        this.f4468g = o.f4456a;
        this.f4469h = false;
        this.f4463b = this.f4465d;
        this.f4464c = this.f4466e;
        i();
    }

    @Override // E1.o
    public final void g() {
        this.f4469h = true;
        j();
    }

    protected abstract o.a h(o.a aVar);

    protected final ByteBuffer l(int i10) {
        if (this.f4467f.capacity() < i10) {
            this.f4467f = ByteBuffer.allocateDirect(i10).order(ByteOrder.nativeOrder());
        } else {
            this.f4467f.clear();
        }
        ByteBuffer byteBuffer = this.f4467f;
        this.f4468g = byteBuffer;
        return byteBuffer;
    }

    @Override // E1.o
    public final void reset() {
        ByteBuffer byteBuffer = o.f4456a;
        this.f4468g = byteBuffer;
        this.f4469h = false;
        this.f4467f = byteBuffer;
        o.a aVar = o.a.f4457e;
        this.f4465d = aVar;
        this.f4466e = aVar;
        this.f4463b = aVar;
        this.f4464c = aVar;
        k();
    }

    protected void i() {
    }

    protected void j() {
    }

    protected void k() {
    }
}
