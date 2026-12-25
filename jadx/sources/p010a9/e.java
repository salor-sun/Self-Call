package p010a9;

import android.database.Cursor;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f20004g = "vnd.android.cursor.item/nickname";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f20005h = "value";

    @Override // Z8.b
    public String c() {
        return this.f20004g;
    }

    @Override // p010a9.a
    public String f() {
        return this.f20005h;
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
            return "nickname";
        }
        if (i10 == 2) {
            return "otherName";
        }
        if (i10 == 3) {
            return "maidenName";
        }
        if (i10 != 4) {
            return i10 != 5 ? "unknown" : "initials";
        }
        return "shortName";
    }

    @Override // p010a9.a
    public int s(String str) {
        if (str == null) {
            return 0;
        }
        switch (str.hashCode()) {
            case -2028219097:
                return !str.equals("shortName") ? 0 : 4;
            case -1946065477:
                return !str.equals("otherName") ? 0 : 2;
            case 269062575:
                return !str.equals("initials") ? 0 : 5;
            case 688538947:
                return !str.equals("maidenName") ? 0 : 3;
            case 1544803905:
                return !str.equals("default") ? 0 : 1;
            default:
                return 0;
        }
    }
}
