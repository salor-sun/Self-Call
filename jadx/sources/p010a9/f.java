package p010a9;

import android.content.ContentValues;
import android.database.Cursor;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f20006g = "vnd.android.cursor.item/im";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f20007h = "username";

    private final String x(int i10) {
        switch (i10) {
            case -1:
                return "custom";
            case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                return "aim";
            case 1:
                return "msn";
            case 2:
                return "yahoo";
            case 3:
                return "skype";
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                return "qq";
            case 5:
                return "googleTalk";
            case 6:
                return "icq";
            case 7:
                return "jabber";
            case 8:
                return "netmeeting";
            default:
                return "unknown";
        }
    }

    @Override // p010a9.a
    public void a(Cursor cursor) {
        n.g(cursor, "cursor");
        super.a(cursor);
        n().putString("service", x(cursor.getInt(cursor.getColumnIndexOrThrow("data5"))));
    }

    @Override // Z8.b
    public String c() {
        return this.f20006g;
    }

    @Override // p010a9.a
    public ContentValues d() {
        ContentValues contentValuesD = super.d();
        contentValuesD.put("data5", o("service"));
        return contentValuesD;
    }

    @Override // p010a9.a
    public String f() {
        return this.f20007h;
    }
}
