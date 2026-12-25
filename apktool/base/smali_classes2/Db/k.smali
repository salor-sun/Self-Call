.class public final LDb/k;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:LDb/d;

.field private final b:LDb/p;

.field private final c:Lkotlin/Lazy;

.field private final d:LFb/e;


# direct methods
.method public constructor <init>(LDb/d;LDb/p;Lkotlin/Lazy;)V
    .locals 1

    .line 1
    const-string v0, "components"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "typeParameterResolver"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "delegateForDefaultTypeQualifiers"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, LDb/k;->a:LDb/d;

    .line 20
    .line 21
    iput-object p2, p0, LDb/k;->b:LDb/p;

    .line 22
    .line 23
    iput-object p3, p0, LDb/k;->c:Lkotlin/Lazy;

    .line 24
    .line 25
    new-instance p1, LFb/e;

    .line 26
    .line 27
    invoke-direct {p1, p0, p2}, LFb/e;-><init>(LDb/k;LDb/p;)V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, LDb/k;->d:LFb/e;

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public final a()LDb/d;
    .locals 1

    .line 1
    iget-object v0, p0, LDb/k;->a:LDb/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()LAb/E;
    .locals 1

    .line 1
    iget-object v0, p0, LDb/k;->c:Lkotlin/Lazy;

    .line 2
    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LAb/E;

    .line 8
    .line 9
    return-object v0
.end method

.method public final c()Lkotlin/Lazy;
    .locals 1

    .line 1
    iget-object v0, p0, LDb/k;->c:Lkotlin/Lazy;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d()Lrb/H;
    .locals 1

    .line 1
    iget-object v0, p0, LDb/k;->a:LDb/d;

    .line 2
    .line 3
    invoke-virtual {v0}, LDb/d;->m()Lrb/H;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final e()Lhc/n;
    .locals 1

    .line 1
    iget-object v0, p0, LDb/k;->a:LDb/d;

    .line 2
    .line 3
    invoke-virtual {v0}, LDb/d;->u()Lhc/n;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final f()LDb/p;
    .locals 1

    .line 1
    iget-object v0, p0, LDb/k;->b:LDb/p;

    .line 2
    .line 3
    return-object v0
.end method

.method public final g()LFb/e;
    .locals 1

    .line 1
    iget-object v0, p0, LDb/k;->d:LFb/e;

    .line 2
    .line 3
    return-object v0
.end method
