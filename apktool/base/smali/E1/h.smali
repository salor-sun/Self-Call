.class public final synthetic LE1/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LE1/g$c;

.field public final synthetic r:I


# direct methods
.method public synthetic constructor <init>(LE1/g$c;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LE1/h;->q:LE1/g$c;

    iput p2, p0, LE1/h;->r:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/h;->q:LE1/g$c;

    iget v1, p0, LE1/h;->r:I

    invoke-static {v0, v1}, LE1/g$c;->a(LE1/g$c;I)V

    return-void
.end method
