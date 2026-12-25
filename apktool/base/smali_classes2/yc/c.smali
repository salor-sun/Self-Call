.class public final synthetic Lyc/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:Lyc/e;

.field public final synthetic r:Ljava/lang/Runnable;


# direct methods
.method public synthetic constructor <init>(Lyc/e;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lyc/c;->q:Lyc/e;

    iput-object p2, p0, Lyc/c;->r:Ljava/lang/Runnable;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lyc/c;->q:Lyc/e;

    iget-object v1, p0, Lyc/c;->r:Ljava/lang/Runnable;

    check-cast p1, Ljava/lang/Throwable;

    invoke-static {v0, v1, p1}, Lyc/e;->d1(Lyc/e;Ljava/lang/Runnable;Ljava/lang/Throwable;)LMa/D;

    move-result-object p1

    return-object p1
.end method
