package F3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f5362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p073f1.e f5363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f5364c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f5365d;

    public t(Class cls, Class cls2, Class cls3, List list, p073f1.e eVar) {
        this.f5362a = cls;
        this.f5363b = eVar;
        this.f5364c = (List) Z3.k.c(list);
        this.f5365d = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    private v b(com.bumptech.glide.load.data.e eVar, D3.h hVar, int i10, int i11, i.a aVar, List list) throws q {
        int size = this.f5364c.size();
        v vVarA = null;
        for (int i12 = 0; i12 < size; i12++) {
            try {
                vVarA = ((i) this.f5364c.get(i12)).a(eVar, i10, i11, hVar, aVar);
            } catch (q e10) {
                list.add(e10);
            }
            if (vVarA != null) {
                break;
            }
        }
        if (vVarA != null) {
            return vVarA;
        }
        throw new q(this.f5365d, new ArrayList(list));
    }

    public v a(com.bumptech.glide.load.data.e eVar, D3.h hVar, int i10, int i11, i.a aVar) {
        List list = (List) Z3.k.d(this.f5363b.b());
        try {
            return b(eVar, hVar, i10, i11, aVar, list);
        } finally {
            this.f5363b.a(list);
        }
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f5364c.toArray()) + '}';
    }
}
