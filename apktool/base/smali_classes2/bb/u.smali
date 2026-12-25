.class public abstract Lbb/u;
.super Lbb/y;
.source "SourceFile"

# interfaces
.implements Lib/l;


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
    invoke-static {p0}, Lbb/E;->i(Lbb/u;)Lib/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic h()Lib/k$b;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lbb/u;->h()Lib/l$a;

    move-result-object v0

    return-object v0
.end method

.method public h()Lib/l$a;
    .locals 1

    .line 2
    invoke-virtual {p0}, Lbb/y;->I()Lib/k;

    move-result-object v0

    check-cast v0, Lib/l;

    invoke-interface {v0}, Lib/l;->h()Lib/l$a;

    move-result-object v0

    return-object v0
.end method

.method public invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-interface {p0}, Lib/l;->get()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
