package p010a9;

import android.content.ContentProviderOperation;
import android.database.Cursor;
import android.provider.ContactsContract;
import java.util.Arrays;
import java.util.Locale;
import p026bb.I;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public class c extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f20000g = "vnd.android.cursor.item/contact_event";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f20001h = "date";

    private final String x() {
        String strE = e();
        if (strE != null) {
            return strE;
        }
        Integer numValueOf = Integer.valueOf((int) n().getDouble("year", -1.0d));
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        Integer numValueOf2 = Integer.valueOf((int) n().getDouble("month", -1.0d));
        if (numValueOf2.intValue() < 0) {
            numValueOf2 = null;
        }
        Integer numValueOf3 = numValueOf2 != null ? Integer.valueOf(numValueOf2.intValue() + 1) : null;
        Integer numValueOf4 = Integer.valueOf((int) n().getDouble("day", -1.0d));
        if (numValueOf4.intValue() <= 0) {
            numValueOf4 = null;
        }
        if (numValueOf != null && numValueOf3 != null && numValueOf4 != null) {
            I i10 = I.f27321a;
            String str = String.format(Locale.US, "%04d-%02d-%02d", Arrays.copyOf(new Object[]{numValueOf, numValueOf3, numValueOf4}, 3));
            n.f(str, "format(...)");
            return str;
        }
        if (numValueOf3 == null || numValueOf4 == null) {
            return null;
        }
        I i11 = I.f27321a;
        String str2 = String.format(Locale.US, "--%02d-%02d", Arrays.copyOf(new Object[]{numValueOf3, numValueOf4}, 2));
        n.f(str2, "format(...)");
        return str2;
    }

    @Override // Z8.b
    public String c() {
        return this.f20000g;
    }

    @Override // p010a9.a
    public String f() {
        return this.f20001h;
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
        ContentProviderOperation contentProviderOperationBuild = builderNewInsert.withValue("mimetype", c()).withValue("data2", Integer.valueOf(s(k()))).withValue("data1", x()).withValue("data3", k()).build();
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
            return "anniversary";
        }
        if (i10 != 2) {
            return i10 != 3 ? "unknown" : "birthday";
        }
        return "other";
    }

    @Override // p010a9.a
    public int s(String str) {
        if (str == null) {
            return 0;
        }
        int iHashCode = str.hashCode();
        if (iHashCode == -940675184) {
            return str.equals("anniversary") ? 1 : 0;
        }
        if (iHashCode != 106069776) {
            return (iHashCode == 1069376125 && str.equals("birthday")) ? 3 : 0;
        }
        return !str.equals("other") ? 0 : 2;
    }
}
