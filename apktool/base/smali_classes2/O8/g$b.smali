.class final LO8/g$b;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LO8/g;-><init>(LM8/P0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:I

.field synthetic v:Ljava/lang/Object;

.field final synthetic w:LO8/g;


# direct methods
.method constructor <init>(LO8/g;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO8/g$b;->w:LO8/g;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, LSa/m;-><init>(ILQa/e;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public static synthetic A(LO8/d;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0}, LO8/g$b;->D(LO8/d;)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method private static final D(LO8/d;)LMa/D;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, LO8/d;->d(Z)V

    .line 3
    .line 4
    .line 5
    sget-object p0, LMa/D;->a:LMa/D;

    .line 6
    .line 7
    return-object p0
.end method

.method private static final E(LO8/d;)LMa/D;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, LO8/d;->d(Z)V

    .line 3
    .line 4
    .line 5
    sget-object p0, LMa/D;->a:LMa/D;

    .line 6
    .line 7
    return-object p0
.end method

.method public static synthetic z(LO8/d;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0}, LO8/g$b;->E(LO8/d;)LMa/D;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final C(LM8/b1;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LO8/g$b;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LO8/g$b;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, LO8/g$b;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 2

    .line 1
    new-instance v0, LO8/g$b;

    .line 2
    .line 3
    iget-object v1, p0, LO8/g$b;->w:LO8/g;

    .line 4
    .line 5
    invoke-direct {v0, v1, p2}, LO8/g$b;-><init>(LO8/g;LQa/e;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, LO8/g$b;->v:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    iget-object v0, p0, LO8/g$b;->v:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LM8/b1;

    .line 4
    .line 5
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget v2, p0, LO8/g$b;->u:I

    .line 10
    .line 11
    const/4 v3, 0x1

    .line 12
    const-string v4, "OpenIapStore"

    .line 13
    .line 14
    if-eqz v2, :cond_1

    .line 15
    .line 16
    if-ne v2, v3, :cond_0

    .line 17
    .line 18
    :try_start_0
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    goto/16 :goto_18

    .line 24
    .line 25
    :catch_0
    move-exception p1

    .line 26
    goto/16 :goto_17

    .line 27
    .line 28
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 29
    .line 30
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 31
    .line 32
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw p1

    .line 36
    :cond_1
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    sget-object p1, LM8/V;->a:LM8/V;

    .line 40
    .line 41
    invoke-virtual {v0}, LM8/b1;->a()Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {v0}, LM8/b1;->b()LM8/a1;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    new-instance v6, Ljava/lang/StringBuilder;

    .line 50
    .line 51
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 52
    .line 53
    .line 54
    const-string v7, "fetchProducts called with SKUs: "

    .line 55
    .line 56
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    const-string v2, ", type: "

    .line 63
    .line 64
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-virtual {p1, v2, v4}, LM8/V;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    iget-object v2, p0, LO8/g$b;->w:LO8/g;

    .line 78
    .line 79
    new-instance v5, LO8/h;

    .line 80
    .line 81
    invoke-direct {v5}, LO8/h;-><init>()V

    .line 82
    .line 83
    .line 84
    invoke-static {v2, v5}, LO8/g;->n(LO8/g;Lkotlin/jvm/functions/Function1;)V

    .line 85
    .line 86
    .line 87
    :try_start_1
    const-string v2, "Calling module.fetchProducts"

    .line 88
    .line 89
    invoke-virtual {p1, v2, v4}, LM8/V;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    iget-object p1, p0, LO8/g$b;->w:LO8/g;

    .line 93
    .line 94
    invoke-static {p1}, LO8/g;->d(LO8/g;)LM8/P0;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-interface {p1}, LM8/P0;->f()Lkotlin/jvm/functions/Function2;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    invoke-static {v0}, LSa/l;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    iput-object v2, p0, LO8/g$b;->v:Ljava/lang/Object;

    .line 107
    .line 108
    iput v3, p0, LO8/g$b;->u:I

    .line 109
    .line 110
    invoke-interface {p1, v0, p0}, Lkotlin/jvm/functions/Function2;->w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    if-ne p1, v1, :cond_2

    .line 115
    .line 116
    return-object v1

    .line 117
    :cond_2
    :goto_0
    check-cast p1, LM8/A;

    .line 118
    .line 119
    sget-object v0, LM8/V;->a:LM8/V;

    .line 120
    .line 121
    new-instance v1, Ljava/lang/StringBuilder;

    .line 122
    .line 123
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 124
    .line 125
    .line 126
    const-string v2, "module.fetchProducts returned: "

    .line 127
    .line 128
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    invoke-virtual {v0, v1, v4}, LM8/V;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    instance-of v0, p1, LM8/C;

    .line 142
    .line 143
    const/16 v1, 0xa

    .line 144
    .line 145
    if-eqz v0, :cond_7

    .line 146
    .line 147
    move-object v0, p1

    .line 148
    check-cast v0, LM8/C;

    .line 149
    .line 150
    invoke-virtual {v0}, LM8/C;->a()Ljava/util/List;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    if-nez v0, :cond_3

    .line 155
    .line 156
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    :cond_3
    iget-object v2, p0, LO8/g$b;->w:LO8/g;

    .line 161
    .line 162
    invoke-static {v2}, LO8/g;->j(LO8/g;)LAc/t;

    .line 163
    .line 164
    .line 165
    move-result-object v2

    .line 166
    invoke-interface {v2}, LAc/t;->getValue()Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v2

    .line 170
    check-cast v2, Ljava/lang/Iterable;

    .line 171
    .line 172
    new-instance v3, Ljava/util/ArrayList;

    .line 173
    .line 174
    invoke-static {v2, v1}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 175
    .line 176
    .line 177
    move-result v1

    .line 178
    invoke-direct {v3, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 179
    .line 180
    .line 181
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 186
    .line 187
    .line 188
    move-result v2

    .line 189
    if-eqz v2, :cond_4

    .line 190
    .line 191
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v2

    .line 195
    check-cast v2, LM8/V0;

    .line 196
    .line 197
    invoke-interface {v2}, LM8/Y0;->getId()Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v2

    .line 201
    invoke-interface {v3, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 202
    .line 203
    .line 204
    goto :goto_1

    .line 205
    :cond_4
    invoke-static {v3}, LNa/u;->Y0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 206
    .line 207
    .line 208
    move-result-object v1

    .line 209
    new-instance v2, Ljava/util/ArrayList;

    .line 210
    .line 211
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 212
    .line 213
    .line 214
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    :cond_5
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 219
    .line 220
    .line 221
    move-result v3

    .line 222
    if-eqz v3, :cond_6

    .line 223
    .line 224
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v3

    .line 228
    move-object v4, v3

    .line 229
    check-cast v4, LM8/V0;

    .line 230
    .line 231
    invoke-interface {v4}, LM8/Y0;->getId()Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v4

    .line 235
    invoke-interface {v1, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 236
    .line 237
    .line 238
    move-result v4

    .line 239
    if-nez v4, :cond_5

    .line 240
    .line 241
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 242
    .line 243
    .line 244
    goto :goto_2

    .line 245
    :cond_6
    iget-object v0, p0, LO8/g$b;->w:LO8/g;

    .line 246
    .line 247
    invoke-static {v0}, LO8/g;->j(LO8/g;)LAc/t;

    .line 248
    .line 249
    .line 250
    move-result-object v0

    .line 251
    iget-object v1, p0, LO8/g$b;->w:LO8/g;

    .line 252
    .line 253
    invoke-static {v1}, LO8/g;->j(LO8/g;)LAc/t;

    .line 254
    .line 255
    .line 256
    move-result-object v1

    .line 257
    invoke-interface {v1}, LAc/t;->getValue()Ljava/lang/Object;

    .line 258
    .line 259
    .line 260
    move-result-object v1

    .line 261
    check-cast v1, Ljava/util/Collection;

    .line 262
    .line 263
    invoke-static {v1, v2}, LNa/u;->F0(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    .line 264
    .line 265
    .line 266
    move-result-object v1

    .line 267
    invoke-interface {v0, v1}, LAc/t;->setValue(Ljava/lang/Object;)V

    .line 268
    .line 269
    .line 270
    goto/16 :goto_16

    .line 271
    .line 272
    :cond_7
    instance-of v0, p1, LM8/D;

    .line 273
    .line 274
    if-eqz v0, :cond_12

    .line 275
    .line 276
    move-object v0, p1

    .line 277
    check-cast v0, LM8/D;

    .line 278
    .line 279
    invoke-virtual {v0}, LM8/D;->a()Ljava/util/List;

    .line 280
    .line 281
    .line 282
    move-result-object v0

    .line 283
    if-nez v0, :cond_8

    .line 284
    .line 285
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 286
    .line 287
    .line 288
    move-result-object v0

    .line 289
    :cond_8
    iget-object v2, p0, LO8/g$b;->w:LO8/g;

    .line 290
    .line 291
    invoke-static {v2}, LO8/g;->k(LO8/g;)LAc/t;

    .line 292
    .line 293
    .line 294
    move-result-object v2

    .line 295
    invoke-interface {v2}, LAc/t;->getValue()Ljava/lang/Object;

    .line 296
    .line 297
    .line 298
    move-result-object v2

    .line 299
    check-cast v2, Ljava/lang/Iterable;

    .line 300
    .line 301
    new-instance v3, Ljava/util/ArrayList;

    .line 302
    .line 303
    invoke-static {v2, v1}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 304
    .line 305
    .line 306
    move-result v4

    .line 307
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 308
    .line 309
    .line 310
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 311
    .line 312
    .line 313
    move-result-object v2

    .line 314
    :goto_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 315
    .line 316
    .line 317
    move-result v4

    .line 318
    if-eqz v4, :cond_9

    .line 319
    .line 320
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    move-result-object v4

    .line 324
    check-cast v4, LM8/d1;

    .line 325
    .line 326
    invoke-interface {v4}, LM8/Y0;->getId()Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    move-result-object v4

    .line 330
    invoke-interface {v3, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 331
    .line 332
    .line 333
    goto :goto_3

    .line 334
    :cond_9
    invoke-static {v3}, LNa/u;->Y0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 335
    .line 336
    .line 337
    move-result-object v2

    .line 338
    new-instance v3, Ljava/util/ArrayList;

    .line 339
    .line 340
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 341
    .line 342
    .line 343
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 344
    .line 345
    .line 346
    move-result-object v4

    .line 347
    :cond_a
    :goto_4
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 348
    .line 349
    .line 350
    move-result v5

    .line 351
    if-eqz v5, :cond_b

    .line 352
    .line 353
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 354
    .line 355
    .line 356
    move-result-object v5

    .line 357
    move-object v6, v5

    .line 358
    check-cast v6, LM8/d1;

    .line 359
    .line 360
    invoke-interface {v6}, LM8/Y0;->getId()Ljava/lang/String;

    .line 361
    .line 362
    .line 363
    move-result-object v6

    .line 364
    invoke-interface {v2, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 365
    .line 366
    .line 367
    move-result v6

    .line 368
    if-nez v6, :cond_a

    .line 369
    .line 370
    invoke-interface {v3, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 371
    .line 372
    .line 373
    goto :goto_4

    .line 374
    :cond_b
    iget-object v2, p0, LO8/g$b;->w:LO8/g;

    .line 375
    .line 376
    invoke-static {v2}, LO8/g;->k(LO8/g;)LAc/t;

    .line 377
    .line 378
    .line 379
    move-result-object v2

    .line 380
    iget-object v4, p0, LO8/g$b;->w:LO8/g;

    .line 381
    .line 382
    invoke-static {v4}, LO8/g;->k(LO8/g;)LAc/t;

    .line 383
    .line 384
    .line 385
    move-result-object v4

    .line 386
    invoke-interface {v4}, LAc/t;->getValue()Ljava/lang/Object;

    .line 387
    .line 388
    .line 389
    move-result-object v4

    .line 390
    check-cast v4, Ljava/util/Collection;

    .line 391
    .line 392
    invoke-static {v4, v3}, LNa/u;->F0(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    .line 393
    .line 394
    .line 395
    move-result-object v3

    .line 396
    invoke-interface {v2, v3}, LAc/t;->setValue(Ljava/lang/Object;)V

    .line 397
    .line 398
    .line 399
    new-instance v2, Ljava/util/ArrayList;

    .line 400
    .line 401
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 402
    .line 403
    .line 404
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 405
    .line 406
    .line 407
    move-result-object v0

    .line 408
    :cond_c
    :goto_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 409
    .line 410
    .line 411
    move-result v3

    .line 412
    if-eqz v3, :cond_d

    .line 413
    .line 414
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 415
    .line 416
    .line 417
    move-result-object v3

    .line 418
    instance-of v4, v3, LM8/e1;

    .line 419
    .line 420
    if-eqz v4, :cond_c

    .line 421
    .line 422
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 423
    .line 424
    .line 425
    goto :goto_5

    .line 426
    :cond_d
    new-instance v0, Ljava/util/ArrayList;

    .line 427
    .line 428
    invoke-static {v2, v1}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 429
    .line 430
    .line 431
    move-result v3

    .line 432
    invoke-direct {v0, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 433
    .line 434
    .line 435
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 436
    .line 437
    .line 438
    move-result-object v2

    .line 439
    :goto_6
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 440
    .line 441
    .line 442
    move-result v3

    .line 443
    if-eqz v3, :cond_e

    .line 444
    .line 445
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 446
    .line 447
    .line 448
    move-result-object v3

    .line 449
    check-cast v3, LM8/e1;

    .line 450
    .line 451
    invoke-static {v3}, LP8/d;->a(LM8/e1;)LM8/V0;

    .line 452
    .line 453
    .line 454
    move-result-object v3

    .line 455
    invoke-interface {v0, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 456
    .line 457
    .line 458
    goto :goto_6

    .line 459
    :cond_e
    iget-object v2, p0, LO8/g$b;->w:LO8/g;

    .line 460
    .line 461
    invoke-static {v2}, LO8/g;->j(LO8/g;)LAc/t;

    .line 462
    .line 463
    .line 464
    move-result-object v2

    .line 465
    invoke-interface {v2}, LAc/t;->getValue()Ljava/lang/Object;

    .line 466
    .line 467
    .line 468
    move-result-object v2

    .line 469
    check-cast v2, Ljava/lang/Iterable;

    .line 470
    .line 471
    new-instance v3, Ljava/util/ArrayList;

    .line 472
    .line 473
    invoke-static {v2, v1}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 474
    .line 475
    .line 476
    move-result v1

    .line 477
    invoke-direct {v3, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 478
    .line 479
    .line 480
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 481
    .line 482
    .line 483
    move-result-object v1

    .line 484
    :goto_7
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 485
    .line 486
    .line 487
    move-result v2

    .line 488
    if-eqz v2, :cond_f

    .line 489
    .line 490
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 491
    .line 492
    .line 493
    move-result-object v2

    .line 494
    check-cast v2, LM8/V0;

    .line 495
    .line 496
    invoke-interface {v2}, LM8/Y0;->getId()Ljava/lang/String;

    .line 497
    .line 498
    .line 499
    move-result-object v2

    .line 500
    invoke-interface {v3, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 501
    .line 502
    .line 503
    goto :goto_7

    .line 504
    :cond_f
    invoke-static {v3}, LNa/u;->Y0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 505
    .line 506
    .line 507
    move-result-object v1

    .line 508
    new-instance v2, Ljava/util/ArrayList;

    .line 509
    .line 510
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 511
    .line 512
    .line 513
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 514
    .line 515
    .line 516
    move-result-object v0

    .line 517
    :cond_10
    :goto_8
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 518
    .line 519
    .line 520
    move-result v3

    .line 521
    if-eqz v3, :cond_11

    .line 522
    .line 523
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 524
    .line 525
    .line 526
    move-result-object v3

    .line 527
    move-object v4, v3

    .line 528
    check-cast v4, LM8/V0;

    .line 529
    .line 530
    invoke-interface {v4}, LM8/Y0;->getId()Ljava/lang/String;

    .line 531
    .line 532
    .line 533
    move-result-object v4

    .line 534
    invoke-interface {v1, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 535
    .line 536
    .line 537
    move-result v4

    .line 538
    if-nez v4, :cond_10

    .line 539
    .line 540
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 541
    .line 542
    .line 543
    goto :goto_8

    .line 544
    :cond_11
    iget-object v0, p0, LO8/g$b;->w:LO8/g;

    .line 545
    .line 546
    invoke-static {v0}, LO8/g;->j(LO8/g;)LAc/t;

    .line 547
    .line 548
    .line 549
    move-result-object v0

    .line 550
    iget-object v1, p0, LO8/g$b;->w:LO8/g;

    .line 551
    .line 552
    invoke-static {v1}, LO8/g;->j(LO8/g;)LAc/t;

    .line 553
    .line 554
    .line 555
    move-result-object v1

    .line 556
    invoke-interface {v1}, LAc/t;->getValue()Ljava/lang/Object;

    .line 557
    .line 558
    .line 559
    move-result-object v1

    .line 560
    check-cast v1, Ljava/util/Collection;

    .line 561
    .line 562
    invoke-static {v1, v2}, LNa/u;->F0(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    .line 563
    .line 564
    .line 565
    move-result-object v1

    .line 566
    invoke-interface {v0, v1}, LAc/t;->setValue(Ljava/lang/Object;)V

    .line 567
    .line 568
    .line 569
    goto/16 :goto_16

    .line 570
    .line 571
    :cond_12
    instance-of v0, p1, LM8/B;

    .line 572
    .line 573
    if-eqz v0, :cond_28

    .line 574
    .line 575
    move-object v0, p1

    .line 576
    check-cast v0, LM8/B;

    .line 577
    .line 578
    invoke-virtual {v0}, LM8/B;->a()Ljava/util/List;

    .line 579
    .line 580
    .line 581
    move-result-object v0

    .line 582
    if-nez v0, :cond_13

    .line 583
    .line 584
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 585
    .line 586
    .line 587
    move-result-object v0

    .line 588
    :cond_13
    new-instance v2, Ljava/util/ArrayList;

    .line 589
    .line 590
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 591
    .line 592
    .line 593
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 594
    .line 595
    .line 596
    move-result-object v3

    .line 597
    :cond_14
    :goto_9
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 598
    .line 599
    .line 600
    move-result v4

    .line 601
    const/4 v5, 0x0

    .line 602
    if-eqz v4, :cond_17

    .line 603
    .line 604
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 605
    .line 606
    .line 607
    move-result-object v4

    .line 608
    check-cast v4, LM8/Z0;

    .line 609
    .line 610
    instance-of v6, v4, LM8/Z0$a;

    .line 611
    .line 612
    if-eqz v6, :cond_15

    .line 613
    .line 614
    check-cast v4, LM8/Z0$a;

    .line 615
    .line 616
    goto :goto_a

    .line 617
    :cond_15
    move-object v4, v5

    .line 618
    :goto_a
    if-eqz v4, :cond_16

    .line 619
    .line 620
    invoke-virtual {v4}, LM8/Z0$a;->b()LM8/V0;

    .line 621
    .line 622
    .line 623
    move-result-object v4

    .line 624
    if-eqz v4, :cond_16

    .line 625
    .line 626
    instance-of v6, v4, LM8/W0;

    .line 627
    .line 628
    if-eqz v6, :cond_16

    .line 629
    .line 630
    move-object v5, v4

    .line 631
    check-cast v5, LM8/W0;

    .line 632
    .line 633
    :cond_16
    if-eqz v5, :cond_14

    .line 634
    .line 635
    invoke-interface {v2, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 636
    .line 637
    .line 638
    goto :goto_9

    .line 639
    :cond_17
    new-instance v3, Ljava/util/ArrayList;

    .line 640
    .line 641
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 642
    .line 643
    .line 644
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 645
    .line 646
    .line 647
    move-result-object v0

    .line 648
    :cond_18
    :goto_b
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 649
    .line 650
    .line 651
    move-result v4

    .line 652
    if-eqz v4, :cond_1b

    .line 653
    .line 654
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 655
    .line 656
    .line 657
    move-result-object v4

    .line 658
    check-cast v4, LM8/Z0;

    .line 659
    .line 660
    instance-of v6, v4, LM8/Z0$b;

    .line 661
    .line 662
    if-eqz v6, :cond_19

    .line 663
    .line 664
    check-cast v4, LM8/Z0$b;

    .line 665
    .line 666
    goto :goto_c

    .line 667
    :cond_19
    move-object v4, v5

    .line 668
    :goto_c
    if-eqz v4, :cond_1a

    .line 669
    .line 670
    invoke-virtual {v4}, LM8/Z0$b;->b()LM8/d1;

    .line 671
    .line 672
    .line 673
    move-result-object v4

    .line 674
    if-eqz v4, :cond_1a

    .line 675
    .line 676
    instance-of v6, v4, LM8/e1;

    .line 677
    .line 678
    if-eqz v6, :cond_1a

    .line 679
    .line 680
    check-cast v4, LM8/e1;

    .line 681
    .line 682
    goto :goto_d

    .line 683
    :cond_1a
    move-object v4, v5

    .line 684
    :goto_d
    if-eqz v4, :cond_18

    .line 685
    .line 686
    invoke-interface {v3, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 687
    .line 688
    .line 689
    goto :goto_b

    .line 690
    :cond_1b
    iget-object v0, p0, LO8/g$b;->w:LO8/g;

    .line 691
    .line 692
    invoke-static {v0}, LO8/g;->j(LO8/g;)LAc/t;

    .line 693
    .line 694
    .line 695
    move-result-object v0

    .line 696
    invoke-interface {v0}, LAc/t;->getValue()Ljava/lang/Object;

    .line 697
    .line 698
    .line 699
    move-result-object v0

    .line 700
    check-cast v0, Ljava/lang/Iterable;

    .line 701
    .line 702
    new-instance v4, Ljava/util/ArrayList;

    .line 703
    .line 704
    invoke-static {v0, v1}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 705
    .line 706
    .line 707
    move-result v5

    .line 708
    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 709
    .line 710
    .line 711
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 712
    .line 713
    .line 714
    move-result-object v0

    .line 715
    :goto_e
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 716
    .line 717
    .line 718
    move-result v5

    .line 719
    if-eqz v5, :cond_1c

    .line 720
    .line 721
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 722
    .line 723
    .line 724
    move-result-object v5

    .line 725
    check-cast v5, LM8/V0;

    .line 726
    .line 727
    invoke-interface {v5}, LM8/Y0;->getId()Ljava/lang/String;

    .line 728
    .line 729
    .line 730
    move-result-object v5

    .line 731
    invoke-interface {v4, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 732
    .line 733
    .line 734
    goto :goto_e

    .line 735
    :cond_1c
    invoke-static {v4}, LNa/u;->Y0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 736
    .line 737
    .line 738
    move-result-object v0

    .line 739
    new-instance v4, Ljava/util/ArrayList;

    .line 740
    .line 741
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 742
    .line 743
    .line 744
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 745
    .line 746
    .line 747
    move-result-object v2

    .line 748
    :cond_1d
    :goto_f
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 749
    .line 750
    .line 751
    move-result v5

    .line 752
    if-eqz v5, :cond_1e

    .line 753
    .line 754
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 755
    .line 756
    .line 757
    move-result-object v5

    .line 758
    move-object v6, v5

    .line 759
    check-cast v6, LM8/W0;

    .line 760
    .line 761
    invoke-virtual {v6}, LM8/W0;->getId()Ljava/lang/String;

    .line 762
    .line 763
    .line 764
    move-result-object v6

    .line 765
    invoke-interface {v0, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 766
    .line 767
    .line 768
    move-result v6

    .line 769
    if-nez v6, :cond_1d

    .line 770
    .line 771
    invoke-interface {v4, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 772
    .line 773
    .line 774
    goto :goto_f

    .line 775
    :cond_1e
    iget-object v0, p0, LO8/g$b;->w:LO8/g;

    .line 776
    .line 777
    invoke-static {v0}, LO8/g;->j(LO8/g;)LAc/t;

    .line 778
    .line 779
    .line 780
    move-result-object v0

    .line 781
    iget-object v2, p0, LO8/g$b;->w:LO8/g;

    .line 782
    .line 783
    invoke-static {v2}, LO8/g;->j(LO8/g;)LAc/t;

    .line 784
    .line 785
    .line 786
    move-result-object v2

    .line 787
    invoke-interface {v2}, LAc/t;->getValue()Ljava/lang/Object;

    .line 788
    .line 789
    .line 790
    move-result-object v2

    .line 791
    check-cast v2, Ljava/util/Collection;

    .line 792
    .line 793
    invoke-static {v2, v4}, LNa/u;->F0(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    .line 794
    .line 795
    .line 796
    move-result-object v2

    .line 797
    invoke-interface {v0, v2}, LAc/t;->setValue(Ljava/lang/Object;)V

    .line 798
    .line 799
    .line 800
    iget-object v0, p0, LO8/g$b;->w:LO8/g;

    .line 801
    .line 802
    invoke-static {v0}, LO8/g;->k(LO8/g;)LAc/t;

    .line 803
    .line 804
    .line 805
    move-result-object v0

    .line 806
    invoke-interface {v0}, LAc/t;->getValue()Ljava/lang/Object;

    .line 807
    .line 808
    .line 809
    move-result-object v0

    .line 810
    check-cast v0, Ljava/lang/Iterable;

    .line 811
    .line 812
    new-instance v2, Ljava/util/ArrayList;

    .line 813
    .line 814
    invoke-static {v0, v1}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 815
    .line 816
    .line 817
    move-result v4

    .line 818
    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 819
    .line 820
    .line 821
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 822
    .line 823
    .line 824
    move-result-object v0

    .line 825
    :goto_10
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 826
    .line 827
    .line 828
    move-result v4

    .line 829
    if-eqz v4, :cond_1f

    .line 830
    .line 831
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 832
    .line 833
    .line 834
    move-result-object v4

    .line 835
    check-cast v4, LM8/d1;

    .line 836
    .line 837
    invoke-interface {v4}, LM8/Y0;->getId()Ljava/lang/String;

    .line 838
    .line 839
    .line 840
    move-result-object v4

    .line 841
    invoke-interface {v2, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 842
    .line 843
    .line 844
    goto :goto_10

    .line 845
    :cond_1f
    invoke-static {v2}, LNa/u;->Y0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 846
    .line 847
    .line 848
    move-result-object v0

    .line 849
    new-instance v2, Ljava/util/ArrayList;

    .line 850
    .line 851
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 852
    .line 853
    .line 854
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 855
    .line 856
    .line 857
    move-result-object v4

    .line 858
    :cond_20
    :goto_11
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 859
    .line 860
    .line 861
    move-result v5

    .line 862
    if-eqz v5, :cond_21

    .line 863
    .line 864
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 865
    .line 866
    .line 867
    move-result-object v5

    .line 868
    move-object v6, v5

    .line 869
    check-cast v6, LM8/e1;

    .line 870
    .line 871
    invoke-virtual {v6}, LM8/e1;->getId()Ljava/lang/String;

    .line 872
    .line 873
    .line 874
    move-result-object v6

    .line 875
    invoke-interface {v0, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 876
    .line 877
    .line 878
    move-result v6

    .line 879
    if-nez v6, :cond_20

    .line 880
    .line 881
    invoke-interface {v2, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 882
    .line 883
    .line 884
    goto :goto_11

    .line 885
    :cond_21
    iget-object v0, p0, LO8/g$b;->w:LO8/g;

    .line 886
    .line 887
    invoke-static {v0}, LO8/g;->k(LO8/g;)LAc/t;

    .line 888
    .line 889
    .line 890
    move-result-object v0

    .line 891
    iget-object v4, p0, LO8/g$b;->w:LO8/g;

    .line 892
    .line 893
    invoke-static {v4}, LO8/g;->k(LO8/g;)LAc/t;

    .line 894
    .line 895
    .line 896
    move-result-object v4

    .line 897
    invoke-interface {v4}, LAc/t;->getValue()Ljava/lang/Object;

    .line 898
    .line 899
    .line 900
    move-result-object v4

    .line 901
    check-cast v4, Ljava/util/Collection;

    .line 902
    .line 903
    invoke-static {v4, v2}, LNa/u;->F0(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    .line 904
    .line 905
    .line 906
    move-result-object v2

    .line 907
    invoke-interface {v0, v2}, LAc/t;->setValue(Ljava/lang/Object;)V

    .line 908
    .line 909
    .line 910
    new-instance v0, Ljava/util/ArrayList;

    .line 911
    .line 912
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 913
    .line 914
    .line 915
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 916
    .line 917
    .line 918
    move-result-object v2

    .line 919
    :cond_22
    :goto_12
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 920
    .line 921
    .line 922
    move-result v3

    .line 923
    if-eqz v3, :cond_23

    .line 924
    .line 925
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 926
    .line 927
    .line 928
    move-result-object v3

    .line 929
    instance-of v4, v3, LM8/e1;

    .line 930
    .line 931
    if-eqz v4, :cond_22

    .line 932
    .line 933
    invoke-interface {v0, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 934
    .line 935
    .line 936
    goto :goto_12

    .line 937
    :cond_23
    new-instance v2, Ljava/util/ArrayList;

    .line 938
    .line 939
    invoke-static {v0, v1}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 940
    .line 941
    .line 942
    move-result v3

    .line 943
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 944
    .line 945
    .line 946
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 947
    .line 948
    .line 949
    move-result-object v0

    .line 950
    :goto_13
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 951
    .line 952
    .line 953
    move-result v3

    .line 954
    if-eqz v3, :cond_24

    .line 955
    .line 956
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 957
    .line 958
    .line 959
    move-result-object v3

    .line 960
    check-cast v3, LM8/e1;

    .line 961
    .line 962
    invoke-static {v3}, LP8/d;->a(LM8/e1;)LM8/V0;

    .line 963
    .line 964
    .line 965
    move-result-object v3

    .line 966
    invoke-interface {v2, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 967
    .line 968
    .line 969
    goto :goto_13

    .line 970
    :cond_24
    iget-object v0, p0, LO8/g$b;->w:LO8/g;

    .line 971
    .line 972
    invoke-static {v0}, LO8/g;->j(LO8/g;)LAc/t;

    .line 973
    .line 974
    .line 975
    move-result-object v0

    .line 976
    invoke-interface {v0}, LAc/t;->getValue()Ljava/lang/Object;

    .line 977
    .line 978
    .line 979
    move-result-object v0

    .line 980
    check-cast v0, Ljava/lang/Iterable;

    .line 981
    .line 982
    new-instance v3, Ljava/util/ArrayList;

    .line 983
    .line 984
    invoke-static {v0, v1}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 985
    .line 986
    .line 987
    move-result v1

    .line 988
    invoke-direct {v3, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 989
    .line 990
    .line 991
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 992
    .line 993
    .line 994
    move-result-object v0

    .line 995
    :goto_14
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 996
    .line 997
    .line 998
    move-result v1

    .line 999
    if-eqz v1, :cond_25

    .line 1000
    .line 1001
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1002
    .line 1003
    .line 1004
    move-result-object v1

    .line 1005
    check-cast v1, LM8/V0;

    .line 1006
    .line 1007
    invoke-interface {v1}, LM8/Y0;->getId()Ljava/lang/String;

    .line 1008
    .line 1009
    .line 1010
    move-result-object v1

    .line 1011
    invoke-interface {v3, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 1012
    .line 1013
    .line 1014
    goto :goto_14

    .line 1015
    :cond_25
    invoke-static {v3}, LNa/u;->Y0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 1016
    .line 1017
    .line 1018
    move-result-object v0

    .line 1019
    new-instance v1, Ljava/util/ArrayList;

    .line 1020
    .line 1021
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 1022
    .line 1023
    .line 1024
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1025
    .line 1026
    .line 1027
    move-result-object v2

    .line 1028
    :cond_26
    :goto_15
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 1029
    .line 1030
    .line 1031
    move-result v3

    .line 1032
    if-eqz v3, :cond_27

    .line 1033
    .line 1034
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1035
    .line 1036
    .line 1037
    move-result-object v3

    .line 1038
    move-object v4, v3

    .line 1039
    check-cast v4, LM8/V0;

    .line 1040
    .line 1041
    invoke-interface {v4}, LM8/Y0;->getId()Ljava/lang/String;

    .line 1042
    .line 1043
    .line 1044
    move-result-object v4

    .line 1045
    invoke-interface {v0, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 1046
    .line 1047
    .line 1048
    move-result v4

    .line 1049
    if-nez v4, :cond_26

    .line 1050
    .line 1051
    invoke-interface {v1, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 1052
    .line 1053
    .line 1054
    goto :goto_15

    .line 1055
    :cond_27
    iget-object v0, p0, LO8/g$b;->w:LO8/g;

    .line 1056
    .line 1057
    invoke-static {v0}, LO8/g;->j(LO8/g;)LAc/t;

    .line 1058
    .line 1059
    .line 1060
    move-result-object v0

    .line 1061
    iget-object v2, p0, LO8/g$b;->w:LO8/g;

    .line 1062
    .line 1063
    invoke-static {v2}, LO8/g;->j(LO8/g;)LAc/t;

    .line 1064
    .line 1065
    .line 1066
    move-result-object v2

    .line 1067
    invoke-interface {v2}, LAc/t;->getValue()Ljava/lang/Object;

    .line 1068
    .line 1069
    .line 1070
    move-result-object v2

    .line 1071
    check-cast v2, Ljava/util/Collection;

    .line 1072
    .line 1073
    invoke-static {v2, v1}, LNa/u;->F0(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    .line 1074
    .line 1075
    .line 1076
    move-result-object v1

    .line 1077
    invoke-interface {v0, v1}, LAc/t;->setValue(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 1078
    .line 1079
    .line 1080
    :goto_16
    iget-object v0, p0, LO8/g$b;->w:LO8/g;

    .line 1081
    .line 1082
    new-instance v1, LO8/i;

    .line 1083
    .line 1084
    invoke-direct {v1}, LO8/i;-><init>()V

    .line 1085
    .line 1086
    .line 1087
    invoke-static {v0, v1}, LO8/g;->n(LO8/g;Lkotlin/jvm/functions/Function1;)V

    .line 1088
    .line 1089
    .line 1090
    return-object p1

    .line 1091
    :cond_28
    :try_start_2
    new-instance p1, LMa/n;

    .line 1092
    .line 1093
    invoke-direct {p1}, LMa/n;-><init>()V

    .line 1094
    .line 1095
    .line 1096
    throw p1
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 1097
    :goto_17
    :try_start_3
    iget-object v0, p0, LO8/g$b;->w:LO8/g;

    .line 1098
    .line 1099
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1100
    .line 1101
    .line 1102
    move-result-object v1

    .line 1103
    invoke-static {v0, v1}, LO8/g;->m(LO8/g;Ljava/lang/String;)V

    .line 1104
    .line 1105
    .line 1106
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 1107
    :goto_18
    iget-object v0, p0, LO8/g$b;->w:LO8/g;

    .line 1108
    .line 1109
    new-instance v1, LO8/i;

    .line 1110
    .line 1111
    invoke-direct {v1}, LO8/i;-><init>()V

    .line 1112
    .line 1113
    .line 1114
    invoke-static {v0, v1}, LO8/g;->n(LO8/g;Lkotlin/jvm/functions/Function1;)V

    .line 1115
    .line 1116
    .line 1117
    throw p1
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LM8/b1;

    .line 2
    .line 3
    check-cast p2, LQa/e;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LO8/g$b;->C(LM8/b1;LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
