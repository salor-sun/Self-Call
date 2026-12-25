.class public final Lub/p;
.super Lub/H;
.source "SourceFile"


# direct methods
.method public constructor <init>(Lrb/H;LQb/c;)V
    .locals 1

    .line 1
    const-string v0, "module"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "fqName"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1, p2}, Lub/H;-><init>(Lrb/H;LQb/c;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public M0()Lbc/k$b;
    .locals 1

    .line 1
    sget-object v0, Lbc/k$b;->b:Lbc/k$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic q()Lbc/k;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lub/p;->M0()Lbc/k$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
