package Z8;

import Na.AbstractC1199u;
import Na.X;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set f19656a = X.g("phoneNumbers", "emails", "addresses", "note", "birthday", "dates", "instantMessageAddresses", "urlAddresses", "extraNames", "relationships", "phoneticFirstName", "phoneticLastName", "phoneticMiddleName", "namePrefix", "nameSuffix", "name", "firstName", "middleName", "lastName", "nickname", "id", "jobTitle", "company", "department", "image", "imageAvailable", "note", "isFavorite");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List f19657b = AbstractC1199u.o("raw_contact_id", "contact_id", "lookup", "mimetype", "display_name", "photo_uri", "photo_thumb_uri", "data1", "data2", "data5", "data3", "data4", "data6", "data7", "data8", "data9", "data1", "data4", "data5", "starred");

    public static final Object c(Map map, String str) {
        p026bb.n.g(map, "<this>");
        p026bb.n.g(str, "key");
        Object obj = map.get(str);
        if (obj == null) {
            return null;
        }
        return obj;
    }

    public static final Bundle d(f fVar, Set set) {
        Collection collectionL;
        List listA;
        p026bb.n.g(set, "keys");
        if (fVar == null || (listA = fVar.a()) == null) {
            collectionL = AbstractC1199u.l();
        } else {
            collectionL = new ArrayList(AbstractC1199u.w(listA, 10));
            Iterator it = listA.iterator();
            while (it.hasNext()) {
                collectionL.add(((c) it.next()).L(set));
            }
        }
        boolean zB = fVar != null ? fVar.b() : false;
        boolean zC = fVar != null ? fVar.c() : false;
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("data", new ArrayList<>(collectionL));
        bundle.putBoolean("hasNextPage", zB);
        bundle.putBoolean("hasPreviousPage", zC);
        return bundle;
    }
}
