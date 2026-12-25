package p147k5;

import com.facebook.imagepipeline.producers.d0;
import com.facebook.imagepipeline.producers.e0;
import com.facebook.imagepipeline.producers.l0;
import p188n4.a;
import p231q5.d;
import p272t4.c;

/* JADX INFO: loaded from: classes.dex */
public class b extends a {
    private b(d0 d0Var, l0 l0Var, d dVar) {
        super(d0Var, l0Var, dVar);
    }

    public static c H(d0 d0Var, l0 l0Var, d dVar) {
        if (p301v5.b.d()) {
            p301v5.b.a("CloseableProducerToDataSourceAdapter#create");
        }
        b bVar = new b(d0Var, l0Var, dVar);
        if (p301v5.b.d()) {
            p301v5.b.b();
        }
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p272t4.a
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public void h(a aVar) {
        a.E(aVar);
    }

    @Override // p272t4.a, p272t4.c
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public a a() {
        return a.u((a) super.a());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p147k5.a
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public void F(a aVar, int i10, e0 e0Var) {
        super.F(a.u(aVar), i10, e0Var);
    }
}
