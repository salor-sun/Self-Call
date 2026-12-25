.class public final synthetic LU9/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lexpo/modules/kotlin/jni/JNIAsyncFunctionBody;


# instance fields
.field public final synthetic a:Ljava/lang/ref/WeakReference;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:LU9/p;

.field public final synthetic d:LL9/c;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/ref/WeakReference;Ljava/lang/String;LU9/p;LL9/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LU9/o;->a:Ljava/lang/ref/WeakReference;

    iput-object p2, p0, LU9/o;->b:Ljava/lang/String;

    iput-object p3, p0, LU9/o;->c:LU9/p;

    iput-object p4, p0, LU9/o;->d:LL9/c;

    return-void
.end method


# virtual methods
.method public final invoke([Ljava/lang/Object;Lexpo/modules/kotlin/jni/PromiseImpl;)V
    .locals 6

    .line 1
    iget-object v0, p0, LU9/o;->a:Ljava/lang/ref/WeakReference;

    iget-object v1, p0, LU9/o;->b:Ljava/lang/String;

    iget-object v2, p0, LU9/o;->c:LU9/p;

    iget-object v3, p0, LU9/o;->d:LL9/c;

    move-object v4, p1

    move-object v5, p2

    invoke-static/range {v0 .. v5}, LU9/p;->o(Ljava/lang/ref/WeakReference;Ljava/lang/String;LU9/p;LL9/c;[Ljava/lang/Object;Lexpo/modules/kotlin/jni/PromiseImpl;)V

    return-void
.end method
