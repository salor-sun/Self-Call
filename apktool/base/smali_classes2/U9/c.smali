.class public final synthetic LU9/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lexpo/modules/kotlin/jni/JNIAsyncFunctionBody;


# instance fields
.field public final synthetic a:Ljava/lang/ref/WeakReference;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:LU9/e;

.field public final synthetic d:LL9/c;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/ref/WeakReference;Ljava/lang/String;LU9/e;LL9/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LU9/c;->a:Ljava/lang/ref/WeakReference;

    iput-object p2, p0, LU9/c;->b:Ljava/lang/String;

    iput-object p3, p0, LU9/c;->c:LU9/e;

    iput-object p4, p0, LU9/c;->d:LL9/c;

    return-void
.end method


# virtual methods
.method public final invoke([Ljava/lang/Object;Lexpo/modules/kotlin/jni/PromiseImpl;)V
    .locals 6

    .line 1
    iget-object v0, p0, LU9/c;->a:Ljava/lang/ref/WeakReference;

    iget-object v1, p0, LU9/c;->b:Ljava/lang/String;

    iget-object v2, p0, LU9/c;->c:LU9/e;

    iget-object v3, p0, LU9/c;->d:LL9/c;

    move-object v4, p1

    move-object v5, p2

    invoke-static/range {v0 .. v5}, LU9/e;->p(Ljava/lang/ref/WeakReference;Ljava/lang/String;LU9/e;LL9/c;[Ljava/lang/Object;Lexpo/modules/kotlin/jni/PromiseImpl;)V

    return-void
.end method
