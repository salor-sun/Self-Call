.class final LK9/e$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LK9/e;->d()LW9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic q:LL9/s;


# direct methods
.method constructor <init>(LL9/s;)V
    .locals 0

    .line 1
    iput-object p1, p0, LK9/e$b;->q:LL9/s;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, LK9/e$b;->q:LL9/s;

    .line 2
    .line 3
    invoke-interface {v0}, LL9/s;->b()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
