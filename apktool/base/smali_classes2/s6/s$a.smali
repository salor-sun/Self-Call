.class public final Ls6/s$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ls6/s;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ls6/s$a$a;
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ls6/s$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lcom/facebook/react/bridge/ReadableMap;Landroid/content/Context;)Ls6/m;
    .locals 12

    .line 1
    const-string v0, "gradientMap"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "context"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "shape"

    .line 12
    .line 13
    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    const/4 v2, 0x0

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    move-object v1, p1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move-object v1, v2

    .line 23
    :goto_0
    if-eqz v1, :cond_1

    .line 24
    .line 25
    invoke-interface {v1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    sget-object v1, Ls6/s$d;->q:Ls6/s$d$a;

    .line 32
    .line 33
    invoke-virtual {v1, v0}, Ls6/s$d$a;->a(Ljava/lang/String;)Ls6/s$d;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    move-object v0, v2

    .line 39
    :goto_1
    const-string v1, "size"

    .line 40
    .line 41
    invoke-interface {p1, v1}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    if-eqz v3, :cond_2

    .line 46
    .line 47
    move-object v3, p1

    .line 48
    goto :goto_2

    .line 49
    :cond_2
    move-object v3, v2

    .line 50
    :goto_2
    if-eqz v3, :cond_6

    .line 51
    .line 52
    invoke-interface {v3, v1}, Lcom/facebook/react/bridge/ReadableMap;->getType(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableType;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    sget-object v5, Ls6/s$a$a;->a:[I

    .line 57
    .line 58
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 59
    .line 60
    .line 61
    move-result v4

    .line 62
    aget v4, v5, v4

    .line 63
    .line 64
    const/4 v5, 0x1

    .line 65
    if-eq v4, v5, :cond_5

    .line 66
    .line 67
    const/4 v5, 0x2

    .line 68
    if-eq v4, v5, :cond_3

    .line 69
    .line 70
    goto :goto_4

    .line 71
    :cond_3
    invoke-interface {v3, v1}, Lcom/facebook/react/bridge/ReadableMap;->getMap(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableMap;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    if-eqz v1, :cond_6

    .line 76
    .line 77
    const-string v3, "x"

    .line 78
    .line 79
    invoke-interface {v1, v3}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    .line 80
    .line 81
    .line 82
    move-result v4

    .line 83
    const-string v5, "y"

    .line 84
    .line 85
    if-eqz v4, :cond_4

    .line 86
    .line 87
    invoke-interface {v1, v5}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    .line 88
    .line 89
    .line 90
    move-result v4

    .line 91
    if-eqz v4, :cond_4

    .line 92
    .line 93
    goto :goto_3

    .line 94
    :cond_4
    move-object v1, v2

    .line 95
    :goto_3
    if-eqz v1, :cond_6

    .line 96
    .line 97
    sget-object v4, Lcom/facebook/react/uimanager/A;->c:Lcom/facebook/react/uimanager/A$a;

    .line 98
    .line 99
    invoke-interface {v1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getDynamic(Ljava/lang/String;)Lcom/facebook/react/bridge/Dynamic;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    invoke-virtual {v4, v3}, Lcom/facebook/react/uimanager/A$a;->a(Lcom/facebook/react/bridge/Dynamic;)Lcom/facebook/react/uimanager/A;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    invoke-interface {v1, v5}, Lcom/facebook/react/bridge/ReadableMap;->getDynamic(Ljava/lang/String;)Lcom/facebook/react/bridge/Dynamic;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    invoke-virtual {v4, v1}, Lcom/facebook/react/uimanager/A$a;->a(Lcom/facebook/react/bridge/Dynamic;)Lcom/facebook/react/uimanager/A;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    if-eqz v3, :cond_6

    .line 116
    .line 117
    if-eqz v1, :cond_6

    .line 118
    .line 119
    new-instance v4, Ls6/s$b$a;

    .line 120
    .line 121
    invoke-direct {v4, v3, v1}, Ls6/s$b$a;-><init>(Lcom/facebook/react/uimanager/A;Lcom/facebook/react/uimanager/A;)V

    .line 122
    .line 123
    .line 124
    goto :goto_5

    .line 125
    :cond_5
    sget-object v4, Ls6/s$b$c;->r:Ls6/s$b$c$a;

    .line 126
    .line 127
    invoke-interface {v3, v1}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    invoke-virtual {v4, v1}, Ls6/s$b$c$a;->a(Ljava/lang/String;)Ls6/s$b$c;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    if-eqz v1, :cond_6

    .line 136
    .line 137
    new-instance v3, Ls6/s$b$b;

    .line 138
    .line 139
    invoke-direct {v3, v1}, Ls6/s$b$b;-><init>(Ls6/s$b$c;)V

    .line 140
    .line 141
    .line 142
    move-object v4, v3

    .line 143
    goto :goto_5

    .line 144
    :cond_6
    :goto_4
    move-object v4, v2

    .line 145
    :goto_5
    const-string v1, "position"

    .line 146
    .line 147
    invoke-interface {p1, v1}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    .line 148
    .line 149
    .line 150
    move-result v3

    .line 151
    if-eqz v3, :cond_7

    .line 152
    .line 153
    move-object v3, p1

    .line 154
    goto :goto_6

    .line 155
    :cond_7
    move-object v3, v2

    .line 156
    :goto_6
    if-eqz v3, :cond_c

    .line 157
    .line 158
    invoke-interface {v3, v1}, Lcom/facebook/react/bridge/ReadableMap;->getMap(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableMap;

    .line 159
    .line 160
    .line 161
    move-result-object v3

    .line 162
    if-nez v3, :cond_8

    .line 163
    .line 164
    return-object v2

    .line 165
    :cond_8
    const-string v5, "top"

    .line 166
    .line 167
    invoke-interface {v3, v5}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    .line 168
    .line 169
    .line 170
    move-result v6

    .line 171
    if-eqz v6, :cond_9

    .line 172
    .line 173
    invoke-interface {v3, v5}, Lcom/facebook/react/bridge/ReadableMap;->getDynamic(Ljava/lang/String;)Lcom/facebook/react/bridge/Dynamic;

    .line 174
    .line 175
    .line 176
    move-result-object v5

    .line 177
    sget-object v6, Lcom/facebook/react/uimanager/A;->c:Lcom/facebook/react/uimanager/A$a;

    .line 178
    .line 179
    invoke-virtual {v6, v5}, Lcom/facebook/react/uimanager/A$a;->a(Lcom/facebook/react/bridge/Dynamic;)Lcom/facebook/react/uimanager/A;

    .line 180
    .line 181
    .line 182
    move-result-object v5

    .line 183
    move-object v6, v2

    .line 184
    goto :goto_7

    .line 185
    :cond_9
    const-string v5, "bottom"

    .line 186
    .line 187
    invoke-interface {v3, v5}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    .line 188
    .line 189
    .line 190
    move-result v6

    .line 191
    if-eqz v6, :cond_b

    .line 192
    .line 193
    invoke-interface {v3, v5}, Lcom/facebook/react/bridge/ReadableMap;->getDynamic(Ljava/lang/String;)Lcom/facebook/react/bridge/Dynamic;

    .line 194
    .line 195
    .line 196
    move-result-object v5

    .line 197
    sget-object v6, Lcom/facebook/react/uimanager/A;->c:Lcom/facebook/react/uimanager/A$a;

    .line 198
    .line 199
    invoke-virtual {v6, v5}, Lcom/facebook/react/uimanager/A$a;->a(Lcom/facebook/react/bridge/Dynamic;)Lcom/facebook/react/uimanager/A;

    .line 200
    .line 201
    .line 202
    move-result-object v5

    .line 203
    move-object v6, v5

    .line 204
    move-object v5, v2

    .line 205
    :goto_7
    const-string v7, "left"

    .line 206
    .line 207
    invoke-interface {v3, v7}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    .line 208
    .line 209
    .line 210
    move-result v8

    .line 211
    if-eqz v8, :cond_a

    .line 212
    .line 213
    invoke-interface {v3, v7}, Lcom/facebook/react/bridge/ReadableMap;->getDynamic(Ljava/lang/String;)Lcom/facebook/react/bridge/Dynamic;

    .line 214
    .line 215
    .line 216
    move-result-object v3

    .line 217
    sget-object v7, Lcom/facebook/react/uimanager/A;->c:Lcom/facebook/react/uimanager/A$a;

    .line 218
    .line 219
    invoke-virtual {v7, v3}, Lcom/facebook/react/uimanager/A$a;->a(Lcom/facebook/react/bridge/Dynamic;)Lcom/facebook/react/uimanager/A;

    .line 220
    .line 221
    .line 222
    move-result-object v3

    .line 223
    move-object v7, v2

    .line 224
    goto :goto_8

    .line 225
    :cond_a
    const-string v7, "right"

    .line 226
    .line 227
    invoke-interface {v3, v7}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    .line 228
    .line 229
    .line 230
    move-result v8

    .line 231
    if-eqz v8, :cond_b

    .line 232
    .line 233
    invoke-interface {v3, v7}, Lcom/facebook/react/bridge/ReadableMap;->getDynamic(Ljava/lang/String;)Lcom/facebook/react/bridge/Dynamic;

    .line 234
    .line 235
    .line 236
    move-result-object v3

    .line 237
    sget-object v7, Lcom/facebook/react/uimanager/A;->c:Lcom/facebook/react/uimanager/A$a;

    .line 238
    .line 239
    invoke-virtual {v7, v3}, Lcom/facebook/react/uimanager/A$a;->a(Lcom/facebook/react/bridge/Dynamic;)Lcom/facebook/react/uimanager/A;

    .line 240
    .line 241
    .line 242
    move-result-object v3

    .line 243
    move-object v7, v3

    .line 244
    move-object v3, v2

    .line 245
    :goto_8
    new-instance v8, Ls6/s$c;

    .line 246
    .line 247
    invoke-direct {v8, v5, v3, v7, v6}, Ls6/s$c;-><init>(Lcom/facebook/react/uimanager/A;Lcom/facebook/react/uimanager/A;Lcom/facebook/react/uimanager/A;Lcom/facebook/react/uimanager/A;)V

    .line 248
    .line 249
    .line 250
    goto :goto_9

    .line 251
    :cond_b
    return-object v2

    .line 252
    :cond_c
    move-object v8, v2

    .line 253
    :goto_9
    const-string v3, "colorStops"

    .line 254
    .line 255
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    .line 256
    .line 257
    .line 258
    move-result v5

    .line 259
    if-eqz v5, :cond_d

    .line 260
    .line 261
    goto :goto_a

    .line 262
    :cond_d
    move-object p1, v2

    .line 263
    :goto_a
    if-eqz p1, :cond_13

    .line 264
    .line 265
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getArray(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableArray;

    .line 266
    .line 267
    .line 268
    move-result-object p1

    .line 269
    if-nez p1, :cond_e

    .line 270
    .line 271
    return-object v2

    .line 272
    :cond_e
    new-instance v3, Ljava/util/ArrayList;

    .line 273
    .line 274
    invoke-interface {p1}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    .line 275
    .line 276
    .line 277
    move-result v5

    .line 278
    invoke-direct {v3, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 279
    .line 280
    .line 281
    invoke-interface {p1}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    .line 282
    .line 283
    .line 284
    move-result v5

    .line 285
    const/4 v6, 0x0

    .line 286
    :goto_b
    if-ge v6, v5, :cond_14

    .line 287
    .line 288
    invoke-interface {p1, v6}, Lcom/facebook/react/bridge/ReadableArray;->getMap(I)Lcom/facebook/react/bridge/ReadableMap;

    .line 289
    .line 290
    .line 291
    move-result-object v7

    .line 292
    if-nez v7, :cond_f

    .line 293
    .line 294
    goto :goto_e

    .line 295
    :cond_f
    const-string v9, "color"

    .line 296
    .line 297
    invoke-interface {v7, v9}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    .line 298
    .line 299
    .line 300
    move-result v10

    .line 301
    if-eqz v10, :cond_12

    .line 302
    .line 303
    invoke-interface {v7, v9}, Lcom/facebook/react/bridge/ReadableMap;->isNull(Ljava/lang/String;)Z

    .line 304
    .line 305
    .line 306
    move-result v10

    .line 307
    if-eqz v10, :cond_10

    .line 308
    .line 309
    goto :goto_c

    .line 310
    :cond_10
    invoke-interface {v7, v9}, Lcom/facebook/react/bridge/ReadableMap;->getType(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableType;

    .line 311
    .line 312
    .line 313
    move-result-object v10

    .line 314
    sget-object v11, Lcom/facebook/react/bridge/ReadableType;->Map:Lcom/facebook/react/bridge/ReadableType;

    .line 315
    .line 316
    if-ne v10, v11, :cond_11

    .line 317
    .line 318
    invoke-interface {v7, v9}, Lcom/facebook/react/bridge/ReadableMap;->getMap(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableMap;

    .line 319
    .line 320
    .line 321
    move-result-object v9

    .line 322
    invoke-static {v9, p2}, Lcom/facebook/react/bridge/ColorPropConverter;->getColor(Ljava/lang/Object;Landroid/content/Context;)Ljava/lang/Integer;

    .line 323
    .line 324
    .line 325
    move-result-object v9

    .line 326
    goto :goto_d

    .line 327
    :cond_11
    invoke-interface {v7, v9}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    .line 328
    .line 329
    .line 330
    move-result v9

    .line 331
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 332
    .line 333
    .line 334
    move-result-object v9

    .line 335
    goto :goto_d

    .line 336
    :cond_12
    :goto_c
    move-object v9, v2

    .line 337
    :goto_d
    sget-object v10, Lcom/facebook/react/uimanager/A;->c:Lcom/facebook/react/uimanager/A$a;

    .line 338
    .line 339
    invoke-interface {v7, v1}, Lcom/facebook/react/bridge/ReadableMap;->getDynamic(Ljava/lang/String;)Lcom/facebook/react/bridge/Dynamic;

    .line 340
    .line 341
    .line 342
    move-result-object v7

    .line 343
    invoke-virtual {v10, v7}, Lcom/facebook/react/uimanager/A$a;->a(Lcom/facebook/react/bridge/Dynamic;)Lcom/facebook/react/uimanager/A;

    .line 344
    .line 345
    .line 346
    move-result-object v7

    .line 347
    new-instance v10, Ls6/i;

    .line 348
    .line 349
    invoke-direct {v10, v9, v7}, Ls6/i;-><init>(Ljava/lang/Integer;Lcom/facebook/react/uimanager/A;)V

    .line 350
    .line 351
    .line 352
    invoke-virtual {v3, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 353
    .line 354
    .line 355
    :goto_e
    add-int/lit8 v6, v6, 0x1

    .line 356
    .line 357
    goto :goto_b

    .line 358
    :cond_13
    move-object v3, v2

    .line 359
    :cond_14
    if-eqz v0, :cond_15

    .line 360
    .line 361
    if-eqz v4, :cond_15

    .line 362
    .line 363
    if-eqz v8, :cond_15

    .line 364
    .line 365
    if-eqz v3, :cond_15

    .line 366
    .line 367
    new-instance p1, Ls6/s;

    .line 368
    .line 369
    invoke-direct {p1, v0, v4, v8, v3}, Ls6/s;-><init>(Ls6/s$d;Ls6/s$b;Ls6/s$c;Ljava/util/List;)V

    .line 370
    .line 371
    .line 372
    return-object p1

    .line 373
    :cond_15
    return-object v2
.end method
