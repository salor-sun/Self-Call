package S3;

import android.content.Context;
import androidx.lifecycle.AbstractC1803k;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map f16147a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o.b f16148b;

    private final class b implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.fragment.app.q f16151a;

        b(androidx.fragment.app.q qVar) {
            this.f16151a = qVar;
        }

        private void b(androidx.fragment.app.q qVar, Set set) {
            List listT0 = qVar.t0();
            int size = listT0.size();
            for (int i10 = 0; i10 < size; i10++) {
                androidx.fragment.app.i iVar = (androidx.fragment.app.i) listT0.get(i10);
                b(iVar.G(), set);
                com.bumptech.glide.l lVarA = m.this.a(iVar.y());
                if (lVarA != null) {
                    set.add(lVarA);
                }
            }
        }

        @Override // S3.p
        public Set a() {
            HashSet hashSet = new HashSet();
            b(this.f16151a, hashSet);
            return hashSet;
        }
    }

    m(o.b bVar) {
        this.f16148b = bVar;
    }

    com.bumptech.glide.l a(AbstractC1803k abstractC1803k) {
        Z3.l.b();
        return (com.bumptech.glide.l) this.f16147a.get(abstractC1803k);
    }

    com.bumptech.glide.l b(Context context, com.bumptech.glide.c cVar, AbstractC1803k abstractC1803k, androidx.fragment.app.q qVar, boolean z10) {
        Z3.l.b();
        com.bumptech.glide.l lVarA = a(abstractC1803k);
        if (lVarA != null) {
            return lVarA;
        }
        k kVar = new k(abstractC1803k);
        com.bumptech.glide.l lVarA2 = this.f16148b.a(cVar, kVar, new b(qVar), context);
        this.f16147a.put(abstractC1803k, lVarA2);
        kVar.b(new a(abstractC1803k));
        if (z10) {
            lVarA2.c();
        }
        return lVarA2;
    }

    class a implements l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ AbstractC1803k f16149q;

        a(AbstractC1803k abstractC1803k) {
            this.f16149q = abstractC1803k;
        }

        @Override // S3.l
        public void d() {
            m.this.f16147a.remove(this.f16149q);
        }

        @Override // S3.l
        public void a() {
        }

        @Override // S3.l
        public void c() {
        }
    }
}
