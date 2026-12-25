.class public final Ll9/a;
.super LW9/c;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u0011\u0010\n\u001a\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\u0008\u0008\u0010\t\u00a8\u0006\u000b"
    }
    d2 = {
        "Ll9/a;",
        "LW9/c;",
        "<init>",
        "()V",
        "LW9/e;",
        "d",
        "()LW9/e;",
        "Landroid/app/Activity;",
        "n",
        "()Landroid/app/Activity;",
        "currentActivity",
        "expo-dev-menu_release"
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
.method static constructor <clinit>()V
    .locals 0

    .line 1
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


# virtual methods
.method public d()LW9/e;
    .locals 15

    .line 1
    const-class v0, Lcom/facebook/react/bridge/ReadableArray;

    .line 2
    .line 3
    const-class v1, LMa/D;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    new-instance v3, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v2, ".ModuleDefinition"

    .line 18
    .line 19
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    new-instance v3, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 29
    .line 30
    .line 31
    const-string v4, "["

    .line 32
    .line 33
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v4, "ExpoModulesCore"

    .line 37
    .line 38
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string v4, "] "

    .line 42
    .line 43
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-static {v2}, Lb3/a;->c(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    :try_start_0
    new-instance v2, LW9/d;

    .line 57
    .line 58
    invoke-direct {v2, p0}, LW9/d;-><init>(LW9/c;)V

    .line 59
    .line 60
    .line 61
    const-string v3, "ExpoDevMenu"

    .line 62
    .line 63
    invoke-virtual {v2, v3}, LW9/a;->u(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    const-string v3, "openMenu"

    .line 67
    .line 68
    const/4 v4, 0x0

    .line 69
    new-array v5, v4, [Lca/b;

    .line 70
    .line 71
    new-instance v6, Ll9/a$a;

    .line 72
    .line 73
    invoke-direct {v6, p0}, Ll9/a$a;-><init>(Ll9/a;)V

    .line 74
    .line 75
    .line 76
    sget-object v7, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 77
    .line 78
    invoke-static {v1, v7}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 82
    const-class v9, Ljava/lang/String;

    .line 83
    .line 84
    sget-object v10, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 85
    .line 86
    sget-object v11, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    .line 87
    .line 88
    sget-object v12, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 89
    .line 90
    if-eqz v8, :cond_0

    .line 91
    .line 92
    :try_start_1
    new-instance v8, LU9/l;

    .line 93
    .line 94
    invoke-direct {v8, v3, v5, v6}, LU9/l;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 95
    .line 96
    .line 97
    goto :goto_0

    .line 98
    :catchall_0
    move-exception v0

    .line 99
    goto/16 :goto_5

    .line 100
    .line 101
    :cond_0
    invoke-static {v1, v12}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v8

    .line 105
    if-eqz v8, :cond_1

    .line 106
    .line 107
    new-instance v8, LU9/h;

    .line 108
    .line 109
    invoke-direct {v8, v3, v5, v6}, LU9/h;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 110
    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_1
    invoke-static {v1, v11}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v8

    .line 117
    if-eqz v8, :cond_2

    .line 118
    .line 119
    new-instance v8, LU9/i;

    .line 120
    .line 121
    invoke-direct {v8, v3, v5, v6}, LU9/i;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 122
    .line 123
    .line 124
    goto :goto_0

    .line 125
    :cond_2
    invoke-static {v1, v10}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result v8

    .line 129
    if-eqz v8, :cond_3

    .line 130
    .line 131
    new-instance v8, LU9/j;

    .line 132
    .line 133
    invoke-direct {v8, v3, v5, v6}, LU9/j;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 134
    .line 135
    .line 136
    goto :goto_0

    .line 137
    :cond_3
    invoke-static {v1, v9}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result v8

    .line 141
    if-eqz v8, :cond_4

    .line 142
    .line 143
    new-instance v8, LU9/n;

    .line 144
    .line 145
    invoke-direct {v8, v3, v5, v6}, LU9/n;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 146
    .line 147
    .line 148
    goto :goto_0

    .line 149
    :cond_4
    new-instance v8, LU9/s;

    .line 150
    .line 151
    invoke-direct {v8, v3, v5, v6}, LU9/s;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 152
    .line 153
    .line 154
    :goto_0
    invoke-virtual {v2}, LX9/g;->n()Ljava/util/Map;

    .line 155
    .line 156
    .line 157
    move-result-object v5

    .line 158
    invoke-interface {v5, v3, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    const-string v3, "closeMenu"

    .line 162
    .line 163
    new-array v5, v4, [Lca/b;

    .line 164
    .line 165
    new-instance v6, Ll9/a$b;

    .line 166
    .line 167
    invoke-direct {v6}, Ll9/a$b;-><init>()V

    .line 168
    .line 169
    .line 170
    invoke-static {v1, v7}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    move-result v8

    .line 174
    if-eqz v8, :cond_5

    .line 175
    .line 176
    new-instance v8, LU9/l;

    .line 177
    .line 178
    invoke-direct {v8, v3, v5, v6}, LU9/l;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 179
    .line 180
    .line 181
    goto :goto_1

    .line 182
    :cond_5
    invoke-static {v1, v12}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    move-result v8

    .line 186
    if-eqz v8, :cond_6

    .line 187
    .line 188
    new-instance v8, LU9/h;

    .line 189
    .line 190
    invoke-direct {v8, v3, v5, v6}, LU9/h;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 191
    .line 192
    .line 193
    goto :goto_1

    .line 194
    :cond_6
    invoke-static {v1, v11}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    move-result v8

    .line 198
    if-eqz v8, :cond_7

    .line 199
    .line 200
    new-instance v8, LU9/i;

    .line 201
    .line 202
    invoke-direct {v8, v3, v5, v6}, LU9/i;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 203
    .line 204
    .line 205
    goto :goto_1

    .line 206
    :cond_7
    invoke-static {v1, v10}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    move-result v8

    .line 210
    if-eqz v8, :cond_8

    .line 211
    .line 212
    new-instance v8, LU9/j;

    .line 213
    .line 214
    invoke-direct {v8, v3, v5, v6}, LU9/j;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 215
    .line 216
    .line 217
    goto :goto_1

    .line 218
    :cond_8
    invoke-static {v1, v9}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    move-result v8

    .line 222
    if-eqz v8, :cond_9

    .line 223
    .line 224
    new-instance v8, LU9/n;

    .line 225
    .line 226
    invoke-direct {v8, v3, v5, v6}, LU9/n;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 227
    .line 228
    .line 229
    goto :goto_1

    .line 230
    :cond_9
    new-instance v8, LU9/s;

    .line 231
    .line 232
    invoke-direct {v8, v3, v5, v6}, LU9/s;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 233
    .line 234
    .line 235
    :goto_1
    invoke-virtual {v2}, LX9/g;->n()Ljava/util/Map;

    .line 236
    .line 237
    .line 238
    move-result-object v5

    .line 239
    invoke-interface {v5, v3, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    const-string v3, "hideMenu"

    .line 243
    .line 244
    new-array v5, v4, [Lca/b;

    .line 245
    .line 246
    new-instance v6, Ll9/a$c;

    .line 247
    .line 248
    invoke-direct {v6}, Ll9/a$c;-><init>()V

    .line 249
    .line 250
    .line 251
    invoke-static {v1, v7}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 252
    .line 253
    .line 254
    move-result v8

    .line 255
    if-eqz v8, :cond_a

    .line 256
    .line 257
    new-instance v8, LU9/l;

    .line 258
    .line 259
    invoke-direct {v8, v3, v5, v6}, LU9/l;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 260
    .line 261
    .line 262
    goto :goto_2

    .line 263
    :cond_a
    invoke-static {v1, v12}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 264
    .line 265
    .line 266
    move-result v8

    .line 267
    if-eqz v8, :cond_b

    .line 268
    .line 269
    new-instance v8, LU9/h;

    .line 270
    .line 271
    invoke-direct {v8, v3, v5, v6}, LU9/h;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 272
    .line 273
    .line 274
    goto :goto_2

    .line 275
    :cond_b
    invoke-static {v1, v11}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 276
    .line 277
    .line 278
    move-result v8

    .line 279
    if-eqz v8, :cond_c

    .line 280
    .line 281
    new-instance v8, LU9/i;

    .line 282
    .line 283
    invoke-direct {v8, v3, v5, v6}, LU9/i;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 284
    .line 285
    .line 286
    goto :goto_2

    .line 287
    :cond_c
    invoke-static {v1, v10}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 288
    .line 289
    .line 290
    move-result v8

    .line 291
    if-eqz v8, :cond_d

    .line 292
    .line 293
    new-instance v8, LU9/j;

    .line 294
    .line 295
    invoke-direct {v8, v3, v5, v6}, LU9/j;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 296
    .line 297
    .line 298
    goto :goto_2

    .line 299
    :cond_d
    invoke-static {v1, v9}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 300
    .line 301
    .line 302
    move-result v8

    .line 303
    if-eqz v8, :cond_e

    .line 304
    .line 305
    new-instance v8, LU9/n;

    .line 306
    .line 307
    invoke-direct {v8, v3, v5, v6}, LU9/n;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 308
    .line 309
    .line 310
    goto :goto_2

    .line 311
    :cond_e
    new-instance v8, LU9/s;

    .line 312
    .line 313
    invoke-direct {v8, v3, v5, v6}, LU9/s;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 314
    .line 315
    .line 316
    :goto_2
    invoke-virtual {v2}, LX9/g;->n()Ljava/util/Map;

    .line 317
    .line 318
    .line 319
    move-result-object v5

    .line 320
    invoke-interface {v5, v3, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    const-string v3, "addDevMenuCallbacks"

    .line 324
    .line 325
    const-class v5, LL9/s;

    .line 326
    .line 327
    invoke-static {v0, v5}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 328
    .line 329
    .line 330
    move-result v5

    .line 331
    if-eqz v5, :cond_f

    .line 332
    .line 333
    new-instance v0, LU9/f;

    .line 334
    .line 335
    new-array v1, v4, [Lca/b;

    .line 336
    .line 337
    new-instance v4, Ll9/a$d;

    .line 338
    .line 339
    invoke-direct {v4}, Ll9/a$d;-><init>()V

    .line 340
    .line 341
    .line 342
    invoke-direct {v0, v3, v1, v4}, LU9/f;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function2;)V

    .line 343
    .line 344
    .line 345
    goto/16 :goto_4

    .line 346
    .line 347
    :cond_f
    invoke-virtual {v2}, LX9/g;->p()Lca/a0;

    .line 348
    .line 349
    .line 350
    move-result-object v5

    .line 351
    sget-object v6, Lca/d;->a:Lca/d;

    .line 352
    .line 353
    new-instance v8, Lkotlin/Pair;

    .line 354
    .line 355
    invoke-static {v0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 356
    .line 357
    .line 358
    move-result-object v13

    .line 359
    sget-object v14, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 360
    .line 361
    invoke-direct {v8, v13, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 362
    .line 363
    .line 364
    invoke-virtual {v6}, Lca/d;->a()Ljava/util/Map;

    .line 365
    .line 366
    .line 367
    move-result-object v6

    .line 368
    invoke-interface {v6, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 369
    .line 370
    .line 371
    move-result-object v6

    .line 372
    check-cast v6, Lca/b;

    .line 373
    .line 374
    if-nez v6, :cond_10

    .line 375
    .line 376
    sget-object v6, Ll9/a$e;->q:Ll9/a$e;

    .line 377
    .line 378
    new-instance v8, Lca/b;

    .line 379
    .line 380
    new-instance v13, Lca/P;

    .line 381
    .line 382
    invoke-static {v0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 383
    .line 384
    .line 385
    move-result-object v0

    .line 386
    invoke-direct {v13, v0, v4, v6}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    .line 387
    .line 388
    .line 389
    invoke-direct {v8, v13, v5}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    .line 390
    .line 391
    .line 392
    move-object v6, v8

    .line 393
    :cond_10
    filled-new-array {v6}, [Lca/b;

    .line 394
    .line 395
    .line 396
    move-result-object v0

    .line 397
    new-instance v4, Ll9/a$f;

    .line 398
    .line 399
    invoke-direct {v4}, Ll9/a$f;-><init>()V

    .line 400
    .line 401
    .line 402
    invoke-static {v1, v7}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 403
    .line 404
    .line 405
    move-result v5

    .line 406
    if-eqz v5, :cond_11

    .line 407
    .line 408
    new-instance v1, LU9/l;

    .line 409
    .line 410
    invoke-direct {v1, v3, v0, v4}, LU9/l;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 411
    .line 412
    .line 413
    :goto_3
    move-object v0, v1

    .line 414
    goto :goto_4

    .line 415
    :cond_11
    invoke-static {v1, v12}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 416
    .line 417
    .line 418
    move-result v5

    .line 419
    if-eqz v5, :cond_12

    .line 420
    .line 421
    new-instance v1, LU9/h;

    .line 422
    .line 423
    invoke-direct {v1, v3, v0, v4}, LU9/h;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 424
    .line 425
    .line 426
    goto :goto_3

    .line 427
    :cond_12
    invoke-static {v1, v11}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 428
    .line 429
    .line 430
    move-result v5

    .line 431
    if-eqz v5, :cond_13

    .line 432
    .line 433
    new-instance v1, LU9/i;

    .line 434
    .line 435
    invoke-direct {v1, v3, v0, v4}, LU9/i;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 436
    .line 437
    .line 438
    goto :goto_3

    .line 439
    :cond_13
    invoke-static {v1, v10}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 440
    .line 441
    .line 442
    move-result v5

    .line 443
    if-eqz v5, :cond_14

    .line 444
    .line 445
    new-instance v1, LU9/j;

    .line 446
    .line 447
    invoke-direct {v1, v3, v0, v4}, LU9/j;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 448
    .line 449
    .line 450
    goto :goto_3

    .line 451
    :cond_14
    invoke-static {v1, v9}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 452
    .line 453
    .line 454
    move-result v1

    .line 455
    if-eqz v1, :cond_15

    .line 456
    .line 457
    new-instance v1, LU9/n;

    .line 458
    .line 459
    invoke-direct {v1, v3, v0, v4}, LU9/n;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 460
    .line 461
    .line 462
    goto :goto_3

    .line 463
    :cond_15
    new-instance v1, LU9/s;

    .line 464
    .line 465
    invoke-direct {v1, v3, v0, v4}, LU9/s;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 466
    .line 467
    .line 468
    goto :goto_3

    .line 469
    :goto_4
    invoke-virtual {v2}, LX9/g;->n()Ljava/util/Map;

    .line 470
    .line 471
    .line 472
    move-result-object v1

    .line 473
    invoke-interface {v1, v3, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 474
    .line 475
    .line 476
    invoke-virtual {v2}, LW9/a;->y()Ljava/util/Map;

    .line 477
    .line 478
    .line 479
    move-result-object v0

    .line 480
    sget-object v1, LS9/f;->r:LS9/f;

    .line 481
    .line 482
    new-instance v3, LS9/a;

    .line 483
    .line 484
    new-instance v4, Ll9/a$g;

    .line 485
    .line 486
    invoke-direct {v4}, Ll9/a$g;-><init>()V

    .line 487
    .line 488
    .line 489
    invoke-direct {v3, v1, v4}, LS9/a;-><init>(LS9/f;Lab/a;)V

    .line 490
    .line 491
    .line 492
    invoke-interface {v0, v1, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 493
    .line 494
    .line 495
    invoke-virtual {v2}, LW9/a;->w()LW9/e;

    .line 496
    .line 497
    .line 498
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 499
    invoke-static {}, Lb3/a;->f()V

    .line 500
    .line 501
    .line 502
    return-object v0

    .line 503
    :goto_5
    invoke-static {}, Lb3/a;->f()V

    .line 504
    .line 505
    .line 506
    throw v0
.end method

.method public final n()Landroid/app/Activity;
    .locals 1

    .line 1
    invoke-virtual {p0}, LW9/c;->a()LL9/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LL9/c;->a()Landroid/app/Activity;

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
    new-instance v0, LT9/h;

    .line 13
    .line 14
    invoke-direct {v0}, LT9/h;-><init>()V

    .line 15
    .line 16
    .line 17
    throw v0
.end method
