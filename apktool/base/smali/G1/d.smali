.class public final synthetic LG1/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LG1/f;

.field public final synthetic r:La8/e;


# direct methods
.method public synthetic constructor <init>(LG1/f;La8/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LG1/d;->q:LG1/f;

    iput-object p2, p0, LG1/d;->r:La8/e;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LG1/d;->q:LG1/f;

    iget-object v1, p0, LG1/d;->r:La8/e;

    invoke-static {v0, v1}, LG1/f;->a(LG1/f;La8/e;)V

    return-void
.end method
