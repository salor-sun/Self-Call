.class public final synthetic LW0/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LW0/h$e;

.field public final synthetic r:Landroid/graphics/Typeface;


# direct methods
.method public synthetic constructor <init>(LW0/h$e;Landroid/graphics/Typeface;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LW0/i;->q:LW0/h$e;

    iput-object p2, p0, LW0/i;->r:Landroid/graphics/Typeface;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LW0/i;->q:LW0/h$e;

    iget-object v1, p0, LW0/i;->r:Landroid/graphics/Typeface;

    invoke-static {v0, v1}, LW0/h$e;->a(LW0/h$e;Landroid/graphics/Typeface;)V

    return-void
.end method
