package p010a9;

import android.database.Cursor;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.Map;
import p026bb.n;
import p308vc.o;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f20008g = "vnd.android.cursor.item/phone_v2";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f20009h = "number";

    @Override // p010a9.a
    public void b(Map map) {
        n.g(map, "readableMap");
        super.b(map);
        String strE = e();
        n.d(strE);
        n().putString("digits", new o("[^\\d.]").e(strE, ""));
    }

    @Override // Z8.b
    public String c() {
        return this.f20008g;
    }

    @Override // p010a9.a
    public String f() {
        return this.f20009h;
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
                return "home";
            case 2:
                return "mobile";
            case 3:
                return "work";
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                return "faxWork";
            case 5:
                return "faxHome";
            case 6:
                return "pager";
            case 7:
                return "other";
            case 8:
                return "callback";
            case 9:
                return "car";
            case 10:
                return "companyMain";
            case 11:
                return "isdn";
            case 12:
                return "main";
            case 13:
                return "otherFax";
            case 14:
                return "radio";
            case 15:
                return "telex";
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                return "ttyTdd";
            case 17:
                return "workMobile";
            case 18:
                return "workPager";
            case 19:
                return "assistant";
            case 20:
                return "mms";
            default:
                return "unknown";
        }
    }

    @Override // p010a9.a
    public int s(String str) {
        if (str == null) {
            return 0;
        }
        switch (str.hashCode()) {
            case -1171162643:
                return !str.equals("otherFax") ? 0 : 13;
            case -1073799780:
                return !str.equals("faxHome") ? 0 : 5;
            case -1073745133:
                return !str.equals("workMobile") ? 0 : 17;
            case -1073352754:
                return !str.equals("faxWork") ? 0 : 4;
            case -1068855134:
                return !str.equals("mobile") ? 0 : 2;
            case -863168709:
                return !str.equals("ttyTdd") ? 0 : 16;
            case -508612650:
                return !str.equals("companyMain") ? 0 : 10;
            case -172220347:
                return !str.equals("callback") ? 0 : 8;
            case 98260:
                return !str.equals("car") ? 0 : 9;
            case 108243:
                return !str.equals("mms") ? 0 : 20;
            case 3208415:
                return !str.equals("home") ? 0 : 1;
            case 3241780:
                return !str.equals("isdn") ? 0 : 11;
            case 3343801:
                return !str.equals("main") ? 0 : 12;
            case 3655441:
                return !str.equals("work") ? 0 : 3;
            case 106069776:
                return !str.equals("other") ? 0 : 7;
            case 106426307:
                return !str.equals("pager") ? 0 : 6;
            case 108270587:
                return !str.equals("radio") ? 0 : 14;
            case 110244366:
                return !str.equals("telex") ? 0 : 15;
            case 1076099890:
                return !str.equals("workPager") ? 0 : 18;
            case 1429828318:
                return !str.equals("assistant") ? 0 : 19;
            default:
                return 0;
        }
    }
}
