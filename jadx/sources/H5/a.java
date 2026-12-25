package H5;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.os.Build;
import android.util.SparseArray;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f6717c = new b(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String[] f6718d = {"", "_bold", "_italic", "_bold_italic"};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String[] f6719e = {".ttf", ".otf"};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final a f6720f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f6721a = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f6722b = new LinkedHashMap();

    /* JADX INFO: renamed from: H5.a$a, reason: collision with other inner class name */
    private static final class C0088a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SparseArray f6723a = new SparseArray(4);

        public final Typeface a(int i10) {
            return (Typeface) this.f6723a.get(i10);
        }

        public final void b(int i10, Typeface typeface) {
            this.f6723a.put(i10, typeface);
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Typeface b(String str, int i10, AssetManager assetManager) {
            if (assetManager != null) {
                String str2 = a.f6718d[i10];
                for (String str3 : a.f6719e) {
                    try {
                        Typeface typefaceCreateFromAsset = Typeface.createFromAsset(assetManager, "fonts/" + str + str2 + str3);
                        n.f(typefaceCreateFromAsset, "createFromAsset(...)");
                        return typefaceCreateFromAsset;
                    } catch (RuntimeException unused) {
                    }
                }
            }
            Typeface typefaceCreate = Typeface.create(str, i10);
            n.f(typefaceCreate, "create(...)");
            return typefaceCreate;
        }

        public final a c() {
            return a.f6720f;
        }

        private b() {
        }
    }

    public final Typeface d(String str, int i10, AssetManager assetManager) {
        n.g(str, "fontFamilyName");
        return f(str, new c(i10, 0, 2, null), assetManager);
    }

    public final Typeface e(String str, int i10, boolean z10, AssetManager assetManager) {
        n.g(str, "fontFamilyName");
        return f(str, new c(i10, z10), assetManager);
    }

    public final Typeface f(String str, c cVar, AssetManager assetManager) {
        n.g(str, "fontFamilyName");
        n.g(cVar, "typefaceStyle");
        if (this.f6722b.containsKey(str)) {
            return cVar.a((Typeface) this.f6722b.get(str));
        }
        Map map = this.f6721a;
        Object c0088a = map.get(str);
        if (c0088a == null) {
            c0088a = new C0088a();
            map.put(str, c0088a);
        }
        C0088a c0088a2 = (C0088a) c0088a;
        int iB = cVar.b();
        Typeface typefaceA = c0088a2.a(iB);
        if (typefaceA != null) {
            return typefaceA;
        }
        Typeface typefaceB = f6717c.b(str, iB, assetManager);
        c0088a2.b(iB, typefaceB);
        return typefaceB;
    }

    public final void g(String str, int i10, Typeface typeface) {
        n.g(str, "fontFamilyName");
        if (typeface != null) {
            Map map = this.f6721a;
            Object c0088a = map.get(str);
            if (c0088a == null) {
                c0088a = new C0088a();
                map.put(str, c0088a);
            }
            ((C0088a) c0088a).b(i10, typeface);
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final C0089a f6724c = new C0089a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f6725a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f6726b;

        /* JADX INFO: renamed from: H5.a$c$a, reason: collision with other inner class name */
        public static final class C0089a {
            public /* synthetic */ C0089a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private C0089a() {
            }
        }

        public c(int i10, boolean z10) {
            this.f6725a = z10;
            this.f6726b = i10 == -1 ? 400 : i10;
        }

        public final Typeface a(Typeface typeface) {
            if (Build.VERSION.SDK_INT < 28) {
                Typeface typefaceCreate = Typeface.create(typeface, b());
                n.d(typefaceCreate);
                return typefaceCreate;
            }
            Typeface typefaceCreate2 = Typeface.create(typeface, this.f6726b, this.f6725a);
            n.d(typefaceCreate2);
            return typefaceCreate2;
        }

        public final int b() {
            if (this.f6726b < 700) {
                return this.f6725a ? 2 : 0;
            }
            return this.f6725a ? 3 : 1;
        }

        public /* synthetic */ c(int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(i10, (i12 & 2) != 0 ? -1 : i11);
        }

        public c(int i10, int i11) {
            i10 = i10 == -1 ? 0 : i10;
            this.f6725a = (i10 & 2) != 0;
            this.f6726b = i11 == -1 ? (i10 & 1) != 0 ? 700 : 400 : i11;
        }
    }
}
