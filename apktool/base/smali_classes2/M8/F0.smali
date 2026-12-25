.class public final synthetic LM8/F0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/reflect/InvocationHandler;


# instance fields
.field public final synthetic a:LM8/i0;

.field public final synthetic b:LN8/f;

.field public final synthetic c:LM8/i;

.field public final synthetic d:Lxc/N;


# direct methods
.method public synthetic constructor <init>(LM8/i0;LN8/f;LM8/i;Lxc/N;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LM8/F0;->a:LM8/i0;

    iput-object p2, p0, LM8/F0;->b:LN8/f;

    iput-object p3, p0, LM8/F0;->c:LM8/i;

    iput-object p4, p0, LM8/F0;->d:Lxc/N;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget-object v0, p0, LM8/F0;->a:LM8/i0;

    iget-object v1, p0, LM8/F0;->b:LN8/f;

    iget-object v2, p0, LM8/F0;->c:LM8/i;

    iget-object v3, p0, LM8/F0;->d:Lxc/N;

    move-object v4, p1

    move-object v5, p2

    move-object v6, p3

    invoke-static/range {v0 .. v6}, LM8/i0$A;->A(LM8/i0;LN8/f;LM8/i;Lxc/N;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
