.class public final Lcom/lalstef/selfcall/panicgesture/a;
.super LW9/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/lalstef/selfcall/panicgesture/a$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u0000 \u00052\u00020\u0001:\u0001\u0007B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0008"
    }
    d2 = {
        "Lcom/lalstef/selfcall/panicgesture/a;",
        "LW9/c;",
        "<init>",
        "()V",
        "LW9/e;",
        "d",
        "()LW9/e;",
        "a",
        "panic-gesture_release"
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
.field private static final d:Lcom/lalstef/selfcall/panicgesture/a$a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/lalstef/selfcall/panicgesture/a$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/lalstef/selfcall/panicgesture/a$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/lalstef/selfcall/panicgesture/a;->d:Lcom/lalstef/selfcall/panicgesture/a$a;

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
    const-class v0, Ljava/lang/Boolean;

    .line 2
    .line 3
    const-class v1, Ljava/lang/Void;

    .line 4
    .line 5
    const-class v2, LL9/s;

    .line 6
    .line 7
    const-class v3, Ljava/lang/Object;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object v4

    .line 13
    new-instance v5, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v4, ".ModuleDefinition"

    .line 22
    .line 23
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    new-instance v5, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    .line 34
    .line 35
    const-string v6, "["

    .line 36
    .line 37
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v6, "ExpoModulesCore"

    .line 41
    .line 42
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v6, "] "

    .line 46
    .line 47
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    invoke-static {v4}, Lb3/a;->c(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    :try_start_0
    new-instance v4, LW9/d;

    .line 61
    .line 62
    invoke-direct {v4, p0}, LW9/d;-><init>(LW9/c;)V

    .line 63
    .line 64
    .line 65
    const-string v5, "PanicGesture"

    .line 66
    .line 67
    invoke-virtual {v4, v5}, LW9/a;->u(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    const-string v5, "onArmedChanged"

    .line 71
    .line 72
    filled-new-array {v5}, [Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v5

    .line 76
    invoke-virtual {v4, v5}, LX9/g;->g([Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v4}, LW9/a;->y()Ljava/util/Map;

    .line 80
    .line 81
    .line 82
    move-result-object v5

    .line 83
    sget-object v6, LS9/f;->q:LS9/f;

    .line 84
    .line 85
    new-instance v7, LS9/a;

    .line 86
    .line 87
    new-instance v8, Lcom/lalstef/selfcall/panicgesture/a$l;

    .line 88
    .line 89
    invoke-direct {v8, p0}, Lcom/lalstef/selfcall/panicgesture/a$l;-><init>(Lcom/lalstef/selfcall/panicgesture/a;)V

    .line 90
    .line 91
    .line 92
    invoke-direct {v7, v6, v8}, LS9/a;-><init>(LS9/f;Lab/a;)V

    .line 93
    .line 94
    .line 95
    invoke-interface {v5, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v4}, LW9/a;->y()Ljava/util/Map;

    .line 99
    .line 100
    .line 101
    move-result-object v5

    .line 102
    sget-object v6, LS9/f;->r:LS9/f;

    .line 103
    .line 104
    new-instance v7, LS9/a;

    .line 105
    .line 106
    new-instance v8, Lcom/lalstef/selfcall/panicgesture/a$m;

    .line 107
    .line 108
    invoke-direct {v8}, Lcom/lalstef/selfcall/panicgesture/a$m;-><init>()V

    .line 109
    .line 110
    .line 111
    invoke-direct {v7, v6, v8}, LS9/a;-><init>(LS9/f;Lab/a;)V

    .line 112
    .line 113
    .line 114
    invoke-interface {v5, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    const-string v5, "isArmed"

    .line 118
    .line 119
    new-instance v6, LU9/r;

    .line 120
    .line 121
    const/4 v7, 0x0

    .line 122
    new-array v8, v7, [Lca/b;

    .line 123
    .line 124
    sget-object v9, Lca/Y;->a:Lca/Y;

    .line 125
    .line 126
    invoke-virtual {v9}, Lca/Y;->a()Ljava/util/Map;

    .line 127
    .line 128
    .line 129
    move-result-object v10

    .line 130
    invoke-static {v3}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 131
    .line 132
    .line 133
    move-result-object v11

    .line 134
    invoke-interface {v10, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v10

    .line 138
    check-cast v10, Lca/X;

    .line 139
    .line 140
    if-nez v10, :cond_0

    .line 141
    .line 142
    new-instance v10, Lca/X;

    .line 143
    .line 144
    invoke-static {v3}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 145
    .line 146
    .line 147
    move-result-object v11

    .line 148
    invoke-direct {v10, v11}, Lca/X;-><init>(Lib/d;)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v9}, Lca/Y;->a()Ljava/util/Map;

    .line 152
    .line 153
    .line 154
    move-result-object v11

    .line 155
    invoke-static {v3}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 156
    .line 157
    .line 158
    move-result-object v12

    .line 159
    invoke-interface {v11, v12, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    goto :goto_0

    .line 163
    :catchall_0
    move-exception v0

    .line 164
    goto/16 :goto_3

    .line 165
    .line 166
    :cond_0
    :goto_0
    new-instance v11, Lcom/lalstef/selfcall/panicgesture/a$i;

    .line 167
    .line 168
    invoke-direct {v11}, Lcom/lalstef/selfcall/panicgesture/a$i;-><init>()V

    .line 169
    .line 170
    .line 171
    invoke-direct {v6, v5, v8, v10, v11}, LU9/r;-><init>(Ljava/lang/String;[Lca/b;Lca/X;Lkotlin/jvm/functions/Function1;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v4}, LX9/g;->s()Ljava/util/Map;

    .line 175
    .line 176
    .line 177
    move-result-object v8

    .line 178
    invoke-interface {v8, v5, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    const-string v5, "setConfigured"

    .line 182
    .line 183
    new-instance v6, LU9/r;

    .line 184
    .line 185
    invoke-virtual {v4}, LX9/g;->p()Lca/a0;

    .line 186
    .line 187
    .line 188
    move-result-object v8

    .line 189
    sget-object v10, Lca/d;->a:Lca/d;

    .line 190
    .line 191
    new-instance v11, Lkotlin/Pair;

    .line 192
    .line 193
    invoke-static {v0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 194
    .line 195
    .line 196
    move-result-object v12

    .line 197
    sget-object v13, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 198
    .line 199
    invoke-direct {v11, v12, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 200
    .line 201
    .line 202
    invoke-virtual {v10}, Lca/d;->a()Ljava/util/Map;

    .line 203
    .line 204
    .line 205
    move-result-object v12

    .line 206
    invoke-interface {v12, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v11

    .line 210
    check-cast v11, Lca/b;

    .line 211
    .line 212
    if-nez v11, :cond_1

    .line 213
    .line 214
    sget-object v11, Lcom/lalstef/selfcall/panicgesture/a$g;->q:Lcom/lalstef/selfcall/panicgesture/a$g;

    .line 215
    .line 216
    new-instance v12, Lca/b;

    .line 217
    .line 218
    new-instance v14, Lca/P;

    .line 219
    .line 220
    invoke-static {v0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    invoke-direct {v14, v0, v7, v11}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    .line 225
    .line 226
    .line 227
    invoke-direct {v12, v14, v8}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    .line 228
    .line 229
    .line 230
    move-object v11, v12

    .line 231
    :cond_1
    filled-new-array {v11}, [Lca/b;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    invoke-virtual {v9}, Lca/Y;->a()Ljava/util/Map;

    .line 236
    .line 237
    .line 238
    move-result-object v8

    .line 239
    invoke-static {v1}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 240
    .line 241
    .line 242
    move-result-object v11

    .line 243
    invoke-interface {v8, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    move-result-object v8

    .line 247
    check-cast v8, Lca/X;

    .line 248
    .line 249
    if-nez v8, :cond_2

    .line 250
    .line 251
    new-instance v8, Lca/X;

    .line 252
    .line 253
    invoke-static {v1}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 254
    .line 255
    .line 256
    move-result-object v11

    .line 257
    invoke-direct {v8, v11}, Lca/X;-><init>(Lib/d;)V

    .line 258
    .line 259
    .line 260
    invoke-virtual {v9}, Lca/Y;->a()Ljava/util/Map;

    .line 261
    .line 262
    .line 263
    move-result-object v11

    .line 264
    invoke-static {v1}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 265
    .line 266
    .line 267
    move-result-object v1

    .line 268
    invoke-interface {v11, v1, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    :cond_2
    new-instance v1, Lcom/lalstef/selfcall/panicgesture/a$h;

    .line 272
    .line 273
    invoke-direct {v1, p0}, Lcom/lalstef/selfcall/panicgesture/a$h;-><init>(Lcom/lalstef/selfcall/panicgesture/a;)V

    .line 274
    .line 275
    .line 276
    invoke-direct {v6, v5, v0, v8, v1}, LU9/r;-><init>(Ljava/lang/String;[Lca/b;Lca/X;Lkotlin/jvm/functions/Function1;)V

    .line 277
    .line 278
    .line 279
    invoke-virtual {v4}, LX9/g;->s()Ljava/util/Map;

    .line 280
    .line 281
    .line 282
    move-result-object v0

    .line 283
    invoke-interface {v0, v5, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 284
    .line 285
    .line 286
    const-string v0, "arm"

    .line 287
    .line 288
    new-instance v1, LU9/r;

    .line 289
    .line 290
    new-array v5, v7, [Lca/b;

    .line 291
    .line 292
    invoke-virtual {v9}, Lca/Y;->a()Ljava/util/Map;

    .line 293
    .line 294
    .line 295
    move-result-object v6

    .line 296
    invoke-static {v3}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 297
    .line 298
    .line 299
    move-result-object v8

    .line 300
    invoke-interface {v6, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v6

    .line 304
    check-cast v6, Lca/X;

    .line 305
    .line 306
    if-nez v6, :cond_3

    .line 307
    .line 308
    new-instance v6, Lca/X;

    .line 309
    .line 310
    invoke-static {v3}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 311
    .line 312
    .line 313
    move-result-object v8

    .line 314
    invoke-direct {v6, v8}, Lca/X;-><init>(Lib/d;)V

    .line 315
    .line 316
    .line 317
    invoke-virtual {v9}, Lca/Y;->a()Ljava/util/Map;

    .line 318
    .line 319
    .line 320
    move-result-object v8

    .line 321
    invoke-static {v3}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 322
    .line 323
    .line 324
    move-result-object v11

    .line 325
    invoke-interface {v8, v11, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 326
    .line 327
    .line 328
    :cond_3
    new-instance v8, Lcom/lalstef/selfcall/panicgesture/a$j;

    .line 329
    .line 330
    invoke-direct {v8, p0}, Lcom/lalstef/selfcall/panicgesture/a$j;-><init>(Lcom/lalstef/selfcall/panicgesture/a;)V

    .line 331
    .line 332
    .line 333
    invoke-direct {v1, v0, v5, v6, v8}, LU9/r;-><init>(Ljava/lang/String;[Lca/b;Lca/X;Lkotlin/jvm/functions/Function1;)V

    .line 334
    .line 335
    .line 336
    invoke-virtual {v4}, LX9/g;->s()Ljava/util/Map;

    .line 337
    .line 338
    .line 339
    move-result-object v5

    .line 340
    invoke-interface {v5, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 341
    .line 342
    .line 343
    const-string v0, "disarm"

    .line 344
    .line 345
    new-instance v1, LU9/r;

    .line 346
    .line 347
    new-array v5, v7, [Lca/b;

    .line 348
    .line 349
    invoke-virtual {v9}, Lca/Y;->a()Ljava/util/Map;

    .line 350
    .line 351
    .line 352
    move-result-object v6

    .line 353
    invoke-static {v3}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 354
    .line 355
    .line 356
    move-result-object v8

    .line 357
    invoke-interface {v6, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 358
    .line 359
    .line 360
    move-result-object v6

    .line 361
    check-cast v6, Lca/X;

    .line 362
    .line 363
    if-nez v6, :cond_4

    .line 364
    .line 365
    new-instance v6, Lca/X;

    .line 366
    .line 367
    invoke-static {v3}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 368
    .line 369
    .line 370
    move-result-object v8

    .line 371
    invoke-direct {v6, v8}, Lca/X;-><init>(Lib/d;)V

    .line 372
    .line 373
    .line 374
    invoke-virtual {v9}, Lca/Y;->a()Ljava/util/Map;

    .line 375
    .line 376
    .line 377
    move-result-object v8

    .line 378
    invoke-static {v3}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 379
    .line 380
    .line 381
    move-result-object v3

    .line 382
    invoke-interface {v8, v3, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 383
    .line 384
    .line 385
    :cond_4
    new-instance v3, Lcom/lalstef/selfcall/panicgesture/a$k;

    .line 386
    .line 387
    invoke-direct {v3, p0}, Lcom/lalstef/selfcall/panicgesture/a$k;-><init>(Lcom/lalstef/selfcall/panicgesture/a;)V

    .line 388
    .line 389
    .line 390
    invoke-direct {v1, v0, v5, v6, v3}, LU9/r;-><init>(Ljava/lang/String;[Lca/b;Lca/X;Lkotlin/jvm/functions/Function1;)V

    .line 391
    .line 392
    .line 393
    invoke-virtual {v4}, LX9/g;->s()Ljava/util/Map;

    .line 394
    .line 395
    .line 396
    move-result-object v3

    .line 397
    invoke-interface {v3, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 398
    .line 399
    .line 400
    const-string v0, "requestAddTile"

    .line 401
    .line 402
    invoke-static {v2, v2}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 403
    .line 404
    .line 405
    move-result v1

    .line 406
    if-eqz v1, :cond_5

    .line 407
    .line 408
    new-instance v1, LU9/f;

    .line 409
    .line 410
    new-array v2, v7, [Lca/b;

    .line 411
    .line 412
    new-instance v3, Lcom/lalstef/selfcall/panicgesture/a$d;

    .line 413
    .line 414
    invoke-direct {v3, p0}, Lcom/lalstef/selfcall/panicgesture/a$d;-><init>(Lcom/lalstef/selfcall/panicgesture/a;)V

    .line 415
    .line 416
    .line 417
    invoke-direct {v1, v0, v2, v3}, LU9/f;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function2;)V

    .line 418
    .line 419
    .line 420
    goto/16 :goto_2

    .line 421
    .line 422
    :cond_5
    invoke-virtual {v4}, LX9/g;->p()Lca/a0;

    .line 423
    .line 424
    .line 425
    move-result-object v1

    .line 426
    new-instance v3, Lkotlin/Pair;

    .line 427
    .line 428
    invoke-static {v2}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 429
    .line 430
    .line 431
    move-result-object v5

    .line 432
    invoke-direct {v3, v5, v13}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 433
    .line 434
    .line 435
    invoke-virtual {v10}, Lca/d;->a()Ljava/util/Map;

    .line 436
    .line 437
    .line 438
    move-result-object v5

    .line 439
    invoke-interface {v5, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 440
    .line 441
    .line 442
    move-result-object v3

    .line 443
    check-cast v3, Lca/b;

    .line 444
    .line 445
    if-nez v3, :cond_6

    .line 446
    .line 447
    sget-object v3, Lcom/lalstef/selfcall/panicgesture/a$e;->q:Lcom/lalstef/selfcall/panicgesture/a$e;

    .line 448
    .line 449
    new-instance v5, Lca/b;

    .line 450
    .line 451
    new-instance v6, Lca/P;

    .line 452
    .line 453
    invoke-static {v2}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 454
    .line 455
    .line 456
    move-result-object v2

    .line 457
    invoke-direct {v6, v2, v7, v3}, Lca/P;-><init>(Lib/d;ZLab/a;)V

    .line 458
    .line 459
    .line 460
    invoke-direct {v5, v6, v1}, Lca/b;-><init>(Lib/n;Lca/a0;)V

    .line 461
    .line 462
    .line 463
    move-object v3, v5

    .line 464
    :cond_6
    filled-new-array {v3}, [Lca/b;

    .line 465
    .line 466
    .line 467
    move-result-object v1

    .line 468
    new-instance v2, Lcom/lalstef/selfcall/panicgesture/a$f;

    .line 469
    .line 470
    invoke-direct {v2, p0}, Lcom/lalstef/selfcall/panicgesture/a$f;-><init>(Lcom/lalstef/selfcall/panicgesture/a;)V

    .line 471
    .line 472
    .line 473
    const-class v3, LMa/D;

    .line 474
    .line 475
    sget-object v5, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 476
    .line 477
    invoke-static {v3, v5}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 478
    .line 479
    .line 480
    move-result v5

    .line 481
    if-eqz v5, :cond_7

    .line 482
    .line 483
    new-instance v3, LU9/l;

    .line 484
    .line 485
    invoke-direct {v3, v0, v1, v2}, LU9/l;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 486
    .line 487
    .line 488
    :goto_1
    move-object v1, v3

    .line 489
    goto :goto_2

    .line 490
    :cond_7
    sget-object v5, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 491
    .line 492
    invoke-static {v3, v5}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 493
    .line 494
    .line 495
    move-result v5

    .line 496
    if-eqz v5, :cond_8

    .line 497
    .line 498
    new-instance v3, LU9/h;

    .line 499
    .line 500
    invoke-direct {v3, v0, v1, v2}, LU9/h;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 501
    .line 502
    .line 503
    goto :goto_1

    .line 504
    :cond_8
    sget-object v5, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    .line 505
    .line 506
    invoke-static {v3, v5}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 507
    .line 508
    .line 509
    move-result v5

    .line 510
    if-eqz v5, :cond_9

    .line 511
    .line 512
    new-instance v3, LU9/i;

    .line 513
    .line 514
    invoke-direct {v3, v0, v1, v2}, LU9/i;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 515
    .line 516
    .line 517
    goto :goto_1

    .line 518
    :cond_9
    sget-object v5, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 519
    .line 520
    invoke-static {v3, v5}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 521
    .line 522
    .line 523
    move-result v5

    .line 524
    if-eqz v5, :cond_a

    .line 525
    .line 526
    new-instance v3, LU9/j;

    .line 527
    .line 528
    invoke-direct {v3, v0, v1, v2}, LU9/j;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 529
    .line 530
    .line 531
    goto :goto_1

    .line 532
    :cond_a
    const-class v5, Ljava/lang/String;

    .line 533
    .line 534
    invoke-static {v3, v5}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 535
    .line 536
    .line 537
    move-result v3

    .line 538
    if-eqz v3, :cond_b

    .line 539
    .line 540
    new-instance v3, LU9/n;

    .line 541
    .line 542
    invoke-direct {v3, v0, v1, v2}, LU9/n;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 543
    .line 544
    .line 545
    goto :goto_1

    .line 546
    :cond_b
    new-instance v3, LU9/s;

    .line 547
    .line 548
    invoke-direct {v3, v0, v1, v2}, LU9/s;-><init>(Ljava/lang/String;[Lca/b;Lkotlin/jvm/functions/Function1;)V

    .line 549
    .line 550
    .line 551
    goto :goto_1

    .line 552
    :goto_2
    invoke-virtual {v4}, LX9/g;->n()Ljava/util/Map;

    .line 553
    .line 554
    .line 555
    move-result-object v2

    .line 556
    invoke-interface {v2, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 557
    .line 558
    .line 559
    invoke-virtual {v4}, LW9/a;->w()LW9/e;

    .line 560
    .line 561
    .line 562
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 563
    invoke-static {}, Lb3/a;->f()V

    .line 564
    .line 565
    .line 566
    return-object v0

    .line 567
    :goto_3
    invoke-static {}, Lb3/a;->f()V

    .line 568
    .line 569
    .line 570
    throw v0
.end method
