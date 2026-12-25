.class public final LM8/W0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LM8/Y0;
.implements LM8/V0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM8/W0$a;
    }
.end annotation


# static fields
.field public static final q:LM8/W0$a;

.field public static final r:I


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:Ljava/lang/String;

.field private final c:Ljava/lang/String;

.field private final d:Ljava/util/List;

.field private final e:Ljava/lang/String;

.field private final f:Ljava/lang/String;

.field private final g:Ljava/lang/String;

.field private final h:Ljava/lang/String;

.field private final i:Ljava/util/List;

.field private final j:LM8/F;

.field private final k:Ljava/lang/Double;

.field private final l:LM8/c1;

.field private final m:Ljava/util/List;

.field private final n:Ljava/util/List;

.field private final o:Ljava/lang/String;

.field private final p:LM8/g1;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LM8/W0$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LM8/W0$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LM8/W0;->q:LM8/W0$a;

    .line 8
    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    sput v0, LM8/W0;->r:I

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;LM8/F;Ljava/lang/Double;LM8/c1;Ljava/util/List;Ljava/util/List;Ljava/lang/String;LM8/g1;)V
    .locals 3

    move-object/from16 v0, p15

    move-object/from16 v1, p16

    const-string v2, "currency"

    invoke-static {p1, v2}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "description"

    invoke-static {p3, v2}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "displayPrice"

    invoke-static {p6, v2}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "id"

    invoke-static {p7, v2}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "nameAndroid"

    invoke-static {p8, v2}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "platform"

    invoke-static {p10, v2}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "title"

    invoke-static {v0, v2}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "type"

    invoke-static {v1, v2}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LM8/W0;->a:Ljava/lang/String;

    .line 3
    iput-object p2, p0, LM8/W0;->b:Ljava/lang/String;

    .line 4
    iput-object p3, p0, LM8/W0;->c:Ljava/lang/String;

    .line 5
    iput-object p4, p0, LM8/W0;->d:Ljava/util/List;

    .line 6
    iput-object p5, p0, LM8/W0;->e:Ljava/lang/String;

    .line 7
    iput-object p6, p0, LM8/W0;->f:Ljava/lang/String;

    .line 8
    iput-object p7, p0, LM8/W0;->g:Ljava/lang/String;

    .line 9
    iput-object p8, p0, LM8/W0;->h:Ljava/lang/String;

    .line 10
    iput-object p9, p0, LM8/W0;->i:Ljava/util/List;

    .line 11
    iput-object p10, p0, LM8/W0;->j:LM8/F;

    move-object p1, p11

    .line 12
    iput-object p1, p0, LM8/W0;->k:Ljava/lang/Double;

    move-object p1, p12

    .line 13
    iput-object p1, p0, LM8/W0;->l:LM8/c1;

    move-object/from16 p1, p13

    .line 14
    iput-object p1, p0, LM8/W0;->m:Ljava/util/List;

    move-object/from16 p1, p14

    .line 15
    iput-object p1, p0, LM8/W0;->n:Ljava/util/List;

    .line 16
    iput-object v0, p0, LM8/W0;->o:Ljava/lang/String;

    .line 17
    iput-object v1, p0, LM8/W0;->p:LM8/g1;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;LM8/F;Ljava/lang/Double;LM8/c1;Ljava/util/List;Ljava/util/List;Ljava/lang/String;LM8/g1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 20

    move/from16 v0, p17

    and-int/lit8 v1, v0, 0x2

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    move-object v5, v2

    goto :goto_0

    :cond_0
    move-object/from16 v5, p2

    :goto_0
    and-int/lit8 v1, v0, 0x8

    if-eqz v1, :cond_1

    move-object v7, v2

    goto :goto_1

    :cond_1
    move-object/from16 v7, p4

    :goto_1
    and-int/lit8 v1, v0, 0x10

    if-eqz v1, :cond_2

    move-object v8, v2

    goto :goto_2

    :cond_2
    move-object/from16 v8, p5

    :goto_2
    and-int/lit16 v1, v0, 0x100

    if-eqz v1, :cond_3

    move-object v12, v2

    goto :goto_3

    :cond_3
    move-object/from16 v12, p9

    :goto_3
    and-int/lit16 v1, v0, 0x200

    if-eqz v1, :cond_4

    .line 18
    sget-object v1, LM8/F;->t:LM8/F;

    move-object v13, v1

    goto :goto_4

    :cond_4
    move-object/from16 v13, p10

    :goto_4
    and-int/lit16 v1, v0, 0x400

    if-eqz v1, :cond_5

    move-object v14, v2

    goto :goto_5

    :cond_5
    move-object/from16 v14, p11

    :goto_5
    and-int/lit16 v1, v0, 0x800

    if-eqz v1, :cond_6

    move-object v15, v2

    goto :goto_6

    :cond_6
    move-object/from16 v15, p12

    :goto_6
    and-int/lit16 v1, v0, 0x1000

    if-eqz v1, :cond_7

    move-object/from16 v16, v2

    goto :goto_7

    :cond_7
    move-object/from16 v16, p13

    :goto_7
    and-int/lit16 v1, v0, 0x2000

    if-eqz v1, :cond_8

    move-object/from16 v17, v2

    goto :goto_8

    :cond_8
    move-object/from16 v17, p14

    :goto_8
    const v1, 0x8000

    and-int/2addr v0, v1

    if-eqz v0, :cond_9

    .line 19
    sget-object v0, LM8/g1;->s:LM8/g1;

    move-object/from16 v19, v0

    :goto_9
    move-object/from16 v3, p0

    move-object/from16 v4, p1

    move-object/from16 v6, p3

    move-object/from16 v9, p6

    move-object/from16 v10, p7

    move-object/from16 v11, p8

    move-object/from16 v18, p15

    goto :goto_a

    :cond_9
    move-object/from16 v19, p16

    goto :goto_9

    .line 20
    :goto_a
    invoke-direct/range {v3 .. v19}, LM8/W0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;LM8/F;Ljava/lang/Double;LM8/c1;Ljava/util/List;Ljava/util/List;Ljava/lang/String;LM8/g1;)V

    return-void
.end method


# virtual methods
.method public a()Ljava/util/Map;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v1, "__typename"

    .line 4
    .line 5
    const-string v2, "ProductAndroid"

    .line 6
    .line 7
    invoke-static {v1, v2}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    const-string v1, "currency"

    .line 12
    .line 13
    invoke-virtual {v0}, LM8/W0;->b()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-static {v1, v2}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    const-string v1, "debugDescription"

    .line 22
    .line 23
    invoke-virtual {v0}, LM8/W0;->c()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-static {v1, v2}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    const-string v1, "description"

    .line 32
    .line 33
    invoke-virtual {v0}, LM8/W0;->d()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-static {v1, v2}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 38
    .line 39
    .line 40
    move-result-object v6

    .line 41
    iget-object v1, v0, LM8/W0;->d:Ljava/util/List;

    .line 42
    .line 43
    const/16 v2, 0xa

    .line 44
    .line 45
    if-eqz v1, :cond_0

    .line 46
    .line 47
    new-instance v8, Ljava/util/ArrayList;

    .line 48
    .line 49
    invoke-static {v1, v2}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 50
    .line 51
    .line 52
    move-result v9

    .line 53
    invoke-direct {v8, v9}, Ljava/util/ArrayList;-><init>(I)V

    .line 54
    .line 55
    .line 56
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 61
    .line 62
    .line 63
    move-result v9

    .line 64
    if-eqz v9, :cond_1

    .line 65
    .line 66
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v9

    .line 70
    check-cast v9, LM8/v;

    .line 71
    .line 72
    invoke-virtual {v9}, LM8/v;->a()Ljava/util/Map;

    .line 73
    .line 74
    .line 75
    move-result-object v9

    .line 76
    invoke-interface {v8, v9}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_0
    const/4 v8, 0x0

    .line 81
    :cond_1
    const-string v1, "discountOffers"

    .line 82
    .line 83
    invoke-static {v1, v8}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    const-string v8, "displayName"

    .line 88
    .line 89
    invoke-virtual {v0}, LM8/W0;->e()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v9

    .line 93
    invoke-static {v8, v9}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 94
    .line 95
    .line 96
    move-result-object v8

    .line 97
    const-string v9, "displayPrice"

    .line 98
    .line 99
    invoke-virtual {v0}, LM8/W0;->f()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v10

    .line 103
    invoke-static {v9, v10}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 104
    .line 105
    .line 106
    move-result-object v9

    .line 107
    const-string v10, "id"

    .line 108
    .line 109
    invoke-virtual {v0}, LM8/W0;->getId()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v11

    .line 113
    invoke-static {v10, v11}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 114
    .line 115
    .line 116
    move-result-object v10

    .line 117
    const-string v11, "nameAndroid"

    .line 118
    .line 119
    iget-object v12, v0, LM8/W0;->h:Ljava/lang/String;

    .line 120
    .line 121
    invoke-static {v11, v12}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 122
    .line 123
    .line 124
    move-result-object v11

    .line 125
    iget-object v12, v0, LM8/W0;->i:Ljava/util/List;

    .line 126
    .line 127
    if-eqz v12, :cond_2

    .line 128
    .line 129
    new-instance v13, Ljava/util/ArrayList;

    .line 130
    .line 131
    invoke-static {v12, v2}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 132
    .line 133
    .line 134
    move-result v14

    .line 135
    invoke-direct {v13, v14}, Ljava/util/ArrayList;-><init>(I)V

    .line 136
    .line 137
    .line 138
    invoke-interface {v12}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 139
    .line 140
    .line 141
    move-result-object v12

    .line 142
    :goto_1
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    .line 143
    .line 144
    .line 145
    move-result v14

    .line 146
    if-eqz v14, :cond_3

    .line 147
    .line 148
    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v14

    .line 152
    check-cast v14, LM8/X0;

    .line 153
    .line 154
    invoke-virtual {v14}, LM8/X0;->a()Ljava/util/Map;

    .line 155
    .line 156
    .line 157
    move-result-object v14

    .line 158
    invoke-interface {v13, v14}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    goto :goto_1

    .line 162
    :cond_2
    const/4 v13, 0x0

    .line 163
    :cond_3
    const-string v12, "oneTimePurchaseOfferDetailsAndroid"

    .line 164
    .line 165
    invoke-static {v12, v13}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 166
    .line 167
    .line 168
    move-result-object v12

    .line 169
    invoke-virtual {v0}, LM8/W0;->g()LM8/F;

    .line 170
    .line 171
    .line 172
    move-result-object v13

    .line 173
    invoke-virtual {v13}, LM8/F;->f()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v13

    .line 177
    const-string v14, "platform"

    .line 178
    .line 179
    invoke-static {v14, v13}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 180
    .line 181
    .line 182
    move-result-object v13

    .line 183
    const-string v14, "price"

    .line 184
    .line 185
    invoke-virtual {v0}, LM8/W0;->h()Ljava/lang/Double;

    .line 186
    .line 187
    .line 188
    move-result-object v15

    .line 189
    invoke-static {v14, v15}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 190
    .line 191
    .line 192
    move-result-object v14

    .line 193
    iget-object v15, v0, LM8/W0;->l:LM8/c1;

    .line 194
    .line 195
    if-eqz v15, :cond_4

    .line 196
    .line 197
    invoke-virtual {v15}, LM8/c1;->f()Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v15

    .line 201
    goto :goto_2

    .line 202
    :cond_4
    const/4 v15, 0x0

    .line 203
    :goto_2
    const-string v7, "productStatusAndroid"

    .line 204
    .line 205
    invoke-static {v7, v15}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 206
    .line 207
    .line 208
    move-result-object v15

    .line 209
    iget-object v7, v0, LM8/W0;->m:Ljava/util/List;

    .line 210
    .line 211
    move-object/from16 v17, v1

    .line 212
    .line 213
    if-eqz v7, :cond_5

    .line 214
    .line 215
    new-instance v1, Ljava/util/ArrayList;

    .line 216
    .line 217
    move-object/from16 v18, v3

    .line 218
    .line 219
    invoke-static {v7, v2}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 220
    .line 221
    .line 222
    move-result v3

    .line 223
    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 224
    .line 225
    .line 226
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 227
    .line 228
    .line 229
    move-result-object v3

    .line 230
    :goto_3
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 231
    .line 232
    .line 233
    move-result v7

    .line 234
    if-eqz v7, :cond_6

    .line 235
    .line 236
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    move-result-object v7

    .line 240
    check-cast v7, LM8/f1;

    .line 241
    .line 242
    invoke-virtual {v7}, LM8/f1;->a()Ljava/util/Map;

    .line 243
    .line 244
    .line 245
    move-result-object v7

    .line 246
    invoke-interface {v1, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 247
    .line 248
    .line 249
    goto :goto_3

    .line 250
    :cond_5
    move-object/from16 v18, v3

    .line 251
    .line 252
    const/4 v1, 0x0

    .line 253
    :cond_6
    const-string v3, "subscriptionOfferDetailsAndroid"

    .line 254
    .line 255
    invoke-static {v3, v1}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 256
    .line 257
    .line 258
    move-result-object v1

    .line 259
    iget-object v3, v0, LM8/W0;->n:Ljava/util/List;

    .line 260
    .line 261
    if-eqz v3, :cond_7

    .line 262
    .line 263
    new-instance v7, Ljava/util/ArrayList;

    .line 264
    .line 265
    invoke-static {v3, v2}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 266
    .line 267
    .line 268
    move-result v2

    .line 269
    invoke-direct {v7, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 270
    .line 271
    .line 272
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 273
    .line 274
    .line 275
    move-result-object v2

    .line 276
    :goto_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 277
    .line 278
    .line 279
    move-result v3

    .line 280
    if-eqz v3, :cond_8

    .line 281
    .line 282
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 283
    .line 284
    .line 285
    move-result-object v3

    .line 286
    check-cast v3, LM8/I1;

    .line 287
    .line 288
    invoke-virtual {v3}, LM8/I1;->a()Ljava/util/Map;

    .line 289
    .line 290
    .line 291
    move-result-object v3

    .line 292
    invoke-interface {v7, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 293
    .line 294
    .line 295
    goto :goto_4

    .line 296
    :cond_7
    const/4 v7, 0x0

    .line 297
    :cond_8
    const-string v2, "subscriptionOffers"

    .line 298
    .line 299
    invoke-static {v2, v7}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 300
    .line 301
    .line 302
    move-result-object v2

    .line 303
    const-string v3, "title"

    .line 304
    .line 305
    invoke-virtual {v0}, LM8/W0;->i()Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object v7

    .line 309
    invoke-static {v3, v7}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 310
    .line 311
    .line 312
    move-result-object v3

    .line 313
    invoke-virtual {v0}, LM8/W0;->j()LM8/g1;

    .line 314
    .line 315
    .line 316
    move-result-object v7

    .line 317
    invoke-virtual {v7}, LM8/g1;->f()Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    move-result-object v7

    .line 321
    const-string v0, "type"

    .line 322
    .line 323
    invoke-static {v0, v7}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 324
    .line 325
    .line 326
    move-result-object v19

    .line 327
    move-object/from16 v7, v18

    .line 328
    .line 329
    move-object/from16 v18, v3

    .line 330
    .line 331
    move-object v3, v7

    .line 332
    move-object/from16 v16, v1

    .line 333
    .line 334
    move-object/from16 v7, v17

    .line 335
    .line 336
    move-object/from16 v17, v2

    .line 337
    .line 338
    filled-new-array/range {v3 .. v19}, [Lkotlin/Pair;

    .line 339
    .line 340
    .line 341
    move-result-object v0

    .line 342
    invoke-static {v0}, LNa/O;->l([Lkotlin/Pair;)Ljava/util/Map;

    .line 343
    .line 344
    .line 345
    move-result-object v0

    .line 346
    return-object v0
.end method

.method public b()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LM8/W0;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public c()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LM8/W0;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public d()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LM8/W0;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public e()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LM8/W0;->e:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, LM8/W0;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, LM8/W0;

    .line 12
    .line 13
    iget-object v1, p0, LM8/W0;->a:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v3, p1, LM8/W0;->a:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {v1, v3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    iget-object v1, p0, LM8/W0;->b:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v3, p1, LM8/W0;->b:Ljava/lang/String;

    .line 27
    .line 28
    invoke-static {v1, v3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_3

    .line 33
    .line 34
    return v2

    .line 35
    :cond_3
    iget-object v1, p0, LM8/W0;->c:Ljava/lang/String;

    .line 36
    .line 37
    iget-object v3, p1, LM8/W0;->c:Ljava/lang/String;

    .line 38
    .line 39
    invoke-static {v1, v3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_4

    .line 44
    .line 45
    return v2

    .line 46
    :cond_4
    iget-object v1, p0, LM8/W0;->d:Ljava/util/List;

    .line 47
    .line 48
    iget-object v3, p1, LM8/W0;->d:Ljava/util/List;

    .line 49
    .line 50
    invoke-static {v1, v3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-nez v1, :cond_5

    .line 55
    .line 56
    return v2

    .line 57
    :cond_5
    iget-object v1, p0, LM8/W0;->e:Ljava/lang/String;

    .line 58
    .line 59
    iget-object v3, p1, LM8/W0;->e:Ljava/lang/String;

    .line 60
    .line 61
    invoke-static {v1, v3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-nez v1, :cond_6

    .line 66
    .line 67
    return v2

    .line 68
    :cond_6
    iget-object v1, p0, LM8/W0;->f:Ljava/lang/String;

    .line 69
    .line 70
    iget-object v3, p1, LM8/W0;->f:Ljava/lang/String;

    .line 71
    .line 72
    invoke-static {v1, v3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    if-nez v1, :cond_7

    .line 77
    .line 78
    return v2

    .line 79
    :cond_7
    iget-object v1, p0, LM8/W0;->g:Ljava/lang/String;

    .line 80
    .line 81
    iget-object v3, p1, LM8/W0;->g:Ljava/lang/String;

    .line 82
    .line 83
    invoke-static {v1, v3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    if-nez v1, :cond_8

    .line 88
    .line 89
    return v2

    .line 90
    :cond_8
    iget-object v1, p0, LM8/W0;->h:Ljava/lang/String;

    .line 91
    .line 92
    iget-object v3, p1, LM8/W0;->h:Ljava/lang/String;

    .line 93
    .line 94
    invoke-static {v1, v3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    if-nez v1, :cond_9

    .line 99
    .line 100
    return v2

    .line 101
    :cond_9
    iget-object v1, p0, LM8/W0;->i:Ljava/util/List;

    .line 102
    .line 103
    iget-object v3, p1, LM8/W0;->i:Ljava/util/List;

    .line 104
    .line 105
    invoke-static {v1, v3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v1

    .line 109
    if-nez v1, :cond_a

    .line 110
    .line 111
    return v2

    .line 112
    :cond_a
    iget-object v1, p0, LM8/W0;->j:LM8/F;

    .line 113
    .line 114
    iget-object v3, p1, LM8/W0;->j:LM8/F;

    .line 115
    .line 116
    if-eq v1, v3, :cond_b

    .line 117
    .line 118
    return v2

    .line 119
    :cond_b
    iget-object v1, p0, LM8/W0;->k:Ljava/lang/Double;

    .line 120
    .line 121
    iget-object v3, p1, LM8/W0;->k:Ljava/lang/Double;

    .line 122
    .line 123
    invoke-static {v1, v3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v1

    .line 127
    if-nez v1, :cond_c

    .line 128
    .line 129
    return v2

    .line 130
    :cond_c
    iget-object v1, p0, LM8/W0;->l:LM8/c1;

    .line 131
    .line 132
    iget-object v3, p1, LM8/W0;->l:LM8/c1;

    .line 133
    .line 134
    if-eq v1, v3, :cond_d

    .line 135
    .line 136
    return v2

    .line 137
    :cond_d
    iget-object v1, p0, LM8/W0;->m:Ljava/util/List;

    .line 138
    .line 139
    iget-object v3, p1, LM8/W0;->m:Ljava/util/List;

    .line 140
    .line 141
    invoke-static {v1, v3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v1

    .line 145
    if-nez v1, :cond_e

    .line 146
    .line 147
    return v2

    .line 148
    :cond_e
    iget-object v1, p0, LM8/W0;->n:Ljava/util/List;

    .line 149
    .line 150
    iget-object v3, p1, LM8/W0;->n:Ljava/util/List;

    .line 151
    .line 152
    invoke-static {v1, v3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    move-result v1

    .line 156
    if-nez v1, :cond_f

    .line 157
    .line 158
    return v2

    .line 159
    :cond_f
    iget-object v1, p0, LM8/W0;->o:Ljava/lang/String;

    .line 160
    .line 161
    iget-object v3, p1, LM8/W0;->o:Ljava/lang/String;

    .line 162
    .line 163
    invoke-static {v1, v3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    move-result v1

    .line 167
    if-nez v1, :cond_10

    .line 168
    .line 169
    return v2

    .line 170
    :cond_10
    iget-object v1, p0, LM8/W0;->p:LM8/g1;

    .line 171
    .line 172
    iget-object p1, p1, LM8/W0;->p:LM8/g1;

    .line 173
    .line 174
    if-eq v1, p1, :cond_11

    .line 175
    .line 176
    return v2

    .line 177
    :cond_11
    return v0
.end method

.method public f()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LM8/W0;->f:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public g()LM8/F;
    .locals 1

    .line 1
    iget-object v0, p0, LM8/W0;->j:LM8/F;

    .line 2
    .line 3
    return-object v0
.end method

.method public getId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LM8/W0;->g:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public h()Ljava/lang/Double;
    .locals 1

    .line 1
    iget-object v0, p0, LM8/W0;->k:Ljava/lang/Double;

    .line 2
    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 3

    .line 1
    iget-object v0, p0, LM8/W0;->a:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    iget-object v1, p0, LM8/W0;->b:Ljava/lang/String;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    move v1, v2

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    :goto_0
    add-int/2addr v0, v1

    .line 21
    mul-int/lit8 v0, v0, 0x1f

    .line 22
    .line 23
    iget-object v1, p0, LM8/W0;->c:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    add-int/2addr v0, v1

    .line 30
    mul-int/lit8 v0, v0, 0x1f

    .line 31
    .line 32
    iget-object v1, p0, LM8/W0;->d:Ljava/util/List;

    .line 33
    .line 34
    if-nez v1, :cond_1

    .line 35
    .line 36
    move v1, v2

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    :goto_1
    add-int/2addr v0, v1

    .line 43
    mul-int/lit8 v0, v0, 0x1f

    .line 44
    .line 45
    iget-object v1, p0, LM8/W0;->e:Ljava/lang/String;

    .line 46
    .line 47
    if-nez v1, :cond_2

    .line 48
    .line 49
    move v1, v2

    .line 50
    goto :goto_2

    .line 51
    :cond_2
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    :goto_2
    add-int/2addr v0, v1

    .line 56
    mul-int/lit8 v0, v0, 0x1f

    .line 57
    .line 58
    iget-object v1, p0, LM8/W0;->f:Ljava/lang/String;

    .line 59
    .line 60
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    add-int/2addr v0, v1

    .line 65
    mul-int/lit8 v0, v0, 0x1f

    .line 66
    .line 67
    iget-object v1, p0, LM8/W0;->g:Ljava/lang/String;

    .line 68
    .line 69
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    add-int/2addr v0, v1

    .line 74
    mul-int/lit8 v0, v0, 0x1f

    .line 75
    .line 76
    iget-object v1, p0, LM8/W0;->h:Ljava/lang/String;

    .line 77
    .line 78
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    add-int/2addr v0, v1

    .line 83
    mul-int/lit8 v0, v0, 0x1f

    .line 84
    .line 85
    iget-object v1, p0, LM8/W0;->i:Ljava/util/List;

    .line 86
    .line 87
    if-nez v1, :cond_3

    .line 88
    .line 89
    move v1, v2

    .line 90
    goto :goto_3

    .line 91
    :cond_3
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    :goto_3
    add-int/2addr v0, v1

    .line 96
    mul-int/lit8 v0, v0, 0x1f

    .line 97
    .line 98
    iget-object v1, p0, LM8/W0;->j:LM8/F;

    .line 99
    .line 100
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    add-int/2addr v0, v1

    .line 105
    mul-int/lit8 v0, v0, 0x1f

    .line 106
    .line 107
    iget-object v1, p0, LM8/W0;->k:Ljava/lang/Double;

    .line 108
    .line 109
    if-nez v1, :cond_4

    .line 110
    .line 111
    move v1, v2

    .line 112
    goto :goto_4

    .line 113
    :cond_4
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    :goto_4
    add-int/2addr v0, v1

    .line 118
    mul-int/lit8 v0, v0, 0x1f

    .line 119
    .line 120
    iget-object v1, p0, LM8/W0;->l:LM8/c1;

    .line 121
    .line 122
    if-nez v1, :cond_5

    .line 123
    .line 124
    move v1, v2

    .line 125
    goto :goto_5

    .line 126
    :cond_5
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 127
    .line 128
    .line 129
    move-result v1

    .line 130
    :goto_5
    add-int/2addr v0, v1

    .line 131
    mul-int/lit8 v0, v0, 0x1f

    .line 132
    .line 133
    iget-object v1, p0, LM8/W0;->m:Ljava/util/List;

    .line 134
    .line 135
    if-nez v1, :cond_6

    .line 136
    .line 137
    move v1, v2

    .line 138
    goto :goto_6

    .line 139
    :cond_6
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 140
    .line 141
    .line 142
    move-result v1

    .line 143
    :goto_6
    add-int/2addr v0, v1

    .line 144
    mul-int/lit8 v0, v0, 0x1f

    .line 145
    .line 146
    iget-object v1, p0, LM8/W0;->n:Ljava/util/List;

    .line 147
    .line 148
    if-nez v1, :cond_7

    .line 149
    .line 150
    goto :goto_7

    .line 151
    :cond_7
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 152
    .line 153
    .line 154
    move-result v2

    .line 155
    :goto_7
    add-int/2addr v0, v2

    .line 156
    mul-int/lit8 v0, v0, 0x1f

    .line 157
    .line 158
    iget-object v1, p0, LM8/W0;->o:Ljava/lang/String;

    .line 159
    .line 160
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 161
    .line 162
    .line 163
    move-result v1

    .line 164
    add-int/2addr v0, v1

    .line 165
    mul-int/lit8 v0, v0, 0x1f

    .line 166
    .line 167
    iget-object v1, p0, LM8/W0;->p:LM8/g1;

    .line 168
    .line 169
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 170
    .line 171
    .line 172
    move-result v1

    .line 173
    add-int/2addr v0, v1

    .line 174
    return v0
.end method

.method public i()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LM8/W0;->o:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public j()LM8/g1;
    .locals 1

    .line 1
    iget-object v0, p0, LM8/W0;->p:LM8/g1;

    .line 2
    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LM8/W0;->a:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, v0, LM8/W0;->b:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, v0, LM8/W0;->c:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, v0, LM8/W0;->d:Ljava/util/List;

    .line 10
    .line 11
    iget-object v5, v0, LM8/W0;->e:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v6, v0, LM8/W0;->f:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v7, v0, LM8/W0;->g:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v8, v0, LM8/W0;->h:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v9, v0, LM8/W0;->i:Ljava/util/List;

    .line 20
    .line 21
    iget-object v10, v0, LM8/W0;->j:LM8/F;

    .line 22
    .line 23
    iget-object v11, v0, LM8/W0;->k:Ljava/lang/Double;

    .line 24
    .line 25
    iget-object v12, v0, LM8/W0;->l:LM8/c1;

    .line 26
    .line 27
    iget-object v13, v0, LM8/W0;->m:Ljava/util/List;

    .line 28
    .line 29
    iget-object v14, v0, LM8/W0;->n:Ljava/util/List;

    .line 30
    .line 31
    iget-object v15, v0, LM8/W0;->o:Ljava/lang/String;

    .line 32
    .line 33
    move-object/from16 v16, v15

    .line 34
    .line 35
    iget-object v15, v0, LM8/W0;->p:LM8/g1;

    .line 36
    .line 37
    new-instance v0, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    move-object/from16 v17, v15

    .line 43
    .line 44
    const-string v15, "ProductAndroid(currency="

    .line 45
    .line 46
    invoke-virtual {v0, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    const-string v1, ", debugDescription="

    .line 53
    .line 54
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    const-string v1, ", description="

    .line 61
    .line 62
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    const-string v1, ", discountOffers="

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    const-string v1, ", displayName="

    .line 77
    .line 78
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    const-string v1, ", displayPrice="

    .line 85
    .line 86
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    const-string v1, ", id="

    .line 93
    .line 94
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    const-string v1, ", nameAndroid="

    .line 101
    .line 102
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    const-string v1, ", oneTimePurchaseOfferDetailsAndroid="

    .line 109
    .line 110
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    const-string v1, ", platform="

    .line 117
    .line 118
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    const-string v1, ", price="

    .line 125
    .line 126
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    const-string v1, ", productStatusAndroid="

    .line 133
    .line 134
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    const-string v1, ", subscriptionOfferDetailsAndroid="

    .line 141
    .line 142
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    const-string v1, ", subscriptionOffers="

    .line 149
    .line 150
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    const-string v1, ", title="

    .line 157
    .line 158
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    move-object/from16 v1, v16

    .line 162
    .line 163
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    const-string v1, ", type="

    .line 167
    .line 168
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    move-object/from16 v1, v17

    .line 172
    .line 173
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    const-string v1, ")"

    .line 177
    .line 178
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    return-object v0
.end method
