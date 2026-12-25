.class public final Lu8/e;
.super LW9/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lu8/e$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u0000 \u00052\u00020\u0001:\u0001\u000bB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0008\u0010\t\u00a8\u0006\u000c"
    }
    d2 = {
        "Lu8/e;",
        "LW9/c;",
        "<init>",
        "()V",
        "LW9/e;",
        "d",
        "()LW9/e;",
        "Landroid/content/Context;",
        "o",
        "()Landroid/content/Context;",
        "context",
        "a",
        "call-engine_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final d:Lu8/e$a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lu8/e$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lu8/e$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lu8/e;->d:Lu8/e$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LW9/c;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic n(Lu8/e;)Landroid/content/Context;
    .locals 0

    .line 1
    invoke-direct {p0}, Lu8/e;->o()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final o()Landroid/content/Context;
    .locals 1

    .line 1
    invoke-virtual {p0}, LW9/c;->a()LL9/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LL9/c;->y()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    new-instance v0, LT9/k;

    .line 13
    .line 14
    invoke-direct {v0}, LT9/k;-><init>()V

    .line 15
    .line 16
    .line 17
    throw v0
.end method


# virtual methods
.method public d()LW9/e;
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-class v0, LMa/D;

    .line 4
    .line 5
    const-class v2, Ljava/lang/String;

    .line 6
    .line 7
    const-class v3, Ljava/lang/Boolean;

    .line 8
    .line 9
    const-class v4, Ljava/lang/Object;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object v5

    .line 15
    new-instance v6, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v5, ".ModuleDefinition"

    .line 24
    .line 25
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    new-instance v6, Ljava/lang/StringBuilder;

    .line 33
    .line 34
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 35
    .line 36
    .line 37
    const-string v7, "["

    .line 38
    .line 39
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string v7, "ExpoModulesCore"

    .line 43
    .line 44
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string v7, "] "

    .line 48
    .line 49
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v5

    .line 59
    invoke-static {v5}, Lb3/a;->c(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    :try_start_0
    new-instance v5, LW9/d;

    .line 63
    .line 64
    invoke-direct {v5, v1}, LW9/d;-><init>(LW9/c;)V

    .line 65
    .line 66
    .line 67
    const-string v6, "CallEngine"

    .line 68
    .line 69
    invoke-virtual {v5, v6}, LW9/a;->u(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    const-string v6, "onScheduledCallsChanged"

    .line 73
    .line 74
    filled-new-array {v6}, [Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v6

    .line 78
    invoke-virtual {v5, v6}, LX9/g;->g([Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v5}, LW9/a;->y()Ljava/util/Map;

    .line 82
    .line 83
    .line 84
    move-result-object v6

    .line 85
    sget-object v7, LS9/f;->q:LS9/f;

    .line 86
    .line 87
    new-instance v8, LS9/a;

    .line 88
    .line 89
    new-instance v9, Lu8/e$H;

    .line 90
    .line 91
    invoke-direct {v9, v1}, Lu8/e$H;-><init>(Lu8/e;)V

    .line 92
    .line 93
    .line 94
    invoke-direct {v8, v7, v9}, LS9/a;-><init>(LS9/f;Lab/a;)V

    .line 95
    .line 96
    .line 97
    invoke-interface {v6, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v5}, LW9/a;->y()Ljava/util/Map;

    .line 101
    .line 102
    .line 103
    move-result-object v6

    .line 104
    sget-object v7, LS9/f;->r:LS9/f;

    .line 105
    .line 106
    new-instance v8, LS9/a;

    .line 107
    .line 108
    new-instance v9, Lu8/e$I;

    .line 109
    .line 110
    invoke-direct {v9}, Lu8/e$I;-><init>()V

    .line 111
    .line 112
    .line 113
    invoke-direct {v8, v7, v9}, LS9/a;-><init>(LS9/f;Lab/a;)V

    .line 114
    .line 115
    .line 116
    invoke-interface {v6, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    const-string v6, "scheduleCall"

    .line 120
    .line 121
    new-instance v7, LU9/r;

    .line 122
    .line 123
    invoke-virtual {v5}, LX9/g;->p()Lca/a0;

    .line 124
    .line 125
    .line 126
    move-result-object v8

    .line 127
    sget-object v9, Lca/d;->a:Lca/d;

    .line 128
    .line 129
    new-instance v10, Lkotlin/Pair;

    .line 130
    .line 131
    invoke-static {v2}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 132
    .line 133
    .line 134
    move-result-object v11

    .line 135
    sget-object v12, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 136
    .line 137
    invoke-direct {v10, v11, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v9}, Lca/d;->a()Ljava/util/Map;

    .line 141
    .line 142
    .line 143
    move-result-object v11

    .line 144
    invoke-interface {v11, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v10

    .line 148
    check-cast v10, Lca/b;

    .line 149
    .line 150
    const/4 v11, 0x0

    .line 151
    if-nez v10, :cond_0

    .line 152
    .line 153
    sget-object v10, Lu8/e$l;->q:Lu8/e$l;

    .line 154
    .line 155
    new-instance v13, Lca/b;

    .line 156
    .line 157
    new-instance v14, Lca/P;

    .line 158
    .line 159
    invoke-static {v2}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 160
    .line 161
    .line 162
    move-result-object v15

    .line 163
    invoke-direct {v14, v15, v11, v10}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    .line 164
    .line 165
    .line 166
    invoke-direct {v13, v14, v8}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    .line 167
    .line 168
    .line 169
    move-object v10, v13

    .line 170
    goto :goto_0

    .line 171
    :catchall_0
    move-exception v0

    .line 172
    goto/16 :goto_2

    .line 173
    .line 174
    :cond_0
    :goto_0
    filled-new-array {v10}, [Lca/b;

    .line 175
    .line 176
    .line 177
    move-result-object v8

    .line 178
    sget-object v10, Lca/Y;->a:Lca/Y;

    .line 179
    .line 180
    invoke-virtual {v10}, Lca/Y;->a()Ljava/util/Map;

    .line 181
    .line 182
    .line 183
    move-result-object v13

    .line 184
    invoke-static {v0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 185
    .line 186
    .line 187
    move-result-object v14

    .line 188
    invoke-interface {v13, v14}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v13

    .line 192
    check-cast v13, Lca/X;

    .line 193
    .line 194
    if-nez v13, :cond_1

    .line 195
    .line 196
    new-instance v13, Lca/X;

    .line 197
    .line 198
    invoke-static {v0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 199
    .line 200
    .line 201
    move-result-object v14

    .line 202
    invoke-direct {v13, v14}, Lca/X;-><init>(Lib/d;)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v10}, Lca/Y;->a()Ljava/util/Map;

    .line 206
    .line 207
    .line 208
    move-result-object v14

    .line 209
    invoke-static {v0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 210
    .line 211
    .line 212
    move-result-object v15

    .line 213
    invoke-interface {v14, v15, v13}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    :cond_1
    new-instance v14, Lu8/e$m;

    .line 217
    .line 218
    invoke-direct {v14, v1}, Lu8/e$m;-><init>(Lu8/e;)V

    .line 219
    .line 220
    .line 221
    invoke-direct {v7, v6, v8, v13, v14}, LU9/r;-><init>(Ljava/lang/String;[Lca/b;Lca/X;Lkotlin/jvm/functions/Function1;)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {v5}, LX9/g;->s()Ljava/util/Map;

    .line 225
    .line 226
    .line 227
    move-result-object v8

    .line 228
    invoke-interface {v8, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    const-string v6, "cancelCall"

    .line 232
    .line 233
    new-instance v7, LU9/r;

    .line 234
    .line 235
    invoke-virtual {v5}, LX9/g;->p()Lca/a0;

    .line 236
    .line 237
    .line 238
    move-result-object v8

    .line 239
    new-instance v13, Lkotlin/Pair;

    .line 240
    .line 241
    invoke-static {v2}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 242
    .line 243
    .line 244
    move-result-object v14

    .line 245
    invoke-direct {v13, v14, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 246
    .line 247
    .line 248
    invoke-virtual {v9}, Lca/d;->a()Ljava/util/Map;

    .line 249
    .line 250
    .line 251
    move-result-object v14

    .line 252
    invoke-interface {v14, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 253
    .line 254
    .line 255
    move-result-object v13

    .line 256
    check-cast v13, Lca/b;

    .line 257
    .line 258
    if-nez v13, :cond_2

    .line 259
    .line 260
    sget-object v13, Lu8/e$n;->q:Lu8/e$n;

    .line 261
    .line 262
    new-instance v14, Lca/b;

    .line 263
    .line 264
    new-instance v15, Lca/P;

    .line 265
    .line 266
    move-object/from16 v16, v0

    .line 267
    .line 268
    invoke-static {v2}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 269
    .line 270
    .line 271
    move-result-object v0

    .line 272
    invoke-direct {v15, v0, v11, v13}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    .line 273
    .line 274
    .line 275
    invoke-direct {v14, v15, v8}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    .line 276
    .line 277
    .line 278
    move-object v13, v14

    .line 279
    goto :goto_1

    .line 280
    :cond_2
    move-object/from16 v16, v0

    .line 281
    .line 282
    :goto_1
    filled-new-array {v13}, [Lca/b;

    .line 283
    .line 284
    .line 285
    move-result-object v0

    .line 286
    invoke-virtual {v10}, Lca/Y;->a()Ljava/util/Map;

    .line 287
    .line 288
    .line 289
    move-result-object v8

    .line 290
    invoke-static/range {v16 .. v16}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 291
    .line 292
    .line 293
    move-result-object v13

    .line 294
    invoke-interface {v8, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 295
    .line 296
    .line 297
    move-result-object v8

    .line 298
    check-cast v8, Lca/X;

    .line 299
    .line 300
    if-nez v8, :cond_3

    .line 301
    .line 302
    new-instance v8, Lca/X;

    .line 303
    .line 304
    invoke-static/range {v16 .. v16}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 305
    .line 306
    .line 307
    move-result-object v13

    .line 308
    invoke-direct {v8, v13}, Lca/X;-><init>(Lib/d;)V

    .line 309
    .line 310
    .line 311
    invoke-virtual {v10}, Lca/Y;->a()Ljava/util/Map;

    .line 312
    .line 313
    .line 314
    move-result-object v13

    .line 315
    invoke-static/range {v16 .. v16}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 316
    .line 317
    .line 318
    move-result-object v14

    .line 319
    invoke-interface {v13, v14, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 320
    .line 321
    .line 322
    :cond_3
    new-instance v13, Lu8/e$o;

    .line 323
    .line 324
    invoke-direct {v13, v1}, Lu8/e$o;-><init>(Lu8/e;)V

    .line 325
    .line 326
    .line 327
    invoke-direct {v7, v6, v0, v8, v13}, LU9/r;-><init>(Ljava/lang/String;[Lca/b;Lca/X;Lkotlin/jvm/functions/Function1;)V

    .line 328
    .line 329
    .line 330
    invoke-virtual {v5}, LX9/g;->s()Ljava/util/Map;

    .line 331
    .line 332
    .line 333
    move-result-object v0

    .line 334
    invoke-interface {v0, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 335
    .line 336
    .line 337
    const-string v0, "cancelAllCalls"

    .line 338
    .line 339
    new-instance v6, LU9/r;

    .line 340
    .line 341
    new-array v7, v11, [Lca/b;

    .line 342
    .line 343
    invoke-virtual {v10}, Lca/Y;->a()Ljava/util/Map;

    .line 344
    .line 345
    .line 346
    move-result-object v8

    .line 347
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 348
    .line 349
    .line 350
    move-result-object v13

    .line 351
    invoke-interface {v8, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 352
    .line 353
    .line 354
    move-result-object v8

    .line 355
    check-cast v8, Lca/X;

    .line 356
    .line 357
    if-nez v8, :cond_4

    .line 358
    .line 359
    new-instance v8, Lca/X;

    .line 360
    .line 361
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 362
    .line 363
    .line 364
    move-result-object v13

    .line 365
    invoke-direct {v8, v13}, Lca/X;-><init>(Lib/d;)V

    .line 366
    .line 367
    .line 368
    invoke-virtual {v10}, Lca/Y;->a()Ljava/util/Map;

    .line 369
    .line 370
    .line 371
    move-result-object v13

    .line 372
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 373
    .line 374
    .line 375
    move-result-object v14

    .line 376
    invoke-interface {v13, v14, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 377
    .line 378
    .line 379
    :cond_4
    new-instance v13, Lu8/e$y;

    .line 380
    .line 381
    invoke-direct {v13, v1}, Lu8/e$y;-><init>(Lu8/e;)V

    .line 382
    .line 383
    .line 384
    invoke-direct {v6, v0, v7, v8, v13}, LU9/r;-><init>(Ljava/lang/String;[Lca/b;Lca/X;Lkotlin/jvm/functions/Function1;)V

    .line 385
    .line 386
    .line 387
    invoke-virtual {v5}, LX9/g;->s()Ljava/util/Map;

    .line 388
    .line 389
    .line 390
    move-result-object v7

    .line 391
    invoke-interface {v7, v0, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 392
    .line 393
    .line 394
    const-string v0, "getScheduledCalls"

    .line 395
    .line 396
    new-instance v6, LU9/r;

    .line 397
    .line 398
    new-array v7, v11, [Lca/b;

    .line 399
    .line 400
    invoke-virtual {v10}, Lca/Y;->a()Ljava/util/Map;

    .line 401
    .line 402
    .line 403
    move-result-object v8

    .line 404
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 405
    .line 406
    .line 407
    move-result-object v13

    .line 408
    invoke-interface {v8, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 409
    .line 410
    .line 411
    move-result-object v8

    .line 412
    check-cast v8, Lca/X;

    .line 413
    .line 414
    if-nez v8, :cond_5

    .line 415
    .line 416
    new-instance v8, Lca/X;

    .line 417
    .line 418
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 419
    .line 420
    .line 421
    move-result-object v13

    .line 422
    invoke-direct {v8, v13}, Lca/X;-><init>(Lib/d;)V

    .line 423
    .line 424
    .line 425
    invoke-virtual {v10}, Lca/Y;->a()Ljava/util/Map;

    .line 426
    .line 427
    .line 428
    move-result-object v13

    .line 429
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 430
    .line 431
    .line 432
    move-result-object v14

    .line 433
    invoke-interface {v13, v14, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 434
    .line 435
    .line 436
    :cond_5
    new-instance v13, Lu8/e$z;

    .line 437
    .line 438
    invoke-direct {v13, v1}, Lu8/e$z;-><init>(Lu8/e;)V

    .line 439
    .line 440
    .line 441
    invoke-direct {v6, v0, v7, v8, v13}, LU9/r;-><init>(Ljava/lang/String;[Lca/b;Lca/X;Lkotlin/jvm/functions/Function1;)V

    .line 442
    .line 443
    .line 444
    invoke-virtual {v5}, LX9/g;->s()Ljava/util/Map;

    .line 445
    .line 446
    .line 447
    move-result-object v7

    .line 448
    invoke-interface {v7, v0, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 449
    .line 450
    .line 451
    const-string v0, "drainFiredCalls"

    .line 452
    .line 453
    new-instance v6, LU9/r;

    .line 454
    .line 455
    new-array v7, v11, [Lca/b;

    .line 456
    .line 457
    invoke-virtual {v10}, Lca/Y;->a()Ljava/util/Map;

    .line 458
    .line 459
    .line 460
    move-result-object v8

    .line 461
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 462
    .line 463
    .line 464
    move-result-object v13

    .line 465
    invoke-interface {v8, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 466
    .line 467
    .line 468
    move-result-object v8

    .line 469
    check-cast v8, Lca/X;

    .line 470
    .line 471
    if-nez v8, :cond_6

    .line 472
    .line 473
    new-instance v8, Lca/X;

    .line 474
    .line 475
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 476
    .line 477
    .line 478
    move-result-object v13

    .line 479
    invoke-direct {v8, v13}, Lca/X;-><init>(Lib/d;)V

    .line 480
    .line 481
    .line 482
    invoke-virtual {v10}, Lca/Y;->a()Ljava/util/Map;

    .line 483
    .line 484
    .line 485
    move-result-object v13

    .line 486
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 487
    .line 488
    .line 489
    move-result-object v14

    .line 490
    invoke-interface {v13, v14, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 491
    .line 492
    .line 493
    :cond_6
    new-instance v13, Lu8/e$A;

    .line 494
    .line 495
    invoke-direct {v13, v1}, Lu8/e$A;-><init>(Lu8/e;)V

    .line 496
    .line 497
    .line 498
    invoke-direct {v6, v0, v7, v8, v13}, LU9/r;-><init>(Ljava/lang/String;[Lca/b;Lca/X;Lkotlin/jvm/functions/Function1;)V

    .line 499
    .line 500
    .line 501
    invoke-virtual {v5}, LX9/g;->s()Ljava/util/Map;

    .line 502
    .line 503
    .line 504
    move-result-object v7

    .line 505
    invoke-interface {v7, v0, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 506
    .line 507
    .line 508
    const-string v0, "canScheduleExactAlarms"

    .line 509
    .line 510
    new-instance v6, LU9/r;

    .line 511
    .line 512
    new-array v7, v11, [Lca/b;

    .line 513
    .line 514
    invoke-virtual {v10}, Lca/Y;->a()Ljava/util/Map;

    .line 515
    .line 516
    .line 517
    move-result-object v8

    .line 518
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 519
    .line 520
    .line 521
    move-result-object v13

    .line 522
    invoke-interface {v8, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 523
    .line 524
    .line 525
    move-result-object v8

    .line 526
    check-cast v8, Lca/X;

    .line 527
    .line 528
    if-nez v8, :cond_7

    .line 529
    .line 530
    new-instance v8, Lca/X;

    .line 531
    .line 532
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 533
    .line 534
    .line 535
    move-result-object v13

    .line 536
    invoke-direct {v8, v13}, Lca/X;-><init>(Lib/d;)V

    .line 537
    .line 538
    .line 539
    invoke-virtual {v10}, Lca/Y;->a()Ljava/util/Map;

    .line 540
    .line 541
    .line 542
    move-result-object v13

    .line 543
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 544
    .line 545
    .line 546
    move-result-object v14

    .line 547
    invoke-interface {v13, v14, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 548
    .line 549
    .line 550
    :cond_7
    new-instance v13, Lu8/e$B;

    .line 551
    .line 552
    invoke-direct {v13, v1}, Lu8/e$B;-><init>(Lu8/e;)V

    .line 553
    .line 554
    .line 555
    invoke-direct {v6, v0, v7, v8, v13}, LU9/r;-><init>(Ljava/lang/String;[Lca/b;Lca/X;Lkotlin/jvm/functions/Function1;)V

    .line 556
    .line 557
    .line 558
    invoke-virtual {v5}, LX9/g;->s()Ljava/util/Map;

    .line 559
    .line 560
    .line 561
    move-result-object v7

    .line 562
    invoke-interface {v7, v0, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 563
    .line 564
    .line 565
    const-string v0, "ringNow"

    .line 566
    .line 567
    new-instance v6, LU9/r;

    .line 568
    .line 569
    invoke-virtual {v5}, LX9/g;->p()Lca/a0;

    .line 570
    .line 571
    .line 572
    move-result-object v7

    .line 573
    new-instance v8, Lkotlin/Pair;

    .line 574
    .line 575
    invoke-static {v2}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 576
    .line 577
    .line 578
    move-result-object v13

    .line 579
    invoke-direct {v8, v13, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 580
    .line 581
    .line 582
    invoke-virtual {v9}, Lca/d;->a()Ljava/util/Map;

    .line 583
    .line 584
    .line 585
    move-result-object v13

    .line 586
    invoke-interface {v13, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 587
    .line 588
    .line 589
    move-result-object v8

    .line 590
    check-cast v8, Lca/b;

    .line 591
    .line 592
    if-nez v8, :cond_8

    .line 593
    .line 594
    sget-object v8, Lu8/e$p;->q:Lu8/e$p;

    .line 595
    .line 596
    new-instance v13, Lca/b;

    .line 597
    .line 598
    new-instance v14, Lca/P;

    .line 599
    .line 600
    invoke-static {v2}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 601
    .line 602
    .line 603
    move-result-object v15

    .line 604
    invoke-direct {v14, v15, v11, v8}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    .line 605
    .line 606
    .line 607
    invoke-direct {v13, v14, v7}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    .line 608
    .line 609
    .line 610
    move-object v8, v13

    .line 611
    :cond_8
    filled-new-array {v8}, [Lca/b;

    .line 612
    .line 613
    .line 614
    move-result-object v7

    .line 615
    invoke-virtual {v10}, Lca/Y;->a()Ljava/util/Map;

    .line 616
    .line 617
    .line 618
    move-result-object v8

    .line 619
    invoke-static {v3}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 620
    .line 621
    .line 622
    move-result-object v13

    .line 623
    invoke-interface {v8, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 624
    .line 625
    .line 626
    move-result-object v8

    .line 627
    check-cast v8, Lca/X;

    .line 628
    .line 629
    if-nez v8, :cond_9

    .line 630
    .line 631
    new-instance v8, Lca/X;

    .line 632
    .line 633
    invoke-static {v3}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 634
    .line 635
    .line 636
    move-result-object v13

    .line 637
    invoke-direct {v8, v13}, Lca/X;-><init>(Lib/d;)V

    .line 638
    .line 639
    .line 640
    invoke-virtual {v10}, Lca/Y;->a()Ljava/util/Map;

    .line 641
    .line 642
    .line 643
    move-result-object v13

    .line 644
    invoke-static {v3}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 645
    .line 646
    .line 647
    move-result-object v14

    .line 648
    invoke-interface {v13, v14, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 649
    .line 650
    .line 651
    :cond_9
    new-instance v13, Lu8/e$q;

    .line 652
    .line 653
    invoke-direct {v13, v1}, Lu8/e$q;-><init>(Lu8/e;)V

    .line 654
    .line 655
    .line 656
    invoke-direct {v6, v0, v7, v8, v13}, LU9/r;-><init>(Ljava/lang/String;[Lca/b;Lca/X;Lkotlin/jvm/functions/Function1;)V

    .line 657
    .line 658
    .line 659
    invoke-virtual {v5}, LX9/g;->s()Ljava/util/Map;

    .line 660
    .line 661
    .line 662
    move-result-object v7

    .line 663
    invoke-interface {v7, v0, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 664
    .line 665
    .line 666
    const-string v0, "isPaused"

    .line 667
    .line 668
    new-instance v6, LU9/r;

    .line 669
    .line 670
    new-array v7, v11, [Lca/b;

    .line 671
    .line 672
    invoke-virtual {v10}, Lca/Y;->a()Ljava/util/Map;

    .line 673
    .line 674
    .line 675
    move-result-object v8

    .line 676
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 677
    .line 678
    .line 679
    move-result-object v13

    .line 680
    invoke-interface {v8, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 681
    .line 682
    .line 683
    move-result-object v8

    .line 684
    check-cast v8, Lca/X;

    .line 685
    .line 686
    if-nez v8, :cond_a

    .line 687
    .line 688
    new-instance v8, Lca/X;

    .line 689
    .line 690
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 691
    .line 692
    .line 693
    move-result-object v13

    .line 694
    invoke-direct {v8, v13}, Lca/X;-><init>(Lib/d;)V

    .line 695
    .line 696
    .line 697
    invoke-virtual {v10}, Lca/Y;->a()Ljava/util/Map;

    .line 698
    .line 699
    .line 700
    move-result-object v13

    .line 701
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 702
    .line 703
    .line 704
    move-result-object v14

    .line 705
    invoke-interface {v13, v14, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 706
    .line 707
    .line 708
    :cond_a
    new-instance v13, Lu8/e$C;

    .line 709
    .line 710
    invoke-direct {v13, v1}, Lu8/e$C;-><init>(Lu8/e;)V

    .line 711
    .line 712
    .line 713
    invoke-direct {v6, v0, v7, v8, v13}, LU9/r;-><init>(Ljava/lang/String;[Lca/b;Lca/X;Lkotlin/jvm/functions/Function1;)V

    .line 714
    .line 715
    .line 716
    invoke-virtual {v5}, LX9/g;->s()Ljava/util/Map;

    .line 717
    .line 718
    .line 719
    move-result-object v7

    .line 720
    invoke-interface {v7, v0, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 721
    .line 722
    .line 723
    const-string v0, "setPaused"

    .line 724
    .line 725
    new-instance v6, LU9/r;

    .line 726
    .line 727
    invoke-virtual {v5}, LX9/g;->p()Lca/a0;

    .line 728
    .line 729
    .line 730
    move-result-object v7

    .line 731
    new-instance v8, Lkotlin/Pair;

    .line 732
    .line 733
    invoke-static {v3}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 734
    .line 735
    .line 736
    move-result-object v13

    .line 737
    invoke-direct {v8, v13, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 738
    .line 739
    .line 740
    invoke-virtual {v9}, Lca/d;->a()Ljava/util/Map;

    .line 741
    .line 742
    .line 743
    move-result-object v13

    .line 744
    invoke-interface {v13, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 745
    .line 746
    .line 747
    move-result-object v8

    .line 748
    check-cast v8, Lca/b;

    .line 749
    .line 750
    if-nez v8, :cond_b

    .line 751
    .line 752
    sget-object v8, Lu8/e$r;->q:Lu8/e$r;

    .line 753
    .line 754
    new-instance v13, Lca/b;

    .line 755
    .line 756
    new-instance v14, Lca/P;

    .line 757
    .line 758
    invoke-static {v3}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 759
    .line 760
    .line 761
    move-result-object v15

    .line 762
    invoke-direct {v14, v15, v11, v8}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    .line 763
    .line 764
    .line 765
    invoke-direct {v13, v14, v7}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    .line 766
    .line 767
    .line 768
    move-object v8, v13

    .line 769
    :cond_b
    filled-new-array {v8}, [Lca/b;

    .line 770
    .line 771
    .line 772
    move-result-object v7

    .line 773
    invoke-virtual {v10}, Lca/Y;->a()Ljava/util/Map;

    .line 774
    .line 775
    .line 776
    move-result-object v8

    .line 777
    invoke-static/range {v16 .. v16}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 778
    .line 779
    .line 780
    move-result-object v13

    .line 781
    invoke-interface {v8, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 782
    .line 783
    .line 784
    move-result-object v8

    .line 785
    check-cast v8, Lca/X;

    .line 786
    .line 787
    if-nez v8, :cond_c

    .line 788
    .line 789
    new-instance v8, Lca/X;

    .line 790
    .line 791
    invoke-static/range {v16 .. v16}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 792
    .line 793
    .line 794
    move-result-object v13

    .line 795
    invoke-direct {v8, v13}, Lca/X;-><init>(Lib/d;)V

    .line 796
    .line 797
    .line 798
    invoke-virtual {v10}, Lca/Y;->a()Ljava/util/Map;

    .line 799
    .line 800
    .line 801
    move-result-object v13

    .line 802
    invoke-static/range {v16 .. v16}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 803
    .line 804
    .line 805
    move-result-object v14

    .line 806
    invoke-interface {v13, v14, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 807
    .line 808
    .line 809
    :cond_c
    new-instance v13, Lu8/e$s;

    .line 810
    .line 811
    invoke-direct {v13, v1}, Lu8/e$s;-><init>(Lu8/e;)V

    .line 812
    .line 813
    .line 814
    invoke-direct {v6, v0, v7, v8, v13}, LU9/r;-><init>(Ljava/lang/String;[Lca/b;Lca/X;Lkotlin/jvm/functions/Function1;)V

    .line 815
    .line 816
    .line 817
    invoke-virtual {v5}, LX9/g;->s()Ljava/util/Map;

    .line 818
    .line 819
    .line 820
    move-result-object v7

    .line 821
    invoke-interface {v7, v0, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 822
    .line 823
    .line 824
    const-string v0, "getPreparedCall"

    .line 825
    .line 826
    new-instance v6, LU9/r;

    .line 827
    .line 828
    new-array v7, v11, [Lca/b;

    .line 829
    .line 830
    invoke-virtual {v10}, Lca/Y;->a()Ljava/util/Map;

    .line 831
    .line 832
    .line 833
    move-result-object v8

    .line 834
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 835
    .line 836
    .line 837
    move-result-object v13

    .line 838
    invoke-interface {v8, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 839
    .line 840
    .line 841
    move-result-object v8

    .line 842
    check-cast v8, Lca/X;

    .line 843
    .line 844
    if-nez v8, :cond_d

    .line 845
    .line 846
    new-instance v8, Lca/X;

    .line 847
    .line 848
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 849
    .line 850
    .line 851
    move-result-object v13

    .line 852
    invoke-direct {v8, v13}, Lca/X;-><init>(Lib/d;)V

    .line 853
    .line 854
    .line 855
    invoke-virtual {v10}, Lca/Y;->a()Ljava/util/Map;

    .line 856
    .line 857
    .line 858
    move-result-object v13

    .line 859
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 860
    .line 861
    .line 862
    move-result-object v14

    .line 863
    invoke-interface {v13, v14, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 864
    .line 865
    .line 866
    :cond_d
    new-instance v13, Lu8/e$D;

    .line 867
    .line 868
    invoke-direct {v13, v1}, Lu8/e$D;-><init>(Lu8/e;)V

    .line 869
    .line 870
    .line 871
    invoke-direct {v6, v0, v7, v8, v13}, LU9/r;-><init>(Ljava/lang/String;[Lca/b;Lca/X;Lkotlin/jvm/functions/Function1;)V

    .line 872
    .line 873
    .line 874
    invoke-virtual {v5}, LX9/g;->s()Ljava/util/Map;

    .line 875
    .line 876
    .line 877
    move-result-object v7

    .line 878
    invoke-interface {v7, v0, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 879
    .line 880
    .line 881
    const-string v0, "setPreparedCall"

    .line 882
    .line 883
    new-instance v6, LU9/r;

    .line 884
    .line 885
    invoke-virtual {v5}, LX9/g;->p()Lca/a0;

    .line 886
    .line 887
    .line 888
    move-result-object v7

    .line 889
    new-instance v8, Lkotlin/Pair;

    .line 890
    .line 891
    invoke-static {v2}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 892
    .line 893
    .line 894
    move-result-object v13

    .line 895
    sget-object v14, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 896
    .line 897
    invoke-direct {v8, v13, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 898
    .line 899
    .line 900
    invoke-virtual {v9}, Lca/d;->a()Ljava/util/Map;

    .line 901
    .line 902
    .line 903
    move-result-object v13

    .line 904
    invoke-interface {v13, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 905
    .line 906
    .line 907
    move-result-object v8

    .line 908
    check-cast v8, Lca/b;

    .line 909
    .line 910
    if-nez v8, :cond_e

    .line 911
    .line 912
    sget-object v8, Lu8/e$t;->q:Lu8/e$t;

    .line 913
    .line 914
    new-instance v13, Lca/b;

    .line 915
    .line 916
    new-instance v14, Lca/P;

    .line 917
    .line 918
    invoke-static {v2}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 919
    .line 920
    .line 921
    move-result-object v15

    .line 922
    const/4 v11, 0x1

    .line 923
    invoke-direct {v14, v15, v11, v8}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    .line 924
    .line 925
    .line 926
    invoke-direct {v13, v14, v7}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    .line 927
    .line 928
    .line 929
    move-object v8, v13

    .line 930
    :cond_e
    filled-new-array {v8}, [Lca/b;

    .line 931
    .line 932
    .line 933
    move-result-object v7

    .line 934
    invoke-virtual {v10}, Lca/Y;->a()Ljava/util/Map;

    .line 935
    .line 936
    .line 937
    move-result-object v8

    .line 938
    invoke-static {v3}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 939
    .line 940
    .line 941
    move-result-object v11

    .line 942
    invoke-interface {v8, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 943
    .line 944
    .line 945
    move-result-object v8

    .line 946
    check-cast v8, Lca/X;

    .line 947
    .line 948
    if-nez v8, :cond_f

    .line 949
    .line 950
    new-instance v8, Lca/X;

    .line 951
    .line 952
    invoke-static {v3}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 953
    .line 954
    .line 955
    move-result-object v11

    .line 956
    invoke-direct {v8, v11}, Lca/X;-><init>(Lib/d;)V

    .line 957
    .line 958
    .line 959
    invoke-virtual {v10}, Lca/Y;->a()Ljava/util/Map;

    .line 960
    .line 961
    .line 962
    move-result-object v11

    .line 963
    invoke-static {v3}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 964
    .line 965
    .line 966
    move-result-object v13

    .line 967
    invoke-interface {v11, v13, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 968
    .line 969
    .line 970
    :cond_f
    new-instance v11, Lu8/e$i;

    .line 971
    .line 972
    invoke-direct {v11, v1}, Lu8/e$i;-><init>(Lu8/e;)V

    .line 973
    .line 974
    .line 975
    invoke-direct {v6, v0, v7, v8, v11}, LU9/r;-><init>(Ljava/lang/String;[Lca/b;Lca/X;Lkotlin/jvm/functions/Function1;)V

    .line 976
    .line 977
    .line 978
    invoke-virtual {v5}, LX9/g;->s()Ljava/util/Map;

    .line 979
    .line 980
    .line 981
    move-result-object v7

    .line 982
    invoke-interface {v7, v0, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 983
    .line 984
    .line 985
    const-string v0, "ensurePhoneAccountRegistered"

    .line 986
    .line 987
    new-instance v6, LU9/r;

    .line 988
    .line 989
    const/4 v7, 0x0

    .line 990
    new-array v8, v7, [Lca/b;

    .line 991
    .line 992
    invoke-virtual {v10}, Lca/Y;->a()Ljava/util/Map;

    .line 993
    .line 994
    .line 995
    move-result-object v7

    .line 996
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 997
    .line 998
    .line 999
    move-result-object v11

    .line 1000
    invoke-interface {v7, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1001
    .line 1002
    .line 1003
    move-result-object v7

    .line 1004
    check-cast v7, Lca/X;

    .line 1005
    .line 1006
    if-nez v7, :cond_10

    .line 1007
    .line 1008
    new-instance v7, Lca/X;

    .line 1009
    .line 1010
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 1011
    .line 1012
    .line 1013
    move-result-object v11

    .line 1014
    invoke-direct {v7, v11}, Lca/X;-><init>(Lib/d;)V

    .line 1015
    .line 1016
    .line 1017
    invoke-virtual {v10}, Lca/Y;->a()Ljava/util/Map;

    .line 1018
    .line 1019
    .line 1020
    move-result-object v11

    .line 1021
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 1022
    .line 1023
    .line 1024
    move-result-object v13

    .line 1025
    invoke-interface {v11, v13, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1026
    .line 1027
    .line 1028
    :cond_10
    new-instance v11, Lu8/e$E;

    .line 1029
    .line 1030
    invoke-direct {v11, v1}, Lu8/e$E;-><init>(Lu8/e;)V

    .line 1031
    .line 1032
    .line 1033
    invoke-direct {v6, v0, v8, v7, v11}, LU9/r;-><init>(Ljava/lang/String;[Lca/b;Lca/X;Lkotlin/jvm/functions/Function1;)V

    .line 1034
    .line 1035
    .line 1036
    invoke-virtual {v5}, LX9/g;->s()Ljava/util/Map;

    .line 1037
    .line 1038
    .line 1039
    move-result-object v7

    .line 1040
    invoke-interface {v7, v0, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1041
    .line 1042
    .line 1043
    const-string v0, "getPhoneAccountLabel"

    .line 1044
    .line 1045
    new-instance v6, LU9/r;

    .line 1046
    .line 1047
    const/4 v7, 0x0

    .line 1048
    new-array v8, v7, [Lca/b;

    .line 1049
    .line 1050
    invoke-virtual {v10}, Lca/Y;->a()Ljava/util/Map;

    .line 1051
    .line 1052
    .line 1053
    move-result-object v7

    .line 1054
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 1055
    .line 1056
    .line 1057
    move-result-object v11

    .line 1058
    invoke-interface {v7, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1059
    .line 1060
    .line 1061
    move-result-object v7

    .line 1062
    check-cast v7, Lca/X;

    .line 1063
    .line 1064
    if-nez v7, :cond_11

    .line 1065
    .line 1066
    new-instance v7, Lca/X;

    .line 1067
    .line 1068
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 1069
    .line 1070
    .line 1071
    move-result-object v11

    .line 1072
    invoke-direct {v7, v11}, Lca/X;-><init>(Lib/d;)V

    .line 1073
    .line 1074
    .line 1075
    invoke-virtual {v10}, Lca/Y;->a()Ljava/util/Map;

    .line 1076
    .line 1077
    .line 1078
    move-result-object v11

    .line 1079
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 1080
    .line 1081
    .line 1082
    move-result-object v13

    .line 1083
    invoke-interface {v11, v13, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1084
    .line 1085
    .line 1086
    :cond_11
    new-instance v11, Lu8/e$F;

    .line 1087
    .line 1088
    invoke-direct {v11, v1}, Lu8/e$F;-><init>(Lu8/e;)V

    .line 1089
    .line 1090
    .line 1091
    invoke-direct {v6, v0, v8, v7, v11}, LU9/r;-><init>(Ljava/lang/String;[Lca/b;Lca/X;Lkotlin/jvm/functions/Function1;)V

    .line 1092
    .line 1093
    .line 1094
    invoke-virtual {v5}, LX9/g;->s()Ljava/util/Map;

    .line 1095
    .line 1096
    .line 1097
    move-result-object v7

    .line 1098
    invoke-interface {v7, v0, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1099
    .line 1100
    .line 1101
    const-string v0, "getDefaultPhoneAccountLabel"

    .line 1102
    .line 1103
    new-instance v6, LU9/r;

    .line 1104
    .line 1105
    const/4 v7, 0x0

    .line 1106
    new-array v8, v7, [Lca/b;

    .line 1107
    .line 1108
    invoke-virtual {v10}, Lca/Y;->a()Ljava/util/Map;

    .line 1109
    .line 1110
    .line 1111
    move-result-object v7

    .line 1112
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 1113
    .line 1114
    .line 1115
    move-result-object v11

    .line 1116
    invoke-interface {v7, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1117
    .line 1118
    .line 1119
    move-result-object v7

    .line 1120
    check-cast v7, Lca/X;

    .line 1121
    .line 1122
    if-nez v7, :cond_12

    .line 1123
    .line 1124
    new-instance v7, Lca/X;

    .line 1125
    .line 1126
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 1127
    .line 1128
    .line 1129
    move-result-object v11

    .line 1130
    invoke-direct {v7, v11}, Lca/X;-><init>(Lib/d;)V

    .line 1131
    .line 1132
    .line 1133
    invoke-virtual {v10}, Lca/Y;->a()Ljava/util/Map;

    .line 1134
    .line 1135
    .line 1136
    move-result-object v11

    .line 1137
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 1138
    .line 1139
    .line 1140
    move-result-object v13

    .line 1141
    invoke-interface {v11, v13, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1142
    .line 1143
    .line 1144
    :cond_12
    new-instance v11, Lu8/e$G;

    .line 1145
    .line 1146
    invoke-direct {v11, v1}, Lu8/e$G;-><init>(Lu8/e;)V

    .line 1147
    .line 1148
    .line 1149
    invoke-direct {v6, v0, v8, v7, v11}, LU9/r;-><init>(Ljava/lang/String;[Lca/b;Lca/X;Lkotlin/jvm/functions/Function1;)V

    .line 1150
    .line 1151
    .line 1152
    invoke-virtual {v5}, LX9/g;->s()Ljava/util/Map;

    .line 1153
    .line 1154
    .line 1155
    move-result-object v7

    .line 1156
    invoke-interface {v7, v0, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1157
    .line 1158
    .line 1159
    const-string v0, "getSuggestedPhoneAccountLabel"

    .line 1160
    .line 1161
    new-instance v6, LU9/r;

    .line 1162
    .line 1163
    const/4 v7, 0x0

    .line 1164
    new-array v8, v7, [Lca/b;

    .line 1165
    .line 1166
    invoke-virtual {v10}, Lca/Y;->a()Ljava/util/Map;

    .line 1167
    .line 1168
    .line 1169
    move-result-object v7

    .line 1170
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 1171
    .line 1172
    .line 1173
    move-result-object v11

    .line 1174
    invoke-interface {v7, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1175
    .line 1176
    .line 1177
    move-result-object v7

    .line 1178
    check-cast v7, Lca/X;

    .line 1179
    .line 1180
    if-nez v7, :cond_13

    .line 1181
    .line 1182
    new-instance v7, Lca/X;

    .line 1183
    .line 1184
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 1185
    .line 1186
    .line 1187
    move-result-object v11

    .line 1188
    invoke-direct {v7, v11}, Lca/X;-><init>(Lib/d;)V

    .line 1189
    .line 1190
    .line 1191
    invoke-virtual {v10}, Lca/Y;->a()Ljava/util/Map;

    .line 1192
    .line 1193
    .line 1194
    move-result-object v11

    .line 1195
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 1196
    .line 1197
    .line 1198
    move-result-object v13

    .line 1199
    invoke-interface {v11, v13, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1200
    .line 1201
    .line 1202
    :cond_13
    new-instance v11, Lu8/e$u;

    .line 1203
    .line 1204
    invoke-direct {v11, v1}, Lu8/e$u;-><init>(Lu8/e;)V

    .line 1205
    .line 1206
    .line 1207
    invoke-direct {v6, v0, v8, v7, v11}, LU9/r;-><init>(Ljava/lang/String;[Lca/b;Lca/X;Lkotlin/jvm/functions/Function1;)V

    .line 1208
    .line 1209
    .line 1210
    invoke-virtual {v5}, LX9/g;->s()Ljava/util/Map;

    .line 1211
    .line 1212
    .line 1213
    move-result-object v7

    .line 1214
    invoke-interface {v7, v0, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1215
    .line 1216
    .line 1217
    const-string v0, "setPhoneAccountLabel"

    .line 1218
    .line 1219
    new-instance v6, LU9/r;

    .line 1220
    .line 1221
    invoke-virtual {v5}, LX9/g;->p()Lca/a0;

    .line 1222
    .line 1223
    .line 1224
    move-result-object v7

    .line 1225
    new-instance v8, Lkotlin/Pair;

    .line 1226
    .line 1227
    invoke-static {v2}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 1228
    .line 1229
    .line 1230
    move-result-object v11

    .line 1231
    invoke-direct {v8, v11, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1232
    .line 1233
    .line 1234
    invoke-virtual {v9}, Lca/d;->a()Ljava/util/Map;

    .line 1235
    .line 1236
    .line 1237
    move-result-object v9

    .line 1238
    invoke-interface {v9, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1239
    .line 1240
    .line 1241
    move-result-object v8

    .line 1242
    check-cast v8, Lca/b;

    .line 1243
    .line 1244
    if-nez v8, :cond_14

    .line 1245
    .line 1246
    sget-object v8, Lu8/e$j;->q:Lu8/e$j;

    .line 1247
    .line 1248
    new-instance v9, Lca/b;

    .line 1249
    .line 1250
    new-instance v11, Lca/P;

    .line 1251
    .line 1252
    invoke-static {v2}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 1253
    .line 1254
    .line 1255
    move-result-object v2

    .line 1256
    const/4 v12, 0x0

    .line 1257
    invoke-direct {v11, v2, v12, v8}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    .line 1258
    .line 1259
    .line 1260
    invoke-direct {v9, v11, v7}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    .line 1261
    .line 1262
    .line 1263
    move-object v8, v9

    .line 1264
    :cond_14
    filled-new-array {v8}, [Lca/b;

    .line 1265
    .line 1266
    .line 1267
    move-result-object v2

    .line 1268
    invoke-virtual {v10}, Lca/Y;->a()Ljava/util/Map;

    .line 1269
    .line 1270
    .line 1271
    move-result-object v7

    .line 1272
    invoke-static {v3}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 1273
    .line 1274
    .line 1275
    move-result-object v8

    .line 1276
    invoke-interface {v7, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1277
    .line 1278
    .line 1279
    move-result-object v7

    .line 1280
    check-cast v7, Lca/X;

    .line 1281
    .line 1282
    if-nez v7, :cond_15

    .line 1283
    .line 1284
    new-instance v7, Lca/X;

    .line 1285
    .line 1286
    invoke-static {v3}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 1287
    .line 1288
    .line 1289
    move-result-object v8

    .line 1290
    invoke-direct {v7, v8}, Lca/X;-><init>(Lib/d;)V

    .line 1291
    .line 1292
    .line 1293
    invoke-virtual {v10}, Lca/Y;->a()Ljava/util/Map;

    .line 1294
    .line 1295
    .line 1296
    move-result-object v8

    .line 1297
    invoke-static {v3}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 1298
    .line 1299
    .line 1300
    move-result-object v3

    .line 1301
    invoke-interface {v8, v3, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1302
    .line 1303
    .line 1304
    :cond_15
    new-instance v3, Lu8/e$k;

    .line 1305
    .line 1306
    invoke-direct {v3, v1}, Lu8/e$k;-><init>(Lu8/e;)V

    .line 1307
    .line 1308
    .line 1309
    invoke-direct {v6, v0, v2, v7, v3}, LU9/r;-><init>(Ljava/lang/String;[Lca/b;Lca/X;Lkotlin/jvm/functions/Function1;)V

    .line 1310
    .line 1311
    .line 1312
    invoke-virtual {v5}, LX9/g;->s()Ljava/util/Map;

    .line 1313
    .line 1314
    .line 1315
    move-result-object v2

    .line 1316
    invoke-interface {v2, v0, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1317
    .line 1318
    .line 1319
    const-string v0, "hasPhoneAccount"

    .line 1320
    .line 1321
    const/4 v7, 0x0

    .line 1322
    new-array v2, v7, [Lca/b;

    .line 1323
    .line 1324
    new-instance v3, Lu8/e$d;

    .line 1325
    .line 1326
    invoke-direct {v3, v1}, Lu8/e$d;-><init>(Lu8/e;)V

    .line 1327
    .line 1328
    .line 1329
    new-instance v6, LU9/s;

    .line 1330
    .line 1331
    invoke-direct {v6, v0, v2, v3}, LU9/s;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 1332
    .line 1333
    .line 1334
    invoke-virtual {v5}, LX9/g;->n()Ljava/util/Map;

    .line 1335
    .line 1336
    .line 1337
    move-result-object v2

    .line 1338
    invoke-interface {v2, v0, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1339
    .line 1340
    .line 1341
    const-string v0, "getPhoneAccountStatus"

    .line 1342
    .line 1343
    const/4 v7, 0x0

    .line 1344
    new-array v2, v7, [Lca/b;

    .line 1345
    .line 1346
    new-instance v3, Lu8/e$e;

    .line 1347
    .line 1348
    invoke-direct {v3, v1}, Lu8/e$e;-><init>(Lu8/e;)V

    .line 1349
    .line 1350
    .line 1351
    new-instance v6, LU9/s;

    .line 1352
    .line 1353
    invoke-direct {v6, v0, v2, v3}, LU9/s;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 1354
    .line 1355
    .line 1356
    invoke-virtual {v5}, LX9/g;->n()Ljava/util/Map;

    .line 1357
    .line 1358
    .line 1359
    move-result-object v2

    .line 1360
    invoke-interface {v2, v0, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1361
    .line 1362
    .line 1363
    const-string v0, "invalidatePhoneAccountVerification"

    .line 1364
    .line 1365
    new-instance v2, LU9/r;

    .line 1366
    .line 1367
    const/4 v7, 0x0

    .line 1368
    new-array v3, v7, [Lca/b;

    .line 1369
    .line 1370
    invoke-virtual {v10}, Lca/Y;->a()Ljava/util/Map;

    .line 1371
    .line 1372
    .line 1373
    move-result-object v6

    .line 1374
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 1375
    .line 1376
    .line 1377
    move-result-object v7

    .line 1378
    invoke-interface {v6, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1379
    .line 1380
    .line 1381
    move-result-object v6

    .line 1382
    check-cast v6, Lca/X;

    .line 1383
    .line 1384
    if-nez v6, :cond_16

    .line 1385
    .line 1386
    new-instance v6, Lca/X;

    .line 1387
    .line 1388
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 1389
    .line 1390
    .line 1391
    move-result-object v7

    .line 1392
    invoke-direct {v6, v7}, Lca/X;-><init>(Lib/d;)V

    .line 1393
    .line 1394
    .line 1395
    invoke-virtual {v10}, Lca/Y;->a()Ljava/util/Map;

    .line 1396
    .line 1397
    .line 1398
    move-result-object v7

    .line 1399
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 1400
    .line 1401
    .line 1402
    move-result-object v8

    .line 1403
    invoke-interface {v7, v8, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1404
    .line 1405
    .line 1406
    :cond_16
    new-instance v7, Lu8/e$v;

    .line 1407
    .line 1408
    invoke-direct {v7, v1}, Lu8/e$v;-><init>(Lu8/e;)V

    .line 1409
    .line 1410
    .line 1411
    invoke-direct {v2, v0, v3, v6, v7}, LU9/r;-><init>(Ljava/lang/String;[Lca/b;Lca/X;Lkotlin/jvm/functions/Function1;)V

    .line 1412
    .line 1413
    .line 1414
    invoke-virtual {v5}, LX9/g;->s()Ljava/util/Map;

    .line 1415
    .line 1416
    .line 1417
    move-result-object v3

    .line 1418
    invoke-interface {v3, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1419
    .line 1420
    .line 1421
    const-string v0, "getRejectedCallTimestamp"

    .line 1422
    .line 1423
    const/4 v7, 0x0

    .line 1424
    new-array v2, v7, [Lca/b;

    .line 1425
    .line 1426
    new-instance v3, Lu8/e$f;

    .line 1427
    .line 1428
    invoke-direct {v3, v1}, Lu8/e$f;-><init>(Lu8/e;)V

    .line 1429
    .line 1430
    .line 1431
    new-instance v6, LU9/s;

    .line 1432
    .line 1433
    invoke-direct {v6, v0, v2, v3}, LU9/s;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 1434
    .line 1435
    .line 1436
    invoke-virtual {v5}, LX9/g;->n()Ljava/util/Map;

    .line 1437
    .line 1438
    .line 1439
    move-result-object v2

    .line 1440
    invoke-interface {v2, v0, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1441
    .line 1442
    .line 1443
    const-string v0, "clearRejectedCallMarker"

    .line 1444
    .line 1445
    new-instance v2, LU9/r;

    .line 1446
    .line 1447
    const/4 v7, 0x0

    .line 1448
    new-array v3, v7, [Lca/b;

    .line 1449
    .line 1450
    invoke-virtual {v10}, Lca/Y;->a()Ljava/util/Map;

    .line 1451
    .line 1452
    .line 1453
    move-result-object v6

    .line 1454
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 1455
    .line 1456
    .line 1457
    move-result-object v7

    .line 1458
    invoke-interface {v6, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1459
    .line 1460
    .line 1461
    move-result-object v6

    .line 1462
    check-cast v6, Lca/X;

    .line 1463
    .line 1464
    if-nez v6, :cond_17

    .line 1465
    .line 1466
    new-instance v6, Lca/X;

    .line 1467
    .line 1468
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 1469
    .line 1470
    .line 1471
    move-result-object v7

    .line 1472
    invoke-direct {v6, v7}, Lca/X;-><init>(Lib/d;)V

    .line 1473
    .line 1474
    .line 1475
    invoke-virtual {v10}, Lca/Y;->a()Ljava/util/Map;

    .line 1476
    .line 1477
    .line 1478
    move-result-object v7

    .line 1479
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 1480
    .line 1481
    .line 1482
    move-result-object v8

    .line 1483
    invoke-interface {v7, v8, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1484
    .line 1485
    .line 1486
    :cond_17
    new-instance v7, Lu8/e$w;

    .line 1487
    .line 1488
    invoke-direct {v7, v1}, Lu8/e$w;-><init>(Lu8/e;)V

    .line 1489
    .line 1490
    .line 1491
    invoke-direct {v2, v0, v3, v6, v7}, LU9/r;-><init>(Ljava/lang/String;[Lca/b;Lca/X;Lkotlin/jvm/functions/Function1;)V

    .line 1492
    .line 1493
    .line 1494
    invoke-virtual {v5}, LX9/g;->s()Ljava/util/Map;

    .line 1495
    .line 1496
    .line 1497
    move-result-object v3

    .line 1498
    invoke-interface {v3, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1499
    .line 1500
    .line 1501
    const-string v0, "getDanglingCallTimestamp"

    .line 1502
    .line 1503
    const/4 v7, 0x0

    .line 1504
    new-array v2, v7, [Lca/b;

    .line 1505
    .line 1506
    new-instance v3, Lu8/e$g;

    .line 1507
    .line 1508
    invoke-direct {v3, v1}, Lu8/e$g;-><init>(Lu8/e;)V

    .line 1509
    .line 1510
    .line 1511
    new-instance v6, LU9/s;

    .line 1512
    .line 1513
    invoke-direct {v6, v0, v2, v3}, LU9/s;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 1514
    .line 1515
    .line 1516
    invoke-virtual {v5}, LX9/g;->n()Ljava/util/Map;

    .line 1517
    .line 1518
    .line 1519
    move-result-object v2

    .line 1520
    invoke-interface {v2, v0, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1521
    .line 1522
    .line 1523
    const-string v0, "clearDanglingCallMarker"

    .line 1524
    .line 1525
    new-instance v2, LU9/r;

    .line 1526
    .line 1527
    const/4 v7, 0x0

    .line 1528
    new-array v3, v7, [Lca/b;

    .line 1529
    .line 1530
    invoke-virtual {v10}, Lca/Y;->a()Ljava/util/Map;

    .line 1531
    .line 1532
    .line 1533
    move-result-object v6

    .line 1534
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 1535
    .line 1536
    .line 1537
    move-result-object v7

    .line 1538
    invoke-interface {v6, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1539
    .line 1540
    .line 1541
    move-result-object v6

    .line 1542
    check-cast v6, Lca/X;

    .line 1543
    .line 1544
    if-nez v6, :cond_18

    .line 1545
    .line 1546
    new-instance v6, Lca/X;

    .line 1547
    .line 1548
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 1549
    .line 1550
    .line 1551
    move-result-object v7

    .line 1552
    invoke-direct {v6, v7}, Lca/X;-><init>(Lib/d;)V

    .line 1553
    .line 1554
    .line 1555
    invoke-virtual {v10}, Lca/Y;->a()Ljava/util/Map;

    .line 1556
    .line 1557
    .line 1558
    move-result-object v7

    .line 1559
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 1560
    .line 1561
    .line 1562
    move-result-object v4

    .line 1563
    invoke-interface {v7, v4, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1564
    .line 1565
    .line 1566
    :cond_18
    new-instance v4, Lu8/e$x;

    .line 1567
    .line 1568
    invoke-direct {v4, v1}, Lu8/e$x;-><init>(Lu8/e;)V

    .line 1569
    .line 1570
    .line 1571
    invoke-direct {v2, v0, v3, v6, v4}, LU9/r;-><init>(Ljava/lang/String;[Lca/b;Lca/X;Lkotlin/jvm/functions/Function1;)V

    .line 1572
    .line 1573
    .line 1574
    invoke-virtual {v5}, LX9/g;->s()Ljava/util/Map;

    .line 1575
    .line 1576
    .line 1577
    move-result-object v3

    .line 1578
    invoke-interface {v3, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1579
    .line 1580
    .line 1581
    const-string v0, "isDndAccessGranted"

    .line 1582
    .line 1583
    const/4 v7, 0x0

    .line 1584
    new-array v2, v7, [Lca/b;

    .line 1585
    .line 1586
    new-instance v3, Lu8/e$h;

    .line 1587
    .line 1588
    invoke-direct {v3, v1}, Lu8/e$h;-><init>(Lu8/e;)V

    .line 1589
    .line 1590
    .line 1591
    new-instance v4, LU9/s;

    .line 1592
    .line 1593
    invoke-direct {v4, v0, v2, v3}, LU9/s;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 1594
    .line 1595
    .line 1596
    invoke-virtual {v5}, LX9/g;->n()Ljava/util/Map;

    .line 1597
    .line 1598
    .line 1599
    move-result-object v2

    .line 1600
    invoke-interface {v2, v0, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1601
    .line 1602
    .line 1603
    invoke-virtual {v5}, LW9/a;->w()LW9/e;

    .line 1604
    .line 1605
    .line 1606
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 1607
    invoke-static {}, Lb3/a;->f()V

    .line 1608
    .line 1609
    .line 1610
    return-object v0

    .line 1611
    :goto_2
    invoke-static {}, Lb3/a;->f()V

    .line 1612
    .line 1613
    .line 1614
    throw v0
.end method
