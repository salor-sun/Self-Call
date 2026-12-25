package p245r5;

import com.facebook.imagepipeline.memory.f;
import com.facebook.imagepipeline.memory.g;
import java.io.IOException;
import java.io.InputStream;
import p026bb.n;
import p132j4.p;
import p174m4.i;
import p174m4.l;

/* JADX INFO: loaded from: classes.dex */
public final class y implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f42410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f42411b;

    public y(f fVar, l lVar) {
        n.g(fVar, "pool");
        n.g(lVar, "pooledByteStreams");
        this.f42410a = fVar;
        this.f42411b = lVar;
    }

    public final x f(InputStream inputStream, g gVar) {
        n.g(inputStream, "inputStream");
        n.g(gVar, "outputStream");
        this.f42411b.a(inputStream, gVar);
        return gVar.a();
    }

    @Override // p174m4.i
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public x a(InputStream inputStream) throws Throwable {
        n.g(inputStream, "inputStream");
        g gVar = new g(this.f42410a, 0, 2, null);
        try {
            return f(inputStream, gVar);
        } finally {
            gVar.close();
        }
    }

    @Override // p174m4.i
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public x b(InputStream inputStream, int i10) throws Throwable {
        n.g(inputStream, "inputStream");
        g gVar = new g(this.f42410a, i10);
        try {
            return f(inputStream, gVar);
        } finally {
            gVar.close();
        }
    }

    @Override // p174m4.i
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public x d(byte[] bArr) throws Throwable {
        n.g(bArr, "bytes");
        g gVar = new g(this.f42410a, bArr.length);
        try {
            try {
                gVar.write(bArr, 0, bArr.length);
                x xVarA = gVar.a();
                gVar.close();
                return xVarA;
            } catch (IOException e10) {
                throw p.a(e10);
            }
        } catch (Throwable th) {
            gVar.close();
            throw th;
        }
    }

    @Override // p174m4.i
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public g c() {
        return new g(this.f42410a, 0, 2, null);
    }

    @Override // p174m4.i
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public g e(int i10) {
        return new g(this.f42410a, i10);
    }
}
