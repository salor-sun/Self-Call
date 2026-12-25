package p289u7;

import android.os.IBinder;
import java.lang.reflect.Field;
import p219p7.AbstractC2807n;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends a.AbstractBinderC0589a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f43504b;

    private b(Object obj) {
        this.f43504b = obj;
    }

    public static Object x(a aVar) {
        if (aVar instanceof b) {
            return ((b) aVar).f43504b;
        }
        IBinder iBinderAsBinder = aVar.asBinder();
        Field[] declaredFields = iBinderAsBinder.getClass().getDeclaredFields();
        Field field = null;
        int i10 = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i10++;
                field = field2;
            }
        }
        if (i10 != 1) {
            int length = declaredFields.length;
            StringBuilder sb2 = new StringBuilder(String.valueOf(length).length() + 53);
            sb2.append("Unexpected number of IObjectWrapper declared fields: ");
            sb2.append(length);
            throw new IllegalArgumentException(sb2.toString());
        }
        AbstractC2807n.f(field);
        if (field.isAccessible()) {
            throw new IllegalArgumentException("IObjectWrapper declared field not private!");
        }
        field.setAccessible(true);
        try {
            return field.get(iBinderAsBinder);
        } catch (IllegalAccessException e10) {
            throw new IllegalArgumentException("Could not access the field in remoteBinder.", e10);
        } catch (NullPointerException e11) {
            throw new IllegalArgumentException("Binder object is null.", e11);
        }
    }

    public static a z(Object obj) {
        return new b(obj);
    }
}
