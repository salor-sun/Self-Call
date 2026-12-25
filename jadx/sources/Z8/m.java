package Z8;

import Na.AbstractC1199u;
import Na.O;
import android.app.Activity;
import android.content.ContentProviderResult;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.OperationApplicationException;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.RemoteException;
import android.provider.ContactsContract;
import com.facebook.react.bridge.BaseJavaModule;
import com.swmansion.reanimated.BuildConfig;
import expo.modules.contacts.ContactQuery;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p039ca.C1967b;
import p039ca.C1969d;
import p039ca.P;
import p039ca.a0;
import p336xc.AbstractC3149k;
import p336xc.N;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ-\u0010\u0011\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u00042\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0018\u001a\u0004\u0018\u00010\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u000e2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J1\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001a\u001a\u00020\u000e2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010!\u001a\u0004\u0018\u00010\u001c2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u001d\u0010$\u001a\u00020#2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0016H\u0002¢\u0006\u0004\b$\u0010%JS\u0010,\u001a\u0004\u0018\u00010\u001c2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020&2\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010)2\b\u0010+\u001a\u0004\u0018\u00010\u000e2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b,\u0010-JA\u00101\u001a\u0012\u0012\u0004\u0012\u00020\u00040.j\b\u0012\u0004\u0012\u00020\u0004`/2\u0016\u00100\u001a\u0012\u0012\u0004\u0012\u00020\u00040.j\b\u0012\u0004\u0012\u00020\u0004`/2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b1\u00102J#\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00040\r2\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\bH\u0002¢\u0006\u0004\b7\u0010\u0003J\u000f\u00108\u001a\u00020\bH\u0002¢\u0006\u0004\b8\u0010\u0003J\u000f\u00109\u001a\u00020\bH\u0002¢\u0006\u0004\b9\u0010\u0003J\u000f\u0010:\u001a\u00020\bH\u0002¢\u0006\u0004\b:\u0010\u0003J\u000f\u0010;\u001a\u00020\bH\u0002¢\u0006\u0004\b;\u0010\u0003J\u000f\u0010<\u001a\u00020\bH\u0002¢\u0006\u0004\b<\u0010\u0003J\u000f\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b>\u0010?R\u0018\u0010A\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010@R\u0018\u0010C\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010@R\u0018\u0010G\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010K\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010O\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010S\u001a\u00020P8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010RR\u0014\u0010W\u001a\u00020T8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bU\u0010VR\u0014\u0010[\u001a\u00020X8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bY\u0010Z¨\u0006\\"}, d2 = {"LZ8/m;", "LW9/c;", "<init>", "()V", "LZ8/c;", "contact", "LL9/s;", BaseJavaModule.METHOD_TYPE_PROMISE, "LMa/D;", "a0", "(LZ8/c;LL9/s;)V", "Z", "initContact", "", "", "", "data", "Y", "(LZ8/c;Ljava/util/Map;)LZ8/c;", "contactId", "T", "(Ljava/lang/String;)Ljava/lang/String;", "", "keysToFetch", "Q", "(Ljava/lang/String;Ljava/util/Set;)LZ8/c;", "query", "sortOrder", "LZ8/f;", "R", "(Ljava/lang/String;Ljava/util/Set;Ljava/lang/String;)LZ8/f;", "Lexpo/modules/contacts/ContactQuery;", "options", "P", "(Lexpo/modules/contacts/ContactQuery;)LZ8/f;", "LZ8/q;", "K", "(Ljava/util/Set;)LZ8/q;", "", "pageOffset", "pageSize", "", "queryStrings", "initQueryField", "O", "(II[Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Ljava/lang/String;)LZ8/f;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "input", "b0", "(Ljava/util/ArrayList;Ljava/lang/String;)Ljava/util/ArrayList;", "Landroid/database/Cursor;", "cursor", "X", "(Landroid/database/Cursor;)Ljava/util/Map;", "M", "N", "L", "g0", "h0", "W", "LW9/e;", "d", "()LW9/e;", "LL9/s;", "contactPickingPromise", "e", "contactManipulationPromise", "Landroid/database/ContentObserver;", "f", "Landroid/database/ContentObserver;", "contactChangeObserver", "Landroid/os/HandlerThread;", "g", "Landroid/os/HandlerThread;", "contactsHandlerThread", "Landroid/os/Handler;", "h", "Landroid/os/Handler;", "contactsHandler", "LI9/a;", "U", "()LI9/a;", "permissionsManager", "Landroid/app/Activity;", "S", "()Landroid/app/Activity;", "currentActivity", "Landroid/content/ContentResolver;", "V", "()Landroid/content/ContentResolver;", "resolver", "expo-contacts_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class m extends W9.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private L9.s contactPickingPromise;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private L9.s contactManipulationPromise;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private ContentObserver contactChangeObserver;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private HandlerThread contactsHandlerThread;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private Handler contactsHandler;

    public static final class A implements Function1 {
        public A() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) throws T9.k, a, Z8.p, RemoteException, IOException, OperationApplicationException {
            p026bb.n.g(objArr, "<destruct>");
            Object obj = objArr[0];
            m.this.L();
            ContentProviderResult[] contentProviderResultArrApplyBatch = m.this.V().applyBatch("com.android.contacts", m.this.Y(null, (Map) obj).K());
            p026bb.n.f(contentProviderResultArrApplyBatch, "applyBatch(...)");
            if (contentProviderResultArrApplyBatch.length == 0) {
                throw new a();
            }
            ContentResolver contentResolverV = m.this.V();
            Uri uri = contentProviderResultArrApplyBatch[0].uri;
            p026bb.n.d(uri);
            Cursor cursorQuery = contentResolverV.query(uri, new String[]{"contact_id"}, null, null, null);
            try {
                if (cursorQuery == null) {
                    throw new Z8.s();
                }
                cursorQuery.moveToNext();
                String strValueOf = String.valueOf(cursorQuery.getLong(0));
                Xa.c.a(cursorQuery, null);
                return strValueOf;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Xa.c.a(cursorQuery, th);
                    throw th2;
                }
            }
        }
    }

    public static final class B implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final B f19618q = new B();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(ContactQuery.class);
        }
    }

    public static final class C implements Function2 {
        public C() {
        }

        public final void a(Object[] objArr, L9.s sVar) throws Z8.p {
            p026bb.n.g(objArr, "<destruct>");
            p026bb.n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
            ContactQuery contactQuery = (ContactQuery) objArr[0];
            m.this.M();
            AbstractC3149k.d(m.this.a().l(), null, null, new C1618c(contactQuery, sVar, m.this, null), 3, null);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) throws Z8.p {
            a((Object[]) obj, (L9.s) obj2);
            return Ma.D.f10906a;
        }
    }

    public static final class D implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final D f19620q = new D();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.e(String.class);
        }
    }

    public static final class E implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final E f19621q = new E();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            ib.p.a aVar = p125ib.p.f37749c;
            return p026bb.E.g(Map.class, aVar.d(p026bb.E.m(String.class)), aVar.d(p026bb.E.m(Object.class)));
        }
    }

    public static final class F implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final F f19622q = new F();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            ib.p.a aVar = p125ib.p.f37749c;
            return p026bb.E.g(Map.class, aVar.d(p026bb.E.m(String.class)), aVar.d(p026bb.E.e(Object.class)));
        }
    }

    public static final class G implements Function2 {
        public G() {
        }

        public final void a(Object[] objArr, L9.s sVar) throws Z8.p, IOException, Z8.r, e, d {
            p026bb.n.g(objArr, "<destruct>");
            p026bb.n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            Map map = (Map) obj2;
            String str = (String) obj;
            m.this.M();
            if (m.this.contactManipulationPromise != null) {
                throw new d();
            }
            if (str != null) {
                c cVarQ = m.this.Q(str, Z8.n.f19656a);
                if (cVarQ == null) {
                    throw new e();
                }
                m.this.Z(cVarQ, sVar);
            }
            if (map != null) {
                m.this.a0(m.this.Y(null, map), sVar);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) throws Z8.p, IOException, Z8.r, e, d {
            a((Object[]) obj, (L9.s) obj2);
            return Ma.D.f10906a;
        }
    }

    public static final class H implements Function2 {
        public H() {
        }

        public final void a(Activity activity, S9.k kVar) throws IOException {
            L9.s sVar;
            Uri data;
            p026bb.n.g(activity, "sender");
            p026bb.n.g(kVar, "payload");
            int iA = kVar.a();
            int iB = kVar.b();
            Intent intentC = kVar.c();
            if (iA == 2137 || iA == 2139) {
                L9.s sVar2 = m.this.contactManipulationPromise;
                if (sVar2 == null) {
                    return;
                }
                sVar2.c(0);
                m.this.contactManipulationPromise = null;
            }
            if (iA != 2138 || (sVar = m.this.contactPickingPromise) == null) {
                return;
            }
            if (iB == -1) {
                c cVarQ = m.this.Q((intentC == null || (data = intentC.getData()) == null) ? null : data.getLastPathSegment(), Z8.n.f19656a);
                sVar.resolve(cVarQ != null ? cVarQ.L(Z8.n.f19656a) : null);
            } else {
                sVar.b();
            }
            m.this.contactPickingPromise = null;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) throws IOException {
            a((Activity) obj, (S9.k) obj2);
            return Ma.D.f10906a;
        }
    }

    public static final class I implements p012ab.a {
        public I() {
        }

        public final void a() {
            m.this.h0();
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Ma.D.f10906a;
        }
    }

    public static final class J extends ContentObserver {
        J(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z10, Uri uri) {
            super.onChange(z10, uri);
            m.this.W();
        }
    }

    /* JADX INFO: renamed from: Z8.m$a, reason: case insensitive filesystem */
    static final class C1616a implements p012ab.a {
        C1616a() {
        }

        public final void a() throws Z8.p {
            m.this.M();
            m.this.g0();
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() throws Z8.p {
            a();
            return Ma.D.f10906a;
        }
    }

    /* JADX INFO: renamed from: Z8.m$b, reason: case insensitive filesystem */
    static final class C1617b implements p012ab.a {
        C1617b() {
        }

        public final void a() {
            m.this.h0();
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Ma.D.f10906a;
        }
    }

    /* JADX INFO: renamed from: Z8.m$c, reason: case insensitive filesystem */
    static final class C1618c extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f19629u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ ContactQuery f19630v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ L9.s f19631w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ m f19632x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1618c(ContactQuery contactQuery, L9.s sVar, m mVar, Qa.e eVar) {
            super(2, eVar);
            this.f19630v = contactQuery;
            this.f19631w = sVar;
            this.f19632x = mVar;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return new C1618c(this.f19630v, this.f19631w, this.f19632x, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) throws IOException {
            f fVarP;
            Ra.b.e();
            if (this.f19629u != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ma.r.b(obj);
            List<String> id = this.f19630v.getId();
            if (id != null && !id.isEmpty()) {
                List<String> id2 = this.f19630v.getId();
                m mVar = this.f19632x;
                ContactQuery contactQuery = this.f19630v;
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = id2.iterator();
                while (it.hasNext()) {
                    c cVarQ = mVar.Q((String) it.next(), contactQuery.getFields());
                    if (cVarQ != null) {
                        arrayList.add(cVarQ);
                    }
                }
                this.f19631w.resolve(Z8.n.d(new f(arrayList, false, false, 0, 14, null), this.f19630v.getFields()));
                return Ma.D.f10906a;
            }
            String name = this.f19630v.getName();
            if (name == null || p308vc.q.i0(name)) {
                fVarP = this.f19632x.P(this.f19630v);
            } else {
                fVarP = this.f19632x.R("%" + name + "%", this.f19630v.getFields(), this.f19630v.getSort());
            }
            this.f19631w.resolve(Z8.n.d(fVarP, this.f19630v.getFields()));
            return Ma.D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((C1618c) m(n10, eVar)).t(Ma.D.f10906a);
        }
    }

    /* JADX INFO: renamed from: Z8.m$d, reason: case insensitive filesystem */
    public static final class C1619d implements Function2 {
        public C1619d() {
        }

        public final void a(Object[] objArr, L9.s sVar) throws h, Z8.p, IOException, RemoteException, e, OperationApplicationException {
            p026bb.n.g(objArr, "<unused var>");
            p026bb.n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
            Map map = (Map) sVar;
            m.this.L();
            c cVarQ = m.this.Q(map.containsKey("id") ? (String) map.get("id") : null, Z8.n.f19656a);
            if (cVarQ == null) {
                throw new e();
            }
            ContentProviderResult[] contentProviderResultArrApplyBatch = m.this.V().applyBatch("com.android.contacts", m.this.Y(cVarQ, map).M());
            p026bb.n.f(contentProviderResultArrApplyBatch, "applyBatch(...)");
            if (contentProviderResultArrApplyBatch.length == 0) {
                throw new h();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) throws h, Z8.p, IOException, RemoteException, e, OperationApplicationException {
            a((Object[]) obj, (L9.s) obj2);
            return Ma.D.f10906a;
        }
    }

    /* JADX INFO: renamed from: Z8.m$e, reason: case insensitive filesystem */
    public static final class C1620e implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C1620e f19634q = new C1620e();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            ib.p.a aVar = p125ib.p.f37749c;
            return p026bb.E.o(Map.class, aVar.d(p026bb.E.m(String.class)), aVar.d(p026bb.E.m(Object.class)));
        }
    }

    /* JADX INFO: renamed from: Z8.m$f, reason: case insensitive filesystem */
    public static final class C1621f implements Function1 {
        public C1621f() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) throws h, Z8.p, IOException, RemoteException, e, OperationApplicationException {
            p026bb.n.g(objArr, "<destruct>");
            Map map = (Map) objArr[0];
            m.this.L();
            String str = map.containsKey("id") ? (String) map.get("id") : null;
            c cVarQ = m.this.Q(str, Z8.n.f19656a);
            if (cVarQ == null) {
                throw new e();
            }
            ContentProviderResult[] contentProviderResultArrApplyBatch = m.this.V().applyBatch("com.android.contacts", m.this.Y(cVarQ, map).M());
            p026bb.n.f(contentProviderResultArrApplyBatch, "applyBatch(...)");
            if (contentProviderResultArrApplyBatch.length == 0) {
                throw new h();
            }
            return str;
        }
    }

    /* JADX INFO: renamed from: Z8.m$g, reason: case insensitive filesystem */
    public static final class C1622g implements Function2 {
        public C1622g() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void a(Object[] objArr, L9.s sVar) throws Z8.p {
            p026bb.n.g(objArr, "<unused var>");
            p026bb.n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
            m.this.L();
            m.this.V().delete(Uri.withAppendedPath(ContactsContract.Contacts.CONTENT_URI, (String) sVar), null, null);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) throws Z8.p {
            a((Object[]) obj, (L9.s) obj2);
            return Ma.D.f10906a;
        }
    }

    /* JADX INFO: renamed from: Z8.m$h, reason: case insensitive filesystem */
    public static final class C1623h implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C1623h f19637q = new C1623h();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.e(String.class);
        }
    }

    /* JADX INFO: renamed from: Z8.m$i, reason: case insensitive filesystem */
    public static final class C1624i implements Function1 {
        public C1624i() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) throws Z8.p {
            p026bb.n.g(objArr, "<destruct>");
            String str = (String) objArr[0];
            m.this.L();
            return Integer.valueOf(m.this.V().delete(Uri.withAppendedPath(ContactsContract.Contacts.CONTENT_URI, str), null, null));
        }
    }

    /* JADX INFO: renamed from: Z8.m$j, reason: case insensitive filesystem */
    public static final class C1625j implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C1625j f19639q = new C1625j();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.e(String.class);
        }
    }

    public static final class k implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final k f19640q = new k();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.e(String.class);
        }
    }

    public static final class l implements Function1 {
        public l() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) throws Z8.o, IOException {
            p026bb.n.g(objArr, "<destruct>");
            Object obj = objArr[0];
            String str = (String) objArr[1];
            String strT = m.this.T((String) obj);
            if (strT == null) {
                throw new Z8.o();
            }
            Uri uriWithAppendedPath = Uri.withAppendedPath(ContactsContract.Contacts.CONTENT_VCARD_URI, strT);
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("text/x-vcard");
            intent.putExtra("android.intent.extra.STREAM", uriWithAppendedPath);
            intent.putExtra("android.intent.extra.SUBJECT", str);
            m.this.S().startActivity(intent);
            return Ma.D.f10906a;
        }
    }

    /* JADX INFO: renamed from: Z8.m$m, reason: collision with other inner class name */
    public static final class C0284m implements Function2 {
        public C0284m() {
        }

        public final void a(Object[] objArr, L9.s sVar) throws Z8.o, Z8.p, IOException {
            p026bb.n.g(objArr, "<unused var>");
            p026bb.n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
            Map map = (Map) sVar;
            m.this.M();
            String strT = m.this.T(map.containsKey("id") ? (String) map.get("id") : null);
            if (strT == null) {
                throw new Z8.o();
            }
            Uri.withAppendedPath(ContactsContract.Contacts.CONTENT_VCARD_URI, strT).toString();
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) throws Z8.o, Z8.p, IOException {
            a((Object[]) obj, (L9.s) obj2);
            return Ma.D.f10906a;
        }
    }

    public static final class n implements Function2 {
        public n() {
        }

        public final void a(Object[] objArr, L9.s sVar) {
            p026bb.n.g(objArr, "<unused var>");
            p026bb.n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
            if (m.this.U().f("android.permission.WRITE_CONTACTS")) {
                I9.a.i(m.this.U(), sVar, "android.permission.READ_CONTACTS", "android.permission.WRITE_CONTACTS");
            } else {
                I9.a.i(m.this.U(), sVar, "android.permission.READ_CONTACTS");
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((Object[]) obj, (L9.s) obj2);
            return Ma.D.f10906a;
        }
    }

    public static final class o implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final o f19644q = new o();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            ib.p.a aVar = p125ib.p.f37749c;
            return p026bb.E.o(Map.class, aVar.d(p026bb.E.m(String.class)), aVar.d(p026bb.E.e(Object.class)));
        }
    }

    public static final class p implements Function1 {
        public p() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) throws Z8.o, Z8.p, IOException {
            p026bb.n.g(objArr, "<destruct>");
            Map map = (Map) objArr[0];
            m.this.M();
            String strT = m.this.T(map.containsKey("id") ? (String) map.get("id") : null);
            if (strT != null) {
                return Uri.withAppendedPath(ContactsContract.Contacts.CONTENT_VCARD_URI, strT).toString();
            }
            throw new Z8.o();
        }
    }

    public static final class q implements Function2 {
        public q() {
        }

        public final void a(Object[] objArr, L9.s sVar) throws g {
            p026bb.n.g(objArr, "<unused var>");
            p026bb.n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
            if (m.this.contactPickingPromise != null) {
                throw new g();
            }
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType("vnd.android.cursor.dir/contact");
            m.this.contactPickingPromise = sVar;
            m.this.S().startActivityForResult(intent, 2138);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) throws g {
            a((Object[]) obj, (L9.s) obj2);
            return Ma.D.f10906a;
        }
    }

    public static final class r implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final r f19647q = new r();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(L9.s.class);
        }
    }

    public static final class s implements Function1 {
        public s() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) throws g {
            p026bb.n.g(objArr, "<destruct>");
            L9.s sVar = (L9.s) objArr[0];
            if (m.this.contactPickingPromise != null) {
                throw new g();
            }
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType("vnd.android.cursor.dir/contact");
            m.this.contactPickingPromise = sVar;
            m.this.S().startActivityForResult(intent, 2138);
            return Ma.D.f10906a;
        }
    }

    public static final class t implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final t f19649q = new t();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(L9.s.class);
        }
    }

    public static final class u implements Function1 {
        public u() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "<destruct>");
            L9.s sVar = (L9.s) objArr[0];
            if (m.this.U().f("android.permission.WRITE_CONTACTS")) {
                I9.a.i(m.this.U(), sVar, "android.permission.READ_CONTACTS", "android.permission.WRITE_CONTACTS");
            } else {
                I9.a.i(m.this.U(), sVar, "android.permission.READ_CONTACTS");
            }
            return Ma.D.f10906a;
        }
    }

    public static final class v implements Function2 {
        public v() {
        }

        public final void a(Object[] objArr, L9.s sVar) {
            p026bb.n.g(objArr, "<unused var>");
            p026bb.n.g(sVar, BaseJavaModule.METHOD_TYPE_PROMISE);
            if (m.this.U().f("android.permission.WRITE_CONTACTS")) {
                I9.a.j(m.this.U(), sVar, "android.permission.READ_CONTACTS", "android.permission.WRITE_CONTACTS");
            } else {
                I9.a.j(m.this.U(), sVar, "android.permission.READ_CONTACTS");
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((Object[]) obj, (L9.s) obj2);
            return Ma.D.f10906a;
        }
    }

    public static final class w implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final w f19652q = new w();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.m(L9.s.class);
        }
    }

    public static final class x implements Function1 {
        public x() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object c(Object[] objArr) {
            p026bb.n.g(objArr, "<destruct>");
            L9.s sVar = (L9.s) objArr[0];
            if (m.this.U().f("android.permission.WRITE_CONTACTS")) {
                I9.a.j(m.this.U(), sVar, "android.permission.READ_CONTACTS", "android.permission.WRITE_CONTACTS");
            } else {
                I9.a.j(m.this.U(), sVar, "android.permission.READ_CONTACTS");
            }
            return Ma.D.f10906a;
        }
    }

    public static final class y implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final y f19654q = new y();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            ib.p.a aVar = p125ib.p.f37749c;
            return p026bb.E.o(Map.class, aVar.d(p026bb.E.m(String.class)), aVar.d(p026bb.E.m(Object.class)));
        }
    }

    public static final class z implements p012ab.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final z f19655q = new z();

        @Override // p012ab.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p125ib.n invoke() {
            return p026bb.E.e(String.class);
        }
    }

    private final Z8.q K(Set keysToFetch) {
        ArrayList arrayList = new ArrayList(Z8.n.f19657b);
        ArrayList arrayList2 = new ArrayList(AbstractC1199u.o("vnd.android.cursor.item/name", "vnd.android.cursor.item/organization"));
        String str = "mimetype=? OR mimetype=?";
        if (keysToFetch.contains("phoneNumbers")) {
            arrayList.add("data1");
            arrayList.add("data2");
            arrayList.add("data3");
            arrayList.add("is_primary");
            arrayList.add("_id");
            str = "mimetype=? OR mimetype=? OR mimetype=?";
            arrayList2.add("vnd.android.cursor.item/phone_v2");
        }
        if (keysToFetch.contains("emails")) {
            arrayList.add("data1");
            arrayList.add("data1");
            arrayList.add("data2");
            arrayList.add("data3");
            arrayList.add("is_primary");
            arrayList.add("_id");
            str = str + " OR mimetype=?";
            arrayList2.add("vnd.android.cursor.item/email_v2");
        }
        if (keysToFetch.contains("addresses")) {
            arrayList.add("data1");
            arrayList.add("data2");
            arrayList.add("data3");
            arrayList.add("data4");
            arrayList.add("data5");
            arrayList.add("data6");
            arrayList.add("data7");
            arrayList.add("data8");
            arrayList.add("data9");
            arrayList.add("data10");
            str = str + " OR mimetype=?";
            arrayList2.add("vnd.android.cursor.item/postal-address_v2");
        }
        if (keysToFetch.contains("note")) {
            str = str + " OR mimetype=?";
            arrayList2.add("vnd.android.cursor.item/note");
        }
        if (keysToFetch.contains("birthday") || keysToFetch.contains("dates")) {
            str = str + " OR mimetype=?";
            arrayList2.add("vnd.android.cursor.item/contact_event");
        }
        if (keysToFetch.contains("instantMessageAddresses")) {
            arrayList.add("data1");
            arrayList.add("data2");
            arrayList.add("data5");
            arrayList.add("_id");
            str = str + " OR mimetype=?";
            arrayList2.add("vnd.android.cursor.item/im");
        }
        if (keysToFetch.contains("urlAddresses")) {
            arrayList.add("data1");
            arrayList.add("data2");
            arrayList.add("_id");
            str = str + " OR mimetype=?";
            arrayList2.add("vnd.android.cursor.item/website");
        }
        if (keysToFetch.contains("extraNames")) {
            str = str + " OR mimetype=?";
            arrayList2.add("vnd.android.cursor.item/nickname");
        }
        if (keysToFetch.contains("relationships")) {
            arrayList.add("data1");
            arrayList.add("data2");
            arrayList.add("_id");
            str = str + " OR mimetype=?";
            arrayList2.add("vnd.android.cursor.item/relation");
        }
        if (keysToFetch.contains("phoneticFirstName")) {
            arrayList.add("data7");
        }
        if (keysToFetch.contains("phoneticLastName")) {
            arrayList.add("data9");
        }
        if (keysToFetch.contains("phoneticMiddleName")) {
            arrayList.add("data8");
        }
        if (keysToFetch.contains("namePrefix")) {
            arrayList.add("data4");
        }
        if (keysToFetch.contains("nameSuffix")) {
            arrayList.add("data6");
        }
        if (keysToFetch.contains("isFavorite")) {
            arrayList.add("starred");
        }
        return new Z8.q((String[]) arrayList.toArray(new String[0]), str, (String[]) arrayList2.toArray(new String[0]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void L() throws Z8.p {
        M();
        N();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void M() throws Z8.p {
        if (!U().a("android.permission.READ_CONTACTS")) {
            throw new Z8.p("android.permission.READ_CONTACTS");
        }
    }

    private final void N() throws Z8.p {
        if (!U().a("android.permission.WRITE_CONTACTS")) {
            throw new Z8.p("android.permission.WRITE_CONTACTS");
        }
    }

    private final f O(int pageOffset, int pageSize, String[] queryStrings, String initQueryField, Set keysToFetch, String sortOrder) throws T9.k, IOException {
        if (initQueryField == null) {
            initQueryField = "contact_id";
        }
        boolean z10 = pageSize == 0;
        Z8.q qVarK = K(keysToFetch);
        ContentResolver contentResolverV = V();
        Cursor cursorQuery = (queryStrings == null || queryStrings.length == 0) ? contentResolverV.query(ContactsContract.Data.CONTENT_URI, qVarK.a(), qVarK.b(), qVarK.c(), null) : contentResolverV.query(ContactsContract.Data.CONTENT_URI, qVarK.a(), initQueryField + " LIKE ?", queryStrings, null);
        if (cursorQuery == null) {
            return null;
        }
        try {
            Map mapX = X(cursorQuery);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayListB0 = b0(new ArrayList(mapX.values()), sortOrder);
            int size = arrayListB0.size();
            for (int i10 = z10 ? 0 : pageOffset; i10 < size; i10++) {
                Object obj = arrayListB0.get(i10);
                p026bb.n.f(obj, "get(...)");
                c cVar = (c) obj;
                if (!z10 && i10 - pageOffset >= pageSize) {
                    break;
                }
                arrayList.add(cVar);
            }
            f fVar = new f(arrayList, pageOffset > 0, pageOffset + pageSize < size, size);
            Xa.c.a(cursorQuery, null);
            return fVar;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Xa.c.a(cursorQuery, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final f P(ContactQuery options) {
        return O(options.getPageOffset(), options.getPageSize(), null, null, options.getFields(), options.getSort());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final c Q(String contactId, Set keysToFetch) throws IOException {
        Cursor cursorQuery = V().query(ContactsContract.Data.CONTENT_URI, K(keysToFetch).a(), "contact_id = ?", new String[]{contactId}, null);
        if (cursorQuery == null) {
            return null;
        }
        try {
            c cVar = (c) AbstractC1199u.k0(X(cursorQuery).values());
            Xa.c.a(cursorQuery, null);
            return cVar;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Xa.c.a(cursorQuery, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final f R(String query, Set keysToFetch, String sortOrder) {
        return O(0, 9999, new String[]{query}, "display_name", keysToFetch, sortOrder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Activity S() {
        return a().A();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String T(String contactId) throws IOException {
        Cursor cursorQuery = V().query(ContactsContract.Contacts.CONTENT_URI, new String[]{"lookup"}, "_id = " + contactId, null, null);
        if (cursorQuery == null) {
            return null;
        }
        try {
            String string = cursorQuery.moveToFirst() ? cursorQuery.getString(0) : null;
            Xa.c.a(cursorQuery, null);
            return string;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Xa.c.a(cursorQuery, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final I9.a U() throws T9.j {
        I9.a aVarW = a().w();
        if (aVarW != null) {
            return aVarW;
        }
        throw new T9.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ContentResolver V() throws T9.k {
        Context contextY = a().y();
        if (contextY == null) {
            throw new T9.k();
        }
        ContentResolver contentResolver = contextY.getContentResolver();
        p026bb.n.f(contentResolver, "getContentResolver(...)");
        return contentResolver;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void W() {
        j("onContactsChange", O.f(Ma.v.a("body", null)));
    }

    private final Map X(Cursor cursor) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (cursor.moveToNext()) {
            String string = cursor.getString(cursor.getColumnIndex("contact_id"));
            Object cVar = linkedHashMap.get(string);
            if (cVar == null) {
                p026bb.n.d(string);
                cVar = new c(string, a());
                linkedHashMap.put(string, cVar);
            }
            ((c) cVar).a(cursor);
        }
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final c Y(c initContact, Map data) throws Z8.r {
        if (initContact == null) {
            String string = UUID.randomUUID().toString();
            p026bb.n.f(string, "toString(...)");
            initContact = new c(string, a());
        }
        String str = (String) Z8.n.c(data, "firstName");
        if (str != null) {
            initContact.t(str);
        }
        String str2 = (String) Z8.n.c(data, "middleName");
        if (str2 != null) {
            initContact.y(str2);
        }
        String str3 = (String) Z8.n.c(data, "lastName");
        if (str3 != null) {
            initContact.x(str3);
        }
        String str4 = (String) Z8.n.c(data, "namePrefix");
        if (str4 != null) {
            initContact.F(str4);
        }
        String str5 = (String) Z8.n.c(data, "nameSuffix");
        if (str5 != null) {
            initContact.H(str5);
        }
        String str6 = (String) Z8.n.c(data, "phoneticFirstName");
        if (str6 != null) {
            initContact.B(str6);
        }
        String str7 = (String) Z8.n.c(data, "phoneticMiddleName");
        if (str7 != null) {
            initContact.D(str7);
        }
        String str8 = (String) Z8.n.c(data, "phoneticLastName");
        if (str8 != null) {
            initContact.C(str8);
        }
        String str9 = (String) Z8.n.c(data, "company");
        if (str9 != null) {
            initContact.n(str9);
        }
        String str10 = (String) Z8.n.c(data, "jobTitle");
        if (str10 != null) {
            initContact.w(str10);
        }
        String str11 = (String) Z8.n.c(data, "department");
        if (str11 != null) {
            initContact.p(str11);
        }
        String str12 = (String) Z8.n.c(data, "note");
        if (str12 != null) {
            initContact.z(str12);
        }
        if (data.containsKey("image")) {
            Object obj = data.get("image");
            if (obj instanceof Map) {
                Map map = (Map) obj;
                if (map.containsKey("uri")) {
                    String str13 = (String) map.get("uri");
                    if (str13 != null && !p308vc.q.N(str13, "file://", false, 2, null)) {
                        throw new Z8.r(str13);
                    }
                    initContact.E(str13);
                    initContact.u(true);
                }
            }
        }
        p010a9.a.C0290a c0290a = p010a9.a.f19994f;
        List listA = c0290a.a((List) Z8.n.c(data, "addresses"), p010a9.h.class);
        if (listA != null) {
            initContact.m(listA);
        }
        List listA2 = c0290a.a((List) Z8.n.c(data, "phoneNumbers"), p010a9.g.class);
        if (listA2 != null) {
            initContact.A(listA2);
        }
        List listA3 = c0290a.a((List) Z8.n.c(data, "emails"), p010a9.d.class);
        if (listA3 != null) {
            initContact.q(listA3);
        }
        List listA4 = c0290a.a((List) Z8.n.c(data, "instantMessageAddresses"), p010a9.f.class);
        if (listA4 != null) {
            initContact.v(listA4);
        }
        List listA5 = c0290a.a((List) Z8.n.c(data, "urlAddresses"), p010a9.j.class);
        if (listA5 != null) {
            initContact.I(listA5);
        }
        List listA6 = c0290a.a((List) Z8.n.c(data, "extraNames"), p010a9.e.class);
        if (listA6 != null) {
            initContact.r(listA6);
        }
        List listA7 = c0290a.a((List) Z8.n.c(data, "dates"), p010a9.c.class);
        if (listA7 != null) {
            initContact.o(listA7);
        }
        Object obj2 = data.get("birthday");
        if (obj2 != null) {
            Object obj3 = obj2 instanceof Map ? obj2 : null;
            if (obj3 != null) {
                List listF = initContact.f();
                p010a9.b bVar = new p010a9.b();
                bVar.b((Map) obj3);
                listF.add(bVar);
            }
        }
        List listA8 = c0290a.a((List) Z8.n.c(data, "relationships"), p010a9.i.class);
        if (listA8 != null) {
            initContact.G(listA8);
        }
        Boolean bool = (Boolean) Z8.n.c(data, "isFavorite");
        if (bool != null) {
            initContact.s(bool.booleanValue());
        }
        return initContact;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Z(c contact, L9.s promise) {
        Uri lookupUri = ContactsContract.Contacts.getLookupUri(Long.parseLong(contact.d()), contact.k());
        Intent intent = new Intent("android.intent.action.EDIT");
        intent.setDataAndType(lookupUri, "vnd.android.cursor.item/contact");
        this.contactManipulationPromise = promise;
        S().startActivityForResult(intent, 2137);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a0(c contact, L9.s promise) {
        Intent intent = new Intent("android.intent.action.INSERT", ContactsContract.Contacts.CONTENT_URI);
        intent.putExtra("name", contact.g());
        intent.putParcelableArrayListExtra("data", contact.e());
        this.contactManipulationPromise = promise;
        S().startActivityForResult(intent, 2139);
    }

    private final ArrayList b0(ArrayList input, String sortOrder) {
        if (p026bb.n.c(sortOrder, "firstName")) {
            final Function2 function2 = new Function2() { // from class: Z8.i
                @Override // kotlin.jvm.functions.Function2
                public final Object w(Object obj, Object obj2) {
                    return Integer.valueOf(m.c0((c) obj, (c) obj2));
                }
            };
            AbstractC1199u.A(input, new Comparator() { // from class: Z8.j
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return m.d0(function2, obj, obj2);
                }
            });
            return input;
        }
        if (p026bb.n.c(sortOrder, "lastName")) {
            final Function2 function3 = new Function2() { // from class: Z8.k
                @Override // kotlin.jvm.functions.Function2
                public final Object w(Object obj, Object obj2) {
                    return Integer.valueOf(m.e0((c) obj, (c) obj2));
                }
            };
            AbstractC1199u.A(input, new Comparator() { // from class: Z8.l
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return m.f0(function3, obj, obj2);
                }
            });
        }
        return input;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int c0(c cVar, c cVar2) {
        return p308vc.q.r(cVar.h(), cVar2.h(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int d0(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.w(obj, obj2)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int e0(c cVar, c cVar2) {
        return p308vc.q.r(cVar.i(), cVar2.i(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int f0(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.w(obj, obj2)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g0() {
        if (this.contactChangeObserver != null) {
            return;
        }
        HandlerThread handlerThread = new HandlerThread("ContactsObserverThread");
        this.contactsHandlerThread = handlerThread;
        handlerThread.start();
        HandlerThread handlerThread2 = this.contactsHandlerThread;
        p026bb.n.d(handlerThread2);
        Handler handler = new Handler(handlerThread2.getLooper());
        this.contactsHandler = handler;
        J j10 = new J(handler);
        Iterator it = AbstractC1199u.o(ContactsContract.Contacts.CONTENT_URI, ContactsContract.RawContacts.CONTENT_URI).iterator();
        while (it.hasNext()) {
            V().registerContentObserver((Uri) it.next(), true, j10);
        }
        this.contactChangeObserver = j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h0() {
        ContentObserver contentObserver = this.contactChangeObserver;
        if (contentObserver != null) {
            V().unregisterContentObserver(contentObserver);
            this.contactChangeObserver = null;
        }
        this.contactsHandler = null;
        HandlerThread handlerThread = this.contactsHandlerThread;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        this.contactsHandlerThread = null;
    }

    @Override // W9.c
    public W9.e d() {
        Class cls;
        U9.a nVar;
        U9.a nVar2;
        U9.a fVar;
        U9.a nVar3;
        U9.a sVar;
        Boolean bool;
        U9.a nVar4;
        U9.a fVar2;
        U9.a nVar5;
        Boolean bool2;
        U9.a nVar6;
        U9.a fVar3;
        Class cls2;
        U9.a nVar7;
        U9.a fVar4;
        p018b3.a.c("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            W9.d dVar = new W9.d(this);
            dVar.u("ExpoContacts");
            dVar.g("onContactsChange");
            Map mapY = dVar.y();
            S9.f fVar5 = S9.f.MODULE_DESTROY;
            mapY.put(fVar5, new S9.a(fVar5, new I()));
            dVar.i("onContactsChange", new C1616a());
            dVar.k("onContactsChange", new C1617b());
            boolean zC = p026bb.n.c(L9.s.class, L9.s.class);
            Class cls3 = Integer.TYPE;
            Class cls4 = Float.TYPE;
            Class cls5 = Double.TYPE;
            Class cls6 = Boolean.TYPE;
            if (zC) {
                nVar = new U9.f("requestPermissionsAsync", new C1967b[0], new n());
                cls = ContactQuery.class;
                dVar = dVar;
            } else {
                a0 a0VarP = dVar.p();
                cls = ContactQuery.class;
                C1967b c1967b = (C1967b) C1969d.f27873a.a().get(new Pair(p026bb.E.b(L9.s.class), Boolean.FALSE));
                if (c1967b == null) {
                    c1967b = new C1967b(new P(p026bb.E.b(L9.s.class), false, t.f19649q), a0VarP);
                }
                C1967b[] c1967bArr = {c1967b};
                u uVar = new u();
                if (p026bb.n.c(Ma.D.class, cls3)) {
                    nVar = new U9.l("requestPermissionsAsync", c1967bArr, uVar);
                } else if (p026bb.n.c(Ma.D.class, cls6)) {
                    nVar = new U9.h("requestPermissionsAsync", c1967bArr, uVar);
                } else if (p026bb.n.c(Ma.D.class, cls5)) {
                    nVar = new U9.i("requestPermissionsAsync", c1967bArr, uVar);
                } else if (p026bb.n.c(Ma.D.class, cls4)) {
                    nVar = new U9.j("requestPermissionsAsync", c1967bArr, uVar);
                } else {
                    nVar = p026bb.n.c(Ma.D.class, String.class) ? new U9.n("requestPermissionsAsync", c1967bArr, uVar) : new U9.s("requestPermissionsAsync", c1967bArr, uVar);
                }
            }
            dVar.n().put("requestPermissionsAsync", nVar);
            if (p026bb.n.c(L9.s.class, L9.s.class)) {
                fVar = new U9.f("getPermissionsAsync", new C1967b[0], new v());
            } else {
                a0 a0VarP2 = dVar.p();
                C1967b c1967b2 = (C1967b) C1969d.f27873a.a().get(new Pair(p026bb.E.b(L9.s.class), Boolean.FALSE));
                if (c1967b2 == null) {
                    c1967b2 = new C1967b(new P(p026bb.E.b(L9.s.class), false, w.f19652q), a0VarP2);
                }
                C1967b[] c1967bArr2 = {c1967b2};
                x xVar = new x();
                if (p026bb.n.c(Ma.D.class, cls3)) {
                    nVar2 = new U9.l("getPermissionsAsync", c1967bArr2, xVar);
                } else if (p026bb.n.c(Ma.D.class, cls6)) {
                    nVar2 = new U9.h("getPermissionsAsync", c1967bArr2, xVar);
                } else if (p026bb.n.c(Ma.D.class, cls5)) {
                    nVar2 = new U9.i("getPermissionsAsync", c1967bArr2, xVar);
                } else if (p026bb.n.c(Ma.D.class, cls4)) {
                    nVar2 = new U9.j("getPermissionsAsync", c1967bArr2, xVar);
                } else {
                    nVar2 = p026bb.n.c(Ma.D.class, String.class) ? new U9.n("getPermissionsAsync", c1967bArr2, xVar) : new U9.s("getPermissionsAsync", c1967bArr2, xVar);
                }
                fVar = nVar2;
            }
            dVar.n().put("getPermissionsAsync", fVar);
            a0 a0VarP3 = dVar.p();
            C1969d c1969d = C1969d.f27873a;
            p125ib.d dVarB = p026bb.E.b(cls);
            Boolean bool3 = Boolean.FALSE;
            C1967b c1967b3 = (C1967b) c1969d.a().get(new Pair(dVarB, bool3));
            if (c1967b3 == null) {
                c1967b3 = new C1967b(new P(p026bb.E.b(cls), false, B.f19618q), a0VarP3);
            }
            dVar.n().put("getContactsAsync", new U9.f("getContactsAsync", new C1967b[]{c1967b3}, new C()));
            a0 a0VarP4 = dVar.p();
            C1967b c1967b4 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(r3), bool3));
            if (c1967b4 == null) {
                c1967b4 = new C1967b(new P(p026bb.E.b(Map.class), false, y.f19654q), a0VarP4);
            }
            p125ib.d dVarB2 = p026bb.E.b(String.class);
            Boolean bool4 = Boolean.TRUE;
            C1967b c1967b5 = (C1967b) c1969d.a().get(new Pair(dVarB2, bool4));
            if (c1967b5 == null) {
                c1967b5 = new C1967b(new P(p026bb.E.b(String.class), true, z.f19655q), a0VarP4);
            }
            C1967b[] c1967bArr3 = {c1967b4, c1967b5};
            A a10 = new A();
            if (p026bb.n.c(String.class, cls3)) {
                nVar3 = new U9.l("addContactAsync", c1967bArr3, a10);
            } else if (p026bb.n.c(String.class, cls6)) {
                nVar3 = new U9.h("addContactAsync", c1967bArr3, a10);
            } else if (p026bb.n.c(String.class, cls5)) {
                nVar3 = new U9.i("addContactAsync", c1967bArr3, a10);
            } else if (p026bb.n.c(String.class, cls4)) {
                nVar3 = new U9.j("addContactAsync", c1967bArr3, a10);
            } else {
                nVar3 = p026bb.n.c(String.class, String.class) ? new U9.n("addContactAsync", c1967bArr3, a10) : new U9.s("addContactAsync", c1967bArr3, a10);
            }
            dVar.n().put("addContactAsync", nVar3);
            Class cls7 = r3;
            if (p026bb.n.c(cls7, L9.s.class)) {
                sVar = new U9.f("updateContactAsync", new C1967b[0], new C1619d());
            } else {
                a0 a0VarP5 = dVar.p();
                C1967b c1967b6 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(cls7), bool3));
                if (c1967b6 == null) {
                    c1967b6 = new C1967b(new P(p026bb.E.b(cls7), false, C1620e.f19634q), a0VarP5);
                }
                sVar = new U9.s("updateContactAsync", new C1967b[]{c1967b6}, new C1621f());
            }
            dVar.n().put("updateContactAsync", sVar);
            if (p026bb.n.c(String.class, L9.s.class)) {
                fVar2 = new U9.f("removeContactAsync", new C1967b[0], new C1622g());
                bool = bool4;
                bool3 = bool3;
            } else {
                a0 a0VarP6 = dVar.p();
                bool = bool4;
                C1967b c1967b7 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(String.class), bool));
                if (c1967b7 == null) {
                    c1967b7 = new C1967b(new P(p026bb.E.b(String.class), true, C1623h.f19637q), a0VarP6);
                }
                C1967b[] c1967bArr4 = {c1967b7};
                C1624i c1624i = new C1624i();
                if (p026bb.n.c(Integer.class, cls3)) {
                    nVar4 = new U9.l("removeContactAsync", c1967bArr4, c1624i);
                } else if (p026bb.n.c(Integer.class, cls6)) {
                    nVar4 = new U9.h("removeContactAsync", c1967bArr4, c1624i);
                } else if (p026bb.n.c(Integer.class, cls5)) {
                    nVar4 = new U9.i("removeContactAsync", c1967bArr4, c1624i);
                } else if (p026bb.n.c(Integer.class, cls4)) {
                    nVar4 = new U9.j("removeContactAsync", c1967bArr4, c1624i);
                } else {
                    nVar4 = p026bb.n.c(Integer.class, String.class) ? new U9.n("removeContactAsync", c1967bArr4, c1624i) : new U9.s("removeContactAsync", c1967bArr4, c1624i);
                }
                fVar2 = nVar4;
            }
            dVar.n().put("removeContactAsync", fVar2);
            a0 a0VarP7 = dVar.p();
            C1967b c1967b8 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(String.class), bool));
            if (c1967b8 == null) {
                c1967b8 = new C1967b(new P(p026bb.E.b(String.class), true, C1625j.f19639q), a0VarP7);
            }
            C1967b c1967b9 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(String.class), bool));
            if (c1967b9 == null) {
                c1967b9 = new C1967b(new P(p026bb.E.b(String.class), true, k.f19640q), a0VarP7);
            }
            C1967b[] c1967bArr5 = {c1967b8, c1967b9};
            l lVar = new l();
            if (p026bb.n.c(Ma.D.class, cls3)) {
                nVar5 = new U9.l("shareContactAsync", c1967bArr5, lVar);
            } else if (p026bb.n.c(Ma.D.class, cls6)) {
                nVar5 = new U9.h("shareContactAsync", c1967bArr5, lVar);
            } else if (p026bb.n.c(Ma.D.class, cls5)) {
                nVar5 = new U9.i("shareContactAsync", c1967bArr5, lVar);
            } else if (p026bb.n.c(Ma.D.class, cls4)) {
                nVar5 = new U9.j("shareContactAsync", c1967bArr5, lVar);
            } else {
                nVar5 = p026bb.n.c(Ma.D.class, String.class) ? new U9.n("shareContactAsync", c1967bArr5, lVar) : new U9.s("shareContactAsync", c1967bArr5, lVar);
            }
            dVar.n().put("shareContactAsync", nVar5);
            if (p026bb.n.c(cls7, L9.s.class)) {
                fVar3 = new U9.f("writeContactToFileAsync", new C1967b[0], new C0284m());
                cls7 = cls7;
                bool2 = bool3;
            } else {
                a0 a0VarP8 = dVar.p();
                bool2 = bool3;
                C1967b c1967b10 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(cls7), bool2));
                if (c1967b10 == null) {
                    c1967b10 = new C1967b(new P(p026bb.E.b(cls7), false, o.f19644q), a0VarP8);
                }
                C1967b[] c1967bArr6 = {c1967b10};
                p pVar = new p();
                if (p026bb.n.c(String.class, cls3)) {
                    nVar6 = new U9.l("writeContactToFileAsync", c1967bArr6, pVar);
                } else if (p026bb.n.c(String.class, cls6)) {
                    nVar6 = new U9.h("writeContactToFileAsync", c1967bArr6, pVar);
                } else if (p026bb.n.c(String.class, cls5)) {
                    nVar6 = new U9.i("writeContactToFileAsync", c1967bArr6, pVar);
                } else if (p026bb.n.c(String.class, cls4)) {
                    nVar6 = new U9.j("writeContactToFileAsync", c1967bArr6, pVar);
                } else {
                    nVar6 = p026bb.n.c(String.class, String.class) ? new U9.n("writeContactToFileAsync", c1967bArr6, pVar) : new U9.s("writeContactToFileAsync", c1967bArr6, pVar);
                }
                fVar3 = nVar6;
            }
            dVar.n().put("writeContactToFileAsync", fVar3);
            a0 a0VarP9 = dVar.p();
            Boolean bool5 = bool;
            C1967b c1967b11 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(String.class), bool5));
            if (c1967b11 == null) {
                cls2 = String.class;
                c1967b11 = new C1967b(new P(p026bb.E.b(cls2), true, D.f19620q), a0VarP9);
            } else {
                cls2 = String.class;
            }
            C1967b c1967b12 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(cls7), bool5));
            if (c1967b12 == null) {
                c1967b12 = new C1967b(new P(p026bb.E.b(cls7), true, E.f19621q), a0VarP9);
            }
            C1967b c1967b13 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(cls7), bool5));
            if (c1967b13 == null) {
                c1967b13 = new C1967b(new P(p026bb.E.b(cls7), true, F.f19622q), a0VarP9);
            }
            dVar.n().put("presentFormAsync", new U9.f("presentFormAsync", new C1967b[]{c1967b11, c1967b12, c1967b13}, new G()));
            Map mapY2 = dVar.y();
            S9.f fVar6 = S9.f.ON_ACTIVITY_RESULT;
            mapY2.put(fVar6, new S9.e(fVar6, new H()));
            if (p026bb.n.c(L9.s.class, L9.s.class)) {
                fVar4 = new U9.f("presentContactPickerAsync", new C1967b[0], new q());
            } else {
                a0 a0VarP10 = dVar.p();
                C1967b c1967b14 = (C1967b) c1969d.a().get(new Pair(p026bb.E.b(L9.s.class), bool2));
                if (c1967b14 == null) {
                    c1967b14 = new C1967b(new P(p026bb.E.b(L9.s.class), false, r.f19647q), a0VarP10);
                }
                C1967b[] c1967bArr7 = {c1967b14};
                s sVar2 = new s();
                if (p026bb.n.c(Ma.D.class, cls3)) {
                    nVar7 = new U9.l("presentContactPickerAsync", c1967bArr7, sVar2);
                } else if (p026bb.n.c(Ma.D.class, cls6)) {
                    nVar7 = new U9.h("presentContactPickerAsync", c1967bArr7, sVar2);
                } else if (p026bb.n.c(Ma.D.class, cls5)) {
                    nVar7 = new U9.i("presentContactPickerAsync", c1967bArr7, sVar2);
                } else if (p026bb.n.c(Ma.D.class, cls4)) {
                    nVar7 = new U9.j("presentContactPickerAsync", c1967bArr7, sVar2);
                } else {
                    nVar7 = p026bb.n.c(Ma.D.class, cls2) ? new U9.n("presentContactPickerAsync", c1967bArr7, sVar2) : new U9.s("presentContactPickerAsync", c1967bArr7, sVar2);
                }
                fVar4 = nVar7;
            }
            dVar.n().put("presentContactPickerAsync", fVar4);
            return dVar.w();
        } finally {
            p018b3.a.f();
        }
    }
}
