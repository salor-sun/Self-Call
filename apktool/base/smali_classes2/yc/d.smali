.class public final synthetic Lyc/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lxc/d0;


# instance fields
.field public final synthetic q:Lyc/e;

.field public final synthetic r:Ljava/lang/Runnable;


# direct methods
.method public synthetic constructor <init>(Lyc/e;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lyc/d;->q:Lyc/e;

    iput-object p2, p0, Lyc/d;->r:Ljava/lang/Runnable;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    iget-object v0, p0, Lyc/d;->q:Lyc/e;

    iget-object v1, p0, Lyc/d;->r:Ljava/lang/Runnable;

    invoke-static {v0, v1}, Lyc/e;->c1(Lyc/e;Ljava/lang/Runnable;)V

    return-void
.end method
