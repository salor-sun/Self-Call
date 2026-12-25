.class public abstract Lbb/w;
.super Lbb/y;
.source "SourceFile"

# interfaces
.implements Lib/m;


# direct methods
.method public constructor <init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Lbb/y;-><init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method protected D()Lib/c;
    .locals 1

    .line 1
    invoke-static {p0}, Lbb/E;->j(Lbb/w;)Lib/m;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-interface {p0, p1}, Lib/m;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic h()Lib/k$b;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lbb/w;->h()Lib/m$a;

    move-result-object v0

    return-object v0
.end method

.method public h()Lib/m$a;
    .locals 1

    .line 2
    invoke-virtual {p0}, Lbb/y;->I()Lib/k;

    move-result-object v0

    check-cast v0, Lib/m;

    invoke-interface {v0}, Lib/m;->h()Lib/m$a;

    move-result-object v0

    return-object v0
.end method
