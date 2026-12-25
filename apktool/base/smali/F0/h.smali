.class public final synthetic LF0/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:La0/P;

.field public final synthetic r:J


# direct methods
.method public synthetic constructor <init>(La0/P;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LF0/h;->q:La0/P;

    iput-wide p2, p0, LF0/h;->r:J

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, LF0/h;->q:La0/P;

    iget-wide v1, p0, LF0/h;->r:J

    invoke-static {v0, v1, v2}, LF0/i;->a(La0/P;J)Landroid/graphics/Shader;

    move-result-object v0

    return-object v0
.end method
