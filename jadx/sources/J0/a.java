package J0;

import G.InterfaceC0838m;
import Na.AbstractC1199u;
import Na.N;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import p026bb.H;
import p026bb.n;
import p111hb.f;
import p111hb.g;
import p308vc.q;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f7754a = new a();

    private a() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean a(Class[] clsArr, Class[] clsArr2) {
        if (clsArr.length == clsArr2.length) {
            ArrayList arrayList = new ArrayList(clsArr.length);
            int length = clsArr.length;
            int i10 = 0;
            int i11 = 0;
            while (true) {
                boolean z10 = true;
                if (i10 >= length) {
                    break;
                }
                Class cls = clsArr[i10];
                int i12 = i11 + 1;
                Class cls2 = clsArr2[i11];
                if (!n.c(Za.a.e(cls), Za.a.e(cls2)) && !cls.isAssignableFrom(cls2)) {
                    z10 = false;
                }
                arrayList.add(Boolean.valueOf(z10));
                i10++;
                i11 = i12;
            }
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (!((Boolean) it.next()).booleanValue()) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    private final int b(int i10, int i11) {
        if (i10 == 0) {
            return 1;
        }
        return (int) Math.ceil(((double) (i10 + i11)) / 10.0d);
    }

    private final int c(int i10) {
        return (int) Math.ceil(((double) i10) / 31.0d);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0041 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x0043 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x002e  */
    private final Method d(Method[] methodArr, String str, Class... clsArr) throws NoSuchMethodException {
        Method method;
        int length = methodArr.length;
        int i10 = 0;
        while (true) {
            method = null;
            if (i10 >= length) {
                break;
            }
            Method method2 = methodArr[i10];
            if (!n.c(str, method2.getName())) {
                if (!q.N(method2.getName(), str + '-', false, 2, null)) {
                    continue;
                } else if (f7754a.a(method2.getParameterTypes(), (Class[]) Arrays.copyOf(clsArr, clsArr.length))) {
                    method = method2;
                    break;
                }
            } else if (f7754a.a(method2.getParameterTypes(), (Class[]) Arrays.copyOf(clsArr, clsArr.length))) {
                method = method2;
                break;
            }
            i10++;
        }
        if (method != null) {
            return method;
        }
        throw new NoSuchMethodException(str + " not found");
    }

    private final Method e(Class cls, String str, Object... objArr) {
        ArrayList arrayList = new ArrayList();
        int length = objArr.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                break;
            }
            Object obj = objArr[i10];
            Class<?> cls2 = obj != null ? obj.getClass() : null;
            if (cls2 != null) {
                arrayList.add(cls2);
            }
            i10++;
        }
        Class[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
        try {
            try {
                int iB = b(clsArr.length, 0);
                Class cls3 = Integer.TYPE;
                f fVarQ = g.q(0, iB);
                ArrayList arrayList2 = new ArrayList(AbstractC1199u.w(fVarQ, 10));
                Iterator it = fVarQ.iterator();
                while (it.hasNext()) {
                    ((N) it).nextInt();
                    arrayList2.add(cls3);
                }
                Class[] clsArr2 = (Class[]) arrayList2.toArray(new Class[0]);
                Method[] declaredMethods = cls.getDeclaredMethods();
                H h10 = new H(3);
                h10.b(clsArr);
                h10.a(InterfaceC0838m.class);
                h10.b(clsArr2);
                return d(declaredMethods, str, (Class[]) h10.d(new Class[h10.c()]));
            } catch (ReflectiveOperationException unused) {
                return null;
            }
        } catch (ReflectiveOperationException unused2) {
            for (Method method : cls.getDeclaredMethods()) {
                if (!n.c(method.getName(), str)) {
                    if (!q.N(method.getName(), str + '-', false, 2, null)) {
                    }
                }
                return method;
            }
            return null;
        }
    }

    private final Object f(Class cls) {
        String name = cls.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (name.equals("double")) {
                    return Double.valueOf(0.0d);
                }
                return null;
            case 104431:
                return !name.equals("int") ? null : 0;
            case 3039496:
                return !name.equals("byte") ? null : (byte) 0;
            case 3052374:
                return !name.equals("char") ? null : (char) 0;
            case 3327612:
                return !name.equals("long") ? null : 0L;
            case 64711720:
                if (name.equals("boolean")) {
                    return Boolean.FALSE;
                }
                return null;
            case 97526364:
                if (name.equals("float")) {
                    return Float.valueOf(0.0f);
                }
                return null;
            case 109413500:
                return !name.equals("short") ? null : (short) 0;
            default:
                return null;
        }
    }

    private final Object h(Method method, Object obj, InterfaceC0838m interfaceC0838m, Object... objArr) {
        Object objF;
        Class<?>[] parameterTypes = method.getParameterTypes();
        int i10 = -1;
        int length = parameterTypes.length - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                if (n.c(parameterTypes[length], InterfaceC0838m.class)) {
                    i10 = length;
                    break;
                }
                if (i11 < 0) {
                    break;
                }
                length = i11;
            }
        }
        int i12 = i10 + 1;
        int iB = b(i10, obj != null ? 1 : 0) + i12;
        int length2 = method.getParameterTypes().length;
        if ((length2 != iB ? c(i10) : 0) + iB != length2) {
            throw new IllegalStateException("params don't add up to total params");
        }
        Object[] objArr2 = new Object[length2];
        int i13 = 0;
        while (i13 < length2) {
            if (i13 >= 0 && i13 < i10) {
                objF = (i13 < 0 || i13 >= objArr.length) ? f7754a.f(method.getParameterTypes()[i13]) : objArr[i13];
            } else if (i13 == i10) {
                objF = interfaceC0838m;
            } else if (i12 <= i13 && i13 < iB) {
                objF = 0;
            } else {
                if (iB > i13 || i13 >= length2) {
                    throw new IllegalStateException("Unexpected index");
                }
                objF = 2097151;
            }
            objArr2[i13] = objF;
            i13++;
        }
        return method.invoke(obj, Arrays.copyOf(objArr2, length2));
    }

    public final void g(String str, String str2, InterfaceC0838m interfaceC0838m, Object... objArr) throws Exception {
        try {
            Class<?> cls = Class.forName(str);
            Method methodE = e(cls, str2, Arrays.copyOf(objArr, objArr.length));
            if (methodE != null) {
                methodE.setAccessible(true);
                if (Modifier.isStatic(methodE.getModifiers())) {
                    h(methodE, null, interfaceC0838m, Arrays.copyOf(objArr, objArr.length));
                    return;
                } else {
                    h(methodE, cls.getConstructor(null).newInstance(null), interfaceC0838m, Arrays.copyOf(objArr, objArr.length));
                    return;
                }
            }
            throw new NoSuchMethodException("Composable " + str + '.' + str2 + " not found");
        } catch (Exception e10) {
            c.a.c(c.f7758a, "Failed to invoke Composable Method '" + str + '.' + str2 + '\'', null, 2, null);
            throw e10;
        }
    }
}
