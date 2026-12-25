.class public abstract LUb/v;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:Lrb/G;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lrb/G;

    .line 2
    .line 3
    const-string v1, "StdlibClassFinder"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lrb/G;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LUb/v;->a:Lrb/G;

    .line 9
    .line 10
    return-void
.end method

.method public static final a(Lrb/H;)LUb/u;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LUb/v;->a:Lrb/G;

    .line 7
    .line 8
    invoke-interface {p0, v0}, Lrb/H;->D(Lrb/G;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, LUb/u;

    .line 13
    .line 14
    if-nez p0, :cond_0

    .line 15
    .line 16
    sget-object p0, LUb/b;->a:LUb/b;

    .line 17
    .line 18
    :cond_0
    return-object p0
.end method
