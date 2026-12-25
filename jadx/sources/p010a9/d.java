package p010a9;

import android.database.Cursor;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f20002g = "vnd.android.cursor.item/email_v2";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f20003h = "email";

    @Override // Z8.b
    public String c() {
        return this.f20002g;
    }

    @Override // p010a9.a
    public String f() {
        return this.f20003h;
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
        if (i10 == 2) {
            return "work";
        }
        if (i10 != 3) {
            return i10 != 4 ? "unknown" : "mobile";
        }
        return "other";
    }

    @Override // p010a9.a
    public int s(String str) {
        if (str == null) {
            return 0;
        }
        switch (str.hashCode()) {
            case -1068855134:
                return !str.equals("mobile") ? 0 : 2;
            case 3208415:
                return str.equals("home") ? 1 : 0;
            case 3655441:
                return !str.equals("work") ? 0 : 3;
            case 106069776:
                return !str.equals("other") ? 0 : 7;
            default:
                return 0;
        }
    }
}
