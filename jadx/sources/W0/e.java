package W0;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.Base64;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    static class a {
        static int a(TypedArray typedArray, int i10) {
            return typedArray.getType(i10);
        }
    }

    public interface b {
    }

    public static final class c implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d[] f18154a;

        public c(d[] dVarArr) {
            this.f18154a = dVarArr;
        }

        public d[] a() {
            return this.f18154a;
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f18155a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f18156b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f18157c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f18158d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f18159e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f18160f;

        public d(String str, int i10, boolean z10, String str2, int i11, int i12) {
            this.f18155a = str;
            this.f18156b = i10;
            this.f18157c = z10;
            this.f18158d = str2;
            this.f18159e = i11;
            this.f18160f = i12;
        }

        public String a() {
            return this.f18155a;
        }

        public int b() {
            return this.f18160f;
        }

        public int c() {
            return this.f18159e;
        }

        public String d() {
            return this.f18158d;
        }

        public int e() {
            return this.f18156b;
        }

        public boolean f() {
            return this.f18157c;
        }
    }

    /* JADX INFO: renamed from: W0.e$e, reason: collision with other inner class name */
    public static final class C0263e implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p030c1.f f18161a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p030c1.f f18162b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f18163c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f18164d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f18165e;

        public C0263e(p030c1.f fVar, p030c1.f fVar2, int i10, int i11, String str) {
            this.f18161a = fVar;
            this.f18162b = fVar2;
            this.f18164d = i10;
            this.f18163c = i11;
            this.f18165e = str;
        }

        public p030c1.f a() {
            return this.f18162b;
        }

        public int b() {
            return this.f18164d;
        }

        public p030c1.f c() {
            return this.f18161a;
        }

        public String d() {
            return this.f18165e;
        }

        public int e() {
            return this.f18163c;
        }
    }

    private static int a(TypedArray typedArray, int i10) {
        return a.a(typedArray, i10);
    }

    public static b b(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        int next;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return d(xmlPullParser, resources);
        }
        throw new XmlPullParserException("No start tag found");
    }

    public static List c(Resources resources, int i10) {
        if (i10 == 0) {
            return Collections.EMPTY_LIST;
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i10);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            if (a(typedArrayObtainTypedArray, 0) == 1) {
                for (int i11 = 0; i11 < typedArrayObtainTypedArray.length(); i11++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i11, 0);
                    if (resourceId != 0) {
                        arrayList.add(h(resources.getStringArray(resourceId)));
                    }
                }
            } else {
                arrayList.add(h(resources.getStringArray(i10)));
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    private static b d(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "font-family");
        if (xmlPullParser.getName().equals("font-family")) {
            return e(xmlPullParser, resources);
        }
        g(xmlPullParser);
        return null;
    }

    private static b e(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), T0.d.f16609h);
        String string = typedArrayObtainAttributes.getString(T0.d.f16610i);
        String string2 = typedArrayObtainAttributes.getString(T0.d.f16615n);
        String string3 = typedArrayObtainAttributes.getString(T0.d.f16616o);
        String string4 = typedArrayObtainAttributes.getString(T0.d.f16612k);
        int resourceId = typedArrayObtainAttributes.getResourceId(T0.d.f16611j, 0);
        int integer = typedArrayObtainAttributes.getInteger(T0.d.f16613l, 1);
        int integer2 = typedArrayObtainAttributes.getInteger(T0.d.f16614m, 500);
        String string5 = typedArrayObtainAttributes.getString(T0.d.f16617p);
        typedArrayObtainAttributes.recycle();
        if (string != null && string2 != null && string3 != null) {
            while (xmlPullParser.next() != 3) {
                g(xmlPullParser);
            }
            List listC = c(resources, resourceId);
            return new C0263e(new p030c1.f(string, string2, string3, listC), string4 != null ? new p030c1.f(string, string2, string4, listC) : null, integer, integer2, string5);
        }
        ArrayList arrayList = new ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("font")) {
                    arrayList.add(f(xmlPullParser, resources));
                } else {
                    g(xmlPullParser);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new c((d[]) arrayList.toArray(new d[0]));
    }

    private static d f(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), T0.d.f16618q);
        int i10 = typedArrayObtainAttributes.getInt(typedArrayObtainAttributes.hasValue(T0.d.f16627z) ? T0.d.f16627z : T0.d.f16620s, 400);
        boolean z10 = 1 == typedArrayObtainAttributes.getInt(typedArrayObtainAttributes.hasValue(T0.d.f16625x) ? T0.d.f16625x : T0.d.f16621t, 0);
        int i11 = typedArrayObtainAttributes.hasValue(T0.d.f16585A) ? T0.d.f16585A : T0.d.f16622u;
        String string = typedArrayObtainAttributes.getString(typedArrayObtainAttributes.hasValue(T0.d.f16626y) ? T0.d.f16626y : T0.d.f16623v);
        int i12 = typedArrayObtainAttributes.getInt(i11, 0);
        int i13 = typedArrayObtainAttributes.hasValue(T0.d.f16624w) ? T0.d.f16624w : T0.d.f16619r;
        int resourceId = typedArrayObtainAttributes.getResourceId(i13, 0);
        String string2 = typedArrayObtainAttributes.getString(i13);
        typedArrayObtainAttributes.recycle();
        while (xmlPullParser.next() != 3) {
            g(xmlPullParser);
        }
        return new d(string2, i10, z10, string, i12, resourceId);
    }

    private static void g(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i10 = 1;
        while (i10 > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i10++;
            } else if (next == 3) {
                i10--;
            }
        }
    }

    private static List h(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(Base64.decode(str, 0));
        }
        return arrayList;
    }
}
