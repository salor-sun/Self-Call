package p030c1;

import X0.h;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Build;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import p225q.C2880z;
import p225q.f0;

/* JADX INFO: loaded from: classes.dex */
abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final C2880z f27587a = new C2880z(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ExecutorService f27588b = i.a("fonts-androidx", 10, 10000);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Object f27589c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final f0 f27590d = new f0();

    class a implements Callable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f27591a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f27592b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ f f27593c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f27594d;

        a(String str, Context context, f fVar, int i10) {
            this.f27591a = str;
            this.f27592b = context;
            this.f27593c = fVar;
            this.f27594d = i10;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            return g.c(this.f27591a, this.f27592b, X0.g.a(new Object[]{this.f27593c}), this.f27594d);
        }
    }

    class b implements p073f1.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p030c1.a f27595a;

        b(p030c1.a aVar) {
            this.f27595a = aVar;
        }

        @Override // p073f1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            if (eVar == null) {
                eVar = new e(-3);
            }
            this.f27595a.b(eVar);
        }
    }

    class c implements Callable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f27596a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f27597b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f27598c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f27599d;

        c(String str, Context context, List list, int i10) {
            this.f27596a = str;
            this.f27597b = context;
            this.f27598c = list;
            this.f27599d = i10;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            try {
                return g.c(this.f27596a, this.f27597b, this.f27598c, this.f27599d);
            } catch (Throwable unused) {
                return new e(-3);
            }
        }
    }

    class d implements p073f1.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f27600a;

        d(String str) {
            this.f27600a = str;
        }

        @Override // p073f1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            synchronized (g.f27589c) {
                try {
                    f0 f0Var = g.f27590d;
                    ArrayList arrayList = (ArrayList) f0Var.get(this.f27600a);
                    if (arrayList == null) {
                        return;
                    }
                    f0Var.remove(this.f27600a);
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        ((p073f1.a) arrayList.get(i10)).accept(eVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private static String a(List list, int i10) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < list.size(); i11++) {
            sb2.append(((f) list.get(i11)).d());
            sb2.append("-");
            sb2.append(i10);
            if (i11 < list.size() - 1) {
                sb2.append(";");
            }
        }
        return sb2.toString();
    }

    private static int b(h.a aVar) {
        int i10 = 1;
        if (aVar.e() != 0) {
            return aVar.e() != 1 ? -3 : -2;
        }
        h.b[] bVarArrC = aVar.c();
        if (bVarArrC != null && bVarArrC.length != 0) {
            i10 = 0;
            for (h.b bVar : bVarArrC) {
                int iB = bVar.b();
                if (iB != 0) {
                    if (iB < 0) {
                        return -3;
                    }
                    return iB;
                }
            }
        }
        return i10;
    }

    static e c(String str, Context context, List list, int i10) {
        p018b3.a.c("getFontSync");
        try {
            C2880z c2880z = f27587a;
            Typeface typeface = (Typeface) c2880z.c(str);
            if (typeface != null) {
                e eVar = new e(typeface);
                p018b3.a.f();
                return eVar;
            }
            try {
                h.a aVarE = p030c1.e.e(context, list, null);
                int iB = b(aVarE);
                if (iB != 0) {
                    e eVar2 = new e(iB);
                    p018b3.a.f();
                    return eVar2;
                }
                Typeface typefaceB = (!aVarE.f() || Build.VERSION.SDK_INT < 29) ? h.b(context, null, aVarE.c(), i10) : h.c(context, null, aVarE.d(), i10);
                if (typefaceB == null) {
                    e eVar3 = new e(-3);
                    p018b3.a.f();
                    return eVar3;
                }
                c2880z.d(str, typefaceB);
                e eVar4 = new e(typefaceB);
                p018b3.a.f();
                return eVar4;
            } catch (PackageManager.NameNotFoundException unused) {
                e eVar5 = new e(-1);
                p018b3.a.f();
                return eVar5;
            }
        } catch (Throwable th) {
            p018b3.a.f();
            throw th;
        }
    }

    static Typeface d(Context context, List list, int i10, Executor executor, p030c1.a aVar) {
        String strA = a(list, i10);
        Typeface typeface = (Typeface) f27587a.c(strA);
        if (typeface != null) {
            aVar.b(new e(typeface));
            return typeface;
        }
        b bVar = new b(aVar);
        synchronized (f27589c) {
            try {
                f0 f0Var = f27590d;
                ArrayList arrayList = (ArrayList) f0Var.get(strA);
                if (arrayList != null) {
                    arrayList.add(bVar);
                    return null;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(bVar);
                f0Var.put(strA, arrayList2);
                c cVar = new c(strA, context, list, i10);
                if (executor == null) {
                    executor = f27588b;
                }
                i.c(executor, cVar, new d(strA));
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static Typeface e(Context context, f fVar, p030c1.a aVar, int i10, int i11) {
        String strA = a(X0.g.a(new Object[]{fVar}), i10);
        Typeface typeface = (Typeface) f27587a.c(strA);
        if (typeface != null) {
            aVar.b(new e(typeface));
            return typeface;
        }
        if (i11 == -1) {
            e eVarC = c(strA, context, X0.g.a(new Object[]{fVar}), i10);
            aVar.b(eVarC);
            return eVarC.f27601a;
        }
        try {
            e eVar = (e) i.d(f27588b, new a(strA, context, fVar, i10), i11);
            aVar.b(eVar);
            return eVar.f27601a;
        } catch (InterruptedException unused) {
            aVar.b(new e(-3));
            return null;
        }
    }

    static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Typeface f27601a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f27602b;

        e(int i10) {
            this.f27601a = null;
            this.f27602b = i10;
        }

        boolean a() {
            return this.f27602b == 0;
        }

        e(Typeface typeface) {
            this.f27601a = typeface;
            this.f27602b = 0;
        }
    }
}
