package p208oa;

import Na.AbstractC1199u;
import expo.modules.medialibrary.AssetsOptions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p026bb.n;
import p166la.r;
import p166la.u;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h {
    public static final String a(List list) {
        n.g(list, "orderDescriptor");
        ArrayList arrayList = new ArrayList(20);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            List listJ0 = q.J0((String) it.next(), new String[]{" "}, false, 0, 6, null);
            if (listJ0.size() != 2) {
                throw new IllegalArgumentException("Array sortBy in assetsOptions has invalid layout.");
            }
            arrayList.add(e((String) listJ0.get(0)) + " " + ((String) listJ0.get(1)));
        }
        return AbstractC1199u.t0(arrayList, ",", null, null, 0, null, null, 62, null);
    }

    private static final String b(AssetsOptions assetsOptions) {
        StringBuilder sb2 = new StringBuilder();
        if (assetsOptions.getAlbum() != null) {
            sb2.append("bucket_id = " + assetsOptions.getAlbum());
            sb2.append(" AND ");
        }
        List<String> mediaType = assetsOptions.getMediaType();
        if (mediaType.isEmpty() || mediaType.contains(r.ALL.f())) {
            sb2.append("media_type != 0");
        } else {
            ArrayList arrayList = new ArrayList(AbstractC1199u.w(mediaType, 10));
            Iterator<T> it = mediaType.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(d((String) it.next())));
            }
            sb2.append("media_type IN (" + AbstractC1199u.t0(arrayList, ",", null, null, 0, null, null, 62, null) + ")");
        }
        Double createdAfter = assetsOptions.getCreatedAfter();
        if (createdAfter != null) {
            sb2.append(" AND datetaken > " + ((long) createdAfter.doubleValue()));
        }
        Double createdBefore = assetsOptions.getCreatedBefore();
        if (createdBefore != null) {
            sb2.append(" AND datetaken < " + ((long) createdBefore.doubleValue()));
        }
        String string = sb2.toString();
        n.f(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003a  */
    public static final g c(AssetsOptions assetsOptions) {
        Object objB;
        int iIntValue;
        n.g(assetsOptions, "input");
        double first = assetsOptions.getFirst();
        String after = assetsOptions.getAfter();
        if (after != null) {
            try {
                Ma.q.a aVar = Ma.q.f10928r;
                objB = Ma.q.b(Integer.valueOf(Integer.parseInt(after)));
            } catch (Throwable th) {
                Ma.q.a aVar2 = Ma.q.f10928r;
                objB = Ma.q.b(Ma.r.a(th));
            }
            if (Ma.q.f(objB)) {
                objB = null;
            }
            Integer num = (Integer) objB;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
        } else {
            iIntValue = 0;
        }
        return new g(b(assetsOptions), !assetsOptions.getSortBy().isEmpty() ? a(assetsOptions.getSortBy()) : "bucket_display_name", first, iIntValue);
    }

    private static final int d(String str) {
        r rVarA = r.f38889s.a(str);
        Integer numG = rVarA != null ? rVarA.g() : null;
        if (numG != null) {
            return numG.intValue();
        }
        throw new IllegalArgumentException("MediaType " + str + " is not supported!");
    }

    public static final String e(String str) {
        n.g(str, "key");
        u uVarA = u.f38902s.a(str);
        String strG = uVarA != null ? uVarA.g() : null;
        if (strG != null) {
            return strG;
        }
        throw new IllegalArgumentException("SortBy key " + str + " is not supported!");
    }
}
