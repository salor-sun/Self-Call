.class public final LX9/n;
.super LX9/m;
.source "SourceFile"


# instance fields
.field private final d:Lib/n;


# direct methods
.method public constructor <init>(Lib/n;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "thisType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "name"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p2}, LX9/m;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LX9/n;->d:Lib/n;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final d()Lib/n;
    .locals 1

    .line 1
    iget-object v0, p0, LX9/n;->d:Lib/n;

    .line 2
    .line 3
    return-object v0
.end method
