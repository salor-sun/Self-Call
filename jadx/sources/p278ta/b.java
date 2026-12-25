package p278ta;

import Ma.D;
import Ma.r;
import Sa.m;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import kotlin.jvm.functions.Function2;
import p026bb.AbstractC1954l;
import p026bb.n;
import p166la.j;
import p336xc.AbstractC3145i;
import p336xc.C3134c0;
import p336xc.N;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    static final class a extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f43271u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ String f43272v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ ContentResolver f43273w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ String f43274x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ String f43275y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, ContentResolver contentResolver, String str2, String str3, Qa.e eVar) {
            super(2, eVar);
            this.f43272v = str;
            this.f43273w = contentResolver;
            this.f43274x = str2;
            this.f43275y = str3;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return new a(this.f43272v, this.f43273w, this.f43274x, this.f43275y, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) throws p250ra.d {
            Ra.b.e();
            if (this.f43271u != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            ContentValues contentValues = new ContentValues();
            String str = this.f43274x;
            String str2 = this.f43272v;
            String str3 = this.f43275y;
            contentValues.put("_display_name", str);
            contentValues.put("mime_type", str2);
            contentValues.put("relative_path", str3);
            contentValues.put("is_pending", Sa.b.c(1));
            Uri uriInsert = this.f43273w.insert(Aa.a.j(this.f43272v), contentValues);
            if (uriInsert != null) {
                return uriInsert;
            }
            throw new p250ra.d("Failed to create asset: contentResolver.insert() returned null.", null, 2, null);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((a) m(n10, eVar)).t(D.f10906a);
        }
    }

    /* JADX INFO: renamed from: ta.b$b, reason: collision with other inner class name */
    /* synthetic */ class C0585b extends AbstractC1954l implements Function2 {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final C0585b f43276z = new C0585b();

        C0585b() {
            super(2, Cursor.class, "getInt", "getInt(I)I", 0);
        }

        public final Integer J(Cursor cursor, int i10) {
            n.g(cursor, "p0");
            return Integer.valueOf(cursor.getInt(i10));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            return J((Cursor) obj, ((Number) obj2).intValue());
        }
    }

    /* synthetic */ class c extends AbstractC1954l implements Function2 {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final c f43277z = new c();

        c() {
            super(2, Cursor.class, "getString", "getString(I)Ljava/lang/String;", 0);
        }

        public final String J(Cursor cursor, int i10) {
            n.g(cursor, "p0");
            return cursor.getString(i10);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            return J((Cursor) obj, ((Number) obj2).intValue());
        }
    }

    /* synthetic */ class d extends AbstractC1954l implements Function2 {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final d f43278z = new d();

        d() {
            super(2, Cursor.class, "getLong", "getLong(I)J", 0);
        }

        public final Long J(Cursor cursor, int i10) {
            n.g(cursor, "p0");
            return Long.valueOf(cursor.getLong(i10));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            return J((Cursor) obj, ((Number) obj2).intValue());
        }
    }

    /* synthetic */ class e extends AbstractC1954l implements Function2 {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final e f43279z = new e();

        e() {
            super(2, Cursor.class, "getInt", "getInt(I)I", 0);
        }

        public final Integer J(Cursor cursor, int i10) {
            n.g(cursor, "p0");
            return Integer.valueOf(cursor.getInt(i10));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            return J((Cursor) obj, ((Number) obj2).intValue());
        }
    }

    /* synthetic */ class f extends AbstractC1954l implements Function2 {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final f f43280z = new f();

        f() {
            super(2, Cursor.class, "getLong", "getLong(I)J", 0);
        }

        public final Long J(Cursor cursor, int i10) {
            n.g(cursor, "p0");
            return Long.valueOf(cursor.getLong(i10));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            return J((Cursor) obj, ((Number) obj2).intValue());
        }
    }

    /* synthetic */ class g extends AbstractC1954l implements Function2 {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final g f43281z = new g();

        g() {
            super(2, Cursor.class, "getString", "getString(I)Ljava/lang/String;", 0);
        }

        public final String J(Cursor cursor, int i10) {
            n.g(cursor, "p0");
            return cursor.getString(i10);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            return J((Cursor) obj, ((Number) obj2).intValue());
        }
    }

    /* synthetic */ class h extends AbstractC1954l implements Function2 {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final h f43282z = new h();

        h() {
            super(2, Cursor.class, "getInt", "getInt(I)I", 0);
        }

        public final Integer J(Cursor cursor, int i10) {
            n.g(cursor, "p0");
            return Integer.valueOf(cursor.getInt(i10));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            return J((Cursor) obj, ((Number) obj2).intValue());
        }
    }

    /* synthetic */ class i extends AbstractC1954l implements Function2 {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final i f43283z = new i();

        i() {
            super(2, Cursor.class, "getLong", "getLong(I)J", 0);
        }

        public final Long J(Cursor cursor, int i10) {
            n.g(cursor, "p0");
            return Long.valueOf(cursor.getLong(i10));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            return J((Cursor) obj, ((Number) obj2).intValue());
        }
    }

    public static final void a(ContentResolver contentResolver, String str) {
        n.g(contentResolver, "<this>");
        n.g(str, "assetPath");
        contentResolver.delete(j.c(), "_data=?", new String[]{str});
    }

    public static final Object b(ContentResolver contentResolver, String str, String str2, String str3, Qa.e eVar) {
        return AbstractC3145i.f(C3134c0.b(), new a(str2, contentResolver, str, str3, null), eVar);
    }

    public static final void c(ContentResolver contentResolver, Uri uri) {
        n.g(contentResolver, "<this>");
        n.g(uri, "uri");
        ContentValues contentValues = new ContentValues();
        contentValues.put("is_pending", (Integer) 0);
        l(contentResolver, uri, contentValues);
    }

    public static final Object d(ContentResolver contentResolver, Uri uri, Qa.e eVar) {
        return p278ta.d.b(contentResolver, uri, "bucket_id", C0585b.f43276z, null, null, null, eVar, 56, null);
    }

    public static final Object e(ContentResolver contentResolver, Uri uri, Qa.e eVar) {
        return p278ta.d.b(contentResolver, uri, "_display_name", c.f43277z, null, null, null, eVar, 56, null);
    }

    public static final Object f(ContentResolver contentResolver, Uri uri, Qa.e eVar) {
        return p278ta.d.b(contentResolver, uri, "duration", d.f43278z, null, null, null, eVar, 56, null);
    }

    public static final Object g(ContentResolver contentResolver, Uri uri, Qa.e eVar) {
        return p278ta.d.b(contentResolver, uri, Snapshot.HEIGHT, e.f43279z, null, null, null, eVar, 56, null);
    }

    public static final Object h(ContentResolver contentResolver, Uri uri, Qa.e eVar) {
        return p278ta.d.b(contentResolver, uri, "date_modified", f.f43280z, null, null, null, eVar, 56, null);
    }

    public static final Object i(ContentResolver contentResolver, Uri uri, Qa.e eVar) {
        return p278ta.d.b(contentResolver, uri, "_data", g.f43281z, null, null, null, eVar, 56, null);
    }

    public static final Object j(ContentResolver contentResolver, Uri uri, Qa.e eVar) {
        return p278ta.d.b(contentResolver, uri, Snapshot.WIDTH, h.f43282z, null, null, null, eVar, 56, null);
    }

    public static final Object k(ContentResolver contentResolver, Uri uri, Qa.e eVar) {
        return p278ta.d.b(contentResolver, uri, "datetaken", i.f43283z, null, null, null, eVar, 56, null);
    }

    public static final int l(ContentResolver contentResolver, Uri uri, ContentValues contentValues) {
        n.g(contentResolver, "<this>");
        n.g(uri, "uri");
        n.g(contentValues, "values");
        return Build.VERSION.SDK_INT >= 30 ? contentResolver.update(uri, contentValues, null) : contentResolver.update(uri, contentValues, null, null);
    }

    public static final void m(ContentResolver contentResolver, Uri uri, String str) {
        n.g(contentResolver, "$this$updateRelativePath");
        n.g(uri, "contentUri");
        n.g(str, "newRelativePath");
        ContentValues contentValues = new ContentValues();
        contentValues.put("relative_path", str);
        contentResolver.update(uri, contentValues, null, null);
    }
}
