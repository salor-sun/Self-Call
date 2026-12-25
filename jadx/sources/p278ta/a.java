package p278ta;

import Ma.D;
import Ma.r;
import Na.AbstractC1199u;
import Sa.m;
import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function2;
import p026bb.AbstractC1954l;
import p026bb.n;
import p336xc.AbstractC3145i;
import p336xc.C3134c0;
import p336xc.N;
import p336xc.O;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Uri f43260a;

    /* JADX INFO: renamed from: ta.a$a, reason: collision with other inner class name */
    static final class C0584a extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f43261u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f43262v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ ContentResolver f43263w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ String f43264x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0584a(ContentResolver contentResolver, String str, Qa.e eVar) {
            super(2, eVar);
            this.f43263w = contentResolver;
            this.f43264x = str;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            C0584a c0584a = new C0584a(this.f43263w, this.f43264x, eVar);
            c0584a.f43262v = obj;
            return c0584a;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws IOException {
            Ra.b.e();
            if (this.f43261u != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            N n10 = (N) this.f43262v;
            Cursor cursorQuery = this.f43263w.query(a.a(), new String[]{"_id", "media_type"}, "bucket_id = ?", new String[]{this.f43264x}, null);
            if (cursorQuery != null) {
                try {
                    O.f(n10);
                    int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("_id");
                    int columnIndexOrThrow2 = cursorQuery.getColumnIndexOrThrow("media_type");
                    Iterable iterableA = p264sa.a.a(cursorQuery);
                    ArrayList arrayList = new ArrayList(AbstractC1199u.w(iterableA, 10));
                    Iterator it = iterableA.iterator();
                    while (it.hasNext()) {
                        arrayList.add(p278ta.c.a((Cursor) it.next(), columnIndexOrThrow, columnIndexOrThrow2));
                    }
                    List listU0 = AbstractC1199u.U0(arrayList);
                    Xa.c.a(cursorQuery, null);
                    if (listU0 != null) {
                        return listU0;
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        Xa.c.a(cursorQuery, th);
                        throw th2;
                    }
                }
            }
            return AbstractC1199u.l();
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((C0584a) m(n10, eVar)).t(D.f10906a);
        }
    }

    /* synthetic */ class b extends AbstractC1954l implements Function2 {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final b f43265z = new b();

        b() {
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

    /* synthetic */ class c extends AbstractC1954l implements Function2 {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final c f43266z = new c();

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

    static final class d extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f43267t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f43268u;

        d(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f43267t = obj;
            this.f43268u |= Integer.MIN_VALUE;
            Object objE = a.e(null, null, this);
            if (objE == Ra.b.e()) {
                return objE;
            }
            String str = (String) objE;
            if (str != null) {
                return Aa.b.a(str);
            }
            return null;
        }
    }

    static final class e implements Function2 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final e f43269q = new e();

        e() {
        }

        public final String a(Cursor cursor, int i10) {
            n.g(cursor, "$this$queryOne");
            String string = cursor.getString(i10);
            n.f(string, "getString(...)");
            return Aa.b.b(string);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            return Aa.b.a(a((Cursor) obj, ((Number) obj2).intValue()));
        }
    }

    /* synthetic */ class f extends AbstractC1954l implements Function2 {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final f f43270z = new f();

        f() {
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

    static {
        Uri contentUri = MediaStore.Files.getContentUri("external");
        n.f(contentUri, "getContentUri(...)");
        f43260a = contentUri;
    }

    public static final Uri a() {
        return f43260a;
    }

    public static final Object b(ContentResolver contentResolver, String str, Qa.e eVar) {
        return AbstractC3145i.f(C3134c0.b(), new C0584a(contentResolver, str, null), eVar);
    }

    public static final Object c(ContentResolver contentResolver, String str, Qa.e eVar) {
        return p278ta.d.b(contentResolver, f43260a, "_data", b.f43265z, "bucket_id = ?", new String[]{str}, null, eVar, 32, null);
    }

    public static final Object d(ContentResolver contentResolver, String str, Qa.e eVar) {
        return p278ta.d.b(contentResolver, f43260a, "bucket_id", c.f43266z, "relative_path = ?", new String[]{str}, null, eVar, 32, null);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object e(ContentResolver contentResolver, String str, Qa.e eVar) {
        d dVar;
        if (eVar instanceof d) {
            dVar = (d) eVar;
            int i10 = dVar.f43268u;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f43268u = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(eVar);
            }
        } else {
            dVar = new d(eVar);
        }
        d dVar2 = dVar;
        Object objB = dVar2.f43267t;
        Object objE = Ra.b.e();
        int i11 = dVar2.f43268u;
        if (i11 == 0) {
            r.b(objB);
            dVar2.f43268u = 1;
            objB = p278ta.d.b(contentResolver, f43260a, "relative_path", e.f43269q, "bucket_id = ?", new String[]{str}, null, dVar2, 32, null);
            if (objB == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objB);
        }
        Aa.b bVar = (Aa.b) objB;
        if (bVar != null) {
            return bVar.g();
        }
        return null;
    }

    public static final Object f(ContentResolver contentResolver, String str, Qa.e eVar) {
        return p278ta.d.b(contentResolver, f43260a, "bucket_display_name", f.f43270z, "bucket_id = ?", new String[]{str}, null, eVar, 32, null);
    }
}
