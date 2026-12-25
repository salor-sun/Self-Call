.class final LE/d$a$a$a;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/d$a$a;->a(LG/m;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:Ly/D;

.field final synthetic s:Lab/o;

.field final synthetic t:I


# direct methods
.method constructor <init>(Ly/D;Lab/o;I)V
    .locals 0

    .line 1
    iput-object p1, p0, LE/d$a$a$a;->r:Ly/D;

    .line 2
    .line 3
    iput-object p2, p0, LE/d$a$a$a;->s:Lab/o;

    .line 4
    .line 5
    iput p3, p0, LE/d$a$a$a;->t:I

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    .line 9
    .line 10
    .line 11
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
    sget-object p2, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 19
    .line 20
    sget-object v0, LE/b;->a:LE/b;

    .line 21
    .line 22
    invoke-virtual {v0}, LE/b;->e()F

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    invoke-virtual {v0}, LE/b;->d()F

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    invoke-static {p2, v1, v0}, Landroidx/compose/foundation/layout/m;->a(Landroidx/compose/ui/e;FF)Landroidx/compose/ui/e;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    iget-object v0, p0, LE/d$a$a$a;->r:Ly/D;

    .line 35
    .line 36
    invoke-static {p2, v0}, Landroidx/compose/foundation/layout/h;->f(Landroidx/compose/ui/e;Ly/D;)Landroidx/compose/ui/e;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    sget-object v0, Ly/b;->a:Ly/b;

    .line 41
    .line 42
    invoke-virtual {v0}, Ly/b;->a()Ly/b$e;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    sget-object v1, LT/d;->a:LT/d$a;

    .line 47
    .line 48
    invoke-virtual {v1}, LT/d$a;->h()LT/d$c;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    iget-object v2, p0, LE/d$a$a$a;->s:Lab/o;

    .line 53
    .line 54
    iget v3, p0, LE/d$a$a$a;->t:I

    .line 55
    .line 56
    shr-int/lit8 v3, v3, 0x12

    .line 57
    .line 58
    and-int/lit16 v3, v3, 0x1c00

    .line 59
    .line 60
    const v4, -0x769cf3ea

    .line 61
    .line 62
    .line 63
    invoke-interface {p1, v4}, LG/m;->B(I)V

    .line 64
    .line 65
    .line 66
    const/4 v4, 0x0

    .line 67
    invoke-static {v0, v1, p1, v4}, Ly/J;->b(Ly/b$d;LT/d$c;LG/m;I)Lm0/s;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    const v1, 0x520574f7

    .line 72
    .line 73
    .line 74
    invoke-interface {p1, v1}, LG/m;->B(I)V

    .line 75
    .line 76
    .line 77
    invoke-static {}, Landroidx/compose/ui/platform/q0;->d()LG/W0;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-interface {p1, v1}, LG/m;->R(LG/D;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    check-cast v1, LK0/d;

    .line 86
    .line 87
    invoke-static {}, Landroidx/compose/ui/platform/q0;->h()LG/W0;

    .line 88
    .line 89
    .line 90
    move-result-object v5

    .line 91
    invoke-interface {p1, v5}, LG/m;->R(LG/D;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v5

    .line 95
    check-cast v5, LK0/t;

    .line 96
    .line 97
    sget-object v6, Lo0/g;->k:Lo0/g$a;

    .line 98
    .line 99
    invoke-virtual {v6}, Lo0/g$a;->a()Lab/a;

    .line 100
    .line 101
    .line 102
    move-result-object v7

    .line 103
    invoke-static {p2}, Lm0/n;->a(Landroidx/compose/ui/e;)Lab/o;

    .line 104
    .line 105
    .line 106
    move-result-object p2

    .line 107
    invoke-interface {p1}, LG/m;->l()LG/d;

    .line 108
    .line 109
    .line 110
    move-result-object v8

    .line 111
    if-nez v8, :cond_2

    .line 112
    .line 113
    invoke-static {}, LG/h;->d()V

    .line 114
    .line 115
    .line 116
    :cond_2
    invoke-interface {p1}, LG/m;->J()V

    .line 117
    .line 118
    .line 119
    invoke-interface {p1}, LG/m;->g()Z

    .line 120
    .line 121
    .line 122
    move-result v8

    .line 123
    if-eqz v8, :cond_3

    .line 124
    .line 125
    invoke-interface {p1, v7}, LG/m;->b(Lab/a;)V

    .line 126
    .line 127
    .line 128
    goto :goto_1

    .line 129
    :cond_3
    invoke-interface {p1}, LG/m;->t()V

    .line 130
    .line 131
    .line 132
    :goto_1
    invoke-interface {p1}, LG/m;->K()V

    .line 133
    .line 134
    .line 135
    invoke-static {p1}, LG/g2;->a(LG/m;)LG/m;

    .line 136
    .line 137
    .line 138
    move-result-object v7

    .line 139
    invoke-virtual {v6}, Lo0/g$a;->e()Lkotlin/jvm/functions/Function2;

    .line 140
    .line 141
    .line 142
    move-result-object v8

    .line 143
    invoke-static {v7, v0, v8}, LG/g2;->b(LG/m;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v6}, Lo0/g$a;->c()Lkotlin/jvm/functions/Function2;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    invoke-static {v7, v1, v0}, LG/g2;->b(LG/m;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v6}, Lo0/g$a;->d()Lkotlin/jvm/functions/Function2;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    invoke-static {v7, v5, v0}, LG/g2;->b(LG/m;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 158
    .line 159
    .line 160
    invoke-interface {p1}, LG/m;->d()V

    .line 161
    .line 162
    .line 163
    invoke-static {p1}, LG/y1;->b(LG/m;)LG/m;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    invoke-static {v0}, LG/y1;->a(LG/m;)LG/y1;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 172
    .line 173
    .line 174
    move-result-object v1

    .line 175
    invoke-interface {p2, v0, p1, v1}, Lab/o;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    const p2, 0x7ab4aae9

    .line 179
    .line 180
    .line 181
    invoke-interface {p1, p2}, LG/m;->B(I)V

    .line 182
    .line 183
    .line 184
    const p2, -0x1378c877

    .line 185
    .line 186
    .line 187
    invoke-interface {p1, p2}, LG/m;->B(I)V

    .line 188
    .line 189
    .line 190
    sget-object p2, Ly/N;->a:Ly/N;

    .line 191
    .line 192
    shr-int/lit8 v0, v3, 0x6

    .line 193
    .line 194
    and-int/lit8 v0, v0, 0x70

    .line 195
    .line 196
    or-int/lit8 v0, v0, 0x6

    .line 197
    .line 198
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    invoke-interface {v2, p2, p1, v0}, Lab/o;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    invoke-interface {p1}, LG/m;->V()V

    .line 206
    .line 207
    .line 208
    invoke-interface {p1}, LG/m;->V()V

    .line 209
    .line 210
    .line 211
    invoke-interface {p1}, LG/m;->w()V

    .line 212
    .line 213
    .line 214
    invoke-interface {p1}, LG/m;->V()V

    .line 215
    .line 216
    .line 217
    invoke-interface {p1}, LG/m;->V()V

    .line 218
    .line 219
    .line 220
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
    invoke-virtual {p0, p1, p2}, LE/d$a$a$a;->a(LG/m;I)V

    .line 10
    .line 11
    .line 12
    sget-object p1, LMa/D;->a:LMa/D;

    .line 13
    .line 14
    return-object p1
.end method
