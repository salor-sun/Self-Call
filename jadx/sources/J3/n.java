package J3;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface n {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final D3.f f7844a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List f7845b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final com.bumptech.glide.load.data.d f7846c;

        public a(D3.f fVar, com.bumptech.glide.load.data.d dVar) {
            this(fVar, Collections.EMPTY_LIST, dVar);
        }

        public a(D3.f fVar, List list, com.bumptech.glide.load.data.d dVar) {
            this.f7844a = (D3.f) Z3.k.d(fVar);
            this.f7845b = (List) Z3.k.d(list);
            this.f7846c = (com.bumptech.glide.load.data.d) Z3.k.d(dVar);
        }
    }

    a a(Object obj, int i10, int i11, D3.h hVar);

    boolean b(Object obj);
}
