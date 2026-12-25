.class public final LE/Y$i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LAc/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/Y;-><init>(Ljava/lang/Object;Ls/i;Lkotlin/jvm/functions/Function1;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic q:LAc/c;


# direct methods
.method public constructor <init>(LAc/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE/Y$i;->q:LAc/c;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(LAc/d;LQa/e;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LE/Y$i;->q:LAc/c;

    .line 2
    .line 3
    new-instance v1, LE/Y$i$a;

    .line 4
    .line 5
    invoke-direct {v1, p1}, LE/Y$i$a;-><init>(LAc/d;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1, p2}, LAc/c;->a(LAc/d;LQa/e;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    if-ne p1, p2, :cond_0

    .line 17
    .line 18
    return-object p1

    .line 19
    :cond_0
    sget-object p1, LMa/D;->a:LMa/D;

    .line 20
    .line 21
    return-object p1
.end method
