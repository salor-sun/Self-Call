.class final LM8/i0$z$a;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM8/i0$z;->t(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM8/i0$z$a$b;
    }
.end annotation


# instance fields
.field A:Ljava/lang/Object;

.field B:Ljava/lang/Object;

.field C:Ljava/lang/Object;

.field D:Z

.field E:I

.field private synthetic F:Ljava/lang/Object;

.field final synthetic G:LM8/i0;

.field final synthetic H:LM8/M;

.field u:Ljava/lang/Object;

.field v:Ljava/lang/Object;

.field w:Ljava/lang/Object;

.field x:Ljava/lang/Object;

.field y:Ljava/lang/Object;

.field z:Ljava/lang/Object;


# direct methods
.method constructor <init>(LM8/i0;LM8/M;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM8/i0$z$a;->G:LM8/i0;

    .line 2
    .line 3
    iput-object p2, p0, LM8/i0$z$a;->H:LM8/M;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, LSa/m;-><init>(ILQa/e;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private static final C()LM8/T;
    .locals 2

    .line 1
    new-instance v0, LM8/T$x;

    .line 2
    .line 3
    const-string v1, "Billing client was replaced"

    .line 4
    .line 5
    invoke-direct {v0, v1}, LM8/T$x;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public static synthetic z()LM8/T;
    .locals 1

    .line 1
    invoke-static {}, LM8/i0$z$a;->C()LM8/T;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public final A(Lxc/N;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LM8/i0$z$a;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LM8/i0$z$a;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, LM8/i0$z$a;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 3

    .line 1
    new-instance v0, LM8/i0$z$a;

    .line 2
    .line 3
    iget-object v1, p0, LM8/i0$z$a;->G:LM8/i0;

    .line 4
    .line 5
    iget-object v2, p0, LM8/i0$z$a;->H:LM8/M;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, p2}, LM8/i0$z$a;-><init>(LM8/i0;LM8/M;LQa/e;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, LM8/i0$z$a;->F:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 28

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v0, v1, LM8/i0$z$a;->F:Ljava/lang/Object;

    .line 4
    .line 5
    move-object v2, v0

    .line 6
    check-cast v2, Lxc/N;

    .line 7
    .line 8
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v3

    .line 12
    iget v0, v1, LM8/i0$z$a;->E:I

    .line 13
    .line 14
    const/4 v4, 0x2

    .line 15
    const/4 v5, 0x1

    .line 16
    const/4 v6, 0x0

    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    if-eq v0, v5, :cond_1

    .line 20
    .line 21
    if-ne v0, v4, :cond_0

    .line 22
    .line 23
    iget-object v0, v1, LM8/i0$z$a;->C:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v0, LMa/q;

    .line 26
    .line 27
    iget-object v0, v1, LM8/i0$z$a;->B:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v0, LM8/i0$z$a$d;

    .line 30
    .line 31
    iget-object v0, v1, LM8/i0$z$a;->A:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v0, Ljava/util/List;

    .line 34
    .line 35
    iget-object v0, v1, LM8/i0$z$a;->z:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v0, Lcom/android/billingclient/api/a;

    .line 38
    .line 39
    iget-object v0, v1, LM8/i0$z$a;->y:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v0, Lcom/android/billingclient/api/a;

    .line 42
    .line 43
    iget-object v2, v1, LM8/i0$z$a;->x:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v2, Lm7/i;

    .line 46
    .line 47
    iget-object v2, v1, LM8/i0$z$a;->w:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast v2, LM8/i0$a;

    .line 50
    .line 51
    iget-object v2, v1, LM8/i0$z$a;->v:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast v2, LM8/i0$c;

    .line 54
    .line 55
    iget-object v3, v1, LM8/i0$z$a;->u:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v3, LM8/i0$e;

    .line 58
    .line 59
    invoke-static/range {p1 .. p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    move-object v14, v0

    .line 63
    move-object/from16 v0, p1

    .line 64
    .line 65
    goto/16 :goto_16

    .line 66
    .line 67
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 68
    .line 69
    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 70
    .line 71
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    throw v0

    .line 75
    :cond_1
    iget-object v0, v1, LM8/i0$z$a;->v:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast v0, LM8/i0$c;

    .line 78
    .line 79
    iget-object v0, v1, LM8/i0$z$a;->u:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast v0, LM8/i0$e;

    .line 82
    .line 83
    invoke-static/range {p1 .. p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    move-object/from16 v0, p1

    .line 87
    .line 88
    goto/16 :goto_7

    .line 89
    .line 90
    :cond_2
    invoke-static/range {p1 .. p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    iget-object v0, v1, LM8/i0$z$a;->G:LM8/i0;

    .line 94
    .line 95
    invoke-static {v0}, LM8/i0;->Y(LM8/i0;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v7

    .line 99
    iget-object v0, v1, LM8/i0$z$a;->G:LM8/i0;

    .line 100
    .line 101
    iget-object v8, v1, LM8/i0$z$a;->H:LM8/M;

    .line 102
    .line 103
    monitor-enter v7

    .line 104
    :try_start_0
    invoke-static {v0}, LM8/i0;->V(LM8/i0;)Lcom/android/billingclient/api/a;

    .line 105
    .line 106
    .line 107
    move-result-object v9

    .line 108
    if-eqz v9, :cond_3

    .line 109
    .line 110
    invoke-virtual {v9}, Lcom/android/billingclient/api/a;->e()Z

    .line 111
    .line 112
    .line 113
    move-result v9

    .line 114
    if-ne v9, v5, :cond_3

    .line 115
    .line 116
    invoke-static {v5}, LSa/b;->a(Z)Ljava/lang/Boolean;

    .line 117
    .line 118
    .line 119
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 120
    monitor-exit v7

    .line 121
    return-object v0

    .line 122
    :catchall_0
    move-exception v0

    .line 123
    goto/16 :goto_19

    .line 124
    .line 125
    :cond_3
    :try_start_1
    invoke-static {v0}, LM8/i0;->W(LM8/i0;)LM8/i0$c;

    .line 126
    .line 127
    .line 128
    move-result-object v9

    .line 129
    const/4 v10, 0x0

    .line 130
    if-eqz v9, :cond_4

    .line 131
    .line 132
    new-instance v0, LM8/i0$e;

    .line 133
    .line 134
    invoke-direct {v0, v9, v6}, LM8/i0$e;-><init>(LM8/i0$c;Z)V

    .line 135
    .line 136
    .line 137
    :goto_0
    move-object v8, v0

    .line 138
    goto/16 :goto_6

    .line 139
    .line 140
    :cond_4
    const/4 v9, 0x3

    .line 141
    if-eqz v8, :cond_5

    .line 142
    .line 143
    invoke-virtual {v8}, LM8/M;->a()LM8/d;

    .line 144
    .line 145
    .line 146
    move-result-object v11

    .line 147
    if-nez v11, :cond_9

    .line 148
    .line 149
    :cond_5
    invoke-static {v0}, LM8/i0;->b0(LM8/i0;)LM8/c;

    .line 150
    .line 151
    .line 152
    move-result-object v11

    .line 153
    sget-object v12, LM8/i0$z$a$b;->a:[I

    .line 154
    .line 155
    invoke-virtual {v11}, Ljava/lang/Enum;->ordinal()I

    .line 156
    .line 157
    .line 158
    move-result v11

    .line 159
    aget v11, v12, v11

    .line 160
    .line 161
    if-eq v11, v5, :cond_8

    .line 162
    .line 163
    if-eq v11, v4, :cond_7

    .line 164
    .line 165
    if-ne v11, v9, :cond_6

    .line 166
    .line 167
    sget-object v11, LM8/d;->u:LM8/d;

    .line 168
    .line 169
    goto :goto_1

    .line 170
    :cond_6
    new-instance v0, LMa/n;

    .line 171
    .line 172
    invoke-direct {v0}, LMa/n;-><init>()V

    .line 173
    .line 174
    .line 175
    throw v0

    .line 176
    :cond_7
    sget-object v11, LM8/d;->t:LM8/d;

    .line 177
    .line 178
    goto :goto_1

    .line 179
    :cond_8
    sget-object v11, LM8/d;->s:LM8/d;

    .line 180
    .line 181
    :cond_9
    :goto_1
    invoke-static {v0}, LM8/i0;->d0(LM8/i0;)Ljava/util/Set;

    .line 182
    .line 183
    .line 184
    move-result-object v12

    .line 185
    check-cast v12, Ljava/lang/Iterable;

    .line 186
    .line 187
    invoke-static {v12}, LNa/u;->Y0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 188
    .line 189
    .line 190
    move-result-object v12

    .line 191
    if-eqz v8, :cond_a

    .line 192
    .line 193
    invoke-virtual {v8}, LM8/M;->c()LM8/i;

    .line 194
    .line 195
    .line 196
    move-result-object v13

    .line 197
    goto :goto_2

    .line 198
    :cond_a
    move-object v13, v10

    .line 199
    :goto_2
    invoke-static {v12, v13}, LN8/j;->m(Ljava/util/Set;LM8/i;)Ljava/util/Set;

    .line 200
    .line 201
    .line 202
    move-result-object v13

    .line 203
    invoke-static {v11, v13}, LN8/j;->c(LM8/d;Ljava/util/Set;)Z

    .line 204
    .line 205
    .line 206
    move-result v14

    .line 207
    if-nez v14, :cond_28

    .line 208
    .line 209
    sget-object v14, LM8/i0$z$a$b;->b:[I

    .line 210
    .line 211
    invoke-virtual {v11}, Ljava/lang/Enum;->ordinal()I

    .line 212
    .line 213
    .line 214
    move-result v11

    .line 215
    aget v11, v14, v11

    .line 216
    .line 217
    if-eq v11, v5, :cond_d

    .line 218
    .line 219
    if-eq v11, v4, :cond_c

    .line 220
    .line 221
    if-ne v11, v9, :cond_b

    .line 222
    .line 223
    sget-object v9, LM8/c;->s:LM8/c;

    .line 224
    .line 225
    goto :goto_4

    .line 226
    :cond_b
    new-instance v0, LMa/n;

    .line 227
    .line 228
    invoke-direct {v0}, LMa/n;-><init>()V

    .line 229
    .line 230
    .line 231
    throw v0

    .line 232
    :cond_c
    sget-object v9, LM8/c;->r:LM8/c;

    .line 233
    .line 234
    goto :goto_4

    .line 235
    :cond_d
    if-eqz v8, :cond_e

    .line 236
    .line 237
    invoke-virtual {v8}, LM8/M;->c()LM8/i;

    .line 238
    .line 239
    .line 240
    move-result-object v9

    .line 241
    goto :goto_3

    .line 242
    :cond_e
    move-object v9, v10

    .line 243
    :goto_3
    sget-object v11, LM8/i;->t:LM8/i;

    .line 244
    .line 245
    if-ne v9, v11, :cond_f

    .line 246
    .line 247
    sget-object v9, LM8/c;->r:LM8/c;

    .line 248
    .line 249
    goto :goto_4

    .line 250
    :cond_f
    sget-object v9, LM8/c;->q:LM8/c;

    .line 251
    .line 252
    :goto_4
    check-cast v13, Ljava/lang/Iterable;

    .line 253
    .line 254
    invoke-static {v13}, LNa/u;->Y0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 255
    .line 256
    .line 257
    move-result-object v11

    .line 258
    if-eqz v8, :cond_11

    .line 259
    .line 260
    invoke-virtual {v8}, LM8/M;->b()LM8/h;

    .line 261
    .line 262
    .line 263
    move-result-object v8

    .line 264
    if-eqz v8, :cond_11

    .line 265
    .line 266
    sget-object v13, LM8/h;->s:LM8/h;

    .line 267
    .line 268
    if-ne v8, v13, :cond_10

    .line 269
    .line 270
    move-object v8, v10

    .line 271
    :cond_10
    if-eqz v8, :cond_11

    .line 272
    .line 273
    goto :goto_5

    .line 274
    :cond_11
    sget-object v8, LM8/h;->u:LM8/h;

    .line 275
    .line 276
    :goto_5
    new-instance v13, LM8/i0$a;

    .line 277
    .line 278
    invoke-direct {v13, v9, v11, v8}, LM8/i0$a;-><init>(LM8/c;Ljava/util/Set;LM8/h;)V

    .line 279
    .line 280
    .line 281
    move-object/from16 v16, v13

    .line 282
    .line 283
    new-instance v13, LM8/i0$c;

    .line 284
    .line 285
    invoke-static {v0}, LM8/i0;->X(LM8/i0;)J

    .line 286
    .line 287
    .line 288
    move-result-wide v14

    .line 289
    const/16 v19, 0x8

    .line 290
    .line 291
    const/16 v20, 0x0

    .line 292
    .line 293
    const/16 v18, 0x0

    .line 294
    .line 295
    move-object/from16 v17, v12

    .line 296
    .line 297
    invoke-direct/range {v13 .. v20}, LM8/i0$c;-><init>(JLM8/i0$a;Ljava/util/Set;Lxc/w;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 298
    .line 299
    .line 300
    invoke-static {v0, v13}, LM8/i0;->q0(LM8/i0;LM8/i0$c;)V

    .line 301
    .line 302
    .line 303
    new-instance v0, LM8/i0$e;

    .line 304
    .line 305
    invoke-direct {v0, v13, v5}, LM8/i0$e;-><init>(LM8/i0$c;Z)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 306
    .line 307
    .line 308
    goto/16 :goto_0

    .line 309
    .line 310
    :goto_6
    monitor-exit v7

    .line 311
    invoke-virtual {v8}, LM8/i0$e;->a()LM8/i0$c;

    .line 312
    .line 313
    .line 314
    move-result-object v7

    .line 315
    invoke-virtual {v8}, LM8/i0$e;->b()Z

    .line 316
    .line 317
    .line 318
    move-result v0

    .line 319
    const-wide/16 v11, 0x3a98

    .line 320
    .line 321
    if-nez v0, :cond_14

    .line 322
    .line 323
    new-instance v0, LM8/i0$z$a$a;

    .line 324
    .line 325
    invoke-direct {v0, v7, v10}, LM8/i0$z$a$a;-><init>(LM8/i0$c;LQa/e;)V

    .line 326
    .line 327
    .line 328
    invoke-static {v2}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 329
    .line 330
    .line 331
    move-result-object v2

    .line 332
    iput-object v2, v1, LM8/i0$z$a;->F:Ljava/lang/Object;

    .line 333
    .line 334
    invoke-static {v8}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 335
    .line 336
    .line 337
    move-result-object v2

    .line 338
    iput-object v2, v1, LM8/i0$z$a;->u:Ljava/lang/Object;

    .line 339
    .line 340
    invoke-static {v7}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 341
    .line 342
    .line 343
    move-result-object v2

    .line 344
    iput-object v2, v1, LM8/i0$z$a;->v:Ljava/lang/Object;

    .line 345
    .line 346
    iput v5, v1, LM8/i0$z$a;->E:I

    .line 347
    .line 348
    invoke-static {v11, v12, v0, v1}, Lxc/W0;->c(JLkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;

    .line 349
    .line 350
    .line 351
    move-result-object v0

    .line 352
    if-ne v0, v3, :cond_12

    .line 353
    .line 354
    goto/16 :goto_15

    .line 355
    .line 356
    :cond_12
    :goto_7
    check-cast v0, Ljava/lang/Boolean;

    .line 357
    .line 358
    if-eqz v0, :cond_13

    .line 359
    .line 360
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 361
    .line 362
    .line 363
    move-result v6

    .line 364
    :cond_13
    invoke-static {v6}, LSa/b;->a(Z)Ljava/lang/Boolean;

    .line 365
    .line 366
    .line 367
    move-result-object v0

    .line 368
    return-object v0

    .line 369
    :cond_14
    invoke-virtual {v7}, LM8/i0$c;->b()LM8/i0$a;

    .line 370
    .line 371
    .line 372
    move-result-object v9

    .line 373
    invoke-static {}, Lm7/i;->k()Lm7/i;

    .line 374
    .line 375
    .line 376
    move-result-object v13

    .line 377
    const-string v0, "getInstance(...)"

    .line 378
    .line 379
    invoke-static {v13, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 380
    .line 381
    .line 382
    iget-object v0, v1, LM8/i0$z$a;->G:LM8/i0;

    .line 383
    .line 384
    invoke-static {v0}, LM8/i0;->Z(LM8/i0;)Landroid/content/Context;

    .line 385
    .line 386
    .line 387
    move-result-object v0

    .line 388
    invoke-virtual {v13, v0}, Lm7/i;->e(Landroid/content/Context;)I

    .line 389
    .line 390
    .line 391
    move-result v0

    .line 392
    if-eqz v0, :cond_15

    .line 393
    .line 394
    iget-object v0, v1, LM8/i0$z$a;->G:LM8/i0;

    .line 395
    .line 396
    invoke-static {v0, v7, v10, v6}, LM8/i0;->R(LM8/i0;LM8/i0$c;Lcom/android/billingclient/api/a;Z)V

    .line 397
    .line 398
    .line 399
    invoke-static {v6}, LSa/b;->a(Z)Ljava/lang/Boolean;

    .line 400
    .line 401
    .line 402
    move-result-object v0

    .line 403
    return-object v0

    .line 404
    :cond_15
    iget-object v0, v1, LM8/i0$z$a;->G:LM8/i0;

    .line 405
    .line 406
    :try_start_2
    sget-object v14, LMa/q;->r:LMa/q$a;

    .line 407
    .line 408
    invoke-virtual {v7}, LM8/i0$c;->c()J

    .line 409
    .line 410
    .line 411
    move-result-wide v14

    .line 412
    invoke-static {v0, v9, v14, v15}, LM8/i0;->J(LM8/i0;LM8/i0$a;J)Lcom/android/billingclient/api/a;

    .line 413
    .line 414
    .line 415
    move-result-object v0

    .line 416
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 417
    .line 418
    .line 419
    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 420
    goto :goto_8

    .line 421
    :catchall_1
    move-exception v0

    .line 422
    sget-object v14, LMa/q;->r:LMa/q$a;

    .line 423
    .line 424
    invoke-static {v0}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 425
    .line 426
    .line 427
    move-result-object v0

    .line 428
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 429
    .line 430
    .line 431
    move-result-object v0

    .line 432
    :goto_8
    iget-object v14, v1, LM8/i0$z$a;->G:LM8/i0;

    .line 433
    .line 434
    invoke-static {v0}, LMa/q;->d(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 435
    .line 436
    .line 437
    move-result-object v15

    .line 438
    if-nez v15, :cond_27

    .line 439
    .line 440
    move-object v14, v0

    .line 441
    check-cast v14, Lcom/android/billingclient/api/a;

    .line 442
    .line 443
    iget-object v0, v1, LM8/i0$z$a;->G:LM8/i0;

    .line 444
    .line 445
    invoke-static {v0}, LM8/i0;->Y(LM8/i0;)Ljava/lang/Object;

    .line 446
    .line 447
    .line 448
    move-result-object v15

    .line 449
    iget-object v0, v1, LM8/i0$z$a;->G:LM8/i0;

    .line 450
    .line 451
    monitor-enter v15

    .line 452
    :try_start_3
    invoke-static {v0}, LM8/i0;->X(LM8/i0;)J

    .line 453
    .line 454
    .line 455
    move-result-wide v16

    .line 456
    invoke-virtual {v7}, LM8/i0$c;->c()J

    .line 457
    .line 458
    .line 459
    move-result-wide v18

    .line 460
    invoke-static {v0}, LM8/i0;->W(LM8/i0;)LM8/i0$c;

    .line 461
    .line 462
    .line 463
    move-result-object v11

    .line 464
    if-ne v11, v7, :cond_16

    .line 465
    .line 466
    move/from16 v20, v5

    .line 467
    .line 468
    goto :goto_9

    .line 469
    :cond_16
    move/from16 v20, v6

    .line 470
    .line 471
    :goto_9
    const/16 v21, 0x1

    .line 472
    .line 473
    invoke-static/range {v16 .. v21}, LN8/j;->d(JJZZ)Z

    .line 474
    .line 475
    .line 476
    move-result v11

    .line 477
    if-eqz v11, :cond_1a

    .line 478
    .line 479
    invoke-static {v0, v14}, LM8/i0;->p0(LM8/i0;Lcom/android/billingclient/api/a;)Lcom/android/billingclient/api/a;

    .line 480
    .line 481
    .line 482
    move-result-object v11

    .line 483
    if-eqz v11, :cond_18

    .line 484
    .line 485
    if-eq v11, v14, :cond_17

    .line 486
    .line 487
    move-object v12, v11

    .line 488
    goto :goto_a

    .line 489
    :cond_17
    move-object v12, v10

    .line 490
    :goto_a
    if-eqz v12, :cond_18

    .line 491
    .line 492
    invoke-static {v0}, LM8/i0;->U(LM8/i0;)LN8/h;

    .line 493
    .line 494
    .line 495
    move-result-object v0

    .line 496
    new-instance v4, LM8/C0;

    .line 497
    .line 498
    invoke-direct {v4}, LM8/C0;-><init>()V

    .line 499
    .line 500
    .line 501
    invoke-virtual {v0, v12, v4}, LN8/h;->i(Ljava/lang/Object;Lab/a;)Ljava/util/List;

    .line 502
    .line 503
    .line 504
    move-result-object v0

    .line 505
    goto :goto_b

    .line 506
    :catchall_2
    move-exception v0

    .line 507
    goto/16 :goto_18

    .line 508
    .line 509
    :cond_18
    move-object v0, v10

    .line 510
    :goto_b
    if-nez v0, :cond_19

    .line 511
    .line 512
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 513
    .line 514
    .line 515
    move-result-object v0

    .line 516
    :cond_19
    new-instance v4, LMa/u;

    .line 517
    .line 518
    invoke-static {v5}, LSa/b;->a(Z)Ljava/lang/Boolean;

    .line 519
    .line 520
    .line 521
    move-result-object v12

    .line 522
    invoke-direct {v4, v12, v11, v0}, LMa/u;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 523
    .line 524
    .line 525
    goto :goto_c

    .line 526
    :cond_1a
    new-instance v4, LMa/u;

    .line 527
    .line 528
    invoke-static {v6}, LSa/b;->a(Z)Ljava/lang/Boolean;

    .line 529
    .line 530
    .line 531
    move-result-object v0

    .line 532
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 533
    .line 534
    .line 535
    move-result-object v11

    .line 536
    invoke-direct {v4, v0, v10, v11}, LMa/u;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 537
    .line 538
    .line 539
    :goto_c
    monitor-exit v15

    .line 540
    invoke-virtual {v4}, LMa/u;->a()Ljava/lang/Object;

    .line 541
    .line 542
    .line 543
    move-result-object v0

    .line 544
    check-cast v0, Ljava/lang/Boolean;

    .line 545
    .line 546
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 547
    .line 548
    .line 549
    move-result v11

    .line 550
    invoke-virtual {v4}, LMa/u;->b()Ljava/lang/Object;

    .line 551
    .line 552
    .line 553
    move-result-object v0

    .line 554
    move-object v12, v0

    .line 555
    check-cast v12, Lcom/android/billingclient/api/a;

    .line 556
    .line 557
    invoke-virtual {v4}, LMa/u;->c()Ljava/lang/Object;

    .line 558
    .line 559
    .line 560
    move-result-object v0

    .line 561
    move-object v4, v0

    .line 562
    check-cast v4, Ljava/util/List;

    .line 563
    .line 564
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 565
    .line 566
    .line 567
    move-result-object v0

    .line 568
    :goto_d
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 569
    .line 570
    .line 571
    move-result v15

    .line 572
    if-eqz v15, :cond_1b

    .line 573
    .line 574
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 575
    .line 576
    .line 577
    move-result-object v15

    .line 578
    check-cast v15, Lab/a;

    .line 579
    .line 580
    invoke-interface {v15}, Lab/a;->invoke()Ljava/lang/Object;

    .line 581
    .line 582
    .line 583
    goto :goto_d

    .line 584
    :cond_1b
    if-nez v11, :cond_1c

    .line 585
    .line 586
    invoke-virtual {v14}, Lcom/android/billingclient/api/a;->c()V

    .line 587
    .line 588
    .line 589
    invoke-virtual {v7}, LM8/i0$c;->a()Lxc/w;

    .line 590
    .line 591
    .line 592
    move-result-object v0

    .line 593
    invoke-static {v6}, LSa/b;->a(Z)Ljava/lang/Boolean;

    .line 594
    .line 595
    .line 596
    move-result-object v2

    .line 597
    invoke-interface {v0, v2}, Lxc/w;->Y(Ljava/lang/Object;)Z

    .line 598
    .line 599
    .line 600
    invoke-static {v6}, LSa/b;->a(Z)Ljava/lang/Boolean;

    .line 601
    .line 602
    .line 603
    move-result-object v0

    .line 604
    return-object v0

    .line 605
    :cond_1c
    if-eqz v12, :cond_1e

    .line 606
    .line 607
    if-eq v12, v14, :cond_1d

    .line 608
    .line 609
    move-object v0, v12

    .line 610
    goto :goto_e

    .line 611
    :cond_1d
    move-object v0, v10

    .line 612
    :goto_e
    if-eqz v0, :cond_1e

    .line 613
    .line 614
    iget-object v15, v1, LM8/i0$z$a;->G:LM8/i0;

    .line 615
    .line 616
    new-instance v10, LM8/T$x;

    .line 617
    .line 618
    move/from16 v17, v6

    .line 619
    .line 620
    const-string v6, "Billing client was replaced during purchase"

    .line 621
    .line 622
    invoke-direct {v10, v6}, LM8/T$x;-><init>(Ljava/lang/String;)V

    .line 623
    .line 624
    .line 625
    invoke-static {v15, v0, v10}, LM8/i0;->Q(LM8/i0;Lcom/android/billingclient/api/a;LM8/T;)V

    .line 626
    .line 627
    .line 628
    invoke-virtual {v0}, Lcom/android/billingclient/api/a;->c()V

    .line 629
    .line 630
    .line 631
    goto :goto_f

    .line 632
    :cond_1e
    move/from16 v17, v6

    .line 633
    .line 634
    :goto_f
    invoke-virtual {v14}, Lcom/android/billingclient/api/a;->e()Z

    .line 635
    .line 636
    .line 637
    move-result v0

    .line 638
    if-eqz v0, :cond_1f

    .line 639
    .line 640
    iget-object v0, v1, LM8/i0$z$a;->G:LM8/i0;

    .line 641
    .line 642
    invoke-static {v0, v7, v14, v5}, LM8/i0;->R(LM8/i0;LM8/i0$c;Lcom/android/billingclient/api/a;Z)V

    .line 643
    .line 644
    .line 645
    invoke-static {v5}, LSa/b;->a(Z)Ljava/lang/Boolean;

    .line 646
    .line 647
    .line 648
    move-result-object v0

    .line 649
    return-object v0

    .line 650
    :cond_1f
    new-instance v6, LM8/i0$z$a$d;

    .line 651
    .line 652
    iget-object v0, v1, LM8/i0$z$a;->G:LM8/i0;

    .line 653
    .line 654
    invoke-direct {v6, v0, v7, v14}, LM8/i0$z$a$d;-><init>(LM8/i0;LM8/i0$c;Lcom/android/billingclient/api/a;)V

    .line 655
    .line 656
    .line 657
    iget-object v0, v1, LM8/i0$z$a;->G:LM8/i0;

    .line 658
    .line 659
    invoke-static {v0}, LM8/i0;->Y(LM8/i0;)Ljava/lang/Object;

    .line 660
    .line 661
    .line 662
    move-result-object v10

    .line 663
    iget-object v0, v1, LM8/i0$z$a;->G:LM8/i0;

    .line 664
    .line 665
    monitor-enter v10

    .line 666
    :try_start_4
    invoke-static {v0}, LM8/i0;->X(LM8/i0;)J

    .line 667
    .line 668
    .line 669
    move-result-wide v22

    .line 670
    invoke-virtual {v7}, LM8/i0$c;->c()J

    .line 671
    .line 672
    .line 673
    move-result-wide v24

    .line 674
    invoke-static {v0}, LM8/i0;->W(LM8/i0;)LM8/i0$c;

    .line 675
    .line 676
    .line 677
    move-result-object v15

    .line 678
    if-ne v15, v7, :cond_20

    .line 679
    .line 680
    move/from16 v26, v5

    .line 681
    .line 682
    goto :goto_10

    .line 683
    :cond_20
    move/from16 v26, v17

    .line 684
    .line 685
    :goto_10
    invoke-static {v0}, LM8/i0;->V(LM8/i0;)Lcom/android/billingclient/api/a;

    .line 686
    .line 687
    .line 688
    move-result-object v0

    .line 689
    if-ne v0, v14, :cond_21

    .line 690
    .line 691
    move/from16 v27, v5

    .line 692
    .line 693
    goto :goto_11

    .line 694
    :cond_21
    move/from16 v27, v17

    .line 695
    .line 696
    :goto_11
    invoke-static/range {v22 .. v27}, LN8/j;->d(JJZZ)Z

    .line 697
    .line 698
    .line 699
    move-result v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 700
    if-nez v0, :cond_22

    .line 701
    .line 702
    const/4 v0, 0x0

    .line 703
    goto :goto_13

    .line 704
    :cond_22
    :try_start_5
    sget-object v0, LMa/q;->r:LMa/q$a;

    .line 705
    .line 706
    invoke-virtual {v14, v6}, Lcom/android/billingclient/api/a;->j(Lx3/i;)V

    .line 707
    .line 708
    .line 709
    sget-object v0, LMa/D;->a:LMa/D;

    .line 710
    .line 711
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 712
    .line 713
    .line 714
    move-result-object v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 715
    goto :goto_12

    .line 716
    :catchall_3
    move-exception v0

    .line 717
    :try_start_6
    sget-object v5, LMa/q;->r:LMa/q$a;

    .line 718
    .line 719
    invoke-static {v0}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 720
    .line 721
    .line 722
    move-result-object v0

    .line 723
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 724
    .line 725
    .line 726
    move-result-object v0

    .line 727
    :goto_12
    invoke-static {v0}, LMa/q;->a(Ljava/lang/Object;)LMa/q;

    .line 728
    .line 729
    .line 730
    move-result-object v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 731
    :goto_13
    monitor-exit v10

    .line 732
    if-nez v0, :cond_23

    .line 733
    .line 734
    invoke-virtual {v14}, Lcom/android/billingclient/api/a;->c()V

    .line 735
    .line 736
    .line 737
    invoke-virtual {v7}, LM8/i0$c;->a()Lxc/w;

    .line 738
    .line 739
    .line 740
    move-result-object v0

    .line 741
    invoke-static/range {v17 .. v17}, LSa/b;->a(Z)Ljava/lang/Boolean;

    .line 742
    .line 743
    .line 744
    move-result-object v2

    .line 745
    invoke-interface {v0, v2}, Lxc/w;->Y(Ljava/lang/Object;)Z

    .line 746
    .line 747
    .line 748
    invoke-static/range {v17 .. v17}, LSa/b;->a(Z)Ljava/lang/Boolean;

    .line 749
    .line 750
    .line 751
    move-result-object v0

    .line 752
    return-object v0

    .line 753
    :cond_23
    invoke-virtual {v0}, LMa/q;->i()Ljava/lang/Object;

    .line 754
    .line 755
    .line 756
    move-result-object v5

    .line 757
    iget-object v10, v1, LM8/i0$z$a;->G:LM8/i0;

    .line 758
    .line 759
    invoke-static {v5}, LMa/q;->d(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 760
    .line 761
    .line 762
    move-result-object v5

    .line 763
    if-eqz v5, :cond_24

    .line 764
    .line 765
    sget-object v15, LM8/V;->a:LM8/V;

    .line 766
    .line 767
    invoke-virtual {v5}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 768
    .line 769
    .line 770
    move-result-object v5

    .line 771
    move-object/from16 v18, v0

    .line 772
    .line 773
    new-instance v0, Ljava/lang/StringBuilder;

    .line 774
    .line 775
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 776
    .line 777
    .line 778
    move-object/from16 v19, v2

    .line 779
    .line 780
    const-string v2, "Billing startConnection failed: "

    .line 781
    .line 782
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 783
    .line 784
    .line 785
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 786
    .line 787
    .line 788
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 789
    .line 790
    .line 791
    move-result-object v0

    .line 792
    const-string v2, "OpenIapModule"

    .line 793
    .line 794
    invoke-virtual {v15, v0, v2}, LM8/V;->k(Ljava/lang/String;Ljava/lang/String;)V

    .line 795
    .line 796
    .line 797
    move/from16 v2, v17

    .line 798
    .line 799
    invoke-static {v10, v7, v14, v2}, LM8/i0;->R(LM8/i0;LM8/i0$c;Lcom/android/billingclient/api/a;Z)V

    .line 800
    .line 801
    .line 802
    goto :goto_14

    .line 803
    :cond_24
    move-object/from16 v18, v0

    .line 804
    .line 805
    move-object/from16 v19, v2

    .line 806
    .line 807
    :goto_14
    new-instance v0, LM8/i0$z$a$c;

    .line 808
    .line 809
    const/4 v2, 0x0

    .line 810
    invoke-direct {v0, v7, v2}, LM8/i0$z$a$c;-><init>(LM8/i0$c;LQa/e;)V

    .line 811
    .line 812
    .line 813
    invoke-static/range {v19 .. v19}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 814
    .line 815
    .line 816
    move-result-object v2

    .line 817
    iput-object v2, v1, LM8/i0$z$a;->F:Ljava/lang/Object;

    .line 818
    .line 819
    invoke-static {v8}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 820
    .line 821
    .line 822
    move-result-object v2

    .line 823
    iput-object v2, v1, LM8/i0$z$a;->u:Ljava/lang/Object;

    .line 824
    .line 825
    iput-object v7, v1, LM8/i0$z$a;->v:Ljava/lang/Object;

    .line 826
    .line 827
    invoke-static {v9}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 828
    .line 829
    .line 830
    move-result-object v2

    .line 831
    iput-object v2, v1, LM8/i0$z$a;->w:Ljava/lang/Object;

    .line 832
    .line 833
    invoke-static {v13}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 834
    .line 835
    .line 836
    move-result-object v2

    .line 837
    iput-object v2, v1, LM8/i0$z$a;->x:Ljava/lang/Object;

    .line 838
    .line 839
    iput-object v14, v1, LM8/i0$z$a;->y:Ljava/lang/Object;

    .line 840
    .line 841
    invoke-static {v12}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 842
    .line 843
    .line 844
    move-result-object v2

    .line 845
    iput-object v2, v1, LM8/i0$z$a;->z:Ljava/lang/Object;

    .line 846
    .line 847
    invoke-static {v4}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 848
    .line 849
    .line 850
    move-result-object v2

    .line 851
    iput-object v2, v1, LM8/i0$z$a;->A:Ljava/lang/Object;

    .line 852
    .line 853
    invoke-static {v6}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 854
    .line 855
    .line 856
    move-result-object v2

    .line 857
    iput-object v2, v1, LM8/i0$z$a;->B:Ljava/lang/Object;

    .line 858
    .line 859
    invoke-static/range {v18 .. v18}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 860
    .line 861
    .line 862
    move-result-object v2

    .line 863
    iput-object v2, v1, LM8/i0$z$a;->C:Ljava/lang/Object;

    .line 864
    .line 865
    iput-boolean v11, v1, LM8/i0$z$a;->D:Z

    .line 866
    .line 867
    const/4 v2, 0x2

    .line 868
    iput v2, v1, LM8/i0$z$a;->E:I

    .line 869
    .line 870
    const-wide/16 v4, 0x3a98

    .line 871
    .line 872
    invoke-static {v4, v5, v0, v1}, Lxc/W0;->c(JLkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;

    .line 873
    .line 874
    .line 875
    move-result-object v0

    .line 876
    if-ne v0, v3, :cond_25

    .line 877
    .line 878
    :goto_15
    return-object v3

    .line 879
    :cond_25
    move-object v2, v7

    .line 880
    :goto_16
    check-cast v0, Ljava/lang/Boolean;

    .line 881
    .line 882
    if-nez v0, :cond_26

    .line 883
    .line 884
    iget-object v0, v1, LM8/i0$z$a;->G:LM8/i0;

    .line 885
    .line 886
    const/4 v3, 0x0

    .line 887
    invoke-static {v0, v2, v14, v3}, LM8/i0;->R(LM8/i0;LM8/i0$c;Lcom/android/billingclient/api/a;Z)V

    .line 888
    .line 889
    .line 890
    const/4 v6, 0x0

    .line 891
    goto :goto_17

    .line 892
    :cond_26
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 893
    .line 894
    .line 895
    move-result v6

    .line 896
    :goto_17
    invoke-static {v6}, LSa/b;->a(Z)Ljava/lang/Boolean;

    .line 897
    .line 898
    .line 899
    move-result-object v0

    .line 900
    return-object v0

    .line 901
    :catchall_4
    move-exception v0

    .line 902
    monitor-exit v10

    .line 903
    throw v0

    .line 904
    :goto_18
    monitor-exit v15

    .line 905
    throw v0

    .line 906
    :cond_27
    sget-object v0, LM8/V;->a:LM8/V;

    .line 907
    .line 908
    invoke-virtual {v15}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 909
    .line 910
    .line 911
    move-result-object v2

    .line 912
    new-instance v3, Ljava/lang/StringBuilder;

    .line 913
    .line 914
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 915
    .line 916
    .line 917
    const-string v4, "Failed to build BillingClient: "

    .line 918
    .line 919
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 920
    .line 921
    .line 922
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 923
    .line 924
    .line 925
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 926
    .line 927
    .line 928
    move-result-object v2

    .line 929
    const-string v3, "OpenIapModule"

    .line 930
    .line 931
    invoke-virtual {v0, v2, v3}, LM8/V;->k(Ljava/lang/String;Ljava/lang/String;)V

    .line 932
    .line 933
    .line 934
    const/4 v2, 0x0

    .line 935
    const/4 v3, 0x0

    .line 936
    invoke-static {v14, v7, v2, v3}, LM8/i0;->R(LM8/i0;LM8/i0$c;Lcom/android/billingclient/api/a;Z)V

    .line 937
    .line 938
    .line 939
    invoke-static {v3}, LSa/b;->a(Z)Ljava/lang/Boolean;

    .line 940
    .line 941
    .line 942
    move-result-object v0

    .line 943
    return-object v0

    .line 944
    :cond_28
    :try_start_7
    new-instance v0, LM8/T$d;

    .line 945
    .line 946
    const-string v2, "alternativeBillingModeAndroid conflicts with enableBillingProgramAndroid"

    .line 947
    .line 948
    invoke-direct {v0, v2}, LM8/T$d;-><init>(Ljava/lang/String;)V

    .line 949
    .line 950
    .line 951
    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 952
    :goto_19
    monitor-exit v7

    .line 953
    throw v0
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lxc/N;

    .line 2
    .line 3
    check-cast p2, LQa/e;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LM8/i0$z$a;->A(Lxc/N;LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
