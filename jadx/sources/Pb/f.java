package Pb;

import Na.AbstractC1199u;
import Na.K;
import Na.O;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f implements Nb.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f12911d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f12912e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final List f12913f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Map f12914g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String[] f12915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f12916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f12917c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12918a;

        static {
            int[] iArr = new int[Ob.a.e.c.EnumC0182c.values().length];
            try {
                iArr[Ob.a.e.c.EnumC0182c.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Ob.a.e.c.EnumC0182c.INTERNAL_TO_CLASS_ID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Ob.a.e.c.EnumC0182c.DESC_TO_CLASS_ID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f12918a = iArr;
        }
    }

    static {
        String strT0 = AbstractC1199u.t0(AbstractC1199u.o('k', 'o', 't', 'l', 'i', 'n'), "", null, null, 0, null, null, 62, null);
        f12912e = strT0;
        List listO = AbstractC1199u.o(strT0 + "/Any", strT0 + "/Nothing", strT0 + "/Unit", strT0 + "/Throwable", strT0 + "/Number", strT0 + "/Byte", strT0 + "/Double", strT0 + "/Float", strT0 + "/Int", strT0 + "/Long", strT0 + "/Short", strT0 + "/Boolean", strT0 + "/Char", strT0 + "/CharSequence", strT0 + "/String", strT0 + "/Comparable", strT0 + "/Enum", strT0 + "/Array", strT0 + "/ByteArray", strT0 + "/DoubleArray", strT0 + "/FloatArray", strT0 + "/IntArray", strT0 + "/LongArray", strT0 + "/ShortArray", strT0 + "/BooleanArray", strT0 + "/CharArray", strT0 + "/Cloneable", strT0 + "/Annotation", strT0 + "/collections/Iterable", strT0 + "/collections/MutableIterable", strT0 + "/collections/Collection", strT0 + "/collections/MutableCollection", strT0 + "/collections/List", strT0 + "/collections/MutableList", strT0 + "/collections/Set", strT0 + "/collections/MutableSet", strT0 + "/collections/Map", strT0 + "/collections/MutableMap", strT0 + "/collections/Map.Entry", strT0 + "/collections/MutableMap.MutableEntry", strT0 + "/collections/Iterator", strT0 + "/collections/MutableIterator", strT0 + "/collections/ListIterator", strT0 + "/collections/MutableListIterator");
        f12913f = listO;
        Iterable<K> iterableA1 = AbstractC1199u.a1(listO);
        LinkedHashMap linkedHashMap = new LinkedHashMap(p111hb.g.e(O.e(AbstractC1199u.w(iterableA1, 10)), 16));
        for (K k10 : iterableA1) {
            linkedHashMap.put((String) k10.d(), Integer.valueOf(k10.c()));
        }
        f12914g = linkedHashMap;
    }

    public f(String[] strArr, Set set, List list) {
        n.g(strArr, "strings");
        n.g(set, "localNameIndices");
        n.g(list, "records");
        this.f12915a = strArr;
        this.f12916b = set;
        this.f12917c = list;
    }

    @Override // Nb.d
    public boolean a(int i10) {
        return this.f12916b.contains(Integer.valueOf(i10));
    }

    @Override // Nb.d
    public String b(int i10) {
        return getString(i10);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0032  */
    @Override // Nb.d
    public String getString(int i10) {
        String strSubstring;
        Ob.a.e.c cVar = (Ob.a.e.c) this.f12917c.get(i10);
        if (cVar.P()) {
            strSubstring = cVar.I();
        } else if (cVar.N()) {
            List list = f12913f;
            int size = list.size();
            int iE = cVar.E();
            if (iE < 0 || iE >= size) {
                strSubstring = this.f12915a[i10];
            } else {
                strSubstring = (String) list.get(cVar.E());
            }
        } else {
            strSubstring = this.f12915a[i10];
        }
        if (cVar.K() >= 2) {
            List listL = cVar.L();
            n.d(listL);
            Integer num = (Integer) listL.get(0);
            Integer num2 = (Integer) listL.get(1);
            if (num.intValue() >= 0 && num.intValue() <= num2.intValue() && num2.intValue() <= strSubstring.length()) {
                n.d(strSubstring);
                n.d(num);
                int iIntValue = num.intValue();
                n.d(num2);
                strSubstring = strSubstring.substring(iIntValue, num2.intValue());
                n.f(strSubstring, "substring(...)");
            }
        }
        String strG = strSubstring;
        if (cVar.G() >= 2) {
            List listH = cVar.H();
            n.d(listH);
            Integer num3 = (Integer) listH.get(0);
            Integer num4 = (Integer) listH.get(1);
            n.d(strG);
            strG = q.G(strG, (char) num3.intValue(), (char) num4.intValue(), false, 4, null);
        }
        String strG2 = strG;
        Ob.a.e.c.EnumC0182c enumC0182cD = cVar.D();
        if (enumC0182cD == null) {
            enumC0182cD = Ob.a.e.c.EnumC0182c.NONE;
        }
        int i11 = b.f12918a[enumC0182cD.ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                n.d(strG2);
                strG2 = q.G(strG2, '$', '.', false, 4, null);
            } else {
                if (i11 != 3) {
                    throw new Ma.n();
                }
                if (strG2.length() >= 2) {
                    n.d(strG2);
                    strG2 = strG2.substring(1, strG2.length() - 1);
                    n.f(strG2, "substring(...)");
                }
                String str = strG2;
                n.d(str);
                strG2 = q.G(str, '$', '.', false, 4, null);
            }
        }
        n.d(strG2);
        return strG2;
    }
}
