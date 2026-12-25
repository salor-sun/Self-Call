.class final Lu9/j$e;
.super LSa/m;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lu9/j;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field u:I

.field private synthetic v:Ljava/lang/Object;

.field final synthetic w:Lu9/j;

.field final synthetic x:LL9/s;


# direct methods
.method constructor <init>(Lu9/j;LL9/s;LQa/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lu9/j$e;->w:Lu9/j;

    .line 2
    .line 3
    iput-object p2, p0, Lu9/j$e;->x:LL9/s;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, LSa/m;-><init>(ILQa/e;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final m(Ljava/lang/Object;LQa/e;)LQa/e;
    .locals 3

    .line 1
    new-instance v0, Lu9/j$e;

    .line 2
    .line 3
    iget-object v1, p0, Lu9/j$e;->w:Lu9/j;

    .line 4
    .line 5
    iget-object v2, p0, Lu9/j$e;->x:LL9/s;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, p2}, Lu9/j$e;-><init>(Lu9/j;LL9/s;LQa/e;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lu9/j$e;->v:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
.end method

.method public final t(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lu9/j$e;->u:I

    .line 6
    .line 7
    const-string v2, "showAlternativeBillingDialogAndroid"

    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    const/4 v4, 0x0

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    if-ne v1, v3, :cond_0

    .line 14
    .line 15
    :try_start_0
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    .line 17
    .line 18
    goto :goto_1

    .line 19
    :catch_0
    move-exception p1

    .line 20
    goto/16 :goto_2

    .line 21
    .line 22
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 23
    .line 24
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 25
    .line 26
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p1

    .line 30
    :cond_1
    invoke-static {p1}, LMa/r;->b(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lu9/j$e;->v:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast p1, Lxc/N;

    .line 36
    .line 37
    :try_start_1
    iget-object p1, p0, Lu9/j$e;->w:Lu9/j;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 38
    .line 39
    :try_start_2
    sget-object v1, LMa/q;->r:LMa/q$a;

    .line 40
    .line 41
    invoke-static {p1}, Lu9/j;->r(Lu9/j;)Landroid/app/Activity;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-static {p1}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 49
    goto :goto_0

    .line 50
    :catchall_0
    move-exception p1

    .line 51
    :try_start_3
    sget-object v1, LMa/q;->r:LMa/q$a;

    .line 52
    .line 53
    invoke-static {p1}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-static {p1}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    :goto_0
    invoke-static {p1}, LMa/q;->d(Ljava/lang/Object;)Ljava/lang/Throwable;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    if-eqz v1, :cond_2

    .line 66
    .line 67
    sget-object v5, Lu9/g;->a:Lu9/g;

    .line 68
    .line 69
    const-string v6, "showAlternativeBillingDialogAndroid activity"

    .line 70
    .line 71
    invoke-virtual {v5, v6, v1}, Lu9/g;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 72
    .line 73
    .line 74
    :cond_2
    invoke-static {p1}, LMa/q;->f(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    if-eqz v1, :cond_3

    .line 79
    .line 80
    move-object p1, v4

    .line 81
    :cond_3
    check-cast p1, Landroid/app/Activity;

    .line 82
    .line 83
    if-nez p1, :cond_4

    .line 84
    .line 85
    iget-object p1, p0, Lu9/j$e;->x:LL9/s;

    .line 86
    .line 87
    sget-object v0, LM8/T$z;->z:LM8/T$z$a;

    .line 88
    .line 89
    invoke-virtual {v0}, LM8/T$z$a;->a()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    const-string v1, "Activity not available"

    .line 94
    .line 95
    invoke-interface {p1, v0, v1, v4}, LL9/s;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 96
    .line 97
    .line 98
    sget-object p1, LMa/D;->a:LMa/D;

    .line 99
    .line 100
    return-object p1

    .line 101
    :cond_4
    iget-object v1, p0, Lu9/j$e;->w:Lu9/j;

    .line 102
    .line 103
    invoke-static {v1}, Lu9/j;->u(Lu9/j;)LM8/i0;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    invoke-virtual {v1, p1}, LM8/i0;->J1(Landroid/app/Activity;)V

    .line 108
    .line 109
    .line 110
    iget-object v1, p0, Lu9/j$e;->w:Lu9/j;

    .line 111
    .line 112
    invoke-static {v1}, Lu9/j;->u(Lu9/j;)LM8/i0;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    iput v3, p0, Lu9/j$e;->u:I

    .line 117
    .line 118
    invoke-virtual {v1, p1, p0}, LM8/i0;->K1(Landroid/app/Activity;LQa/e;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    if-ne p1, v0, :cond_5

    .line 123
    .line 124
    return-object v0

    .line 125
    :cond_5
    :goto_1
    check-cast p1, Ljava/lang/Boolean;

    .line 126
    .line 127
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 128
    .line 129
    .line 130
    move-result p1

    .line 131
    sget-object v0, Lu9/g;->a:Lu9/g;

    .line 132
    .line 133
    invoke-static {p1}, LSa/b;->a(Z)Ljava/lang/Boolean;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    invoke-virtual {v0, v2, v1}, Lu9/g;->d(Ljava/lang/String;Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    iget-object v0, p0, Lu9/j$e;->x:LL9/s;

    .line 141
    .line 142
    invoke-interface {v0, p1}, LL9/s;->a(Z)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 143
    .line 144
    .line 145
    goto :goto_3

    .line 146
    :goto_2
    sget-object v0, Lu9/g;->a:Lu9/g;

    .line 147
    .line 148
    invoke-virtual {v0, v2, p1}, Lu9/g;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 149
    .line 150
    .line 151
    iget-object v0, p0, Lu9/j$e;->x:LL9/s;

    .line 152
    .line 153
    sget-object v1, LM8/T$z;->z:LM8/T$z$a;

    .line 154
    .line 155
    invoke-virtual {v1}, LM8/T$z$a;->a()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    invoke-interface {v0, v1, p1, v4}, LL9/s;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 164
    .line 165
    .line 166
    :goto_3
    sget-object p1, LMa/D;->a:LMa/D;

    .line 167
    .line 168
    return-object p1
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lxc/N;

    .line 2
    .line 3
    check-cast p2, LQa/e;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lu9/j$e;->z(Lxc/N;LQa/e;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final z(Lxc/N;LQa/e;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lu9/j$e;->m(Ljava/lang/Object;LQa/e;)LQa/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lu9/j$e;

    .line 6
    .line 7
    sget-object p2, LMa/D;->a:LMa/D;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lu9/j$e;->t(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
