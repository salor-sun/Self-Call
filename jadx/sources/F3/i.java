package F3;

import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f5266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f5267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final R3.e f5268c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p073f1.e f5269d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f5270e;

    interface a {
        v a(v vVar);
    }

    public i(Class cls, Class cls2, Class cls3, List list, R3.e eVar, p073f1.e eVar2) {
        this.f5266a = cls;
        this.f5267b = list;
        this.f5268c = eVar;
        this.f5269d = eVar2;
        this.f5270e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    private v b(com.bumptech.glide.load.data.e eVar, int i10, int i11, D3.h hVar) {
        List list = (List) Z3.k.d(this.f5269d.b());
        try {
            return c(eVar, i10, i11, hVar, list);
        } finally {
            this.f5269d.a(list);
        }
    }

    private v c(com.bumptech.glide.load.data.e eVar, int i10, int i11, D3.h hVar, List list) throws q {
        int size = this.f5267b.size();
        v vVarB = null;
        for (int i12 = 0; i12 < size; i12++) {
            D3.j jVar = (D3.j) this.f5267b.get(i12);
            try {
                if (jVar.a(eVar.a(), hVar)) {
                    vVarB = jVar.b(eVar.a(), i10, i11, hVar);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e10) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + jVar, e10);
                }
                list.add(e10);
            }
            if (vVarB != null) {
                break;
            }
        }
        if (vVarB != null) {
            return vVarB;
        }
        throw new q(this.f5270e, new ArrayList(list));
    }

    public v a(com.bumptech.glide.load.data.e eVar, int i10, int i11, D3.h hVar, a aVar) {
        return this.f5268c.a(aVar.a(b(eVar, i10, i11, hVar)), hVar);
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.f5266a + ", decoders=" + this.f5267b + ", transcoder=" + this.f5268c + '}';
    }
}
