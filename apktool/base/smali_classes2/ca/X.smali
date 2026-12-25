.class public final Lca/X;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Lib/d;

.field private final b:Lca/F;


# direct methods
.method public constructor <init>(Lib/d;)V
    .locals 1

    .line 1
    const-string v0, "klass"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lca/X;->a:Lib/d;

    .line 10
    .line 11
    const-class v0, LMa/D;

    .line 12
    .line 13
    invoke-static {v0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {p1, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    new-instance p1, Lca/F$q;

    .line 24
    .line 25
    invoke-direct {p1}, Lca/F$q;-><init>()V

    .line 26
    .line 27
    .line 28
    goto/16 :goto_0

    .line 29
    .line 30
    :cond_0
    const-class v0, Landroid/os/Bundle;

    .line 31
    .line 32
    invoke-static {v0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-static {p1, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    new-instance p1, Lca/F$e;

    .line 43
    .line 44
    invoke-direct {p1}, Lca/F$e;-><init>()V

    .line 45
    .line 46
    .line 47
    goto/16 :goto_0

    .line 48
    .line 49
    :cond_1
    const-class v0, [I

    .line 50
    .line 51
    invoke-static {v0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-static {p1, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_2

    .line 60
    .line 61
    new-instance p1, Lca/F$m;

    .line 62
    .line 63
    invoke-direct {p1}, Lca/F$m;-><init>()V

    .line 64
    .line 65
    .line 66
    goto/16 :goto_0

    .line 67
    .line 68
    :cond_2
    const-class v0, [F

    .line 69
    .line 70
    invoke-static {v0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-static {p1, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    if-eqz v0, :cond_3

    .line 79
    .line 80
    new-instance p1, Lca/F$l;

    .line 81
    .line 82
    invoke-direct {p1}, Lca/F$l;-><init>()V

    .line 83
    .line 84
    .line 85
    goto/16 :goto_0

    .line 86
    .line 87
    :cond_3
    const-class v0, [D

    .line 88
    .line 89
    invoke-static {v0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-static {p1, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    if-eqz v0, :cond_4

    .line 98
    .line 99
    new-instance p1, Lca/F$h;

    .line 100
    .line 101
    invoke-direct {p1}, Lca/F$h;-><init>()V

    .line 102
    .line 103
    .line 104
    goto/16 :goto_0

    .line 105
    .line 106
    :cond_4
    const-class v0, [Z

    .line 107
    .line 108
    invoke-static {v0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-static {p1, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v0

    .line 116
    if-eqz v0, :cond_5

    .line 117
    .line 118
    new-instance p1, Lca/F$d;

    .line 119
    .line 120
    invoke-direct {p1}, Lca/F$d;-><init>()V

    .line 121
    .line 122
    .line 123
    goto/16 :goto_0

    .line 124
    .line 125
    :cond_5
    const-class v0, [B

    .line 126
    .line 127
    invoke-static {v0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    invoke-static {p1, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result v0

    .line 135
    if-eqz v0, :cond_6

    .line 136
    .line 137
    new-instance p1, Lca/F$f;

    .line 138
    .line 139
    invoke-direct {p1}, Lca/F$f;-><init>()V

    .line 140
    .line 141
    .line 142
    goto/16 :goto_0

    .line 143
    .line 144
    :cond_6
    const-class v0, Ljava/net/URI;

    .line 145
    .line 146
    invoke-static {v0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    invoke-static {p1, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v0

    .line 154
    if-eqz v0, :cond_7

    .line 155
    .line 156
    new-instance p1, Lca/F$t;

    .line 157
    .line 158
    invoke-direct {p1}, Lca/F$t;-><init>()V

    .line 159
    .line 160
    .line 161
    goto/16 :goto_0

    .line 162
    .line 163
    :cond_7
    const-class v0, Ljava/net/URL;

    .line 164
    .line 165
    invoke-static {v0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    invoke-static {p1, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    move-result v0

    .line 173
    if-eqz v0, :cond_8

    .line 174
    .line 175
    new-instance p1, Lca/F$u;

    .line 176
    .line 177
    invoke-direct {p1}, Lca/F$u;-><init>()V

    .line 178
    .line 179
    .line 180
    goto/16 :goto_0

    .line 181
    .line 182
    :cond_8
    const-class v0, Landroid/net/Uri;

    .line 183
    .line 184
    invoke-static {v0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    invoke-static {p1, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    move-result v0

    .line 192
    if-eqz v0, :cond_9

    .line 193
    .line 194
    new-instance p1, Lca/F$a;

    .line 195
    .line 196
    invoke-direct {p1}, Lca/F$a;-><init>()V

    .line 197
    .line 198
    .line 199
    goto :goto_0

    .line 200
    :cond_9
    const-class v0, Ljava/io/File;

    .line 201
    .line 202
    invoke-static {v0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    invoke-static {p1, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    move-result v0

    .line 210
    if-eqz v0, :cond_a

    .line 211
    .line 212
    new-instance p1, Lca/F$k;

    .line 213
    .line 214
    invoke-direct {p1}, Lca/F$k;-><init>()V

    .line 215
    .line 216
    .line 217
    goto :goto_0

    .line 218
    :cond_a
    const-class v0, Lkotlin/Pair;

    .line 219
    .line 220
    invoke-static {v0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    invoke-static {p1, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 225
    .line 226
    .line 227
    move-result v0

    .line 228
    if-eqz v0, :cond_b

    .line 229
    .line 230
    new-instance p1, Lca/F$p;

    .line 231
    .line 232
    invoke-direct {p1}, Lca/F$p;-><init>()V

    .line 233
    .line 234
    .line 235
    goto :goto_0

    .line 236
    :cond_b
    sget-object v0, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    .line 237
    .line 238
    invoke-static {v0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 239
    .line 240
    .line 241
    move-result-object v0

    .line 242
    invoke-static {p1, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 243
    .line 244
    .line 245
    move-result v0

    .line 246
    if-eqz v0, :cond_c

    .line 247
    .line 248
    new-instance p1, Lca/F$n;

    .line 249
    .line 250
    invoke-direct {p1}, Lca/F$n;-><init>()V

    .line 251
    .line 252
    .line 253
    goto :goto_0

    .line 254
    :cond_c
    const-class v0, Lwc/a;

    .line 255
    .line 256
    invoke-static {v0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 257
    .line 258
    .line 259
    move-result-object v0

    .line 260
    invoke-static {p1, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 261
    .line 262
    .line 263
    move-result v0

    .line 264
    if-eqz v0, :cond_d

    .line 265
    .line 266
    new-instance p1, Lca/F$i;

    .line 267
    .line 268
    invoke-direct {p1}, Lca/F$i;-><init>()V

    .line 269
    .line 270
    .line 271
    goto :goto_0

    .line 272
    :cond_d
    const-class v0, Ljava/lang/Object;

    .line 273
    .line 274
    invoke-static {v0}, Lbb/E;->b(Ljava/lang/Class;)Lib/d;

    .line 275
    .line 276
    .line 277
    move-result-object v0

    .line 278
    invoke-static {p1, v0}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 279
    .line 280
    .line 281
    move-result p1

    .line 282
    if-eqz p1, :cond_e

    .line 283
    .line 284
    new-instance p1, Lca/F$b;

    .line 285
    .line 286
    invoke-direct {p1}, Lca/F$b;-><init>()V

    .line 287
    .line 288
    .line 289
    goto :goto_0

    .line 290
    :cond_e
    const/4 p1, 0x0

    .line 291
    :goto_0
    if-nez p1, :cond_15

    .line 292
    .line 293
    invoke-static {p0}, Lca/X;->a(Lca/X;)Lib/d;

    .line 294
    .line 295
    .line 296
    move-result-object p1

    .line 297
    invoke-static {p1}, LZa/a;->b(Lib/d;)Ljava/lang/Class;

    .line 298
    .line 299
    .line 300
    move-result-object p1

    .line 301
    const-class v0, Ljava/util/Map;

    .line 302
    .line 303
    invoke-virtual {v0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 304
    .line 305
    .line 306
    move-result p1

    .line 307
    if-eqz p1, :cond_f

    .line 308
    .line 309
    new-instance p1, Lca/F$o;

    .line 310
    .line 311
    invoke-direct {p1}, Lca/F$o;-><init>()V

    .line 312
    .line 313
    .line 314
    goto/16 :goto_1

    .line 315
    .line 316
    :cond_f
    invoke-static {p0}, Lca/X;->a(Lca/X;)Lib/d;

    .line 317
    .line 318
    .line 319
    move-result-object p1

    .line 320
    invoke-static {p1}, LZa/a;->b(Lib/d;)Ljava/lang/Class;

    .line 321
    .line 322
    .line 323
    move-result-object p1

    .line 324
    const-class v0, Ljava/lang/Enum;

    .line 325
    .line 326
    invoke-virtual {v0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 327
    .line 328
    .line 329
    move-result p1

    .line 330
    if-eqz p1, :cond_10

    .line 331
    .line 332
    new-instance p1, Lca/F$j;

    .line 333
    .line 334
    invoke-direct {p1}, Lca/F$j;-><init>()V

    .line 335
    .line 336
    .line 337
    goto :goto_1

    .line 338
    :cond_10
    invoke-static {p0}, Lca/X;->a(Lca/X;)Lib/d;

    .line 339
    .line 340
    .line 341
    move-result-object p1

    .line 342
    invoke-static {p1}, LZa/a;->b(Lib/d;)Ljava/lang/Class;

    .line 343
    .line 344
    .line 345
    move-result-object p1

    .line 346
    const-class v0, LZ9/c;

    .line 347
    .line 348
    invoke-virtual {v0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 349
    .line 350
    .line 351
    move-result p1

    .line 352
    if-eqz p1, :cond_11

    .line 353
    .line 354
    new-instance p1, Lca/F$s;

    .line 355
    .line 356
    invoke-direct {p1}, Lca/F$s;-><init>()V

    .line 357
    .line 358
    .line 359
    goto :goto_1

    .line 360
    :cond_11
    invoke-static {p0}, Lca/X;->a(Lca/X;)Lib/d;

    .line 361
    .line 362
    .line 363
    move-result-object p1

    .line 364
    invoke-static {p1}, LZa/a;->b(Lib/d;)Ljava/lang/Class;

    .line 365
    .line 366
    .line 367
    move-result-object p1

    .line 368
    const-class v0, Lba/i;

    .line 369
    .line 370
    invoke-virtual {v0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 371
    .line 372
    .line 373
    move-result p1

    .line 374
    if-eqz p1, :cond_12

    .line 375
    .line 376
    new-instance p1, Lca/F$r;

    .line 377
    .line 378
    invoke-direct {p1}, Lca/F$r;-><init>()V

    .line 379
    .line 380
    .line 381
    goto :goto_1

    .line 382
    :cond_12
    invoke-static {p0}, Lca/X;->a(Lca/X;)Lib/d;

    .line 383
    .line 384
    .line 385
    move-result-object p1

    .line 386
    invoke-static {p1}, LZa/a;->b(Lib/d;)Ljava/lang/Class;

    .line 387
    .line 388
    .line 389
    move-result-object p1

    .line 390
    const-class v0, [Ljava/lang/Object;

    .line 391
    .line 392
    invoke-virtual {v0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 393
    .line 394
    .line 395
    move-result p1

    .line 396
    if-eqz p1, :cond_13

    .line 397
    .line 398
    new-instance p1, Lca/F$c;

    .line 399
    .line 400
    invoke-direct {p1}, Lca/F$c;-><init>()V

    .line 401
    .line 402
    .line 403
    goto :goto_1

    .line 404
    :cond_13
    invoke-static {p0}, Lca/X;->a(Lca/X;)Lib/d;

    .line 405
    .line 406
    .line 407
    move-result-object p1

    .line 408
    invoke-static {p1}, LZa/a;->b(Lib/d;)Ljava/lang/Class;

    .line 409
    .line 410
    .line 411
    move-result-object p1

    .line 412
    const-class v0, Ljava/util/Collection;

    .line 413
    .line 414
    invoke-virtual {v0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 415
    .line 416
    .line 417
    move-result p1

    .line 418
    if-eqz p1, :cond_14

    .line 419
    .line 420
    new-instance p1, Lca/F$g;

    .line 421
    .line 422
    invoke-direct {p1}, Lca/F$g;-><init>()V

    .line 423
    .line 424
    .line 425
    goto :goto_1

    .line 426
    :cond_14
    new-instance p1, Lca/F$q;

    .line 427
    .line 428
    invoke-direct {p1}, Lca/F$q;-><init>()V

    .line 429
    .line 430
    .line 431
    :cond_15
    :goto_1
    iput-object p1, p0, Lca/X;->b:Lca/F;

    .line 432
    .line 433
    return-void
.end method

.method public static final synthetic a(Lca/X;)Lib/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lca/X;->a:Lib/d;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final b(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lca/X;->b:Lca/F;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lca/F;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
