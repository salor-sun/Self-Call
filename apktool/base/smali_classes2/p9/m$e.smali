.class Lp9/m$e;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lp9/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "e"
.end annotation


# instance fields
.field private final a:LHc/e;


# direct methods
.method public constructor <init>(LHc/e;)V
    .locals 1

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lp9/m$e;->a:LHc/e;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()LHc/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lp9/m$e;->a:LHc/e;

    .line 2
    .line 3
    return-object v0
.end method
