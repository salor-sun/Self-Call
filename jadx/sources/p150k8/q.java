package p150k8;

import java.io.IOException;
import p192n8.f;
import p262s8.b;
import p262s8.c;

/* JADX INFO: loaded from: classes2.dex */
public abstract class q {

    class a extends q {
        a() {
        }

        @Override // p150k8.q
        public Object b(p262s8.a aVar) throws IOException {
            if (aVar.x0() != b.NULL) {
                return q.this.b(aVar);
            }
            aVar.o0();
            return null;
        }

        @Override // p150k8.q
        public void d(c cVar, Object obj) throws IOException {
            if (obj == null) {
                cVar.P();
            } else {
                q.this.d(cVar, obj);
            }
        }
    }

    public final q a() {
        return new a();
    }

    public abstract Object b(p262s8.a aVar);

    public final f c(Object obj) {
        try {
            f fVar = new f();
            d(fVar, obj);
            return fVar.Q0();
        } catch (IOException e10) {
            throw new g(e10);
        }
    }

    public abstract void d(c cVar, Object obj);
}
