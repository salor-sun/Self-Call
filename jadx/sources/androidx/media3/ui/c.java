package androidx.media3.ui;

import F1.k;
import G1.AbstractC0879a;
import G1.Y;
import android.text.Html;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import p023b8.AbstractC1938v;

/* JADX INFO: loaded from: classes.dex */
abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f25359a = Pattern.compile("(&#13;)?&#10;");

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f25360a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Map f25361b;

        private b(String str, Map map) {
            this.f25360a = str;
            this.f25361b = map;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.ui.c$c, reason: collision with other inner class name */
    static final class C0340c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Comparator f25362e = new Comparator() { // from class: androidx.media3.ui.d
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return c.C0340c.b((c.C0340c) obj, (c.C0340c) obj2);
            }
        };

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final Comparator f25363f = new Comparator() { // from class: androidx.media3.ui.e
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return c.C0340c.a((c.C0340c) obj, (c.C0340c) obj2);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f25364a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f25365b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f25366c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f25367d;

        public static /* synthetic */ int a(C0340c c0340c, C0340c c0340c2) {
            int iCompare = Integer.compare(c0340c2.f25364a, c0340c.f25364a);
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompareTo = c0340c2.f25366c.compareTo(c0340c.f25366c);
            return iCompareTo != 0 ? iCompareTo : c0340c2.f25367d.compareTo(c0340c.f25367d);
        }

        public static /* synthetic */ int b(C0340c c0340c, C0340c c0340c2) {
            int iCompare = Integer.compare(c0340c2.f25365b, c0340c.f25365b);
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompareTo = c0340c.f25366c.compareTo(c0340c2.f25366c);
            return iCompareTo != 0 ? iCompareTo : c0340c.f25367d.compareTo(c0340c2.f25367d);
        }

        private C0340c(int i10, int i11, String str, String str2) {
            this.f25364a = i10;
            this.f25365b = i11;
            this.f25366c = str;
            this.f25367d = str2;
        }
    }

    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f25368a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f25369b = new ArrayList();
    }

    public static b a(CharSequence charSequence, float f10) {
        if (charSequence == null) {
            return new b("", AbstractC1938v.l());
        }
        if (!(charSequence instanceof Spanned)) {
            return new b(b(charSequence), AbstractC1938v.l());
        }
        Spanned spanned = (Spanned) charSequence;
        HashSet hashSet = new HashSet();
        int i10 = 0;
        for (BackgroundColorSpan backgroundColorSpan : (BackgroundColorSpan[]) spanned.getSpans(0, spanned.length(), BackgroundColorSpan.class)) {
            hashSet.add(Integer.valueOf(backgroundColorSpan.getBackgroundColor()));
        }
        HashMap map = new HashMap();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            map.put(androidx.media3.ui.b.a("bg_" + iIntValue), Y.J("background-color:%s;", androidx.media3.ui.b.b(iIntValue)));
        }
        SparseArray sparseArrayC = c(spanned, f10);
        StringBuilder sb2 = new StringBuilder(spanned.length());
        int i11 = 0;
        while (i10 < sparseArrayC.size()) {
            int iKeyAt = sparseArrayC.keyAt(i10);
            sb2.append(b(spanned.subSequence(i11, iKeyAt)));
            d dVar = (d) sparseArrayC.get(iKeyAt);
            Collections.sort(dVar.f25369b, C0340c.f25363f);
            Iterator it2 = dVar.f25369b.iterator();
            while (it2.hasNext()) {
                sb2.append(((C0340c) it2.next()).f25367d);
            }
            Collections.sort(dVar.f25368a, C0340c.f25362e);
            Iterator it3 = dVar.f25368a.iterator();
            while (it3.hasNext()) {
                sb2.append(((C0340c) it3.next()).f25366c);
            }
            i10++;
            i11 = iKeyAt;
        }
        sb2.append(b(spanned.subSequence(i11, spanned.length())));
        return new b(sb2.toString(), map);
    }

    private static String b(CharSequence charSequence) {
        return f25359a.matcher(Html.escapeHtml(charSequence)).replaceAll("<br>");
    }

    private static SparseArray c(Spanned spanned, float f10) {
        SparseArray sparseArray = new SparseArray();
        for (Object obj : spanned.getSpans(0, spanned.length(), Object.class)) {
            String strE = e(obj, f10);
            String strD = d(obj);
            int spanStart = spanned.getSpanStart(obj);
            int spanEnd = spanned.getSpanEnd(obj);
            if (strE != null) {
                AbstractC0879a.e(strD);
                C0340c c0340c = new C0340c(spanStart, spanEnd, strE, strD);
                f(sparseArray, spanStart).f25368a.add(c0340c);
                f(sparseArray, spanEnd).f25369b.add(c0340c);
            }
        }
        return sparseArray;
    }

    private static String d(Object obj) {
        if ((obj instanceof StrikethroughSpan) || (obj instanceof ForegroundColorSpan) || (obj instanceof BackgroundColorSpan) || (obj instanceof F1.g) || (obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan) || (obj instanceof k)) {
            return "</span>";
        }
        if (obj instanceof TypefaceSpan) {
            if (((TypefaceSpan) obj).getFamily() != null) {
                return "</span>";
            }
            return null;
        }
        if (obj instanceof StyleSpan) {
            int style = ((StyleSpan) obj).getStyle();
            if (style == 1) {
                return "</b>";
            }
            if (style == 2) {
                return "</i>";
            }
            if (style == 3) {
                return "</i></b>";
            }
        } else {
            if (obj instanceof F1.i) {
                return "<rt>" + b(((F1.i) obj).f5060a) + "</rt></ruby>";
            }
            if (obj instanceof UnderlineSpan) {
                return "</u>";
            }
        }
        return null;
    }

    private static String e(Object obj, float f10) {
        if (obj instanceof StrikethroughSpan) {
            return "<span style='text-decoration:line-through;'>";
        }
        if (obj instanceof ForegroundColorSpan) {
            return Y.J("<span style='color:%s;'>", androidx.media3.ui.b.b(((ForegroundColorSpan) obj).getForegroundColor()));
        }
        if (obj instanceof BackgroundColorSpan) {
            return Y.J("<span class='bg_%s'>", Integer.valueOf(((BackgroundColorSpan) obj).getBackgroundColor()));
        }
        if (obj instanceof F1.g) {
            return "<span style='text-combine-upright:all;'>";
        }
        if (obj instanceof AbsoluteSizeSpan) {
            AbsoluteSizeSpan absoluteSizeSpan = (AbsoluteSizeSpan) obj;
            return Y.J("<span style='font-size:%.2fpx;'>", Float.valueOf(absoluteSizeSpan.getDip() ? absoluteSizeSpan.getSize() : absoluteSizeSpan.getSize() / f10));
        }
        if (obj instanceof RelativeSizeSpan) {
            return Y.J("<span style='font-size:%.2f%%;'>", Float.valueOf(((RelativeSizeSpan) obj).getSizeChange() * 100.0f));
        }
        if (obj instanceof TypefaceSpan) {
            String family = ((TypefaceSpan) obj).getFamily();
            if (family != null) {
                return Y.J("<span style='font-family:\"%s\";'>", family);
            }
            return null;
        }
        if (obj instanceof StyleSpan) {
            int style = ((StyleSpan) obj).getStyle();
            if (style == 1) {
                return "<b>";
            }
            if (style == 2) {
                return "<i>";
            }
            if (style != 3) {
                return null;
            }
            return "<b><i>";
        }
        if (!(obj instanceof F1.i)) {
            if (obj instanceof UnderlineSpan) {
                return "<u>";
            }
            if (!(obj instanceof k)) {
                return null;
            }
            k kVar = (k) obj;
            return Y.J("<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", h(kVar.f5065a, kVar.f5066b), g(kVar.f5067c));
        }
        int i10 = ((F1.i) obj).f5061b;
        if (i10 == -1) {
            return "<ruby style='ruby-position:unset;'>";
        }
        if (i10 == 1) {
            return "<ruby style='ruby-position:over;'>";
        }
        if (i10 != 2) {
            return null;
        }
        return "<ruby style='ruby-position:under;'>";
    }

    private static d f(SparseArray sparseArray, int i10) {
        d dVar = (d) sparseArray.get(i10);
        if (dVar != null) {
            return dVar;
        }
        d dVar2 = new d();
        sparseArray.put(i10, dVar2);
        return dVar2;
    }

    private static String g(int i10) {
        return i10 != 2 ? "over right" : "under left";
    }

    private static String h(int i10, int i11) {
        StringBuilder sb2 = new StringBuilder();
        if (i11 == 1) {
            sb2.append("filled ");
        } else if (i11 == 2) {
            sb2.append("open ");
        }
        if (i10 == 0) {
            sb2.append("none");
        } else if (i10 == 1) {
            sb2.append("circle");
        } else if (i10 == 2) {
            sb2.append("dot");
        } else if (i10 != 3) {
            sb2.append("unset");
        } else {
            sb2.append("sesame");
        }
        return sb2.toString();
    }
}
