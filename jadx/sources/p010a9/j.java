package p010a9;

import android.database.Cursor;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f20014g = "vnd.android.cursor.item/website";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f20015h = "url";

    @Override // Z8.b
    public String c() {
        return this.f20014g;
    }

    @Override // p010a9.a
    public String f() {
        return this.f20015h;
    }

    @Override // p010a9.a
    protected String m(Cursor cursor) {
        n.g(cursor, "cursor");
        String strM = super.m(cursor);
        if (strM != null) {
            return strM;
        }
        switch (cursor.getInt(cursor.getColumnIndexOrThrow("data2"))) {
            case 1:
                return "homepage";
            case 2:
                return "blog";
            case 3:
                return "profile";
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                return "home";
            case 5:
                return "work";
            case 6:
                return "ftp";
            case 7:
                return "other";
            default:
                return "unknown";
        }
    }
}
