.class public final synthetic LG1/F;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LG1/A$e;

.field public final synthetic r:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(LG1/A$e;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LG1/F;->q:LG1/A$e;

    iput-object p2, p0, LG1/F;->r:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LG1/F;->q:LG1/A$e;

    iget-object v1, p0, LG1/F;->r:Landroid/content/Context;

    invoke-static {v0, v1}, LG1/A$e;->a(LG1/A$e;Landroid/content/Context;)V

    return-void
.end method
