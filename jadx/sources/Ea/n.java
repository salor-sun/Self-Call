package Ea;

import android.os.Bundle;
import android.os.Parcelable;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f4632a = "expo.modules.quickactions.SHORTCUT";

    public static final String a() {
        return f4632a;
    }

    public static final Bundle b(Map map) {
        Bundle bundle = new Bundle();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (value instanceof Integer) {
                    bundle.putInt(str, ((Number) value).intValue());
                } else if (value instanceof Long) {
                    bundle.putLong(str, ((Number) value).longValue());
                } else if (value instanceof CharSequence) {
                    bundle.putCharSequence(str, (CharSequence) value);
                } else if (value instanceof String) {
                    bundle.putString(str, (String) value);
                } else if (value instanceof Float) {
                    bundle.putFloat(str, ((Number) value).floatValue());
                } else if (value instanceof Double) {
                    bundle.putDouble(str, ((Number) value).doubleValue());
                } else if (value instanceof Boolean) {
                    bundle.putBoolean(str, ((Boolean) value).booleanValue());
                } else if (value instanceof Bundle) {
                    bundle.putBundle(str, (Bundle) value);
                } else if (value instanceof Parcelable) {
                    bundle.putParcelable(str, (Parcelable) value);
                } else {
                    if (!(value instanceof Serializable)) {
                        throw new IllegalArgumentException("Unsupported bundle component (" + value.getClass() + ")");
                    }
                    bundle.putSerializable(str, (Serializable) value);
                }
            }
        }
        return bundle;
    }
}
