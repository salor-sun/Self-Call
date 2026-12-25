.class final LE/V$e;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/V;->b(Landroidx/compose/ui/e;La0/x0;JJLu/c;FLandroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;LG/m;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:Landroidx/compose/ui/e;

.field final synthetic s:F

.field final synthetic t:La0/x0;

.field final synthetic u:J

.field final synthetic v:Landroidx/compose/ui/e;

.field final synthetic w:Lkotlin/jvm/functions/Function2;

.field final synthetic x:I


# direct methods
.method constructor <init>(Landroidx/compose/ui/e;FLa0/x0;Lu/c;JLandroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;I)V
    .locals 0

    .line 1
    iput-object p1, p0, LE/V$e;->r:Landroidx/compose/ui/e;

    .line 2
    .line 3
    iput p2, p0, LE/V$e;->s:F

    .line 4
    .line 5
    iput-object p3, p0, LE/V$e;->t:La0/x0;

    .line 6
    .line 7
    iput-wide p5, p0, LE/V$e;->u:J

    .line 8
    .line 9
    iput-object p7, p0, LE/V$e;->v:Landroidx/compose/ui/e;

    .line 10
    .line 11
    iput-object p8, p0, LE/V$e;->w:Lkotlin/jvm/functions/Function2;

    .line 12
    .line 13
    iput p9, p0, LE/V$e;->x:I

    .line 14
    .line 15
    const/4 p1, 0x2

    .line 16
    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final a(LG/m;I)V
    .locals 9

    .line 1
    and-int/lit8 p2, p2, 0xb

    .line 2
    .line 3
    xor-int/lit8 p2, p2, 0x2

    .line 4
    .line 5
    if-nez p2, :cond_1

    .line 6
    .line 7
    invoke-interface {p1}, LG/m;->k()Z

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    if-nez p2, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-interface {p1}, LG/m;->M()V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_1
    :goto_0
    iget-object p2, p0, LE/V$e;->r:Landroidx/compose/ui/e;

    .line 19
    .line 20
    iget v0, p0, LE/V$e;->s:F

    .line 21
    .line 22
    iget-object v1, p0, LE/V$e;->t:La0/x0;

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    invoke-static {p2, v0, v1, v2}, LX/d;->b(Landroidx/compose/ui/e;FLa0/x0;Z)Landroidx/compose/ui/e;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    sget-object v0, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 30
    .line 31
    invoke-interface {p2, v0}, Landroidx/compose/ui/e;->c(Landroidx/compose/ui/e;)Landroidx/compose/ui/e;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    iget-wide v0, p0, LE/V$e;->u:J

    .line 36
    .line 37
    iget-object v3, p0, LE/V$e;->t:La0/x0;

    .line 38
    .line 39
    invoke-static {p2, v0, v1, v3}, Landroidx/compose/foundation/b;->a(Landroidx/compose/ui/e;JLa0/x0;)Landroidx/compose/ui/e;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    iget-object v0, p0, LE/V$e;->t:La0/x0;

    .line 44
    .line 45
    invoke-static {p2, v0}, LX/a;->a(Landroidx/compose/ui/e;La0/x0;)Landroidx/compose/ui/e;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    iget-object v0, p0, LE/V$e;->v:Landroidx/compose/ui/e;

    .line 50
    .line 51
    invoke-interface {p2, v0}, Landroidx/compose/ui/e;->c(Landroidx/compose/ui/e;)Landroidx/compose/ui/e;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    iget-object v0, p0, LE/V$e;->w:Lkotlin/jvm/functions/Function2;

    .line 56
    .line 57
    iget v1, p0, LE/V$e;->x:I

    .line 58
    .line 59
    const v3, -0x76a43a57

    .line 60
    .line 61
    .line 62
    invoke-interface {p1, v3}, LG/m;->B(I)V

    .line 63
    .line 64
    .line 65
    sget-object v3, LT/d;->a:LT/d$a;

    .line 66
    .line 67
    invoke-virtual {v3}, LT/d$a;->n()LT/d;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    const/16 v4, 0x30

    .line 72
    .line 73
    const/4 v5, 0x1

    .line 74
    invoke-static {v3, v5, p1, v4}, Ly/f;->k(LT/d;ZLG/m;I)Lm0/s;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    const v4, 0x520574f7

    .line 79
    .line 80
    .line 81
    invoke-interface {p1, v4}, LG/m;->B(I)V

    .line 82
    .line 83
    .line 84
    invoke-static {}, Landroidx/compose/ui/platform/q0;->d()LG/W0;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    invoke-interface {p1, v4}, LG/m;->R(LG/D;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    check-cast v4, LK0/d;

    .line 93
    .line 94
    invoke-static {}, Landroidx/compose/ui/platform/q0;->h()LG/W0;

    .line 95
    .line 96
    .line 97
    move-result-object v5

    .line 98
    invoke-interface {p1, v5}, LG/m;->R(LG/D;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v5

    .line 102
    check-cast v5, LK0/t;

    .line 103
    .line 104
    sget-object v6, Lo0/g;->k:Lo0/g$a;

    .line 105
    .line 106
    invoke-virtual {v6}, Lo0/g$a;->a()Lab/a;

    .line 107
    .line 108
    .line 109
    move-result-object v7

    .line 110
    invoke-static {p2}, Lm0/n;->a(Landroidx/compose/ui/e;)Lab/o;

    .line 111
    .line 112
    .line 113
    move-result-object p2

    .line 114
    invoke-interface {p1}, LG/m;->l()LG/d;

    .line 115
    .line 116
    .line 117
    move-result-object v8

    .line 118
    if-nez v8, :cond_2

    .line 119
    .line 120
    invoke-static {}, LG/h;->d()V

    .line 121
    .line 122
    .line 123
    :cond_2
    invoke-interface {p1}, LG/m;->J()V

    .line 124
    .line 125
    .line 126
    invoke-interface {p1}, LG/m;->g()Z

    .line 127
    .line 128
    .line 129
    move-result v8

    .line 130
    if-eqz v8, :cond_3

    .line 131
    .line 132
    invoke-interface {p1, v7}, LG/m;->b(Lab/a;)V

    .line 133
    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_3
    invoke-interface {p1}, LG/m;->t()V

    .line 137
    .line 138
    .line 139
    :goto_1
    invoke-interface {p1}, LG/m;->K()V

    .line 140
    .line 141
    .line 142
    invoke-static {p1}, LG/g2;->a(LG/m;)LG/m;

    .line 143
    .line 144
    .line 145
    move-result-object v7

    .line 146
    invoke-virtual {v6}, Lo0/g$a;->e()Lkotlin/jvm/functions/Function2;

    .line 147
    .line 148
    .line 149
    move-result-object v8

    .line 150
    invoke-static {v7, v3, v8}, LG/g2;->b(LG/m;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v6}, Lo0/g$a;->c()Lkotlin/jvm/functions/Function2;

    .line 154
    .line 155
    .line 156
    move-result-object v3

    .line 157
    invoke-static {v7, v4, v3}, LG/g2;->b(LG/m;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v6}, Lo0/g$a;->d()Lkotlin/jvm/functions/Function2;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    invoke-static {v7, v5, v3}, LG/g2;->b(LG/m;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 165
    .line 166
    .line 167
    invoke-interface {p1}, LG/m;->d()V

    .line 168
    .line 169
    .line 170
    invoke-static {p1}, LG/y1;->b(LG/m;)LG/m;

    .line 171
    .line 172
    .line 173
    move-result-object v3

    .line 174
    invoke-static {v3}, LG/y1;->a(LG/m;)LG/y1;

    .line 175
    .line 176
    .line 177
    move-result-object v3

    .line 178
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 179
    .line 180
    .line 181
    move-result-object v2

    .line 182
    invoke-interface {p2, v3, p1, v2}, Lab/o;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    const p2, 0x7ab4aae9

    .line 186
    .line 187
    .line 188
    invoke-interface {p1, p2}, LG/m;->B(I)V

    .line 189
    .line 190
    .line 191
    const p2, -0x4ab8dd79

    .line 192
    .line 193
    .line 194
    invoke-interface {p1, p2}, LG/m;->B(I)V

    .line 195
    .line 196
    .line 197
    sget-object p2, Ly/k;->a:Ly/k;

    .line 198
    .line 199
    const p2, 0x59c35f22

    .line 200
    .line 201
    .line 202
    invoke-interface {p1, p2}, LG/m;->B(I)V

    .line 203
    .line 204
    .line 205
    shr-int/lit8 p2, v1, 0x15

    .line 206
    .line 207
    and-int/lit8 p2, p2, 0xe

    .line 208
    .line 209
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 210
    .line 211
    .line 212
    move-result-object p2

    .line 213
    invoke-interface {v0, p1, p2}, Lkotlin/jvm/functions/Function2;->w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    invoke-interface {p1}, LG/m;->V()V

    .line 217
    .line 218
    .line 219
    invoke-interface {p1}, LG/m;->V()V

    .line 220
    .line 221
    .line 222
    invoke-interface {p1}, LG/m;->V()V

    .line 223
    .line 224
    .line 225
    invoke-interface {p1}, LG/m;->w()V

    .line 226
    .line 227
    .line 228
    invoke-interface {p1}, LG/m;->V()V

    .line 229
    .line 230
    .line 231
    invoke-interface {p1}, LG/m;->V()V

    .line 232
    .line 233
    .line 234
    return-void
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LG/m;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    invoke-virtual {p0, p1, p2}, LE/V$e;->a(LG/m;I)V

    .line 10
    .line 11
    .line 12
    sget-object p1, LMa/D;->a:LMa/D;

    .line 13
    .line 14
    return-object p1
.end method
