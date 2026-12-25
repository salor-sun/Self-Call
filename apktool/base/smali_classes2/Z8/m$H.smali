.class public final LZ8/m$H;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ8/m;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic q:LZ8/m;


# direct methods
.method public constructor <init>(LZ8/m;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ8/m$H;->q:LZ8/m;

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
    const/16 v1, 0x859

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    if-eq p1, v1, :cond_0

    .line 27
    .line 28
    const/16 v1, 0x85b

    .line 29
    .line 30
    if-eq p1, v1, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    iget-object v1, p0, LZ8/m$H;->q:LZ8/m;

    .line 34
    .line 35
    invoke-static {v1}, LZ8/m;->w(LZ8/m;)LL9/s;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    if-nez v1, :cond_1

    .line 40
    .line 41
    goto :goto_4

    .line 42
    :cond_1
    const/4 v3, 0x0

    .line 43
    invoke-interface {v1, v3}, LL9/s;->c(I)V

    .line 44
    .line 45
    .line 46
    iget-object v1, p0, LZ8/m$H;->q:LZ8/m;

    .line 47
    .line 48
    invoke-static {v1, v2}, LZ8/m;->G(LZ8/m;LL9/s;)V

    .line 49
    .line 50
    .line 51
    :goto_0
    const/16 v1, 0x85a

    .line 52
    .line 53
    if-ne p1, v1, :cond_6

    .line 54
    .line 55
    iget-object p1, p0, LZ8/m$H;->q:LZ8/m;

    .line 56
    .line 57
    invoke-static {p1}, LZ8/m;->x(LZ8/m;)LL9/s;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    if-nez p1, :cond_2

    .line 62
    .line 63
    goto :goto_4

    .line 64
    :cond_2
    const/4 v1, -0x1

    .line 65
    if-ne v0, v1, :cond_5

    .line 66
    .line 67
    if-eqz p2, :cond_3

    .line 68
    .line 69
    invoke-virtual {p2}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    if-eqz p2, :cond_3

    .line 74
    .line 75
    invoke-virtual {p2}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    goto :goto_1

    .line 80
    :cond_3
    move-object p2, v2

    .line 81
    :goto_1
    iget-object v0, p0, LZ8/m$H;->q:LZ8/m;

    .line 82
    .line 83
    invoke-static {}, LZ8/n;->b()Ljava/util/Set;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    invoke-static {v0, p2, v1}, LZ8/m;->u(LZ8/m;Ljava/lang/String;Ljava/util/Set;)LZ8/c;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    if-eqz p2, :cond_4

    .line 92
    .line 93
    invoke-static {}, LZ8/n;->b()Ljava/util/Set;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-virtual {p2, v0}, LZ8/c;->L(Ljava/util/Set;)Landroid/os/Bundle;

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    goto :goto_2

    .line 102
    :cond_4
    move-object p2, v2

    .line 103
    :goto_2
    invoke-interface {p1, p2}, LL9/s;->resolve(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    goto :goto_3

    .line 107
    :cond_5
    invoke-interface {p1}, LL9/s;->b()V

    .line 108
    .line 109
    .line 110
    :goto_3
    iget-object p1, p0, LZ8/m$H;->q:LZ8/m;

    .line 111
    .line 112
    invoke-static {p1, v2}, LZ8/m;->H(LZ8/m;LL9/s;)V

    .line 113
    .line 114
    .line 115
    :cond_6
    :goto_4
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
    invoke-virtual {p0, p1, p2}, LZ8/m$H;->a(Landroid/app/Activity;LS9/k;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, LMa/D;->a:LMa/D;

    .line 9
    .line 10
    return-object p1
.end method
