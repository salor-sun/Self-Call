package R6;

import D3.h;
import D3.j;
import F3.v;
import I6.d;
import P6.g;
import U6.l;
import U6.m;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public class b implements j {

    class a extends S6.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ByteBuffer f15456a;

        a(ByteBuffer byteBuffer) {
            this.f15456a = byteBuffer;
        }

        @Override // S6.a
        public ByteBuffer b() {
            this.f15456a.position(0);
            return this.f15456a;
        }
    }

    /* JADX INFO: renamed from: R6.b$b, reason: collision with other inner class name */
    private static class C0213b implements v {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final com.github.penfeizhou.animation.decode.b f15458q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final int f15459r;

        C0213b(com.github.penfeizhou.animation.decode.b bVar, int i10) {
            this.f15458q = bVar;
            this.f15459r = i10;
        }

        @Override // F3.v
        public int a() {
            return this.f15459r;
        }

        @Override // F3.v
        public Class b() {
            return com.github.penfeizhou.animation.decode.b.class;
        }

        @Override // F3.v
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public com.github.penfeizhou.animation.decode.b get() {
            return this.f15458q;
        }

        @Override // F3.v
        public void recycle() {
            this.f15458q.U();
        }
    }

    @Override // D3.j
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public v b(ByteBuffer byteBuffer, int i10, int i11, h hVar) {
        com.github.penfeizhou.animation.decode.b aVar;
        a aVar2 = new a(byteBuffer);
        if (m.a(new com.github.penfeizhou.animation.io.a(byteBuffer))) {
            aVar = new l(aVar2, null);
        } else if (d.a(new com.github.penfeizhou.animation.io.a(byteBuffer))) {
            aVar = new I6.b(aVar2, null);
        } else if (P6.h.b(new com.github.penfeizhou.animation.io.a(byteBuffer))) {
            aVar = new g(aVar2, null);
        } else {
            if (!L6.c.a(new com.github.penfeizhou.animation.io.a(byteBuffer))) {
                return null;
            }
            aVar = new L6.a(aVar2, null);
        }
        return new C0213b(aVar, byteBuffer.limit());
    }

    @Override // D3.j
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(ByteBuffer byteBuffer, h hVar) {
        if (!((Boolean) hVar.c(R6.a.f15452b)).booleanValue() && m.a(new com.github.penfeizhou.animation.io.a(byteBuffer))) {
            return true;
        }
        if (!((Boolean) hVar.c(R6.a.f15453c)).booleanValue() && d.a(new com.github.penfeizhou.animation.io.a(byteBuffer))) {
            return true;
        }
        if (((Boolean) hVar.c(R6.a.f15451a)).booleanValue() || !P6.h.b(new com.github.penfeizhou.animation.io.a(byteBuffer))) {
            return !((Boolean) hVar.c(R6.a.f15455e)).booleanValue() && L6.c.a(new com.github.penfeizhou.animation.io.a(byteBuffer));
        }
        return true;
    }
}
