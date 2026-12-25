package p180ma;

import Ma.D;
import Ma.r;
import Na.AbstractC1199u;
import Qa.e;
import Ra.b;
import Sa.m;
import Xa.c;
import android.content.Context;
import android.database.Cursor;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.functions.Function2;
import p026bb.n;
import p166la.j;
import p166la.w;
import p336xc.AbstractC3145i;
import p336xc.AbstractC3179z0;
import p336xc.C3134c0;
import p336xc.N;

/* JADX INFO: loaded from: classes2.dex */
public abstract class k {

    static final class a extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f39513u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f39514v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Context f39515w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, e eVar) {
            super(2, eVar);
            this.f39515w = context;
        }

        @Override // Sa.a
        public final e m(Object obj, e eVar) {
            a aVar = new a(this.f39515w, eVar);
            aVar.f39514v = obj;
            return aVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws IOException, w {
            b.e();
            if (this.f39513u != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            N n10 = (N) this.f39514v;
            String[] strArr = {"bucket_id", "bucket_display_name"};
            HashMap map = new HashMap();
            try {
                Cursor cursorQuery = this.f39515w.getContentResolver().query(j.c(), strArr, "media_type != 0", null, "bucket_display_name");
                try {
                    AbstractC3179z0.i(n10.getCoroutineContext());
                    if (cursorQuery == null) {
                        throw new p166la.b("Could not get albums. Query returns null");
                    }
                    int columnIndex = cursorQuery.getColumnIndex("bucket_id");
                    int columnIndex2 = cursorQuery.getColumnIndex("bucket_display_name");
                    while (cursorQuery.moveToNext()) {
                        AbstractC3179z0.i(n10.getCoroutineContext());
                        String string = cursorQuery.getString(columnIndex);
                        if (cursorQuery.getType(columnIndex2) != 0) {
                            c cVar = (c) map.get(string);
                            if (cVar == null) {
                                n.d(string);
                                String string2 = cursorQuery.getString(columnIndex2);
                                n.f(string2, "getString(...)");
                                c cVar2 = new c(string, string2, 0, 4, null);
                                map.put(string, cVar2);
                                cVar = cVar2;
                            }
                            cVar.b(cVar.a() + 1);
                        }
                    }
                    Collection collectionValues = map.values();
                    n.f(collectionValues, "<get-values>(...)");
                    Collection collection = collectionValues;
                    ArrayList arrayList = new ArrayList(AbstractC1199u.w(collection, 10));
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((c) it.next()).c());
                    }
                    c.a(cursorQuery, null);
                    return arrayList;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        c.a(cursorQuery, th);
                        throw th2;
                    }
                }
            } catch (SecurityException e10) {
                throw new w("Could not get albums: need READ_EXTERNAL_STORAGE permission " + e10.getMessage(), e10);
            } catch (RuntimeException e11) {
                throw new w("Could not get albums " + e11.getMessage(), e11);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, e eVar) {
            return ((a) m(n10, eVar)).t(D.f10906a);
        }
    }

    public static final Object a(Context context, e eVar) {
        return AbstractC3145i.f(C3134c0.b(), new a(context, null), eVar);
    }
}
