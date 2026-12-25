.class public final Le3/v;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Le3/r;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Le3/v$a;
    }
.end annotation


# static fields
.field private static final synthetic g:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;


# instance fields
.field private final a:Le3/v$a;

.field private final b:Lxc/N;

.field private final c:Lw3/A;

.field private final d:Lq3/q;

.field private final e:Le3/h;

.field private volatile synthetic f:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-class v0, Le3/v;

    .line 2
    .line 3
    const-string v1, "f"

    .line 4
    .line 5
    invoke-static {v0, v1}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->newUpdater(Ljava/lang/Class;Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Le3/v;->g:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(Le3/v$a;)V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Le3/v;->a:Le3/v$a;

    .line 5
    .line 6
    invoke-virtual {p1}, Le3/v$a;->f()Lw3/s;

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-static {v0}, Le3/y;->d(Lw3/s;)Lxc/N;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    iput-object v1, p0, Le3/v;->b:Lxc/N;

    .line 15
    .line 16
    invoke-static {p0}, Lw3/B;->a(Le3/v;)Lw3/A;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    iput-object v1, p0, Le3/v;->c:Lw3/A;

    .line 21
    .line 22
    invoke-virtual {p1}, Le3/v$a;->f()Lw3/s;

    .line 23
    .line 24
    .line 25
    invoke-static {p0, v1, v0}, Lq3/r;->a(Le3/r;Lw3/A;Lw3/s;)Lq3/q;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    iput-object v2, p0, Le3/v;->d:Lq3/q;

    .line 30
    .line 31
    invoke-virtual {p1}, Le3/v$a;->g()Lkotlin/Lazy;

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1}, Le3/v$a;->d()Lkotlin/Lazy;

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1}, Le3/v$a;->b()Le3/h;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-virtual {v3}, Le3/h;->l()Le3/h$a;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-static {v3, p1}, Le3/y;->f(Le3/h$a;Le3/v$a;)Le3/h$a;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    invoke-static {v3, p1}, Le3/z;->a(Le3/h$a;Le3/v$a;)Le3/h$a;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    invoke-static {v3, p1}, Le3/A;->a(Le3/h$a;Le3/v$a;)Le3/h$a;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    invoke-static {v3, p1}, Le3/B;->a(Le3/h$a;Le3/v$a;)Le3/h$a;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    invoke-static {v3}, Le3/y;->e(Le3/h$a;)Le3/h$a;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    new-instance v4, Li3/a;

    .line 66
    .line 67
    invoke-virtual {p1}, Le3/v$a;->f()Lw3/s;

    .line 68
    .line 69
    .line 70
    invoke-direct {v4, p0, v1, v2, v0}, Li3/a;-><init>(Le3/r;Lw3/A;Lq3/q;Lw3/s;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v3, v4}, Le3/h$a;->i(Li3/c;)Le3/h$a;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-virtual {p1}, Le3/h$a;->p()Le3/h;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    iput-object p1, p0, Le3/v;->e:Le3/h;

    .line 82
    .line 83
    const/4 p1, 0x0

    .line 84
    iput p1, p0, Le3/v;->f:I

    .line 85
    .line 86
    return-void
.end method

.method public static final synthetic f(Le3/v;Lq3/f;ILQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Le3/v;->g(Lq3/f;ILQa/e;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final g(Lq3/f;ILQa/e;)Ljava/lang/Object;
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    instance-of v3, v2, Le3/v$c;

    .line 8
    .line 9
    if-eqz v3, :cond_0

    .line 10
    .line 11
    move-object v3, v2

    .line 12
    check-cast v3, Le3/v$c;

    .line 13
    .line 14
    iget v4, v3, Le3/v$c;->A:I

    .line 15
    .line 16
    const/high16 v5, -0x80000000

    .line 17
    .line 18
    and-int v6, v4, v5

    .line 19
    .line 20
    if-eqz v6, :cond_0

    .line 21
    .line 22
    sub-int/2addr v4, v5

    .line 23
    iput v4, v3, Le3/v$c;->A:I

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance v3, Le3/v$c;

    .line 27
    .line 28
    invoke-direct {v3, v1, v2}, Le3/v$c;-><init>(Le3/v;LQa/e;)V

    .line 29
    .line 30
    .line 31
    :goto_0
    iget-object v2, v3, Le3/v$c;->y:Ljava/lang/Object;

    .line 32
    .line 33
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    iget v5, v3, Le3/v$c;->A:I

    .line 38
    .line 39
    const/4 v6, 0x3

    .line 40
    const/4 v7, 0x2

    .line 41
    const/4 v8, 0x0

    .line 42
    const/4 v9, 0x1

    .line 43
    if-eqz v5, :cond_4

    .line 44
    .line 45
    if-eq v5, v9, :cond_3

    .line 46
    .line 47
    if-eq v5, v7, :cond_2

    .line 48
    .line 49
    if-ne v5, v6, :cond_1

    .line 50
    .line 51
    iget-object v0, v3, Le3/v$c;->w:Ljava/lang/Object;

    .line 52
    .line 53
    move-object v4, v0

    .line 54
    check-cast v4, Le3/j;

    .line 55
    .line 56
    iget-object v0, v3, Le3/v$c;->v:Ljava/lang/Object;

    .line 57
    .line 58
    move-object v5, v0

    .line 59
    check-cast v5, Lq3/f;

    .line 60
    .line 61
    iget-object v0, v3, Le3/v$c;->u:Ljava/lang/Object;

    .line 62
    .line 63
    move-object v6, v0

    .line 64
    check-cast v6, Lq3/p;

    .line 65
    .line 66
    iget-object v0, v3, Le3/v$c;->t:Ljava/lang/Object;

    .line 67
    .line 68
    move-object v3, v0

    .line 69
    check-cast v3, Le3/v;

    .line 70
    .line 71
    :try_start_0
    invoke-static {v2}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 72
    .line 73
    .line 74
    goto/16 :goto_a

    .line 75
    .line 76
    :catchall_0
    move-exception v0

    .line 77
    goto/16 :goto_d

    .line 78
    .line 79
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 80
    .line 81
    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 82
    .line 83
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    throw v0

    .line 87
    :cond_2
    iget-object v0, v3, Le3/v$c;->x:Ljava/lang/Object;

    .line 88
    .line 89
    check-cast v0, Le3/n;

    .line 90
    .line 91
    iget-object v5, v3, Le3/v$c;->w:Ljava/lang/Object;

    .line 92
    .line 93
    check-cast v5, Le3/j;

    .line 94
    .line 95
    iget-object v7, v3, Le3/v$c;->v:Ljava/lang/Object;

    .line 96
    .line 97
    check-cast v7, Lq3/f;

    .line 98
    .line 99
    iget-object v9, v3, Le3/v$c;->u:Ljava/lang/Object;

    .line 100
    .line 101
    check-cast v9, Lq3/p;

    .line 102
    .line 103
    iget-object v10, v3, Le3/v$c;->t:Ljava/lang/Object;

    .line 104
    .line 105
    check-cast v10, Le3/v;

    .line 106
    .line 107
    :try_start_1
    invoke-static {v2}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 108
    .line 109
    .line 110
    move-object v13, v7

    .line 111
    move-object v14, v10

    .line 112
    :goto_1
    move-object/from16 v17, v0

    .line 113
    .line 114
    goto/16 :goto_8

    .line 115
    .line 116
    :catchall_1
    move-exception v0

    .line 117
    move-object v4, v5

    .line 118
    move-object v5, v7

    .line 119
    move-object v6, v9

    .line 120
    move-object v3, v10

    .line 121
    goto/16 :goto_d

    .line 122
    .line 123
    :cond_3
    iget-object v0, v3, Le3/v$c;->w:Ljava/lang/Object;

    .line 124
    .line 125
    move-object v5, v0

    .line 126
    check-cast v5, Le3/j;

    .line 127
    .line 128
    iget-object v0, v3, Le3/v$c;->v:Ljava/lang/Object;

    .line 129
    .line 130
    move-object v9, v0

    .line 131
    check-cast v9, Lq3/f;

    .line 132
    .line 133
    iget-object v0, v3, Le3/v$c;->u:Ljava/lang/Object;

    .line 134
    .line 135
    move-object v10, v0

    .line 136
    check-cast v10, Lq3/p;

    .line 137
    .line 138
    iget-object v0, v3, Le3/v$c;->t:Ljava/lang/Object;

    .line 139
    .line 140
    move-object v11, v0

    .line 141
    check-cast v11, Le3/v;

    .line 142
    .line 143
    :try_start_2
    invoke-static {v2}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 144
    .line 145
    .line 146
    goto :goto_4

    .line 147
    :catchall_2
    move-exception v0

    .line 148
    move-object v4, v5

    .line 149
    move-object v5, v9

    .line 150
    move-object v6, v10

    .line 151
    :goto_2
    move-object v3, v11

    .line 152
    goto/16 :goto_d

    .line 153
    .line 154
    :cond_4
    invoke-static {v2}, LMa/r;->b(Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    iget-object v2, v1, Le3/v;->d:Lq3/q;

    .line 158
    .line 159
    invoke-interface {v3}, LQa/e;->a()LQa/i;

    .line 160
    .line 161
    .line 162
    move-result-object v5

    .line 163
    invoke-static {v5}, Lxc/z0;->k(LQa/i;)Lxc/w0;

    .line 164
    .line 165
    .line 166
    move-result-object v5

    .line 167
    if-nez p2, :cond_5

    .line 168
    .line 169
    move v10, v9

    .line 170
    goto :goto_3

    .line 171
    :cond_5
    const/4 v10, 0x0

    .line 172
    :goto_3
    invoke-interface {v2, v0, v5, v10}, Lq3/q;->b(Lq3/f;Lxc/w0;Z)Lq3/p;

    .line 173
    .line 174
    .line 175
    move-result-object v2

    .line 176
    invoke-interface {v2}, Lq3/p;->a()V

    .line 177
    .line 178
    .line 179
    iget-object v5, v1, Le3/v;->d:Lq3/q;

    .line 180
    .line 181
    invoke-interface {v5, v0}, Lq3/q;->d(Lq3/f;)Lq3/f;

    .line 182
    .line 183
    .line 184
    move-result-object v5

    .line 185
    iget-object v0, v1, Le3/v;->a:Le3/v$a;

    .line 186
    .line 187
    invoke-virtual {v0}, Le3/v$a;->e()Le3/j$c;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    invoke-interface {v0, v5}, Le3/j$c;->a(Lq3/f;)Le3/j;

    .line 192
    .line 193
    .line 194
    move-result-object v10

    .line 195
    :try_start_3
    invoke-virtual {v5}, Lq3/f;->d()Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    sget-object v11, Lq3/l;->a:Lq3/l;

    .line 200
    .line 201
    invoke-static {v0, v11}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 202
    .line 203
    .line 204
    move-result v0

    .line 205
    if-nez v0, :cond_10

    .line 206
    .line 207
    invoke-interface {v2}, Lq3/p;->start()V

    .line 208
    .line 209
    .line 210
    if-nez p2, :cond_7

    .line 211
    .line 212
    iput-object v1, v3, Le3/v$c;->t:Ljava/lang/Object;

    .line 213
    .line 214
    iput-object v2, v3, Le3/v$c;->u:Ljava/lang/Object;

    .line 215
    .line 216
    iput-object v5, v3, Le3/v$c;->v:Ljava/lang/Object;

    .line 217
    .line 218
    iput-object v10, v3, Le3/v$c;->w:Ljava/lang/Object;

    .line 219
    .line 220
    iput v9, v3, Le3/v$c;->A:I

    .line 221
    .line 222
    invoke-interface {v2, v3}, Lq3/p;->b(LQa/e;)Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    move-result-object v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 226
    if-ne v0, v4, :cond_6

    .line 227
    .line 228
    goto/16 :goto_9

    .line 229
    .line 230
    :cond_6
    move-object v11, v1

    .line 231
    move-object v9, v5

    .line 232
    move-object v5, v10

    .line 233
    move-object v10, v2

    .line 234
    :goto_4
    move-object v2, v10

    .line 235
    goto :goto_5

    .line 236
    :catchall_3
    move-exception v0

    .line 237
    move-object v3, v1

    .line 238
    move-object v6, v2

    .line 239
    move-object v4, v10

    .line 240
    goto/16 :goto_d

    .line 241
    .line 242
    :cond_7
    move-object v11, v1

    .line 243
    move-object v9, v5

    .line 244
    move-object v5, v10

    .line 245
    :goto_5
    :try_start_4
    invoke-virtual {v9}, Lq3/f;->u()Ll3/d$b;

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    if-eqz v0, :cond_8

    .line 250
    .line 251
    invoke-virtual {v11}, Le3/v;->d()Ll3/d;

    .line 252
    .line 253
    .line 254
    move-result-object v10

    .line 255
    if-eqz v10, :cond_8

    .line 256
    .line 257
    invoke-interface {v10, v0}, Ll3/d;->b(Ll3/d$b;)Ll3/d$c;

    .line 258
    .line 259
    .line 260
    move-result-object v0

    .line 261
    if-eqz v0, :cond_8

    .line 262
    .line 263
    invoke-virtual {v0}, Ll3/d$c;->b()Le3/n;

    .line 264
    .line 265
    .line 266
    move-result-object v0

    .line 267
    goto :goto_6

    .line 268
    :catchall_4
    move-exception v0

    .line 269
    move-object v6, v2

    .line 270
    move-object v4, v5

    .line 271
    move-object v5, v9

    .line 272
    goto :goto_2

    .line 273
    :cond_8
    move-object v0, v8

    .line 274
    :goto_6
    invoke-virtual {v9}, Lq3/f;->y()Lu3/a;

    .line 275
    .line 276
    .line 277
    move-result-object v10

    .line 278
    if-eqz v10, :cond_a

    .line 279
    .line 280
    if-nez v0, :cond_9

    .line 281
    .line 282
    invoke-virtual {v9}, Lq3/f;->B()Le3/n;

    .line 283
    .line 284
    .line 285
    move-result-object v12

    .line 286
    goto :goto_7

    .line 287
    :cond_9
    move-object v12, v0

    .line 288
    :goto_7
    invoke-interface {v10, v12}, Lu3/a;->c(Le3/n;)V

    .line 289
    .line 290
    .line 291
    :cond_a
    invoke-virtual {v5, v9}, Le3/j;->b(Lq3/f;)V

    .line 292
    .line 293
    .line 294
    invoke-virtual {v9}, Lq3/f;->p()Lq3/f$d;

    .line 295
    .line 296
    .line 297
    move-result-object v10

    .line 298
    if-eqz v10, :cond_b

    .line 299
    .line 300
    invoke-interface {v10, v9}, Lq3/f$d;->b(Lq3/f;)V

    .line 301
    .line 302
    .line 303
    :cond_b
    invoke-virtual {v9}, Lq3/f;->x()Lr3/h;

    .line 304
    .line 305
    .line 306
    move-result-object v10

    .line 307
    invoke-virtual {v5, v9, v10}, Le3/j;->n(Lq3/f;Lr3/h;)V

    .line 308
    .line 309
    .line 310
    iput-object v11, v3, Le3/v$c;->t:Ljava/lang/Object;

    .line 311
    .line 312
    iput-object v2, v3, Le3/v$c;->u:Ljava/lang/Object;

    .line 313
    .line 314
    iput-object v9, v3, Le3/v$c;->v:Ljava/lang/Object;

    .line 315
    .line 316
    iput-object v5, v3, Le3/v$c;->w:Ljava/lang/Object;

    .line 317
    .line 318
    iput-object v0, v3, Le3/v$c;->x:Ljava/lang/Object;

    .line 319
    .line 320
    iput v7, v3, Le3/v$c;->A:I

    .line 321
    .line 322
    invoke-interface {v10, v3}, Lr3/h;->a(LQa/e;)Ljava/lang/Object;

    .line 323
    .line 324
    .line 325
    move-result-object v7
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 326
    if-ne v7, v4, :cond_c

    .line 327
    .line 328
    goto :goto_9

    .line 329
    :cond_c
    move-object v13, v9

    .line 330
    move-object v14, v11

    .line 331
    move-object v9, v2

    .line 332
    move-object v2, v7

    .line 333
    goto/16 :goto_1

    .line 334
    .line 335
    :goto_8
    :try_start_5
    move-object v15, v2

    .line 336
    check-cast v15, Lr3/f;

    .line 337
    .line 338
    invoke-virtual {v5, v13, v15}, Le3/j;->m(Lq3/f;Lr3/f;)V

    .line 339
    .line 340
    .line 341
    invoke-virtual {v13}, Lq3/f;->o()LQa/i;

    .line 342
    .line 343
    .line 344
    move-result-object v0

    .line 345
    new-instance v12, Le3/v$d;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    .line 346
    .line 347
    const/16 v18, 0x0

    .line 348
    .line 349
    move-object/from16 v16, v5

    .line 350
    .line 351
    :try_start_6
    invoke-direct/range {v12 .. v18}, Le3/v$d;-><init>(Lq3/f;Le3/v;Lr3/f;Le3/j;Le3/n;LQa/e;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_6

    .line 352
    .line 353
    .line 354
    :try_start_7
    iput-object v14, v3, Le3/v$c;->t:Ljava/lang/Object;

    .line 355
    .line 356
    iput-object v9, v3, Le3/v$c;->u:Ljava/lang/Object;

    .line 357
    .line 358
    iput-object v13, v3, Le3/v$c;->v:Ljava/lang/Object;

    .line 359
    .line 360
    iput-object v5, v3, Le3/v$c;->w:Ljava/lang/Object;

    .line 361
    .line 362
    iput-object v8, v3, Le3/v$c;->x:Ljava/lang/Object;

    .line 363
    .line 364
    iput v6, v3, Le3/v$c;->A:I

    .line 365
    .line 366
    invoke-static {v0, v12, v3}, Lxc/i;->f(LQa/i;Lkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;

    .line 367
    .line 368
    .line 369
    move-result-object v2
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 370
    if-ne v2, v4, :cond_d

    .line 371
    .line 372
    :goto_9
    return-object v4

    .line 373
    :cond_d
    move-object v4, v5

    .line 374
    move-object v6, v9

    .line 375
    move-object v5, v13

    .line 376
    move-object v3, v14

    .line 377
    :goto_a
    :try_start_8
    check-cast v2, Lq3/j;

    .line 378
    .line 379
    instance-of v0, v2, Lq3/s;

    .line 380
    .line 381
    if-eqz v0, :cond_e

    .line 382
    .line 383
    move-object v0, v2

    .line 384
    check-cast v0, Lq3/s;

    .line 385
    .line 386
    invoke-virtual {v5}, Lq3/f;->y()Lu3/a;

    .line 387
    .line 388
    .line 389
    move-result-object v7

    .line 390
    invoke-direct {v3, v0, v7, v4}, Le3/v;->k(Lq3/s;Lu3/a;Le3/j;)V

    .line 391
    .line 392
    .line 393
    goto :goto_b

    .line 394
    :cond_e
    instance-of v0, v2, Lq3/e;

    .line 395
    .line 396
    if-eqz v0, :cond_f

    .line 397
    .line 398
    move-object v0, v2

    .line 399
    check-cast v0, Lq3/e;

    .line 400
    .line 401
    invoke-virtual {v5}, Lq3/f;->y()Lu3/a;

    .line 402
    .line 403
    .line 404
    move-result-object v7

    .line 405
    invoke-direct {v3, v0, v7, v4}, Le3/v;->j(Lq3/e;Lu3/a;Le3/j;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 406
    .line 407
    .line 408
    :goto_b
    invoke-interface {v6}, Lq3/p;->c()V

    .line 409
    .line 410
    .line 411
    return-object v2

    .line 412
    :cond_f
    :try_start_9
    new-instance v0, LMa/n;

    .line 413
    .line 414
    invoke-direct {v0}, LMa/n;-><init>()V

    .line 415
    .line 416
    .line 417
    throw v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 418
    :catchall_5
    move-exception v0

    .line 419
    :goto_c
    move-object v4, v5

    .line 420
    move-object v6, v9

    .line 421
    move-object v5, v13

    .line 422
    move-object v3, v14

    .line 423
    goto :goto_d

    .line 424
    :catchall_6
    move-exception v0

    .line 425
    move-object/from16 v5, v16

    .line 426
    .line 427
    goto :goto_c

    .line 428
    :cond_10
    :try_start_a
    new-instance v0, Lq3/m;

    .line 429
    .line 430
    invoke-direct {v0}, Lq3/m;-><init>()V

    .line 431
    .line 432
    .line 433
    throw v0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 434
    :goto_d
    :try_start_b
    instance-of v2, v0, Ljava/util/concurrent/CancellationException;

    .line 435
    .line 436
    if-nez v2, :cond_11

    .line 437
    .line 438
    invoke-static {v5, v0}, Lw3/E;->c(Lq3/f;Ljava/lang/Throwable;)Lq3/e;

    .line 439
    .line 440
    .line 441
    move-result-object v0

    .line 442
    invoke-virtual {v5}, Lq3/f;->y()Lu3/a;

    .line 443
    .line 444
    .line 445
    move-result-object v2

    .line 446
    invoke-direct {v3, v0, v2, v4}, Le3/v;->j(Lq3/e;Lu3/a;Le3/j;)V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_7

    .line 447
    .line 448
    .line 449
    invoke-interface {v6}, Lq3/p;->c()V

    .line 450
    .line 451
    .line 452
    return-object v0

    .line 453
    :catchall_7
    move-exception v0

    .line 454
    goto :goto_e

    .line 455
    :cond_11
    :try_start_c
    invoke-direct {v3, v5, v4}, Le3/v;->i(Lq3/f;Le3/j;)V

    .line 456
    .line 457
    .line 458
    throw v0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_7

    .line 459
    :goto_e
    invoke-interface {v6}, Lq3/p;->c()V

    .line 460
    .line 461
    .line 462
    throw v0
.end method

.method private final i(Lq3/f;Le3/j;)V
    .locals 1

    .line 1
    iget-object v0, p0, Le3/v;->a:Le3/v$a;

    .line 2
    .line 3
    invoke-virtual {v0}, Le3/v$a;->f()Lw3/s;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2, p1}, Le3/j;->a(Lq3/f;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, Lq3/f;->p()Lq3/f$d;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    invoke-interface {p2, p1}, Lq3/f$d;->a(Lq3/f;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method private final j(Lq3/e;Lu3/a;Le3/j;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Lq3/e;->b()Lq3/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Le3/v;->a:Le3/v$a;

    .line 6
    .line 7
    invoke-virtual {v1}, Le3/v$a;->f()Lw3/s;

    .line 8
    .line 9
    .line 10
    if-eqz p2, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1}, Lq3/e;->a()Le3/n;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-interface {p2, v1}, Lu3/a;->a(Le3/n;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    invoke-virtual {p3, v0, p1}, Le3/j;->d(Lq3/f;Lq3/e;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Lq3/f;->p()Lq3/f$d;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    if-eqz p2, :cond_1

    .line 27
    .line 28
    invoke-interface {p2, v0, p1}, Lq3/f$d;->d(Lq3/f;Lq3/e;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    return-void
.end method

.method private final k(Lq3/s;Lu3/a;Le3/j;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Lq3/s;->b()Lq3/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Lq3/s;->a()Lf3/j;

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Le3/v;->a:Le3/v$a;

    .line 9
    .line 10
    invoke-virtual {v1}, Le3/v$a;->f()Lw3/s;

    .line 11
    .line 12
    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    invoke-virtual {p1}, Lq3/s;->c()Le3/n;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-interface {p2, v1}, Lu3/a;->b(Le3/n;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    invoke-virtual {p3, v0, p1}, Le3/j;->c(Lq3/f;Lq3/s;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Lq3/f;->p()Lq3/f$d;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    if-eqz p2, :cond_1

    .line 30
    .line 31
    invoke-interface {p2, v0, p1}, Lq3/f$d;->c(Lq3/f;Lq3/s;)V

    .line 32
    .line 33
    .line 34
    :cond_1
    return-void
.end method


# virtual methods
.method public a()Lg3/a;
    .locals 1

    .line 1
    iget-object v0, p0, Le3/v;->a:Le3/v$a;

    .line 2
    .line 3
    invoke-virtual {v0}, Le3/v$a;->d()Lkotlin/Lazy;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lg3/a;

    .line 12
    .line 13
    return-object v0
.end method

.method public b()Lq3/f$b;
    .locals 1

    .line 1
    iget-object v0, p0, Le3/v;->a:Le3/v$a;

    .line 2
    .line 3
    invoke-virtual {v0}, Le3/v$a;->c()Lq3/f$b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public c()Le3/h;
    .locals 1

    .line 1
    iget-object v0, p0, Le3/v;->e:Le3/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public d()Ll3/d;
    .locals 1

    .line 1
    iget-object v0, p0, Le3/v;->a:Le3/v$a;

    .line 2
    .line 3
    invoke-virtual {v0}, Le3/v$a;->g()Lkotlin/Lazy;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ll3/d;

    .line 12
    .line 13
    return-object v0
.end method

.method public e(Lq3/f;)Lq3/d;
    .locals 6

    .line 1
    iget-object v0, p0, Le3/v;->b:Lxc/N;

    .line 2
    .line 3
    new-instance v3, Le3/v$b;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-direct {v3, p0, p1, v1}, Le3/v$b;-><init>(Le3/v;Lq3/f;LQa/e;)V

    .line 7
    .line 8
    .line 9
    const/4 v4, 0x3

    .line 10
    const/4 v5, 0x0

    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-static/range {v0 .. v5}, Lxc/i;->b(Lxc/N;LQa/i;Lxc/P;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lxc/V;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {p1, v0}, Le3/z;->c(Lq3/f;Lxc/V;)Lq3/d;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final h()Le3/v$a;
    .locals 1

    .line 1
    iget-object v0, p0, Le3/v;->a:Le3/v$a;

    .line 2
    .line 3
    return-object v0
.end method
