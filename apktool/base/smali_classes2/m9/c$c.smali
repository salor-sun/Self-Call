.class public final Lm9/c$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm9/c;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic q:Lm9/c;


# direct methods
.method public constructor <init>(Lm9/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm9/c$c;->q:Lm9/c;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Landroid/app/Activity;LS9/k;)V
    .locals 4

    .line 1
    const-string v0, "sender"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "payload"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, LS9/k;->a()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    invoke-virtual {p2}, LS9/k;->b()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-virtual {p2}, LS9/k;->c()Landroid/content/Intent;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    const/16 v1, 0x1029

    .line 24
    .line 25
    if-ne p1, v1, :cond_6

    .line 26
    .line 27
    iget-object p1, p0, Lm9/c$c;->q:Lm9/c;

    .line 28
    .line 29
    invoke-static {p1}, Lm9/c;->n(Lm9/c;)LL9/s;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    if-nez p1, :cond_0

    .line 34
    .line 35
    goto :goto_5

    .line 36
    :cond_0
    iget-object p1, p0, Lm9/c$c;->q:Lm9/c;

    .line 37
    .line 38
    invoke-static {p1}, Lm9/c;->n(Lm9/c;)LL9/s;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-static {p1}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    const/4 v1, -0x1

    .line 46
    const/4 v2, 0x0

    .line 47
    if-ne v0, v1, :cond_5

    .line 48
    .line 49
    if-eqz p2, :cond_1

    .line 50
    .line 51
    :try_start_0
    invoke-virtual {p2}, Landroid/content/Intent;->getClipData()Landroid/content/ClipData;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    goto :goto_0

    .line 56
    :catch_0
    move-exception p2

    .line 57
    goto :goto_1

    .line 58
    :cond_1
    move-object v0, v2

    .line 59
    :goto_0
    if-eqz v0, :cond_2

    .line 60
    .line 61
    iget-object v0, p0, Lm9/c$c;->q:Lm9/c;

    .line 62
    .line 63
    invoke-static {v0, p2}, Lm9/c;->o(Lm9/c;Landroid/content/Intent;)V

    .line 64
    .line 65
    .line 66
    goto :goto_4

    .line 67
    :cond_2
    iget-object v0, p0, Lm9/c$c;->q:Lm9/c;

    .line 68
    .line 69
    invoke-static {v0, p2}, Lm9/c;->p(Lm9/c;Landroid/content/Intent;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 70
    .line 71
    .line 72
    goto :goto_4

    .line 73
    :goto_1
    instance-of v0, p2, Lexpo/modules/kotlin/exception/CodedException;

    .line 74
    .line 75
    if-eqz v0, :cond_3

    .line 76
    .line 77
    check-cast p2, Lexpo/modules/kotlin/exception/CodedException;

    .line 78
    .line 79
    goto :goto_3

    .line 80
    :cond_3
    instance-of v0, p2, Ld9/a;

    .line 81
    .line 82
    if-eqz v0, :cond_4

    .line 83
    .line 84
    new-instance v0, Lexpo/modules/kotlin/exception/CodedException;

    .line 85
    .line 86
    check-cast p2, Ld9/a;

    .line 87
    .line 88
    invoke-virtual {p2}, Ld9/a;->a()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    const-string v3, "getCode(...)"

    .line 93
    .line 94
    invoke-static {v1, v3}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    invoke-virtual {p2}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    invoke-direct {v0, v1, v3, p2}, Lexpo/modules/kotlin/exception/CodedException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 106
    .line 107
    .line 108
    :goto_2
    move-object p2, v0

    .line 109
    goto :goto_3

    .line 110
    :cond_4
    new-instance v0, Lexpo/modules/kotlin/exception/UnexpectedException;

    .line 111
    .line 112
    invoke-direct {v0, p2}, Lexpo/modules/kotlin/exception/UnexpectedException;-><init>(Ljava/lang/Throwable;)V

    .line 113
    .line 114
    .line 115
    goto :goto_2

    .line 116
    :goto_3
    invoke-interface {p1, p2}, LL9/s;->h(Lexpo/modules/kotlin/exception/CodedException;)V

    .line 117
    .line 118
    .line 119
    goto :goto_4

    .line 120
    :cond_5
    new-instance p2, Lexpo/modules/documentpicker/DocumentPickerResult;

    .line 121
    .line 122
    const/4 v0, 0x1

    .line 123
    const/4 v1, 0x2

    .line 124
    invoke-direct {p2, v0, v2, v1, v2}, Lexpo/modules/documentpicker/DocumentPickerResult;-><init>(ZLjava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 125
    .line 126
    .line 127
    invoke-interface {p1, p2}, LL9/s;->resolve(Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    :goto_4
    iget-object p1, p0, Lm9/c$c;->q:Lm9/c;

    .line 131
    .line 132
    invoke-static {p1, v2}, Lm9/c;->r(Lm9/c;LL9/s;)V

    .line 133
    .line 134
    .line 135
    :cond_6
    :goto_5
    return-void
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Landroid/app/Activity;

    .line 2
    .line 3
    check-cast p2, LS9/k;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lm9/c$c;->a(Landroid/app/Activity;LS9/k;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, LMa/D;->a:LMa/D;

    .line 9
    .line 10
    return-object p1
.end method
