.class public final synthetic Li6/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Li6/a;


# instance fields
.field public final synthetic a:Li6/a;


# direct methods
.method public synthetic constructor <init>(Li6/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Li6/f;->a:Li6/a;

    return-void
.end method


# virtual methods
.method public final a(Li6/n;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Li6/f;->a:Li6/a;

    invoke-static {v0, p1}, Li6/n;->e(Li6/a;Li6/n;)Li6/n;

    move-result-object p1

    return-object p1
.end method
