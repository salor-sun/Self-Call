.class public final synthetic LO9/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LO9/a;


# instance fields
.field public final synthetic a:LO9/i;


# direct methods
.method public synthetic constructor <init>(LO9/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LO9/b;->a:LO9/i;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LO9/b;->a:LO9/i;

    invoke-static {v0}, LO9/e;->b(LO9/i;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
