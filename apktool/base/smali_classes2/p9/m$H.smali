.class public final Lp9/m$H;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lp9/m;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic q:Lp9/m;


# direct methods
.method public constructor <init>(Lp9/m;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp9/m$H;->q:Lp9/m;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a([Ljava/lang/Object;LL9/s;)V
    .locals 2

    .line 1
    const-string v0, "<unused var>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "promise"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    check-cast p2, Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {p2}, Lp9/n;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iget-object v0, p0, Lp9/m$H;->q:Lp9/m;

    .line 22
    .line 23
    invoke-static {p1}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    sget-object v1, LH9/c;->r:LH9/c;

    .line 27
    .line 28
    invoke-static {v0, p1, v1}, Lp9/m;->s(Lp9/m;Landroid/net/Uri;LH9/c;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lp9/m$H;->q:Lp9/m;

    .line 32
    .line 33
    sget-object v1, LH9/c;->q:LH9/c;

    .line 34
    .line 35
    invoke-static {v0, p1, v1}, Lp9/m;->s(Lp9/m;Landroid/net/Uri;LH9/c;)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lp9/m$H;->q:Lp9/m;

    .line 39
    .line 40
    invoke-static {v0, p1}, Lp9/m;->n(Lp9/m;Landroid/net/Uri;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const-string v1, "file"

    .line 48
    .line 49
    invoke-static {v0, v1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_0

    .line 54
    .line 55
    iget-object p2, p0, Lp9/m$H;->q:Lp9/m;

    .line 56
    .line 57
    invoke-static {p2, p1}, Lp9/m;->N(Lp9/m;Landroid/net/Uri;)Ljava/io/File;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    iget-object p2, p0, Lp9/m$H;->q:Lp9/m;

    .line 62
    .line 63
    invoke-static {p2, p1}, Lp9/m;->o(Lp9/m;Ljava/io/File;)Landroid/net/Uri;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :cond_0
    new-instance p1, Lp9/q;

    .line 72
    .line 73
    invoke-direct {p1, p2}, Lp9/q;-><init>(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    throw p1
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, [Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p2, LL9/s;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lp9/m$H;->a([Ljava/lang/Object;LL9/s;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, LMa/D;->a:LMa/D;

    .line 9
    .line 10
    return-object p1
.end method
