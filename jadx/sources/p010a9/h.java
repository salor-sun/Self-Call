package p010a9;

import android.content.ContentProviderOperation;
import android.content.ContentValues;
import android.database.Cursor;
import android.provider.ContactsContract;
import java.util.Map;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f20010g = "vnd.android.cursor.item/postal-address_v2";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f20011h = "formattedAddress";

    @Override // p010a9.a
    public void a(Cursor cursor) {
        n.g(cursor, "cursor");
        super.a(cursor);
        w(cursor, "formattedAddress", "data1");
        w(cursor, "street", "data4");
        w(cursor, "poBox", "data5");
        w(cursor, "neighborhood", "data6");
        w(cursor, "city", "data7");
        w(cursor, "region", "data8");
        w(cursor, "state", "data8");
        w(cursor, "postalCode", "data9");
        w(cursor, "country", "data10");
    }

    @Override // p010a9.a
    public void b(Map map) {
        n.g(map, "readableMap");
        super.b(map);
        t(map, "region", "state");
    }

    @Override // Z8.b
    public String c() {
        return this.f20010g;
    }

    @Override // p010a9.a
    public ContentValues d() {
        ContentValues contentValuesD = super.d();
        contentValuesD.put("data4", o("street"));
        contentValuesD.put("data7", o("city"));
        contentValuesD.put("data8", o("region"));
        contentValuesD.put("data10", o("country"));
        contentValuesD.put("data9", o("postalCode"));
        return contentValuesD;
    }

    @Override // p010a9.a
    public String f() {
        return this.f20011h;
    }

    @Override // p010a9.a
    public ContentProviderOperation j(String str) {
        ContentProviderOperation.Builder builderNewInsert = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
        n.f(builderNewInsert, "newInsert(...)");
        if (str == null) {
            builderNewInsert.withValueBackReference("raw_contact_id", 0);
        } else {
            builderNewInsert.withValue("raw_contact_id", str);
        }
        ContentProviderOperation contentProviderOperationBuild = builderNewInsert.withValue("mimetype", c()).withValue("data2", p()).withValue("data4", o("street")).withValue("data7", o("city")).withValue("data8", o("region")).withValue("data9", o("postalCode")).withValue("data10", o("country")).build();
        n.f(contentProviderOperationBuild, "build(...)");
        return contentProviderOperationBuild;
    }

    @Override // p010a9.a
    protected String m(Cursor cursor) {
        n.g(cursor, "cursor");
        String strM = super.m(cursor);
        if (strM != null) {
            return strM;
        }
        int i10 = cursor.getInt(cursor.getColumnIndexOrThrow("data2"));
        if (i10 == 1) {
            return "home";
        }
        if (i10 != 2) {
            return i10 != 3 ? "unknown" : "other";
        }
        return "work";
    }

    @Override // p010a9.a
    public int s(String str) {
        if (str == null) {
            return 3;
        }
        int iHashCode = str.hashCode();
        if (iHashCode == 3208415) {
            return str.equals("home") ? 1 : 3;
        }
        if (iHashCode == 3655441) {
            return !str.equals("work") ? 3 : 2;
        }
        if (iHashCode != 106069776) {
            return 3;
        }
        str.equals("other");
        return 3;
    }
}
