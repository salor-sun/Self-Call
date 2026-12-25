.class public final synthetic LD5/s;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LD5/t;

.field public final synthetic r:Lp6/d;


# direct methods
.method public synthetic constructor <init>(LD5/t;Lp6/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LD5/s;->q:LD5/t;

    iput-object p2, p0, LD5/s;->r:Lp6/d;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LD5/s;->q:LD5/t;

    iget-object v1, p0, LD5/s;->r:Lp6/d;

    invoke-static {v0, v1}, LD5/t;->a(LD5/t;Lp6/d;)V

    return-void
.end method
