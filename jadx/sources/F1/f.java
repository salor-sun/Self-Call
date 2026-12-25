package F1;

import G1.AbstractC0879a;
import G1.Y;
import android.os.Bundle;
import android.text.Spannable;
import android.text.Spanned;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f5053a = Y.G0(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f5054b = Y.G0(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f5055c = Y.G0(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f5056d = Y.G0(3);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f5057e = Y.G0(4);

    public static ArrayList a(Spanned spanned) {
        ArrayList arrayList = new ArrayList();
        for (i iVar : (i[]) spanned.getSpans(0, spanned.length(), i.class)) {
            arrayList.add(b(spanned, iVar, 1, iVar.b()));
        }
        for (k kVar : (k[]) spanned.getSpans(0, spanned.length(), k.class)) {
            arrayList.add(b(spanned, kVar, 2, kVar.b()));
        }
        for (g gVar : (g[]) spanned.getSpans(0, spanned.length(), g.class)) {
            arrayList.add(b(spanned, gVar, 3, null));
        }
        for (l lVar : (l[]) spanned.getSpans(0, spanned.length(), l.class)) {
            arrayList.add(b(spanned, lVar, 4, lVar.b()));
        }
        return arrayList;
    }

    private static Bundle b(Spanned spanned, Object obj, int i10, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putInt(f5053a, spanned.getSpanStart(obj));
        bundle2.putInt(f5054b, spanned.getSpanEnd(obj));
        bundle2.putInt(f5055c, spanned.getSpanFlags(obj));
        bundle2.putInt(f5056d, i10);
        if (bundle != null) {
            bundle2.putBundle(f5057e, bundle);
        }
        return bundle2;
    }

    public static void c(Bundle bundle, Spannable spannable) {
        int i10 = bundle.getInt(f5053a);
        int i11 = bundle.getInt(f5054b);
        int i12 = bundle.getInt(f5055c);
        int i13 = bundle.getInt(f5056d, -1);
        Bundle bundle2 = bundle.getBundle(f5057e);
        if (i13 == 1) {
            spannable.setSpan(i.a((Bundle) AbstractC0879a.e(bundle2)), i10, i11, i12);
            return;
        }
        if (i13 == 2) {
            spannable.setSpan(k.a((Bundle) AbstractC0879a.e(bundle2)), i10, i11, i12);
        } else if (i13 == 3) {
            spannable.setSpan(new g(), i10, i11, i12);
        } else {
            if (i13 != 4) {
                return;
            }
            spannable.setSpan(l.a((Bundle) AbstractC0879a.e(bundle2)), i10, i11, i12);
        }
    }
}
