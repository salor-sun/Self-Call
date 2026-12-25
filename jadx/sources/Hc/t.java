package Hc;

import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.AbstractC1945c;

/* JADX INFO: loaded from: classes2.dex */
public final class t implements Iterable, p040cb.a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final b f7113r = new b(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String[] f7114q;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f7115a = new ArrayList(20);

        public final a a(String str, String str2) {
            p026bb.n.g(str, "name");
            p026bb.n.g(str2, "value");
            b bVar = t.f7113r;
            bVar.e(str);
            bVar.f(str2, str);
            c(str, str2);
            return this;
        }

        public final a b(String str) {
            p026bb.n.g(str, "line");
            int iF0 = p308vc.q.f0(str, ':', 1, false, 4, null);
            if (iF0 != -1) {
                String strSubstring = str.substring(0, iF0);
                p026bb.n.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                String strSubstring2 = str.substring(iF0 + 1);
                p026bb.n.f(strSubstring2, "this as java.lang.String).substring(startIndex)");
                c(strSubstring, strSubstring2);
                return this;
            }
            if (str.charAt(0) != ':') {
                c("", str);
                return this;
            }
            String strSubstring3 = str.substring(1);
            p026bb.n.f(strSubstring3, "this as java.lang.String).substring(startIndex)");
            c("", strSubstring3);
            return this;
        }

        public final a c(String str, String str2) {
            p026bb.n.g(str, "name");
            p026bb.n.g(str2, "value");
            this.f7115a.add(str);
            this.f7115a.add(p308vc.q.f1(str2).toString());
            return this;
        }

        public final a d(String str, String str2) {
            p026bb.n.g(str, "name");
            p026bb.n.g(str2, "value");
            t.f7113r.e(str);
            c(str, str2);
            return this;
        }

        public final t e() {
            return new t((String[]) this.f7115a.toArray(new String[0]), null);
        }

        public final String f(String str) {
            p026bb.n.g(str, "name");
            int size = this.f7115a.size() - 2;
            int iB = Ua.c.b(size, 0, -2);
            if (iB > size) {
                return null;
            }
            while (!p308vc.q.y(str, (String) this.f7115a.get(size), true)) {
                if (size == iB) {
                    return null;
                }
                size -= 2;
            }
            return (String) this.f7115a.get(size + 1);
        }

        public final List g() {
            return this.f7115a;
        }

        public final a h(String str) {
            p026bb.n.g(str, "name");
            int i10 = 0;
            while (i10 < this.f7115a.size()) {
                if (p308vc.q.y(str, (String) this.f7115a.get(i10), true)) {
                    this.f7115a.remove(i10);
                    this.f7115a.remove(i10);
                    i10 -= 2;
                }
                i10 += 2;
            }
            return this;
        }

        public final a i(String str, String str2) {
            p026bb.n.g(str, "name");
            p026bb.n.g(str2, "value");
            b bVar = t.f7113r;
            bVar.e(str);
            bVar.f(str2, str);
            h(str);
            c(str, str2);
            return this;
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void e(String str) {
            if (str.length() <= 0) {
                throw new IllegalArgumentException("name is empty");
            }
            int length = str.length();
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = str.charAt(i10);
                if ('!' > cCharAt || cCharAt >= 127) {
                    throw new IllegalArgumentException(Ic.e.t("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i10), str).toString());
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void f(String str, String str2) {
            int length = str.length();
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = str.charAt(i10);
                if (cCharAt != '\t' && (' ' > cCharAt || cCharAt >= 127)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(Ic.e.t("Unexpected char %#04x at %d in %s value", Integer.valueOf(cCharAt), Integer.valueOf(i10), str2));
                    sb2.append(Ic.e.H(str2) ? "" : ": " + str);
                    throw new IllegalArgumentException(sb2.toString().toString());
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String g(String[] strArr, String str) {
            int length = strArr.length - 2;
            int iB = Ua.c.b(length, 0, -2);
            if (iB > length) {
                return null;
            }
            while (!p308vc.q.y(str, strArr[length], true)) {
                if (length == iB) {
                    return null;
                }
                length -= 2;
            }
            return strArr[length + 1];
        }

        public final t a(Map map) {
            p026bb.n.g(map, "headers");
            return h(map);
        }

        public final t h(Map map) {
            p026bb.n.g(map, "<this>");
            String[] strArr = new String[map.size() * 2];
            int i10 = 0;
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                String string = p308vc.q.f1(str).toString();
                String string2 = p308vc.q.f1(str2).toString();
                e(string);
                f(string2, string);
                strArr[i10] = string;
                strArr[i10 + 1] = string2;
                i10 += 2;
            }
            return new t(strArr, null);
        }

        public final t i(String... strArr) {
            p026bb.n.g(strArr, "namesAndValues");
            if (strArr.length % 2 != 0) {
                throw new IllegalArgumentException("Expected alternating header names and values");
            }
            String[] strArr2 = (String[]) strArr.clone();
            int length = strArr2.length;
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                String str = strArr2[i11];
                if (str == null) {
                    throw new IllegalArgumentException("Headers cannot be null");
                }
                strArr2[i11] = p308vc.q.f1(str).toString();
            }
            int iB = Ua.c.b(0, strArr2.length - 1, 2);
            if (iB >= 0) {
                while (true) {
                    String str2 = strArr2[i10];
                    String str3 = strArr2[i10 + 1];
                    e(str2);
                    f(str3, str2);
                    if (i10 == iB) {
                        break;
                    }
                    i10 += 2;
                }
            }
            return new t(strArr2, null);
        }

        private b() {
        }
    }

    public /* synthetic */ t(String[] strArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(strArr);
    }

    public final int a() {
        return size();
    }

    public final String b(String str) {
        p026bb.n.g(str, "name");
        return f7113r.g(this.f7114q, str);
    }

    public boolean equals(Object obj) {
        return (obj instanceof t) && Arrays.equals(this.f7114q, ((t) obj).f7114q);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f7114q);
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        int size = size();
        Pair[] pairArr = new Pair[size];
        for (int i10 = 0; i10 < size; i10++) {
            pairArr[i10] = Ma.v.a(n(i10), r(i10));
        }
        return AbstractC1945c.a(pairArr);
    }

    public final String n(int i10) {
        return this.f7114q[i10 * 2];
    }

    public final Set o() {
        TreeSet treeSet = new TreeSet(p308vc.q.A(p026bb.I.f27321a));
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            treeSet.add(n(i10));
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(treeSet);
        p026bb.n.f(setUnmodifiableSet, "unmodifiableSet(result)");
        return setUnmodifiableSet;
    }

    public final a p() {
        a aVar = new a();
        AbstractC1199u.D(aVar.g(), this.f7114q);
        return aVar;
    }

    public final Map q() {
        TreeMap treeMap = new TreeMap(p308vc.q.A(p026bb.I.f27321a));
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            String strN = n(i10);
            Locale locale = Locale.US;
            p026bb.n.f(locale, "US");
            String lowerCase = strN.toLowerCase(locale);
            p026bb.n.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            List arrayList = (List) treeMap.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
                treeMap.put(lowerCase, arrayList);
            }
            arrayList.add(r(i10));
        }
        return treeMap;
    }

    public final String r(int i10) {
        return this.f7114q[(i10 * 2) + 1];
    }

    public final List s(String str) {
        p026bb.n.g(str, "name");
        int size = size();
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < size; i10++) {
            if (p308vc.q.y(str, n(i10), true)) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(r(i10));
            }
        }
        if (arrayList == null) {
            return AbstractC1199u.l();
        }
        List listUnmodifiableList = Collections.unmodifiableList(arrayList);
        p026bb.n.f(listUnmodifiableList, "{\n      Collections.unmodifiableList(result)\n    }");
        return listUnmodifiableList;
    }

    public final int size() {
        return this.f7114q.length / 2;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            String strN = n(i10);
            String strR = r(i10);
            sb2.append(strN);
            sb2.append(": ");
            if (Ic.e.H(strN)) {
                strR = "██";
            }
            sb2.append(strR);
            sb2.append("\n");
        }
        String string = sb2.toString();
        p026bb.n.f(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    private t(String[] strArr) {
        this.f7114q = strArr;
    }
}
