.class public Landroidx/compose/foundation/g;
.super Landroidx/compose/foundation/a;
.source "SourceFile"


# instance fields
.field private final c0:Z

.field private d0:Li0/C;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method private constructor <init>(Lw/k;Lu/p;ZZLjava/lang/String;Lv0/g;Lab/a;)V
    .locals 9

    const/4 v8, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    move v4, p4

    move-object v5, p5

    move-object v6, p6

    move-object/from16 v7, p7

    .line 2
    invoke-direct/range {v0 .. v8}, Landroidx/compose/foundation/a;-><init>(Lw/k;Lu/p;ZZLjava/lang/String;Lv0/g;Lab/a;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 3
    sget-boolean p1, Lu/h;->c:Z

    if-eqz p1, :cond_1

    .line 4
    sget-boolean p1, Lu/h;->k:Z

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 5
    :goto_1
    iput-boolean p1, p0, Landroidx/compose/foundation/g;->c0:Z

    return-void
.end method

.method public synthetic constructor <init>(Lw/k;Lu/p;ZZLjava/lang/String;Lv0/g;Lab/a;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p7}, Landroidx/compose/foundation/g;-><init>(Lw/k;Lu/p;ZZLjava/lang/String;Lv0/g;Lab/a;)V

    return-void
.end method

.method private final z2(J)J
    .locals 8

    .line 1
    invoke-static {}, Landroidx/compose/ui/platform/q0;->m()LG/W0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0, v0}, Lo0/i;->a(Lo0/h;LG/D;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroidx/compose/ui/platform/d1;

    .line 10
    .line 11
    invoke-interface {v0}, Landroidx/compose/ui/platform/d1;->d()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    invoke-static {p0}, Lo0/k;->j(Lo0/j;)LK0/d;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-interface {v2, v0, v1}, LK0/d;->Z0(J)J

    .line 20
    .line 21
    .line 22
    move-result-wide v0

    .line 23
    const/16 v2, 0x20

    .line 24
    .line 25
    shr-long v3, v0, v2

    .line 26
    .line 27
    long-to-int v3, v3

    .line 28
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    shr-long v4, p1, v2

    .line 33
    .line 34
    long-to-int v4, v4

    .line 35
    int-to-float v4, v4

    .line 36
    sub-float/2addr v3, v4

    .line 37
    const/4 v4, 0x0

    .line 38
    invoke-static {v4, v3}, Ljava/lang/Math;->max(FF)F

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    const/high16 v5, 0x40000000    # 2.0f

    .line 43
    .line 44
    div-float/2addr v3, v5

    .line 45
    const-wide v6, 0xffffffffL

    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    and-long/2addr v0, v6

    .line 51
    long-to-int v0, v0

    .line 52
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    and-long/2addr p1, v6

    .line 57
    long-to-int p1, p1

    .line 58
    int-to-float p1, p1

    .line 59
    sub-float/2addr v0, p1

    .line 60
    invoke-static {v4, v0}, Ljava/lang/Math;->max(FF)F

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    div-float/2addr p1, v5

    .line 65
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 66
    .line 67
    .line 68
    move-result p2

    .line 69
    int-to-long v0, p2

    .line 70
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    int-to-long p1, p1

    .line 75
    shl-long/2addr v0, v2

    .line 76
    and-long/2addr p1, v6

    .line 77
    or-long/2addr p1, v0

    .line 78
    invoke-static {p1, p2}, LZ/k;->d(J)J

    .line 79
    .line 80
    .line 81
    move-result-wide p1

    .line 82
    return-wide p1
.end method


# virtual methods
.method public final A2(Lw/k;Lu/p;ZZLjava/lang/String;Lv0/g;Lab/a;)V
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p7}, Landroidx/compose/foundation/a;->y2(Lw/k;Lu/p;ZZLjava/lang/String;Lv0/g;Lab/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public I0(Li0/q;Li0/s;J)V
    .locals 6

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/a;->I0(Li0/q;Li0/s;J)V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Landroidx/compose/foundation/g;->c0:Z

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    goto/16 :goto_4

    .line 9
    .line 10
    :cond_0
    sget-object v0, Li0/s;->r:Li0/s;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    const/4 v2, 0x0

    .line 14
    if-ne p2, v0, :cond_8

    .line 15
    .line 16
    iget-object p2, p0, Landroidx/compose/foundation/g;->d0:Li0/C;

    .line 17
    .line 18
    if-nez p2, :cond_1

    .line 19
    .line 20
    const/4 p2, 0x2

    .line 21
    const/4 p3, 0x1

    .line 22
    invoke-static {p1, p3, v2, p2, v1}, Lv/w;->n(Li0/q;ZZILjava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result p2

    .line 26
    if-eqz p2, :cond_a

    .line 27
    .line 28
    invoke-virtual {p1}, Li0/q;->c()Ljava/util/List;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    check-cast p1, Li0/C;

    .line 37
    .line 38
    invoke-virtual {p1}, Li0/C;->a()V

    .line 39
    .line 40
    .line 41
    iput-object p1, p0, Landroidx/compose/foundation/g;->d0:Li0/C;

    .line 42
    .line 43
    invoke-virtual {p0}, Landroidx/compose/foundation/a;->j2()Z

    .line 44
    .line 45
    .line 46
    move-result p2

    .line 47
    if-eqz p2, :cond_a

    .line 48
    .line 49
    invoke-virtual {p1}, Li0/C;->h()J

    .line 50
    .line 51
    .line 52
    move-result-wide p1

    .line 53
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/a;->o2(J)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :cond_1
    invoke-virtual {p1}, Li0/q;->c()Ljava/util/List;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    move v4, v2

    .line 66
    :goto_0
    if-ge v4, v3, :cond_6

    .line 67
    .line 68
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v5

    .line 72
    check-cast v5, Li0/C;

    .line 73
    .line 74
    invoke-static {v5}, Li0/r;->c(Li0/C;)Z

    .line 75
    .line 76
    .line 77
    move-result v5

    .line 78
    if-nez v5, :cond_5

    .line 79
    .line 80
    invoke-direct {p0, p3, p4}, Landroidx/compose/foundation/g;->z2(J)J

    .line 81
    .line 82
    .line 83
    move-result-wide v3

    .line 84
    invoke-virtual {p1}, Li0/q;->c()Ljava/util/List;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    invoke-interface {p1}, Ljava/util/Collection;->size()I

    .line 89
    .line 90
    .line 91
    move-result p2

    .line 92
    :goto_1
    if-ge v2, p2, :cond_4

    .line 93
    .line 94
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    check-cast v0, Li0/C;

    .line 99
    .line 100
    invoke-virtual {v0}, Li0/C;->o()Z

    .line 101
    .line 102
    .line 103
    move-result v5

    .line 104
    if-nez v5, :cond_3

    .line 105
    .line 106
    invoke-static {v0, p3, p4, v3, v4}, Li0/r;->f(Li0/C;JJ)Z

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    if-eqz v0, :cond_2

    .line 111
    .line 112
    goto :goto_2

    .line 113
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 114
    .line 115
    goto :goto_1

    .line 116
    :cond_3
    :goto_2
    iput-object v1, p0, Landroidx/compose/foundation/g;->d0:Li0/C;

    .line 117
    .line 118
    invoke-virtual {p0}, Landroidx/compose/foundation/a;->m2()V

    .line 119
    .line 120
    .line 121
    :cond_4
    return-void

    .line 122
    :cond_5
    add-int/lit8 v4, v4, 0x1

    .line 123
    .line 124
    goto :goto_0

    .line 125
    :cond_6
    invoke-virtual {p1}, Li0/q;->c()Ljava/util/List;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    check-cast p1, Li0/C;

    .line 134
    .line 135
    invoke-virtual {p1}, Li0/C;->a()V

    .line 136
    .line 137
    .line 138
    invoke-virtual {p0}, Landroidx/compose/foundation/a;->j2()Z

    .line 139
    .line 140
    .line 141
    move-result p1

    .line 142
    if-eqz p1, :cond_7

    .line 143
    .line 144
    invoke-virtual {p2}, Li0/C;->h()J

    .line 145
    .line 146
    .line 147
    move-result-wide p1

    .line 148
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/a;->n2(J)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {p0}, Landroidx/compose/foundation/a;->k2()Lab/a;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    invoke-interface {p1}, Lab/a;->invoke()Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    :cond_7
    iput-object v1, p0, Landroidx/compose/foundation/g;->d0:Li0/C;

    .line 159
    .line 160
    return-void

    .line 161
    :cond_8
    sget-object p3, Li0/s;->s:Li0/s;

    .line 162
    .line 163
    if-ne p2, p3, :cond_a

    .line 164
    .line 165
    iget-object p2, p0, Landroidx/compose/foundation/g;->d0:Li0/C;

    .line 166
    .line 167
    if-eqz p2, :cond_a

    .line 168
    .line 169
    invoke-virtual {p1}, Li0/q;->c()Ljava/util/List;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    invoke-interface {p1}, Ljava/util/Collection;->size()I

    .line 174
    .line 175
    .line 176
    move-result p2

    .line 177
    :goto_3
    if-ge v2, p2, :cond_a

    .line 178
    .line 179
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object p3

    .line 183
    check-cast p3, Li0/C;

    .line 184
    .line 185
    invoke-virtual {p3}, Li0/C;->o()Z

    .line 186
    .line 187
    .line 188
    move-result p4

    .line 189
    if-eqz p4, :cond_9

    .line 190
    .line 191
    iget-object p4, p0, Landroidx/compose/foundation/g;->d0:Li0/C;

    .line 192
    .line 193
    invoke-static {p3, p4}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 194
    .line 195
    .line 196
    move-result p3

    .line 197
    if-nez p3, :cond_9

    .line 198
    .line 199
    iput-object v1, p0, Landroidx/compose/foundation/g;->d0:Li0/C;

    .line 200
    .line 201
    invoke-virtual {p0}, Landroidx/compose/foundation/a;->m2()V

    .line 202
    .line 203
    .line 204
    return-void

    .line 205
    :cond_9
    add-int/lit8 v2, v2, 0x1

    .line 206
    .line 207
    goto :goto_3

    .line 208
    :cond_a
    :goto_4
    return-void
.end method

.method public J0()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/compose/foundation/a;->J0()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Landroidx/compose/foundation/g;->d0:Li0/C;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Landroidx/compose/foundation/g;->d0:Li0/C;

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/compose/foundation/a;->m2()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public e2()Li0/Q;
    .locals 1

    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/g;->c0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroidx/compose/foundation/g$a;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Landroidx/compose/foundation/g$a;-><init>(Landroidx/compose/foundation/g;)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, Li0/O;->a(Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Li0/Q;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    return-object v0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    return-object v0
.end method

.method protected final r2(Landroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    return p1
.end method

.method protected final s2(Landroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/a;->k2()Lab/a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p1}, Lab/a;->invoke()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    return p1
.end method
