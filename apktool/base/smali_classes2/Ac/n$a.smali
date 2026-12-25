.class public final LAc/n$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LAc/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LAc/n;->b(LAc/c;Lkotlin/jvm/functions/Function2;)LAc/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic q:LAc/c;

.field final synthetic r:Lkotlin/jvm/functions/Function2;


# direct methods
.method public constructor <init>(LAc/c;Lkotlin/jvm/functions/Function2;)V
    .locals 0

    .line 1
    iput-object p1, p0, LAc/n$a;->q:LAc/c;

    .line 2
    .line 3
    iput-object p2, p0, LAc/n$a;->r:Lkotlin/jvm/functions/Function2;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(LAc/d;LQa/e;)Ljava/lang/Object;
    .locals 4

    .line 1
    new-instance v0, Lbb/z;

    .line 2
    .line 3
    invoke-direct {v0}, Lbb/z;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LAc/n$a;->q:LAc/c;

    .line 7
    .line 8
    new-instance v2, LAc/n$b;

    .line 9
    .line 10
    iget-object v3, p0, LAc/n$a;->r:Lkotlin/jvm/functions/Function2;

    .line 11
    .line 12
    invoke-direct {v2, v0, p1, v3}, LAc/n$b;-><init>(Lbb/z;LAc/d;Lkotlin/jvm/functions/Function2;)V

    .line 13
    .line 14
    .line 15
    invoke-interface {v1, v2, p2}, LAc/c;->a(LAc/d;LQa/e;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-static {}, LRa/b;->e()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    if-ne p1, p2, :cond_0

    .line 24
    .line 25
    return-object p1

    .line 26
    :cond_0
    sget-object p1, LMa/D;->a:LMa/D;

    .line 27
    .line 28
    return-object p1
.end method
