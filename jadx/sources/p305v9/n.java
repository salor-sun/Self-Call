package p305v9;

import S3.j;
import S3.p;
import V3.f;
import android.content.Context;
import com.bumptech.glide.c;
import com.bumptech.glide.l;

/* JADX INFO: loaded from: classes2.dex */
public class n extends l {
    public n(c cVar, j jVar, p pVar, Context context) {
        super(cVar, jVar, pVar, context);
    }

    @Override // com.bumptech.glide.l
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public m i(Class cls) {
        return new m(this.f28395q, this, cls, this.f28396r);
    }

    @Override // com.bumptech.glide.l
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public m l() {
        return (m) super.l();
    }

    @Override // com.bumptech.glide.l
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public m n() {
        return (m) super.n();
    }

    @Override // com.bumptech.glide.l
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public m o() {
        return (m) super.o();
    }

    @Override // com.bumptech.glide.l
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public m u(Object obj) {
        return (m) super.u(obj);
    }

    @Override // com.bumptech.glide.l
    protected void z(f fVar) {
        if (fVar instanceof l) {
            super.z(fVar);
        } else {
            super.z(new l().c(fVar));
        }
    }
}
