package Za;

import java.lang.annotation.Annotation;
import p026bb.E;
import p026bb.InterfaceC1947e;
import p026bb.n;
import p125ib.d;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {
    public static final d a(Annotation annotation) {
        n.g(annotation, "<this>");
        Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
        n.f(clsAnnotationType, "annotationType(...)");
        d dVarE = e(clsAnnotationType);
        n.e(dVarE, "null cannot be cast to non-null type kotlin.reflect.KClass<out T of kotlin.jvm.JvmClassMappingKt.<get-annotationClass>>");
        return dVarE;
    }

    public static final Class b(d dVar) {
        n.g(dVar, "<this>");
        Class clsC = ((InterfaceC1947e) dVar).c();
        n.e(clsC, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return clsC;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Class c(d dVar) {
        n.g(dVar, "<this>");
        Class clsC = ((InterfaceC1947e) dVar).c();
        if (!clsC.isPrimitive()) {
            n.e(clsC, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
            return clsC;
        }
        String name = clsC.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (name.equals("double")) {
                    clsC = Double.class;
                }
                break;
            case 104431:
                if (name.equals("int")) {
                    clsC = Integer.class;
                }
                break;
            case 3039496:
                if (name.equals("byte")) {
                    clsC = Byte.class;
                }
                break;
            case 3052374:
                if (name.equals("char")) {
                    clsC = Character.class;
                }
                break;
            case 3327612:
                if (name.equals("long")) {
                    clsC = Long.class;
                }
                break;
            case 3625364:
                if (name.equals("void")) {
                    clsC = Void.class;
                }
                break;
            case 64711720:
                if (name.equals("boolean")) {
                    clsC = Boolean.class;
                }
                break;
            case 97526364:
                if (name.equals("float")) {
                    clsC = Float.class;
                }
                break;
            case 109413500:
                if (name.equals("short")) {
                    clsC = Short.class;
                }
                break;
        }
        n.e(clsC, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
        return clsC;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Class d(d dVar) {
        n.g(dVar, "<this>");
        Class clsC = ((InterfaceC1947e) dVar).c();
        if (clsC.isPrimitive()) {
            n.e(clsC, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaPrimitiveType>>");
            return clsC;
        }
        String name = clsC.getName();
        switch (name.hashCode()) {
            case -2056817302:
                if (name.equals("java.lang.Integer")) {
                    return Integer.TYPE;
                }
                return null;
            case -527879800:
                if (name.equals("java.lang.Float")) {
                    return Float.TYPE;
                }
                return null;
            case -515992664:
                if (name.equals("java.lang.Short")) {
                    return Short.TYPE;
                }
                return null;
            case 155276373:
                if (name.equals("java.lang.Character")) {
                    return Character.TYPE;
                }
                return null;
            case 344809556:
                if (name.equals("java.lang.Boolean")) {
                    return Boolean.TYPE;
                }
                return null;
            case 398507100:
                if (name.equals("java.lang.Byte")) {
                    return Byte.TYPE;
                }
                return null;
            case 398795216:
                if (name.equals("java.lang.Long")) {
                    return Long.TYPE;
                }
                return null;
            case 399092968:
                if (name.equals("java.lang.Void")) {
                    return Void.TYPE;
                }
                return null;
            case 761287205:
                if (name.equals("java.lang.Double")) {
                    return Double.TYPE;
                }
                return null;
            default:
                return null;
        }
    }

    public static final d e(Class cls) {
        n.g(cls, "<this>");
        return E.b(cls);
    }
}
