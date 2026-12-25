.class final Landroidx/compose/ui/layout/u$b;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/layout/u;-><init>(Landroidx/compose/ui/layout/f;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:Landroidx/compose/ui/layout/u;

.field final synthetic s:Landroidx/compose/ui/layout/f;


# direct methods
.method constructor <init>(Landroidx/compose/ui/layout/u;Landroidx/compose/ui/layout/f;)V
    .locals 0

    iput-object p1, p0, Landroidx/compose/ui/layout/u$b;->r:Landroidx/compose/ui/layout/u;

    iput-object p2, p0, Landroidx/compose/ui/layout/u$b;->s:Landroidx/compose/ui/layout/f;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a(Lm0/y;)V
    .locals 13

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/u$b;->r:Landroidx/compose/ui/layout/u;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/layout/u;->O1()LG/x0;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v1}, LG/x0;->d()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    invoke-virtual {v0, v1}, Landroidx/compose/ui/layout/u;->R1(I)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Landroidx/compose/ui/layout/u$b;->r:Landroidx/compose/ui/layout/u;

    .line 15
    .line 16
    invoke-virtual {v0}, Landroidx/compose/ui/layout/u;->P1()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-lez v0, :cond_2

    .line 21
    .line 22
    invoke-interface {p1}, Lm0/y;->v()Lm0/i;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-interface {v0}, Lm0/i;->g()J

    .line 27
    .line 28
    .line 29
    move-result-wide v0

    .line 30
    iget-object v2, p0, Landroidx/compose/ui/layout/u$b;->s:Landroidx/compose/ui/layout/f;

    .line 31
    .line 32
    invoke-virtual {v2}, Landroidx/compose/ui/layout/f;->e()Lq/Z;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    const/16 v3, 0x20

    .line 37
    .line 38
    shr-long v3, v0, v3

    .line 39
    .line 40
    long-to-int v9, v3

    .line 41
    const-wide v3, 0xffffffffL

    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    and-long/2addr v0, v3

    .line 47
    long-to-int v10, v0

    .line 48
    invoke-static {}, Landroidx/compose/ui/layout/B;->a()[Landroidx/compose/ui/layout/z;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    array-length v1, v0

    .line 53
    const/4 v3, 0x0

    .line 54
    move v4, v3

    .line 55
    :goto_0
    if-ge v4, v1, :cond_1

    .line 56
    .line 57
    aget-object v11, v0, v4

    .line 58
    .line 59
    invoke-virtual {v2, v11}, Lq/Z;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    invoke-static {v5}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    move-object v12, v5

    .line 67
    check-cast v12, Lm0/C;

    .line 68
    .line 69
    invoke-interface {v11}, Landroidx/compose/ui/layout/z;->a()Landroidx/compose/ui/layout/o;

    .line 70
    .line 71
    .line 72
    move-result-object v6

    .line 73
    invoke-virtual {v12}, Lm0/C;->a()J

    .line 74
    .line 75
    .line 76
    move-result-wide v7

    .line 77
    move-object v5, p1

    .line 78
    invoke-static/range {v5 .. v10}, Landroidx/compose/ui/layout/B;->d(Lm0/y;Landroidx/compose/ui/layout/o;JII)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v12}, Lm0/C;->g()Z

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    if-eqz p1, :cond_0

    .line 86
    .line 87
    invoke-virtual {v12}, Lm0/C;->c()Landroidx/compose/ui/layout/o;

    .line 88
    .line 89
    .line 90
    move-result-object v6

    .line 91
    invoke-virtual {v12}, Lm0/C;->d()J

    .line 92
    .line 93
    .line 94
    move-result-wide v7

    .line 95
    invoke-static/range {v5 .. v10}, Landroidx/compose/ui/layout/B;->d(Lm0/y;Landroidx/compose/ui/layout/o;JII)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v12}, Lm0/C;->e()Landroidx/compose/ui/layout/o;

    .line 99
    .line 100
    .line 101
    move-result-object v6

    .line 102
    invoke-virtual {v12}, Lm0/C;->f()J

    .line 103
    .line 104
    .line 105
    move-result-wide v7

    .line 106
    invoke-static/range {v5 .. v10}, Landroidx/compose/ui/layout/B;->d(Lm0/y;Landroidx/compose/ui/layout/o;JII)V

    .line 107
    .line 108
    .line 109
    :cond_0
    invoke-interface {v11}, Landroidx/compose/ui/layout/z;->b()Landroidx/compose/ui/layout/o;

    .line 110
    .line 111
    .line 112
    move-result-object v6

    .line 113
    invoke-virtual {v12}, Lm0/C;->b()J

    .line 114
    .line 115
    .line 116
    move-result-wide v7

    .line 117
    invoke-static/range {v5 .. v10}, Landroidx/compose/ui/layout/B;->d(Lm0/y;Landroidx/compose/ui/layout/o;JII)V

    .line 118
    .line 119
    .line 120
    add-int/lit8 v4, v4, 0x1

    .line 121
    .line 122
    move-object p1, v5

    .line 123
    goto :goto_0

    .line 124
    :cond_1
    move-object v5, p1

    .line 125
    iget-object p1, p0, Landroidx/compose/ui/layout/u$b;->r:Landroidx/compose/ui/layout/u;

    .line 126
    .line 127
    invoke-virtual {p1}, Landroidx/compose/ui/layout/u;->M1()Lq/L;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    invoke-virtual {p1}, Lq/U;->g()Z

    .line 132
    .line 133
    .line 134
    move-result p1

    .line 135
    if-eqz p1, :cond_2

    .line 136
    .line 137
    iget-object p1, p0, Landroidx/compose/ui/layout/u$b;->r:Landroidx/compose/ui/layout/u;

    .line 138
    .line 139
    invoke-virtual {p1}, Landroidx/compose/ui/layout/u;->M1()Lq/L;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    iget-object v0, p0, Landroidx/compose/ui/layout/u$b;->r:Landroidx/compose/ui/layout/u;

    .line 144
    .line 145
    iget-object v1, p1, Lq/U;->a:[Ljava/lang/Object;

    .line 146
    .line 147
    iget p1, p1, Lq/U;->b:I

    .line 148
    .line 149
    :goto_1
    if-ge v3, p1, :cond_2

    .line 150
    .line 151
    aget-object v2, v1, v3

    .line 152
    .line 153
    check-cast v2, LG/z0;

    .line 154
    .line 155
    invoke-virtual {v0}, Landroidx/compose/ui/layout/u;->N1()Ljava/util/List;

    .line 156
    .line 157
    .line 158
    move-result-object v4

    .line 159
    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v4

    .line 163
    check-cast v4, Landroidx/compose/ui/layout/o;

    .line 164
    .line 165
    invoke-interface {v2}, LG/z0;->getValue()Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v2

    .line 169
    check-cast v2, Landroid/graphics/Rect;

    .line 170
    .line 171
    invoke-interface {v4}, Landroidx/compose/ui/layout/o;->a()Landroidx/compose/ui/layout/y;

    .line 172
    .line 173
    .line 174
    move-result-object v6

    .line 175
    iget v7, v2, Landroid/graphics/Rect;->left:I

    .line 176
    .line 177
    int-to-float v7, v7

    .line 178
    invoke-interface {v5, v6, v7}, Lm0/y;->o0(Landroidx/compose/ui/layout/s;F)V

    .line 179
    .line 180
    .line 181
    invoke-interface {v4}, Landroidx/compose/ui/layout/o;->b()Landroidx/compose/ui/layout/c;

    .line 182
    .line 183
    .line 184
    move-result-object v6

    .line 185
    iget v7, v2, Landroid/graphics/Rect;->top:I

    .line 186
    .line 187
    int-to-float v7, v7

    .line 188
    invoke-interface {v5, v6, v7}, Lm0/y;->o0(Landroidx/compose/ui/layout/s;F)V

    .line 189
    .line 190
    .line 191
    invoke-interface {v4}, Landroidx/compose/ui/layout/o;->c()Landroidx/compose/ui/layout/y;

    .line 192
    .line 193
    .line 194
    move-result-object v6

    .line 195
    iget v7, v2, Landroid/graphics/Rect;->right:I

    .line 196
    .line 197
    int-to-float v7, v7

    .line 198
    invoke-interface {v5, v6, v7}, Lm0/y;->o0(Landroidx/compose/ui/layout/s;F)V

    .line 199
    .line 200
    .line 201
    invoke-interface {v4}, Landroidx/compose/ui/layout/o;->d()Landroidx/compose/ui/layout/c;

    .line 202
    .line 203
    .line 204
    move-result-object v4

    .line 205
    iget v2, v2, Landroid/graphics/Rect;->bottom:I

    .line 206
    .line 207
    int-to-float v2, v2

    .line 208
    invoke-interface {v5, v4, v2}, Lm0/y;->o0(Landroidx/compose/ui/layout/s;F)V

    .line 209
    .line 210
    .line 211
    add-int/lit8 v3, v3, 0x1

    .line 212
    .line 213
    goto :goto_1

    .line 214
    :cond_2
    return-void
.end method

.method public bridge synthetic c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lm0/y;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/ui/layout/u$b;->a(Lm0/y;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, LMa/D;->a:LMa/D;

    .line 7
    .line 8
    return-object p1
.end method
