.class LS2/g$h$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS2/g$h;->b(LS2/n$j;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic q:LS2/n$j;

.field final synthetic r:LS2/g$h;


# direct methods
.method constructor <init>(LS2/g$h;LS2/n$j;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS2/g$h$a;->r:LS2/g$h;

    .line 2
    .line 3
    iput-object p2, p0, LS2/g$h$a;->q:LS2/n$j;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, LS2/g$h$a;->r:LS2/g$h;

    .line 2
    .line 3
    iget-object v1, p0, LS2/g$h$a;->q:LS2/n$j;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LS2/g$h;->g(LS2/n$j;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
