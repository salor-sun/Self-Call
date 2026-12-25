package K3;

import J3.h;
import J3.m;
import J3.n;
import J3.o;
import J3.r;
import com.bumptech.glide.load.data.j;

/* JADX INFO: loaded from: classes.dex */
public class a implements n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final D3.g f8228b = D3.g.f("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", 2500);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f8229a;

    public a(m mVar) {
        this.f8229a = mVar;
    }

    @Override // J3.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a a(h hVar, int i10, int i11, D3.h hVar2) {
        m mVar = this.f8229a;
        if (mVar != null) {
            h hVar3 = (h) mVar.a(hVar, 0, 0);
            if (hVar3 == null) {
                this.f8229a.b(hVar, 0, 0, hVar);
            } else {
                hVar = hVar3;
            }
        }
        return new n.a(hVar, new j(hVar, ((Integer) hVar2.c(f8228b)).intValue()));
    }

    @Override // J3.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(h hVar) {
        return true;
    }

    /* JADX INFO: renamed from: K3.a$a, reason: collision with other inner class name */
    public static class C0126a implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final m f8230a = new m(500);

        @Override // J3.o
        public n c(r rVar) {
            return new a(this.f8230a);
        }

        @Override // J3.o
        public void e() {
        }
    }
}
