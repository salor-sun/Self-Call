.class public final synthetic Lc/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Lc/j;

.field public final synthetic r:Lc/w;


# direct methods
.method public synthetic constructor <init>(Lc/j;Lc/w;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/o;->q:Lc/j;

    iput-object p2, p0, Lc/o;->r:Lc/w;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lc/o;->q:Lc/j;

    iget-object v1, p0, Lc/o;->r:Lc/w;

    invoke-static {v0, v1}, Lc/j$j;->a(Lc/j;Lc/w;)V

    return-void
.end method
