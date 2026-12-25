package D5;

import Na.AbstractC1199u;
import com.facebook.react.bridge.JavaOnlyArray;
import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class A extends AbstractC0745b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final t f3474f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f3475g;

    private final class a extends c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f3476c;

        public a() {
            super();
        }

        public final int c() {
            return this.f3476c;
        }

        public final void d(int i10) {
            this.f3476c = i10;
        }
    }

    private final class b extends c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private double f3478c;

        public b() {
            super();
        }

        public final double c() {
            return this.f3478c;
        }

        public final void d(double d10) {
            this.f3478c = d10;
        }
    }

    private class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f3480a;

        public c() {
        }

        public final String a() {
            return this.f3480a;
        }

        public final void b(String str) {
            this.f3480a = str;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [D5.A$b, D5.A$c] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v5, types: [D5.A$a, D5.A$c] */
    public A(ReadableMap readableMap, t tVar) {
        List listL;
        ?? bVar;
        p026bb.n.g(readableMap, "config");
        p026bb.n.g(tVar, "nativeAnimatedNodesManager");
        this.f3474f = tVar;
        ReadableArray array = readableMap.getArray("transforms");
        if (array == null) {
            listL = AbstractC1199u.l();
        } else {
            int size = array.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i10 = 0; i10 < size; i10++) {
                ReadableMap map = array.getMap(i10);
                if (map == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                String string = map.getString("property");
                if (p026bb.n.c(map.getString("type"), "animated")) {
                    bVar = new a();
                    bVar.b(string);
                    bVar.d(map.getInt("nodeTag"));
                } else {
                    bVar = new b();
                    bVar.b(string);
                    bVar.d(map.getDouble("value"));
                }
                arrayList.add(bVar);
            }
            listL = arrayList;
        }
        this.f3475g = listL;
    }

    @Override // D5.AbstractC0745b
    public String e() {
        return "TransformAnimatedNode[" + this.f3491d + "]: transformConfigs: " + this.f3475g;
    }

    public final void i(JavaOnlyMap javaOnlyMap) {
        double dC;
        p026bb.n.g(javaOnlyMap, "propsMap");
        int size = this.f3475g.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i10 = 0; i10 < size; i10++) {
            c cVar = (c) this.f3475g.get(i10);
            if (cVar instanceof a) {
                AbstractC0745b abstractC0745bK = this.f3474f.k(((a) cVar).c());
                if (abstractC0745bK == null) {
                    throw new IllegalArgumentException("Mapped style node does not exist");
                }
                if (!(abstractC0745bK instanceof B)) {
                    throw new IllegalArgumentException("Unsupported type of node used as a transform child node " + abstractC0745bK.getClass());
                }
                dC = ((B) abstractC0745bK).l();
            } else {
                p026bb.n.e(cVar, "null cannot be cast to non-null type com.facebook.react.animated.TransformAnimatedNode.StaticTransformConfig");
                dC = ((b) cVar).c();
            }
            arrayList.add(JavaOnlyMap.INSTANCE.of(cVar.a(), Double.valueOf(dC)));
        }
        javaOnlyMap.putArray("transform", JavaOnlyArray.INSTANCE.from(arrayList));
    }
}
