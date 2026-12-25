package p010a9;

import Na.AbstractC1199u;
import Z8.b;
import android.content.ContentProviderOperation;
import android.content.ContentValues;
import android.database.Cursor;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0290a f19994f = new C0290a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bundle f19995a = new Bundle();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f19996b = "data1";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f19997c = "label";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f19998d = "id";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f19999e = "type";

    /* JADX INFO: renamed from: a9.a$a, reason: collision with other inner class name */
    public static final class C0290a {
        public /* synthetic */ C0290a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List a(List list, Class cls) {
            n.g(cls, "clazz");
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(AbstractC1199u.w(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Map map = (Map) it.next();
                a aVar = (a) cls.getDeclaredConstructor(null).newInstance(null);
                aVar.b(map);
                arrayList.add(aVar);
            }
            return AbstractC1199u.W0(arrayList);
        }

        private C0290a() {
        }
    }

    private final String g() {
        return o(h());
    }

    private final int q() {
        return (this.f19995a.containsKey(r()) && this.f19995a.getBoolean(r())) ? 1 : 0;
    }

    private final String r() {
        return "isPrimary";
    }

    public static /* synthetic */ void u(a aVar, Map map, String str, String str2, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: mapValue");
        }
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        aVar.t(map, str, str2);
    }

    private final void v(Cursor cursor, String str, String str2) {
        int columnIndex = cursor.getColumnIndex(str2);
        if (columnIndex == -1) {
            return;
        }
        this.f19995a.putInt(str, cursor.getInt(columnIndex));
    }

    public void a(Cursor cursor) {
        n.g(cursor, "cursor");
        w(cursor, h(), "_id");
        this.f19995a.putString(l(), m(cursor));
        w(cursor, f(), "data1");
        w(cursor, "data3", "data3");
        w(cursor, this.f19999e, "data2");
        v(cursor, r(), "is_primary");
    }

    public void b(Map map) {
        n.g(map, "readableMap");
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            u(this, map, (String) it.next(), null, 4, null);
        }
    }

    public ContentValues d() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("mimetype", c());
        contentValues.put("data1", e());
        contentValues.put("data2", Integer.valueOf(s(k())));
        contentValues.put("data3", k());
        contentValues.put("_id", g());
        contentValues.put("is_primary", Integer.valueOf(q()));
        return contentValues;
    }

    public final String e() {
        return o(f());
    }

    public abstract String f();

    public String h() {
        return this.f19998d;
    }

    public final ContentProviderOperation i() {
        return j(null);
    }

    public ContentProviderOperation j(String str) {
        ContentProviderOperation.Builder builderNewInsert = ContentProviderOperation.newInsert(ContactsContract.Data.CONTENT_URI);
        n.f(builderNewInsert, "newInsert(...)");
        if (str == null) {
            builderNewInsert.withValueBackReference("raw_contact_id", 0);
        } else {
            builderNewInsert.withValue("raw_contact_id", str);
        }
        ContentProviderOperation contentProviderOperationBuild = builderNewInsert.withValue("mimetype", c()).withValue("data2", Integer.valueOf(s(k()))).withValue("data1", e()).withValue("_id", g()).build();
        n.f(contentProviderOperationBuild, "build(...)");
        return contentProviderOperationBuild;
    }

    public final String k() {
        return o(l());
    }

    public String l() {
        return this.f19997c;
    }

    protected String m(Cursor cursor) {
        n.g(cursor, "cursor");
        if (cursor.getInt(cursor.getColumnIndexOrThrow("data2")) != 0) {
            return null;
        }
        String string = cursor.getString(cursor.getColumnIndexOrThrow("data3"));
        return string == null ? "unknown" : string;
    }

    public final Bundle n() {
        return this.f19995a;
    }

    public final String o(String str) {
        if (this.f19995a.containsKey(str)) {
            return this.f19995a.getString(str);
        }
        return null;
    }

    public final String p() {
        return o(this.f19999e);
    }

    public int s(String str) {
        return 0;
    }

    protected final void t(Map map, String str, String str2) {
        n.g(map, "readableMap");
        if (map.containsKey(str)) {
            Object obj = map.get(str);
            if (obj instanceof Boolean) {
                Bundle bundle = this.f19995a;
                if (str2 != null) {
                    str = str2;
                }
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
                return;
            }
            if (obj instanceof String) {
                Bundle bundle2 = this.f19995a;
                if (str2 != null) {
                    str = str2;
                }
                bundle2.putString(str, (String) obj);
                return;
            }
            if (obj instanceof Double) {
                Bundle bundle3 = this.f19995a;
                if (str2 != null) {
                    str = str2;
                }
                bundle3.putDouble(str, ((Number) obj).doubleValue());
            }
        }
    }

    protected final void w(Cursor cursor, String str, String str2) {
        n.g(cursor, "cursor");
        int columnIndex = cursor.getColumnIndex(str2);
        if (columnIndex == -1) {
            return;
        }
        String string = cursor.getString(columnIndex);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        this.f19995a.putString(str, string);
    }
}
