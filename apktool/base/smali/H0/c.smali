.class public final synthetic LH0/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:LH0/d;


# direct methods
.method public synthetic constructor <init>(LH0/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LH0/c;->q:LH0/d;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LH0/c;->q:LH0/d;

    invoke-static {v0}, LH0/d;->a(LH0/d;)Landroid/graphics/Shader;

    move-result-object v0

    return-object v0
.end method
