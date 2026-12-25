.class public final LBc/v;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LAc/d;


# instance fields
.field private final q:Lzc/w;


# direct methods
.method public constructor <init>(Lzc/w;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LBc/v;->q:Lzc/w;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public d(Ljava/lang/Object;LQa/e;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LBc/v;->q:Lzc/w;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lzc/w;->c(Ljava/lang/Object;LQa/e;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    if-ne p1, p2, :cond_0

    .line 12
    .line 13
    return-object p1

    .line 14
    :cond_0
    sget-object p1, LMa/D;->a:LMa/D;

    .line 15
    .line 16
    return-object p1
.end method
