package androidx.compose.ui.platform;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import p296v0.C3034a;
import p296v0.C3040g;

/* JADX INFO: loaded from: classes.dex */
public abstract class U0 {
    public static final S0 a(List list, int i10) {
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (((S0) list.get(i11)).d() == i10) {
                return (S0) list.get(i11);
            }
        }
        return null;
    }

    public static final Float b(p296v0.l lVar) {
        Function1 function1;
        ArrayList arrayList = new ArrayList();
        C3034a c3034a = (C3034a) p296v0.m.a(lVar, p296v0.k.f44418a.h());
        if (c3034a == null || (function1 = (Function1) c3034a.a()) == null || !((Boolean) function1.c(arrayList)).booleanValue()) {
            return null;
        }
        return (Float) arrayList.get(0);
    }

    public static final p338y0.N0 c(p296v0.l lVar) {
        Function1 function1;
        ArrayList arrayList = new ArrayList();
        C3034a c3034a = (C3034a) p296v0.m.a(lVar, p296v0.k.f44418a.i());
        if (c3034a == null || (function1 = (Function1) c3034a.a()) == null || !((Boolean) function1.c(arrayList)).booleanValue()) {
            return null;
        }
        return (p338y0.N0) arrayList.get(0);
    }

    public static final View d(W w10, int i10) {
        Object next;
        Iterator<T> it = w10.getLayoutNodeToHolder().entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((p198o0.I) ((Map.Entry) next).getKey()).w() != i10);
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            android.support.v4.media.session.b.a(entry.getValue());
        }
        return null;
    }

    public static final String e(int i10) {
        C3040g.a aVar = C3040g.f44400b;
        if (C3040g.m(i10, aVar.a())) {
            return "android.widget.Button";
        }
        if (C3040g.m(i10, aVar.c())) {
            return "android.widget.CheckBox";
        }
        if (C3040g.m(i10, aVar.f())) {
            return "android.widget.RadioButton";
        }
        if (C3040g.m(i10, aVar.e())) {
            return "android.widget.ImageView";
        }
        if (C3040g.m(i10, aVar.d())) {
            return "android.widget.Spinner";
        }
        if (C3040g.m(i10, aVar.i())) {
            return "android.widget.NumberPicker";
        }
        return null;
    }
}
