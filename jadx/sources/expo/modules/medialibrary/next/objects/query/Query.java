package expo.modules.medialibrary.next.objects.query;

import Ma.D;
import Ma.r;
import Na.AbstractC1199u;
import Qa.e;
import Ra.b;
import Sa.m;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import com.swmansion.reanimated.BuildConfig;
import expo.modules.kotlin.sharedobjects.SharedObject;
import expo.modules.medialibrary.next.objects.album.Album;
import expo.modules.medialibrary.next.objects.asset.Asset;
import expo.modules.medialibrary.next.objects.query.Query;
import expo.modules.medialibrary.next.records.AssetField;
import expo.modules.medialibrary.next.records.SortDescriptor;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p026bb.n;
import p250ra.f;
import p336xc.AbstractC3145i;
import p336xc.C3134c0;
import p336xc.N;
import p336xc.O;
import p362za.c;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u000bJ\u001d\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u000bJ\u001d\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u000bJ\u001d\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\u000bJ\u0015\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0014¢\u0006\u0004\b\u001d\u0010\u0017J\u0015\u0010 \u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\fH\u0086@¢\u0006\u0004\b#\u0010$R\"\u0010)\u001a\u0010\u0012\f\u0012\n &*\u0004\u0018\u00010\u00020\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\b0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\b0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010,R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020\u001e0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010,R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00105\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00103R\u0014\u00109\u001a\u0002068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u00108¨\u0006:"}, d2 = {"Lexpo/modules/medialibrary/next/objects/query/Query;", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lexpo/modules/medialibrary/next/records/AssetField;", "field", "", "value", "v0", "(Lexpo/modules/medialibrary/next/records/AssetField;Ljava/lang/String;)Lexpo/modules/medialibrary/next/objects/query/Query;", "", "values", "X0", "(Lexpo/modules/medialibrary/next/records/AssetField;Ljava/util/List;)Lexpo/modules/medialibrary/next/objects/query/Query;", "G0", "M0", "Q0", "R0", "", "limit", "N0", "(I)Lexpo/modules/medialibrary/next/objects/query/Query;", "Lexpo/modules/medialibrary/next/objects/album/Album;", "album", "r0", "(Lexpo/modules/medialibrary/next/objects/album/Album;)Lexpo/modules/medialibrary/next/objects/query/Query;", "count", "V0", "Lexpo/modules/medialibrary/next/records/SortDescriptor;", "descriptor", "W0", "(Lexpo/modules/medialibrary/next/records/SortDescriptor;)Lexpo/modules/medialibrary/next/objects/query/Query;", "Lexpo/modules/medialibrary/next/objects/asset/Asset;", "x0", "(LQa/e;)Ljava/lang/Object;", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "s", "Ljava/lang/ref/WeakReference;", "contextRef", "", "t", "Ljava/util/List;", "clauses", "u", "args", "v", "orderBy", "w", "Ljava/lang/Integer;", "x", "offset", "Landroid/content/ContentResolver;", "B0", "()Landroid/content/ContentResolver;", "contentResolver", "expo-media-library_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class Query extends SharedObject {

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final WeakReference contextRef;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final List clauses;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final List args;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final List orderBy;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private Integer limit;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private Integer offset;

    static final class a extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f35107u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f35108v;

        a(e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final e m(Object obj, e eVar) {
            a aVar = Query.this.new a(eVar);
            aVar.f35108v = obj;
            return aVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws f, IOException {
            N n10;
            Object objE = b.e();
            int i10 = this.f35107u;
            if (i10 == 0) {
                r.b(obj);
                N n11 = (N) this.f35108v;
                p362za.a fVar = Build.VERSION.SDK_INT >= 30 ? new p362za.f(Query.this.clauses, Query.this.args, Query.this.orderBy, Query.this.limit, Query.this.offset) : new c(Query.this.clauses, Query.this.args, Query.this.orderBy, Query.this.limit, Query.this.offset);
                ContentResolver contentResolverB0 = Query.this.B0();
                this.f35108v = n11;
                this.f35107u = 1;
                Object objA = fVar.a(new String[]{"_id", "media_type"}, contentResolverB0, this);
                if (objA == objE) {
                    return objE;
                }
                n10 = n11;
                obj = objA;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n10 = (N) this.f35108v;
                r.b(obj);
            }
            Cursor cursor = (Cursor) obj;
            Query query = Query.this;
            try {
                O.f(n10);
                int columnIndexOrThrow = cursor.getColumnIndexOrThrow("_id");
                int columnIndexOrThrow2 = cursor.getColumnIndexOrThrow("media_type");
                Iterable iterableA = p264sa.a.a(cursor);
                ArrayList arrayList = new ArrayList(AbstractC1199u.w(iterableA, 10));
                Iterator it = iterableA.iterator();
                while (it.hasNext()) {
                    arrayList.add(p278ta.c.a((Cursor) it.next(), columnIndexOrThrow, columnIndexOrThrow2));
                }
                ArrayList arrayList2 = new ArrayList(AbstractC1199u.w(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new Asset((Uri) it2.next(), p264sa.c.a(query.contextRef)));
                }
                List listU0 = AbstractC1199u.U0(arrayList2);
                Xa.c.a(cursor, null);
                return listU0;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Xa.c.a(cursor, th);
                    throw th2;
                }
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, e eVar) {
            return ((a) m(n10, eVar)).t(D.f10906a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Query(Context context) {
        super(null, 1, null);
        n.g(context, "context");
        this.contextRef = new WeakReference(context);
        this.clauses = new ArrayList();
        this.args = new ArrayList();
        this.orderBy = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ContentResolver B0() throws f {
        ContentResolver contentResolver = p264sa.c.a(this.contextRef).getContentResolver();
        if (contentResolver != null) {
            return contentResolver;
        }
        throw new f(null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence Y0(String str) {
        n.g(str, "it");
        return "?";
    }

    public final Query G0(AssetField field, String value) {
        n.g(field, "field");
        n.g(value, "value");
        this.clauses.add(field.toMediaStoreColumn() + " > ?");
        this.args.add(value);
        return this;
    }

    public final Query M0(AssetField field, String value) {
        n.g(field, "field");
        n.g(value, "value");
        this.clauses.add(field.toMediaStoreColumn() + " >= ?");
        this.args.add(value);
        return this;
    }

    public final Query N0(int limit) {
        this.limit = Integer.valueOf(limit);
        return this;
    }

    public final Query Q0(AssetField field, String value) {
        n.g(field, "field");
        n.g(value, "value");
        this.clauses.add(field.toMediaStoreColumn() + " < ?");
        this.args.add(value);
        return this;
    }

    public final Query R0(AssetField field, String value) {
        n.g(field, "field");
        n.g(value, "value");
        this.clauses.add(field.toMediaStoreColumn() + " <= ?");
        this.args.add(value);
        return this;
    }

    public final Query V0(int count) {
        this.offset = Integer.valueOf(count);
        return this;
    }

    public final Query W0(SortDescriptor descriptor) {
        n.g(descriptor, "descriptor");
        this.orderBy.add(descriptor);
        return this;
    }

    public final Query X0(AssetField field, List values) {
        n.g(field, "field");
        n.g(values, "values");
        String strT0 = AbstractC1199u.t0(values, ", ", null, null, 0, null, new Function1() { // from class: ya.b
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return Query.Y0((String) obj);
            }
        }, 30, null);
        this.clauses.add(field.toMediaStoreColumn() + " IN (" + strT0 + ")");
        this.args.addAll(values);
        return this;
    }

    public final Query r0(Album album) {
        n.g(album, "album");
        this.clauses.add("bucket_id = ?");
        this.args.add(album.getId());
        return this;
    }

    public final Query v0(AssetField field, String value) {
        n.g(field, "field");
        n.g(value, "value");
        this.clauses.add(field.toMediaStoreColumn() + " = ?");
        this.args.add(value);
        return this;
    }

    public final Object x0(e eVar) {
        return AbstractC3145i.f(C3134c0.b(), new a(null), eVar);
    }
}
