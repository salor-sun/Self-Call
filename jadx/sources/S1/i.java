package S1;

import D1.C0739v;
import D1.Q;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class i extends j {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final i f15776n;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f15777d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f15778e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f15779f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f15780g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f15781h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f15782i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0739v f15783j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f15784k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Map f15785l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final List f15786m;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f15787a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C0739v f15788b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f15789c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f15790d;

        public a(Uri uri, C0739v c0739v, String str, String str2) {
            this.f15787a = uri;
            this.f15788b = c0739v;
            this.f15789c = str;
            this.f15790d = str2;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f15791a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C0739v f15792b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f15793c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f15794d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f15795e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f15796f;

        public b(Uri uri, C0739v c0739v, String str, String str2, String str3, String str4) {
            this.f15791a = uri;
            this.f15792b = c0739v;
            this.f15793c = str;
            this.f15794d = str2;
            this.f15795e = str3;
            this.f15796f = str4;
        }

        public static b b(Uri uri) {
            return new b(uri, new C0739v.b().j0("0").W("application/x-mpegURL").P(), null, null, null, null);
        }

        public b a(C0739v c0739v) {
            return new b(this.f15791a, c0739v, this.f15793c, this.f15794d, this.f15795e, this.f15796f);
        }
    }

    static {
        List list = Collections.EMPTY_LIST;
        f15776n = new i("", list, list, list, list, list, list, null, list, false, Collections.EMPTY_MAP, list);
    }

    public i(String str, List list, List list2, List list3, List list4, List list5, List list6, C0739v c0739v, List list7, boolean z10, Map map, List list8) {
        super(str, list, z10);
        this.f15777d = Collections.unmodifiableList(f(list2, list3, list4, list5, list6));
        this.f15778e = Collections.unmodifiableList(list2);
        this.f15779f = Collections.unmodifiableList(list3);
        this.f15780g = Collections.unmodifiableList(list4);
        this.f15781h = Collections.unmodifiableList(list5);
        this.f15782i = Collections.unmodifiableList(list6);
        this.f15783j = c0739v;
        this.f15784k = list7 != null ? Collections.unmodifiableList(list7) : null;
        this.f15785l = Collections.unmodifiableMap(map);
        this.f15786m = Collections.unmodifiableList(list8);
    }

    private static void b(List list, List list2) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            Uri uri = ((a) list.get(i10)).f15787a;
            if (uri != null && !list2.contains(uri)) {
                list2.add(uri);
            }
        }
    }

    private static List d(List list, int i10, List list2) {
        ArrayList arrayList = new ArrayList(list2.size());
        for (int i11 = 0; i11 < list.size(); i11++) {
            Object obj = list.get(i11);
            for (int i12 = 0; i12 < list2.size(); i12++) {
                Q q10 = (Q) list2.get(i12);
                if (q10.f2977r == i10 && q10.f2978s == i11) {
                    arrayList.add(obj);
                    break;
                }
            }
        }
        return arrayList;
    }

    public static i e(String str) {
        List listSingletonList = Collections.singletonList(b.b(Uri.parse(str)));
        List list = Collections.EMPTY_LIST;
        return new i("", list, listSingletonList, list, list, list, list, null, null, false, Collections.EMPTY_MAP, list);
    }

    private static List f(List list, List list2, List list3, List list4, List list5) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            Uri uri = ((b) list.get(i10)).f15791a;
            if (!arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
        b(list2, arrayList);
        b(list3, arrayList);
        b(list4, arrayList);
        b(list5, arrayList);
        return arrayList;
    }

    @Override // W1.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public i a(List list) {
        String str = this.f15797a;
        List list2 = this.f15798b;
        List listD = d(this.f15778e, 0, list);
        List list3 = Collections.EMPTY_LIST;
        return new i(str, list2, listD, list3, d(this.f15780g, 1, list), d(this.f15781h, 2, list), list3, this.f15783j, this.f15784k, this.f15799c, this.f15785l, this.f15786m);
    }
}
