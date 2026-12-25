package p027bc;

import Na.AbstractC1199u;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f27366c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f27367d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f27368e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f27369f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f27370g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f27371h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f27372i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f27373j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f27374k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f27375l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f27376m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f27377n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final d f27378o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final d f27379p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final d f27380q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final d f27381r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final d f27382s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final d f27383t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final d f27384u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final d f27385v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final d f27386w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final d f27387x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final List f27388y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final List f27389z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f27390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f27391b;

    public static final class a {

        /* JADX INFO: renamed from: bc.d$a$a, reason: collision with other inner class name */
        private static final class C0373a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f27392a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final String f27393b;

            public C0373a(int i10, String str) {
                n.g(str, "name");
                this.f27392a = i10;
                this.f27393b = str;
            }

            public final int a() {
                return this.f27392a;
            }

            public final String b() {
                return this.f27393b;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int j() {
            int i10 = d.f27367d;
            d.f27367d <<= 1;
            return i10;
        }

        public final int b() {
            return d.f27374k;
        }

        public final int c() {
            return d.f27375l;
        }

        public final int d() {
            return d.f27372i;
        }

        public final int e() {
            return d.f27368e;
        }

        public final int f() {
            return d.f27371h;
        }

        public final int g() {
            return d.f27369f;
        }

        public final int h() {
            return d.f27370g;
        }

        public final int i() {
            return d.f27373j;
        }

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        a.C0373a c0373a;
        a.C0373a c0373a2;
        a aVar = new a(null);
        f27366c = aVar;
        f27367d = 1;
        int iJ = aVar.j();
        f27368e = iJ;
        int iJ2 = aVar.j();
        f27369f = iJ2;
        int iJ3 = aVar.j();
        f27370g = iJ3;
        int iJ4 = aVar.j();
        f27371h = iJ4;
        int iJ5 = aVar.j();
        f27372i = iJ5;
        int iJ6 = aVar.j();
        f27373j = iJ6;
        int iJ7 = aVar.j() - 1;
        f27374k = iJ7;
        int i10 = iJ | iJ2 | iJ3;
        f27375l = i10;
        int i11 = iJ2 | iJ5 | iJ6;
        f27376m = i11;
        int i12 = iJ5 | iJ6;
        f27377n = i12;
        int i13 = 2;
        f27378o = new d(iJ7, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        f27379p = new d(i12, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        f27380q = new d(iJ, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        f27381r = new d(iJ2, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        f27382s = new d(iJ3, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        f27383t = new d(i10, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        f27384u = new d(iJ4, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        f27385v = new d(iJ5, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        f27386w = new d(iJ6, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        f27387x = new d(i11, 0 == true ? 1 : 0, i13, 0 == true ? 1 : 0);
        Field[] fields = d.class.getFields();
        n.f(fields, "getFields(...)");
        ArrayList<Field> arrayList = new ArrayList();
        for (Field field : fields) {
            if (Modifier.isStatic(field.getModifiers())) {
                arrayList.add(field);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Field field2 : arrayList) {
            Object obj = field2.get(null);
            d dVar = obj instanceof d ? (d) obj : null;
            if (dVar != null) {
                int i14 = dVar.f27391b;
                String name = field2.getName();
                n.f(name, "getName(...)");
                c0373a2 = new a.C0373a(i14, name);
            } else {
                c0373a2 = null;
            }
            if (c0373a2 != null) {
                arrayList2.add(c0373a2);
            }
        }
        f27388y = arrayList2;
        Field[] fields2 = d.class.getFields();
        n.f(fields2, "getFields(...)");
        ArrayList arrayList3 = new ArrayList();
        for (Field field3 : fields2) {
            if (Modifier.isStatic(field3.getModifiers())) {
                arrayList3.add(field3);
            }
        }
        ArrayList<Field> arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (n.c(((Field) obj2).getType(), Integer.TYPE)) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Field field4 : arrayList4) {
            Object obj3 = field4.get(null);
            n.e(obj3, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj3).intValue();
            if (iIntValue == ((-iIntValue) & iIntValue)) {
                String name2 = field4.getName();
                n.f(name2, "getName(...)");
                c0373a = new a.C0373a(iIntValue, name2);
            } else {
                c0373a = null;
            }
            if (c0373a != null) {
                arrayList5.add(c0373a);
            }
        }
        f27389z = arrayList5;
    }

    public d(int i10, List list) {
        n.g(list, "excludes");
        this.f27390a = list;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            i10 &= ~((c) it.next()).a();
        }
        this.f27391b = i10;
    }

    public final boolean a(int i10) {
        return (i10 & this.f27391b) != 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!n.c(d.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        n.e(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.DescriptorKindFilter");
        d dVar = (d) obj;
        return n.c(this.f27390a, dVar.f27390a) && this.f27391b == dVar.f27391b;
    }

    public int hashCode() {
        return (this.f27390a.hashCode() * 31) + this.f27391b;
    }

    public final List l() {
        return this.f27390a;
    }

    public final int m() {
        return this.f27391b;
    }

    public final d n(int i10) {
        int i11 = i10 & this.f27391b;
        if (i11 == 0) {
            return null;
        }
        return new d(i11, this.f27390a);
    }

    public String toString() {
        Object next;
        Iterator it = f27388y.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((a.C0373a) next).a() != this.f27391b);
        a.C0373a c0373a = (a.C0373a) next;
        String strB = c0373a != null ? c0373a.b() : null;
        if (strB == null) {
            List<a.C0373a> list = f27389z;
            ArrayList arrayList = new ArrayList();
            for (a.C0373a c0373a2 : list) {
                String strB2 = a(c0373a2.a()) ? c0373a2.b() : null;
                if (strB2 != null) {
                    arrayList.add(strB2);
                }
            }
            strB = AbstractC1199u.t0(arrayList, " | ", null, null, 0, null, null, 62, null);
        }
        return "DescriptorKindFilter(" + strB + ", " + this.f27390a + ')';
    }

    public /* synthetic */ d(int i10, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, (i11 & 2) != 0 ? AbstractC1199u.l() : list);
    }
}
