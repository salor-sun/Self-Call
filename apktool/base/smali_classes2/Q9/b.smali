.class public final LQ9/b;
.super LW9/c;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0008\u0010\t\u00a8\u0006\u000b"
    }
    d2 = {
        "LQ9/b;",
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
        "expo-modules-core_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LW9/c;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic n(LQ9/b;)Landroid/content/Context;
    .locals 0

    .line 1
    invoke-direct {p0}, LQ9/b;->o()Landroid/content/Context;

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
    new-instance v0, LT9/e;

    .line 13
    .line 14
    invoke-direct {v0}, LT9/e;-><init>()V

    .line 15
    .line 16
    .line 17
    throw v0
.end method


# virtual methods
.method public d()LW9/e;
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-class v0, Ljava/lang/Object;

    .line 4
    .line 5
    const-string v2, "get"

    .line 6
    .line 7
    const-class v3, Ljava/util/Map;

    .line 8
    .line 9
    const-class v4, Ljava/lang/String;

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
    const-string v6, "expoModulesCoreVersion"

    .line 68
    .line 69
    new-instance v7, LX9/m;

    .line 70
    .line 71
    invoke-direct {v7, v6}, LX9/m;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    new-instance v8, LU9/r;

    .line 75
    .line 76
    const/4 v9, 0x0

    .line 77
    new-array v10, v9, [Lca/b;

    .line 78
    .line 79
    sget-object v11, Lca/Y;->a:Lca/Y;

    .line 80
    .line 81
    invoke-virtual {v11}, Lca/Y;->a()Ljava/util/Map;

    .line 82
    .line 83
    .line 84
    move-result-object v12

    .line 85
    invoke-static {v3}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 86
    .line 87
    .line 88
    move-result-object v13

    .line 89
    invoke-interface {v12, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v12

    .line 93
    check-cast v12, Lca/X;

    .line 94
    .line 95
    if-nez v12, :cond_0

    .line 96
    .line 97
    new-instance v12, Lca/X;

    .line 98
    .line 99
    invoke-static {v3}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 100
    .line 101
    .line 102
    move-result-object v13

    .line 103
    invoke-direct {v12, v13}, Lca/X;-><init>(Lib/d;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v11}, Lca/Y;->a()Ljava/util/Map;

    .line 107
    .line 108
    .line 109
    move-result-object v13

    .line 110
    invoke-static {v3}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 111
    .line 112
    .line 113
    move-result-object v14

    .line 114
    invoke-interface {v13, v14, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    goto :goto_0

    .line 118
    :catchall_0
    move-exception v0

    .line 119
    goto/16 :goto_3

    .line 120
    .line 121
    :cond_0
    :goto_0
    new-instance v13, LQ9/b$k;

    .line 122
    .line 123
    invoke-direct {v13}, LQ9/b$k;-><init>()V

    .line 124
    .line 125
    .line 126
    invoke-direct {v8, v2, v10, v12, v13}, LU9/r;-><init>(Ljava/lang/String;[Lca/b;Lca/X;Lkotlin/jvm/functions/Function1;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v7, v8}, LX9/m;->b(LU9/r;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v5}, LX9/g;->r()Ljava/util/Map;

    .line 133
    .line 134
    .line 135
    move-result-object v8

    .line 136
    invoke-interface {v8, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    const-string v6, "cacheDir"

    .line 140
    .line 141
    new-instance v7, LX9/m;

    .line 142
    .line 143
    invoke-direct {v7, v6}, LX9/m;-><init>(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    new-instance v8, LU9/r;

    .line 147
    .line 148
    new-array v10, v9, [Lca/b;

    .line 149
    .line 150
    invoke-virtual {v11}, Lca/Y;->a()Ljava/util/Map;

    .line 151
    .line 152
    .line 153
    move-result-object v12

    .line 154
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 155
    .line 156
    .line 157
    move-result-object v13

    .line 158
    invoke-interface {v12, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v12

    .line 162
    check-cast v12, Lca/X;

    .line 163
    .line 164
    if-nez v12, :cond_1

    .line 165
    .line 166
    new-instance v12, Lca/X;

    .line 167
    .line 168
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 169
    .line 170
    .line 171
    move-result-object v13

    .line 172
    invoke-direct {v12, v13}, Lca/X;-><init>(Lib/d;)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v11}, Lca/Y;->a()Ljava/util/Map;

    .line 176
    .line 177
    .line 178
    move-result-object v13

    .line 179
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 180
    .line 181
    .line 182
    move-result-object v14

    .line 183
    invoke-interface {v13, v14, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    :cond_1
    new-instance v13, LQ9/b$l;

    .line 187
    .line 188
    invoke-direct {v13, v1}, LQ9/b$l;-><init>(LQ9/b;)V

    .line 189
    .line 190
    .line 191
    invoke-direct {v8, v2, v10, v12, v13}, LU9/r;-><init>(Ljava/lang/String;[Lca/b;Lca/X;Lkotlin/jvm/functions/Function1;)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v7, v8}, LX9/m;->b(LU9/r;)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {v5}, LX9/g;->r()Ljava/util/Map;

    .line 198
    .line 199
    .line 200
    move-result-object v8

    .line 201
    invoke-interface {v8, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    const-string v6, "documentsDir"

    .line 205
    .line 206
    new-instance v7, LX9/m;

    .line 207
    .line 208
    invoke-direct {v7, v6}, LX9/m;-><init>(Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    new-instance v8, LU9/r;

    .line 212
    .line 213
    new-array v10, v9, [Lca/b;

    .line 214
    .line 215
    invoke-virtual {v11}, Lca/Y;->a()Ljava/util/Map;

    .line 216
    .line 217
    .line 218
    move-result-object v12

    .line 219
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 220
    .line 221
    .line 222
    move-result-object v13

    .line 223
    invoke-interface {v12, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object v12

    .line 227
    check-cast v12, Lca/X;

    .line 228
    .line 229
    if-nez v12, :cond_2

    .line 230
    .line 231
    new-instance v12, Lca/X;

    .line 232
    .line 233
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 234
    .line 235
    .line 236
    move-result-object v13

    .line 237
    invoke-direct {v12, v13}, Lca/X;-><init>(Lib/d;)V

    .line 238
    .line 239
    .line 240
    invoke-virtual {v11}, Lca/Y;->a()Ljava/util/Map;

    .line 241
    .line 242
    .line 243
    move-result-object v13

    .line 244
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 245
    .line 246
    .line 247
    move-result-object v14

    .line 248
    invoke-interface {v13, v14, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 249
    .line 250
    .line 251
    :cond_2
    new-instance v13, LQ9/b$m;

    .line 252
    .line 253
    invoke-direct {v13, v1}, LQ9/b$m;-><init>(LQ9/b;)V

    .line 254
    .line 255
    .line 256
    invoke-direct {v8, v2, v10, v12, v13}, LU9/r;-><init>(Ljava/lang/String;[Lca/b;Lca/X;Lkotlin/jvm/functions/Function1;)V

    .line 257
    .line 258
    .line 259
    invoke-virtual {v7, v8}, LX9/m;->b(LU9/r;)V

    .line 260
    .line 261
    .line 262
    invoke-virtual {v5}, LX9/g;->r()Ljava/util/Map;

    .line 263
    .line 264
    .line 265
    move-result-object v2

    .line 266
    invoke-interface {v2, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    const-string v2, "uuidv4"

    .line 270
    .line 271
    new-instance v6, LU9/r;

    .line 272
    .line 273
    new-array v7, v9, [Lca/b;

    .line 274
    .line 275
    invoke-virtual {v11}, Lca/Y;->a()Ljava/util/Map;

    .line 276
    .line 277
    .line 278
    move-result-object v8

    .line 279
    invoke-static {v0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 280
    .line 281
    .line 282
    move-result-object v10

    .line 283
    invoke-interface {v8, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 284
    .line 285
    .line 286
    move-result-object v8

    .line 287
    check-cast v8, Lca/X;

    .line 288
    .line 289
    if-nez v8, :cond_3

    .line 290
    .line 291
    new-instance v8, Lca/X;

    .line 292
    .line 293
    invoke-static {v0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 294
    .line 295
    .line 296
    move-result-object v10

    .line 297
    invoke-direct {v8, v10}, Lca/X;-><init>(Lib/d;)V

    .line 298
    .line 299
    .line 300
    invoke-virtual {v11}, Lca/Y;->a()Ljava/util/Map;

    .line 301
    .line 302
    .line 303
    move-result-object v10

    .line 304
    invoke-static {v0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 305
    .line 306
    .line 307
    move-result-object v0

    .line 308
    invoke-interface {v10, v0, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 309
    .line 310
    .line 311
    :cond_3
    new-instance v0, LQ9/b$j;

    .line 312
    .line 313
    invoke-direct {v0}, LQ9/b$j;-><init>()V

    .line 314
    .line 315
    .line 316
    invoke-direct {v6, v2, v7, v8, v0}, LU9/r;-><init>(Ljava/lang/String;[Lca/b;Lca/X;Lkotlin/jvm/functions/Function1;)V

    .line 317
    .line 318
    .line 319
    invoke-virtual {v5}, LX9/g;->s()Ljava/util/Map;

    .line 320
    .line 321
    .line 322
    move-result-object v0

    .line 323
    invoke-interface {v0, v2, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 324
    .line 325
    .line 326
    const-string v0, "uuidv5"

    .line 327
    .line 328
    new-instance v2, LU9/r;

    .line 329
    .line 330
    invoke-virtual {v5}, LX9/g;->p()Lca/a0;

    .line 331
    .line 332
    .line 333
    move-result-object v6

    .line 334
    sget-object v7, Lca/d;->a:Lca/d;

    .line 335
    .line 336
    new-instance v8, Lkotlin/Pair;

    .line 337
    .line 338
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 339
    .line 340
    .line 341
    move-result-object v10

    .line 342
    sget-object v12, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 343
    .line 344
    invoke-direct {v8, v10, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 345
    .line 346
    .line 347
    invoke-virtual {v7}, Lca/d;->a()Ljava/util/Map;

    .line 348
    .line 349
    .line 350
    move-result-object v10

    .line 351
    invoke-interface {v10, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 352
    .line 353
    .line 354
    move-result-object v8

    .line 355
    check-cast v8, Lca/b;

    .line 356
    .line 357
    if-nez v8, :cond_4

    .line 358
    .line 359
    sget-object v8, LQ9/b$d;->q:LQ9/b$d;

    .line 360
    .line 361
    new-instance v10, Lca/b;

    .line 362
    .line 363
    new-instance v13, Lca/P;

    .line 364
    .line 365
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 366
    .line 367
    .line 368
    move-result-object v14

    .line 369
    invoke-direct {v13, v14, v9, v8}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    .line 370
    .line 371
    .line 372
    invoke-direct {v10, v13, v6}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    .line 373
    .line 374
    .line 375
    move-object v8, v10

    .line 376
    :cond_4
    new-instance v10, Lkotlin/Pair;

    .line 377
    .line 378
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 379
    .line 380
    .line 381
    move-result-object v13

    .line 382
    invoke-direct {v10, v13, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 383
    .line 384
    .line 385
    invoke-virtual {v7}, Lca/d;->a()Ljava/util/Map;

    .line 386
    .line 387
    .line 388
    move-result-object v13

    .line 389
    invoke-interface {v13, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 390
    .line 391
    .line 392
    move-result-object v10

    .line 393
    check-cast v10, Lca/b;

    .line 394
    .line 395
    if-nez v10, :cond_5

    .line 396
    .line 397
    sget-object v10, LQ9/b$e;->q:LQ9/b$e;

    .line 398
    .line 399
    new-instance v13, Lca/b;

    .line 400
    .line 401
    new-instance v14, Lca/P;

    .line 402
    .line 403
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 404
    .line 405
    .line 406
    move-result-object v15

    .line 407
    invoke-direct {v14, v15, v9, v10}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    .line 408
    .line 409
    .line 410
    invoke-direct {v13, v14, v6}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    .line 411
    .line 412
    .line 413
    move-object v10, v13

    .line 414
    :cond_5
    filled-new-array {v8, v10}, [Lca/b;

    .line 415
    .line 416
    .line 417
    move-result-object v6

    .line 418
    invoke-virtual {v11}, Lca/Y;->a()Ljava/util/Map;

    .line 419
    .line 420
    .line 421
    move-result-object v8

    .line 422
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 423
    .line 424
    .line 425
    move-result-object v10

    .line 426
    invoke-interface {v8, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 427
    .line 428
    .line 429
    move-result-object v8

    .line 430
    check-cast v8, Lca/X;

    .line 431
    .line 432
    if-nez v8, :cond_6

    .line 433
    .line 434
    new-instance v8, Lca/X;

    .line 435
    .line 436
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 437
    .line 438
    .line 439
    move-result-object v10

    .line 440
    invoke-direct {v8, v10}, Lca/X;-><init>(Lib/d;)V

    .line 441
    .line 442
    .line 443
    invoke-virtual {v11}, Lca/Y;->a()Ljava/util/Map;

    .line 444
    .line 445
    .line 446
    move-result-object v10

    .line 447
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 448
    .line 449
    .line 450
    move-result-object v13

    .line 451
    invoke-interface {v10, v13, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 452
    .line 453
    .line 454
    :cond_6
    new-instance v10, LQ9/b$f;

    .line 455
    .line 456
    invoke-direct {v10}, LQ9/b$f;-><init>()V

    .line 457
    .line 458
    .line 459
    invoke-direct {v2, v0, v6, v8, v10}, LU9/r;-><init>(Ljava/lang/String;[Lca/b;Lca/X;Lkotlin/jvm/functions/Function1;)V

    .line 460
    .line 461
    .line 462
    invoke-virtual {v5}, LX9/g;->s()Ljava/util/Map;

    .line 463
    .line 464
    .line 465
    move-result-object v6

    .line 466
    invoke-interface {v6, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 467
    .line 468
    .line 469
    const-string v0, "getViewConfig"

    .line 470
    .line 471
    new-instance v2, LU9/r;

    .line 472
    .line 473
    invoke-virtual {v5}, LX9/g;->p()Lca/a0;

    .line 474
    .line 475
    .line 476
    move-result-object v6

    .line 477
    new-instance v8, Lkotlin/Pair;

    .line 478
    .line 479
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 480
    .line 481
    .line 482
    move-result-object v10

    .line 483
    invoke-direct {v8, v10, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 484
    .line 485
    .line 486
    invoke-virtual {v7}, Lca/d;->a()Ljava/util/Map;

    .line 487
    .line 488
    .line 489
    move-result-object v10

    .line 490
    invoke-interface {v10, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 491
    .line 492
    .line 493
    move-result-object v8

    .line 494
    check-cast v8, Lca/b;

    .line 495
    .line 496
    if-nez v8, :cond_7

    .line 497
    .line 498
    sget-object v8, LQ9/b$g;->q:LQ9/b$g;

    .line 499
    .line 500
    new-instance v10, Lca/b;

    .line 501
    .line 502
    new-instance v13, Lca/P;

    .line 503
    .line 504
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 505
    .line 506
    .line 507
    move-result-object v14

    .line 508
    invoke-direct {v13, v14, v9, v8}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    .line 509
    .line 510
    .line 511
    invoke-direct {v10, v13, v6}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    .line 512
    .line 513
    .line 514
    move-object v8, v10

    .line 515
    :cond_7
    new-instance v10, Lkotlin/Pair;

    .line 516
    .line 517
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 518
    .line 519
    .line 520
    move-result-object v13

    .line 521
    sget-object v14, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 522
    .line 523
    invoke-direct {v10, v13, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 524
    .line 525
    .line 526
    invoke-virtual {v7}, Lca/d;->a()Ljava/util/Map;

    .line 527
    .line 528
    .line 529
    move-result-object v13

    .line 530
    invoke-interface {v13, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 531
    .line 532
    .line 533
    move-result-object v10

    .line 534
    check-cast v10, Lca/b;

    .line 535
    .line 536
    if-nez v10, :cond_8

    .line 537
    .line 538
    sget-object v10, LQ9/b$h;->q:LQ9/b$h;

    .line 539
    .line 540
    new-instance v13, Lca/b;

    .line 541
    .line 542
    new-instance v14, Lca/P;

    .line 543
    .line 544
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 545
    .line 546
    .line 547
    move-result-object v15

    .line 548
    const/4 v9, 0x1

    .line 549
    invoke-direct {v14, v15, v9, v10}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    .line 550
    .line 551
    .line 552
    invoke-direct {v13, v14, v6}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    .line 553
    .line 554
    .line 555
    move-object v10, v13

    .line 556
    :cond_8
    filled-new-array {v8, v10}, [Lca/b;

    .line 557
    .line 558
    .line 559
    move-result-object v6

    .line 560
    invoke-virtual {v11}, Lca/Y;->a()Ljava/util/Map;

    .line 561
    .line 562
    .line 563
    move-result-object v8

    .line 564
    invoke-static {v3}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 565
    .line 566
    .line 567
    move-result-object v9

    .line 568
    invoke-interface {v8, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 569
    .line 570
    .line 571
    move-result-object v8

    .line 572
    check-cast v8, Lca/X;

    .line 573
    .line 574
    if-nez v8, :cond_9

    .line 575
    .line 576
    new-instance v8, Lca/X;

    .line 577
    .line 578
    invoke-static {v3}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 579
    .line 580
    .line 581
    move-result-object v9

    .line 582
    invoke-direct {v8, v9}, Lca/X;-><init>(Lib/d;)V

    .line 583
    .line 584
    .line 585
    invoke-virtual {v11}, Lca/Y;->a()Ljava/util/Map;

    .line 586
    .line 587
    .line 588
    move-result-object v9

    .line 589
    invoke-static {v3}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 590
    .line 591
    .line 592
    move-result-object v3

    .line 593
    invoke-interface {v9, v3, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 594
    .line 595
    .line 596
    :cond_9
    new-instance v3, LQ9/b$i;

    .line 597
    .line 598
    invoke-direct {v3, v1}, LQ9/b$i;-><init>(LQ9/b;)V

    .line 599
    .line 600
    .line 601
    invoke-direct {v2, v0, v6, v8, v3}, LU9/r;-><init>(Ljava/lang/String;[Lca/b;Lca/X;Lkotlin/jvm/functions/Function1;)V

    .line 602
    .line 603
    .line 604
    invoke-virtual {v5}, LX9/g;->s()Ljava/util/Map;

    .line 605
    .line 606
    .line 607
    move-result-object v3

    .line 608
    invoke-interface {v3, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 609
    .line 610
    .line 611
    const-string v0, "reloadAppAsync"

    .line 612
    .line 613
    const-class v2, LL9/s;

    .line 614
    .line 615
    invoke-static {v4, v2}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 616
    .line 617
    .line 618
    move-result v2

    .line 619
    if-eqz v2, :cond_a

    .line 620
    .line 621
    new-instance v2, LU9/f;

    .line 622
    .line 623
    const/4 v3, 0x0

    .line 624
    new-array v3, v3, [Lca/b;

    .line 625
    .line 626
    new-instance v4, LQ9/b$a;

    .line 627
    .line 628
    invoke-direct {v4, v1}, LQ9/b$a;-><init>(LQ9/b;)V

    .line 629
    .line 630
    .line 631
    invoke-direct {v2, v0, v3, v4}, LU9/f;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function2;)V

    .line 632
    .line 633
    .line 634
    goto/16 :goto_2

    .line 635
    .line 636
    :cond_a
    invoke-virtual {v5}, LX9/g;->p()Lca/a0;

    .line 637
    .line 638
    .line 639
    move-result-object v2

    .line 640
    new-instance v3, Lkotlin/Pair;

    .line 641
    .line 642
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 643
    .line 644
    .line 645
    move-result-object v6

    .line 646
    invoke-direct {v3, v6, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 647
    .line 648
    .line 649
    invoke-virtual {v7}, Lca/d;->a()Ljava/util/Map;

    .line 650
    .line 651
    .line 652
    move-result-object v6

    .line 653
    invoke-interface {v6, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 654
    .line 655
    .line 656
    move-result-object v3

    .line 657
    check-cast v3, Lca/b;

    .line 658
    .line 659
    if-nez v3, :cond_b

    .line 660
    .line 661
    sget-object v3, LQ9/b$b;->q:LQ9/b$b;

    .line 662
    .line 663
    new-instance v6, Lca/b;

    .line 664
    .line 665
    new-instance v7, Lca/P;

    .line 666
    .line 667
    invoke-static {v4}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 668
    .line 669
    .line 670
    move-result-object v8

    .line 671
    const/4 v9, 0x0

    .line 672
    invoke-direct {v7, v8, v9, v3}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    .line 673
    .line 674
    .line 675
    invoke-direct {v6, v7, v2}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    .line 676
    .line 677
    .line 678
    move-object v3, v6

    .line 679
    :cond_b
    filled-new-array {v3}, [Lca/b;

    .line 680
    .line 681
    .line 682
    move-result-object v2

    .line 683
    new-instance v3, LQ9/b$c;

    .line 684
    .line 685
    invoke-direct {v3, v1}, LQ9/b$c;-><init>(LQ9/b;)V

    .line 686
    .line 687
    .line 688
    const-class v6, LMa/D;

    .line 689
    .line 690
    sget-object v7, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 691
    .line 692
    invoke-static {v6, v7}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 693
    .line 694
    .line 695
    move-result v7

    .line 696
    if-eqz v7, :cond_c

    .line 697
    .line 698
    new-instance v4, LU9/l;

    .line 699
    .line 700
    invoke-direct {v4, v0, v2, v3}, LU9/l;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 701
    .line 702
    .line 703
    :goto_1
    move-object v2, v4

    .line 704
    goto :goto_2

    .line 705
    :cond_c
    sget-object v7, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 706
    .line 707
    invoke-static {v6, v7}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 708
    .line 709
    .line 710
    move-result v7

    .line 711
    if-eqz v7, :cond_d

    .line 712
    .line 713
    new-instance v4, LU9/h;

    .line 714
    .line 715
    invoke-direct {v4, v0, v2, v3}, LU9/h;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 716
    .line 717
    .line 718
    goto :goto_1

    .line 719
    :cond_d
    sget-object v7, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    .line 720
    .line 721
    invoke-static {v6, v7}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 722
    .line 723
    .line 724
    move-result v7

    .line 725
    if-eqz v7, :cond_e

    .line 726
    .line 727
    new-instance v4, LU9/i;

    .line 728
    .line 729
    invoke-direct {v4, v0, v2, v3}, LU9/i;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 730
    .line 731
    .line 732
    goto :goto_1

    .line 733
    :cond_e
    sget-object v7, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 734
    .line 735
    invoke-static {v6, v7}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 736
    .line 737
    .line 738
    move-result v7

    .line 739
    if-eqz v7, :cond_f

    .line 740
    .line 741
    new-instance v4, LU9/j;

    .line 742
    .line 743
    invoke-direct {v4, v0, v2, v3}, LU9/j;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 744
    .line 745
    .line 746
    goto :goto_1

    .line 747
    :cond_f
    invoke-static {v6, v4}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 748
    .line 749
    .line 750
    move-result v4

    .line 751
    if-eqz v4, :cond_10

    .line 752
    .line 753
    new-instance v4, LU9/n;

    .line 754
    .line 755
    invoke-direct {v4, v0, v2, v3}, LU9/n;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 756
    .line 757
    .line 758
    goto :goto_1

    .line 759
    :cond_10
    new-instance v4, LU9/s;

    .line 760
    .line 761
    invoke-direct {v4, v0, v2, v3}, LU9/s;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 762
    .line 763
    .line 764
    goto :goto_1

    .line 765
    :goto_2
    invoke-virtual {v5}, LX9/g;->n()Ljava/util/Map;

    .line 766
    .line 767
    .line 768
    move-result-object v3

    .line 769
    invoke-interface {v3, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 770
    .line 771
    .line 772
    invoke-virtual {v5}, LW9/a;->w()LW9/e;

    .line 773
    .line 774
    .line 775
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 776
    invoke-static {}, Lb3/a;->f()V

    .line 777
    .line 778
    .line 779
    return-object v0

    .line 780
    :goto_3
    invoke-static {}, Lb3/a;->f()V

    .line 781
    .line 782
    .line 783
    throw v0
.end method
