.class final Lp9/m$k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp9/s;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lp9/m;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic a:Lp9/c;


# direct methods
.method constructor <init>(Lp9/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp9/m$k;->a:Lp9/c;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(LHc/C;)LHc/C;
    .locals 2

    .line 1
    const-string v0, "requestBody"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lp9/b;

    .line 7
    .line 8
    iget-object v1, p0, Lp9/m$k;->a:Lp9/c;

    .line 9
    .line 10
    invoke-direct {v0, p1, v1}, Lp9/b;-><init>(LHc/C;Lp9/c;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method
