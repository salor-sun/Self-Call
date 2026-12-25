.class final LE/P$a;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lab/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/P;->a(LE/N;Landroidx/compose/ui/e;Lab/o;LG/m;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:Ljava/util/List;

.field final synthetic s:LE/A;


# direct methods
.method constructor <init>(LE/N;LE/N;Ljava/util/List;LE/A;)V
    .locals 0

    .line 1
    iput-object p3, p0, LE/P$a;->r:Ljava/util/List;

    .line 2
    .line 3
    iput-object p4, p0, LE/P$a;->s:LE/A;

    .line 4
    .line 5
    const/4 p1, 0x3

    .line 6
    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a(Lkotlin/jvm/functions/Function2;LG/m;I)V
    .locals 30

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v5, p2

    .line 6
    .line 7
    const-string v2, "children"

    .line 8
    .line 9
    invoke-static {v1, v2}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    and-int/lit8 v2, p3, 0xe

    .line 13
    .line 14
    if-nez v2, :cond_1

    .line 15
    .line 16
    invoke-interface {v5, v1}, LG/m;->W(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    const/4 v2, 0x4

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v2, 0x2

    .line 25
    :goto_0
    or-int v2, p3, v2

    .line 26
    .line 27
    move v8, v2

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move/from16 v8, p3

    .line 30
    .line 31
    :goto_1
    and-int/lit8 v2, v8, 0x5b

    .line 32
    .line 33
    xor-int/lit8 v2, v2, 0x12

    .line 34
    .line 35
    if-nez v2, :cond_3

    .line 36
    .line 37
    invoke-interface {v5}, LG/m;->k()Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-nez v2, :cond_2

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_2
    invoke-interface {v5}, LG/m;->M()V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_3
    :goto_2
    const/4 v9, 0x0

    .line 49
    invoke-static {v9, v9}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    const/16 v2, 0x4b

    .line 54
    .line 55
    if-eqz v3, :cond_4

    .line 56
    .line 57
    const/16 v4, 0x96

    .line 58
    .line 59
    move v10, v4

    .line 60
    goto :goto_3

    .line 61
    :cond_4
    move v10, v2

    .line 62
    :goto_3
    const/4 v11, 0x1

    .line 63
    const/4 v12, 0x0

    .line 64
    if-eqz v3, :cond_5

    .line 65
    .line 66
    iget-object v4, v0, LE/P$a;->r:Ljava/util/List;

    .line 67
    .line 68
    invoke-static {v4}, LNa/u;->g0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 73
    .line 74
    .line 75
    move-result v4

    .line 76
    if-eq v4, v11, :cond_5

    .line 77
    .line 78
    move v13, v2

    .line 79
    goto :goto_4

    .line 80
    :cond_5
    move v13, v12

    .line 81
    :goto_4
    invoke-static {}, Ls/y;->d()Ls/w;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    invoke-static {v10, v13, v2}, Ls/j;->c(IILs/w;)Ls/U;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    new-instance v4, LE/P$a$b;

    .line 90
    .line 91
    iget-object v6, v0, LE/P$a;->s:LE/A;

    .line 92
    .line 93
    invoke-direct {v4, v9, v6}, LE/P$a$b;-><init>(LE/N;LE/A;)V

    .line 94
    .line 95
    .line 96
    const/4 v6, 0x0

    .line 97
    const/4 v7, 0x0

    .line 98
    invoke-static/range {v2 .. v7}, LE/P;->d(Ls/i;ZLab/a;LG/m;II)LG/c2;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    invoke-static {}, Ls/y;->c()Ls/w;

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    invoke-static {v10, v13, v4}, Ls/j;->c(IILs/w;)Ls/U;

    .line 107
    .line 108
    .line 109
    move-result-object v4

    .line 110
    invoke-static {v4, v3, v5, v12}, LE/P;->e(Ls/i;ZLG/m;I)LG/c2;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    sget-object v13, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 115
    .line 116
    invoke-interface {v3}, LG/c2;->getValue()Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v4

    .line 120
    check-cast v4, Ljava/lang/Number;

    .line 121
    .line 122
    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    .line 123
    .line 124
    .line 125
    move-result v14

    .line 126
    invoke-interface {v3}, LG/c2;->getValue()Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v3

    .line 130
    check-cast v3, Ljava/lang/Number;

    .line 131
    .line 132
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 133
    .line 134
    .line 135
    move-result v15

    .line 136
    invoke-interface {v2}, LG/c2;->getValue()Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    check-cast v2, Ljava/lang/Number;

    .line 141
    .line 142
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 143
    .line 144
    .line 145
    move-result v16

    .line 146
    const/16 v28, 0x1ff8

    .line 147
    .line 148
    const/16 v29, 0x0

    .line 149
    .line 150
    const/16 v17, 0x0

    .line 151
    .line 152
    const/16 v18, 0x0

    .line 153
    .line 154
    const/16 v19, 0x0

    .line 155
    .line 156
    const/16 v20, 0x0

    .line 157
    .line 158
    const/16 v21, 0x0

    .line 159
    .line 160
    const/16 v22, 0x0

    .line 161
    .line 162
    const/16 v23, 0x0

    .line 163
    .line 164
    const-wide/16 v24, 0x0

    .line 165
    .line 166
    const/16 v26, 0x0

    .line 167
    .line 168
    const/16 v27, 0x0

    .line 169
    .line 170
    invoke-static/range {v13 .. v29}, Landroidx/compose/ui/graphics/e;->e(Landroidx/compose/ui/e;FFFFFFFFFFJLa0/x0;ZILjava/lang/Object;)Landroidx/compose/ui/e;

    .line 171
    .line 172
    .line 173
    move-result-object v2

    .line 174
    new-instance v3, LE/P$a$a;

    .line 175
    .line 176
    invoke-direct {v3, v9}, LE/P$a$a;-><init>(LE/N;)V

    .line 177
    .line 178
    .line 179
    invoke-static {v2, v12, v3, v11, v9}, Lv0/r;->c(Landroidx/compose/ui/e;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/e;

    .line 180
    .line 181
    .line 182
    move-result-object v2

    .line 183
    const v3, -0x76a43a57

    .line 184
    .line 185
    .line 186
    invoke-interface {v5, v3}, LG/m;->B(I)V

    .line 187
    .line 188
    .line 189
    sget-object v3, LT/d;->a:LT/d$a;

    .line 190
    .line 191
    invoke-virtual {v3}, LT/d$a;->n()LT/d;

    .line 192
    .line 193
    .line 194
    move-result-object v3

    .line 195
    invoke-static {v3, v12, v5, v12}, Ly/f;->k(LT/d;ZLG/m;I)Lm0/s;

    .line 196
    .line 197
    .line 198
    move-result-object v3

    .line 199
    const v4, 0x520574f7

    .line 200
    .line 201
    .line 202
    invoke-interface {v5, v4}, LG/m;->B(I)V

    .line 203
    .line 204
    .line 205
    invoke-static {}, Landroidx/compose/ui/platform/q0;->d()LG/W0;

    .line 206
    .line 207
    .line 208
    move-result-object v4

    .line 209
    invoke-interface {v5, v4}, LG/m;->R(LG/D;)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v4

    .line 213
    check-cast v4, LK0/d;

    .line 214
    .line 215
    invoke-static {}, Landroidx/compose/ui/platform/q0;->h()LG/W0;

    .line 216
    .line 217
    .line 218
    move-result-object v6

    .line 219
    invoke-interface {v5, v6}, LG/m;->R(LG/D;)Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v6

    .line 223
    check-cast v6, LK0/t;

    .line 224
    .line 225
    sget-object v7, Lo0/g;->k:Lo0/g$a;

    .line 226
    .line 227
    invoke-virtual {v7}, Lo0/g$a;->a()Lab/a;

    .line 228
    .line 229
    .line 230
    move-result-object v9

    .line 231
    invoke-static {v2}, Lm0/n;->a(Landroidx/compose/ui/e;)Lab/o;

    .line 232
    .line 233
    .line 234
    move-result-object v2

    .line 235
    invoke-interface {v5}, LG/m;->l()LG/d;

    .line 236
    .line 237
    .line 238
    move-result-object v10

    .line 239
    if-nez v10, :cond_6

    .line 240
    .line 241
    invoke-static {}, LG/h;->d()V

    .line 242
    .line 243
    .line 244
    :cond_6
    invoke-interface {v5}, LG/m;->J()V

    .line 245
    .line 246
    .line 247
    invoke-interface {v5}, LG/m;->g()Z

    .line 248
    .line 249
    .line 250
    move-result v10

    .line 251
    if-eqz v10, :cond_7

    .line 252
    .line 253
    invoke-interface {v5, v9}, LG/m;->b(Lab/a;)V

    .line 254
    .line 255
    .line 256
    goto :goto_5

    .line 257
    :cond_7
    invoke-interface {v5}, LG/m;->t()V

    .line 258
    .line 259
    .line 260
    :goto_5
    invoke-interface {v5}, LG/m;->K()V

    .line 261
    .line 262
    .line 263
    invoke-static {v5}, LG/g2;->a(LG/m;)LG/m;

    .line 264
    .line 265
    .line 266
    move-result-object v9

    .line 267
    invoke-virtual {v7}, Lo0/g$a;->e()Lkotlin/jvm/functions/Function2;

    .line 268
    .line 269
    .line 270
    move-result-object v10

    .line 271
    invoke-static {v9, v3, v10}, LG/g2;->b(LG/m;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 272
    .line 273
    .line 274
    invoke-virtual {v7}, Lo0/g$a;->c()Lkotlin/jvm/functions/Function2;

    .line 275
    .line 276
    .line 277
    move-result-object v3

    .line 278
    invoke-static {v9, v4, v3}, LG/g2;->b(LG/m;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 279
    .line 280
    .line 281
    invoke-virtual {v7}, Lo0/g$a;->d()Lkotlin/jvm/functions/Function2;

    .line 282
    .line 283
    .line 284
    move-result-object v3

    .line 285
    invoke-static {v9, v6, v3}, LG/g2;->b(LG/m;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 286
    .line 287
    .line 288
    invoke-interface {v5}, LG/m;->d()V

    .line 289
    .line 290
    .line 291
    invoke-static {v5}, LG/y1;->b(LG/m;)LG/m;

    .line 292
    .line 293
    .line 294
    move-result-object v3

    .line 295
    invoke-static {v3}, LG/y1;->a(LG/m;)LG/y1;

    .line 296
    .line 297
    .line 298
    move-result-object v3

    .line 299
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 300
    .line 301
    .line 302
    move-result-object v4

    .line 303
    invoke-interface {v2, v3, v5, v4}, Lab/o;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 304
    .line 305
    .line 306
    const v2, 0x7ab4aae9

    .line 307
    .line 308
    .line 309
    invoke-interface {v5, v2}, LG/m;->B(I)V

    .line 310
    .line 311
    .line 312
    const v2, -0x4ab8dd79

    .line 313
    .line 314
    .line 315
    invoke-interface {v5, v2}, LG/m;->B(I)V

    .line 316
    .line 317
    .line 318
    sget-object v2, Ly/k;->a:Ly/k;

    .line 319
    .line 320
    const v2, 0x6f174eac

    .line 321
    .line 322
    .line 323
    invoke-interface {v5, v2}, LG/m;->B(I)V

    .line 324
    .line 325
    .line 326
    and-int/lit8 v2, v8, 0xe

    .line 327
    .line 328
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 329
    .line 330
    .line 331
    move-result-object v2

    .line 332
    invoke-interface {v1, v5, v2}, Lkotlin/jvm/functions/Function2;->w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 333
    .line 334
    .line 335
    invoke-interface {v5}, LG/m;->V()V

    .line 336
    .line 337
    .line 338
    invoke-interface {v5}, LG/m;->V()V

    .line 339
    .line 340
    .line 341
    invoke-interface {v5}, LG/m;->V()V

    .line 342
    .line 343
    .line 344
    invoke-interface {v5}, LG/m;->w()V

    .line 345
    .line 346
    .line 347
    invoke-interface {v5}, LG/m;->V()V

    .line 348
    .line 349
    .line 350
    invoke-interface {v5}, LG/m;->V()V

    .line 351
    .line 352
    .line 353
    return-void
.end method

.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlin/jvm/functions/Function2;

    .line 2
    .line 3
    check-cast p2, LG/m;

    .line 4
    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p3

    .line 11
    invoke-virtual {p0, p1, p2, p3}, LE/P$a;->a(Lkotlin/jvm/functions/Function2;LG/m;I)V

    .line 12
    .line 13
    .line 14
    sget-object p1, LMa/D;->a:LMa/D;

    .line 15
    .line 16
    return-object p1
.end method
