package p010a9;

import android.database.Cursor;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f20012g = "vnd.android.cursor.item/relation";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f20013h = "name";

    @Override // Z8.b
    public String c() {
        return this.f20012g;
    }

    @Override // p010a9.a
    public String f() {
        return this.f20013h;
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
                return "assistant";
            case 2:
                return "bother";
            case 3:
                return "child";
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                return "domesticPartner";
            case 5:
                return "father";
            case 6:
                return "friend";
            case 7:
                return "manager";
            case 8:
                return "mother";
            case 9:
                return "parent";
            case 10:
                return "partner";
            case 11:
                return "referredBy";
            case 12:
                return "relative";
            case 13:
                return "sister";
            case 14:
                return "spouse";
            default:
                return "unknown";
        }
    }
}
