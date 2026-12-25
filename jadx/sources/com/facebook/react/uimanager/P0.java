package com.facebook.react.uimanager;

import Na.AbstractC1199u;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class P0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final P0 f30124a = new P0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f30125b = {8, 4, 5, 1, 3, 0, 2};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f30126c = {8, 7, 6, 4, 5, 1, 3, 0, 2};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final HashSet f30127d = new HashSet(AbstractC1199u.o("alignSelf", "alignItems", "collapsable", "flex", "flexBasis", "flexDirection", "flexGrow", "rowGap", "columnGap", "gap", "flexShrink", "flexWrap", "justifyContent", "alignContent", "display", "position", "right", "top", "bottom", "left", "start", "end", Snapshot.WIDTH, Snapshot.HEIGHT, "minWidth", "maxWidth", "minHeight", "maxHeight", "margin", "marginVertical", "marginHorizontal", "marginLeft", "marginRight", "marginTop", "marginBottom", "marginStart", "marginEnd", "padding", "paddingVertical", "paddingHorizontal", "paddingLeft", "paddingRight", "paddingTop", "paddingBottom", "paddingStart", "paddingEnd"));

    private P0() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final boolean a(ReadableMap readableMap, String str) {
        ReadableType type;
        p026bb.n.g(readableMap, "map");
        p026bb.n.g(str, "prop");
        if (f30127d.contains(str)) {
            return true;
        }
        if (p026bb.n.c("pointerEvents", str)) {
            String string = readableMap.getString(str);
            return p026bb.n.c("auto", string) || p026bb.n.c("box-none", string);
        }
        switch (str.hashCode()) {
            case -1989576717:
                return str.equals("borderRightColor") && readableMap.getType("borderRightColor") == ReadableType.Number && readableMap.getInt("borderRightColor") == 0;
            case -1971292586:
                if (str.equals("borderRightWidth")) {
                    return readableMap.isNull("borderRightWidth") || readableMap.getDouble("borderRightWidth") == 0.0d;
                }
                return false;
            case -1470826662:
                return str.equals("borderTopColor") && readableMap.getType("borderTopColor") == ReadableType.Number && readableMap.getInt("borderTopColor") == 0;
            case -1452542531:
                if (str.equals("borderTopWidth")) {
                    return readableMap.isNull("borderTopWidth") || readableMap.getDouble("borderTopWidth") == 0.0d;
                }
                return false;
            case -1308858324:
                return str.equals("borderBottomColor") && readableMap.getType("borderBottomColor") == ReadableType.Number && readableMap.getInt("borderBottomColor") == 0;
            case -1290574193:
                if (str.equals("borderBottomWidth")) {
                    return readableMap.isNull("borderBottomWidth") || readableMap.getDouble("borderBottomWidth") == 0.0d;
                }
                return false;
            case -1267206133:
                if (str.equals("opacity")) {
                    return readableMap.isNull("opacity") || readableMap.getDouble("opacity") == 1.0d;
                }
                return false;
            case -242276144:
                return str.equals("borderLeftColor") && readableMap.getType("borderLeftColor") == ReadableType.Number && readableMap.getInt("borderLeftColor") == 0;
            case -223992013:
                if (str.equals("borderLeftWidth")) {
                    return readableMap.isNull("borderLeftWidth") || readableMap.getDouble("borderLeftWidth") == 0.0d;
                }
                return false;
            case 306963138:
                return str.equals("borderBlockStartColor") && readableMap.getType("borderBlockStartColor") == ReadableType.Number && readableMap.getInt("borderBlockStartColor") == 0;
            case 529642498:
                if (str.equals("overflow")) {
                    return readableMap.isNull("overflow") || p026bb.n.c("visible", readableMap.getString("overflow"));
                }
                return false;
            case 684610594:
                return str.equals("borderBlockColor") && readableMap.getType("borderBlockColor") == ReadableType.Number && readableMap.getInt("borderBlockColor") == 0;
            case 741115130:
                if (str.equals("borderWidth")) {
                    return readableMap.isNull("borderWidth") || readableMap.getDouble("borderWidth") == 0.0d;
                }
                return false;
            case 762983977:
                return str.equals("borderBlockEndColor") && readableMap.getType("borderBlockEndColor") == ReadableType.Number && readableMap.getInt("borderBlockEndColor") == 0;
            case 1349188574:
                if (str.equals(Snapshot.BORDER_RADIUS)) {
                    if (!readableMap.hasKey("backgroundColor") || (((type = readableMap.getType("backgroundColor")) != ReadableType.Number || readableMap.getInt("backgroundColor") == 0) && type == ReadableType.Null)) {
                        return !readableMap.hasKey("borderWidth") || readableMap.isNull("borderWidth") || readableMap.getDouble("borderWidth") == 0.0d;
                    }
                    return false;
                }
                return false;
            default:
                return false;
        }
    }
}
