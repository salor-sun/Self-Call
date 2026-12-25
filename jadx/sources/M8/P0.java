package M8;

import android.app.Activity;
import dev.hyo.openiap.listener.OpenIapPurchaseErrorListener;
import dev.hyo.openiap.listener.OpenIapPurchaseUpdateListener;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
public interface P0 {
    void a(OpenIapPurchaseErrorListener openIapPurchaseErrorListener);

    Function2 b();

    void c(OpenIapPurchaseErrorListener openIapPurchaseErrorListener);

    Function2 d();

    void e(OpenIapPurchaseUpdateListener openIapPurchaseUpdateListener);

    Function2 f();

    Object g(Activity activity, O o10, Qa.e eVar);

    void h(OpenIapPurchaseUpdateListener openIapPurchaseUpdateListener);

    Object i(Activity activity, C1105k c1105k, Qa.e eVar);

    Object j(E e10, Qa.e eVar);

    Object k(Activity activity, J j10, Qa.e eVar);

    Object l(EnumC1074i enumC1074i, EnumC1123q enumC1123q, Qa.e eVar);

    Q m();

    Object o(EnumC1074i enumC1074i, Qa.e eVar);

    Function1 p();
}
