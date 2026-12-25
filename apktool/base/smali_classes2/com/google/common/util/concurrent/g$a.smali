.class public abstract Lcom/google/common/util/concurrent/g$a;
.super Lcom/google/common/util/concurrent/g;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/common/util/concurrent/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "a"
.end annotation


# instance fields
.field private final q:Lcom/google/common/util/concurrent/o;


# direct methods
.method protected constructor <init>(Lcom/google/common/util/concurrent/o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/google/common/util/concurrent/g;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, La8/l;->j(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Lcom/google/common/util/concurrent/o;

    .line 9
    .line 10
    iput-object p1, p0, Lcom/google/common/util/concurrent/g$a;->q:Lcom/google/common/util/concurrent/o;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method protected bridge synthetic a()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/common/util/concurrent/g$a;->h()Lcom/google/common/util/concurrent/o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method protected bridge synthetic g()Ljava/util/concurrent/Future;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/common/util/concurrent/g$a;->h()Lcom/google/common/util/concurrent/o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method protected final h()Lcom/google/common/util/concurrent/o;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/common/util/concurrent/g$a;->q:Lcom/google/common/util/concurrent/o;

    .line 2
    .line 3
    return-object v0
.end method
