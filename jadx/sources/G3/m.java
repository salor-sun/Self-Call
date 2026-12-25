package G3;

import android.graphics.Bitmap;
import android.os.Build;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class m implements k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Bitmap.Config[] f6323d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Bitmap.Config[] f6324e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Bitmap.Config[] f6325f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Bitmap.Config[] f6326g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Bitmap.Config[] f6327h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f6328a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f6329b = new g();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f6330c = new HashMap();

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f6331a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f6331a = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6331a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6331a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6331a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static final class b implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f6332a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6333b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Bitmap.Config f6334c;

        public b(c cVar) {
            this.f6332a = cVar;
        }

        @Override // G3.l
        public void a() {
            this.f6332a.c(this);
        }

        public void b(int i10, Bitmap.Config config) {
            this.f6333b = i10;
            this.f6334c = config;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f6333b == bVar.f6333b && Z3.l.e(this.f6334c, bVar.f6334c)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i10 = this.f6333b * 31;
            Bitmap.Config config = this.f6334c;
            return i10 + (config != null ? config.hashCode() : 0);
        }

        public String toString() {
            return m.h(this.f6333b, this.f6334c);
        }
    }

    static class c extends G3.c {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // G3.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public b a() {
            return new b(this);
        }

        public b e(int i10, Bitmap.Config config) {
            b bVar = (b) b();
            bVar.b(i10, config);
            return bVar;
        }
    }

    static {
        Bitmap.Config[] configArr = {Bitmap.Config.ARGB_8888, null};
        if (Build.VERSION.SDK_INT >= 26) {
            configArr = (Bitmap.Config[]) Arrays.copyOf(configArr, 3);
            configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        }
        f6323d = configArr;
        f6324e = configArr;
        f6325f = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f6326g = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f6327h = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    private void f(Integer num, Bitmap bitmap) {
        NavigableMap navigableMapJ = j(bitmap.getConfig());
        Integer num2 = (Integer) navigableMapJ.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                navigableMapJ.remove(num);
                return;
            } else {
                navigableMapJ.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + a(bitmap) + ", this: " + this);
    }

    private b g(int i10, Bitmap.Config config) {
        b bVarE = this.f6328a.e(i10, config);
        for (Bitmap.Config config2 : i(config)) {
            Integer num = (Integer) j(config2).ceilingKey(Integer.valueOf(i10));
            if (num != null && num.intValue() <= i10 * 8) {
                if (num.intValue() == i10 && (config2 != null ? config2.equals(config) : config == null)) {
                    break;
                    break;
                }
                this.f6328a.c(bVarE);
                return this.f6328a.e(num.intValue(), config2);
            }
        }
        return bVarE;
    }

    static String h(int i10, Bitmap.Config config) {
        return "[" + i10 + "](" + config + ")";
    }

    private static Bitmap.Config[] i(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT >= 26 && Bitmap.Config.RGBA_F16.equals(config)) {
            return f6324e;
        }
        int i10 = a.f6331a[config.ordinal()];
        if (i10 == 1) {
            return f6323d;
        }
        if (i10 == 2) {
            return f6325f;
        }
        if (i10 != 3) {
            return i10 != 4 ? new Bitmap.Config[]{config} : f6327h;
        }
        return f6326g;
    }

    private NavigableMap j(Bitmap.Config config) {
        NavigableMap navigableMap = (NavigableMap) this.f6330c.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f6330c.put(config, treeMap);
        return treeMap;
    }

    @Override // G3.k
    public String a(Bitmap bitmap) {
        return h(Z3.l.i(bitmap), bitmap.getConfig());
    }

    @Override // G3.k
    public String b(int i10, int i11, Bitmap.Config config) {
        return h(Z3.l.h(i10, i11, config), config);
    }

    @Override // G3.k
    public void c(Bitmap bitmap) {
        b bVarE = this.f6328a.e(Z3.l.i(bitmap), bitmap.getConfig());
        this.f6329b.d(bVarE, bitmap);
        NavigableMap navigableMapJ = j(bitmap.getConfig());
        Integer num = (Integer) navigableMapJ.get(Integer.valueOf(bVarE.f6333b));
        navigableMapJ.put(Integer.valueOf(bVarE.f6333b), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    @Override // G3.k
    public Bitmap d(int i10, int i11, Bitmap.Config config) {
        b bVarG = g(Z3.l.h(i10, i11, config), config);
        Bitmap bitmap = (Bitmap) this.f6329b.a(bVarG);
        if (bitmap != null) {
            f(Integer.valueOf(bVarG.f6333b), bitmap);
            bitmap.reconfigure(i10, i11, config);
        }
        return bitmap;
    }

    @Override // G3.k
    public int e(Bitmap bitmap) {
        return Z3.l.i(bitmap);
    }

    @Override // G3.k
    public Bitmap removeLast() {
        Bitmap bitmap = (Bitmap) this.f6329b.f();
        if (bitmap != null) {
            f(Integer.valueOf(Z3.l.i(bitmap)), bitmap);
        }
        return bitmap;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SizeConfigStrategy{groupedMap=");
        sb2.append(this.f6329b);
        sb2.append(", sortedSizes=(");
        for (Map.Entry entry : this.f6330c.entrySet()) {
            sb2.append(entry.getKey());
            sb2.append('[');
            sb2.append(entry.getValue());
            sb2.append("], ");
        }
        if (!this.f6330c.isEmpty()) {
            sb2.replace(sb2.length() - 2, sb2.length(), "");
        }
        sb2.append(")}");
        return sb2.toString();
    }
}
