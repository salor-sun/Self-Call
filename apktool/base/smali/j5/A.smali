.class public final synthetic Lj5/A;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lj5/B;

.field public final synthetic r:Ljava/lang/Runnable;


# direct methods
.method public synthetic constructor <init>(Lj5/B;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lj5/A;->q:Lj5/B;

    iput-object p2, p0, Lj5/A;->r:Ljava/lang/Runnable;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lj5/A;->q:Lj5/B;

    iget-object v1, p0, Lj5/A;->r:Ljava/lang/Runnable;

    invoke-static {v0, v1}, Lj5/B;->a(Lj5/B;Ljava/lang/Runnable;)V

    return-void
.end method
