package expo.modules.interfaces.taskManager;

import Na.AbstractC1199u;
import R8.d;
import android.content.Context;
import android.support.v4.media.session.b;
import com.swmansion.reanimated.BuildConfig;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import p026bb.E;
import p026bb.n;
import p067e9.g;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lexpo/modules/interfaces/taskManager/TaskServiceProviderHelper;", "", "<init>", "()V", "Landroid/content/Context;", "context", "LJ9/a;", "getTaskServiceImpl", "(Landroid/content/Context;)LJ9/a;", "expo-modules-core_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class TaskServiceProviderHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final TaskServiceProviderHelper f34977a = new TaskServiceProviderHelper();

    public static final class a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            p024b9.a aVar = p024b9.a.f27294a;
            return Pa.a.d(Integer.valueOf(aVar.a(E.b(((g) obj2).getClass()).z())), Integer.valueOf(aVar.a(E.b(((g) obj).getClass()).z())));
        }
    }

    private TaskServiceProviderHelper() {
    }

    public final J9.a getTaskServiceImpl(Context context) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        n.g(context, "context");
        Method method = d.class.getMethod("getPackageList", null);
        if (method == null) {
            return null;
        }
        Object objInvoke = method.invoke(null, null);
        List list = objInvoke instanceof List ? (List) objInvoke : null;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof g) {
                arrayList.add(obj);
            }
        }
        List listN0 = AbstractC1199u.N0(arrayList, new a());
        ArrayList arrayList2 = new ArrayList();
        Iterator it = listN0.iterator();
        while (it.hasNext()) {
            it.next();
        }
        b.a(AbstractC1199u.l0(arrayList2));
        return null;
    }
}
