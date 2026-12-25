.class public final synthetic LM8/N0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/reflect/InvocationHandler;


# instance fields
.field public final synthetic a:Lxc/N;

.field public final synthetic b:LN8/f;

.field public final synthetic c:LM8/i0;


# direct methods
.method public synthetic constructor <init>(Lxc/N;LN8/f;LM8/i0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LM8/N0;->a:Lxc/N;

    iput-object p2, p0, LM8/N0;->b:LN8/f;

    iput-object p3, p0, LM8/N0;->c:LM8/i0;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    iget-object v0, p0, LM8/N0;->a:Lxc/N;

    iget-object v1, p0, LM8/N0;->b:LN8/f;

    iget-object v2, p0, LM8/N0;->c:LM8/i0;

    move-object v3, p1

    move-object v4, p2

    move-object v5, p3

    invoke-static/range {v0 .. v5}, LM8/i0$T;->z(Lxc/N;LN8/f;LM8/i0;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
