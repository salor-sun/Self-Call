package expo.modules.kotlin.views;

import L9.x;
import Ma.D;
import Na.O;
import android.content.Context;
import android.view.View;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private L9.p f35063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r f35064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f35065c;

    public t(L9.p pVar, r rVar, String str) {
        p026bb.n.g(pVar, "moduleHolder");
        p026bb.n.g(rVar, "definition");
        this.f35063a = pVar;
        this.f35064b = rVar;
        this.f35065c = str;
    }

    public final View a(Context context) {
        p026bb.n.g(context, "context");
        return this.f35064b.a(context, this.f35063a.g().a());
    }

    public final Map b() {
        String[] strArrA;
        Map mapC = O.c();
        b bVarC = this.f35064b.c();
        if (bVarC != null && (strArrA = bVarC.a()) != null) {
            for (String str : strArrA) {
                mapC.put(S9.j.a(str), O.f(Ma.v.a("registrationName", str)));
            }
        }
        return O.b(mapC);
    }

    public final L9.p c() {
        return this.f35063a;
    }

    public final String d() {
        String str = this.f35065c;
        if (str != null) {
            return str;
        }
        return this.f35063a.h() + "_" + this.f35064b.d();
    }

    public final Map e() {
        return this.f35064b.g();
    }

    public final q f() {
        this.f35064b.i();
        return null;
    }

    public final void g(View view) {
        CodedException unexpectedException;
        CodedException codedException;
        p026bb.n.g(view, "view");
        try {
            Function1 function1E = this.f35064b.e();
            if (function1E != null) {
                function1E.c(view);
            }
        } catch (Throwable th) {
            if (f.a(view)) {
                return;
            }
            if (th instanceof CodedException) {
                codedException = (CodedException) th;
            } else {
                if (th instanceof p053d9.a) {
                    p053d9.a aVar = (p053d9.a) th;
                    String strA = aVar.a();
                    p026bb.n.f(strA, "getCode(...)");
                    unexpectedException = new CodedException(strA, aVar.getMessage(), aVar.getCause());
                } else {
                    unexpectedException = new UnexpectedException(th);
                }
                codedException = unexpectedException;
            }
            L9.e.a().a("❌ '" + view + "' wasn't able to destroy itself", codedException);
            this.f35064b.l(view, codedException);
        }
    }

    public final void h(View view) {
        CodedException unexpectedException;
        CodedException unexpectedException2;
        p026bb.n.g(view, "view");
        Function1 function1F = this.f35064b.f();
        if (function1F != null) {
            try {
                function1F.c(view);
                D d10 = D.f10906a;
            } catch (Throwable th) {
                try {
                    if (th instanceof CodedException) {
                        unexpectedException2 = (CodedException) th;
                    } else if (th instanceof p053d9.a) {
                        String strA = ((p053d9.a) th).a();
                        p026bb.n.f(strA, "getCode(...)");
                        unexpectedException2 = new CodedException(strA, ((p053d9.a) th).getMessage(), ((p053d9.a) th).getCause());
                    } else {
                        unexpectedException2 = new UnexpectedException(th);
                    }
                    throw new T9.v(Za.a.e(view.getClass()), unexpectedException2);
                } catch (Throwable th2) {
                    if (f.a(view)) {
                        return;
                    }
                    if (th2 instanceof CodedException) {
                        unexpectedException = (CodedException) th2;
                    } else if (th2 instanceof p053d9.a) {
                        p053d9.a aVar = (p053d9.a) th2;
                        String strA2 = aVar.a();
                        p026bb.n.f(strA2, "getCode(...)");
                        unexpectedException = new CodedException(strA2, aVar.getMessage(), aVar.getCause());
                    } else {
                        unexpectedException = new UnexpectedException(th2);
                    }
                    L9.e.a().a("❌ Error occurred when invoking 'onViewDidUpdateProps' on '" + view.getClass().getSimpleName() + "'", unexpectedException);
                    this.f35064b.l(view, unexpectedException);
                }
            }
        }
    }

    public final void i(L9.p pVar) {
        p026bb.n.g(pVar, "<set-?>");
        this.f35063a = pVar;
    }

    public final List j(View view, ReadableMap readableMap) {
        CodedException unexpectedException;
        CodedException codedException;
        p026bb.n.g(view, "view");
        p026bb.n.g(readableMap, "propsMap");
        Map mapE = e();
        ArrayList arrayList = new ArrayList();
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            a aVar = (a) mapE.get(strNextKey);
            if (aVar != null) {
                try {
                    Dynamic dynamic = readableMap.getDynamic(strNextKey);
                    x xVarG = this.f35063a.g().g();
                    aVar.c(dynamic, view, xVarG != null ? xVarG.b() : null);
                } catch (Throwable th) {
                    try {
                        if (!f.a(view)) {
                            if (th instanceof CodedException) {
                                codedException = (CodedException) th;
                            } else {
                                if (th instanceof p053d9.a) {
                                    String strA = ((p053d9.a) th).a();
                                    p026bb.n.f(strA, "getCode(...)");
                                    unexpectedException = new CodedException(strA, ((p053d9.a) th).getMessage(), ((p053d9.a) th).getCause());
                                } else {
                                    unexpectedException = new UnexpectedException(th);
                                }
                                codedException = unexpectedException;
                            }
                            L9.e.a().a("❌ Cannot set the '" + d() + "' prop on the '" + view + "'", codedException);
                            this.f35064b.l(view, codedException);
                        }
                    } catch (Throwable th2) {
                        arrayList.add(strNextKey);
                        throw th2;
                    }
                }
                arrayList.add(strNextKey);
            }
        }
        return arrayList;
    }
}
