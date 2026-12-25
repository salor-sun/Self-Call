.class public final synthetic LE1/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Landroid/content/Context;

.field public final synthetic r:LG1/l;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;LG1/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LE1/l;->q:Landroid/content/Context;

    iput-object p2, p0, LE1/l;->r:LG1/l;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/l;->q:Landroid/content/Context;

    iget-object v1, p0, LE1/l;->r:LG1/l;

    invoke-static {v0, v1}, LE1/m;->a(Landroid/content/Context;LG1/l;)V

    return-void
.end method
