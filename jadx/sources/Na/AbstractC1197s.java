package Na;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import p026bb.AbstractC1945c;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: Na.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1197s extends AbstractC1196q {

    /* JADX INFO: renamed from: Na.s$a */
    public static final class a implements Iterable, p040cb.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Object[] f11682q;

        public a(Object[] objArr) {
            this.f11682q = objArr;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return AbstractC1945c.a(this.f11682q);
        }
    }

    /* JADX INFO: renamed from: Na.s$b */
    public static final class b implements p294uc.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object[] f11683a;

        public b(Object[] objArr) {
            this.f11683a = objArr;
        }

        @Override // p294uc.i
        public Iterator iterator() {
            return AbstractC1945c.a(this.f11683a);
        }
    }

    public static final Collection A0(int[] iArr, Collection collection) {
        p026bb.n.g(iArr, "<this>");
        p026bb.n.g(collection, "destination");
        for (int i10 : iArr) {
            collection.add(Integer.valueOf(i10));
        }
        return collection;
    }

    public static final Collection B0(Object[] objArr, Collection collection) {
        p026bb.n.g(objArr, "<this>");
        p026bb.n.g(collection, "destination");
        for (Object obj : objArr) {
            collection.add(obj);
        }
        return collection;
    }

    public static List C0(byte[] bArr) {
        p026bb.n.g(bArr, "<this>");
        int length = bArr.length;
        if (length != 0) {
            return length != 1 ? L0(bArr) : AbstractC1200v.e(Byte.valueOf(bArr[0]));
        }
        return AbstractC1201w.l();
    }

    public static List D0(char[] cArr) {
        p026bb.n.g(cArr, "<this>");
        int length = cArr.length;
        if (length != 0) {
            return length != 1 ? M0(cArr) : AbstractC1200v.e(Character.valueOf(cArr[0]));
        }
        return AbstractC1201w.l();
    }

    public static List E0(double[] dArr) {
        p026bb.n.g(dArr, "<this>");
        int length = dArr.length;
        if (length != 0) {
            return length != 1 ? N0(dArr) : AbstractC1200v.e(Double.valueOf(dArr[0]));
        }
        return AbstractC1201w.l();
    }

    public static List F0(float[] fArr) {
        p026bb.n.g(fArr, "<this>");
        int length = fArr.length;
        if (length != 0) {
            return length != 1 ? O0(fArr) : AbstractC1200v.e(Float.valueOf(fArr[0]));
        }
        return AbstractC1201w.l();
    }

    public static List G0(int[] iArr) {
        p026bb.n.g(iArr, "<this>");
        int length = iArr.length;
        if (length != 0) {
            return length != 1 ? P0(iArr) : AbstractC1200v.e(Integer.valueOf(iArr[0]));
        }
        return AbstractC1201w.l();
    }

    public static List H0(long[] jArr) {
        p026bb.n.g(jArr, "<this>");
        int length = jArr.length;
        if (length != 0) {
            return length != 1 ? Q0(jArr) : AbstractC1200v.e(Long.valueOf(jArr[0]));
        }
        return AbstractC1201w.l();
    }

    public static Iterable I(Object[] objArr) {
        p026bb.n.g(objArr, "<this>");
        return objArr.length == 0 ? AbstractC1201w.l() : new a(objArr);
    }

    public static List I0(Object[] objArr) {
        p026bb.n.g(objArr, "<this>");
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? R0(objArr) : AbstractC1200v.e(objArr[0]);
        }
        return AbstractC1201w.l();
    }

    public static p294uc.i J(Object[] objArr) {
        p026bb.n.g(objArr, "<this>");
        return objArr.length == 0 ? p294uc.l.i() : new b(objArr);
    }

    public static List J0(short[] sArr) {
        p026bb.n.g(sArr, "<this>");
        int length = sArr.length;
        if (length != 0) {
            return length != 1 ? S0(sArr) : AbstractC1200v.e(Short.valueOf(sArr[0]));
        }
        return AbstractC1201w.l();
    }

    public static boolean K(char[] cArr, char c10) {
        p026bb.n.g(cArr, "<this>");
        return b0(cArr, c10) >= 0;
    }

    public static List K0(boolean[] zArr) {
        p026bb.n.g(zArr, "<this>");
        int length = zArr.length;
        if (length != 0) {
            return length != 1 ? T0(zArr) : AbstractC1200v.e(Boolean.valueOf(zArr[0]));
        }
        return AbstractC1201w.l();
    }

    public static final boolean L(int[] iArr, int i10) {
        p026bb.n.g(iArr, "<this>");
        return c0(iArr, i10) >= 0;
    }

    public static final List L0(byte[] bArr) {
        p026bb.n.g(bArr, "<this>");
        ArrayList arrayList = new ArrayList(bArr.length);
        for (byte b10 : bArr) {
            arrayList.add(Byte.valueOf(b10));
        }
        return arrayList;
    }

    public static boolean M(Object[] objArr, Object obj) {
        p026bb.n.g(objArr, "<this>");
        return d0(objArr, obj) >= 0;
    }

    public static final List M0(char[] cArr) {
        p026bb.n.g(cArr, "<this>");
        ArrayList arrayList = new ArrayList(cArr.length);
        for (char c10 : cArr) {
            arrayList.add(Character.valueOf(c10));
        }
        return arrayList;
    }

    public static List N(Object[] objArr, int i10) {
        p026bb.n.g(objArr, "<this>");
        if (i10 >= 0) {
            return z0(objArr, p111hb.g.e(objArr.length - i10, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
    }

    public static final List N0(double[] dArr) {
        p026bb.n.g(dArr, "<this>");
        ArrayList arrayList = new ArrayList(dArr.length);
        for (double d10 : dArr) {
            arrayList.add(Double.valueOf(d10));
        }
        return arrayList;
    }

    public static List O(Object[] objArr) {
        p026bb.n.g(objArr, "<this>");
        return (List) P(objArr, new ArrayList());
    }

    public static final List O0(float[] fArr) {
        p026bb.n.g(fArr, "<this>");
        ArrayList arrayList = new ArrayList(fArr.length);
        for (float f10 : fArr) {
            arrayList.add(Float.valueOf(f10));
        }
        return arrayList;
    }

    public static final Collection P(Object[] objArr, Collection collection) {
        p026bb.n.g(objArr, "<this>");
        p026bb.n.g(collection, "destination");
        for (Object obj : objArr) {
            if (obj != null) {
                collection.add(obj);
            }
        }
        return collection;
    }

    public static final List P0(int[] iArr) {
        p026bb.n.g(iArr, "<this>");
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i10 : iArr) {
            arrayList.add(Integer.valueOf(i10));
        }
        return arrayList;
    }

    public static int Q(int[] iArr) {
        p026bb.n.g(iArr, "<this>");
        if (iArr.length != 0) {
            return iArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static final List Q0(long[] jArr) {
        p026bb.n.g(jArr, "<this>");
        ArrayList arrayList = new ArrayList(jArr.length);
        for (long j10 : jArr) {
            arrayList.add(Long.valueOf(j10));
        }
        return arrayList;
    }

    public static Object R(Object[] objArr) {
        p026bb.n.g(objArr, "<this>");
        if (objArr.length != 0) {
            return objArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static List R0(Object[] objArr) {
        p026bb.n.g(objArr, "<this>");
        return new ArrayList(AbstractC1201w.i(objArr, false, 1, null));
    }

    public static Object S(Object[] objArr) {
        p026bb.n.g(objArr, "<this>");
        if (objArr.length == 0) {
            return null;
        }
        return objArr[0];
    }

    public static final List S0(short[] sArr) {
        p026bb.n.g(sArr, "<this>");
        ArrayList arrayList = new ArrayList(sArr.length);
        for (short s10 : sArr) {
            arrayList.add(Short.valueOf(s10));
        }
        return arrayList;
    }

    public static p111hb.f T(byte[] bArr) {
        p026bb.n.g(bArr, "<this>");
        return new p111hb.f(0, U(bArr));
    }

    public static final List T0(boolean[] zArr) {
        p026bb.n.g(zArr, "<this>");
        ArrayList arrayList = new ArrayList(zArr.length);
        for (boolean z10 : zArr) {
            arrayList.add(Boolean.valueOf(z10));
        }
        return arrayList;
    }

    public static final int U(byte[] bArr) {
        p026bb.n.g(bArr, "<this>");
        return bArr.length - 1;
    }

    public static Set U0(int[] iArr) {
        p026bb.n.g(iArr, "<this>");
        return (Set) A0(iArr, new LinkedHashSet(Q.e(iArr.length)));
    }

    public static int V(int[] iArr) {
        p026bb.n.g(iArr, "<this>");
        return iArr.length - 1;
    }

    public static Set V0(Object[] objArr) {
        p026bb.n.g(objArr, "<this>");
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? (Set) B0(objArr, new LinkedHashSet(Q.e(objArr.length))) : Y.c(objArr[0]);
        }
        return Z.d();
    }

    public static int W(long[] jArr) {
        p026bb.n.g(jArr, "<this>");
        return jArr.length - 1;
    }

    public static Iterable W0(final Object[] objArr) {
        p026bb.n.g(objArr, "<this>");
        return new L(new p012ab.a() { // from class: Na.r
            @Override // p012ab.a
            public final Object invoke() {
                return AbstractC1197s.X0(objArr);
            }
        });
    }

    public static int X(Object[] objArr) {
        p026bb.n.g(objArr, "<this>");
        return objArr.length - 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterator X0(Object[] objArr) {
        return AbstractC1945c.a(objArr);
    }

    public static Double Y(double[] dArr, int i10) {
        p026bb.n.g(dArr, "<this>");
        if (i10 < 0 || i10 >= dArr.length) {
            return null;
        }
        return Double.valueOf(dArr[i10]);
    }

    public static List Y0(int[] iArr, Object[] objArr) {
        p026bb.n.g(iArr, "<this>");
        p026bb.n.g(objArr, "other");
        int iMin = Math.min(iArr.length, objArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i10 = 0; i10 < iMin; i10++) {
            int i11 = iArr[i10];
            arrayList.add(Ma.v.a(Integer.valueOf(i11), objArr[i10]));
        }
        return arrayList;
    }

    public static Integer Z(int[] iArr, int i10) {
        p026bb.n.g(iArr, "<this>");
        if (i10 < 0 || i10 >= iArr.length) {
            return null;
        }
        return Integer.valueOf(iArr[i10]);
    }

    public static List Z0(Object[] objArr, Iterable iterable) {
        p026bb.n.g(objArr, "<this>");
        p026bb.n.g(iterable, "other");
        int length = objArr.length;
        ArrayList arrayList = new ArrayList(Math.min(AbstractC1202x.w(iterable, 10), length));
        int i10 = 0;
        for (Object obj : iterable) {
            if (i10 >= length) {
                break;
            }
            arrayList.add(Ma.v.a(objArr[i10], obj));
            i10++;
        }
        return arrayList;
    }

    public static Object a0(Object[] objArr, int i10) {
        p026bb.n.g(objArr, "<this>");
        if (i10 < 0 || i10 >= objArr.length) {
            return null;
        }
        return objArr[i10];
    }

    public static List a1(Object[] objArr, Object[] objArr2) {
        p026bb.n.g(objArr, "<this>");
        p026bb.n.g(objArr2, "other");
        int iMin = Math.min(objArr.length, objArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i10 = 0; i10 < iMin; i10++) {
            arrayList.add(Ma.v.a(objArr[i10], objArr2[i10]));
        }
        return arrayList;
    }

    public static final int b0(char[] cArr, char c10) {
        p026bb.n.g(cArr, "<this>");
        int length = cArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (c10 == cArr[i10]) {
                return i10;
            }
        }
        return -1;
    }

    public static final int c0(int[] iArr, int i10) {
        p026bb.n.g(iArr, "<this>");
        int length = iArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (i10 == iArr[i11]) {
                return i11;
            }
        }
        return -1;
    }

    public static int d0(Object[] objArr, Object obj) {
        p026bb.n.g(objArr, "<this>");
        int i10 = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i10 < length) {
                if (objArr[i10] == null) {
                    return i10;
                }
                i10++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i10 < length2) {
            if (p026bb.n.c(obj, objArr[i10])) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public static final Appendable e0(byte[] bArr, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, Function1 function1) throws IOException {
        p026bb.n.g(bArr, "<this>");
        p026bb.n.g(appendable, "buffer");
        p026bb.n.g(charSequence, "separator");
        p026bb.n.g(charSequence2, "prefix");
        p026bb.n.g(charSequence3, "postfix");
        p026bb.n.g(charSequence4, "truncated");
        appendable.append(charSequence2);
        int i11 = 0;
        for (byte b10 : bArr) {
            i11++;
            if (i11 > 1) {
                appendable.append(charSequence);
            }
            if (i10 >= 0 && i11 > i10) {
                break;
            }
            if (function1 != null) {
                appendable.append((CharSequence) function1.c(Byte.valueOf(b10)));
            } else {
                appendable.append(String.valueOf((int) b10));
            }
        }
        if (i10 >= 0 && i11 > i10) {
            appendable.append(charSequence4);
        }
        appendable.append(charSequence3);
        return appendable;
    }

    public static final Appendable f0(int[] iArr, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, Function1 function1) throws IOException {
        p026bb.n.g(iArr, "<this>");
        p026bb.n.g(appendable, "buffer");
        p026bb.n.g(charSequence, "separator");
        p026bb.n.g(charSequence2, "prefix");
        p026bb.n.g(charSequence3, "postfix");
        p026bb.n.g(charSequence4, "truncated");
        appendable.append(charSequence2);
        int i11 = 0;
        for (int i12 : iArr) {
            i11++;
            if (i11 > 1) {
                appendable.append(charSequence);
            }
            if (i10 >= 0 && i11 > i10) {
                break;
            }
            if (function1 != null) {
                appendable.append((CharSequence) function1.c(Integer.valueOf(i12)));
            } else {
                appendable.append(String.valueOf(i12));
            }
        }
        if (i10 >= 0 && i11 > i10) {
            appendable.append(charSequence4);
        }
        appendable.append(charSequence3);
        return appendable;
    }

    public static final Appendable g0(Object[] objArr, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, Function1 function1) throws IOException {
        p026bb.n.g(objArr, "<this>");
        p026bb.n.g(appendable, "buffer");
        p026bb.n.g(charSequence, "separator");
        p026bb.n.g(charSequence2, "prefix");
        p026bb.n.g(charSequence3, "postfix");
        p026bb.n.g(charSequence4, "truncated");
        appendable.append(charSequence2);
        int i11 = 0;
        for (Object obj : objArr) {
            i11++;
            if (i11 > 1) {
                appendable.append(charSequence);
            }
            if (i10 >= 0 && i11 > i10) {
                break;
            }
            p308vc.q.a(appendable, obj, function1);
        }
        if (i10 >= 0 && i11 > i10) {
            appendable.append(charSequence4);
        }
        appendable.append(charSequence3);
        return appendable;
    }

    public static final String i0(byte[] bArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, Function1 function1) {
        p026bb.n.g(bArr, "<this>");
        p026bb.n.g(charSequence, "separator");
        p026bb.n.g(charSequence2, "prefix");
        p026bb.n.g(charSequence3, "postfix");
        p026bb.n.g(charSequence4, "truncated");
        return ((StringBuilder) e0(bArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i10, charSequence4, function1)).toString();
    }

    public static final String j0(int[] iArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, Function1 function1) {
        p026bb.n.g(iArr, "<this>");
        p026bb.n.g(charSequence, "separator");
        p026bb.n.g(charSequence2, "prefix");
        p026bb.n.g(charSequence3, "postfix");
        p026bb.n.g(charSequence4, "truncated");
        return ((StringBuilder) f0(iArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i10, charSequence4, function1)).toString();
    }

    public static final String k0(Object[] objArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, Function1 function1) {
        p026bb.n.g(objArr, "<this>");
        p026bb.n.g(charSequence, "separator");
        p026bb.n.g(charSequence2, "prefix");
        p026bb.n.g(charSequence3, "postfix");
        p026bb.n.g(charSequence4, "truncated");
        return ((StringBuilder) g0(objArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i10, charSequence4, function1)).toString();
    }

    public static /* synthetic */ String l0(byte[] bArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i11 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i11 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i11 & 8) != 0) {
            i10 = -1;
        }
        if ((i11 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i11 & 32) != 0) {
            function1 = null;
        }
        CharSequence charSequence5 = charSequence4;
        Function1 function2 = function1;
        return i0(bArr, charSequence, charSequence2, charSequence3, i10, charSequence5, function2);
    }

    public static /* synthetic */ String m0(int[] iArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i11 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i11 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i11 & 8) != 0) {
            i10 = -1;
        }
        if ((i11 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i11 & 32) != 0) {
            function1 = null;
        }
        CharSequence charSequence5 = charSequence4;
        Function1 function2 = function1;
        return j0(iArr, charSequence, charSequence2, charSequence3, i10, charSequence5, function2);
    }

    public static /* synthetic */ String n0(Object[] objArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i11 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i11 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i11 & 8) != 0) {
            i10 = -1;
        }
        if ((i11 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i11 & 32) != 0) {
            function1 = null;
        }
        CharSequence charSequence5 = charSequence4;
        Function1 function2 = function1;
        return k0(objArr, charSequence, charSequence2, charSequence3, i10, charSequence5, function2);
    }

    public static Object o0(Object[] objArr) {
        p026bb.n.g(objArr, "<this>");
        if (objArr.length != 0) {
            return objArr[X(objArr)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static final int p0(int[] iArr, int i10) {
        p026bb.n.g(iArr, "<this>");
        int length = iArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                if (i10 == iArr[length]) {
                    return length;
                }
                if (i11 >= 0) {
                    length = i11;
                }
            }
        }
        return -1;
    }

    public static int q0(Object[] objArr, Object obj) {
        p026bb.n.g(objArr, "<this>");
        if (obj == null) {
            int length = objArr.length - 1;
            if (length >= 0) {
                while (true) {
                    int i10 = length - 1;
                    if (objArr[length] == null) {
                        return length;
                    }
                    if (i10 >= 0) {
                        length = i10;
                    }
                }
            }
        } else {
            int length2 = objArr.length - 1;
            if (length2 >= 0) {
                while (true) {
                    int i11 = length2 - 1;
                    if (p026bb.n.c(obj, objArr[length2])) {
                        return length2;
                    }
                    if (i11 < 0) {
                        break;
                    }
                    length2 = i11;
                }
            }
        }
        return -1;
    }

    public static Comparable r0(Comparable[] comparableArr) {
        p026bb.n.g(comparableArr, "<this>");
        if (comparableArr.length == 0) {
            return null;
        }
        Comparable comparable = comparableArr[0];
        int iX = X(comparableArr);
        int i10 = 1;
        if (1 <= iX) {
            while (true) {
                Comparable comparable2 = comparableArr[i10];
                if (comparable.compareTo(comparable2) < 0) {
                    comparable = comparable2;
                }
                if (i10 == iX) {
                    break;
                }
                i10++;
            }
        }
        return comparable;
    }

    public static Object[] s0(Object[] objArr) {
        p026bb.n.g(objArr, "<this>");
        for (Object obj : objArr) {
            if (obj == null) {
                throw new IllegalArgumentException("null element found in " + objArr + '.');
            }
        }
        return objArr;
    }

    public static List t0(Object[] objArr) {
        p026bb.n.g(objArr, "<this>");
        if (objArr.length == 0) {
            return AbstractC1201w.l();
        }
        List listR0 = R0(objArr);
        D.W(listR0);
        return listR0;
    }

    public static char u0(char[] cArr) {
        p026bb.n.g(cArr, "<this>");
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static Object v0(Object[] objArr) {
        p026bb.n.g(objArr, "<this>");
        int length = objArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return objArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static Object w0(Object[] objArr) {
        p026bb.n.g(objArr, "<this>");
        if (objArr.length == 1) {
            return objArr[0];
        }
        return null;
    }

    public static final Object[] x0(Object[] objArr, Comparator comparator) {
        p026bb.n.g(objArr, "<this>");
        p026bb.n.g(comparator, "comparator");
        if (objArr.length == 0) {
            return objArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        p026bb.n.f(objArrCopyOf, "copyOf(...)");
        AbstractC1196q.F(objArrCopyOf, comparator);
        return objArrCopyOf;
    }

    public static List y0(Object[] objArr, Comparator comparator) {
        p026bb.n.g(objArr, "<this>");
        p026bb.n.g(comparator, "comparator");
        return AbstractC1196q.e(x0(objArr, comparator));
    }

    public static final List z0(Object[] objArr, int i10) {
        p026bb.n.g(objArr, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
        }
        if (i10 == 0) {
            return AbstractC1201w.l();
        }
        int length = objArr.length;
        if (i10 >= length) {
            return I0(objArr);
        }
        if (i10 == 1) {
            return AbstractC1200v.e(objArr[length - 1]);
        }
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = length - i10; i11 < length; i11++) {
            arrayList.add(objArr[i11]);
        }
        return arrayList;
    }
}
