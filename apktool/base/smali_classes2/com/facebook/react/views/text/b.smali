.class public final Lcom/facebook/react/views/text/b;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lcom/facebook/react/views/text/b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/facebook/react/views/text/b;

    invoke-direct {v0}, Lcom/facebook/react/views/text/b;-><init>()V

    sput-object v0, Lcom/facebook/react/views/text/b;->a:Lcom/facebook/react/views/text/b;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final a(Ljava/lang/CharSequence;Landroid/text/Layout;Landroid/content/Context;)Lcom/facebook/react/bridge/WritableArray;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "text"

    .line 6
    .line 7
    invoke-static {v0, v2}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string v3, "layout"

    .line 11
    .line 12
    invoke-static {v1, v3}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-string v3, "context"

    .line 16
    .line 17
    move-object/from16 v4, p2

    .line 18
    .line 19
    invoke-static {v4, v3}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    invoke-virtual {v3}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createArray()Lcom/facebook/react/bridge/WritableArray;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    const-string v5, "createArray(...)"

    .line 35
    .line 36
    invoke-static {v4, v5}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    new-instance v5, Landroid/text/TextPaint;

    .line 40
    .line 41
    invoke-virtual {v1}, Landroid/text/Layout;->getPaint()Landroid/text/TextPaint;

    .line 42
    .line 43
    .line 44
    move-result-object v6

    .line 45
    invoke-direct {v5, v6}, Landroid/text/TextPaint;-><init>(Landroid/graphics/Paint;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v5}, Landroid/graphics/Paint;->getTextSize()F

    .line 49
    .line 50
    .line 51
    move-result v6

    .line 52
    const/high16 v7, 0x42c80000    # 100.0f

    .line 53
    .line 54
    mul-float/2addr v6, v7

    .line 55
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 56
    .line 57
    .line 58
    new-instance v6, Landroid/graphics/Rect;

    .line 59
    .line 60
    invoke-direct {v6}, Landroid/graphics/Rect;-><init>()V

    .line 61
    .line 62
    .line 63
    const-string v8, "T"

    .line 64
    .line 65
    const/4 v9, 0x0

    .line 66
    const/4 v10, 0x1

    .line 67
    invoke-virtual {v5, v8, v9, v10, v6}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v6}, Landroid/graphics/Rect;->height()I

    .line 71
    .line 72
    .line 73
    move-result v6

    .line 74
    int-to-float v6, v6

    .line 75
    div-float/2addr v6, v7

    .line 76
    iget v8, v3, Landroid/util/DisplayMetrics;->density:F

    .line 77
    .line 78
    div-float/2addr v6, v8

    .line 79
    new-instance v8, Landroid/graphics/Rect;

    .line 80
    .line 81
    invoke-direct {v8}, Landroid/graphics/Rect;-><init>()V

    .line 82
    .line 83
    .line 84
    const-string v11, "x"

    .line 85
    .line 86
    invoke-virtual {v5, v11, v9, v10, v8}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v8}, Landroid/graphics/Rect;->height()I

    .line 90
    .line 91
    .line 92
    move-result v5

    .line 93
    int-to-float v5, v5

    .line 94
    div-float/2addr v5, v7

    .line 95
    iget v7, v3, Landroid/util/DisplayMetrics;->density:F

    .line 96
    .line 97
    div-float/2addr v5, v7

    .line 98
    invoke-virtual {v1}, Landroid/text/Layout;->getLineCount()I

    .line 99
    .line 100
    .line 101
    move-result v7

    .line 102
    :goto_0
    if-ge v9, v7, :cond_1

    .line 103
    .line 104
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 105
    .line 106
    .line 107
    move-result v8

    .line 108
    if-lez v8, :cond_0

    .line 109
    .line 110
    invoke-virtual {v1, v9}, Landroid/text/Layout;->getLineEnd(I)I

    .line 111
    .line 112
    .line 113
    move-result v8

    .line 114
    sub-int/2addr v8, v10

    .line 115
    invoke-interface {v0, v8}, Ljava/lang/CharSequence;->charAt(I)C

    .line 116
    .line 117
    .line 118
    move-result v8

    .line 119
    const/16 v12, 0xa

    .line 120
    .line 121
    if-ne v8, v12, :cond_0

    .line 122
    .line 123
    invoke-virtual {v1, v9}, Landroid/text/Layout;->getLineMax(I)F

    .line 124
    .line 125
    .line 126
    move-result v8

    .line 127
    goto :goto_1

    .line 128
    :cond_0
    invoke-virtual {v1, v9}, Landroid/text/Layout;->getLineWidth(I)F

    .line 129
    .line 130
    .line 131
    move-result v8

    .line 132
    :goto_1
    new-instance v12, Landroid/graphics/Rect;

    .line 133
    .line 134
    invoke-direct {v12}, Landroid/graphics/Rect;-><init>()V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v1, v9, v12}, Landroid/text/Layout;->getLineBounds(ILandroid/graphics/Rect;)I

    .line 138
    .line 139
    .line 140
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    .line 141
    .line 142
    .line 143
    move-result-object v13

    .line 144
    const-string v14, "createMap(...)"

    .line 145
    .line 146
    invoke-static {v13, v14}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    new-instance v14, Lcom/facebook/react/bridge/ReadableMapBuilder;

    .line 150
    .line 151
    invoke-direct {v14, v13}, Lcom/facebook/react/bridge/ReadableMapBuilder;-><init>(Lcom/facebook/react/bridge/WritableMap;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v1, v9}, Landroid/text/Layout;->getLineLeft(I)F

    .line 155
    .line 156
    .line 157
    move-result v15

    .line 158
    iget v10, v3, Landroid/util/DisplayMetrics;->density:F

    .line 159
    .line 160
    div-float/2addr v15, v10

    .line 161
    move v10, v7

    .line 162
    move/from16 v16, v8

    .line 163
    .line 164
    float-to-double v7, v15

    .line 165
    invoke-virtual {v14, v11, v7, v8}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    .line 166
    .line 167
    .line 168
    iget v7, v12, Landroid/graphics/Rect;->top:I

    .line 169
    .line 170
    int-to-float v7, v7

    .line 171
    iget v8, v3, Landroid/util/DisplayMetrics;->density:F

    .line 172
    .line 173
    div-float/2addr v7, v8

    .line 174
    float-to-double v7, v7

    .line 175
    const-string v15, "y"

    .line 176
    .line 177
    invoke-virtual {v14, v15, v7, v8}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    .line 178
    .line 179
    .line 180
    iget v7, v3, Landroid/util/DisplayMetrics;->density:F

    .line 181
    .line 182
    div-float v8, v16, v7

    .line 183
    .line 184
    float-to-double v7, v8

    .line 185
    const-string v15, "width"

    .line 186
    .line 187
    invoke-virtual {v14, v15, v7, v8}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {v12}, Landroid/graphics/Rect;->height()I

    .line 191
    .line 192
    .line 193
    move-result v7

    .line 194
    int-to-float v7, v7

    .line 195
    iget v8, v3, Landroid/util/DisplayMetrics;->density:F

    .line 196
    .line 197
    div-float/2addr v7, v8

    .line 198
    float-to-double v7, v7

    .line 199
    const-string v12, "height"

    .line 200
    .line 201
    invoke-virtual {v14, v12, v7, v8}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    .line 202
    .line 203
    .line 204
    invoke-virtual {v1, v9}, Landroid/text/Layout;->getLineDescent(I)I

    .line 205
    .line 206
    .line 207
    move-result v7

    .line 208
    int-to-float v7, v7

    .line 209
    iget v8, v3, Landroid/util/DisplayMetrics;->density:F

    .line 210
    .line 211
    div-float/2addr v7, v8

    .line 212
    float-to-double v7, v7

    .line 213
    const-string v12, "descender"

    .line 214
    .line 215
    invoke-virtual {v14, v12, v7, v8}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {v1, v9}, Landroid/text/Layout;->getLineAscent(I)I

    .line 219
    .line 220
    .line 221
    move-result v7

    .line 222
    neg-int v7, v7

    .line 223
    int-to-float v7, v7

    .line 224
    iget v8, v3, Landroid/util/DisplayMetrics;->density:F

    .line 225
    .line 226
    div-float/2addr v7, v8

    .line 227
    float-to-double v7, v7

    .line 228
    const-string v12, "ascender"

    .line 229
    .line 230
    invoke-virtual {v14, v12, v7, v8}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    .line 231
    .line 232
    .line 233
    invoke-virtual {v1, v9}, Landroid/text/Layout;->getLineBaseline(I)I

    .line 234
    .line 235
    .line 236
    move-result v7

    .line 237
    int-to-float v7, v7

    .line 238
    iget v8, v3, Landroid/util/DisplayMetrics;->density:F

    .line 239
    .line 240
    div-float/2addr v7, v8

    .line 241
    float-to-double v7, v7

    .line 242
    const-string v12, "baseline"

    .line 243
    .line 244
    invoke-virtual {v14, v12, v7, v8}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    .line 245
    .line 246
    .line 247
    const-string v7, "capHeight"

    .line 248
    .line 249
    move v12, v10

    .line 250
    move-object v8, v11

    .line 251
    float-to-double v10, v6

    .line 252
    invoke-virtual {v14, v7, v10, v11}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    .line 253
    .line 254
    .line 255
    const-string v7, "xHeight"

    .line 256
    .line 257
    float-to-double v10, v5

    .line 258
    invoke-virtual {v14, v7, v10, v11}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    .line 259
    .line 260
    .line 261
    invoke-virtual {v1, v9}, Landroid/text/Layout;->getLineStart(I)I

    .line 262
    .line 263
    .line 264
    move-result v7

    .line 265
    invoke-virtual {v1, v9}, Landroid/text/Layout;->getLineEnd(I)I

    .line 266
    .line 267
    .line 268
    move-result v10

    .line 269
    invoke-interface {v0, v7, v10}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    .line 270
    .line 271
    .line 272
    move-result-object v7

    .line 273
    invoke-virtual {v7}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v7

    .line 277
    invoke-virtual {v14, v2, v7}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 278
    .line 279
    .line 280
    invoke-interface {v4, v13}, Lcom/facebook/react/bridge/WritableArray;->pushMap(Lcom/facebook/react/bridge/ReadableMap;)V

    .line 281
    .line 282
    .line 283
    add-int/lit8 v9, v9, 0x1

    .line 284
    .line 285
    move-object v11, v8

    .line 286
    move v7, v12

    .line 287
    const/4 v10, 0x1

    .line 288
    goto/16 :goto_0

    .line 289
    .line 290
    :cond_1
    return-object v4
.end method
