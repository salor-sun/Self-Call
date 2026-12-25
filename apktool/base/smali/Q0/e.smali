.class public LQ0/e;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LQ0/e$b;
    }
.end annotation


# static fields
.field public static v0:F = 0.5f


# instance fields
.field private A:Z

.field public B:LQ0/d;

.field public C:LQ0/d;

.field public D:LQ0/d;

.field public E:LQ0/d;

.field F:LQ0/d;

.field G:LQ0/d;

.field H:LQ0/d;

.field I:LQ0/d;

.field public J:[LQ0/d;

.field protected K:Ljava/util/ArrayList;

.field private L:[Z

.field public M:[LQ0/e$b;

.field public N:LQ0/e;

.field O:I

.field P:I

.field public Q:F

.field protected R:I

.field protected S:I

.field protected T:I

.field U:I

.field V:I

.field protected W:I

.field protected X:I

.field Y:I

.field protected Z:I

.field public a:Z

.field protected a0:I

.field public b:[LR0/m;

.field b0:F

.field public c:LR0/c;

.field c0:F

.field public d:LR0/c;

.field private d0:Ljava/lang/Object;

.field public e:LR0/j;

.field private e0:I

.field public f:LR0/l;

.field private f0:I

.field public g:[Z

.field private g0:Ljava/lang/String;

.field public h:[I

.field private h0:Ljava/lang/String;

.field i:Z

.field i0:Z

.field public j:I

.field j0:Z

.field public k:I

.field k0:Z

.field public l:I

.field l0:Z

.field public m:I

.field m0:I

.field public n:[I

.field n0:I

.field public o:I

.field o0:Z

.field public p:I

.field p0:Z

.field public q:F

.field public q0:[F

.field public r:I

.field protected r0:[LQ0/e;

.field public s:I

.field protected s0:[LQ0/e;

.field public t:F

.field t0:LQ0/e;

.field u:I

.field u0:LQ0/e;

.field v:F

.field private w:[I

.field private x:F

.field private y:Z

.field private z:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 12

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, LQ0/e;->a:Z

    .line 6
    .line 7
    const/4 v1, 0x2

    .line 8
    new-array v2, v1, [LR0/m;

    .line 9
    .line 10
    iput-object v2, p0, LQ0/e;->b:[LR0/m;

    .line 11
    .line 12
    new-instance v2, LR0/j;

    .line 13
    .line 14
    invoke-direct {v2, p0}, LR0/j;-><init>(LQ0/e;)V

    .line 15
    .line 16
    .line 17
    iput-object v2, p0, LQ0/e;->e:LR0/j;

    .line 18
    .line 19
    new-instance v2, LR0/l;

    .line 20
    .line 21
    invoke-direct {v2, p0}, LR0/l;-><init>(LQ0/e;)V

    .line 22
    .line 23
    .line 24
    iput-object v2, p0, LQ0/e;->f:LR0/l;

    .line 25
    .line 26
    new-array v2, v1, [Z

    .line 27
    .line 28
    fill-array-data v2, :array_0

    .line 29
    .line 30
    .line 31
    iput-object v2, p0, LQ0/e;->g:[Z

    .line 32
    .line 33
    filled-new-array {v0, v0, v0, v0}, [I

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    iput-object v2, p0, LQ0/e;->h:[I

    .line 38
    .line 39
    iput-boolean v0, p0, LQ0/e;->i:Z

    .line 40
    .line 41
    const/4 v2, -0x1

    .line 42
    iput v2, p0, LQ0/e;->j:I

    .line 43
    .line 44
    iput v2, p0, LQ0/e;->k:I

    .line 45
    .line 46
    iput v0, p0, LQ0/e;->l:I

    .line 47
    .line 48
    iput v0, p0, LQ0/e;->m:I

    .line 49
    .line 50
    new-array v3, v1, [I

    .line 51
    .line 52
    iput-object v3, p0, LQ0/e;->n:[I

    .line 53
    .line 54
    iput v0, p0, LQ0/e;->o:I

    .line 55
    .line 56
    iput v0, p0, LQ0/e;->p:I

    .line 57
    .line 58
    const/high16 v3, 0x3f800000    # 1.0f

    .line 59
    .line 60
    iput v3, p0, LQ0/e;->q:F

    .line 61
    .line 62
    iput v0, p0, LQ0/e;->r:I

    .line 63
    .line 64
    iput v0, p0, LQ0/e;->s:I

    .line 65
    .line 66
    iput v3, p0, LQ0/e;->t:F

    .line 67
    .line 68
    iput v2, p0, LQ0/e;->u:I

    .line 69
    .line 70
    iput v3, p0, LQ0/e;->v:F

    .line 71
    .line 72
    const v3, 0x7fffffff

    .line 73
    .line 74
    .line 75
    filled-new-array {v3, v3}, [I

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    iput-object v3, p0, LQ0/e;->w:[I

    .line 80
    .line 81
    const/4 v3, 0x0

    .line 82
    iput v3, p0, LQ0/e;->x:F

    .line 83
    .line 84
    iput-boolean v0, p0, LQ0/e;->y:Z

    .line 85
    .line 86
    iput-boolean v0, p0, LQ0/e;->A:Z

    .line 87
    .line 88
    new-instance v4, LQ0/d;

    .line 89
    .line 90
    sget-object v5, LQ0/d$b;->r:LQ0/d$b;

    .line 91
    .line 92
    invoke-direct {v4, p0, v5}, LQ0/d;-><init>(LQ0/e;LQ0/d$b;)V

    .line 93
    .line 94
    .line 95
    iput-object v4, p0, LQ0/e;->B:LQ0/d;

    .line 96
    .line 97
    new-instance v4, LQ0/d;

    .line 98
    .line 99
    sget-object v5, LQ0/d$b;->s:LQ0/d$b;

    .line 100
    .line 101
    invoke-direct {v4, p0, v5}, LQ0/d;-><init>(LQ0/e;LQ0/d$b;)V

    .line 102
    .line 103
    .line 104
    iput-object v4, p0, LQ0/e;->C:LQ0/d;

    .line 105
    .line 106
    new-instance v4, LQ0/d;

    .line 107
    .line 108
    sget-object v5, LQ0/d$b;->t:LQ0/d$b;

    .line 109
    .line 110
    invoke-direct {v4, p0, v5}, LQ0/d;-><init>(LQ0/e;LQ0/d$b;)V

    .line 111
    .line 112
    .line 113
    iput-object v4, p0, LQ0/e;->D:LQ0/d;

    .line 114
    .line 115
    new-instance v4, LQ0/d;

    .line 116
    .line 117
    sget-object v5, LQ0/d$b;->u:LQ0/d$b;

    .line 118
    .line 119
    invoke-direct {v4, p0, v5}, LQ0/d;-><init>(LQ0/e;LQ0/d$b;)V

    .line 120
    .line 121
    .line 122
    iput-object v4, p0, LQ0/e;->E:LQ0/d;

    .line 123
    .line 124
    new-instance v4, LQ0/d;

    .line 125
    .line 126
    sget-object v5, LQ0/d$b;->v:LQ0/d$b;

    .line 127
    .line 128
    invoke-direct {v4, p0, v5}, LQ0/d;-><init>(LQ0/e;LQ0/d$b;)V

    .line 129
    .line 130
    .line 131
    iput-object v4, p0, LQ0/e;->F:LQ0/d;

    .line 132
    .line 133
    new-instance v4, LQ0/d;

    .line 134
    .line 135
    sget-object v5, LQ0/d$b;->x:LQ0/d$b;

    .line 136
    .line 137
    invoke-direct {v4, p0, v5}, LQ0/d;-><init>(LQ0/e;LQ0/d$b;)V

    .line 138
    .line 139
    .line 140
    iput-object v4, p0, LQ0/e;->G:LQ0/d;

    .line 141
    .line 142
    new-instance v4, LQ0/d;

    .line 143
    .line 144
    sget-object v5, LQ0/d$b;->y:LQ0/d$b;

    .line 145
    .line 146
    invoke-direct {v4, p0, v5}, LQ0/d;-><init>(LQ0/e;LQ0/d$b;)V

    .line 147
    .line 148
    .line 149
    iput-object v4, p0, LQ0/e;->H:LQ0/d;

    .line 150
    .line 151
    new-instance v11, LQ0/d;

    .line 152
    .line 153
    sget-object v4, LQ0/d$b;->w:LQ0/d$b;

    .line 154
    .line 155
    invoke-direct {v11, p0, v4}, LQ0/d;-><init>(LQ0/e;LQ0/d$b;)V

    .line 156
    .line 157
    .line 158
    iput-object v11, p0, LQ0/e;->I:LQ0/d;

    .line 159
    .line 160
    iget-object v6, p0, LQ0/e;->B:LQ0/d;

    .line 161
    .line 162
    iget-object v7, p0, LQ0/e;->D:LQ0/d;

    .line 163
    .line 164
    iget-object v8, p0, LQ0/e;->C:LQ0/d;

    .line 165
    .line 166
    iget-object v9, p0, LQ0/e;->E:LQ0/d;

    .line 167
    .line 168
    iget-object v10, p0, LQ0/e;->F:LQ0/d;

    .line 169
    .line 170
    filled-new-array/range {v6 .. v11}, [LQ0/d;

    .line 171
    .line 172
    .line 173
    move-result-object v4

    .line 174
    iput-object v4, p0, LQ0/e;->J:[LQ0/d;

    .line 175
    .line 176
    new-instance v4, Ljava/util/ArrayList;

    .line 177
    .line 178
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 179
    .line 180
    .line 181
    iput-object v4, p0, LQ0/e;->K:Ljava/util/ArrayList;

    .line 182
    .line 183
    new-array v4, v1, [Z

    .line 184
    .line 185
    iput-object v4, p0, LQ0/e;->L:[Z

    .line 186
    .line 187
    sget-object v4, LQ0/e$b;->q:LQ0/e$b;

    .line 188
    .line 189
    filled-new-array {v4, v4}, [LQ0/e$b;

    .line 190
    .line 191
    .line 192
    move-result-object v4

    .line 193
    iput-object v4, p0, LQ0/e;->M:[LQ0/e$b;

    .line 194
    .line 195
    const/4 v4, 0x0

    .line 196
    iput-object v4, p0, LQ0/e;->N:LQ0/e;

    .line 197
    .line 198
    iput v0, p0, LQ0/e;->O:I

    .line 199
    .line 200
    iput v0, p0, LQ0/e;->P:I

    .line 201
    .line 202
    iput v3, p0, LQ0/e;->Q:F

    .line 203
    .line 204
    iput v2, p0, LQ0/e;->R:I

    .line 205
    .line 206
    iput v0, p0, LQ0/e;->S:I

    .line 207
    .line 208
    iput v0, p0, LQ0/e;->T:I

    .line 209
    .line 210
    iput v0, p0, LQ0/e;->U:I

    .line 211
    .line 212
    iput v0, p0, LQ0/e;->V:I

    .line 213
    .line 214
    iput v0, p0, LQ0/e;->W:I

    .line 215
    .line 216
    iput v0, p0, LQ0/e;->X:I

    .line 217
    .line 218
    iput v0, p0, LQ0/e;->Y:I

    .line 219
    .line 220
    sget v2, LQ0/e;->v0:F

    .line 221
    .line 222
    iput v2, p0, LQ0/e;->b0:F

    .line 223
    .line 224
    iput v2, p0, LQ0/e;->c0:F

    .line 225
    .line 226
    iput v0, p0, LQ0/e;->e0:I

    .line 227
    .line 228
    iput v0, p0, LQ0/e;->f0:I

    .line 229
    .line 230
    iput-object v4, p0, LQ0/e;->g0:Ljava/lang/String;

    .line 231
    .line 232
    iput-object v4, p0, LQ0/e;->h0:Ljava/lang/String;

    .line 233
    .line 234
    iput-boolean v0, p0, LQ0/e;->k0:Z

    .line 235
    .line 236
    iput-boolean v0, p0, LQ0/e;->l0:Z

    .line 237
    .line 238
    iput v0, p0, LQ0/e;->m0:I

    .line 239
    .line 240
    iput v0, p0, LQ0/e;->n0:I

    .line 241
    .line 242
    new-array v0, v1, [F

    .line 243
    .line 244
    fill-array-data v0, :array_1

    .line 245
    .line 246
    .line 247
    iput-object v0, p0, LQ0/e;->q0:[F

    .line 248
    .line 249
    filled-new-array {v4, v4}, [LQ0/e;

    .line 250
    .line 251
    .line 252
    move-result-object v0

    .line 253
    iput-object v0, p0, LQ0/e;->r0:[LQ0/e;

    .line 254
    .line 255
    filled-new-array {v4, v4}, [LQ0/e;

    .line 256
    .line 257
    .line 258
    move-result-object v0

    .line 259
    iput-object v0, p0, LQ0/e;->s0:[LQ0/e;

    .line 260
    .line 261
    iput-object v4, p0, LQ0/e;->t0:LQ0/e;

    .line 262
    .line 263
    iput-object v4, p0, LQ0/e;->u0:LQ0/e;

    .line 264
    .line 265
    invoke-direct {p0}, LQ0/e;->d()V

    .line 266
    .line 267
    .line 268
    return-void

    .line 269
    :array_0
    .array-data 1
        0x1t
        0x1t
    .end array-data

    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    nop

    .line 275
    :array_1
    .array-data 4
        -0x40800000    # -1.0f
        -0x40800000    # -1.0f
    .end array-data
.end method

.method private U(I)Z
    .locals 3

    .line 1
    mul-int/lit8 p1, p1, 0x2

    .line 2
    .line 3
    iget-object v0, p0, LQ0/e;->J:[LQ0/d;

    .line 4
    .line 5
    aget-object v1, v0, p1

    .line 6
    .line 7
    iget-object v2, v1, LQ0/d;->d:LQ0/d;

    .line 8
    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    iget-object v2, v2, LQ0/d;->d:LQ0/d;

    .line 12
    .line 13
    if-eq v2, v1, :cond_0

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    add-int/2addr p1, v1

    .line 17
    aget-object p1, v0, p1

    .line 18
    .line 19
    iget-object v0, p1, LQ0/d;->d:LQ0/d;

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    iget-object v0, v0, LQ0/d;->d:LQ0/d;

    .line 24
    .line 25
    if-ne v0, p1, :cond_0

    .line 26
    .line 27
    return v1

    .line 28
    :cond_0
    const/4 p1, 0x0

    .line 29
    return p1
.end method

.method private d()V
    .locals 2

    .line 1
    iget-object v0, p0, LQ0/e;->K:Ljava/util/ArrayList;

    .line 2
    .line 3
    iget-object v1, p0, LQ0/e;->B:LQ0/d;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LQ0/e;->K:Ljava/util/ArrayList;

    .line 9
    .line 10
    iget-object v1, p0, LQ0/e;->C:LQ0/d;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, LQ0/e;->K:Ljava/util/ArrayList;

    .line 16
    .line 17
    iget-object v1, p0, LQ0/e;->D:LQ0/d;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, LQ0/e;->K:Ljava/util/ArrayList;

    .line 23
    .line 24
    iget-object v1, p0, LQ0/e;->E:LQ0/d;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, LQ0/e;->K:Ljava/util/ArrayList;

    .line 30
    .line 31
    iget-object v1, p0, LQ0/e;->G:LQ0/d;

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, LQ0/e;->K:Ljava/util/ArrayList;

    .line 37
    .line 38
    iget-object v1, p0, LQ0/e;->H:LQ0/d;

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, LQ0/e;->K:Ljava/util/ArrayList;

    .line 44
    .line 45
    iget-object v1, p0, LQ0/e;->I:LQ0/d;

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, LQ0/e;->K:Ljava/util/ArrayList;

    .line 51
    .line 52
    iget-object v1, p0, LQ0/e;->F:LQ0/d;

    .line 53
    .line 54
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method private h(LP0/d;ZZZZLP0/i;LP0/i;LQ0/e$b;ZLQ0/d;LQ0/d;IIIIFZZZZIIIIFZ)V
    .locals 30

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v10, p6

    move-object/from16 v12, p10

    move-object/from16 v13, p11

    move/from16 v14, p14

    move/from16 v2, p15

    move/from16 v4, p23

    move/from16 v5, p24

    .line 1
    invoke-virtual {v1, v12}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    move-result-object v6

    .line 2
    invoke-virtual {v1, v13}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    move-result-object v7

    .line 3
    invoke-virtual {v12}, LQ0/d;->g()LQ0/d;

    move-result-object v8

    invoke-virtual {v1, v8}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    move-result-object v15

    .line 4
    invoke-virtual {v13}, LQ0/d;->g()LQ0/d;

    move-result-object v8

    invoke-virtual {v1, v8}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    move-result-object v8

    .line 5
    invoke-static {}, LP0/d;->w()LP0/e;

    .line 6
    invoke-virtual {v12}, LQ0/d;->j()Z

    move-result v16

    .line 7
    invoke-virtual {v13}, LQ0/d;->j()Z

    move-result v17

    .line 8
    iget-object v9, v0, LQ0/e;->I:LQ0/d;

    invoke-virtual {v9}, LQ0/d;->j()Z

    move-result v18

    if-eqz v17, :cond_0

    add-int/lit8 v9, v16, 0x1

    goto :goto_0

    :cond_0
    move/from16 v9, v16

    :goto_0
    if-eqz v18, :cond_1

    add-int/lit8 v9, v9, 0x1

    :cond_1
    if-eqz p17, :cond_2

    const/16 v19, 0x3

    goto :goto_1

    :cond_2
    move/from16 v19, p21

    .line 9
    :goto_1
    sget-object v20, LQ0/e$a;->b:[I

    invoke-virtual/range {p8 .. p8}, Ljava/lang/Enum;->ordinal()I

    move-result v21

    aget v11, v20, v21

    const/4 v3, 0x1

    if-eq v11, v3, :cond_3

    const/4 v3, 0x2

    if-eq v11, v3, :cond_3

    const/4 v3, 0x3

    if-eq v11, v3, :cond_3

    const/4 v3, 0x4

    if-eq v11, v3, :cond_4

    :cond_3
    move/from16 v11, v19

    :goto_2
    const/16 v19, 0x0

    goto :goto_3

    :cond_4
    move/from16 v11, v19

    if-ne v11, v3, :cond_5

    goto :goto_2

    :cond_5
    const/16 v19, 0x1

    .line 10
    :goto_3
    iget v3, v0, LQ0/e;->f0:I

    const/16 v13, 0x8

    if-ne v3, v13, :cond_6

    const/4 v3, 0x0

    const/16 v19, 0x0

    goto :goto_4

    :cond_6
    move/from16 v3, p13

    :goto_4
    if-eqz p26, :cond_9

    if-nez v16, :cond_8

    if-nez v17, :cond_8

    if-nez v18, :cond_8

    move/from16 v13, p12

    .line 11
    invoke-virtual {v1, v6, v13}, LP0/d;->f(LP0/i;I)V

    :cond_7
    move-object/from16 v23, v8

    const/16 v8, 0x8

    goto :goto_5

    :cond_8
    if-eqz v16, :cond_7

    if-nez v17, :cond_7

    .line 12
    invoke-virtual {v12}, LQ0/d;->c()I

    move-result v13

    move-object/from16 v23, v8

    const/16 v8, 0x8

    invoke-virtual {v1, v6, v15, v13, v8}, LP0/d;->e(LP0/i;LP0/i;II)LP0/b;

    goto :goto_5

    :cond_9
    move-object/from16 v23, v8

    move v8, v13

    :goto_5
    if-nez v19, :cond_d

    if-eqz p9, :cond_b

    const/4 v8, 0x0

    const/4 v13, 0x3

    .line 13
    invoke-virtual {v1, v7, v6, v8, v13}, LP0/d;->e(LP0/i;LP0/i;II)LP0/b;

    const/16 v8, 0x8

    if-lez v14, :cond_a

    .line 14
    invoke-virtual {v1, v7, v6, v14, v8}, LP0/d;->h(LP0/i;LP0/i;II)V

    :cond_a
    const v3, 0x7fffffff

    if-ge v2, v3, :cond_c

    .line 15
    invoke-virtual {v1, v7, v6, v2, v8}, LP0/d;->j(LP0/i;LP0/i;II)V

    goto :goto_6

    .line 16
    :cond_b
    invoke-virtual {v1, v7, v6, v3, v8}, LP0/d;->e(LP0/i;LP0/i;II)LP0/b;

    :cond_c
    :goto_6
    move/from16 v13, p5

    move v2, v9

    move-object/from16 v3, v23

    move/from16 v23, v19

    move/from16 v19, v4

    move v4, v5

    move-object v5, v7

    goto/16 :goto_f

    :cond_d
    const/4 v2, 0x2

    if-eq v9, v2, :cond_10

    if-nez p17, :cond_10

    const/4 v2, 0x1

    if-eq v11, v2, :cond_e

    if-nez v11, :cond_10

    .line 17
    :cond_e
    invoke-static {v4, v3}, Ljava/lang/Math;->max(II)I

    move-result v2

    if-lez v5, :cond_f

    .line 18
    invoke-static {v5, v2}, Ljava/lang/Math;->min(II)I

    move-result v2

    :cond_f
    const/16 v8, 0x8

    .line 19
    invoke-virtual {v1, v7, v6, v2, v8}, LP0/d;->e(LP0/i;LP0/i;II)LP0/b;

    move/from16 v13, p5

    move/from16 v19, v4

    move v4, v5

    move-object v5, v7

    move v2, v9

    move-object/from16 v3, v23

    const/16 v23, 0x0

    goto/16 :goto_f

    :cond_10
    const/4 v2, -0x2

    if-ne v4, v2, :cond_11

    move v13, v3

    goto :goto_7

    :cond_11
    move v13, v4

    :goto_7
    if-ne v5, v2, :cond_12

    move v2, v3

    goto :goto_8

    :cond_12
    move v2, v5

    :goto_8
    if-lez v3, :cond_13

    const/4 v4, 0x1

    if-eq v11, v4, :cond_13

    const/4 v3, 0x0

    :cond_13
    const/16 v8, 0x8

    if-lez v13, :cond_14

    .line 20
    invoke-virtual {v1, v7, v6, v13, v8}, LP0/d;->h(LP0/i;LP0/i;II)V

    .line 21
    invoke-static {v3, v13}, Ljava/lang/Math;->max(II)I

    move-result v3

    :cond_14
    const/4 v4, 0x1

    if-lez v2, :cond_16

    if-eqz p3, :cond_15

    if-ne v11, v4, :cond_15

    goto :goto_9

    .line 22
    :cond_15
    invoke-virtual {v1, v7, v6, v2, v8}, LP0/d;->j(LP0/i;LP0/i;II)V

    .line 23
    :goto_9
    invoke-static {v3, v2}, Ljava/lang/Math;->min(II)I

    move-result v3

    :cond_16
    if-ne v11, v4, :cond_19

    if-eqz p3, :cond_17

    .line 24
    invoke-virtual {v1, v7, v6, v3, v8}, LP0/d;->e(LP0/i;LP0/i;II)LP0/b;

    goto :goto_a

    :cond_17
    if-eqz p18, :cond_18

    const/4 v4, 0x5

    .line 25
    invoke-virtual {v1, v7, v6, v3, v4}, LP0/d;->e(LP0/i;LP0/i;II)LP0/b;

    .line 26
    invoke-virtual {v1, v7, v6, v3, v8}, LP0/d;->j(LP0/i;LP0/i;II)V

    goto :goto_a

    :cond_18
    const/4 v4, 0x5

    .line 27
    invoke-virtual {v1, v7, v6, v3, v4}, LP0/d;->e(LP0/i;LP0/i;II)LP0/b;

    .line 28
    invoke-virtual {v1, v7, v6, v3, v8}, LP0/d;->j(LP0/i;LP0/i;II)V

    :goto_a
    move v4, v2

    move-object v5, v7

    move v2, v9

    move-object/from16 v3, v23

    move/from16 v23, v19

    move/from16 v19, v13

    :goto_b
    move/from16 v13, p5

    goto/16 :goto_f

    :cond_19
    const/4 v3, 0x2

    if-ne v11, v3, :cond_1c

    .line 29
    invoke-virtual {v12}, LQ0/d;->h()LQ0/d$b;

    move-result-object v3

    sget-object v4, LQ0/d$b;->s:LQ0/d$b;

    if-eq v3, v4, :cond_1b

    invoke-virtual {v12}, LQ0/d;->h()LQ0/d$b;

    move-result-object v3

    sget-object v5, LQ0/d$b;->u:LQ0/d$b;

    if-ne v3, v5, :cond_1a

    goto :goto_d

    .line 30
    :cond_1a
    iget-object v3, v0, LQ0/e;->N:LQ0/e;

    sget-object v4, LQ0/d$b;->r:LQ0/d$b;

    invoke-virtual {v3, v4}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    move-result-object v3

    invoke-virtual {v1, v3}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    move-result-object v3

    .line 31
    iget-object v4, v0, LQ0/e;->N:LQ0/e;

    sget-object v5, LQ0/d$b;->t:LQ0/d$b;

    invoke-virtual {v4, v5}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    move-result-object v4

    invoke-virtual {v1, v4}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    move-result-object v4

    :goto_c
    move-object v8, v3

    goto :goto_e

    .line 32
    :cond_1b
    :goto_d
    iget-object v3, v0, LQ0/e;->N:LQ0/e;

    invoke-virtual {v3, v4}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    move-result-object v3

    invoke-virtual {v1, v3}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    move-result-object v3

    .line 33
    iget-object v4, v0, LQ0/e;->N:LQ0/e;

    sget-object v5, LQ0/d$b;->u:LQ0/d$b;

    invoke-virtual {v4, v5}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    move-result-object v4

    invoke-virtual {v1, v4}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    move-result-object v4

    goto :goto_c

    .line 34
    :goto_e
    invoke-virtual {v1}, LP0/d;->r()LP0/b;

    move-result-object v3

    move/from16 p9, v2

    move-object v5, v7

    move v2, v9

    move/from16 v9, p25

    move-object v7, v4

    move-object v4, v3

    move-object/from16 v3, v23

    invoke-virtual/range {v4 .. v9}, LP0/b;->k(LP0/i;LP0/i;LP0/i;LP0/i;F)LP0/b;

    move-result-object v4

    invoke-virtual {v1, v4}, LP0/d;->d(LP0/b;)V

    move/from16 v4, p9

    move/from16 v19, v13

    const/16 v23, 0x0

    goto :goto_b

    :cond_1c
    move/from16 p9, v2

    move-object v5, v7

    move v2, v9

    move-object/from16 v3, v23

    move/from16 v4, p9

    move/from16 v23, v19

    move/from16 v19, v13

    const/4 v13, 0x1

    :goto_f
    if-eqz p26, :cond_4d

    if-eqz p18, :cond_1d

    move-object/from16 v11, p7

    move/from16 p5, v13

    const/4 v3, 0x2

    const/16 v18, 0x1

    goto/16 :goto_2b

    :cond_1d
    if-nez v16, :cond_1f

    if-nez v17, :cond_1f

    if-nez v18, :cond_1f

    :cond_1e
    :goto_10
    move-object/from16 v15, p11

    move-object v2, v3

    move/from16 p5, v13

    goto/16 :goto_28

    :cond_1f
    if-eqz v16, :cond_20

    if-nez v17, :cond_20

    goto :goto_10

    :cond_20
    if-nez v16, :cond_21

    if-eqz v17, :cond_21

    .line 35
    invoke-virtual/range {p11 .. p11}, LQ0/d;->c()I

    move-result v2

    neg-int v2, v2

    const/16 v8, 0x8

    invoke-virtual {v1, v5, v3, v2, v8}, LP0/d;->e(LP0/i;LP0/i;II)LP0/b;

    if-eqz p3, :cond_1e

    const/4 v4, 0x5

    const/4 v8, 0x0

    .line 36
    invoke-virtual {v1, v6, v10, v8, v4}, LP0/d;->h(LP0/i;LP0/i;II)V

    goto :goto_10

    :cond_21
    if-eqz v16, :cond_1e

    if-eqz v17, :cond_1e

    .line 37
    iget-object v2, v12, LQ0/d;->d:LQ0/d;

    iget-object v2, v2, LQ0/d;->b:LQ0/e;

    move-object/from16 v7, p11

    .line 38
    iget-object v8, v7, LQ0/d;->d:LQ0/d;

    iget-object v8, v8, LQ0/d;->b:LQ0/e;

    .line 39
    invoke-virtual {v0}, LQ0/e;->G()LQ0/e;

    move-result-object v9

    const/16 v16, 0x6

    if-eqz v23, :cond_32

    if-nez v11, :cond_25

    if-nez v4, :cond_22

    if-nez v19, :cond_22

    const/4 v4, 0x0

    const/16 v17, 0x1

    const/16 v18, 0x8

    const/16 v24, 0x8

    goto :goto_11

    :cond_22
    const/4 v4, 0x1

    const/16 v17, 0x0

    const/16 v18, 0x5

    const/16 v24, 0x5

    .line 40
    :goto_11
    instance-of v1, v2, LQ0/a;

    if-nez v1, :cond_24

    instance-of v1, v8, LQ0/a;

    if-eqz v1, :cond_23

    goto :goto_13

    :cond_23
    move v1, v4

    move/from16 v25, v18

    const/4 v4, 0x1

    const/16 v20, 0x0

    :goto_12
    move/from16 v18, v16

    goto/16 :goto_1b

    :cond_24
    :goto_13
    move v1, v4

    move/from16 v25, v18

    const/4 v4, 0x1

    const/16 v20, 0x0

    const/16 v24, 0x4

    goto :goto_12

    :cond_25
    const/4 v1, 0x1

    if-ne v11, v1, :cond_26

    move/from16 v18, v16

    const/4 v1, 0x1

    const/4 v4, 0x1

    const/16 v17, 0x0

    const/16 v20, 0x1

    const/16 v24, 0x4

    :goto_14
    const/16 v25, 0x8

    goto/16 :goto_1b

    :cond_26
    const/4 v1, 0x3

    if-ne v11, v1, :cond_31

    .line 41
    iget v1, v0, LQ0/e;->u:I

    move/from16 p5, v4

    const/4 v4, -0x1

    if-ne v1, v4, :cond_29

    if-eqz p19, :cond_28

    const/4 v1, 0x1

    const/4 v4, 0x1

    const/16 v17, 0x1

    if-eqz p3, :cond_27

    const/16 v18, 0x5

    :goto_15
    const/16 v20, 0x1

    const/16 v24, 0x5

    goto :goto_14

    :cond_27
    const/16 v18, 0x4

    goto :goto_15

    :cond_28
    const/4 v1, 0x1

    const/4 v4, 0x1

    const/16 v17, 0x1

    const/16 v18, 0x8

    goto :goto_15

    :cond_29
    if-eqz p17, :cond_2c

    move/from16 v1, p22

    const/4 v4, 0x2

    if-eq v1, v4, :cond_2b

    const/4 v4, 0x1

    if-ne v1, v4, :cond_2a

    goto :goto_16

    :cond_2a
    const/16 v1, 0x8

    const/16 v17, 0x5

    goto :goto_17

    :cond_2b
    const/4 v4, 0x1

    :goto_16
    const/4 v1, 0x5

    const/16 v17, 0x4

    :goto_17
    move/from16 v25, v1

    move v1, v4

    move/from16 v20, v1

    move/from16 v18, v16

    move/from16 v24, v17

    move/from16 v17, v20

    goto :goto_1b

    :cond_2c
    const/4 v4, 0x1

    if-lez p5, :cond_2d

    move v1, v4

    move/from16 v17, v1

    move/from16 v20, v17

    move/from16 v18, v16

    const/16 v24, 0x5

    :goto_18
    const/16 v25, 0x5

    goto :goto_1b

    :cond_2d
    if-nez p5, :cond_30

    if-nez v19, :cond_30

    if-nez p19, :cond_2e

    move v1, v4

    move/from16 v17, v1

    move/from16 v20, v17

    move/from16 v18, v16

    const/16 v24, 0x8

    goto :goto_18

    :cond_2e
    if-eq v2, v9, :cond_2f

    if-eq v8, v9, :cond_2f

    const/4 v1, 0x4

    goto :goto_19

    :cond_2f
    const/4 v1, 0x5

    :goto_19
    move/from16 v25, v1

    move v1, v4

    move/from16 v17, v1

    move/from16 v20, v17

    move/from16 v18, v16

    const/16 v24, 0x4

    goto :goto_1b

    :cond_30
    move v1, v4

    move/from16 v17, v1

    move/from16 v20, v17

    move/from16 v18, v16

    :goto_1a
    const/16 v24, 0x4

    goto :goto_18

    :cond_31
    const/4 v4, 0x1

    move/from16 v18, v16

    const/4 v1, 0x0

    const/16 v17, 0x0

    const/16 v20, 0x0

    goto :goto_1a

    :cond_32
    const/4 v4, 0x1

    move v1, v4

    move/from16 v20, v1

    move/from16 v18, v16

    const/16 v17, 0x0

    goto :goto_1a

    :goto_1b
    if-eqz v20, :cond_33

    if-ne v15, v3, :cond_33

    if-eq v2, v9, :cond_33

    const/16 v20, 0x0

    const/16 v26, 0x0

    goto :goto_1c

    :cond_33
    move/from16 v26, v4

    :goto_1c
    if-eqz v1, :cond_35

    .line 42
    iget v1, v0, LQ0/e;->f0:I

    const/16 v12, 0x8

    if-ne v1, v12, :cond_34

    const/16 v18, 0x4

    :cond_34
    move v1, v4

    .line 43
    invoke-virtual/range {p10 .. p10}, LQ0/d;->c()I

    move-result v4

    move-object/from16 v22, v8

    .line 44
    invoke-virtual {v7}, LQ0/d;->c()I

    move-result v8

    move-object/from16 v27, v2

    move-object v2, v6

    move-object/from16 v29, v9

    move/from16 v9, v18

    move-object/from16 v28, v22

    move/from16 v18, v1

    move-object v6, v3

    move-object v3, v15

    move-object/from16 v1, p1

    move-object v15, v7

    move-object v7, v5

    move/from16 v5, p16

    .line 45
    invoke-virtual/range {v1 .. v9}, LP0/d;->c(LP0/i;LP0/i;IFLP0/i;LP0/i;II)V

    move-object v5, v6

    move-object v6, v2

    move-object v2, v5

    move-object v5, v7

    goto :goto_1d

    :cond_35
    move-object/from16 v1, p1

    move-object/from16 v27, v2

    move-object v2, v3

    move/from16 v18, v4

    move-object/from16 v28, v8

    move-object/from16 v29, v9

    move-object v3, v15

    const/16 v12, 0x8

    move-object v15, v7

    .line 46
    :goto_1d
    iget v4, v0, LQ0/e;->f0:I

    if-ne v4, v12, :cond_36

    goto/16 :goto_2f

    :cond_36
    if-eqz v20, :cond_3a

    if-eqz p3, :cond_38

    if-eq v3, v2, :cond_38

    if-nez v23, :cond_38

    move-object/from16 v4, v27

    .line 47
    instance-of v7, v4, LQ0/a;

    if-nez v7, :cond_37

    move-object/from16 v7, v28

    instance-of v8, v7, LQ0/a;

    if-eqz v8, :cond_39

    goto :goto_1e

    :cond_37
    move-object/from16 v7, v28

    :goto_1e
    move/from16 v8, v16

    goto :goto_1f

    :cond_38
    move-object/from16 v4, v27

    move-object/from16 v7, v28

    :cond_39
    move/from16 v8, v25

    .line 48
    :goto_1f
    invoke-virtual/range {p10 .. p10}, LQ0/d;->c()I

    move-result v9

    invoke-virtual {v1, v6, v3, v9, v8}, LP0/d;->h(LP0/i;LP0/i;II)V

    .line 49
    invoke-virtual {v15}, LQ0/d;->c()I

    move-result v9

    neg-int v9, v9

    invoke-virtual {v1, v5, v2, v9, v8}, LP0/d;->j(LP0/i;LP0/i;II)V

    move/from16 v25, v8

    goto :goto_20

    :cond_3a
    move-object/from16 v4, v27

    move-object/from16 v7, v28

    :goto_20
    if-eqz p3, :cond_3b

    if-eqz p20, :cond_3b

    .line 50
    instance-of v8, v4, LQ0/a;

    if-nez v8, :cond_3b

    instance-of v8, v7, LQ0/a;

    if-nez v8, :cond_3b

    move/from16 v8, v16

    move v9, v8

    move/from16 v26, v18

    goto :goto_21

    :cond_3b
    move/from16 v8, v24

    move/from16 v9, v25

    :goto_21
    if-eqz v26, :cond_47

    if-eqz v17, :cond_3d

    if-eqz p19, :cond_3c

    if-eqz p4, :cond_3d

    :cond_3c
    move-object/from16 v12, v29

    goto :goto_22

    :cond_3d
    move/from16 p5, v13

    move-object/from16 v12, v29

    goto :goto_25

    :goto_22
    if-eq v4, v12, :cond_3f

    if-ne v7, v12, :cond_3e

    goto :goto_23

    :cond_3e
    move/from16 v16, v8

    :cond_3f
    :goto_23
    move/from16 p5, v13

    .line 51
    instance-of v13, v4, LQ0/h;

    if-nez v13, :cond_40

    instance-of v13, v7, LQ0/h;

    if-eqz v13, :cond_41

    :cond_40
    const/16 v16, 0x5

    .line 52
    :cond_41
    instance-of v13, v4, LQ0/a;

    if-nez v13, :cond_42

    instance-of v13, v7, LQ0/a;

    if-eqz v13, :cond_43

    :cond_42
    const/16 v16, 0x5

    :cond_43
    if-eqz p19, :cond_44

    const/4 v13, 0x5

    goto :goto_24

    :cond_44
    move/from16 v13, v16

    .line 53
    :goto_24
    invoke-static {v13, v8}, Ljava/lang/Math;->max(II)I

    move-result v8

    :goto_25
    if-eqz p3, :cond_46

    .line 54
    invoke-static {v9, v8}, Ljava/lang/Math;->min(II)I

    move-result v8

    if-eqz p17, :cond_46

    if-nez p19, :cond_46

    if-eq v4, v12, :cond_45

    if-ne v7, v12, :cond_46

    :cond_45
    const/4 v8, 0x4

    .line 55
    :cond_46
    invoke-virtual/range {p10 .. p10}, LQ0/d;->c()I

    move-result v4

    invoke-virtual {v1, v6, v3, v4, v8}, LP0/d;->e(LP0/i;LP0/i;II)LP0/b;

    .line 56
    invoke-virtual {v15}, LQ0/d;->c()I

    move-result v4

    neg-int v4, v4

    invoke-virtual {v1, v5, v2, v4, v8}, LP0/d;->e(LP0/i;LP0/i;II)LP0/b;

    goto :goto_26

    :cond_47
    move/from16 p5, v13

    :goto_26
    if-eqz p3, :cond_49

    if-ne v10, v3, :cond_48

    .line 57
    invoke-virtual/range {p10 .. p10}, LQ0/d;->c()I

    move-result v4

    goto :goto_27

    :cond_48
    const/4 v4, 0x0

    :goto_27
    if-eq v3, v10, :cond_49

    const/4 v3, 0x5

    .line 58
    invoke-virtual {v1, v6, v10, v4, v3}, LP0/d;->h(LP0/i;LP0/i;II)V

    :cond_49
    if-eqz p3, :cond_4b

    if-eqz v23, :cond_4b

    if-nez v14, :cond_4b

    if-nez v19, :cond_4b

    if-eqz v23, :cond_4a

    const/4 v13, 0x3

    if-ne v11, v13, :cond_4a

    const/4 v3, 0x0

    const/16 v8, 0x8

    .line 59
    invoke-virtual {v1, v5, v6, v3, v8}, LP0/d;->h(LP0/i;LP0/i;II)V

    goto :goto_28

    :cond_4a
    const/4 v3, 0x0

    const/4 v4, 0x5

    .line 60
    invoke-virtual {v1, v5, v6, v3, v4}, LP0/d;->h(LP0/i;LP0/i;II)V

    :cond_4b
    :goto_28
    if-eqz p3, :cond_52

    if-eqz p5, :cond_52

    .line 61
    iget-object v3, v15, LQ0/d;->d:LQ0/d;

    if-eqz v3, :cond_4c

    .line 62
    invoke-virtual {v15}, LQ0/d;->c()I

    move-result v13

    :goto_29
    move-object/from16 v11, p7

    goto :goto_2a

    :cond_4c
    const/4 v13, 0x0

    goto :goto_29

    :goto_2a
    if-eq v2, v11, :cond_52

    const/4 v4, 0x5

    .line 63
    invoke-virtual {v1, v11, v5, v13, v4}, LP0/d;->h(LP0/i;LP0/i;II)V

    return-void

    :cond_4d
    move-object/from16 v11, p7

    move/from16 p5, v13

    const/16 v18, 0x1

    const/4 v3, 0x2

    :goto_2b
    if-ge v2, v3, :cond_52

    if-eqz p3, :cond_52

    if-eqz p5, :cond_52

    const/4 v3, 0x0

    const/16 v8, 0x8

    .line 64
    invoke-virtual {v1, v6, v10, v3, v8}, LP0/d;->h(LP0/i;LP0/i;II)V

    if-nez p2, :cond_4f

    .line 65
    iget-object v2, v0, LQ0/e;->F:LQ0/d;

    iget-object v2, v2, LQ0/d;->d:LQ0/d;

    if-nez v2, :cond_4e

    goto :goto_2c

    :cond_4e
    const/4 v3, 0x0

    goto :goto_2d

    :cond_4f
    :goto_2c
    move/from16 v3, v18

    :goto_2d
    if-nez p2, :cond_51

    .line 66
    iget-object v2, v0, LQ0/e;->F:LQ0/d;

    iget-object v2, v2, LQ0/d;->d:LQ0/d;

    if-eqz v2, :cond_51

    .line 67
    iget-object v2, v2, LQ0/d;->b:LQ0/e;

    .line 68
    iget v3, v2, LQ0/e;->Q:F

    const/4 v4, 0x0

    cmpl-float v3, v3, v4

    if-eqz v3, :cond_50

    iget-object v2, v2, LQ0/e;->M:[LQ0/e$b;

    const/16 v21, 0x0

    aget-object v3, v2, v21

    sget-object v4, LQ0/e$b;->s:LQ0/e$b;

    if-ne v3, v4, :cond_50

    aget-object v2, v2, v18

    if-ne v2, v4, :cond_50

    move/from16 v3, v18

    goto :goto_2e

    :cond_50
    const/4 v3, 0x0

    :cond_51
    :goto_2e
    if-eqz v3, :cond_52

    const/4 v3, 0x0

    const/16 v8, 0x8

    .line 69
    invoke-virtual {v1, v11, v5, v3, v8}, LP0/d;->h(LP0/i;LP0/i;II)V

    :cond_52
    :goto_2f
    return-void
.end method


# virtual methods
.method public A(I)I
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, LQ0/e;->P()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1

    .line 8
    :cond_0
    const/4 v0, 0x1

    .line 9
    if-ne p1, v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, LQ0/e;->v()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1

    .line 16
    :cond_1
    const/4 p1, 0x0

    .line 17
    return p1
.end method

.method public A0(LQ0/e$b;)V
    .locals 2

    .line 1
    iget-object v0, p0, LQ0/e;->M:[LQ0/e$b;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    aput-object p1, v0, v1

    .line 5
    .line 6
    return-void
.end method

.method public B()I
    .locals 2

    .line 1
    iget-object v0, p0, LQ0/e;->w:[I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    aget v0, v0, v1

    .line 5
    .line 6
    return v0
.end method

.method public B0(IIIF)V
    .locals 0

    .line 1
    iput p1, p0, LQ0/e;->m:I

    .line 2
    .line 3
    iput p2, p0, LQ0/e;->r:I

    .line 4
    .line 5
    const p2, 0x7fffffff

    .line 6
    .line 7
    .line 8
    if-ne p3, p2, :cond_0

    .line 9
    .line 10
    const/4 p3, 0x0

    .line 11
    :cond_0
    iput p3, p0, LQ0/e;->s:I

    .line 12
    .line 13
    iput p4, p0, LQ0/e;->t:F

    .line 14
    .line 15
    const/4 p2, 0x0

    .line 16
    cmpl-float p2, p4, p2

    .line 17
    .line 18
    if-lez p2, :cond_1

    .line 19
    .line 20
    const/high16 p2, 0x3f800000    # 1.0f

    .line 21
    .line 22
    cmpg-float p2, p4, p2

    .line 23
    .line 24
    if-gez p2, :cond_1

    .line 25
    .line 26
    if-nez p1, :cond_1

    .line 27
    .line 28
    const/4 p1, 0x2

    .line 29
    iput p1, p0, LQ0/e;->m:I

    .line 30
    .line 31
    :cond_1
    return-void
.end method

.method public C()I
    .locals 2

    .line 1
    iget-object v0, p0, LQ0/e;->w:[I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aget v0, v0, v1

    .line 5
    .line 6
    return v0
.end method

.method public C0(F)V
    .locals 2

    .line 1
    iget-object v0, p0, LQ0/e;->q0:[F

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    aput p1, v0, v1

    .line 5
    .line 6
    return-void
.end method

.method public D()I
    .locals 1

    .line 1
    iget v0, p0, LQ0/e;->a0:I

    .line 2
    .line 3
    return v0
.end method

.method public D0(I)V
    .locals 0

    .line 1
    iput p1, p0, LQ0/e;->f0:I

    .line 2
    .line 3
    return-void
.end method

.method public E()I
    .locals 1

    .line 1
    iget v0, p0, LQ0/e;->Z:I

    .line 2
    .line 3
    return v0
.end method

.method public E0(I)V
    .locals 1

    .line 1
    iput p1, p0, LQ0/e;->O:I

    .line 2
    .line 3
    iget v0, p0, LQ0/e;->Z:I

    .line 4
    .line 5
    if-ge p1, v0, :cond_0

    .line 6
    .line 7
    iput v0, p0, LQ0/e;->O:I

    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public F(I)LQ0/e;
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, LQ0/e;->D:LQ0/d;

    .line 4
    .line 5
    iget-object v0, p1, LQ0/d;->d:LQ0/d;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object v1, v0, LQ0/d;->d:LQ0/d;

    .line 10
    .line 11
    if-ne v1, p1, :cond_1

    .line 12
    .line 13
    iget-object p1, v0, LQ0/d;->b:LQ0/e;

    .line 14
    .line 15
    return-object p1

    .line 16
    :cond_0
    const/4 v0, 0x1

    .line 17
    if-ne p1, v0, :cond_1

    .line 18
    .line 19
    iget-object p1, p0, LQ0/e;->E:LQ0/d;

    .line 20
    .line 21
    iget-object v0, p1, LQ0/d;->d:LQ0/d;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    iget-object v1, v0, LQ0/d;->d:LQ0/d;

    .line 26
    .line 27
    if-ne v1, p1, :cond_1

    .line 28
    .line 29
    iget-object p1, v0, LQ0/d;->b:LQ0/e;

    .line 30
    .line 31
    return-object p1

    .line 32
    :cond_1
    const/4 p1, 0x0

    .line 33
    return-object p1
.end method

.method public F0(I)V
    .locals 0

    .line 1
    iput p1, p0, LQ0/e;->S:I

    .line 2
    .line 3
    return-void
.end method

.method public G()LQ0/e;
    .locals 1

    .line 1
    iget-object v0, p0, LQ0/e;->N:LQ0/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public G0(I)V
    .locals 0

    .line 1
    iput p1, p0, LQ0/e;->T:I

    .line 2
    .line 3
    return-void
.end method

.method public H(I)LQ0/e;
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, LQ0/e;->B:LQ0/d;

    .line 4
    .line 5
    iget-object v0, p1, LQ0/d;->d:LQ0/d;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object v1, v0, LQ0/d;->d:LQ0/d;

    .line 10
    .line 11
    if-ne v1, p1, :cond_1

    .line 12
    .line 13
    iget-object p1, v0, LQ0/d;->b:LQ0/e;

    .line 14
    .line 15
    return-object p1

    .line 16
    :cond_0
    const/4 v0, 0x1

    .line 17
    if-ne p1, v0, :cond_1

    .line 18
    .line 19
    iget-object p1, p0, LQ0/e;->C:LQ0/d;

    .line 20
    .line 21
    iget-object v0, p1, LQ0/d;->d:LQ0/d;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    iget-object v1, v0, LQ0/d;->d:LQ0/d;

    .line 26
    .line 27
    if-ne v1, p1, :cond_1

    .line 28
    .line 29
    iget-object p1, v0, LQ0/d;->b:LQ0/e;

    .line 30
    .line 31
    return-object p1

    .line 32
    :cond_1
    const/4 p1, 0x0

    .line 33
    return-object p1
.end method

.method public H0(ZZZZ)V
    .locals 3

    .line 1
    iget p1, p0, LQ0/e;->u:I

    .line 2
    .line 3
    const/high16 p2, 0x3f800000    # 1.0f

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    const/4 v1, 0x1

    .line 7
    const/4 v2, -0x1

    .line 8
    if-ne p1, v2, :cond_1

    .line 9
    .line 10
    if-eqz p3, :cond_0

    .line 11
    .line 12
    if-nez p4, :cond_0

    .line 13
    .line 14
    iput v0, p0, LQ0/e;->u:I

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    if-nez p3, :cond_1

    .line 18
    .line 19
    if-eqz p4, :cond_1

    .line 20
    .line 21
    iput v1, p0, LQ0/e;->u:I

    .line 22
    .line 23
    iget p1, p0, LQ0/e;->R:I

    .line 24
    .line 25
    if-ne p1, v2, :cond_1

    .line 26
    .line 27
    iget p1, p0, LQ0/e;->v:F

    .line 28
    .line 29
    div-float p1, p2, p1

    .line 30
    .line 31
    iput p1, p0, LQ0/e;->v:F

    .line 32
    .line 33
    :cond_1
    :goto_0
    iget p1, p0, LQ0/e;->u:I

    .line 34
    .line 35
    if-nez p1, :cond_3

    .line 36
    .line 37
    iget-object p1, p0, LQ0/e;->C:LQ0/d;

    .line 38
    .line 39
    invoke-virtual {p1}, LQ0/d;->j()Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-eqz p1, :cond_2

    .line 44
    .line 45
    iget-object p1, p0, LQ0/e;->E:LQ0/d;

    .line 46
    .line 47
    invoke-virtual {p1}, LQ0/d;->j()Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-nez p1, :cond_3

    .line 52
    .line 53
    :cond_2
    iput v1, p0, LQ0/e;->u:I

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_3
    iget p1, p0, LQ0/e;->u:I

    .line 57
    .line 58
    if-ne p1, v1, :cond_5

    .line 59
    .line 60
    iget-object p1, p0, LQ0/e;->B:LQ0/d;

    .line 61
    .line 62
    invoke-virtual {p1}, LQ0/d;->j()Z

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    if-eqz p1, :cond_4

    .line 67
    .line 68
    iget-object p1, p0, LQ0/e;->D:LQ0/d;

    .line 69
    .line 70
    invoke-virtual {p1}, LQ0/d;->j()Z

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    if-nez p1, :cond_5

    .line 75
    .line 76
    :cond_4
    iput v0, p0, LQ0/e;->u:I

    .line 77
    .line 78
    :cond_5
    :goto_1
    iget p1, p0, LQ0/e;->u:I

    .line 79
    .line 80
    if-ne p1, v2, :cond_8

    .line 81
    .line 82
    iget-object p1, p0, LQ0/e;->C:LQ0/d;

    .line 83
    .line 84
    invoke-virtual {p1}, LQ0/d;->j()Z

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    if-eqz p1, :cond_6

    .line 89
    .line 90
    iget-object p1, p0, LQ0/e;->E:LQ0/d;

    .line 91
    .line 92
    invoke-virtual {p1}, LQ0/d;->j()Z

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    if-eqz p1, :cond_6

    .line 97
    .line 98
    iget-object p1, p0, LQ0/e;->B:LQ0/d;

    .line 99
    .line 100
    invoke-virtual {p1}, LQ0/d;->j()Z

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    if-eqz p1, :cond_6

    .line 105
    .line 106
    iget-object p1, p0, LQ0/e;->D:LQ0/d;

    .line 107
    .line 108
    invoke-virtual {p1}, LQ0/d;->j()Z

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    if-nez p1, :cond_8

    .line 113
    .line 114
    :cond_6
    iget-object p1, p0, LQ0/e;->C:LQ0/d;

    .line 115
    .line 116
    invoke-virtual {p1}, LQ0/d;->j()Z

    .line 117
    .line 118
    .line 119
    move-result p1

    .line 120
    if-eqz p1, :cond_7

    .line 121
    .line 122
    iget-object p1, p0, LQ0/e;->E:LQ0/d;

    .line 123
    .line 124
    invoke-virtual {p1}, LQ0/d;->j()Z

    .line 125
    .line 126
    .line 127
    move-result p1

    .line 128
    if-eqz p1, :cond_7

    .line 129
    .line 130
    iput v0, p0, LQ0/e;->u:I

    .line 131
    .line 132
    goto :goto_2

    .line 133
    :cond_7
    iget-object p1, p0, LQ0/e;->B:LQ0/d;

    .line 134
    .line 135
    invoke-virtual {p1}, LQ0/d;->j()Z

    .line 136
    .line 137
    .line 138
    move-result p1

    .line 139
    if-eqz p1, :cond_8

    .line 140
    .line 141
    iget-object p1, p0, LQ0/e;->D:LQ0/d;

    .line 142
    .line 143
    invoke-virtual {p1}, LQ0/d;->j()Z

    .line 144
    .line 145
    .line 146
    move-result p1

    .line 147
    if-eqz p1, :cond_8

    .line 148
    .line 149
    iget p1, p0, LQ0/e;->v:F

    .line 150
    .line 151
    div-float p1, p2, p1

    .line 152
    .line 153
    iput p1, p0, LQ0/e;->v:F

    .line 154
    .line 155
    iput v1, p0, LQ0/e;->u:I

    .line 156
    .line 157
    :cond_8
    :goto_2
    iget p1, p0, LQ0/e;->u:I

    .line 158
    .line 159
    if-ne p1, v2, :cond_a

    .line 160
    .line 161
    iget p1, p0, LQ0/e;->o:I

    .line 162
    .line 163
    if-lez p1, :cond_9

    .line 164
    .line 165
    iget p3, p0, LQ0/e;->r:I

    .line 166
    .line 167
    if-nez p3, :cond_9

    .line 168
    .line 169
    iput v0, p0, LQ0/e;->u:I

    .line 170
    .line 171
    return-void

    .line 172
    :cond_9
    if-nez p1, :cond_a

    .line 173
    .line 174
    iget p1, p0, LQ0/e;->r:I

    .line 175
    .line 176
    if-lez p1, :cond_a

    .line 177
    .line 178
    iget p1, p0, LQ0/e;->v:F

    .line 179
    .line 180
    div-float/2addr p2, p1

    .line 181
    iput p2, p0, LQ0/e;->v:F

    .line 182
    .line 183
    iput v1, p0, LQ0/e;->u:I

    .line 184
    .line 185
    :cond_a
    return-void
.end method

.method public I()I
    .locals 2

    .line 1
    invoke-virtual {p0}, LQ0/e;->Q()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, LQ0/e;->O:I

    .line 6
    .line 7
    add-int/2addr v0, v1

    .line 8
    return v0
.end method

.method public I0(ZZ)V
    .locals 7

    .line 1
    iget-object v0, p0, LQ0/e;->e:LR0/j;

    .line 2
    .line 3
    invoke-virtual {v0}, LR0/m;->k()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    and-int/2addr p1, v0

    .line 8
    iget-object v0, p0, LQ0/e;->f:LR0/l;

    .line 9
    .line 10
    invoke-virtual {v0}, LR0/m;->k()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    and-int/2addr p2, v0

    .line 15
    iget-object v0, p0, LQ0/e;->e:LR0/j;

    .line 16
    .line 17
    iget-object v1, v0, LR0/m;->h:LR0/f;

    .line 18
    .line 19
    iget v1, v1, LR0/f;->g:I

    .line 20
    .line 21
    iget-object v2, p0, LQ0/e;->f:LR0/l;

    .line 22
    .line 23
    iget-object v3, v2, LR0/m;->h:LR0/f;

    .line 24
    .line 25
    iget v3, v3, LR0/f;->g:I

    .line 26
    .line 27
    iget-object v0, v0, LR0/m;->i:LR0/f;

    .line 28
    .line 29
    iget v0, v0, LR0/f;->g:I

    .line 30
    .line 31
    iget-object v2, v2, LR0/m;->i:LR0/f;

    .line 32
    .line 33
    iget v2, v2, LR0/f;->g:I

    .line 34
    .line 35
    sub-int v4, v0, v1

    .line 36
    .line 37
    sub-int v5, v2, v3

    .line 38
    .line 39
    const/4 v6, 0x0

    .line 40
    if-ltz v4, :cond_0

    .line 41
    .line 42
    if-ltz v5, :cond_0

    .line 43
    .line 44
    const/high16 v4, -0x80000000

    .line 45
    .line 46
    if-eq v1, v4, :cond_0

    .line 47
    .line 48
    const v5, 0x7fffffff

    .line 49
    .line 50
    .line 51
    if-eq v1, v5, :cond_0

    .line 52
    .line 53
    if-eq v3, v4, :cond_0

    .line 54
    .line 55
    if-eq v3, v5, :cond_0

    .line 56
    .line 57
    if-eq v0, v4, :cond_0

    .line 58
    .line 59
    if-eq v0, v5, :cond_0

    .line 60
    .line 61
    if-eq v2, v4, :cond_0

    .line 62
    .line 63
    if-ne v2, v5, :cond_1

    .line 64
    .line 65
    :cond_0
    move v0, v6

    .line 66
    move v1, v0

    .line 67
    move v2, v1

    .line 68
    move v3, v2

    .line 69
    :cond_1
    sub-int/2addr v0, v1

    .line 70
    sub-int/2addr v2, v3

    .line 71
    if-eqz p1, :cond_2

    .line 72
    .line 73
    iput v1, p0, LQ0/e;->S:I

    .line 74
    .line 75
    :cond_2
    if-eqz p2, :cond_3

    .line 76
    .line 77
    iput v3, p0, LQ0/e;->T:I

    .line 78
    .line 79
    :cond_3
    iget v1, p0, LQ0/e;->f0:I

    .line 80
    .line 81
    const/16 v3, 0x8

    .line 82
    .line 83
    if-ne v1, v3, :cond_4

    .line 84
    .line 85
    iput v6, p0, LQ0/e;->O:I

    .line 86
    .line 87
    iput v6, p0, LQ0/e;->P:I

    .line 88
    .line 89
    return-void

    .line 90
    :cond_4
    if-eqz p1, :cond_6

    .line 91
    .line 92
    iget-object p1, p0, LQ0/e;->M:[LQ0/e$b;

    .line 93
    .line 94
    aget-object p1, p1, v6

    .line 95
    .line 96
    sget-object v1, LQ0/e$b;->q:LQ0/e$b;

    .line 97
    .line 98
    if-ne p1, v1, :cond_5

    .line 99
    .line 100
    iget p1, p0, LQ0/e;->O:I

    .line 101
    .line 102
    if-ge v0, p1, :cond_5

    .line 103
    .line 104
    move v0, p1

    .line 105
    :cond_5
    iput v0, p0, LQ0/e;->O:I

    .line 106
    .line 107
    iget p1, p0, LQ0/e;->Z:I

    .line 108
    .line 109
    if-ge v0, p1, :cond_6

    .line 110
    .line 111
    iput p1, p0, LQ0/e;->O:I

    .line 112
    .line 113
    :cond_6
    if-eqz p2, :cond_8

    .line 114
    .line 115
    iget-object p1, p0, LQ0/e;->M:[LQ0/e$b;

    .line 116
    .line 117
    const/4 p2, 0x1

    .line 118
    aget-object p1, p1, p2

    .line 119
    .line 120
    sget-object p2, LQ0/e$b;->q:LQ0/e$b;

    .line 121
    .line 122
    if-ne p1, p2, :cond_7

    .line 123
    .line 124
    iget p1, p0, LQ0/e;->P:I

    .line 125
    .line 126
    if-ge v2, p1, :cond_7

    .line 127
    .line 128
    move v2, p1

    .line 129
    :cond_7
    iput v2, p0, LQ0/e;->P:I

    .line 130
    .line 131
    iget p1, p0, LQ0/e;->a0:I

    .line 132
    .line 133
    if-ge v2, p1, :cond_8

    .line 134
    .line 135
    iput p1, p0, LQ0/e;->P:I

    .line 136
    .line 137
    :cond_8
    return-void
.end method

.method public J(I)LR0/m;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, LQ0/e;->e:LR0/j;

    .line 4
    .line 5
    return-object p1

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    if-ne p1, v0, :cond_1

    .line 8
    .line 9
    iget-object p1, p0, LQ0/e;->f:LR0/l;

    .line 10
    .line 11
    return-object p1

    .line 12
    :cond_1
    const/4 p1, 0x0

    .line 13
    return-object p1
.end method

.method public J0(LP0/d;)V
    .locals 6

    .line 1
    iget-object v0, p0, LQ0/e;->B:LQ0/d;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, LP0/d;->x(Ljava/lang/Object;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, LQ0/e;->C:LQ0/d;

    .line 8
    .line 9
    invoke-virtual {p1, v1}, LP0/d;->x(Ljava/lang/Object;)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    iget-object v2, p0, LQ0/e;->D:LQ0/d;

    .line 14
    .line 15
    invoke-virtual {p1, v2}, LP0/d;->x(Ljava/lang/Object;)I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    iget-object v3, p0, LQ0/e;->E:LQ0/d;

    .line 20
    .line 21
    invoke-virtual {p1, v3}, LP0/d;->x(Ljava/lang/Object;)I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    iget-object v3, p0, LQ0/e;->e:LR0/j;

    .line 26
    .line 27
    iget-object v4, v3, LR0/m;->h:LR0/f;

    .line 28
    .line 29
    iget-boolean v5, v4, LR0/f;->j:Z

    .line 30
    .line 31
    if-eqz v5, :cond_0

    .line 32
    .line 33
    iget-object v3, v3, LR0/m;->i:LR0/f;

    .line 34
    .line 35
    iget-boolean v5, v3, LR0/f;->j:Z

    .line 36
    .line 37
    if-eqz v5, :cond_0

    .line 38
    .line 39
    iget v0, v4, LR0/f;->g:I

    .line 40
    .line 41
    iget v2, v3, LR0/f;->g:I

    .line 42
    .line 43
    :cond_0
    iget-object v3, p0, LQ0/e;->f:LR0/l;

    .line 44
    .line 45
    iget-object v4, v3, LR0/m;->h:LR0/f;

    .line 46
    .line 47
    iget-boolean v5, v4, LR0/f;->j:Z

    .line 48
    .line 49
    if-eqz v5, :cond_1

    .line 50
    .line 51
    iget-object v3, v3, LR0/m;->i:LR0/f;

    .line 52
    .line 53
    iget-boolean v5, v3, LR0/f;->j:Z

    .line 54
    .line 55
    if-eqz v5, :cond_1

    .line 56
    .line 57
    iget v1, v4, LR0/f;->g:I

    .line 58
    .line 59
    iget p1, v3, LR0/f;->g:I

    .line 60
    .line 61
    :cond_1
    sub-int v3, v2, v0

    .line 62
    .line 63
    sub-int v4, p1, v1

    .line 64
    .line 65
    if-ltz v3, :cond_2

    .line 66
    .line 67
    if-ltz v4, :cond_2

    .line 68
    .line 69
    const/high16 v3, -0x80000000

    .line 70
    .line 71
    if-eq v0, v3, :cond_2

    .line 72
    .line 73
    const v4, 0x7fffffff

    .line 74
    .line 75
    .line 76
    if-eq v0, v4, :cond_2

    .line 77
    .line 78
    if-eq v1, v3, :cond_2

    .line 79
    .line 80
    if-eq v1, v4, :cond_2

    .line 81
    .line 82
    if-eq v2, v3, :cond_2

    .line 83
    .line 84
    if-eq v2, v4, :cond_2

    .line 85
    .line 86
    if-eq p1, v3, :cond_2

    .line 87
    .line 88
    if-ne p1, v4, :cond_3

    .line 89
    .line 90
    :cond_2
    const/4 v0, 0x0

    .line 91
    move p1, v0

    .line 92
    move v1, p1

    .line 93
    move v2, v1

    .line 94
    :cond_3
    invoke-virtual {p0, v0, v1, v2, p1}, LQ0/e;->f0(IIII)V

    .line 95
    .line 96
    .line 97
    return-void
.end method

.method public K()F
    .locals 1

    .line 1
    iget v0, p0, LQ0/e;->c0:F

    .line 2
    .line 3
    return v0
.end method

.method public L()I
    .locals 1

    .line 1
    iget v0, p0, LQ0/e;->n0:I

    .line 2
    .line 3
    return v0
.end method

.method public M()LQ0/e$b;
    .locals 2

    .line 1
    iget-object v0, p0, LQ0/e;->M:[LQ0/e$b;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    aget-object v0, v0, v1

    .line 5
    .line 6
    return-object v0
.end method

.method public N()I
    .locals 2

    .line 1
    iget-object v0, p0, LQ0/e;->B:LQ0/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LQ0/e;->C:LQ0/d;

    .line 6
    .line 7
    iget v0, v0, LQ0/d;->e:I

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    iget-object v1, p0, LQ0/e;->D:LQ0/d;

    .line 12
    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    iget-object v1, p0, LQ0/e;->E:LQ0/d;

    .line 16
    .line 17
    iget v1, v1, LQ0/d;->e:I

    .line 18
    .line 19
    add-int/2addr v0, v1

    .line 20
    :cond_1
    return v0
.end method

.method public O()I
    .locals 1

    .line 1
    iget v0, p0, LQ0/e;->f0:I

    .line 2
    .line 3
    return v0
.end method

.method public P()I
    .locals 2

    .line 1
    iget v0, p0, LQ0/e;->f0:I

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    return v0

    .line 9
    :cond_0
    iget v0, p0, LQ0/e;->O:I

    .line 10
    .line 11
    return v0
.end method

.method public Q()I
    .locals 2

    .line 1
    iget-object v0, p0, LQ0/e;->N:LQ0/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    instance-of v1, v0, LQ0/f;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, LQ0/f;

    .line 10
    .line 11
    iget v0, v0, LQ0/f;->C0:I

    .line 12
    .line 13
    iget v1, p0, LQ0/e;->S:I

    .line 14
    .line 15
    add-int/2addr v0, v1

    .line 16
    return v0

    .line 17
    :cond_0
    iget v0, p0, LQ0/e;->S:I

    .line 18
    .line 19
    return v0
.end method

.method public R()I
    .locals 2

    .line 1
    iget-object v0, p0, LQ0/e;->N:LQ0/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    instance-of v1, v0, LQ0/f;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, LQ0/f;

    .line 10
    .line 11
    iget v0, v0, LQ0/f;->D0:I

    .line 12
    .line 13
    iget v1, p0, LQ0/e;->T:I

    .line 14
    .line 15
    add-int/2addr v0, v1

    .line 16
    return v0

    .line 17
    :cond_0
    iget v0, p0, LQ0/e;->T:I

    .line 18
    .line 19
    return v0
.end method

.method public S()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LQ0/e;->y:Z

    .line 2
    .line 3
    return v0
.end method

.method public T(LQ0/d$b;LQ0/e;LQ0/d$b;II)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p2, p3}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    const/4 p3, 0x1

    .line 10
    invoke-virtual {p1, p2, p4, p5, p3}, LQ0/d;->b(LQ0/d;IIZ)Z

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public V()Z
    .locals 2

    .line 1
    iget-object v0, p0, LQ0/e;->B:LQ0/d;

    .line 2
    .line 3
    iget-object v1, v0, LQ0/d;->d:LQ0/d;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v1, v1, LQ0/d;->d:LQ0/d;

    .line 8
    .line 9
    if-eq v1, v0, :cond_1

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, LQ0/e;->D:LQ0/d;

    .line 12
    .line 13
    iget-object v1, v0, LQ0/d;->d:LQ0/d;

    .line 14
    .line 15
    if-eqz v1, :cond_2

    .line 16
    .line 17
    iget-object v1, v1, LQ0/d;->d:LQ0/d;

    .line 18
    .line 19
    if-ne v1, v0, :cond_2

    .line 20
    .line 21
    :cond_1
    const/4 v0, 0x1

    .line 22
    return v0

    .line 23
    :cond_2
    const/4 v0, 0x0

    .line 24
    return v0
.end method

.method public W()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LQ0/e;->z:Z

    .line 2
    .line 3
    return v0
.end method

.method public X()Z
    .locals 2

    .line 1
    iget-object v0, p0, LQ0/e;->C:LQ0/d;

    .line 2
    .line 3
    iget-object v1, v0, LQ0/d;->d:LQ0/d;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v1, v1, LQ0/d;->d:LQ0/d;

    .line 8
    .line 9
    if-eq v1, v0, :cond_1

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, LQ0/e;->E:LQ0/d;

    .line 12
    .line 13
    iget-object v1, v0, LQ0/d;->d:LQ0/d;

    .line 14
    .line 15
    if-eqz v1, :cond_2

    .line 16
    .line 17
    iget-object v1, v1, LQ0/d;->d:LQ0/d;

    .line 18
    .line 19
    if-ne v1, v0, :cond_2

    .line 20
    .line 21
    :cond_1
    const/4 v0, 0x1

    .line 22
    return v0

    .line 23
    :cond_2
    const/4 v0, 0x0

    .line 24
    return v0
.end method

.method public Y()V
    .locals 6

    .line 1
    iget-object v0, p0, LQ0/e;->B:LQ0/d;

    .line 2
    .line 3
    invoke-virtual {v0}, LQ0/d;->l()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LQ0/e;->C:LQ0/d;

    .line 7
    .line 8
    invoke-virtual {v0}, LQ0/d;->l()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LQ0/e;->D:LQ0/d;

    .line 12
    .line 13
    invoke-virtual {v0}, LQ0/d;->l()V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, LQ0/e;->E:LQ0/d;

    .line 17
    .line 18
    invoke-virtual {v0}, LQ0/d;->l()V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, LQ0/e;->F:LQ0/d;

    .line 22
    .line 23
    invoke-virtual {v0}, LQ0/d;->l()V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, LQ0/e;->G:LQ0/d;

    .line 27
    .line 28
    invoke-virtual {v0}, LQ0/d;->l()V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, LQ0/e;->H:LQ0/d;

    .line 32
    .line 33
    invoke-virtual {v0}, LQ0/d;->l()V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, LQ0/e;->I:LQ0/d;

    .line 37
    .line 38
    invoke-virtual {v0}, LQ0/d;->l()V

    .line 39
    .line 40
    .line 41
    const/4 v0, 0x0

    .line 42
    iput-object v0, p0, LQ0/e;->N:LQ0/e;

    .line 43
    .line 44
    const/4 v1, 0x0

    .line 45
    iput v1, p0, LQ0/e;->x:F

    .line 46
    .line 47
    const/4 v2, 0x0

    .line 48
    iput v2, p0, LQ0/e;->O:I

    .line 49
    .line 50
    iput v2, p0, LQ0/e;->P:I

    .line 51
    .line 52
    iput v1, p0, LQ0/e;->Q:F

    .line 53
    .line 54
    const/4 v1, -0x1

    .line 55
    iput v1, p0, LQ0/e;->R:I

    .line 56
    .line 57
    iput v2, p0, LQ0/e;->S:I

    .line 58
    .line 59
    iput v2, p0, LQ0/e;->T:I

    .line 60
    .line 61
    iput v2, p0, LQ0/e;->W:I

    .line 62
    .line 63
    iput v2, p0, LQ0/e;->X:I

    .line 64
    .line 65
    iput v2, p0, LQ0/e;->Y:I

    .line 66
    .line 67
    iput v2, p0, LQ0/e;->Z:I

    .line 68
    .line 69
    iput v2, p0, LQ0/e;->a0:I

    .line 70
    .line 71
    sget v3, LQ0/e;->v0:F

    .line 72
    .line 73
    iput v3, p0, LQ0/e;->b0:F

    .line 74
    .line 75
    iput v3, p0, LQ0/e;->c0:F

    .line 76
    .line 77
    iget-object v3, p0, LQ0/e;->M:[LQ0/e$b;

    .line 78
    .line 79
    sget-object v4, LQ0/e$b;->q:LQ0/e$b;

    .line 80
    .line 81
    aput-object v4, v3, v2

    .line 82
    .line 83
    const/4 v5, 0x1

    .line 84
    aput-object v4, v3, v5

    .line 85
    .line 86
    iput-object v0, p0, LQ0/e;->d0:Ljava/lang/Object;

    .line 87
    .line 88
    iput v2, p0, LQ0/e;->e0:I

    .line 89
    .line 90
    iput v2, p0, LQ0/e;->f0:I

    .line 91
    .line 92
    iput-object v0, p0, LQ0/e;->h0:Ljava/lang/String;

    .line 93
    .line 94
    iput-boolean v2, p0, LQ0/e;->i0:Z

    .line 95
    .line 96
    iput-boolean v2, p0, LQ0/e;->j0:Z

    .line 97
    .line 98
    iput v2, p0, LQ0/e;->m0:I

    .line 99
    .line 100
    iput v2, p0, LQ0/e;->n0:I

    .line 101
    .line 102
    iput-boolean v2, p0, LQ0/e;->o0:Z

    .line 103
    .line 104
    iput-boolean v2, p0, LQ0/e;->p0:Z

    .line 105
    .line 106
    iget-object v0, p0, LQ0/e;->q0:[F

    .line 107
    .line 108
    const/high16 v3, -0x40800000    # -1.0f

    .line 109
    .line 110
    aput v3, v0, v2

    .line 111
    .line 112
    aput v3, v0, v5

    .line 113
    .line 114
    iput v1, p0, LQ0/e;->j:I

    .line 115
    .line 116
    iput v1, p0, LQ0/e;->k:I

    .line 117
    .line 118
    iget-object v0, p0, LQ0/e;->w:[I

    .line 119
    .line 120
    const v3, 0x7fffffff

    .line 121
    .line 122
    .line 123
    aput v3, v0, v2

    .line 124
    .line 125
    aput v3, v0, v5

    .line 126
    .line 127
    iput v2, p0, LQ0/e;->l:I

    .line 128
    .line 129
    iput v2, p0, LQ0/e;->m:I

    .line 130
    .line 131
    const/high16 v0, 0x3f800000    # 1.0f

    .line 132
    .line 133
    iput v0, p0, LQ0/e;->q:F

    .line 134
    .line 135
    iput v0, p0, LQ0/e;->t:F

    .line 136
    .line 137
    iput v3, p0, LQ0/e;->p:I

    .line 138
    .line 139
    iput v3, p0, LQ0/e;->s:I

    .line 140
    .line 141
    iput v2, p0, LQ0/e;->o:I

    .line 142
    .line 143
    iput v2, p0, LQ0/e;->r:I

    .line 144
    .line 145
    iput-boolean v2, p0, LQ0/e;->i:Z

    .line 146
    .line 147
    iput v1, p0, LQ0/e;->u:I

    .line 148
    .line 149
    iput v0, p0, LQ0/e;->v:F

    .line 150
    .line 151
    iput-boolean v2, p0, LQ0/e;->k0:Z

    .line 152
    .line 153
    iput-boolean v2, p0, LQ0/e;->l0:Z

    .line 154
    .line 155
    iget-object v0, p0, LQ0/e;->g:[Z

    .line 156
    .line 157
    aput-boolean v5, v0, v2

    .line 158
    .line 159
    aput-boolean v5, v0, v5

    .line 160
    .line 161
    iput-boolean v2, p0, LQ0/e;->A:Z

    .line 162
    .line 163
    iget-object v0, p0, LQ0/e;->L:[Z

    .line 164
    .line 165
    aput-boolean v2, v0, v2

    .line 166
    .line 167
    aput-boolean v2, v0, v5

    .line 168
    .line 169
    return-void
.end method

.method public Z()V
    .locals 3

    .line 1
    invoke-virtual {p0}, LQ0/e;->G()LQ0/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    instance-of v0, v0, LQ0/f;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, LQ0/e;->G()LQ0/e;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, LQ0/f;

    .line 16
    .line 17
    invoke-virtual {v0}, LQ0/f;->W0()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_0
    iget-object v0, p0, LQ0/e;->K:Ljava/util/ArrayList;

    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    const/4 v1, 0x0

    .line 31
    :goto_0
    if-ge v1, v0, :cond_1

    .line 32
    .line 33
    iget-object v2, p0, LQ0/e;->K:Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    check-cast v2, LQ0/d;

    .line 40
    .line 41
    invoke-virtual {v2}, LQ0/d;->l()V

    .line 42
    .line 43
    .line 44
    add-int/lit8 v1, v1, 0x1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    :goto_1
    return-void
.end method

.method public a0(LP0/c;)V
    .locals 1

    .line 1
    iget-object v0, p0, LQ0/e;->B:LQ0/d;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LQ0/d;->m(LP0/c;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LQ0/e;->C:LQ0/d;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, LQ0/d;->m(LP0/c;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LQ0/e;->D:LQ0/d;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, LQ0/d;->m(LP0/c;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, LQ0/e;->E:LQ0/d;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, LQ0/d;->m(LP0/c;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, LQ0/e;->F:LQ0/d;

    .line 22
    .line 23
    invoke-virtual {v0, p1}, LQ0/d;->m(LP0/c;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, LQ0/e;->I:LQ0/d;

    .line 27
    .line 28
    invoke-virtual {v0, p1}, LQ0/d;->m(LP0/c;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, LQ0/e;->G:LQ0/d;

    .line 32
    .line 33
    invoke-virtual {v0, p1}, LQ0/d;->m(LP0/c;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, LQ0/e;->H:LQ0/d;

    .line 37
    .line 38
    invoke-virtual {v0, p1}, LQ0/d;->m(LP0/c;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public b0(I)V
    .locals 0

    .line 1
    iput p1, p0, LQ0/e;->Y:I

    .line 2
    .line 3
    if-lez p1, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 p1, 0x0

    .line 8
    :goto_0
    iput-boolean p1, p0, LQ0/e;->y:Z

    .line 9
    .line 10
    return-void
.end method

.method public c0(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LQ0/e;->d0:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public d0(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LQ0/e;->g0:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method e()Z
    .locals 1

    .line 1
    instance-of v0, p0, LQ0/l;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    instance-of v0, p0, LQ0/h;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0

    .line 12
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 13
    return v0
.end method

.method public e0(Ljava/lang/String;)V
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_8

    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    goto/16 :goto_2

    .line 11
    .line 12
    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const/16 v2, 0x2c

    .line 17
    .line 18
    invoke-virtual {p1, v2}, Ljava/lang/String;->indexOf(I)I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    const/4 v3, 0x0

    .line 23
    const/4 v4, 0x1

    .line 24
    const/4 v5, -0x1

    .line 25
    if-lez v2, :cond_3

    .line 26
    .line 27
    add-int/lit8 v6, v1, -0x1

    .line 28
    .line 29
    if-ge v2, v6, :cond_3

    .line 30
    .line 31
    invoke-virtual {p1, v3, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v6

    .line 35
    const-string v7, "W"

    .line 36
    .line 37
    invoke-virtual {v6, v7}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 38
    .line 39
    .line 40
    move-result v7

    .line 41
    if-eqz v7, :cond_1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    const-string v3, "H"

    .line 45
    .line 46
    invoke-virtual {v6, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-eqz v3, :cond_2

    .line 51
    .line 52
    move v3, v4

    .line 53
    goto :goto_0

    .line 54
    :cond_2
    move v3, v5

    .line 55
    :goto_0
    add-int/2addr v2, v4

    .line 56
    move v5, v3

    .line 57
    move v3, v2

    .line 58
    :cond_3
    const/16 v2, 0x3a

    .line 59
    .line 60
    invoke-virtual {p1, v2}, Ljava/lang/String;->indexOf(I)I

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    if-ltz v2, :cond_5

    .line 65
    .line 66
    sub-int/2addr v1, v4

    .line 67
    if-ge v2, v1, :cond_5

    .line 68
    .line 69
    invoke-virtual {p1, v3, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    add-int/2addr v2, v4

    .line 74
    invoke-virtual {p1, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 79
    .line 80
    .line 81
    move-result v2

    .line 82
    if-lez v2, :cond_6

    .line 83
    .line 84
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 85
    .line 86
    .line 87
    move-result v2

    .line 88
    if-lez v2, :cond_6

    .line 89
    .line 90
    :try_start_0
    invoke-static {v1}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    invoke-static {p1}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 95
    .line 96
    .line 97
    move-result p1

    .line 98
    cmpl-float v2, v1, v0

    .line 99
    .line 100
    if-lez v2, :cond_6

    .line 101
    .line 102
    cmpl-float v2, p1, v0

    .line 103
    .line 104
    if-lez v2, :cond_6

    .line 105
    .line 106
    if-ne v5, v4, :cond_4

    .line 107
    .line 108
    div-float/2addr p1, v1

    .line 109
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 110
    .line 111
    .line 112
    move-result p1

    .line 113
    goto :goto_1

    .line 114
    :cond_4
    div-float/2addr v1, p1

    .line 115
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 116
    .line 117
    .line 118
    move-result p1
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 119
    goto :goto_1

    .line 120
    :cond_5
    invoke-virtual {p1, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 125
    .line 126
    .line 127
    move-result v1

    .line 128
    if-lez v1, :cond_6

    .line 129
    .line 130
    :try_start_1
    invoke-static {p1}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 131
    .line 132
    .line 133
    move-result p1
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_0

    .line 134
    goto :goto_1

    .line 135
    :catch_0
    :cond_6
    move p1, v0

    .line 136
    :goto_1
    cmpl-float v0, p1, v0

    .line 137
    .line 138
    if-lez v0, :cond_7

    .line 139
    .line 140
    iput p1, p0, LQ0/e;->Q:F

    .line 141
    .line 142
    iput v5, p0, LQ0/e;->R:I

    .line 143
    .line 144
    :cond_7
    return-void

    .line 145
    :cond_8
    :goto_2
    iput v0, p0, LQ0/e;->Q:F

    .line 146
    .line 147
    return-void
.end method

.method public f(LP0/d;)V
    .locals 45

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    .line 1
    iget-object v2, v0, LQ0/e;->B:LQ0/d;

    invoke-virtual {v1, v2}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    move-result-object v2

    .line 2
    iget-object v3, v0, LQ0/e;->D:LQ0/d;

    invoke-virtual {v1, v3}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    move-result-object v3

    .line 3
    iget-object v4, v0, LQ0/e;->C:LQ0/d;

    invoke-virtual {v1, v4}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    move-result-object v4

    .line 4
    iget-object v5, v0, LQ0/e;->E:LQ0/d;

    invoke-virtual {v1, v5}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    move-result-object v5

    .line 5
    iget-object v6, v0, LQ0/e;->F:LQ0/d;

    invoke-virtual {v1, v6}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    move-result-object v6

    .line 6
    sget-boolean v7, LP0/d;->r:Z

    .line 7
    iget-object v7, v0, LQ0/e;->e:LR0/j;

    iget-object v8, v7, LR0/m;->h:LR0/f;

    iget-boolean v9, v8, LR0/f;->j:Z

    const/16 v10, 0x8

    const/4 v11, 0x1

    const/4 v12, 0x0

    if-eqz v9, :cond_4

    iget-object v7, v7, LR0/m;->i:LR0/f;

    iget-boolean v7, v7, LR0/f;->j:Z

    if-eqz v7, :cond_4

    iget-object v7, v0, LQ0/e;->f:LR0/l;

    iget-object v9, v7, LR0/m;->h:LR0/f;

    iget-boolean v9, v9, LR0/f;->j:Z

    if-eqz v9, :cond_4

    iget-object v7, v7, LR0/m;->i:LR0/f;

    iget-boolean v7, v7, LR0/f;->j:Z

    if-eqz v7, :cond_4

    .line 8
    iget v7, v8, LR0/f;->g:I

    invoke-virtual {v1, v2, v7}, LP0/d;->f(LP0/i;I)V

    .line 9
    iget-object v2, v0, LQ0/e;->e:LR0/j;

    iget-object v2, v2, LR0/m;->i:LR0/f;

    iget v2, v2, LR0/f;->g:I

    invoke-virtual {v1, v3, v2}, LP0/d;->f(LP0/i;I)V

    .line 10
    iget-object v2, v0, LQ0/e;->f:LR0/l;

    iget-object v2, v2, LR0/m;->h:LR0/f;

    iget v2, v2, LR0/f;->g:I

    invoke-virtual {v1, v4, v2}, LP0/d;->f(LP0/i;I)V

    .line 11
    iget-object v2, v0, LQ0/e;->f:LR0/l;

    iget-object v2, v2, LR0/m;->i:LR0/f;

    iget v2, v2, LR0/f;->g:I

    invoke-virtual {v1, v5, v2}, LP0/d;->f(LP0/i;I)V

    .line 12
    iget-object v2, v0, LQ0/e;->f:LR0/l;

    iget-object v2, v2, LR0/l;->k:LR0/f;

    iget v2, v2, LR0/f;->g:I

    invoke-virtual {v1, v6, v2}, LP0/d;->f(LP0/i;I)V

    .line 13
    iget-object v2, v0, LQ0/e;->N:LQ0/e;

    if-eqz v2, :cond_3

    if-eqz v2, :cond_0

    .line 14
    iget-object v4, v2, LQ0/e;->M:[LQ0/e$b;

    aget-object v4, v4, v12

    sget-object v6, LQ0/e$b;->r:LQ0/e$b;

    if-ne v4, v6, :cond_0

    move v4, v11

    goto :goto_0

    :cond_0
    move v4, v12

    :goto_0
    if-eqz v2, :cond_1

    .line 15
    iget-object v2, v2, LQ0/e;->M:[LQ0/e$b;

    aget-object v2, v2, v11

    sget-object v6, LQ0/e$b;->r:LQ0/e$b;

    if-ne v2, v6, :cond_1

    move v2, v11

    goto :goto_1

    :cond_1
    move v2, v12

    :goto_1
    if-eqz v4, :cond_2

    .line 16
    iget-object v4, v0, LQ0/e;->g:[Z

    aget-boolean v4, v4, v12

    if-eqz v4, :cond_2

    invoke-virtual {v0}, LQ0/e;->V()Z

    move-result v4

    if-nez v4, :cond_2

    .line 17
    iget-object v4, v0, LQ0/e;->N:LQ0/e;

    iget-object v4, v4, LQ0/e;->D:LQ0/d;

    invoke-virtual {v1, v4}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    move-result-object v4

    .line 18
    invoke-virtual {v1, v4, v3, v12, v10}, LP0/d;->h(LP0/i;LP0/i;II)V

    :cond_2
    if-eqz v2, :cond_3

    .line 19
    iget-object v2, v0, LQ0/e;->g:[Z

    aget-boolean v2, v2, v11

    if-eqz v2, :cond_3

    invoke-virtual {v0}, LQ0/e;->X()Z

    move-result v2

    if-nez v2, :cond_3

    .line 20
    iget-object v2, v0, LQ0/e;->N:LQ0/e;

    iget-object v2, v2, LQ0/e;->E:LQ0/d;

    invoke-virtual {v1, v2}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    move-result-object v2

    .line 21
    invoke-virtual {v1, v2, v5, v12, v10}, LP0/d;->h(LP0/i;LP0/i;II)V

    return-void

    :cond_3
    move-object v7, v0

    goto/16 :goto_27

    .line 22
    :cond_4
    iget-object v7, v0, LQ0/e;->N:LQ0/e;

    if-eqz v7, :cond_b

    if-eqz v7, :cond_5

    .line 23
    iget-object v8, v7, LQ0/e;->M:[LQ0/e$b;

    aget-object v8, v8, v12

    sget-object v9, LQ0/e$b;->r:LQ0/e$b;

    if-ne v8, v9, :cond_5

    move v8, v11

    goto :goto_2

    :cond_5
    move v8, v12

    :goto_2
    if-eqz v7, :cond_6

    .line 24
    iget-object v7, v7, LQ0/e;->M:[LQ0/e$b;

    aget-object v7, v7, v11

    sget-object v9, LQ0/e$b;->r:LQ0/e$b;

    if-ne v7, v9, :cond_6

    move v7, v11

    goto :goto_3

    :cond_6
    move v7, v12

    .line 25
    :goto_3
    invoke-direct {v0, v12}, LQ0/e;->U(I)Z

    move-result v9

    if-eqz v9, :cond_7

    .line 26
    iget-object v9, v0, LQ0/e;->N:LQ0/e;

    check-cast v9, LQ0/f;

    invoke-virtual {v9, v0, v12}, LQ0/f;->N0(LQ0/e;I)V

    move v9, v11

    goto :goto_4

    .line 27
    :cond_7
    invoke-virtual {v0}, LQ0/e;->V()Z

    move-result v9

    .line 28
    :goto_4
    invoke-direct {v0, v11}, LQ0/e;->U(I)Z

    move-result v13

    if-eqz v13, :cond_8

    .line 29
    iget-object v13, v0, LQ0/e;->N:LQ0/e;

    check-cast v13, LQ0/f;

    invoke-virtual {v13, v0, v11}, LQ0/f;->N0(LQ0/e;I)V

    move v13, v11

    goto :goto_5

    .line 30
    :cond_8
    invoke-virtual {v0}, LQ0/e;->X()Z

    move-result v13

    :goto_5
    if-nez v9, :cond_9

    if-eqz v8, :cond_9

    .line 31
    iget v14, v0, LQ0/e;->f0:I

    if-eq v14, v10, :cond_9

    iget-object v14, v0, LQ0/e;->B:LQ0/d;

    iget-object v14, v14, LQ0/d;->d:LQ0/d;

    if-nez v14, :cond_9

    iget-object v14, v0, LQ0/e;->D:LQ0/d;

    iget-object v14, v14, LQ0/d;->d:LQ0/d;

    if-nez v14, :cond_9

    .line 32
    iget-object v14, v0, LQ0/e;->N:LQ0/e;

    iget-object v14, v14, LQ0/e;->D:LQ0/d;

    invoke-virtual {v1, v14}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    move-result-object v14

    .line 33
    invoke-virtual {v1, v14, v3, v12, v11}, LP0/d;->h(LP0/i;LP0/i;II)V

    :cond_9
    if-nez v13, :cond_a

    if-eqz v7, :cond_a

    .line 34
    iget v14, v0, LQ0/e;->f0:I

    if-eq v14, v10, :cond_a

    iget-object v14, v0, LQ0/e;->C:LQ0/d;

    iget-object v14, v14, LQ0/d;->d:LQ0/d;

    if-nez v14, :cond_a

    iget-object v14, v0, LQ0/e;->E:LQ0/d;

    iget-object v14, v14, LQ0/d;->d:LQ0/d;

    if-nez v14, :cond_a

    iget-object v14, v0, LQ0/e;->F:LQ0/d;

    if-nez v14, :cond_a

    .line 35
    iget-object v14, v0, LQ0/e;->N:LQ0/e;

    iget-object v14, v14, LQ0/e;->E:LQ0/d;

    invoke-virtual {v1, v14}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    move-result-object v14

    .line 36
    invoke-virtual {v1, v14, v5, v12, v11}, LP0/d;->h(LP0/i;LP0/i;II)V

    :cond_a
    move/from16 v18, v9

    move/from16 v19, v13

    goto :goto_6

    :cond_b
    move v7, v12

    move v8, v7

    move/from16 v18, v8

    move/from16 v19, v18

    .line 37
    :goto_6
    iget v9, v0, LQ0/e;->O:I

    .line 38
    iget v13, v0, LQ0/e;->Z:I

    if-ge v9, v13, :cond_c

    goto :goto_7

    :cond_c
    move v13, v9

    .line 39
    :goto_7
    iget v14, v0, LQ0/e;->P:I

    .line 40
    iget v15, v0, LQ0/e;->a0:I

    if-ge v14, v15, :cond_d

    :goto_8
    move/from16 v16, v11

    goto :goto_9

    :cond_d
    move v15, v14

    goto :goto_8

    .line 41
    :goto_9
    iget-object v11, v0, LQ0/e;->M:[LQ0/e$b;

    move/from16 v17, v12

    aget-object v12, v11, v17

    sget-object v10, LQ0/e$b;->s:LQ0/e$b;

    move-object/from16 v21, v4

    if-eq v12, v10, :cond_e

    move/from16 v4, v16

    goto :goto_a

    :cond_e
    move/from16 v4, v17

    .line 42
    :goto_a
    aget-object v11, v11, v16

    move-object/from16 v22, v5

    if-eq v11, v10, :cond_f

    move/from16 v5, v16

    :goto_b
    move-object/from16 v23, v6

    goto :goto_c

    :cond_f
    move/from16 v5, v17

    goto :goto_b

    .line 43
    :goto_c
    iget v6, v0, LQ0/e;->R:I

    iput v6, v0, LQ0/e;->u:I

    move/from16 v24, v13

    .line 44
    iget v13, v0, LQ0/e;->Q:F

    iput v13, v0, LQ0/e;->v:F

    move/from16 v25, v13

    .line 45
    iget v13, v0, LQ0/e;->l:I

    move/from16 v26, v13

    .line 46
    iget v13, v0, LQ0/e;->m:I

    const/16 v27, 0x0

    cmpl-float v27, v25, v27

    move/from16 v28, v13

    if-lez v27, :cond_1a

    .line 47
    iget v13, v0, LQ0/e;->f0:I

    move/from16 v29, v15

    const/16 v15, 0x8

    if-eq v13, v15, :cond_19

    const/4 v13, 0x3

    if-ne v12, v10, :cond_10

    if-nez v26, :cond_10

    move v15, v13

    goto :goto_d

    :cond_10
    move/from16 v15, v26

    :goto_d
    if-ne v11, v10, :cond_11

    if-nez v28, :cond_11

    move/from16 v30, v13

    goto :goto_e

    :cond_11
    move/from16 v30, v28

    :goto_e
    if-ne v12, v10, :cond_12

    if-ne v11, v10, :cond_12

    if-ne v15, v13, :cond_12

    move-object/from16 v31, v3

    move/from16 v3, v30

    if-ne v3, v13, :cond_13

    .line 48
    invoke-virtual {v0, v8, v7, v4, v5}, LQ0/e;->H0(ZZZZ)V

    goto :goto_10

    :cond_12
    move-object/from16 v31, v3

    move/from16 v3, v30

    :cond_13
    const/4 v4, 0x4

    if-ne v12, v10, :cond_15

    if-ne v15, v13, :cond_15

    move/from16 v5, v17

    .line 49
    iput v5, v0, LQ0/e;->u:I

    int-to-float v5, v14

    mul-float v13, v25, v5

    float-to-int v13, v13

    move/from16 v24, v13

    if-eq v11, v10, :cond_14

    move v13, v4

    move-object/from16 v4, v22

    move/from16 v22, v3

    :goto_f
    const/4 v3, 0x0

    goto :goto_13

    :cond_14
    move v13, v15

    move-object/from16 v4, v22

    move/from16 v22, v3

    move/from16 v3, v16

    goto :goto_13

    :cond_15
    if-ne v11, v10, :cond_18

    if-ne v3, v13, :cond_18

    move/from16 v5, v16

    .line 50
    iput v5, v0, LQ0/e;->u:I

    const/4 v5, -0x1

    if-ne v6, v5, :cond_16

    const/high16 v5, 0x3f800000    # 1.0f

    div-float v5, v5, v25

    .line 51
    iput v5, v0, LQ0/e;->v:F

    .line 52
    :cond_16
    iget v5, v0, LQ0/e;->v:F

    int-to-float v6, v9

    mul-float/2addr v5, v6

    float-to-int v5, v5

    if-eq v12, v10, :cond_17

    move-object/from16 v3, v22

    move/from16 v22, v4

    move-object v4, v3

    move/from16 v29, v5

    move v13, v15

    goto :goto_f

    :cond_17
    move/from16 v29, v5

    :cond_18
    :goto_10
    move v13, v15

    move-object/from16 v4, v22

    move/from16 v22, v3

    const/4 v3, 0x1

    goto :goto_13

    :cond_19
    :goto_11
    move-object/from16 v31, v3

    goto :goto_12

    :cond_1a
    move/from16 v29, v15

    goto :goto_11

    :goto_12
    move-object/from16 v4, v22

    move/from16 v13, v26

    move/from16 v22, v28

    goto :goto_f

    .line 53
    :goto_13
    iget-object v5, v0, LQ0/e;->n:[I

    const/16 v17, 0x0

    aput v13, v5, v17

    const/16 v16, 0x1

    .line 54
    aput v22, v5, v16

    .line 55
    iput-boolean v3, v0, LQ0/e;->i:Z

    if-eqz v3, :cond_1c

    .line 56
    iget v5, v0, LQ0/e;->u:I

    const/4 v6, -0x1

    if-eqz v5, :cond_1b

    if-ne v5, v6, :cond_1d

    :cond_1b
    const/4 v5, 0x1

    goto :goto_14

    :cond_1c
    const/4 v6, -0x1

    :cond_1d
    const/4 v5, 0x0

    .line 57
    :goto_14
    iget-object v9, v0, LQ0/e;->M:[LQ0/e$b;

    const/16 v17, 0x0

    aget-object v9, v9, v17

    sget-object v10, LQ0/e$b;->r:LQ0/e$b;

    if-ne v9, v10, :cond_1e

    instance-of v9, v0, LQ0/f;

    if-eqz v9, :cond_1e

    const/4 v9, 0x1

    goto :goto_15

    :cond_1e
    const/4 v9, 0x0

    :goto_15
    if-eqz v9, :cond_1f

    const/16 v24, 0x0

    .line 58
    :cond_1f
    iget-object v11, v0, LQ0/e;->I:LQ0/d;

    invoke-virtual {v11}, LQ0/d;->j()Z

    move-result v11

    const/16 v16, 0x1

    xor-int/lit8 v26, v11, 0x1

    .line 59
    iget-object v11, v0, LQ0/e;->L:[Z

    const/16 v15, 0x8

    const/16 v17, 0x0

    aget-boolean v20, v11, v17

    .line 60
    aget-boolean v27, v11, v16

    .line 61
    iget v11, v0, LQ0/e;->j:I

    const/4 v12, 0x2

    const/16 v28, 0x0

    if-eq v11, v12, :cond_25

    .line 62
    iget-object v11, v0, LQ0/e;->e:LR0/j;

    iget-object v14, v11, LR0/m;->h:LR0/f;

    iget-boolean v6, v14, LR0/f;->j:Z

    if-eqz v6, :cond_20

    iget-object v6, v11, LR0/m;->i:LR0/f;

    iget-boolean v6, v6, LR0/f;->j:Z

    if-nez v6, :cond_21

    :cond_20
    move-object/from16 v6, v31

    goto :goto_17

    .line 63
    :cond_21
    iget v5, v14, LR0/f;->g:I

    invoke-virtual {v1, v2, v5}, LP0/d;->f(LP0/i;I)V

    .line 64
    iget-object v5, v0, LQ0/e;->e:LR0/j;

    iget-object v5, v5, LR0/m;->i:LR0/f;

    iget v5, v5, LR0/f;->g:I

    move-object/from16 v6, v31

    invoke-virtual {v1, v6, v5}, LP0/d;->f(LP0/i;I)V

    .line 65
    iget-object v5, v0, LQ0/e;->N:LQ0/e;

    if-eqz v5, :cond_22

    if-eqz v8, :cond_22

    .line 66
    iget-object v5, v0, LQ0/e;->g:[Z

    const/4 v9, 0x0

    aget-boolean v5, v5, v9

    if-eqz v5, :cond_22

    invoke-virtual {v0}, LQ0/e;->V()Z

    move-result v5

    if-nez v5, :cond_22

    .line 67
    iget-object v5, v0, LQ0/e;->N:LQ0/e;

    iget-object v5, v5, LQ0/e;->D:LQ0/d;

    invoke-virtual {v1, v5}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    move-result-object v5

    .line 68
    invoke-virtual {v1, v5, v6, v9, v15}, LP0/d;->h(LP0/i;LP0/i;II)V

    :cond_22
    move-object/from16 v40, v2

    move/from16 v30, v3

    move-object/from16 v42, v4

    move-object/from16 v31, v6

    :goto_16
    move v4, v7

    move v3, v8

    move-object/from16 v44, v10

    move-object/from16 v41, v21

    move-object/from16 v43, v23

    move/from16 v21, v13

    goto/16 :goto_1a

    .line 69
    :goto_17
    iget-object v11, v0, LQ0/e;->N:LQ0/e;

    if-eqz v11, :cond_23

    iget-object v11, v11, LQ0/e;->D:LQ0/d;

    invoke-virtual {v1, v11}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    move-result-object v11

    goto :goto_18

    :cond_23
    move-object/from16 v11, v28

    .line 70
    :goto_18
    iget-object v14, v0, LQ0/e;->N:LQ0/e;

    if-eqz v14, :cond_24

    iget-object v14, v14, LQ0/e;->B:LQ0/d;

    invoke-virtual {v1, v14}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    move-result-object v14

    goto :goto_19

    :cond_24
    move-object/from16 v14, v28

    .line 71
    :goto_19
    iget-object v12, v0, LQ0/e;->g:[Z

    const/16 v17, 0x0

    aget-boolean v12, v12, v17

    iget-object v15, v0, LQ0/e;->M:[LQ0/e$b;

    aget-object v15, v15, v17

    move-object/from16 v32, v10

    iget-object v10, v0, LQ0/e;->B:LQ0/d;

    move-object/from16 v33, v4

    move v4, v7

    move-object v7, v11

    iget-object v11, v0, LQ0/e;->D:LQ0/d;

    move/from16 v34, v17

    move/from16 v17, v5

    move v5, v12

    iget v12, v0, LQ0/e;->S:I

    move-object/from16 v35, v6

    move-object v6, v14

    iget v14, v0, LQ0/e;->Z:I

    iget-object v1, v0, LQ0/e;->w:[I

    aget v1, v1, v34

    move/from16 v36, v1

    iget v1, v0, LQ0/e;->b0:F

    move/from16 v37, v1

    iget v1, v0, LQ0/e;->o:I

    move/from16 v38, v1

    iget v1, v0, LQ0/e;->p:I

    move/from16 v39, v1

    iget v1, v0, LQ0/e;->q:F

    move-object/from16 v40, v2

    const/4 v2, 0x1

    move/from16 v25, v1

    move/from16 v30, v3

    move v3, v8

    move-object v8, v15

    move-object/from16 v41, v21

    move-object/from16 v43, v23

    move-object/from16 v44, v32

    move-object/from16 v42, v33

    move-object/from16 v31, v35

    move/from16 v15, v36

    move/from16 v16, v37

    move/from16 v23, v38

    move-object/from16 v1, p1

    move/from16 v21, v13

    move/from16 v13, v24

    move/from16 v24, v39

    invoke-direct/range {v0 .. v26}, LQ0/e;->h(LP0/d;ZZZZLP0/i;LP0/i;LQ0/e$b;ZLQ0/d;LQ0/d;IIIIFZZZZIIIIFZ)V

    goto :goto_1a

    :cond_25
    move-object/from16 v40, v2

    move/from16 v30, v3

    move-object/from16 v42, v4

    goto/16 :goto_16

    .line 72
    :goto_1a
    iget-object v2, v0, LQ0/e;->f:LR0/l;

    iget-object v5, v2, LR0/m;->h:LR0/f;

    iget-boolean v6, v5, LR0/f;->j:Z

    if-eqz v6, :cond_28

    iget-object v2, v2, LR0/m;->i:LR0/f;

    iget-boolean v2, v2, LR0/f;->j:Z

    if-eqz v2, :cond_28

    .line 73
    iget v2, v5, LR0/f;->g:I

    move-object/from16 v5, v41

    invoke-virtual {v1, v5, v2}, LP0/d;->f(LP0/i;I)V

    .line 74
    iget-object v2, v0, LQ0/e;->f:LR0/l;

    iget-object v2, v2, LR0/m;->i:LR0/f;

    iget v2, v2, LR0/f;->g:I

    move-object/from16 v6, v42

    invoke-virtual {v1, v6, v2}, LP0/d;->f(LP0/i;I)V

    .line 75
    iget-object v2, v0, LQ0/e;->f:LR0/l;

    iget-object v2, v2, LR0/l;->k:LR0/f;

    iget v2, v2, LR0/f;->g:I

    move-object/from16 v7, v43

    invoke-virtual {v1, v7, v2}, LP0/d;->f(LP0/i;I)V

    .line 76
    iget-object v2, v0, LQ0/e;->N:LQ0/e;

    if-eqz v2, :cond_27

    if-nez v19, :cond_27

    if-eqz v4, :cond_27

    .line 77
    iget-object v8, v0, LQ0/e;->g:[Z

    const/4 v9, 0x1

    aget-boolean v8, v8, v9

    if-eqz v8, :cond_26

    .line 78
    iget-object v2, v2, LQ0/e;->E:LQ0/d;

    invoke-virtual {v1, v2}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    move-result-object v2

    const/4 v8, 0x0

    const/16 v15, 0x8

    .line 79
    invoke-virtual {v1, v2, v6, v8, v15}, LP0/d;->h(LP0/i;LP0/i;II)V

    goto :goto_1c

    :cond_26
    const/4 v8, 0x0

    :goto_1b
    const/16 v15, 0x8

    goto :goto_1c

    :cond_27
    const/4 v8, 0x0

    const/4 v9, 0x1

    goto :goto_1b

    :goto_1c
    move v11, v8

    goto :goto_1d

    :cond_28
    move-object/from16 v5, v41

    move-object/from16 v6, v42

    move-object/from16 v7, v43

    const/4 v8, 0x0

    const/4 v9, 0x1

    const/16 v15, 0x8

    move v11, v9

    .line 80
    :goto_1d
    iget v2, v0, LQ0/e;->k:I

    const/4 v10, 0x2

    if-ne v2, v10, :cond_29

    move v12, v8

    goto :goto_1e

    :cond_29
    move v12, v11

    :goto_1e
    if-eqz v12, :cond_34

    .line 81
    iget-object v2, v0, LQ0/e;->M:[LQ0/e$b;

    aget-object v2, v2, v9

    move-object/from16 v10, v44

    if-ne v2, v10, :cond_2a

    instance-of v2, v0, LQ0/f;

    if-eqz v2, :cond_2a

    move v11, v9

    goto :goto_1f

    :cond_2a
    move v11, v8

    :goto_1f
    if-eqz v11, :cond_2b

    move v13, v8

    goto :goto_20

    :cond_2b
    move/from16 v13, v29

    :goto_20
    if-eqz v30, :cond_2d

    .line 82
    iget v2, v0, LQ0/e;->u:I

    if-eq v2, v9, :cond_2c

    const/4 v10, -0x1

    if-ne v2, v10, :cond_2d

    :cond_2c
    move/from16 v17, v9

    goto :goto_21

    :cond_2d
    move/from16 v17, v8

    .line 83
    :goto_21
    iget-object v2, v0, LQ0/e;->N:LQ0/e;

    if-eqz v2, :cond_2e

    iget-object v2, v2, LQ0/e;->E:LQ0/d;

    invoke-virtual {v1, v2}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    move-result-object v2

    goto :goto_22

    :cond_2e
    move-object/from16 v2, v28

    .line 84
    :goto_22
    iget-object v10, v0, LQ0/e;->N:LQ0/e;

    if-eqz v10, :cond_2f

    iget-object v10, v10, LQ0/e;->C:LQ0/d;

    invoke-virtual {v1, v10}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    move-result-object v28

    .line 85
    :cond_2f
    iget v10, v0, LQ0/e;->Y:I

    if-gtz v10, :cond_30

    iget v10, v0, LQ0/e;->f0:I

    if-ne v10, v15, :cond_33

    .line 86
    :cond_30
    invoke-virtual {v0}, LQ0/e;->n()I

    move-result v10

    invoke-virtual {v1, v7, v5, v10, v15}, LP0/d;->e(LP0/i;LP0/i;II)LP0/b;

    .line 87
    iget-object v10, v0, LQ0/e;->F:LQ0/d;

    iget-object v10, v10, LQ0/d;->d:LQ0/d;

    if-eqz v10, :cond_32

    .line 88
    invoke-virtual {v1, v10}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    move-result-object v10

    .line 89
    invoke-virtual {v1, v7, v10, v8, v15}, LP0/d;->e(LP0/i;LP0/i;II)LP0/b;

    if-eqz v4, :cond_31

    .line 90
    iget-object v7, v0, LQ0/e;->E:LQ0/d;

    invoke-virtual {v1, v7}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    move-result-object v7

    const/4 v10, 0x5

    .line 91
    invoke-virtual {v1, v2, v7, v8, v10}, LP0/d;->h(LP0/i;LP0/i;II)V

    :cond_31
    move/from16 v26, v8

    goto :goto_23

    .line 92
    :cond_32
    iget v10, v0, LQ0/e;->f0:I

    if-ne v10, v15, :cond_33

    .line 93
    invoke-virtual {v1, v7, v5, v8, v15}, LP0/d;->e(LP0/i;LP0/i;II)LP0/b;

    .line 94
    :cond_33
    :goto_23
    iget-object v7, v0, LQ0/e;->g:[Z

    aget-boolean v7, v7, v9

    iget-object v8, v0, LQ0/e;->M:[LQ0/e$b;

    aget-object v8, v8, v9

    iget-object v10, v0, LQ0/e;->C:LQ0/d;

    move/from16 v16, v9

    move v9, v11

    iget-object v11, v0, LQ0/e;->E:LQ0/d;

    iget v12, v0, LQ0/e;->T:I

    iget v14, v0, LQ0/e;->a0:I

    iget-object v15, v0, LQ0/e;->w:[I

    aget v15, v15, v16

    iget v1, v0, LQ0/e;->c0:F

    move/from16 v20, v1

    iget v1, v0, LQ0/e;->r:I

    move/from16 v23, v1

    iget v1, v0, LQ0/e;->s:I

    move/from16 v24, v1

    iget v1, v0, LQ0/e;->t:F

    move-object/from16 v41, v5

    move v5, v7

    move-object v7, v2

    const/4 v2, 0x0

    move/from16 v16, v4

    move v4, v3

    move/from16 v3, v16

    move/from16 v16, v19

    move/from16 v19, v18

    move/from16 v18, v16

    move/from16 v16, v22

    move/from16 v22, v21

    move/from16 v21, v16

    move/from16 v25, v1

    move-object/from16 v33, v6

    move/from16 v16, v20

    move/from16 v20, v27

    move-object/from16 v6, v28

    move-object/from16 v1, p1

    invoke-direct/range {v0 .. v26}, LQ0/e;->h(LP0/d;ZZZZLP0/i;LP0/i;LQ0/e$b;ZLQ0/d;LQ0/d;IIIIFZZZZIIIIFZ)V

    :goto_24
    move-object v7, v0

    goto :goto_25

    :cond_34
    move-object/from16 v41, v5

    move-object/from16 v33, v6

    goto :goto_24

    :goto_25
    if-eqz v30, :cond_35

    .line 95
    iget v0, v7, LQ0/e;->u:I

    const/16 v6, 0x8

    const/4 v5, 0x1

    if-ne v0, v5, :cond_36

    .line 96
    iget v5, v7, LQ0/e;->v:F

    move-object/from16 v0, p1

    move-object/from16 v3, v31

    move-object/from16 v1, v33

    move-object/from16 v4, v40

    move-object/from16 v2, v41

    invoke-virtual/range {v0 .. v6}, LP0/d;->k(LP0/i;LP0/i;LP0/i;LP0/i;FI)V

    :cond_35
    move-object/from16 v1, p1

    goto :goto_26

    .line 97
    :cond_36
    iget v5, v7, LQ0/e;->v:F

    move-object/from16 v0, p1

    move-object/from16 v1, v31

    move-object/from16 v3, v33

    move-object/from16 v2, v40

    move-object/from16 v4, v41

    invoke-virtual/range {v0 .. v6}, LP0/d;->k(LP0/i;LP0/i;LP0/i;LP0/i;FI)V

    move-object v1, v0

    .line 98
    :goto_26
    iget-object v0, v7, LQ0/e;->I:LQ0/d;

    invoke-virtual {v0}, LQ0/d;->j()Z

    move-result v0

    if-eqz v0, :cond_37

    .line 99
    iget-object v0, v7, LQ0/e;->I:LQ0/d;

    invoke-virtual {v0}, LQ0/d;->g()LQ0/d;

    move-result-object v0

    invoke-virtual {v0}, LQ0/d;->e()LQ0/e;

    move-result-object v0

    iget v2, v7, LQ0/e;->x:F

    const/high16 v3, 0x42b40000    # 90.0f

    add-float/2addr v2, v3

    float-to-double v2, v2

    invoke-static {v2, v3}, Ljava/lang/Math;->toRadians(D)D

    move-result-wide v2

    double-to-float v2, v2

    iget-object v3, v7, LQ0/e;->I:LQ0/d;

    invoke-virtual {v3}, LQ0/d;->c()I

    move-result v3

    invoke-virtual {v1, v7, v0, v2, v3}, LP0/d;->b(LQ0/e;LQ0/e;FI)V

    :cond_37
    :goto_27
    return-void
.end method

.method public f0(IIII)V
    .locals 1

    .line 1
    sub-int/2addr p3, p1

    .line 2
    sub-int/2addr p4, p2

    .line 3
    iput p1, p0, LQ0/e;->S:I

    .line 4
    .line 5
    iput p2, p0, LQ0/e;->T:I

    .line 6
    .line 7
    iget p1, p0, LQ0/e;->f0:I

    .line 8
    .line 9
    const/16 p2, 0x8

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    if-ne p1, p2, :cond_0

    .line 13
    .line 14
    iput v0, p0, LQ0/e;->O:I

    .line 15
    .line 16
    iput v0, p0, LQ0/e;->P:I

    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-object p1, p0, LQ0/e;->M:[LQ0/e$b;

    .line 20
    .line 21
    aget-object p2, p1, v0

    .line 22
    .line 23
    sget-object v0, LQ0/e$b;->q:LQ0/e$b;

    .line 24
    .line 25
    if-ne p2, v0, :cond_1

    .line 26
    .line 27
    iget p2, p0, LQ0/e;->O:I

    .line 28
    .line 29
    if-ge p3, p2, :cond_1

    .line 30
    .line 31
    move p3, p2

    .line 32
    :cond_1
    const/4 p2, 0x1

    .line 33
    aget-object p1, p1, p2

    .line 34
    .line 35
    if-ne p1, v0, :cond_2

    .line 36
    .line 37
    iget p1, p0, LQ0/e;->P:I

    .line 38
    .line 39
    if-ge p4, p1, :cond_2

    .line 40
    .line 41
    move p4, p1

    .line 42
    :cond_2
    iput p3, p0, LQ0/e;->O:I

    .line 43
    .line 44
    iput p4, p0, LQ0/e;->P:I

    .line 45
    .line 46
    iget p1, p0, LQ0/e;->a0:I

    .line 47
    .line 48
    if-ge p4, p1, :cond_3

    .line 49
    .line 50
    iput p1, p0, LQ0/e;->P:I

    .line 51
    .line 52
    :cond_3
    iget p1, p0, LQ0/e;->Z:I

    .line 53
    .line 54
    if-ge p3, p1, :cond_4

    .line 55
    .line 56
    iput p1, p0, LQ0/e;->O:I

    .line 57
    .line 58
    :cond_4
    return-void
.end method

.method public g()Z
    .locals 2

    .line 1
    iget v0, p0, LQ0/e;->f0:I

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public g0(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LQ0/e;->y:Z

    .line 2
    .line 3
    return-void
.end method

.method public h0(I)V
    .locals 1

    .line 1
    iput p1, p0, LQ0/e;->P:I

    .line 2
    .line 3
    iget v0, p0, LQ0/e;->a0:I

    .line 4
    .line 5
    if-ge p1, v0, :cond_0

    .line 6
    .line 7
    iput v0, p0, LQ0/e;->P:I

    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public i(LQ0/d$b;LQ0/e;LQ0/d$b;I)V
    .locals 8

    .line 1
    sget-object v0, LQ0/d$b;->w:LQ0/d$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-ne p1, v0, :cond_c

    .line 5
    .line 6
    if-ne p3, v0, :cond_8

    .line 7
    .line 8
    sget-object p1, LQ0/d$b;->r:LQ0/d$b;

    .line 9
    .line 10
    invoke-virtual {p0, p1}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 11
    .line 12
    .line 13
    move-result-object p3

    .line 14
    sget-object p4, LQ0/d$b;->t:LQ0/d$b;

    .line 15
    .line 16
    invoke-virtual {p0, p4}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    sget-object v3, LQ0/d$b;->s:LQ0/d$b;

    .line 21
    .line 22
    invoke-virtual {p0, v3}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    sget-object v5, LQ0/d$b;->u:LQ0/d$b;

    .line 27
    .line 28
    invoke-virtual {p0, v5}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 29
    .line 30
    .line 31
    move-result-object v6

    .line 32
    const/4 v7, 0x1

    .line 33
    if-eqz p3, :cond_0

    .line 34
    .line 35
    invoke-virtual {p3}, LQ0/d;->j()Z

    .line 36
    .line 37
    .line 38
    move-result p3

    .line 39
    if-nez p3, :cond_1

    .line 40
    .line 41
    :cond_0
    if-eqz v2, :cond_2

    .line 42
    .line 43
    invoke-virtual {v2}, LQ0/d;->j()Z

    .line 44
    .line 45
    .line 46
    move-result p3

    .line 47
    if-eqz p3, :cond_2

    .line 48
    .line 49
    :cond_1
    move p1, v1

    .line 50
    goto :goto_0

    .line 51
    :cond_2
    invoke-virtual {p0, p1, p2, p1, v1}, LQ0/e;->i(LQ0/d$b;LQ0/e;LQ0/d$b;I)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0, p4, p2, p4, v1}, LQ0/e;->i(LQ0/d$b;LQ0/e;LQ0/d$b;I)V

    .line 55
    .line 56
    .line 57
    move p1, v7

    .line 58
    :goto_0
    if-eqz v4, :cond_3

    .line 59
    .line 60
    invoke-virtual {v4}, LQ0/d;->j()Z

    .line 61
    .line 62
    .line 63
    move-result p3

    .line 64
    if-nez p3, :cond_4

    .line 65
    .line 66
    :cond_3
    if-eqz v6, :cond_5

    .line 67
    .line 68
    invoke-virtual {v6}, LQ0/d;->j()Z

    .line 69
    .line 70
    .line 71
    move-result p3

    .line 72
    if-eqz p3, :cond_5

    .line 73
    .line 74
    :cond_4
    move v7, v1

    .line 75
    goto :goto_1

    .line 76
    :cond_5
    invoke-virtual {p0, v3, p2, v3, v1}, LQ0/e;->i(LQ0/d$b;LQ0/e;LQ0/d$b;I)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p0, v5, p2, v5, v1}, LQ0/e;->i(LQ0/d$b;LQ0/e;LQ0/d$b;I)V

    .line 80
    .line 81
    .line 82
    :goto_1
    if-eqz p1, :cond_6

    .line 83
    .line 84
    if-eqz v7, :cond_6

    .line 85
    .line 86
    invoke-virtual {p0, v0}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-virtual {p2, v0}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    invoke-virtual {p1, p2, v1}, LQ0/d;->a(LQ0/d;I)Z

    .line 95
    .line 96
    .line 97
    return-void

    .line 98
    :cond_6
    if-eqz p1, :cond_7

    .line 99
    .line 100
    sget-object p1, LQ0/d$b;->x:LQ0/d$b;

    .line 101
    .line 102
    invoke-virtual {p0, p1}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 103
    .line 104
    .line 105
    move-result-object p3

    .line 106
    invoke-virtual {p2, p1}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    invoke-virtual {p3, p1, v1}, LQ0/d;->a(LQ0/d;I)Z

    .line 111
    .line 112
    .line 113
    return-void

    .line 114
    :cond_7
    if-eqz v7, :cond_1d

    .line 115
    .line 116
    sget-object p1, LQ0/d$b;->y:LQ0/d$b;

    .line 117
    .line 118
    invoke-virtual {p0, p1}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 119
    .line 120
    .line 121
    move-result-object p3

    .line 122
    invoke-virtual {p2, p1}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    invoke-virtual {p3, p1, v1}, LQ0/d;->a(LQ0/d;I)Z

    .line 127
    .line 128
    .line 129
    return-void

    .line 130
    :cond_8
    sget-object p1, LQ0/d$b;->r:LQ0/d$b;

    .line 131
    .line 132
    if-eq p3, p1, :cond_b

    .line 133
    .line 134
    sget-object p4, LQ0/d$b;->t:LQ0/d$b;

    .line 135
    .line 136
    if-ne p3, p4, :cond_9

    .line 137
    .line 138
    goto :goto_2

    .line 139
    :cond_9
    sget-object p1, LQ0/d$b;->s:LQ0/d$b;

    .line 140
    .line 141
    if-eq p3, p1, :cond_a

    .line 142
    .line 143
    sget-object p4, LQ0/d$b;->u:LQ0/d$b;

    .line 144
    .line 145
    if-ne p3, p4, :cond_1d

    .line 146
    .line 147
    :cond_a
    invoke-virtual {p0, p1, p2, p3, v1}, LQ0/e;->i(LQ0/d$b;LQ0/e;LQ0/d$b;I)V

    .line 148
    .line 149
    .line 150
    sget-object p1, LQ0/d$b;->u:LQ0/d$b;

    .line 151
    .line 152
    invoke-virtual {p0, p1, p2, p3, v1}, LQ0/e;->i(LQ0/d$b;LQ0/e;LQ0/d$b;I)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {p0, v0}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    invoke-virtual {p2, p3}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 160
    .line 161
    .line 162
    move-result-object p2

    .line 163
    invoke-virtual {p1, p2, v1}, LQ0/d;->a(LQ0/d;I)Z

    .line 164
    .line 165
    .line 166
    return-void

    .line 167
    :cond_b
    :goto_2
    invoke-virtual {p0, p1, p2, p3, v1}, LQ0/e;->i(LQ0/d$b;LQ0/e;LQ0/d$b;I)V

    .line 168
    .line 169
    .line 170
    sget-object p1, LQ0/d$b;->t:LQ0/d$b;

    .line 171
    .line 172
    invoke-virtual {p0, p1, p2, p3, v1}, LQ0/e;->i(LQ0/d$b;LQ0/e;LQ0/d$b;I)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {p0, v0}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    invoke-virtual {p2, p3}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 180
    .line 181
    .line 182
    move-result-object p2

    .line 183
    invoke-virtual {p1, p2, v1}, LQ0/d;->a(LQ0/d;I)Z

    .line 184
    .line 185
    .line 186
    return-void

    .line 187
    :cond_c
    sget-object v2, LQ0/d$b;->x:LQ0/d$b;

    .line 188
    .line 189
    if-ne p1, v2, :cond_e

    .line 190
    .line 191
    sget-object v3, LQ0/d$b;->r:LQ0/d$b;

    .line 192
    .line 193
    if-eq p3, v3, :cond_d

    .line 194
    .line 195
    sget-object v4, LQ0/d$b;->t:LQ0/d$b;

    .line 196
    .line 197
    if-ne p3, v4, :cond_e

    .line 198
    .line 199
    :cond_d
    invoke-virtual {p0, v3}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 200
    .line 201
    .line 202
    move-result-object p1

    .line 203
    invoke-virtual {p2, p3}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 204
    .line 205
    .line 206
    move-result-object p2

    .line 207
    sget-object p3, LQ0/d$b;->t:LQ0/d$b;

    .line 208
    .line 209
    invoke-virtual {p0, p3}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 210
    .line 211
    .line 212
    move-result-object p3

    .line 213
    invoke-virtual {p1, p2, v1}, LQ0/d;->a(LQ0/d;I)Z

    .line 214
    .line 215
    .line 216
    invoke-virtual {p3, p2, v1}, LQ0/d;->a(LQ0/d;I)Z

    .line 217
    .line 218
    .line 219
    invoke-virtual {p0, v2}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 220
    .line 221
    .line 222
    move-result-object p1

    .line 223
    invoke-virtual {p1, p2, v1}, LQ0/d;->a(LQ0/d;I)Z

    .line 224
    .line 225
    .line 226
    return-void

    .line 227
    :cond_e
    sget-object v3, LQ0/d$b;->y:LQ0/d$b;

    .line 228
    .line 229
    if-ne p1, v3, :cond_10

    .line 230
    .line 231
    sget-object v4, LQ0/d$b;->s:LQ0/d$b;

    .line 232
    .line 233
    if-eq p3, v4, :cond_f

    .line 234
    .line 235
    sget-object v5, LQ0/d$b;->u:LQ0/d$b;

    .line 236
    .line 237
    if-ne p3, v5, :cond_10

    .line 238
    .line 239
    :cond_f
    invoke-virtual {p2, p3}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 240
    .line 241
    .line 242
    move-result-object p1

    .line 243
    invoke-virtual {p0, v4}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 244
    .line 245
    .line 246
    move-result-object p2

    .line 247
    invoke-virtual {p2, p1, v1}, LQ0/d;->a(LQ0/d;I)Z

    .line 248
    .line 249
    .line 250
    sget-object p2, LQ0/d$b;->u:LQ0/d$b;

    .line 251
    .line 252
    invoke-virtual {p0, p2}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 253
    .line 254
    .line 255
    move-result-object p2

    .line 256
    invoke-virtual {p2, p1, v1}, LQ0/d;->a(LQ0/d;I)Z

    .line 257
    .line 258
    .line 259
    invoke-virtual {p0, v3}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 260
    .line 261
    .line 262
    move-result-object p2

    .line 263
    invoke-virtual {p2, p1, v1}, LQ0/d;->a(LQ0/d;I)Z

    .line 264
    .line 265
    .line 266
    return-void

    .line 267
    :cond_10
    if-ne p1, v2, :cond_11

    .line 268
    .line 269
    if-ne p3, v2, :cond_11

    .line 270
    .line 271
    sget-object p1, LQ0/d$b;->r:LQ0/d$b;

    .line 272
    .line 273
    invoke-virtual {p0, p1}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 274
    .line 275
    .line 276
    move-result-object p4

    .line 277
    invoke-virtual {p2, p1}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 278
    .line 279
    .line 280
    move-result-object p1

    .line 281
    invoke-virtual {p4, p1, v1}, LQ0/d;->a(LQ0/d;I)Z

    .line 282
    .line 283
    .line 284
    sget-object p1, LQ0/d$b;->t:LQ0/d$b;

    .line 285
    .line 286
    invoke-virtual {p0, p1}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 287
    .line 288
    .line 289
    move-result-object p4

    .line 290
    invoke-virtual {p2, p1}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 291
    .line 292
    .line 293
    move-result-object p1

    .line 294
    invoke-virtual {p4, p1, v1}, LQ0/d;->a(LQ0/d;I)Z

    .line 295
    .line 296
    .line 297
    invoke-virtual {p0, v2}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 298
    .line 299
    .line 300
    move-result-object p1

    .line 301
    invoke-virtual {p2, p3}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 302
    .line 303
    .line 304
    move-result-object p2

    .line 305
    invoke-virtual {p1, p2, v1}, LQ0/d;->a(LQ0/d;I)Z

    .line 306
    .line 307
    .line 308
    return-void

    .line 309
    :cond_11
    if-ne p1, v3, :cond_12

    .line 310
    .line 311
    if-ne p3, v3, :cond_12

    .line 312
    .line 313
    sget-object p1, LQ0/d$b;->s:LQ0/d$b;

    .line 314
    .line 315
    invoke-virtual {p0, p1}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 316
    .line 317
    .line 318
    move-result-object p4

    .line 319
    invoke-virtual {p2, p1}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 320
    .line 321
    .line 322
    move-result-object p1

    .line 323
    invoke-virtual {p4, p1, v1}, LQ0/d;->a(LQ0/d;I)Z

    .line 324
    .line 325
    .line 326
    sget-object p1, LQ0/d$b;->u:LQ0/d$b;

    .line 327
    .line 328
    invoke-virtual {p0, p1}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 329
    .line 330
    .line 331
    move-result-object p4

    .line 332
    invoke-virtual {p2, p1}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 333
    .line 334
    .line 335
    move-result-object p1

    .line 336
    invoke-virtual {p4, p1, v1}, LQ0/d;->a(LQ0/d;I)Z

    .line 337
    .line 338
    .line 339
    invoke-virtual {p0, v3}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 340
    .line 341
    .line 342
    move-result-object p1

    .line 343
    invoke-virtual {p2, p3}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 344
    .line 345
    .line 346
    move-result-object p2

    .line 347
    invoke-virtual {p1, p2, v1}, LQ0/d;->a(LQ0/d;I)Z

    .line 348
    .line 349
    .line 350
    return-void

    .line 351
    :cond_12
    invoke-virtual {p0, p1}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 352
    .line 353
    .line 354
    move-result-object v4

    .line 355
    invoke-virtual {p2, p3}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 356
    .line 357
    .line 358
    move-result-object p2

    .line 359
    invoke-virtual {v4, p2}, LQ0/d;->k(LQ0/d;)Z

    .line 360
    .line 361
    .line 362
    move-result p3

    .line 363
    if-eqz p3, :cond_1d

    .line 364
    .line 365
    sget-object p3, LQ0/d$b;->v:LQ0/d$b;

    .line 366
    .line 367
    if-ne p1, p3, :cond_15

    .line 368
    .line 369
    sget-object p1, LQ0/d$b;->s:LQ0/d$b;

    .line 370
    .line 371
    invoke-virtual {p0, p1}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 372
    .line 373
    .line 374
    move-result-object p1

    .line 375
    sget-object p3, LQ0/d$b;->u:LQ0/d$b;

    .line 376
    .line 377
    invoke-virtual {p0, p3}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 378
    .line 379
    .line 380
    move-result-object p3

    .line 381
    if-eqz p1, :cond_13

    .line 382
    .line 383
    invoke-virtual {p1}, LQ0/d;->l()V

    .line 384
    .line 385
    .line 386
    :cond_13
    if-eqz p3, :cond_14

    .line 387
    .line 388
    invoke-virtual {p3}, LQ0/d;->l()V

    .line 389
    .line 390
    .line 391
    :cond_14
    move p4, v1

    .line 392
    goto :goto_4

    .line 393
    :cond_15
    sget-object v1, LQ0/d$b;->s:LQ0/d$b;

    .line 394
    .line 395
    if-eq p1, v1, :cond_19

    .line 396
    .line 397
    sget-object v1, LQ0/d$b;->u:LQ0/d$b;

    .line 398
    .line 399
    if-ne p1, v1, :cond_16

    .line 400
    .line 401
    goto :goto_3

    .line 402
    :cond_16
    sget-object p3, LQ0/d$b;->r:LQ0/d$b;

    .line 403
    .line 404
    if-eq p1, p3, :cond_17

    .line 405
    .line 406
    sget-object p3, LQ0/d$b;->t:LQ0/d$b;

    .line 407
    .line 408
    if-ne p1, p3, :cond_1c

    .line 409
    .line 410
    :cond_17
    invoke-virtual {p0, v0}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 411
    .line 412
    .line 413
    move-result-object p3

    .line 414
    invoke-virtual {p3}, LQ0/d;->g()LQ0/d;

    .line 415
    .line 416
    .line 417
    move-result-object v0

    .line 418
    if-eq v0, p2, :cond_18

    .line 419
    .line 420
    invoke-virtual {p3}, LQ0/d;->l()V

    .line 421
    .line 422
    .line 423
    :cond_18
    invoke-virtual {p0, p1}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 424
    .line 425
    .line 426
    move-result-object p1

    .line 427
    invoke-virtual {p1}, LQ0/d;->d()LQ0/d;

    .line 428
    .line 429
    .line 430
    move-result-object p1

    .line 431
    invoke-virtual {p0, v2}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 432
    .line 433
    .line 434
    move-result-object p3

    .line 435
    invoke-virtual {p3}, LQ0/d;->j()Z

    .line 436
    .line 437
    .line 438
    move-result v0

    .line 439
    if-eqz v0, :cond_1c

    .line 440
    .line 441
    invoke-virtual {p1}, LQ0/d;->l()V

    .line 442
    .line 443
    .line 444
    invoke-virtual {p3}, LQ0/d;->l()V

    .line 445
    .line 446
    .line 447
    goto :goto_4

    .line 448
    :cond_19
    :goto_3
    invoke-virtual {p0, p3}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 449
    .line 450
    .line 451
    move-result-object p3

    .line 452
    if-eqz p3, :cond_1a

    .line 453
    .line 454
    invoke-virtual {p3}, LQ0/d;->l()V

    .line 455
    .line 456
    .line 457
    :cond_1a
    invoke-virtual {p0, v0}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 458
    .line 459
    .line 460
    move-result-object p3

    .line 461
    invoke-virtual {p3}, LQ0/d;->g()LQ0/d;

    .line 462
    .line 463
    .line 464
    move-result-object v0

    .line 465
    if-eq v0, p2, :cond_1b

    .line 466
    .line 467
    invoke-virtual {p3}, LQ0/d;->l()V

    .line 468
    .line 469
    .line 470
    :cond_1b
    invoke-virtual {p0, p1}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 471
    .line 472
    .line 473
    move-result-object p1

    .line 474
    invoke-virtual {p1}, LQ0/d;->d()LQ0/d;

    .line 475
    .line 476
    .line 477
    move-result-object p1

    .line 478
    invoke-virtual {p0, v3}, LQ0/e;->m(LQ0/d$b;)LQ0/d;

    .line 479
    .line 480
    .line 481
    move-result-object p3

    .line 482
    invoke-virtual {p3}, LQ0/d;->j()Z

    .line 483
    .line 484
    .line 485
    move-result v0

    .line 486
    if-eqz v0, :cond_1c

    .line 487
    .line 488
    invoke-virtual {p1}, LQ0/d;->l()V

    .line 489
    .line 490
    .line 491
    invoke-virtual {p3}, LQ0/d;->l()V

    .line 492
    .line 493
    .line 494
    :cond_1c
    :goto_4
    invoke-virtual {v4, p2, p4}, LQ0/d;->a(LQ0/d;I)Z

    .line 495
    .line 496
    .line 497
    :cond_1d
    return-void
.end method

.method public i0(F)V
    .locals 0

    .line 1
    iput p1, p0, LQ0/e;->b0:F

    .line 2
    .line 3
    return-void
.end method

.method public j(LQ0/d;LQ0/d;I)V
    .locals 1

    .line 1
    invoke-virtual {p1}, LQ0/d;->e()LQ0/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-ne v0, p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, LQ0/d;->h()LQ0/d$b;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p2}, LQ0/d;->e()LQ0/e;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p2}, LQ0/d;->h()LQ0/d$b;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    invoke-virtual {p0, p1, v0, p2, p3}, LQ0/e;->i(LQ0/d$b;LQ0/e;LQ0/d$b;I)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public j0(I)V
    .locals 0

    .line 1
    iput p1, p0, LQ0/e;->m0:I

    .line 2
    .line 3
    return-void
.end method

.method public k(LQ0/e;FI)V
    .locals 6

    .line 1
    sget-object v1, LQ0/d$b;->w:LQ0/d$b;

    .line 2
    .line 3
    const/4 v5, 0x0

    .line 4
    move-object v3, v1

    .line 5
    move-object v0, p0

    .line 6
    move-object v2, p1

    .line 7
    move v4, p3

    .line 8
    invoke-virtual/range {v0 .. v5}, LQ0/e;->T(LQ0/d$b;LQ0/e;LQ0/d$b;II)V

    .line 9
    .line 10
    .line 11
    iput p2, v0, LQ0/e;->x:F

    .line 12
    .line 13
    return-void
.end method

.method public k0(II)V
    .locals 0

    .line 1
    iput p1, p0, LQ0/e;->S:I

    .line 2
    .line 3
    sub-int/2addr p2, p1

    .line 4
    iput p2, p0, LQ0/e;->O:I

    .line 5
    .line 6
    iget p1, p0, LQ0/e;->Z:I

    .line 7
    .line 8
    if-ge p2, p1, :cond_0

    .line 9
    .line 10
    iput p1, p0, LQ0/e;->O:I

    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public l(LP0/d;)V
    .locals 1

    .line 1
    iget-object v0, p0, LQ0/e;->B:LQ0/d;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LQ0/e;->C:LQ0/d;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LQ0/e;->D:LQ0/d;

    .line 12
    .line 13
    invoke-virtual {p1, v0}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, LQ0/e;->E:LQ0/d;

    .line 17
    .line 18
    invoke-virtual {p1, v0}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    .line 19
    .line 20
    .line 21
    iget v0, p0, LQ0/e;->Y:I

    .line 22
    .line 23
    if-lez v0, :cond_0

    .line 24
    .line 25
    iget-object v0, p0, LQ0/e;->F:LQ0/d;

    .line 26
    .line 27
    invoke-virtual {p1, v0}, LP0/d;->q(Ljava/lang/Object;)LP0/i;

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method

.method public l0(LQ0/e$b;)V
    .locals 2

    .line 1
    iget-object v0, p0, LQ0/e;->M:[LQ0/e$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aput-object p1, v0, v1

    .line 5
    .line 6
    return-void
.end method

.method public m(LQ0/d$b;)LQ0/d;
    .locals 2

    .line 1
    sget-object v0, LQ0/e$a;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    aget v0, v0, v1

    .line 8
    .line 9
    packed-switch v0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    new-instance v0, Ljava/lang/AssertionError;

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-direct {v0, p1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    throw v0

    .line 22
    :pswitch_0
    const/4 p1, 0x0

    .line 23
    return-object p1

    .line 24
    :pswitch_1
    iget-object p1, p0, LQ0/e;->H:LQ0/d;

    .line 25
    .line 26
    return-object p1

    .line 27
    :pswitch_2
    iget-object p1, p0, LQ0/e;->G:LQ0/d;

    .line 28
    .line 29
    return-object p1

    .line 30
    :pswitch_3
    iget-object p1, p0, LQ0/e;->I:LQ0/d;

    .line 31
    .line 32
    return-object p1

    .line 33
    :pswitch_4
    iget-object p1, p0, LQ0/e;->F:LQ0/d;

    .line 34
    .line 35
    return-object p1

    .line 36
    :pswitch_5
    iget-object p1, p0, LQ0/e;->E:LQ0/d;

    .line 37
    .line 38
    return-object p1

    .line 39
    :pswitch_6
    iget-object p1, p0, LQ0/e;->D:LQ0/d;

    .line 40
    .line 41
    return-object p1

    .line 42
    :pswitch_7
    iget-object p1, p0, LQ0/e;->C:LQ0/d;

    .line 43
    .line 44
    return-object p1

    .line 45
    :pswitch_8
    iget-object p1, p0, LQ0/e;->B:LQ0/d;

    .line 46
    .line 47
    return-object p1

    .line 48
    nop

    .line 49
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public m0(IIIF)V
    .locals 0

    .line 1
    iput p1, p0, LQ0/e;->l:I

    .line 2
    .line 3
    iput p2, p0, LQ0/e;->o:I

    .line 4
    .line 5
    const p2, 0x7fffffff

    .line 6
    .line 7
    .line 8
    if-ne p3, p2, :cond_0

    .line 9
    .line 10
    const/4 p3, 0x0

    .line 11
    :cond_0
    iput p3, p0, LQ0/e;->p:I

    .line 12
    .line 13
    iput p4, p0, LQ0/e;->q:F

    .line 14
    .line 15
    const/4 p2, 0x0

    .line 16
    cmpl-float p2, p4, p2

    .line 17
    .line 18
    if-lez p2, :cond_1

    .line 19
    .line 20
    const/high16 p2, 0x3f800000    # 1.0f

    .line 21
    .line 22
    cmpg-float p2, p4, p2

    .line 23
    .line 24
    if-gez p2, :cond_1

    .line 25
    .line 26
    if-nez p1, :cond_1

    .line 27
    .line 28
    const/4 p1, 0x2

    .line 29
    iput p1, p0, LQ0/e;->l:I

    .line 30
    .line 31
    :cond_1
    return-void
.end method

.method public n()I
    .locals 1

    .line 1
    iget v0, p0, LQ0/e;->Y:I

    .line 2
    .line 3
    return v0
.end method

.method public n0(F)V
    .locals 2

    .line 1
    iget-object v0, p0, LQ0/e;->q0:[F

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aput p1, v0, v1

    .line 5
    .line 6
    return-void
.end method

.method public o(I)F
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget p1, p0, LQ0/e;->b0:F

    .line 4
    .line 5
    return p1

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    if-ne p1, v0, :cond_1

    .line 8
    .line 9
    iget p1, p0, LQ0/e;->c0:F

    .line 10
    .line 11
    return p1

    .line 12
    :cond_1
    const/high16 p1, -0x40800000    # -1.0f

    .line 13
    .line 14
    return p1
.end method

.method protected o0(IZ)V
    .locals 1

    .line 1
    iget-object v0, p0, LQ0/e;->L:[Z

    .line 2
    .line 3
    aput-boolean p2, v0, p1

    .line 4
    .line 5
    return-void
.end method

.method public p()I
    .locals 2

    .line 1
    invoke-virtual {p0}, LQ0/e;->R()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, LQ0/e;->P:I

    .line 6
    .line 7
    add-int/2addr v0, v1

    .line 8
    return v0
.end method

.method public p0(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LQ0/e;->z:Z

    .line 2
    .line 3
    return-void
.end method

.method public q()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LQ0/e;->d0:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public q0(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LQ0/e;->A:Z

    .line 2
    .line 3
    return-void
.end method

.method public r()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LQ0/e;->g0:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public r0(I)V
    .locals 2

    .line 1
    iget-object v0, p0, LQ0/e;->w:[I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    aput p1, v0, v1

    .line 5
    .line 6
    return-void
.end method

.method public s(I)LQ0/e$b;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, LQ0/e;->y()LQ0/e$b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1

    .line 8
    :cond_0
    const/4 v0, 0x1

    .line 9
    if-ne p1, v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, LQ0/e;->M()LQ0/e$b;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_1
    const/4 p1, 0x0

    .line 17
    return-object p1
.end method

.method public s0(I)V
    .locals 2

    .line 1
    iget-object v0, p0, LQ0/e;->w:[I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aput p1, v0, v1

    .line 5
    .line 6
    return-void
.end method

.method public t()F
    .locals 1

    .line 1
    iget v0, p0, LQ0/e;->Q:F

    .line 2
    .line 3
    return v0
.end method

.method public t0(I)V
    .locals 0

    .line 1
    if-gez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    iput p1, p0, LQ0/e;->a0:I

    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    iput p1, p0, LQ0/e;->a0:I

    .line 8
    .line 9
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LQ0/e;->h0:Ljava/lang/String;

    .line 7
    .line 8
    const-string v2, ""

    .line 9
    .line 10
    const-string v3, " "

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    new-instance v1, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    const-string v4, "type: "

    .line 20
    .line 21
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    iget-object v4, p0, LQ0/e;->h0:Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    move-object v1, v2

    .line 38
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    iget-object v1, p0, LQ0/e;->g0:Ljava/lang/String;

    .line 42
    .line 43
    if-eqz v1, :cond_1

    .line 44
    .line 45
    new-instance v1, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 48
    .line 49
    .line 50
    const-string v2, "id: "

    .line 51
    .line 52
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    iget-object v2, p0, LQ0/e;->g0:Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    :cond_1
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    const-string v1, "("

    .line 71
    .line 72
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    iget v1, p0, LQ0/e;->S:I

    .line 76
    .line 77
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    const-string v1, ", "

    .line 81
    .line 82
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    iget v1, p0, LQ0/e;->T:I

    .line 86
    .line 87
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    const-string v1, ") - ("

    .line 91
    .line 92
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    iget v1, p0, LQ0/e;->O:I

    .line 96
    .line 97
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    const-string v1, " x "

    .line 101
    .line 102
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    iget v1, p0, LQ0/e;->P:I

    .line 106
    .line 107
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    const-string v1, ")"

    .line 111
    .line 112
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    return-object v0
.end method

.method public u()I
    .locals 1

    .line 1
    iget v0, p0, LQ0/e;->R:I

    .line 2
    .line 3
    return v0
.end method

.method public u0(I)V
    .locals 0

    .line 1
    if-gez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    iput p1, p0, LQ0/e;->Z:I

    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    iput p1, p0, LQ0/e;->Z:I

    .line 8
    .line 9
    return-void
.end method

.method public v()I
    .locals 2

    .line 1
    iget v0, p0, LQ0/e;->f0:I

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    return v0

    .line 9
    :cond_0
    iget v0, p0, LQ0/e;->P:I

    .line 10
    .line 11
    return v0
.end method

.method public v0(II)V
    .locals 0

    .line 1
    iput p1, p0, LQ0/e;->S:I

    .line 2
    .line 3
    iput p2, p0, LQ0/e;->T:I

    .line 4
    .line 5
    return-void
.end method

.method public w()F
    .locals 1

    .line 1
    iget v0, p0, LQ0/e;->b0:F

    .line 2
    .line 3
    return v0
.end method

.method public w0(LQ0/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LQ0/e;->N:LQ0/e;

    .line 2
    .line 3
    return-void
.end method

.method public x()I
    .locals 1

    .line 1
    iget v0, p0, LQ0/e;->m0:I

    .line 2
    .line 3
    return v0
.end method

.method public x0(F)V
    .locals 0

    .line 1
    iput p1, p0, LQ0/e;->c0:F

    .line 2
    .line 3
    return-void
.end method

.method public y()LQ0/e$b;
    .locals 2

    .line 1
    iget-object v0, p0, LQ0/e;->M:[LQ0/e$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aget-object v0, v0, v1

    .line 5
    .line 6
    return-object v0
.end method

.method public y0(I)V
    .locals 0

    .line 1
    iput p1, p0, LQ0/e;->n0:I

    .line 2
    .line 3
    return-void
.end method

.method public z()I
    .locals 2

    .line 1
    iget-object v0, p0, LQ0/e;->B:LQ0/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, v0, LQ0/d;->e:I

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    iget-object v1, p0, LQ0/e;->D:LQ0/d;

    .line 10
    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    iget v1, v1, LQ0/d;->e:I

    .line 14
    .line 15
    add-int/2addr v0, v1

    .line 16
    :cond_1
    return v0
.end method

.method public z0(II)V
    .locals 0

    .line 1
    iput p1, p0, LQ0/e;->T:I

    .line 2
    .line 3
    sub-int/2addr p2, p1

    .line 4
    iput p2, p0, LQ0/e;->P:I

    .line 5
    .line 6
    iget p1, p0, LQ0/e;->a0:I

    .line 7
    .line 8
    if-ge p2, p1, :cond_0

    .line 9
    .line 10
    iput p1, p0, LQ0/e;->P:I

    .line 11
    .line 12
    :cond_0
    return-void
.end method
