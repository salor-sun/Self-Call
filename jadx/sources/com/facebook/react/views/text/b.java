package com.facebook.react.views.text;

import android.content.Context;
import android.graphics.Rect;
import android.text.Layout;
import android.text.TextPaint;
import android.util.DisplayMetrics;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.swmansion.reanimated.layoutReanimation.Snapshot;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f30661a = new b();

    private b() {
    }

    public static final WritableArray a(CharSequence charSequence, Layout layout, Context context) {
        p026bb.n.g(charSequence, "text");
        p026bb.n.g(layout, "layout");
        p026bb.n.g(context, "context");
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        WritableArray writableArrayCreateArray = Arguments.createArray();
        p026bb.n.f(writableArrayCreateArray, "createArray(...)");
        TextPaint textPaint = new TextPaint(layout.getPaint());
        textPaint.setTextSize(textPaint.getTextSize() * 100.0f);
        Rect rect = new Rect();
        int i10 = 0;
        int i11 = 1;
        textPaint.getTextBounds("T", 0, 1, rect);
        float fHeight = (rect.height() / 100.0f) / displayMetrics.density;
        Rect rect2 = new Rect();
        String str = "x";
        textPaint.getTextBounds("x", 0, 1, rect2);
        float fHeight2 = (rect2.height() / 100.0f) / displayMetrics.density;
        int lineCount = layout.getLineCount();
        while (i10 < lineCount) {
            float lineWidth = (charSequence.length() <= 0 || charSequence.charAt(layout.getLineEnd(i10) - i11) != '\n') ? layout.getLineWidth(i10) : layout.getLineMax(i10);
            Rect rect3 = new Rect();
            layout.getLineBounds(i10, rect3);
            WritableMap writableMapCreateMap = Arguments.createMap();
            p026bb.n.f(writableMapCreateMap, "createMap(...)");
            ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
            readableMapBuilder.put(str, layout.getLineLeft(i10) / displayMetrics.density);
            readableMapBuilder.put("y", rect3.top / displayMetrics.density);
            readableMapBuilder.put(Snapshot.WIDTH, lineWidth / displayMetrics.density);
            readableMapBuilder.put(Snapshot.HEIGHT, rect3.height() / displayMetrics.density);
            readableMapBuilder.put("descender", layout.getLineDescent(i10) / displayMetrics.density);
            readableMapBuilder.put("ascender", (-layout.getLineAscent(i10)) / displayMetrics.density);
            readableMapBuilder.put("baseline", layout.getLineBaseline(i10) / displayMetrics.density);
            readableMapBuilder.put("capHeight", fHeight);
            readableMapBuilder.put("xHeight", fHeight2);
            readableMapBuilder.put("text", charSequence.subSequence(layout.getLineStart(i10), layout.getLineEnd(i10)).toString());
            writableArrayCreateArray.pushMap(writableMapCreateMap);
            i10++;
            str = str;
            lineCount = lineCount;
            i11 = 1;
        }
        return writableArrayCreateArray;
    }
}
