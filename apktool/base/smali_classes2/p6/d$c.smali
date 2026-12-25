.class public final Lp6/d$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp6/d$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lp6/d;->j()Lp6/d$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lp6/d;


# direct methods
.method constructor <init>(Lp6/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp6/d$c;->a:Lp6/d;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(ILjava/lang/String;)Z
    .locals 1

    .line 1
    const-string v0, "eventNameRhs"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lp6/d$c;->a:Lp6/d;

    .line 7
    .line 8
    invoke-virtual {v0}, Lp6/d;->p()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-ne v0, p1, :cond_0

    .line 13
    .line 14
    iget-object p1, p0, Lp6/d$c;->a:Lp6/d;

    .line 15
    .line 16
    invoke-virtual {p1}, Lp6/d;->v()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-static {p1, p2}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    const/4 p1, 0x1

    .line 27
    return p1

    .line 28
    :cond_0
    const/4 p1, 0x0

    .line 29
    return p1
.end method
