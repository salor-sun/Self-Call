package p180ma;

import Ma.D;
import Ma.r;
import Qa.e;
import Sa.m;
import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function2;
import p026bb.n;
import p166la.f;
import p166la.j;
import p166la.k;
import p166la.p;
import p166la.w;
import p336xc.AbstractC3145i;
import p336xc.AbstractC3179z0;
import p336xc.C3134c0;
import p336xc.N;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d {

    static final class a extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f39483t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f39484u;

        a(e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f39483t = obj;
            this.f39484u |= Integer.MIN_VALUE;
            return d.b(null, null, this);
        }
    }

    static final class b extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f39485u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Context f39486v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ String f39487w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ String[] f39488x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Context context, String str, String[] strArr, e eVar) {
            super(2, eVar);
            this.f39486v = context;
            this.f39487w = str;
            this.f39488x = strArr;
        }

        @Override // Sa.a
        public final e m(Object obj, e eVar) {
            return new b(this.f39486v, this.f39487w, this.f39488x, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) throws IOException {
            Ra.b.e();
            if (this.f39485u != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            Cursor cursorQuery = this.f39486v.getContentResolver().query(j.c(), new String[]{"_data"}, this.f39487w, this.f39488x, null);
            try {
                if (cursorQuery == null) {
                    throw new p166la.b("Could not get album. Query returns null.");
                }
                if (cursorQuery.getCount() == 0) {
                    Xa.c.a(cursorQuery, null);
                    return null;
                }
                cursorQuery.moveToNext();
                File file = new File(cursorQuery.getString(cursorQuery.getColumnIndex("_data")));
                if (!file.isFile() && !file.isDirectory()) {
                    throw new k();
                }
                String parent = file.getParent();
                n.d(parent);
                File file2 = new File(parent);
                Xa.c.a(cursorQuery, null);
                return file2;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Xa.c.a(cursorQuery, th);
                    throw th2;
                }
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, e eVar) {
            return ((b) m(n10, eVar)).t(D.f10906a);
        }
    }

    static final class c extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f39489u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f39490v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Context f39491w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ String f39492x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ String[] f39493y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Context context, String str, String[] strArr, e eVar) {
            super(2, eVar);
            this.f39491w = context;
            this.f39492x = str;
            this.f39493y = strArr;
        }

        @Override // Sa.a
        public final e m(Object obj, e eVar) {
            c cVar = new c(this.f39491w, this.f39492x, this.f39493y, eVar);
            cVar.f39490v = obj;
            return cVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws IOException, w {
            Ra.b.e();
            if (this.f39489u != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            N n10 = (N) this.f39490v;
            try {
                Cursor cursorQuery = this.f39491w.getContentResolver().query(j.c(), new String[]{"bucket_id", "bucket_display_name"}, this.f39492x, this.f39493y, "bucket_display_name");
                try {
                    AbstractC3179z0.i(n10.getCoroutineContext());
                    if (cursorQuery == null) {
                        throw new p166la.b("Could not get album. Query is incorrect.");
                    }
                    if (!cursorQuery.moveToNext()) {
                        Xa.c.a(cursorQuery, null);
                        return null;
                    }
                    int columnIndex = cursorQuery.getColumnIndex("bucket_id");
                    int columnIndex2 = cursorQuery.getColumnIndex("bucket_display_name");
                    Bundle bundle = new Bundle();
                    bundle.putString("id", cursorQuery.getString(columnIndex));
                    bundle.putString("title", cursorQuery.getString(columnIndex2));
                    bundle.putInt("assetCount", cursorQuery.getCount());
                    Xa.c.a(cursorQuery, null);
                    return bundle;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        Xa.c.a(cursorQuery, th);
                        throw th2;
                    }
                }
            } catch (IllegalArgumentException e10) {
                throw new w("Could not get album: " + e10.getMessage(), e10);
            } catch (SecurityException e11) {
                throw new w("Could not get albums: need READ_EXTERNAL_STORAGE permission " + e11.getMessage(), e11);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, e eVar) {
            return ((c) m(n10, eVar)).t(D.f10906a);
        }
    }

    public static final File a(String str, String str2) throws p166la.b, f {
        n.g(str, "mimeType");
        n.g(str2, "albumName");
        File fileD = p.f38880a.d(str, false);
        if (fileD == null) {
            throw new f("Could not guess asset type.");
        }
        File file = new File(fileD.getPath(), str2);
        if (!file.exists() && !file.mkdirs()) {
            file = null;
        }
        if (file != null) {
            return file;
        }
        throw new p166la.b("Could not create album directory.");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(Context context, String str, e eVar) throws p166la.b {
        a aVar;
        if (eVar instanceof a) {
            aVar = (a) eVar;
            int i10 = aVar.f39484u;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f39484u = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(eVar);
            }
        } else {
            aVar = new a(eVar);
        }
        Object objC = aVar.f39483t;
        Object objE = Ra.b.e();
        int i11 = aVar.f39484u;
        if (i11 == 0) {
            r.b(objC);
            aVar.f39484u = 1;
            objC = c(context, str, aVar);
            if (objC == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objC);
        }
        File file = (File) objC;
        if (file != null) {
            return file;
        }
        throw new p166la.b("Could not get album. Query returns null.");
    }

    public static final Object c(Context context, String str, e eVar) {
        return e(context, "bucket_id=?", new String[]{str}, eVar);
    }

    public static final List d(Context context, String... strArr) throws IOException {
        n.g(context, "context");
        n.g(strArr, "albumIds");
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = context.getContentResolver().query(j.c(), new String[]{"_id"}, "bucket_id IN (" + p.f38880a.l(strArr) + " )", strArr, null);
        if (cursorQuery == null) {
            Xa.c.a(cursorQuery, null);
            return arrayList;
        }
        while (cursorQuery.moveToNext()) {
            try {
                String string = cursorQuery.getString(cursorQuery.getColumnIndex("_id"));
                n.d(string);
                arrayList.add(string);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Xa.c.a(cursorQuery, th);
                    throw th2;
                }
            }
        }
        D d10 = D.f10906a;
        Xa.c.a(cursorQuery, null);
        return arrayList;
    }

    public static final Object e(Context context, String str, String[] strArr, e eVar) {
        return AbstractC3145i.f(C3134c0.b(), new b(context, str, strArr, null), eVar);
    }

    public static final Object f(Context context, String str, String[] strArr, e eVar) {
        return AbstractC3145i.f(C3134c0.b(), new c(context, str, strArr, null), eVar);
    }
}
