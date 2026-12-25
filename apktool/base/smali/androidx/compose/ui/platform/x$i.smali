.class final Landroidx/compose/ui/platform/x$i;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lab/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/platform/x;->u0(Landroidx/compose/ui/platform/S0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:Landroidx/compose/ui/platform/S0;

.field final synthetic s:Landroidx/compose/ui/platform/x;


# direct methods
.method constructor <init>(Landroidx/compose/ui/platform/S0;Landroidx/compose/ui/platform/x;)V
    .locals 0

    iput-object p1, p0, Landroidx/compose/ui/platform/x$i;->r:Landroidx/compose/ui/platform/S0;

    iput-object p2, p0, Landroidx/compose/ui/platform/x$i;->s:Landroidx/compose/ui/platform/x;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/x$i;->r:Landroidx/compose/ui/platform/S0;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/platform/S0;->a()Lv0/i;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Landroidx/compose/ui/platform/x$i;->r:Landroidx/compose/ui/platform/S0;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroidx/compose/ui/platform/S0;->e()Lv0/i;

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Landroidx/compose/ui/platform/x$i;->r:Landroidx/compose/ui/platform/S0;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroidx/compose/ui/platform/S0;->b()Ljava/lang/Float;

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Landroidx/compose/ui/platform/x$i;->r:Landroidx/compose/ui/platform/S0;

    .line 17
    .line 18
    invoke-virtual {v0}, Landroidx/compose/ui/platform/S0;->c()Ljava/lang/Float;

    .line 19
    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    cmpg-float v1, v0, v0

    .line 23
    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    cmpg-float v0, v0, v0

    .line 27
    .line 28
    if-nez v0, :cond_0

    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/platform/x$i;->s:Landroidx/compose/ui/platform/x;

    .line 32
    .line 33
    iget-object v1, p0, Landroidx/compose/ui/platform/x$i;->r:Landroidx/compose/ui/platform/S0;

    .line 34
    .line 35
    invoke-virtual {v1}, Landroidx/compose/ui/platform/S0;->d()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    invoke-static {v0, v1}, Landroidx/compose/ui/platform/x;->H(Landroidx/compose/ui/platform/x;I)I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    iget-object v1, p0, Landroidx/compose/ui/platform/x$i;->s:Landroidx/compose/ui/platform/x;

    .line 44
    .line 45
    invoke-static {v1}, Landroidx/compose/ui/platform/x;->v(Landroidx/compose/ui/platform/x;)Lq/n;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    iget-object v2, p0, Landroidx/compose/ui/platform/x$i;->s:Landroidx/compose/ui/platform/x;

    .line 50
    .line 51
    invoke-static {v2}, Landroidx/compose/ui/platform/x;->t(Landroidx/compose/ui/platform/x;)I

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    invoke-virtual {v1, v2}, Lq/n;->b(I)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    check-cast v1, Lv0/u;

    .line 60
    .line 61
    if-eqz v1, :cond_1

    .line 62
    .line 63
    iget-object v2, p0, Landroidx/compose/ui/platform/x$i;->s:Landroidx/compose/ui/platform/x;

    .line 64
    .line 65
    :try_start_0
    invoke-static {v2}, Landroidx/compose/ui/platform/x;->w(Landroidx/compose/ui/platform/x;)Lg1/B;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    if-eqz v3, :cond_1

    .line 70
    .line 71
    invoke-static {v2, v1}, Landroidx/compose/ui/platform/x;->r(Landroidx/compose/ui/platform/x;Lv0/u;)Landroid/graphics/Rect;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-virtual {v3, v1}, Lg1/B;->r0(Landroid/graphics/Rect;)V

    .line 76
    .line 77
    .line 78
    sget-object v1, LMa/D;->a:LMa/D;
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :catch_0
    sget-object v1, LMa/D;->a:LMa/D;

    .line 82
    .line 83
    :cond_1
    :goto_0
    iget-object v1, p0, Landroidx/compose/ui/platform/x$i;->s:Landroidx/compose/ui/platform/x;

    .line 84
    .line 85
    invoke-static {v1}, Landroidx/compose/ui/platform/x;->v(Landroidx/compose/ui/platform/x;)Lq/n;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    iget-object v2, p0, Landroidx/compose/ui/platform/x$i;->s:Landroidx/compose/ui/platform/x;

    .line 90
    .line 91
    invoke-static {v2}, Landroidx/compose/ui/platform/x;->z(Landroidx/compose/ui/platform/x;)I

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    invoke-virtual {v1, v2}, Lq/n;->b(I)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    check-cast v1, Lv0/u;

    .line 100
    .line 101
    if-eqz v1, :cond_2

    .line 102
    .line 103
    iget-object v2, p0, Landroidx/compose/ui/platform/x$i;->s:Landroidx/compose/ui/platform/x;

    .line 104
    .line 105
    :try_start_1
    invoke-static {v2}, Landroidx/compose/ui/platform/x;->x(Landroidx/compose/ui/platform/x;)Lg1/B;

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    if-eqz v3, :cond_2

    .line 110
    .line 111
    invoke-static {v2, v1}, Landroidx/compose/ui/platform/x;->r(Landroidx/compose/ui/platform/x;Lv0/u;)Landroid/graphics/Rect;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    invoke-virtual {v3, v1}, Lg1/B;->r0(Landroid/graphics/Rect;)V

    .line 116
    .line 117
    .line 118
    sget-object v1, LMa/D;->a:LMa/D;
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_1

    .line 119
    .line 120
    goto :goto_1

    .line 121
    :catch_1
    sget-object v1, LMa/D;->a:LMa/D;

    .line 122
    .line 123
    :cond_2
    :goto_1
    iget-object v1, p0, Landroidx/compose/ui/platform/x$i;->s:Landroidx/compose/ui/platform/x;

    .line 124
    .line 125
    invoke-virtual {v1}, Landroidx/compose/ui/platform/x;->f0()Landroidx/compose/ui/platform/AndroidComposeView;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    invoke-virtual {v1}, Landroid/view/View;->invalidate()V

    .line 130
    .line 131
    .line 132
    iget-object v1, p0, Landroidx/compose/ui/platform/x$i;->s:Landroidx/compose/ui/platform/x;

    .line 133
    .line 134
    invoke-static {v1}, Landroidx/compose/ui/platform/x;->v(Landroidx/compose/ui/platform/x;)Lq/n;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    invoke-virtual {v1, v0}, Lq/n;->b(I)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    check-cast v0, Lv0/u;

    .line 143
    .line 144
    if-eqz v0, :cond_3

    .line 145
    .line 146
    invoke-virtual {v0}, Lv0/u;->b()Lv0/s;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    if-eqz v0, :cond_3

    .line 151
    .line 152
    invoke-virtual {v0}, Lv0/s;->s()Lo0/I;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    if-eqz v0, :cond_3

    .line 157
    .line 158
    iget-object v1, p0, Landroidx/compose/ui/platform/x$i;->s:Landroidx/compose/ui/platform/x;

    .line 159
    .line 160
    invoke-static {v1, v0}, Landroidx/compose/ui/platform/x;->E(Landroidx/compose/ui/platform/x;Lo0/I;)V

    .line 161
    .line 162
    .line 163
    :cond_3
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/platform/x$i;->a()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LMa/D;->a:LMa/D;

    .line 5
    .line 6
    return-object v0
.end method
