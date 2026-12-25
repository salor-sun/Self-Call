package M3;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class h implements D3.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f9569a;

    public h(p pVar) {
        this.f9569a = pVar;
    }

    @Override // D3.j
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public F3.v b(ByteBuffer byteBuffer, int i10, int i11, D3.h hVar) {
        return this.f9569a.g(byteBuffer, i10, i11, hVar);
    }

    @Override // D3.j
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(ByteBuffer byteBuffer, D3.h hVar) {
        return this.f9569a.q(byteBuffer);
    }
}
