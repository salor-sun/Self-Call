.class public final LM8/i0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LM8/P0;
.implements Lx3/C;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM8/i0$a;,
        LM8/i0$b;,
        LM8/i0$c;,
        LM8/i0$d;,
        LM8/i0$e;,
        LM8/i0$f;,
        LM8/i0$g;,
        LM8/i0$h;
    }
.end annotation


# static fields
.field public static final T:LM8/i0$b;

.field public static final U:I


# instance fields
.field private final A:Lkotlin/jvm/functions/Function2;

.field private final B:Lkotlin/jvm/functions/Function2;

.field private final C:Lkotlin/jvm/functions/Function2;

.field private final D:Lab/o;

.field private final E:Lkotlin/jvm/functions/Function2;

.field private final F:Lkotlin/jvm/functions/Function2;

.field private final G:Lkotlin/jvm/functions/Function2;

.field private final H:Lkotlin/jvm/functions/Function1;

.field private final I:Lkotlin/jvm/functions/Function2;

.field private final J:Lkotlin/jvm/functions/Function2;

.field private final K:Lkotlin/jvm/functions/Function2;

.field private final L:Lkotlin/jvm/functions/Function1;

.field private final M:Lkotlin/jvm/functions/Function2;

.field private final N:Lkotlin/jvm/functions/Function1;

.field private final O:Lkotlin/jvm/functions/Function1;

.field private final P:Lkotlin/jvm/functions/Function1;

.field private final Q:LM8/p1;

.field private final R:LM8/Q;

.field private final S:LM8/H1;

.field private final a:Landroid/content/Context;

.field private volatile b:Ldev/hyo/openiap/listener/UserChoiceBillingListener;

.field private volatile c:Ldev/hyo/openiap/listener/DeveloperProvidedBillingListener;

.field private volatile d:Lcom/android/billingclient/api/a;

.field private final e:Ljava/lang/Object;

.field private f:J

.field private final g:LN8/h;

.field private h:LM8/i0$c;

.field private final i:LM8/c;

.field private volatile j:LM8/c;

.field private k:Ljava/lang/ref/WeakReference;

.field private final l:LN8/v;

.field private final m:Lk8/d;

.field private final n:Landroid/app/Activity;

.field private final o:Ljava/util/concurrent/CopyOnWriteArraySet;

.field private final p:Ljava/util/concurrent/CopyOnWriteArraySet;

.field private final q:Ljava/util/concurrent/CopyOnWriteArraySet;

.field private final r:Ljava/util/concurrent/CopyOnWriteArraySet;

.field private final s:Ljava/util/concurrent/CopyOnWriteArraySet;

.field private final t:Ljava/util/Set;

.field private u:LM8/i0$f;

.field private final v:Ljava/util/Set;

.field private final w:Lkotlin/jvm/functions/Function2;

.field private final x:Lkotlin/jvm/functions/Function1;

.field private final y:Lkotlin/jvm/functions/Function2;

.field private final z:Lkotlin/jvm/functions/Function2;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LM8/i0$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LM8/i0$b;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LM8/i0;->T:LM8/i0$b;

    .line 8
    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    sput v0, LM8/i0;->U:I

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LM8/c;Ldev/hyo/openiap/listener/UserChoiceBillingListener;Ldev/hyo/openiap/listener/DeveloperProvidedBillingListener;)V
    .locals 43

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    const-string v3, "context"

    invoke-static {v1, v3}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "alternativeBillingMode"

    invoke-static {v2, v3}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object v1, v0, LM8/i0;->a:Landroid/content/Context;

    move-object/from16 v3, p3

    .line 3
    iput-object v3, v0, LM8/i0;->b:Ldev/hyo/openiap/listener/UserChoiceBillingListener;

    move-object/from16 v3, p4

    .line 4
    iput-object v3, v0, LM8/i0;->c:Ldev/hyo/openiap/listener/DeveloperProvidedBillingListener;

    .line 5
    new-instance v3, Ljava/lang/Object;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    iput-object v3, v0, LM8/i0;->e:Ljava/lang/Object;

    .line 6
    new-instance v4, LN8/h;

    new-instance v5, LM8/W;

    invoke-direct {v5, v0}, LM8/W;-><init>(LM8/i0;)V

    invoke-direct {v4, v3, v5}, LN8/h;-><init>(Ljava/lang/Object;Lab/a;)V

    iput-object v4, v0, LM8/i0;->g:LN8/h;

    .line 7
    iput-object v2, v0, LM8/i0;->i:LM8/c;

    .line 8
    sget-object v2, LM8/c;->q:LM8/c;

    iput-object v2, v0, LM8/i0;->j:LM8/c;

    .line 9
    new-instance v2, LN8/v;

    invoke-direct {v2}, LN8/v;-><init>()V

    iput-object v2, v0, LM8/i0;->l:LN8/v;

    .line 10
    new-instance v2, Lk8/d;

    invoke-direct {v2}, Lk8/d;-><init>()V

    iput-object v2, v0, LM8/i0;->m:Lk8/d;

    .line 11
    instance-of v2, v1, Landroid/app/Activity;

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    check-cast v1, Landroid/app/Activity;

    goto :goto_0

    :cond_0
    move-object v1, v3

    :goto_0
    iput-object v1, v0, LM8/i0;->n:Landroid/app/Activity;

    .line 12
    new-instance v1, Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-direct {v1}, Ljava/util/concurrent/CopyOnWriteArraySet;-><init>()V

    iput-object v1, v0, LM8/i0;->o:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 13
    new-instance v1, Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-direct {v1}, Ljava/util/concurrent/CopyOnWriteArraySet;-><init>()V

    iput-object v1, v0, LM8/i0;->p:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 14
    new-instance v1, Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-direct {v1}, Ljava/util/concurrent/CopyOnWriteArraySet;-><init>()V

    iput-object v1, v0, LM8/i0;->q:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 15
    new-instance v1, Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-direct {v1}, Ljava/util/concurrent/CopyOnWriteArraySet;-><init>()V

    iput-object v1, v0, LM8/i0;->r:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 16
    new-instance v1, Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-direct {v1}, Ljava/util/concurrent/CopyOnWriteArraySet;-><init>()V

    iput-object v1, v0, LM8/i0;->s:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 17
    new-instance v1, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    invoke-static {v1}, Ljava/util/Collections;->newSetFromMap(Ljava/util/Map;)Ljava/util/Set;

    move-result-object v1

    const-string v2, "newSetFromMap(...)"

    invoke-static {v1, v2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v1, v0, LM8/i0;->t:Ljava/util/Set;

    .line 18
    new-instance v1, Ljava/util/LinkedHashSet;

    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object v1, v0, LM8/i0;->v:Ljava/util/Set;

    .line 19
    new-instance v1, LM8/i0$z;

    invoke-direct {v1, v0, v3}, LM8/i0$z;-><init>(LM8/i0;LQa/e;)V

    iput-object v1, v0, LM8/i0;->w:Lkotlin/jvm/functions/Function2;

    .line 20
    new-instance v1, LM8/i0$r;

    invoke-direct {v1, v0, v3}, LM8/i0$r;-><init>(LM8/i0;LQa/e;)V

    iput-object v1, v0, LM8/i0;->x:Lkotlin/jvm/functions/Function1;

    .line 21
    new-instance v1, LM8/i0$s;

    invoke-direct {v1, v0, v3}, LM8/i0$s;-><init>(LM8/i0;LQa/e;)V

    iput-object v1, v0, LM8/i0;->y:Lkotlin/jvm/functions/Function2;

    .line 22
    new-instance v1, LM8/i0$v;

    invoke-direct {v1, v0, v3}, LM8/i0$v;-><init>(LM8/i0;LQa/e;)V

    iput-object v1, v0, LM8/i0;->z:Lkotlin/jvm/functions/Function2;

    .line 23
    new-instance v1, LM8/i0$u;

    invoke-direct {v1, v0, v3}, LM8/i0$u;-><init>(LM8/i0;LQa/e;)V

    iput-object v1, v0, LM8/i0;->A:Lkotlin/jvm/functions/Function2;

    .line 24
    new-instance v1, LM8/i0$y;

    invoke-direct {v1, v0, v3}, LM8/i0$y;-><init>(LM8/i0;LQa/e;)V

    iput-object v1, v0, LM8/i0;->B:Lkotlin/jvm/functions/Function2;

    .line 25
    new-instance v1, LM8/i0$P;

    invoke-direct {v1, v0, v3}, LM8/i0$P;-><init>(LM8/i0;LQa/e;)V

    iput-object v1, v0, LM8/i0;->C:Lkotlin/jvm/functions/Function2;

    .line 26
    new-instance v1, LM8/i0$t;

    invoke-direct {v1, v0, v3}, LM8/i0$t;-><init>(LM8/i0;LQa/e;)V

    iput-object v1, v0, LM8/i0;->D:Lab/o;

    .line 27
    new-instance v1, LM8/i0$i;

    invoke-direct {v1, v0, v3}, LM8/i0$i;-><init>(LM8/i0;LQa/e;)V

    iput-object v1, v0, LM8/i0;->E:Lkotlin/jvm/functions/Function2;

    .line 28
    new-instance v1, LM8/i0$m;

    invoke-direct {v1, v0, v3}, LM8/i0$m;-><init>(LM8/i0;LQa/e;)V

    iput-object v1, v0, LM8/i0;->F:Lkotlin/jvm/functions/Function2;

    .line 29
    new-instance v1, LM8/i0$p;

    invoke-direct {v1, v0, v3}, LM8/i0$p;-><init>(LM8/i0;LQa/e;)V

    iput-object v1, v0, LM8/i0;->G:Lkotlin/jvm/functions/Function2;

    .line 30
    new-instance v1, LM8/i0$Q;

    invoke-direct {v1, v0, v3}, LM8/i0$Q;-><init>(LM8/i0;LQa/e;)V

    iput-object v1, v0, LM8/i0;->H:Lkotlin/jvm/functions/Function1;

    .line 31
    new-instance v1, LM8/i0$W;

    invoke-direct {v1, v0, v3}, LM8/i0$W;-><init>(LM8/i0;LQa/e;)V

    iput-object v1, v0, LM8/i0;->I:Lkotlin/jvm/functions/Function2;

    .line 32
    new-instance v1, LM8/i0$X;

    invoke-direct {v1, v3}, LM8/i0$X;-><init>(LQa/e;)V

    iput-object v1, v0, LM8/i0;->J:Lkotlin/jvm/functions/Function2;

    .line 33
    new-instance v1, LM8/i0$Y;

    invoke-direct {v1, v3}, LM8/i0$Y;-><init>(LQa/e;)V

    iput-object v1, v0, LM8/i0;->K:Lkotlin/jvm/functions/Function2;

    .line 34
    new-instance v7, LM8/i0$L;

    invoke-direct {v7, v0, v3}, LM8/i0$L;-><init>(LM8/i0;LQa/e;)V

    iput-object v7, v0, LM8/i0;->L:Lkotlin/jvm/functions/Function1;

    .line 35
    new-instance v8, LM8/i0$M;

    invoke-direct {v8, v0, v3}, LM8/i0$M;-><init>(LM8/i0;LQa/e;)V

    iput-object v8, v0, LM8/i0;->M:Lkotlin/jvm/functions/Function2;

    .line 36
    new-instance v9, LM8/i0$U;

    invoke-direct {v9, v0, v3}, LM8/i0$U;-><init>(LM8/i0;LQa/e;)V

    iput-object v9, v0, LM8/i0;->N:Lkotlin/jvm/functions/Function1;

    .line 37
    new-instance v10, LM8/i0$V;

    invoke-direct {v10, v0, v3}, LM8/i0$V;-><init>(LM8/i0;LQa/e;)V

    iput-object v10, v0, LM8/i0;->O:Lkotlin/jvm/functions/Function1;

    .line 38
    new-instance v5, LM8/i0$q;

    invoke-direct {v5, v0, v3}, LM8/i0$q;-><init>(LM8/i0;LQa/e;)V

    iput-object v5, v0, LM8/i0;->P:Lkotlin/jvm/functions/Function1;

    .line 39
    new-instance v11, LM8/p1;

    .line 40
    invoke-virtual {v0}, LM8/i0;->f()Lkotlin/jvm/functions/Function2;

    move-result-object v14

    .line 41
    invoke-virtual {v0}, LM8/i0;->j1()Lkotlin/jvm/functions/Function2;

    move-result-object v15

    .line 42
    invoke-virtual {v0}, LM8/i0;->d()Lkotlin/jvm/functions/Function2;

    move-result-object v18

    .line 43
    new-instance v1, LM8/i0$N;

    invoke-direct {v1, v0, v3}, LM8/i0$N;-><init>(LM8/i0;LQa/e;)V

    .line 44
    new-instance v2, LM8/i0$O;

    invoke-direct {v2, v0, v3}, LM8/i0$O;-><init>(LM8/i0;LQa/e;)V

    .line 45
    invoke-virtual {v0}, LM8/i0;->k1()Lkotlin/jvm/functions/Function2;

    move-result-object v27

    const v34, 0x3f6f33

    const/16 v35, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    move-object/from16 v19, v1

    move-object/from16 v24, v2

    .line 46
    invoke-direct/range {v11 .. v35}, LM8/p1;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-object v11, v0, LM8/i0;->Q:LM8/p1;

    .line 47
    new-instance v12, LM8/Q;

    .line 48
    invoke-virtual {v0}, LM8/i0;->f1()Lkotlin/jvm/functions/Function2;

    move-result-object v13

    .line 49
    new-instance v15, LM8/i0$D;

    invoke-direct {v15, v0, v3}, LM8/i0$D;-><init>(LM8/i0;LQa/e;)V

    .line 50
    invoke-virtual {v0}, LM8/i0;->g1()Lkotlin/jvm/functions/Function2;

    move-result-object v17

    .line 51
    new-instance v1, LM8/i0$E;

    invoke-direct {v1, v0, v3}, LM8/i0$E;-><init>(LM8/i0;LQa/e;)V

    .line 52
    new-instance v2, LM8/i0$F;

    invoke-direct {v2, v0, v3}, LM8/i0$F;-><init>(LM8/i0;LQa/e;)V

    .line 53
    invoke-virtual {v0}, LM8/i0;->h1()Lkotlin/jvm/functions/Function2;

    move-result-object v20

    .line 54
    invoke-virtual {v0}, LM8/i0;->p()Lkotlin/jvm/functions/Function1;

    move-result-object v21

    .line 55
    invoke-virtual {v0}, LM8/i0;->i1()Lab/o;

    move-result-object v22

    .line 56
    invoke-virtual {v0}, LM8/i0;->b()Lkotlin/jvm/functions/Function2;

    move-result-object v23

    .line 57
    new-instance v4, LM8/i0$G;

    invoke-direct {v4, v0, v3}, LM8/i0$G;-><init>(LM8/i0;LQa/e;)V

    .line 58
    new-instance v6, LM8/i0$H;

    invoke-direct {v6, v0, v3}, LM8/i0$H;-><init>(LM8/i0;LQa/e;)V

    .line 59
    invoke-virtual {v0}, LM8/i0;->l1()Lkotlin/jvm/functions/Function2;

    move-result-object v29

    .line 60
    invoke-virtual {v0}, LM8/i0;->m1()Lkotlin/jvm/functions/Function1;

    move-result-object v31

    .line 61
    new-instance v11, LM8/i0$I;

    invoke-direct {v11, v0, v3}, LM8/i0$I;-><init>(LM8/i0;LQa/e;)V

    .line 62
    new-instance v14, LM8/i0$J;

    invoke-direct {v14, v0, v3}, LM8/i0$J;-><init>(LM8/i0;LQa/e;)V

    move-object/from16 v18, v1

    .line 63
    new-instance v1, LM8/i0$K;

    invoke-direct {v1, v0, v3}, LM8/i0$K;-><init>(LM8/i0;LQa/e;)V

    .line 64
    invoke-virtual {v0}, LM8/i0;->o1()Lkotlin/jvm/functions/Function2;

    move-result-object v38

    .line 65
    invoke-virtual {v0}, LM8/i0;->p1()Lkotlin/jvm/functions/Function2;

    move-result-object v39

    .line 66
    invoke-virtual {v0}, LM8/i0;->q1()Lkotlin/jvm/functions/Function2;

    move-result-object v40

    const v41, 0x1a2e00a

    const/16 v42, 0x0

    move-object/from16 v33, v14

    const/4 v14, 0x0

    const/16 v27, 0x0

    const/16 v34, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    move-object/from16 v35, v1

    move-object/from16 v19, v2

    move-object/from16 v24, v4

    move-object/from16 v25, v6

    move-object/from16 v32, v11

    .line 67
    invoke-direct/range {v12 .. v42}, LM8/Q;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lab/o;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lab/o;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-object v12, v0, LM8/i0;->R:LM8/Q;

    .line 68
    new-instance v4, LM8/H1;

    const/4 v11, 0x2

    const/4 v12, 0x0

    const/4 v6, 0x0

    invoke-direct/range {v4 .. v12}, LM8/H1;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-object v4, v0, LM8/i0;->S:LM8/H1;

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;LM8/c;Ldev/hyo/openiap/listener/UserChoiceBillingListener;Ldev/hyo/openiap/listener/DeveloperProvidedBillingListener;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_0

    .line 69
    sget-object p2, LM8/c;->q:LM8/c;

    :cond_0
    and-int/lit8 p6, p5, 0x4

    const/4 v0, 0x0

    if-eqz p6, :cond_1

    move-object p3, v0

    :cond_1
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_2

    move-object p4, v0

    .line 70
    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, LM8/i0;-><init>(Landroid/content/Context;LM8/c;Ldev/hyo/openiap/listener/UserChoiceBillingListener;Ldev/hyo/openiap/listener/DeveloperProvidedBillingListener;)V

    return-void
.end method

.method public static synthetic A(Lbb/D;LM8/i0;Lcom/android/billingclient/api/a;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LM8/i0;->C1(Lbb/D;LM8/i0;Lcom/android/billingclient/api/a;)Z

    move-result p0

    return p0
.end method

.method private final A0(Lcom/android/billingclient/api/d$b$a;LM8/L1;)V
    .locals 9

    .line 1
    const-string v0, "Subscription product replacement requires Play Billing 8.1.0+"

    .line 2
    .line 3
    const-string v1, "OpenIapModule"

    .line 4
    .line 5
    :try_start_0
    invoke-virtual {p2}, LM8/L1;->b()LM8/M1;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-static {v2}, LM8/N1;->a(LM8/M1;)I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    const-class v3, Lcom/android/billingclient/api/d$b$b;

    .line 14
    .line 15
    const-class v4, Lcom/android/billingclient/api/d$b$b$a;

    .line 16
    .line 17
    const-string v5, "newBuilder"

    .line 18
    .line 19
    const/4 v6, 0x0

    .line 20
    invoke-virtual {v3, v5, v6}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 21
    .line 22
    .line 23
    move-result-object v5

    .line 24
    invoke-virtual {v5, v6, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v5

    .line 28
    const-string v7, "setOldProductId"

    .line 29
    .line 30
    const-class v8, Ljava/lang/String;

    .line 31
    .line 32
    filled-new-array {v8}, [Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    move-result-object v8

    .line 36
    invoke-virtual {v4, v7, v8}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 37
    .line 38
    .line 39
    move-result-object v7

    .line 40
    invoke-virtual {p2}, LM8/L1;->a()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v8

    .line 44
    filled-new-array {v8}, [Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v8

    .line 48
    invoke-virtual {v7, v5, v8}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    const-string v7, "setReplacementMode"

    .line 52
    .line 53
    sget-object v8, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 54
    .line 55
    filled-new-array {v8}, [Ljava/lang/Class;

    .line 56
    .line 57
    .line 58
    move-result-object v8

    .line 59
    invoke-virtual {v4, v7, v8}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 60
    .line 61
    .line 62
    move-result-object v7

    .line 63
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 64
    .line 65
    .line 66
    move-result-object v8

    .line 67
    filled-new-array {v8}, [Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v8

    .line 71
    invoke-virtual {v7, v5, v8}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    const-string v7, "build"

    .line 75
    .line 76
    invoke-virtual {v4, v7, v6}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 77
    .line 78
    .line 79
    move-result-object v4

    .line 80
    invoke-virtual {v4, v5, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v4

    .line 84
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    .line 86
    .line 87
    move-result-object v5

    .line 88
    const-string v6, "setSubscriptionProductReplacementParams"

    .line 89
    .line 90
    filled-new-array {v3}, [Ljava/lang/Class;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    invoke-virtual {v5, v6, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    filled-new-array {v4}, [Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    invoke-virtual {v3, p1, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    sget-object p1, LM8/V;->a:LM8/V;

    .line 106
    .line 107
    invoke-virtual {p2}, LM8/L1;->a()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    invoke-virtual {p2}, LM8/L1;->b()LM8/M1;

    .line 112
    .line 113
    .line 114
    move-result-object p2

    .line 115
    new-instance v4, Ljava/lang/StringBuilder;

    .line 116
    .line 117
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 118
    .line 119
    .line 120
    const-string v5, "Applied SubscriptionProductReplacementParams: oldProductId="

    .line 121
    .line 122
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    const-string v3, ", mode="

    .line 129
    .line 130
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {v4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    const-string p2, " (constant="

    .line 137
    .line 138
    invoke-virtual {v4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    const-string p2, ")"

    .line 145
    .line 146
    invoke-virtual {v4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object p2

    .line 153
    invoke-virtual {p1, p2, v1}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_2
    .catch LM8/T; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 154
    .line 155
    .line 156
    return-void

    .line 157
    :catch_0
    move-exception p1

    .line 158
    goto :goto_0

    .line 159
    :catch_1
    move-exception p1

    .line 160
    goto :goto_1

    .line 161
    :goto_0
    sget-object p2, LM8/V;->a:LM8/V;

    .line 162
    .line 163
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    new-instance v2, Ljava/lang/StringBuilder;

    .line 168
    .line 169
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 170
    .line 171
    .line 172
    const-string v3, "Failed to apply SubscriptionProductReplacementParams: "

    .line 173
    .line 174
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 175
    .line 176
    .line 177
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 178
    .line 179
    .line 180
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    invoke-virtual {p2, v0, p1, v1}, LM8/V;->d(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    new-instance p2, LM8/T$d;

    .line 188
    .line 189
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    if-nez p1, :cond_0

    .line 194
    .line 195
    const-string p1, "Invalid subscription product replacement parameters"

    .line 196
    .line 197
    :cond_0
    invoke-direct {p2, p1}, LM8/T$d;-><init>(Ljava/lang/String;)V

    .line 198
    .line 199
    .line 200
    throw p2

    .line 201
    :goto_1
    throw p1

    .line 202
    :catch_2
    sget-object p1, LM8/V;->a:LM8/V;

    .line 203
    .line 204
    const-string p2, "SubscriptionProductReplacementParams class not found. Requires Billing Library 8.1.0+."

    .line 205
    .line 206
    invoke-virtual {p1, p2, v1}, LM8/V;->k(Ljava/lang/String;Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    new-instance p1, LM8/T$f;

    .line 210
    .line 211
    invoke-direct {p1, v0}, LM8/T$f;-><init>(Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    throw p1

    .line 215
    :catch_3
    sget-object p1, LM8/V;->a:LM8/V;

    .line 216
    .line 217
    const-string p2, "setSubscriptionProductReplacementParams not found. Requires Billing Library 8.1.0+."

    .line 218
    .line 219
    invoke-virtual {p1, p2, v1}, LM8/V;->k(Ljava/lang/String;Ljava/lang/String;)V

    .line 220
    .line 221
    .line 222
    new-instance p1, LM8/T$f;

    .line 223
    .line 224
    invoke-direct {p1, v0}, LM8/T$f;-><init>(Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    throw p1
.end method

.method private static final A1(Ljava/util/List;LM8/i0;)Ljava/util/List;
    .locals 4

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_2

    .line 15
    .line 16
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Lkotlin/Pair;

    .line 21
    .line 22
    invoke-virtual {v1}, Lkotlin/Pair;->a()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, LM8/i1;

    .line 27
    .line 28
    invoke-virtual {v1}, Lkotlin/Pair;->b()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    check-cast v1, Ljava/lang/String;

    .line 33
    .line 34
    iget-object v3, p1, LM8/i0;->t:Ljava/util/Set;

    .line 35
    .line 36
    invoke-interface {v3, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    const/4 v2, 0x0

    .line 44
    :goto_1
    if-eqz v2, :cond_0

    .line 45
    .line 46
    invoke-interface {v0, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    return-object v0
.end method

.method public static synthetic B(LM8/i0;LM8/r;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)LMa/D;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, LM8/i0;->Y0(LM8/i0;LM8/r;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method private final B0(LM8/f;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, LM8/i0$h;->b:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p1, v0, :cond_2

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p1, v0, :cond_1

    .line 14
    .line 15
    const/4 v0, 0x3

    .line 16
    if-ne p1, v0, :cond_0

    .line 17
    .line 18
    const-string p1, "RECTANGULAR_TWO_BY_TWO"

    .line 19
    .line 20
    return-object p1

    .line 21
    :cond_0
    new-instance p1, LMa/n;

    .line 22
    .line 23
    invoke-direct {p1}, LMa/n;-><init>()V

    .line 24
    .line 25
    .line 26
    throw p1

    .line 27
    :cond_1
    const-string p1, "RECTANGULAR_THREE_BY_ONE"

    .line 28
    .line 29
    return-object p1

    .line 30
    :cond_2
    const-string p1, "RECTANGULAR_FOUR_BY_ONE"

    .line 31
    .line 32
    return-object p1
.end method

.method private final B1(Lcom/android/billingclient/api/a;LN8/c;Lcom/android/billingclient/api/e;Ljava/util/List;)V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v0, p2

    .line 6
    .line 7
    move-object/from16 v3, p4

    .line 8
    .line 9
    new-instance v4, Lbb/D;

    .line 10
    .line 11
    invoke-direct {v4}, Lbb/D;-><init>()V

    .line 12
    .line 13
    .line 14
    new-instance v5, LM8/X;

    .line 15
    .line 16
    invoke-direct {v5, v4, v1, v2}, LM8/X;-><init>(Lbb/D;LM8/i0;Lcom/android/billingclient/api/a;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v5}, LN8/c;->b(Lab/a;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v5

    .line 23
    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 24
    .line 25
    invoke-static {v5, v6}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v5

    .line 29
    if-nez v5, :cond_0

    .line 30
    .line 31
    goto/16 :goto_f

    .line 32
    .line 33
    :cond_0
    iget-object v4, v4, Lbb/D;->q:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v4, LM8/i0$f;

    .line 36
    .line 37
    sget-object v5, LM8/V;->a:LM8/V;

    .line 38
    .line 39
    invoke-virtual/range {p3 .. p3}, Lcom/android/billingclient/api/e;->c()I

    .line 40
    .line 41
    .line 42
    move-result v6

    .line 43
    invoke-virtual/range {p3 .. p3}, Lcom/android/billingclient/api/e;->a()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v7

    .line 47
    if-eqz v3, :cond_1

    .line 48
    .line 49
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 50
    .line 51
    .line 52
    move-result v9

    .line 53
    goto :goto_0

    .line 54
    :cond_1
    const/4 v9, 0x0

    .line 55
    :goto_0
    new-instance v10, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 58
    .line 59
    .line 60
    const-string v11, "onPurchasesUpdated: code="

    .line 61
    .line 62
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v10, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    const-string v6, " msg="

    .line 69
    .line 70
    invoke-virtual {v10, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    const-string v7, " count="

    .line 77
    .line 78
    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v7

    .line 88
    const-string v9, "OpenIapModule"

    .line 89
    .line 90
    invoke-virtual {v5, v7, v9}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    if-eqz v3, :cond_2

    .line 94
    .line 95
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 96
    .line 97
    .line 98
    move-result-object v5

    .line 99
    const/4 v7, 0x0

    .line 100
    :goto_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 101
    .line 102
    .line 103
    move-result v10

    .line 104
    if-eqz v10, :cond_2

    .line 105
    .line 106
    add-int/lit8 v10, v7, 0x1

    .line 107
    .line 108
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v11

    .line 112
    check-cast v11, Lx3/A;

    .line 113
    .line 114
    sget-object v12, LM8/V;->a:LM8/V;

    .line 115
    .line 116
    invoke-virtual {v11}, Lx3/A;->c()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v13

    .line 120
    invoke-virtual {v11}, Lx3/A;->h()I

    .line 121
    .line 122
    .line 123
    move-result v14

    .line 124
    invoke-virtual {v11}, Lx3/A;->n()Z

    .line 125
    .line 126
    .line 127
    move-result v15

    .line 128
    invoke-virtual {v11}, Lx3/A;->m()Z

    .line 129
    .line 130
    .line 131
    move-result v8

    .line 132
    invoke-virtual {v11}, Lx3/A;->g()Ljava/util/List;

    .line 133
    .line 134
    .line 135
    move-result-object v11

    .line 136
    move-object/from16 v16, v4

    .line 137
    .line 138
    new-instance v4, Ljava/lang/StringBuilder;

    .line 139
    .line 140
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 141
    .line 142
    .line 143
    move-object/from16 v17, v5

    .line 144
    .line 145
    const-string v5, "[Purchase "

    .line 146
    .line 147
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    const-string v5, "] orderId="

    .line 154
    .line 155
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    const-string v5, " state="

    .line 162
    .line 163
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    invoke-virtual {v4, v14}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    const-string v5, " autoRenew="

    .line 170
    .line 171
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    invoke-virtual {v4, v15}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 175
    .line 176
    .line 177
    const-string v5, " acknowledged="

    .line 178
    .line 179
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 180
    .line 181
    .line 182
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 183
    .line 184
    .line 185
    const-string v5, " products="

    .line 186
    .line 187
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 188
    .line 189
    .line 190
    invoke-virtual {v4, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 191
    .line 192
    .line 193
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v4

    .line 197
    invoke-virtual {v12, v4, v9}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 198
    .line 199
    .line 200
    move v7, v10

    .line 201
    move-object/from16 v4, v16

    .line 202
    .line 203
    move-object/from16 v5, v17

    .line 204
    .line 205
    goto :goto_1

    .line 206
    :cond_2
    move-object/from16 v16, v4

    .line 207
    .line 208
    invoke-virtual/range {p3 .. p3}, Lcom/android/billingclient/api/e;->c()I

    .line 209
    .line 210
    .line 211
    move-result v4

    .line 212
    const/4 v5, 0x1

    .line 213
    if-nez v4, :cond_1e

    .line 214
    .line 215
    const/4 v4, 0x0

    .line 216
    if-eqz v3, :cond_1c

    .line 217
    .line 218
    new-instance v6, Ljava/util/ArrayList;

    .line 219
    .line 220
    const/16 v7, 0xa

    .line 221
    .line 222
    invoke-static {v3, v7}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 223
    .line 224
    .line 225
    move-result v7

    .line 226
    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 227
    .line 228
    .line 229
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 230
    .line 231
    .line 232
    move-result-object v3

    .line 233
    :goto_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 234
    .line 235
    .line 236
    move-result v7

    .line 237
    if-eqz v7, :cond_12

    .line 238
    .line 239
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    move-result-object v7

    .line 243
    check-cast v7, Lx3/A;

    .line 244
    .line 245
    invoke-virtual {v7}, Lx3/A;->g()Ljava/util/List;

    .line 246
    .line 247
    .line 248
    move-result-object v8

    .line 249
    const-string v10, "getProducts(...)"

    .line 250
    .line 251
    invoke-static {v8, v10}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 252
    .line 253
    .line 254
    invoke-static {v8}, LNa/u;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    move-result-object v8

    .line 258
    check-cast v8, Ljava/lang/String;

    .line 259
    .line 260
    if-eqz v8, :cond_3

    .line 261
    .line 262
    iget-object v11, v1, LM8/i0;->l:LN8/v;

    .line 263
    .line 264
    invoke-virtual {v11, v8}, LN8/v;->e(Ljava/lang/String;)Lcom/android/billingclient/api/i;

    .line 265
    .line 266
    .line 267
    move-result-object v11

    .line 268
    goto :goto_3

    .line 269
    :cond_3
    move-object v11, v4

    .line 270
    :goto_3
    if-eqz v16, :cond_6

    .line 271
    .line 272
    invoke-virtual {v7}, Lx3/A;->g()Ljava/util/List;

    .line 273
    .line 274
    .line 275
    move-result-object v12

    .line 276
    invoke-static {v12, v10}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 277
    .line 278
    .line 279
    if-eqz v12, :cond_4

    .line 280
    .line 281
    invoke-interface {v12}, Ljava/util/Collection;->isEmpty()Z

    .line 282
    .line 283
    .line 284
    move-result v10

    .line 285
    if-eqz v10, :cond_4

    .line 286
    .line 287
    goto :goto_4

    .line 288
    :cond_4
    invoke-interface {v12}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 289
    .line 290
    .line 291
    move-result-object v10

    .line 292
    :cond_5
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    .line 293
    .line 294
    .line 295
    move-result v12

    .line 296
    if-eqz v12, :cond_6

    .line 297
    .line 298
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 299
    .line 300
    .line 301
    move-result-object v12

    .line 302
    check-cast v12, Ljava/lang/String;

    .line 303
    .line 304
    invoke-virtual/range {v16 .. v16}, LM8/i0$f;->h()Ljava/util/Set;

    .line 305
    .line 306
    .line 307
    move-result-object v13

    .line 308
    invoke-interface {v13, v12}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 309
    .line 310
    .line 311
    move-result v12

    .line 312
    if-eqz v12, :cond_5

    .line 313
    .line 314
    move v10, v5

    .line 315
    goto :goto_5

    .line 316
    :cond_6
    :goto_4
    const/4 v10, 0x0

    .line 317
    :goto_5
    const-string v12, "subs"

    .line 318
    .line 319
    if-eqz v11, :cond_7

    .line 320
    .line 321
    invoke-virtual {v11}, Lcom/android/billingclient/api/i;->f()Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object v13

    .line 325
    if-nez v13, :cond_a

    .line 326
    .line 327
    :cond_7
    if-eqz v16, :cond_8

    .line 328
    .line 329
    invoke-virtual/range {v16 .. v16}, LM8/i0$f;->g()Ljava/lang/String;

    .line 330
    .line 331
    .line 332
    move-result-object v13

    .line 333
    if-eqz v13, :cond_8

    .line 334
    .line 335
    if-eqz v10, :cond_8

    .line 336
    .line 337
    goto :goto_6

    .line 338
    :cond_8
    move-object v13, v4

    .line 339
    :goto_6
    if-nez v13, :cond_a

    .line 340
    .line 341
    invoke-virtual {v7}, Lx3/A;->n()Z

    .line 342
    .line 343
    .line 344
    move-result v13

    .line 345
    if-eqz v13, :cond_9

    .line 346
    .line 347
    move-object v13, v12

    .line 348
    goto :goto_7

    .line 349
    :cond_9
    const-string v13, "inapp"

    .line 350
    .line 351
    :cond_a
    :goto_7
    invoke-static {v13, v12}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 352
    .line 353
    .line 354
    move-result v12

    .line 355
    if-eqz v12, :cond_10

    .line 356
    .line 357
    if-eqz v8, :cond_d

    .line 358
    .line 359
    if-eqz v16, :cond_b

    .line 360
    .line 361
    invoke-virtual/range {v16 .. v16}, LM8/i0$f;->i()Ljava/util/Map;

    .line 362
    .line 363
    .line 364
    move-result-object v12

    .line 365
    if-eqz v12, :cond_b

    .line 366
    .line 367
    invoke-interface {v12, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 368
    .line 369
    .line 370
    move-result-object v8

    .line 371
    check-cast v8, Ljava/lang/String;

    .line 372
    .line 373
    goto :goto_8

    .line 374
    :cond_b
    move-object v8, v4

    .line 375
    :goto_8
    if-eqz v8, :cond_d

    .line 376
    .line 377
    if-eqz v10, :cond_c

    .line 378
    .line 379
    goto :goto_9

    .line 380
    :cond_c
    move-object v8, v4

    .line 381
    :goto_9
    if-eqz v8, :cond_d

    .line 382
    .line 383
    goto :goto_b

    .line 384
    :cond_d
    if-eqz v11, :cond_e

    .line 385
    .line 386
    invoke-virtual {v11}, Lcom/android/billingclient/api/i;->g()Ljava/util/List;

    .line 387
    .line 388
    .line 389
    move-result-object v8

    .line 390
    goto :goto_a

    .line 391
    :cond_e
    move-object v8, v4

    .line 392
    :goto_a
    if-nez v8, :cond_f

    .line 393
    .line 394
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 395
    .line 396
    .line 397
    move-result-object v8

    .line 398
    :cond_f
    invoke-static {v8}, LNa/u;->K0(Ljava/util/List;)Ljava/lang/Object;

    .line 399
    .line 400
    .line 401
    move-result-object v8

    .line 402
    check-cast v8, Lcom/android/billingclient/api/i$e;

    .line 403
    .line 404
    if-eqz v8, :cond_10

    .line 405
    .line 406
    invoke-virtual {v8}, Lcom/android/billingclient/api/i$e;->a()Ljava/lang/String;

    .line 407
    .line 408
    .line 409
    move-result-object v8

    .line 410
    goto :goto_b

    .line 411
    :cond_10
    move-object v8, v4

    .line 412
    :goto_b
    sget-object v10, LM8/V;->a:LM8/V;

    .line 413
    .line 414
    invoke-virtual {v7}, Lx3/A;->g()Ljava/util/List;

    .line 415
    .line 416
    .line 417
    move-result-object v12

    .line 418
    if-eqz v11, :cond_11

    .line 419
    .line 420
    move v11, v5

    .line 421
    goto :goto_c

    .line 422
    :cond_11
    const/4 v11, 0x0

    .line 423
    :goto_c
    new-instance v14, Ljava/lang/StringBuilder;

    .line 424
    .line 425
    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    .line 426
    .line 427
    .line 428
    const-string v15, "Mapping purchase products="

    .line 429
    .line 430
    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 431
    .line 432
    .line 433
    invoke-virtual {v14, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 434
    .line 435
    .line 436
    const-string v12, " to type="

    .line 437
    .line 438
    invoke-virtual {v14, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 439
    .line 440
    .line 441
    invoke-virtual {v14, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 442
    .line 443
    .line 444
    const-string v12, " basePlanId="

    .line 445
    .line 446
    invoke-virtual {v14, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 447
    .line 448
    .line 449
    invoke-virtual {v14, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 450
    .line 451
    .line 452
    const-string v12, " (cached="

    .line 453
    .line 454
    invoke-virtual {v14, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 455
    .line 456
    .line 457
    invoke-virtual {v14, v11}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 458
    .line 459
    .line 460
    const-string v11, ")"

    .line 461
    .line 462
    invoke-virtual {v14, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 463
    .line 464
    .line 465
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 466
    .line 467
    .line 468
    move-result-object v11

    .line 469
    invoke-virtual {v10, v11, v9}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 470
    .line 471
    .line 472
    sget-object v10, LP8/a;->a:LP8/a;

    .line 473
    .line 474
    invoke-virtual {v10, v7, v13, v8}, LP8/a;->h(Lx3/A;Ljava/lang/String;Ljava/lang/String;)LM8/i1;

    .line 475
    .line 476
    .line 477
    move-result-object v7

    .line 478
    invoke-interface {v6, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 479
    .line 480
    .line 481
    goto/16 :goto_2

    .line 482
    .line 483
    :cond_12
    if-eqz v16, :cond_15

    .line 484
    .line 485
    invoke-virtual/range {v16 .. v16}, LM8/i0$f;->f()Ljava/lang/Double;

    .line 486
    .line 487
    .line 488
    move-result-object v3

    .line 489
    if-eqz v3, :cond_15

    .line 490
    .line 491
    invoke-virtual {v3}, Ljava/lang/Number;->doubleValue()D

    .line 492
    .line 493
    .line 494
    move-result-wide v14

    .line 495
    new-instance v3, Ljava/util/ArrayList;

    .line 496
    .line 497
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 498
    .line 499
    .line 500
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 501
    .line 502
    .line 503
    move-result-object v7

    .line 504
    :cond_13
    :goto_d
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 505
    .line 506
    .line 507
    move-result v8

    .line 508
    if-eqz v8, :cond_16

    .line 509
    .line 510
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 511
    .line 512
    .line 513
    move-result-object v8

    .line 514
    move-object v10, v8

    .line 515
    check-cast v10, LM8/i1;

    .line 516
    .line 517
    move-object v12, v10

    .line 518
    invoke-virtual {v12}, LM8/i1;->m()D

    .line 519
    .line 520
    .line 521
    move-result-wide v10

    .line 522
    invoke-virtual {v12}, LM8/i1;->b()Ljava/lang/String;

    .line 523
    .line 524
    .line 525
    move-result-object v13

    .line 526
    invoke-static {v13}, LNa/u;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 527
    .line 528
    .line 529
    move-result-object v13

    .line 530
    invoke-virtual {v12}, LM8/i1;->h()Ljava/util/List;

    .line 531
    .line 532
    .line 533
    move-result-object v12

    .line 534
    if-nez v12, :cond_14

    .line 535
    .line 536
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 537
    .line 538
    .line 539
    move-result-object v12

    .line 540
    :cond_14
    invoke-static {v13, v12}, LNa/u;->F0(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    .line 541
    .line 542
    .line 543
    move-result-object v12

    .line 544
    invoke-virtual/range {v16 .. v16}, LM8/i0$f;->h()Ljava/util/Set;

    .line 545
    .line 546
    .line 547
    move-result-object v13

    .line 548
    invoke-static/range {v10 .. v15}, LN8/j;->e(DLjava/util/Collection;Ljava/util/Set;D)Z

    .line 549
    .line 550
    .line 551
    move-result v10

    .line 552
    if-eqz v10, :cond_13

    .line 553
    .line 554
    invoke-interface {v3, v8}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 555
    .line 556
    .line 557
    goto :goto_d

    .line 558
    :cond_15
    move-object v3, v4

    .line 559
    :cond_16
    if-nez v3, :cond_17

    .line 560
    .line 561
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 562
    .line 563
    .line 564
    move-result-object v3

    .line 565
    :cond_17
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 566
    .line 567
    .line 568
    move-result v7

    .line 569
    if-nez v7, :cond_18

    .line 570
    .line 571
    if-eqz v16, :cond_18

    .line 572
    .line 573
    invoke-virtual/range {v16 .. v16}, LM8/i0$f;->c()Lkotlin/jvm/functions/Function1;

    .line 574
    .line 575
    .line 576
    move-result-object v4

    .line 577
    invoke-direct {v1, v2, v4, v5}, LM8/i0;->L0(Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;Z)LM8/i0$f;

    .line 578
    .line 579
    .line 580
    move-result-object v4

    .line 581
    if-nez v4, :cond_18

    .line 582
    .line 583
    goto/16 :goto_f

    .line 584
    .line 585
    :cond_18
    sget-object v2, LM8/V;->a:LM8/V;

    .line 586
    .line 587
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 588
    .line 589
    .line 590
    move-result v5

    .line 591
    new-instance v7, Ljava/lang/StringBuilder;

    .line 592
    .line 593
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 594
    .line 595
    .line 596
    const-string v8, "Mapped purchases count="

    .line 597
    .line 598
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 599
    .line 600
    .line 601
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 602
    .line 603
    .line 604
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 605
    .line 606
    .line 607
    move-result-object v5

    .line 608
    invoke-virtual {v2, v5, v9}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 609
    .line 610
    .line 611
    invoke-direct {v1, v6, v0}, LM8/i0;->z1(Ljava/util/List;LN8/c;)V

    .line 612
    .line 613
    .line 614
    invoke-interface {v6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 615
    .line 616
    .line 617
    move-result-object v2

    .line 618
    :cond_19
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 619
    .line 620
    .line 621
    move-result v0

    .line 622
    if-eqz v0, :cond_1a

    .line 623
    .line 624
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 625
    .line 626
    .line 627
    move-result-object v0

    .line 628
    move-object v5, v0

    .line 629
    check-cast v5, LM8/i1;

    .line 630
    .line 631
    iget-object v0, v1, LM8/i0;->o:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 632
    .line 633
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    .line 634
    .line 635
    .line 636
    move-result-object v7

    .line 637
    const-string v0, "iterator(...)"

    .line 638
    .line 639
    invoke-static {v7, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 640
    .line 641
    .line 642
    :goto_e
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 643
    .line 644
    .line 645
    move-result v0

    .line 646
    if-eqz v0, :cond_19

    .line 647
    .line 648
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 649
    .line 650
    .line 651
    move-result-object v0

    .line 652
    check-cast v0, Ldev/hyo/openiap/listener/OpenIapPurchaseUpdateListener;

    .line 653
    .line 654
    :try_start_0
    sget-object v8, LMa/q;->r:LMa/q$a;

    .line 655
    .line 656
    invoke-interface {v0, v5}, Ldev/hyo/openiap/listener/OpenIapPurchaseUpdateListener;->onPurchaseUpdated(LM8/h1;)V

    .line 657
    .line 658
    .line 659
    sget-object v0, LMa/D;->a:LMa/D;

    .line 660
    .line 661
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 662
    .line 663
    .line 664
    goto :goto_e

    .line 665
    :catchall_0
    move-exception v0

    .line 666
    sget-object v8, LMa/q;->r:LMa/q$a;

    .line 667
    .line 668
    invoke-static {v0}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 669
    .line 670
    .line 671
    move-result-object v0

    .line 672
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 673
    .line 674
    .line 675
    goto :goto_e

    .line 676
    :cond_1a
    if-eqz v4, :cond_1b

    .line 677
    .line 678
    invoke-virtual {v4}, LM8/i0$f;->c()Lkotlin/jvm/functions/Function1;

    .line 679
    .line 680
    .line 681
    move-result-object v0

    .line 682
    invoke-static {v3}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 683
    .line 684
    .line 685
    move-result-object v2

    .line 686
    invoke-static {v2}, LMa/q;->a(Ljava/lang/Object;)LMa/q;

    .line 687
    .line 688
    .line 689
    move-result-object v2

    .line 690
    invoke-interface {v0, v2}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 691
    .line 692
    .line 693
    goto/16 :goto_f

    .line 694
    .line 695
    :cond_1b
    invoke-interface {v6}, Ljava/util/Collection;->isEmpty()Z

    .line 696
    .line 697
    .line 698
    move-result v0

    .line 699
    if-nez v0, :cond_20

    .line 700
    .line 701
    if-eqz v16, :cond_20

    .line 702
    .line 703
    sget-object v0, LM8/V;->a:LM8/V;

    .line 704
    .line 705
    const-string v2, "Ignoring unrelated purchase update while another purchase is pending"

    .line 706
    .line 707
    invoke-virtual {v0, v2, v9}, LM8/V;->k(Ljava/lang/String;Ljava/lang/String;)V

    .line 708
    .line 709
    .line 710
    goto/16 :goto_f

    .line 711
    .line 712
    :cond_1c
    sget-object v0, LM8/V;->a:LM8/V;

    .line 713
    .line 714
    const-string v3, "Purchase successful but purchases list is null (DEFERRED mode)"

    .line 715
    .line 716
    invoke-virtual {v0, v3, v9}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 717
    .line 718
    .line 719
    if-eqz v16, :cond_1d

    .line 720
    .line 721
    invoke-virtual/range {v16 .. v16}, LM8/i0$f;->f()Ljava/lang/Double;

    .line 722
    .line 723
    .line 724
    move-result-object v4

    .line 725
    :cond_1d
    if-eqz v4, :cond_20

    .line 726
    .line 727
    invoke-virtual/range {v16 .. v16}, LM8/i0$f;->c()Lkotlin/jvm/functions/Function1;

    .line 728
    .line 729
    .line 730
    move-result-object v3

    .line 731
    sget-object v0, LMa/q;->r:LMa/q$a;

    .line 732
    .line 733
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 734
    .line 735
    .line 736
    move-result-object v0

    .line 737
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 738
    .line 739
    .line 740
    move-result-object v4

    .line 741
    const/16 v7, 0x8

    .line 742
    .line 743
    const/4 v8, 0x0

    .line 744
    const/4 v5, 0x0

    .line 745
    const/4 v6, 0x1

    .line 746
    invoke-static/range {v1 .. v8}, LM8/i0;->e1(LM8/i0;Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;LM8/T;ZILjava/lang/Object;)V

    .line 747
    .line 748
    .line 749
    return-void

    .line 750
    :cond_1e
    invoke-virtual/range {p3 .. p3}, Lcom/android/billingclient/api/e;->b()I

    .line 751
    .line 752
    .line 753
    move-result v0

    .line 754
    invoke-static {v0}, LP8/c;->b(I)LM8/G1;

    .line 755
    .line 756
    .line 757
    move-result-object v0

    .line 758
    invoke-virtual/range {p3 .. p3}, Lcom/android/billingclient/api/e;->c()I

    .line 759
    .line 760
    .line 761
    move-result v1

    .line 762
    if-ne v1, v5, :cond_1f

    .line 763
    .line 764
    new-instance v1, LM8/T$D;

    .line 765
    .line 766
    invoke-virtual/range {p3 .. p3}, Lcom/android/billingclient/api/e;->a()Ljava/lang/String;

    .line 767
    .line 768
    .line 769
    move-result-object v2

    .line 770
    invoke-direct {v1, v2}, LM8/T$D;-><init>(Ljava/lang/String;)V

    .line 771
    .line 772
    .line 773
    invoke-virtual {v1, v0}, LM8/T;->j(LM8/G1;)LM8/T;

    .line 774
    .line 775
    .line 776
    move-result-object v5

    .line 777
    if-eqz v16, :cond_20

    .line 778
    .line 779
    invoke-virtual/range {v16 .. v16}, LM8/i0$f;->c()Lkotlin/jvm/functions/Function1;

    .line 780
    .line 781
    .line 782
    move-result-object v3

    .line 783
    sget-object v0, LMa/q;->r:LMa/q$a;

    .line 784
    .line 785
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 786
    .line 787
    .line 788
    move-result-object v0

    .line 789
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 790
    .line 791
    .line 792
    move-result-object v4

    .line 793
    const/4 v6, 0x1

    .line 794
    move-object/from16 v1, p0

    .line 795
    .line 796
    move-object/from16 v2, p1

    .line 797
    .line 798
    invoke-direct/range {v1 .. v6}, LM8/i0;->d1(Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;LM8/T;Z)V

    .line 799
    .line 800
    .line 801
    return-void

    .line 802
    :cond_1f
    sget-object v1, LM8/T;->t:LM8/T$c;

    .line 803
    .line 804
    invoke-virtual/range {p3 .. p3}, Lcom/android/billingclient/api/e;->c()I

    .line 805
    .line 806
    .line 807
    move-result v2

    .line 808
    invoke-virtual/range {p3 .. p3}, Lcom/android/billingclient/api/e;->a()Ljava/lang/String;

    .line 809
    .line 810
    .line 811
    move-result-object v3

    .line 812
    invoke-static {v1, v2, v3, v0}, LM8/U;->b(LM8/T$c;ILjava/lang/String;LM8/G1;)LM8/T;

    .line 813
    .line 814
    .line 815
    move-result-object v5

    .line 816
    sget-object v0, LM8/V;->a:LM8/V;

    .line 817
    .line 818
    invoke-virtual/range {p3 .. p3}, Lcom/android/billingclient/api/e;->c()I

    .line 819
    .line 820
    .line 821
    move-result v1

    .line 822
    invoke-virtual {v5}, LM8/T;->getMessage()Ljava/lang/String;

    .line 823
    .line 824
    .line 825
    move-result-object v2

    .line 826
    new-instance v3, Ljava/lang/StringBuilder;

    .line 827
    .line 828
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 829
    .line 830
    .line 831
    const-string v4, "Purchase failed: code="

    .line 832
    .line 833
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 834
    .line 835
    .line 836
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 837
    .line 838
    .line 839
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 840
    .line 841
    .line 842
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 843
    .line 844
    .line 845
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 846
    .line 847
    .line 848
    move-result-object v1

    .line 849
    invoke-virtual {v0, v1, v9}, LM8/V;->k(Ljava/lang/String;Ljava/lang/String;)V

    .line 850
    .line 851
    .line 852
    if-eqz v16, :cond_20

    .line 853
    .line 854
    invoke-virtual/range {v16 .. v16}, LM8/i0$f;->c()Lkotlin/jvm/functions/Function1;

    .line 855
    .line 856
    .line 857
    move-result-object v3

    .line 858
    sget-object v0, LMa/q;->r:LMa/q$a;

    .line 859
    .line 860
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 861
    .line 862
    .line 863
    move-result-object v0

    .line 864
    invoke-static {v0}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 865
    .line 866
    .line 867
    move-result-object v4

    .line 868
    const/4 v6, 0x1

    .line 869
    move-object/from16 v1, p0

    .line 870
    .line 871
    move-object/from16 v2, p1

    .line 872
    .line 873
    invoke-direct/range {v1 .. v6}, LM8/i0;->d1(Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;LM8/T;Z)V

    .line 874
    .line 875
    .line 876
    :cond_20
    :goto_f
    return-void
.end method

.method public static final synthetic C(LM8/i0;Lcom/android/billingclient/api/d$a;LM8/p;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LM8/i0;->z0(Lcom/android/billingclient/api/d$a;LM8/p;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final C0(LM8/i;)LM8/i;
    .locals 1

    .line 1
    sget-object v0, LM8/i;->s:LM8/i;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    sget-object p1, LM8/i;->x:LM8/i;

    .line 6
    .line 7
    :cond_0
    return-object p1
.end method

.method private static final C1(Lbb/D;LM8/i0;Lcom/android/billingclient/api/a;)Z
    .locals 2

    .line 1
    iget-object p1, p1, LM8/i0;->u:LM8/i0$f;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p1}, LM8/i0$f;->d()Lcom/android/billingclient/api/a;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    if-ne v1, p2, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object p1, v0

    .line 14
    :goto_0
    iput-object p1, p0, Lbb/D;->q:Ljava/lang/Object;

    .line 15
    .line 16
    const/4 p0, 0x1

    .line 17
    return p0
.end method

.method public static final synthetic D(LM8/i0;Lcom/android/billingclient/api/d$b$a;LM8/L1;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LM8/i0;->A0(Lcom/android/billingclient/api/d$b$a;LM8/L1;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final D0(Ljava/lang/Integer;)LM8/h;
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    sget-object p1, LM8/h;->s:LM8/h;

    .line 11
    .line 12
    return-object p1

    .line 13
    :cond_1
    :goto_0
    if-nez p1, :cond_2

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_2
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/4 v1, 0x1

    .line 21
    if-ne v0, v1, :cond_3

    .line 22
    .line 23
    sget-object p1, LM8/h;->t:LM8/h;

    .line 24
    .line 25
    return-object p1

    .line 26
    :cond_3
    :goto_1
    if-nez p1, :cond_4

    .line 27
    .line 28
    goto :goto_2

    .line 29
    :cond_4
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    const/4 v0, 0x2

    .line 34
    if-ne p1, v0, :cond_5

    .line 35
    .line 36
    sget-object p1, LM8/h;->u:LM8/h;

    .line 37
    .line 38
    return-object p1

    .line 39
    :cond_5
    :goto_2
    const/4 p1, 0x0

    .line 40
    return-object p1
.end method

.method private final D1(Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;)Z
    .locals 3

    .line 1
    iget-object v0, p0, LM8/i0;->e:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, LM8/i0;->d:Lcom/android/billingclient/api/a;

    .line 5
    .line 6
    if-ne v1, p1, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, LM8/i0;->u:LM8/i0$f;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {v1}, LM8/i0$f;->d()Lcom/android/billingclient/api/a;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    if-ne v2, p1, :cond_0

    .line 17
    .line 18
    invoke-virtual {v1}, LM8/i0$f;->c()Lkotlin/jvm/functions/Function1;

    .line 19
    .line 20
    .line 21
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    if-ne p1, p2, :cond_0

    .line 23
    .line 24
    const/4 p1, 0x1

    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    const/4 p1, 0x0

    .line 29
    :goto_0
    monitor-exit v0

    .line 30
    return p1

    .line 31
    :goto_1
    monitor-exit v0

    .line 32
    throw p1
.end method

.method public static final synthetic E(LM8/i0;LM8/f;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LM8/i0;->B0(LM8/f;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final E0(LM8/i;)I
    .locals 1

    .line 1
    sget-object v0, LM8/i0$h;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    packed-switch p1, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    new-instance p1, LMa/n;

    .line 13
    .line 14
    invoke-direct {p1}, LMa/n;-><init>()V

    .line 15
    .line 16
    .line 17
    throw p1

    .line 18
    :pswitch_0
    new-instance p1, LM8/T$d;

    .line 19
    .line 20
    const-string v0, "Cannot use UNSPECIFIED billing program"

    .line 21
    .line 22
    invoke-direct {p1, v0}, LM8/T$d;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1

    .line 26
    :pswitch_1
    new-instance p1, LM8/T$d;

    .line 27
    .line 28
    const-string v0, "USER_CHOICE_BILLING uses AlternativeBillingMode, not BillingProgram API"

    .line 29
    .line 30
    invoke-direct {p1, v0}, LM8/T$d;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw p1

    .line 34
    :pswitch_2
    const/4 p1, 0x5

    .line 35
    return p1

    .line 36
    :pswitch_3
    const/4 p1, 0x4

    .line 37
    return p1

    .line 38
    :pswitch_4
    const/4 p1, 0x3

    .line 39
    return p1

    .line 40
    :pswitch_5
    const/4 p1, 0x1

    .line 41
    return p1

    .line 42
    nop

    .line 43
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static final synthetic F(LM8/i0;LM8/i;)LM8/i;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LM8/i0;->C0(LM8/i;)LM8/i;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final F0(Ljava/lang/String;)Lcom/android/billingclient/api/e;
    .locals 2

    .line 1
    invoke-static {}, Lcom/android/billingclient/api/e;->d()Lcom/android/billingclient/api/e$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x6

    .line 6
    invoke-virtual {v0, v1}, Lcom/android/billingclient/api/e$a;->d(I)Lcom/android/billingclient/api/e$a;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0, p1}, Lcom/android/billingclient/api/e$a;->b(Ljava/lang/String;)Lcom/android/billingclient/api/e$a;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1}, Lcom/android/billingclient/api/e$a;->a()Lcom/android/billingclient/api/e;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const-string v0, "build(...)"

    .line 19
    .line 20
    invoke-static {p1, v0}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    return-object p1
.end method

.method public static final synthetic G(LM8/i0;Ljava/lang/Integer;)LM8/h;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LM8/i0;->D0(Ljava/lang/Integer;)LM8/h;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final G0(LM8/i0$a;J)Lcom/android/billingclient/api/a;
    .locals 11

    .line 1
    sget-object v0, LM8/V;->a:LM8/V;

    .line 2
    .line 3
    const-string v1, "=== buildBillingClient START ==="

    .line 4
    .line 5
    const-string v2, "OpenIapModule"

    .line 6
    .line 7
    invoke-virtual {v0, v1, v2}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, LM8/i0$a;->a()LM8/c;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    new-instance v3, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    const-string v4, "alternativeBillingMode: "

    .line 20
    .line 21
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v0, v1, v2}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    new-instance v1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 35
    .line 36
    invoke-direct {v1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 37
    .line 38
    .line 39
    new-instance v3, LM8/i0$j;

    .line 40
    .line 41
    invoke-direct {v3, v1}, LM8/i0$j;-><init>(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    invoke-direct {p0, v3, p2, p3}, LM8/i0;->v1(Lab/a;J)LN8/c;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    new-instance p3, LM8/b0;

    .line 49
    .line 50
    invoke-direct {p3, v1, p0, p2}, LM8/b0;-><init>(Ljava/util/concurrent/atomic/AtomicReference;LM8/i0;LN8/c;)V

    .line 51
    .line 52
    .line 53
    iget-object v3, p0, LM8/i0;->a:Landroid/content/Context;

    .line 54
    .line 55
    invoke-static {v3}, Lcom/android/billingclient/api/a;->g(Landroid/content/Context;)Lcom/android/billingclient/api/a$a;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    invoke-virtual {v3, p3}, Lcom/android/billingclient/api/a$a;->c(Lx3/C;)Lcom/android/billingclient/api/a$a;

    .line 60
    .line 61
    .line 62
    move-result-object p3

    .line 63
    invoke-static {}, Lcom/android/billingclient/api/h;->c()Lcom/android/billingclient/api/h$a;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    invoke-virtual {v3}, Lcom/android/billingclient/api/h$a;->b()Lcom/android/billingclient/api/h$a;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    invoke-virtual {v3}, Lcom/android/billingclient/api/h$a;->a()Lcom/android/billingclient/api/h;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    invoke-virtual {p3, v3}, Lcom/android/billingclient/api/a$a;->b(Lcom/android/billingclient/api/h;)Lcom/android/billingclient/api/a$a;

    .line 76
    .line 77
    .line 78
    move-result-object p3

    .line 79
    const-string v3, "enablePendingPurchases(...)"

    .line 80
    .line 81
    invoke-static {p3, v3}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    invoke-direct {p0, p3}, LM8/i0;->V0(Lcom/android/billingclient/api/a$a;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1}, LM8/i0$a;->a()LM8/c;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    sget-object v4, LM8/i0$h;->e:[I

    .line 92
    .line 93
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 94
    .line 95
    .line 96
    move-result v3

    .line 97
    aget v3, v4, v3

    .line 98
    .line 99
    const/4 v4, 0x1

    .line 100
    const-string v5, ": "

    .line 101
    .line 102
    if-eq v3, v4, :cond_4

    .line 103
    .line 104
    const/4 v4, 0x2

    .line 105
    if-eq v3, v4, :cond_2

    .line 106
    .line 107
    const/4 v4, 0x3

    .line 108
    if-ne v3, v4, :cond_1

    .line 109
    .line 110
    const-string v3, "=== ALTERNATIVE BILLING ONLY INITIALIZATION ==="

    .line 111
    .line 112
    invoke-virtual {v0, v3, v2}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    :try_start_0
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    invoke-virtual {v0}, Ljava/lang/Class;->getMethods()[Ljava/lang/reflect/Method;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    const-string v3, "getMethods(...)"

    .line 124
    .line 125
    invoke-static {v0, v3}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    new-instance v3, Ljava/util/ArrayList;

    .line 129
    .line 130
    array-length v4, v0

    .line 131
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 132
    .line 133
    .line 134
    array-length v4, v0

    .line 135
    const/4 v6, 0x0

    .line 136
    :goto_0
    if-ge v6, v4, :cond_0

    .line 137
    .line 138
    aget-object v7, v0, v6

    .line 139
    .line 140
    invoke-virtual {v7}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v7

    .line 144
    invoke-interface {v3, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    add-int/lit8 v6, v6, 0x1

    .line 148
    .line 149
    goto :goto_0

    .line 150
    :catch_0
    move-exception v0

    .line 151
    goto :goto_1

    .line 152
    :cond_0
    invoke-static {v3}, LNa/u;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    sget-object v3, LM8/V;->a:LM8/V;

    .line 157
    .line 158
    new-instance v4, Ljava/lang/StringBuilder;

    .line 159
    .line 160
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 161
    .line 162
    .line 163
    const-string v6, "All BillingClient.Builder methods: "

    .line 164
    .line 165
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    invoke-virtual {v3, v0, v2}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 176
    .line 177
    .line 178
    goto :goto_2

    .line 179
    :goto_1
    sget-object v3, LM8/V;->a:LM8/V;

    .line 180
    .line 181
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    new-instance v4, Ljava/lang/StringBuilder;

    .line 186
    .line 187
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 188
    .line 189
    .line 190
    const-string v6, "Could not list methods: "

    .line 191
    .line 192
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    invoke-virtual {v3, v0, v2}, LM8/V;->k(Ljava/lang/String;Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    :goto_2
    :try_start_1
    sget-object v0, LM8/V;->a:LM8/V;

    .line 206
    .line 207
    const-string v3, "Attempting to call enableAlternativeBillingOnly()..."

    .line 208
    .line 209
    invoke-virtual {v0, v3, v2}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 213
    .line 214
    .line 215
    move-result-object v3

    .line 216
    const-string v4, "enableAlternativeBillingOnly"

    .line 217
    .line 218
    const/4 v6, 0x0

    .line 219
    invoke-virtual {v3, v4, v6}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 220
    .line 221
    .line 222
    move-result-object v3

    .line 223
    new-instance v4, Ljava/lang/StringBuilder;

    .line 224
    .line 225
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 226
    .line 227
    .line 228
    const-string v7, "Method found: "

    .line 229
    .line 230
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 231
    .line 232
    .line 233
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 234
    .line 235
    .line 236
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v4

    .line 240
    invoke-virtual {v0, v4, v2}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {v3, p3, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    const-string v3, "\u2713 Alternative billing only enabled successfully"

    .line 247
    .line 248
    invoke-virtual {v0, v3, v2}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/NoSuchMethodException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 249
    .line 250
    .line 251
    const-string v3, "=== END ALTERNATIVE BILLING ONLY INITIALIZATION ==="

    .line 252
    .line 253
    invoke-virtual {v0, v3, v2}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 254
    .line 255
    .line 256
    goto/16 :goto_7

    .line 257
    .line 258
    :catch_1
    move-exception v0

    .line 259
    move-object p1, v0

    .line 260
    goto :goto_3

    .line 261
    :catch_2
    move-exception v0

    .line 262
    move-object p1, v0

    .line 263
    goto :goto_4

    .line 264
    :goto_3
    sget-object p2, LM8/V;->a:LM8/V;

    .line 265
    .line 266
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 267
    .line 268
    .line 269
    move-result-object p3

    .line 270
    invoke-virtual {p3}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object p3

    .line 274
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v0

    .line 278
    new-instance v1, Ljava/lang/StringBuilder;

    .line 279
    .line 280
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 281
    .line 282
    .line 283
    const-string v3, "\u2717 Failed to enable alternative billing only: "

    .line 284
    .line 285
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 286
    .line 287
    .line 288
    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 289
    .line 290
    .line 291
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 292
    .line 293
    .line 294
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 295
    .line 296
    .line 297
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object p3

    .line 301
    invoke-virtual {p2, p3, p1, v2}, LM8/V;->d(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 302
    .line 303
    .line 304
    throw p1

    .line 305
    :goto_4
    sget-object v3, LM8/V;->a:LM8/V;

    .line 306
    .line 307
    const-string p2, "\u2717 enableAlternativeBillingOnly() method not found"

    .line 308
    .line 309
    invoke-virtual {v3, p2, p1, v2}, LM8/V;->d(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 310
    .line 311
    .line 312
    const/4 v7, 0x2

    .line 313
    const/4 v8, 0x0

    .line 314
    const-string v4, "This method requires Billing Library 6.2+"

    .line 315
    .line 316
    const/4 v5, 0x0

    .line 317
    const-string v6, "OpenIapModule"

    .line 318
    .line 319
    invoke-static/range {v3 .. v8}, LM8/V;->e(LM8/V;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;ILjava/lang/Object;)V

    .line 320
    .line 321
    .line 322
    const-string v4, "Current library version: 9.1.0"

    .line 323
    .line 324
    const-string v6, "OpenIapModule"

    .line 325
    .line 326
    invoke-static/range {v3 .. v8}, LM8/V;->e(LM8/V;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;ILjava/lang/Object;)V

    .line 327
    .line 328
    .line 329
    const-string v4, "Alternative billing will NOT work - standard Google Play billing will be used"

    .line 330
    .line 331
    const-string v6, "OpenIapModule"

    .line 332
    .line 333
    invoke-static/range {v3 .. v8}, LM8/V;->e(LM8/V;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;ILjava/lang/Object;)V

    .line 334
    .line 335
    .line 336
    throw p1

    .line 337
    :cond_1
    new-instance p1, LMa/n;

    .line 338
    .line 339
    invoke-direct {p1}, LMa/n;-><init>()V

    .line 340
    .line 341
    .line 342
    throw p1

    .line 343
    :cond_2
    const-string v3, "=== USER CHOICE BILLING INITIALIZATION ==="

    .line 344
    .line 345
    invoke-virtual {v0, v3, v2}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 346
    .line 347
    .line 348
    :try_start_2
    const-class v3, Lx3/E;

    .line 349
    .line 350
    invoke-virtual {v3}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 351
    .line 352
    .line 353
    move-result-object v4

    .line 354
    filled-new-array {v3}, [Ljava/lang/Class;

    .line 355
    .line 356
    .line 357
    move-result-object v6

    .line 358
    new-instance v7, LM8/c0;

    .line 359
    .line 360
    invoke-direct {v7, p0, p2}, LM8/c0;-><init>(LM8/i0;LN8/c;)V

    .line 361
    .line 362
    .line 363
    invoke-static {v4, v6, v7}, Ljava/lang/reflect/Proxy;->newProxyInstance(Ljava/lang/ClassLoader;[Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    .line 364
    .line 365
    .line 366
    move-result-object v4

    .line 367
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 368
    .line 369
    .line 370
    move-result-object v6

    .line 371
    const-string v7, "enableUserChoiceBilling"

    .line 372
    .line 373
    filled-new-array {v3}, [Ljava/lang/Class;

    .line 374
    .line 375
    .line 376
    move-result-object v3

    .line 377
    invoke-virtual {v6, v7, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 378
    .line 379
    .line 380
    move-result-object v3

    .line 381
    filled-new-array {v4}, [Ljava/lang/Object;

    .line 382
    .line 383
    .line 384
    move-result-object v4

    .line 385
    invoke-virtual {v3, p3, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 386
    .line 387
    .line 388
    const-string v3, "\u2713 User choice billing enabled successfully"

    .line 389
    .line 390
    invoke-virtual {v0, v3, v2}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 391
    .line 392
    .line 393
    iget-object v3, p0, LM8/i0;->b:Ldev/hyo/openiap/listener/UserChoiceBillingListener;

    .line 394
    .line 395
    if-eqz v3, :cond_3

    .line 396
    .line 397
    const-string v3, "\u2713 UserChoiceBillingListener registered"

    .line 398
    .line 399
    invoke-virtual {v0, v3, v2}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 400
    .line 401
    .line 402
    goto :goto_5

    .line 403
    :catch_3
    move-exception v0

    .line 404
    move-object p1, v0

    .line 405
    goto :goto_6

    .line 406
    :cond_3
    const-string v3, "\u26a0 No UserChoiceBillingListener provided"

    .line 407
    .line 408
    invoke-virtual {v0, v3, v2}, LM8/V;->k(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_3

    .line 409
    .line 410
    .line 411
    :goto_5
    const-string v3, "=== END USER CHOICE BILLING INITIALIZATION ==="

    .line 412
    .line 413
    invoke-virtual {v0, v3, v2}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 414
    .line 415
    .line 416
    goto :goto_7

    .line 417
    :goto_6
    sget-object p2, LM8/V;->a:LM8/V;

    .line 418
    .line 419
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 420
    .line 421
    .line 422
    move-result-object p3

    .line 423
    invoke-virtual {p3}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 424
    .line 425
    .line 426
    move-result-object p3

    .line 427
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 428
    .line 429
    .line 430
    move-result-object v0

    .line 431
    new-instance v1, Ljava/lang/StringBuilder;

    .line 432
    .line 433
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 434
    .line 435
    .line 436
    const-string v3, "\u2717 Failed to enable user choice billing: "

    .line 437
    .line 438
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 439
    .line 440
    .line 441
    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 442
    .line 443
    .line 444
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 445
    .line 446
    .line 447
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 448
    .line 449
    .line 450
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 451
    .line 452
    .line 453
    move-result-object p3

    .line 454
    invoke-virtual {p2, p3, v2}, LM8/V;->k(Ljava/lang/String;Ljava/lang/String;)V

    .line 455
    .line 456
    .line 457
    const-string p3, "User choice billing requires Billing Library 7.0+ and Google Play Console setup"

    .line 458
    .line 459
    invoke-virtual {p2, p3, v2}, LM8/V;->k(Ljava/lang/String;Ljava/lang/String;)V

    .line 460
    .line 461
    .line 462
    throw p1

    .line 463
    :cond_4
    const-string v3, "Standard Google Play billing mode"

    .line 464
    .line 465
    invoke-virtual {v0, v3, v2}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 466
    .line 467
    .line 468
    :goto_7
    invoke-virtual {p1}, LM8/i0$a;->c()Ljava/util/Set;

    .line 469
    .line 470
    .line 471
    move-result-object v0

    .line 472
    check-cast v0, Ljava/util/Collection;

    .line 473
    .line 474
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 475
    .line 476
    .line 477
    move-result v0

    .line 478
    if-nez v0, :cond_b

    .line 479
    .line 480
    sget-object v0, LM8/V;->a:LM8/V;

    .line 481
    .line 482
    const-string v3, "=== BILLING PROGRAMS INITIALIZATION ==="

    .line 483
    .line 484
    invoke-virtual {v0, v3, v2}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 485
    .line 486
    .line 487
    invoke-virtual {p1}, LM8/i0$a;->c()Ljava/util/Set;

    .line 488
    .line 489
    .line 490
    move-result-object v0

    .line 491
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 492
    .line 493
    .line 494
    move-result-object v0

    .line 495
    :cond_5
    :goto_8
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 496
    .line 497
    .line 498
    move-result v3

    .line 499
    if-eqz v3, :cond_a

    .line 500
    .line 501
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 502
    .line 503
    .line 504
    move-result-object v3

    .line 505
    check-cast v3, LM8/i;

    .line 506
    .line 507
    sget-object v4, LM8/i;->t:LM8/i;

    .line 508
    .line 509
    if-ne v3, v4, :cond_6

    .line 510
    .line 511
    sget-object v3, LM8/V;->a:LM8/V;

    .line 512
    .line 513
    const-string v4, "\u2713 User Choice Billing handled via AlternativeBillingMode"

    .line 514
    .line 515
    invoke-virtual {v3, v4, v2}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 516
    .line 517
    .line 518
    goto :goto_8

    .line 519
    :cond_6
    sget-object v4, LM8/i0$h;->a:[I

    .line 520
    .line 521
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 522
    .line 523
    .line 524
    move-result v6

    .line 525
    aget v4, v4, v6

    .line 526
    .line 527
    const/4 v6, 0x5

    .line 528
    if-eq v4, v6, :cond_5

    .line 529
    .line 530
    const/4 v6, 0x6

    .line 531
    if-eq v4, v6, :cond_5

    .line 532
    .line 533
    invoke-direct {p0, v3}, LM8/i0;->E0(LM8/i;)I

    .line 534
    .line 535
    .line 536
    move-result v4

    .line 537
    sget-object v6, LM8/i;->w:LM8/i;

    .line 538
    .line 539
    const-string v7, "\u2717 EnableBillingProgramParams not found for "

    .line 540
    .line 541
    const-string v8, "\u2717 Failed to enable billing program "

    .line 542
    .line 543
    if-eq v3, v6, :cond_9

    .line 544
    .line 545
    sget-object v6, LM8/i;->x:LM8/i;

    .line 546
    .line 547
    if-ne v3, v6, :cond_7

    .line 548
    .line 549
    invoke-virtual {p1}, LM8/i0$a;->b()LM8/h;

    .line 550
    .line 551
    .line 552
    move-result-object v9

    .line 553
    sget-object v10, LM8/h;->t:LM8/h;

    .line 554
    .line 555
    if-eq v9, v10, :cond_7

    .line 556
    .line 557
    goto/16 :goto_d

    .line 558
    .line 559
    :cond_7
    if-ne v3, v6, :cond_8

    .line 560
    .line 561
    :try_start_3
    invoke-direct {p0, p3, v3, v4}, LM8/i0;->Z0(Lcom/android/billingclient/api/a$a;LM8/i;I)V

    .line 562
    .line 563
    .line 564
    sget-object v4, LM8/V;->a:LM8/V;

    .line 565
    .line 566
    const-string v6, "\u2713 Developer-rendered Billing Choice enabled without developer listener"

    .line 567
    .line 568
    invoke-virtual {v4, v6, v2}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_3
    .catch Ljava/lang/NoSuchMethodException; {:try_start_3 .. :try_end_3} :catch_5
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_4

    .line 569
    .line 570
    .line 571
    goto :goto_8

    .line 572
    :catch_4
    move-exception v0

    .line 573
    move-object p1, v0

    .line 574
    goto :goto_9

    .line 575
    :catch_5
    move-exception v0

    .line 576
    move-object p1, v0

    .line 577
    goto :goto_a

    .line 578
    :goto_9
    sget-object p2, LM8/V;->a:LM8/V;

    .line 579
    .line 580
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 581
    .line 582
    .line 583
    move-result-object p3

    .line 584
    new-instance v0, Ljava/lang/StringBuilder;

    .line 585
    .line 586
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 587
    .line 588
    .line 589
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 590
    .line 591
    .line 592
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 593
    .line 594
    .line 595
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 596
    .line 597
    .line 598
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 599
    .line 600
    .line 601
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 602
    .line 603
    .line 604
    move-result-object p3

    .line 605
    invoke-virtual {p2, p3, v2}, LM8/V;->k(Ljava/lang/String;Ljava/lang/String;)V

    .line 606
    .line 607
    .line 608
    throw p1

    .line 609
    :goto_a
    sget-object p2, LM8/V;->a:LM8/V;

    .line 610
    .line 611
    new-instance p3, Ljava/lang/StringBuilder;

    .line 612
    .line 613
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 614
    .line 615
    .line 616
    invoke-virtual {p3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 617
    .line 618
    .line 619
    invoke-virtual {p3, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 620
    .line 621
    .line 622
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 623
    .line 624
    .line 625
    move-result-object p3

    .line 626
    invoke-virtual {p2, p3, v2}, LM8/V;->k(Ljava/lang/String;Ljava/lang/String;)V

    .line 627
    .line 628
    .line 629
    throw p1

    .line 630
    :cond_8
    :try_start_4
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 631
    .line 632
    .line 633
    move-result-object v6

    .line 634
    const-string v7, "enableBillingProgram"

    .line 635
    .line 636
    sget-object v9, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 637
    .line 638
    filled-new-array {v9}, [Ljava/lang/Class;

    .line 639
    .line 640
    .line 641
    move-result-object v9

    .line 642
    invoke-virtual {v6, v7, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 643
    .line 644
    .line 645
    move-result-object v6

    .line 646
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 647
    .line 648
    .line 649
    move-result-object v7

    .line 650
    filled-new-array {v7}, [Ljava/lang/Object;

    .line 651
    .line 652
    .line 653
    move-result-object v7

    .line 654
    invoke-virtual {v6, p3, v7}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 655
    .line 656
    .line 657
    sget-object v6, LM8/V;->a:LM8/V;

    .line 658
    .line 659
    new-instance v7, Ljava/lang/StringBuilder;

    .line 660
    .line 661
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 662
    .line 663
    .line 664
    const-string v9, "\u2713 Billing program enabled: "

    .line 665
    .line 666
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 667
    .line 668
    .line 669
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 670
    .line 671
    .line 672
    const-string v9, " (constant="

    .line 673
    .line 674
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 675
    .line 676
    .line 677
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 678
    .line 679
    .line 680
    const-string v4, ")"

    .line 681
    .line 682
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 683
    .line 684
    .line 685
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 686
    .line 687
    .line 688
    move-result-object v4

    .line 689
    invoke-virtual {v6, v4, v2}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_4
    .catch Ljava/lang/NoSuchMethodException; {:try_start_4 .. :try_end_4} :catch_7
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_6

    .line 690
    .line 691
    .line 692
    goto/16 :goto_8

    .line 693
    .line 694
    :catch_6
    move-exception v0

    .line 695
    move-object p1, v0

    .line 696
    goto :goto_b

    .line 697
    :catch_7
    move-exception v0

    .line 698
    move-object p1, v0

    .line 699
    goto :goto_c

    .line 700
    :goto_b
    sget-object p2, LM8/V;->a:LM8/V;

    .line 701
    .line 702
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 703
    .line 704
    .line 705
    move-result-object p3

    .line 706
    new-instance v0, Ljava/lang/StringBuilder;

    .line 707
    .line 708
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 709
    .line 710
    .line 711
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 712
    .line 713
    .line 714
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 715
    .line 716
    .line 717
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 718
    .line 719
    .line 720
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 721
    .line 722
    .line 723
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 724
    .line 725
    .line 726
    move-result-object p3

    .line 727
    invoke-virtual {p2, p3, v2}, LM8/V;->k(Ljava/lang/String;Ljava/lang/String;)V

    .line 728
    .line 729
    .line 730
    throw p1

    .line 731
    :goto_c
    sget-object p2, LM8/V;->a:LM8/V;

    .line 732
    .line 733
    const-string p3, "\u2717 enableBillingProgram not found. Requires Billing Library 8.2.0+"

    .line 734
    .line 735
    invoke-virtual {p2, p3, v2}, LM8/V;->k(Ljava/lang/String;Ljava/lang/String;)V

    .line 736
    .line 737
    .line 738
    throw p1

    .line 739
    :cond_9
    :goto_d
    :try_start_5
    invoke-direct {p0, p3, v3, v4, p2}, LM8/i0;->W0(Lcom/android/billingclient/api/a$a;LM8/i;ILN8/c;)V

    .line 740
    .line 741
    .line 742
    sget-object v4, LM8/V;->a:LM8/V;

    .line 743
    .line 744
    new-instance v6, Ljava/lang/StringBuilder;

    .line 745
    .line 746
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 747
    .line 748
    .line 749
    const-string v9, "\u2713 Billing program enabled with developer listener: "

    .line 750
    .line 751
    invoke-virtual {v6, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 752
    .line 753
    .line 754
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 755
    .line 756
    .line 757
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 758
    .line 759
    .line 760
    move-result-object v6

    .line 761
    invoke-virtual {v4, v6, v2}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_5
    .catch Ljava/lang/NoSuchMethodException; {:try_start_5 .. :try_end_5} :catch_9
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_8

    .line 762
    .line 763
    .line 764
    goto/16 :goto_8

    .line 765
    .line 766
    :catch_8
    move-exception v0

    .line 767
    move-object p1, v0

    .line 768
    goto :goto_e

    .line 769
    :catch_9
    move-exception v0

    .line 770
    move-object p1, v0

    .line 771
    goto :goto_f

    .line 772
    :goto_e
    sget-object p2, LM8/V;->a:LM8/V;

    .line 773
    .line 774
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 775
    .line 776
    .line 777
    move-result-object p3

    .line 778
    new-instance v0, Ljava/lang/StringBuilder;

    .line 779
    .line 780
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 781
    .line 782
    .line 783
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 784
    .line 785
    .line 786
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 787
    .line 788
    .line 789
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 790
    .line 791
    .line 792
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 793
    .line 794
    .line 795
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 796
    .line 797
    .line 798
    move-result-object p3

    .line 799
    invoke-virtual {p2, p3, v2}, LM8/V;->k(Ljava/lang/String;Ljava/lang/String;)V

    .line 800
    .line 801
    .line 802
    throw p1

    .line 803
    :goto_f
    sget-object p2, LM8/V;->a:LM8/V;

    .line 804
    .line 805
    new-instance p3, Ljava/lang/StringBuilder;

    .line 806
    .line 807
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 808
    .line 809
    .line 810
    invoke-virtual {p3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 811
    .line 812
    .line 813
    invoke-virtual {p3, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 814
    .line 815
    .line 816
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 817
    .line 818
    .line 819
    move-result-object p3

    .line 820
    invoke-virtual {p2, p3, v2}, LM8/V;->k(Ljava/lang/String;Ljava/lang/String;)V

    .line 821
    .line 822
    .line 823
    throw p1

    .line 824
    :cond_a
    sget-object p1, LM8/V;->a:LM8/V;

    .line 825
    .line 826
    const-string p2, "=== END BILLING PROGRAMS INITIALIZATION ==="

    .line 827
    .line 828
    invoke-virtual {p1, p2, v2}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 829
    .line 830
    .line 831
    :cond_b
    sget-object p1, LM8/V;->a:LM8/V;

    .line 832
    .line 833
    const-string p2, "=== buildBillingClient END ==="

    .line 834
    .line 835
    invoke-virtual {p1, p2, v2}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 836
    .line 837
    .line 838
    invoke-virtual {p3}, Lcom/android/billingclient/api/a$a;->a()Lcom/android/billingclient/api/a;

    .line 839
    .line 840
    .line 841
    move-result-object p1

    .line 842
    const-string p2, "build(...)"

    .line 843
    .line 844
    invoke-static {p1, p2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 845
    .line 846
    .line 847
    invoke-virtual {v1, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 848
    .line 849
    .line 850
    return-object p1
.end method

.method public static final synthetic H(LM8/i0;LM8/i;)I
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LM8/i0;->E0(LM8/i;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final H0(Ljava/util/concurrent/atomic/AtomicReference;LM8/i0;LN8/c;Lcom/android/billingclient/api/e;Ljava/util/List;)V
    .locals 1

    .line 1
    const-string v0, "result"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Lcom/android/billingclient/api/a;

    .line 11
    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    invoke-direct {p1, p0, p2, p3, p4}, LM8/i0;->B1(Lcom/android/billingclient/api/a;LN8/c;Lcom/android/billingclient/api/e;Ljava/util/List;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method private final H1(Lcom/android/billingclient/api/a;)Lcom/android/billingclient/api/a;
    .locals 1

    .line 1
    iget-object v0, p0, LM8/i0;->d:Lcom/android/billingclient/api/a;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    if-nez p1, :cond_1

    .line 6
    .line 7
    :cond_0
    invoke-direct {p0}, LM8/i0;->I1()V

    .line 8
    .line 9
    .line 10
    :cond_1
    iput-object p1, p0, LM8/i0;->d:Lcom/android/billingclient/api/a;

    .line 11
    .line 12
    return-object v0
.end method

.method public static final synthetic I(LM8/i0;Ljava/lang/String;)Lcom/android/billingclient/api/e;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LM8/i0;->F0(Ljava/lang/String;)Lcom/android/billingclient/api/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final I0(LM8/i0;LN8/c;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    invoke-virtual {p3}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    const-string p3, "userSelectedAlternativeBilling"

    .line 6
    .line 7
    invoke-static {p2, p3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    const/4 p3, 0x0

    .line 12
    if-eqz p2, :cond_17

    .line 13
    .line 14
    sget-object p2, LM8/V;->a:LM8/V;

    .line 15
    .line 16
    const-string v0, "=== USER SELECTED ALTERNATIVE BILLING ==="

    .line 17
    .line 18
    const-string v1, "OpenIapModule"

    .line 19
    .line 20
    invoke-virtual {p2, v0, v1}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    if-eqz p4, :cond_0

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    aget-object p4, p4, v0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move-object p4, p3

    .line 30
    :goto_0
    const-string v0, "UserChoiceDetails received (sensitive fields redacted)"

    .line 31
    .line 32
    invoke-virtual {p2, v0, v1}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    if-eqz p4, :cond_1

    .line 36
    .line 37
    :try_start_0
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    goto :goto_1

    .line 42
    :catch_0
    move-exception p0

    .line 43
    goto/16 :goto_15

    .line 44
    .line 45
    :cond_1
    move-object p2, p3

    .line 46
    :goto_1
    if-eqz p2, :cond_2

    .line 47
    .line 48
    const-string v0, "getExternalTransactionToken"

    .line 49
    .line 50
    invoke-virtual {p2, v0, p3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 51
    .line 52
    .line 53
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 54
    goto :goto_2

    .line 55
    :cond_2
    move-object v0, p3

    .line 56
    :goto_2
    :try_start_1
    sget-object v2, LMa/q;->r:LMa/q$a;

    .line 57
    .line 58
    if-eqz p2, :cond_3

    .line 59
    .line 60
    const-string v2, "getOriginalExternalTransactionId"

    .line 61
    .line 62
    invoke-virtual {p2, v2, p3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    goto :goto_3

    .line 67
    :catchall_0
    move-exception v2

    .line 68
    goto :goto_4

    .line 69
    :cond_3
    move-object v2, p3

    .line 70
    :goto_3
    invoke-static {v2}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 74
    goto :goto_5

    .line 75
    :goto_4
    :try_start_2
    sget-object v3, LMa/q;->r:LMa/q$a;

    .line 76
    .line 77
    invoke-static {v2}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    invoke-static {v2}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    :goto_5
    invoke-static {v2}, LMa/q;->f(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v3

    .line 89
    if-eqz v3, :cond_4

    .line 90
    .line 91
    move-object v2, p3

    .line 92
    :cond_4
    check-cast v2, Ljava/lang/reflect/Method;

    .line 93
    .line 94
    if-eqz p2, :cond_5

    .line 95
    .line 96
    const-string v3, "getProducts"

    .line 97
    .line 98
    invoke-virtual {p2, v3, p3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 99
    .line 100
    .line 101
    move-result-object p2

    .line 102
    goto :goto_6

    .line 103
    :cond_5
    move-object p2, p3

    .line 104
    :goto_6
    if-eqz v0, :cond_6

    .line 105
    .line 106
    invoke-virtual {v0, p4, p3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    goto :goto_7

    .line 111
    :cond_6
    move-object v0, p3

    .line 112
    :goto_7
    instance-of v3, v0, Ljava/lang/String;

    .line 113
    .line 114
    if-eqz v3, :cond_7

    .line 115
    .line 116
    check-cast v0, Ljava/lang/String;

    .line 117
    .line 118
    goto :goto_8

    .line 119
    :cond_7
    move-object v0, p3

    .line 120
    :goto_8
    if-eqz v2, :cond_8

    .line 121
    .line 122
    invoke-virtual {v2, p4, p3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v2

    .line 126
    goto :goto_9

    .line 127
    :cond_8
    move-object v2, p3

    .line 128
    :goto_9
    instance-of v3, v2, Ljava/lang/String;

    .line 129
    .line 130
    if-eqz v3, :cond_9

    .line 131
    .line 132
    check-cast v2, Ljava/lang/String;

    .line 133
    .line 134
    goto :goto_a

    .line 135
    :cond_9
    move-object v2, p3

    .line 136
    :goto_a
    if-eqz p2, :cond_a

    .line 137
    .line 138
    invoke-virtual {p2, p4, p3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object p2

    .line 142
    goto :goto_b

    .line 143
    :cond_a
    move-object p2, p3

    .line 144
    :goto_b
    instance-of p4, p2, Ljava/util/List;

    .line 145
    .line 146
    if-eqz p4, :cond_b

    .line 147
    .line 148
    check-cast p2, Ljava/util/List;

    .line 149
    .line 150
    goto :goto_c

    .line 151
    :cond_b
    move-object p2, p3

    .line 152
    :goto_c
    if-eqz v0, :cond_16

    .line 153
    .line 154
    if-eqz p2, :cond_16

    .line 155
    .line 156
    new-instance p4, Ljava/util/ArrayList;

    .line 157
    .line 158
    invoke-direct {p4}, Ljava/util/ArrayList;-><init>()V

    .line 159
    .line 160
    .line 161
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 162
    .line 163
    .line 164
    move-result-object p2

    .line 165
    :cond_c
    :goto_d
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 166
    .line 167
    .line 168
    move-result v3

    .line 169
    if-eqz v3, :cond_14

    .line 170
    .line 171
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v3

    .line 175
    if-eqz v3, :cond_e

    .line 176
    .line 177
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 178
    .line 179
    .line 180
    move-result-object v4

    .line 181
    const-string v5, "getId"

    .line 182
    .line 183
    invoke-virtual {v4, v5, p3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 184
    .line 185
    .line 186
    move-result-object v5

    .line 187
    invoke-virtual {v5, v3, p3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v5

    .line 191
    instance-of v6, v5, Ljava/lang/String;

    .line 192
    .line 193
    if-eqz v6, :cond_d

    .line 194
    .line 195
    check-cast v5, Ljava/lang/String;

    .line 196
    .line 197
    goto :goto_e

    .line 198
    :cond_d
    move-object v5, p3

    .line 199
    :goto_e
    if-nez v5, :cond_f

    .line 200
    .line 201
    :cond_e
    move-object v4, p3

    .line 202
    goto :goto_13

    .line 203
    :cond_f
    const-string v6, "getType"

    .line 204
    .line 205
    invoke-virtual {v4, v6, p3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 206
    .line 207
    .line 208
    move-result-object v6

    .line 209
    invoke-virtual {v6, v3, p3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v6

    .line 213
    instance-of v7, v6, Ljava/lang/String;

    .line 214
    .line 215
    if-eqz v7, :cond_10

    .line 216
    .line 217
    check-cast v6, Ljava/lang/String;

    .line 218
    .line 219
    goto :goto_f

    .line 220
    :cond_10
    move-object v6, p3

    .line 221
    :goto_f
    const-string v7, "inapp"

    .line 222
    .line 223
    invoke-static {v6, v7}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 224
    .line 225
    .line 226
    move-result v7

    .line 227
    if-eqz v7, :cond_11

    .line 228
    .line 229
    sget-object v6, LM8/g1;->s:LM8/g1;

    .line 230
    .line 231
    goto :goto_10

    .line 232
    :cond_11
    const-string v7, "subs"

    .line 233
    .line 234
    invoke-static {v6, v7}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 235
    .line 236
    .line 237
    move-result v6

    .line 238
    if-eqz v6, :cond_e

    .line 239
    .line 240
    sget-object v6, LM8/g1;->t:LM8/g1;

    .line 241
    .line 242
    :goto_10
    const-string v7, "getOfferToken"

    .line 243
    .line 244
    invoke-virtual {v4, v7, p3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 245
    .line 246
    .line 247
    move-result-object v4

    .line 248
    invoke-virtual {v4, v3, p3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 249
    .line 250
    .line 251
    move-result-object v3

    .line 252
    instance-of v4, v3, Ljava/lang/String;

    .line 253
    .line 254
    if-eqz v4, :cond_12

    .line 255
    .line 256
    check-cast v3, Ljava/lang/String;

    .line 257
    .line 258
    goto :goto_11

    .line 259
    :cond_12
    move-object v3, p3

    .line 260
    :goto_11
    if-eqz v3, :cond_13

    .line 261
    .line 262
    invoke-static {v3}, Lvc/q;->i0(Ljava/lang/CharSequence;)Z

    .line 263
    .line 264
    .line 265
    move-result v4

    .line 266
    if-nez v4, :cond_13

    .line 267
    .line 268
    goto :goto_12

    .line 269
    :cond_13
    move-object v3, p3

    .line 270
    :goto_12
    new-instance v4, LM8/s;

    .line 271
    .line 272
    invoke-direct {v4, v5, v3, v6}, LM8/s;-><init>(Ljava/lang/String;Ljava/lang/String;LM8/g1;)V

    .line 273
    .line 274
    .line 275
    :goto_13
    if-eqz v4, :cond_c

    .line 276
    .line 277
    invoke-interface {p4, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 278
    .line 279
    .line 280
    goto :goto_d

    .line 281
    :cond_14
    new-instance p2, Ljava/util/ArrayList;

    .line 282
    .line 283
    const/16 v3, 0xa

    .line 284
    .line 285
    invoke-static {p4, v3}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 286
    .line 287
    .line 288
    move-result v3

    .line 289
    invoke-direct {p2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 290
    .line 291
    .line 292
    invoke-interface {p4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 293
    .line 294
    .line 295
    move-result-object v3

    .line 296
    :goto_14
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 297
    .line 298
    .line 299
    move-result v4

    .line 300
    if-eqz v4, :cond_15

    .line 301
    .line 302
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 303
    .line 304
    .line 305
    move-result-object v4

    .line 306
    check-cast v4, LM8/s;

    .line 307
    .line 308
    invoke-virtual {v4}, LM8/s;->a()Ljava/lang/String;

    .line 309
    .line 310
    .line 311
    move-result-object v4

    .line 312
    invoke-interface {p2, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 313
    .line 314
    .line 315
    goto :goto_14

    .line 316
    :cond_15
    sget-object v3, LM8/V;->a:LM8/V;

    .line 317
    .line 318
    const-string v4, "External transaction token received"

    .line 319
    .line 320
    invoke-virtual {v3, v4, v1}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 321
    .line 322
    .line 323
    new-instance v4, Ljava/lang/StringBuilder;

    .line 324
    .line 325
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 326
    .line 327
    .line 328
    const-string v5, "Products: "

    .line 329
    .line 330
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 331
    .line 332
    .line 333
    invoke-virtual {v4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 334
    .line 335
    .line 336
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object v4

    .line 340
    invoke-virtual {v3, v4, v1}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 341
    .line 342
    .line 343
    new-instance v3, LM8/O1;

    .line 344
    .line 345
    invoke-direct {v3, v0, p2, p4, v2}, LM8/O1;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V

    .line 346
    .line 347
    .line 348
    new-instance p4, LM8/h0;

    .line 349
    .line 350
    invoke-direct {p4, p0, v3, v0, p2}, LM8/h0;-><init>(LM8/i0;LM8/O1;Ljava/lang/String;Ljava/util/List;)V

    .line 351
    .line 352
    .line 353
    invoke-virtual {p1, p4}, LN8/c;->c(Lab/a;)Z

    .line 354
    .line 355
    .line 356
    goto :goto_16

    .line 357
    :cond_16
    sget-object p0, LM8/V;->a:LM8/V;

    .line 358
    .line 359
    const-string p1, "Failed to extract user choice details"

    .line 360
    .line 361
    invoke-virtual {p0, p1, v1}, LM8/V;->k(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 362
    .line 363
    .line 364
    goto :goto_16

    .line 365
    :goto_15
    sget-object p1, LM8/V;->a:LM8/V;

    .line 366
    .line 367
    const-string p2, "Error processing user choice details"

    .line 368
    .line 369
    invoke-virtual {p1, p2, p0, v1}, LM8/V;->d(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 370
    .line 371
    .line 372
    :goto_16
    sget-object p0, LM8/V;->a:LM8/V;

    .line 373
    .line 374
    const-string p1, "=========================================="

    .line 375
    .line 376
    invoke-virtual {p0, p1, v1}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 377
    .line 378
    .line 379
    :cond_17
    return-object p3
.end method

.method private final I1()V
    .locals 1

    .line 1
    iget-object v0, p0, LM8/i0;->l:LN8/v;

    .line 2
    .line 3
    invoke-virtual {v0}, LN8/v;->d()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LM8/i0;->t:Ljava/util/Set;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/Set;->clear()V

    .line 9
    .line 10
    .line 11
    sget-object v0, LM8/c;->q:LM8/c;

    .line 12
    .line 13
    iput-object v0, p0, LM8/i0;->j:LM8/c;

    .line 14
    .line 15
    return-void
.end method

.method public static final synthetic J(LM8/i0;LM8/i0$a;J)Lcom/android/billingclient/api/a;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, LM8/i0;->G0(LM8/i0$a;J)Lcom/android/billingclient/api/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final J0(LM8/i0;LM8/O1;Ljava/lang/String;Ljava/util/List;)LMa/D;
    .locals 3

    .line 1
    iget-object v0, p0, LM8/i0;->b:Ldev/hyo/openiap/listener/UserChoiceBillingListener;

    .line 2
    .line 3
    const-string v1, "OpenIapModule"

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    :try_start_0
    new-instance v2, Ldev/hyo/openiap/listener/UserChoiceDetails;

    .line 8
    .line 9
    invoke-direct {v2, p2, p3}, Ldev/hyo/openiap/listener/UserChoiceDetails;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0, v2}, Ldev/hyo/openiap/listener/UserChoiceBillingListener;->onUserSelectedAlternativeBilling(Ldev/hyo/openiap/listener/UserChoiceDetails;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catch_0
    move-exception p2

    .line 17
    sget-object p3, LM8/V;->a:LM8/V;

    .line 18
    .line 19
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    new-instance v0, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v2, "Legacy UserChoiceBilling listener error: "

    .line 29
    .line 30
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    invoke-virtual {p3, p2, v1}, LM8/V;->k(Ljava/lang/String;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    :cond_0
    :goto_0
    iget-object p0, p0, LM8/i0;->q:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 44
    .line 45
    invoke-virtual {p0}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    const-string p2, "iterator(...)"

    .line 50
    .line 51
    invoke-static {p0, p2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 55
    .line 56
    .line 57
    move-result p2

    .line 58
    if-eqz p2, :cond_1

    .line 59
    .line 60
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    check-cast p2, Ldev/hyo/openiap/listener/OpenIapUserChoiceBillingListener;

    .line 65
    .line 66
    :try_start_1
    invoke-interface {p2, p1}, Ldev/hyo/openiap/listener/OpenIapUserChoiceBillingListener;->onUserChoiceBilling(LM8/O1;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 67
    .line 68
    .line 69
    goto :goto_1

    .line 70
    :catch_1
    move-exception p2

    .line 71
    sget-object p3, LM8/V;->a:LM8/V;

    .line 72
    .line 73
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    new-instance v0, Ljava/lang/StringBuilder;

    .line 78
    .line 79
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 80
    .line 81
    .line 82
    const-string v2, "UserChoiceBilling listener error: "

    .line 83
    .line 84
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    invoke-virtual {p3, p2, v1}, LM8/V;->k(Ljava/lang/String;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_1
    sget-object p0, LMa/D;->a:LMa/D;

    .line 99
    .line 100
    return-object p0
.end method

.method public static final synthetic K(LM8/i0;Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;Z)LM8/i0$f;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, LM8/i0;->L0(Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;Z)LM8/i0$f;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic L(LM8/i0;Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LM8/i0;->P0(Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final L0(Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;Z)LM8/i0$f;
    .locals 3

    .line 1
    iget-object v0, p0, LM8/i0;->e:Ljava/lang/Object;

    .line 2
    .line 3
    new-instance v1, LM8/d0;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LM8/d0;-><init>(LM8/i0;)V

    .line 6
    .line 7
    .line 8
    new-instance v2, LM8/e0;

    .line 9
    .line 10
    invoke-direct {v2, p1, p2, p3}, LM8/e0;-><init>(Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;Z)V

    .line 11
    .line 12
    .line 13
    new-instance p1, LM8/i0$l;

    .line 14
    .line 15
    invoke-direct {p1, p0}, LM8/i0$l;-><init>(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    invoke-static {v0, v1, v2, p1}, LM8/O0;->b(Ljava/lang/Object;Lab/a;Lkotlin/jvm/functions/Function1;Lab/a;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, LM8/i0$f;

    .line 23
    .line 24
    return-object p1
.end method

.method private final L1(LN8/w;Ljava/util/List;)Ljava/util/List;
    .locals 5

    .line 1
    invoke-virtual {p1}, LN8/w;->a()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/16 v1, 0xa

    .line 6
    .line 7
    invoke-static {v0, v1}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    invoke-static {v2}, LNa/O;->e(I)I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    const/16 v3, 0x10

    .line 16
    .line 17
    invoke-static {v2, v3}, Lhb/g;->e(II)I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    new-instance v3, Ljava/util/LinkedHashMap;

    .line 22
    .line 23
    invoke-direct {v3, v2}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 24
    .line 25
    .line 26
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_0

    .line 35
    .line 36
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    move-object v4, v2

    .line 41
    check-cast v4, Lcom/android/billingclient/api/i;

    .line 42
    .line 43
    invoke-virtual {v4}, Lcom/android/billingclient/api/i;->e()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    invoke-interface {v3, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 52
    .line 53
    invoke-static {p2, v1}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 58
    .line 59
    .line 60
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    if-eqz v1, :cond_5

    .line 69
    .line 70
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    check-cast v1, Ljava/lang/String;

    .line 75
    .line 76
    invoke-interface {v3, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    check-cast v2, Lcom/android/billingclient/api/i;

    .line 81
    .line 82
    if-eqz v2, :cond_1

    .line 83
    .line 84
    sget-object v4, LP8/a;->a:LP8/a;

    .line 85
    .line 86
    invoke-virtual {v4, v2}, LP8/a;->f(Lcom/android/billingclient/api/i;)LM8/W0;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    if-nez v2, :cond_4

    .line 91
    .line 92
    :cond_1
    sget-object v2, LP8/a;->a:LP8/a;

    .line 93
    .line 94
    invoke-direct {p0, p1, v1}, LM8/i0;->O1(LN8/w;Ljava/lang/String;)LM8/i0$g;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    if-eqz v4, :cond_2

    .line 99
    .line 100
    invoke-virtual {v4}, LM8/i0$g;->b()LM8/c1;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    if-nez v4, :cond_3

    .line 105
    .line 106
    :cond_2
    sget-object v4, LM8/c1;->v:LM8/c1;

    .line 107
    .line 108
    :cond_3
    invoke-virtual {v2, v1, v4}, LP8/a;->k(Ljava/lang/String;LM8/c1;)LM8/W0;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    :cond_4
    invoke-interface {v0, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    goto :goto_1

    .line 116
    :cond_5
    return-object v0
.end method

.method public static final synthetic M(LM8/i0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LM8/i0;->Q0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method static synthetic M0(LM8/i0;Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;ZILjava/lang/Object;)LM8/i0$f;
    .locals 0

    .line 1
    and-int/lit8 p5, p4, 0x2

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    and-int/lit8 p4, p4, 0x4

    .line 7
    .line 8
    if-eqz p4, :cond_1

    .line 9
    .line 10
    const/4 p3, 0x0

    .line 11
    :cond_1
    invoke-direct {p0, p1, p2, p3}, LM8/i0;->L0(Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;Z)LM8/i0$f;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method private final M1(LN8/w;Ljava/util/List;)Ljava/util/List;
    .locals 5

    .line 1
    invoke-virtual {p1}, LN8/w;->a()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/16 v1, 0xa

    .line 6
    .line 7
    invoke-static {v0, v1}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    invoke-static {v2}, LNa/O;->e(I)I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    const/16 v3, 0x10

    .line 16
    .line 17
    invoke-static {v2, v3}, Lhb/g;->e(II)I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    new-instance v3, Ljava/util/LinkedHashMap;

    .line 22
    .line 23
    invoke-direct {v3, v2}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 24
    .line 25
    .line 26
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_0

    .line 35
    .line 36
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    move-object v4, v2

    .line 41
    check-cast v4, Lcom/android/billingclient/api/i;

    .line 42
    .line 43
    invoke-virtual {v4}, Lcom/android/billingclient/api/i;->e()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    invoke-interface {v3, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 52
    .line 53
    invoke-static {p2, v1}, LNa/u;->w(Ljava/lang/Iterable;I)I

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 58
    .line 59
    .line 60
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    if-eqz v1, :cond_5

    .line 69
    .line 70
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    check-cast v1, Ljava/lang/String;

    .line 75
    .line 76
    invoke-interface {v3, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    check-cast v2, Lcom/android/billingclient/api/i;

    .line 81
    .line 82
    if-eqz v2, :cond_1

    .line 83
    .line 84
    sget-object v4, LP8/a;->a:LP8/a;

    .line 85
    .line 86
    invoke-virtual {v4, v2}, LP8/a;->j(Lcom/android/billingclient/api/i;)LM8/e1;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    if-nez v2, :cond_4

    .line 91
    .line 92
    :cond_1
    sget-object v2, LP8/a;->a:LP8/a;

    .line 93
    .line 94
    invoke-direct {p0, p1, v1}, LM8/i0;->O1(LN8/w;Ljava/lang/String;)LM8/i0$g;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    if-eqz v4, :cond_2

    .line 99
    .line 100
    invoke-virtual {v4}, LM8/i0$g;->b()LM8/c1;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    if-nez v4, :cond_3

    .line 105
    .line 106
    :cond_2
    sget-object v4, LM8/c1;->v:LM8/c1;

    .line 107
    .line 108
    :cond_3
    invoke-virtual {v2, v1, v4}, LP8/a;->l(Ljava/lang/String;LM8/c1;)LM8/e1;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    :cond_4
    invoke-interface {v0, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    goto :goto_1

    .line 116
    :cond_5
    return-object v0
.end method

.method public static final synthetic N(LM8/i0;)LN8/a;
    .locals 0

    .line 1
    invoke-direct {p0}, LM8/i0;->S0()LN8/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final N0(LM8/i0;)LM8/i0$f;
    .locals 0

    .line 1
    iget-object p0, p0, LM8/i0;->u:LM8/i0$f;

    .line 2
    .line 3
    return-object p0
.end method

.method private final N1(Ljava/lang/String;LN8/w;LN8/w;)LM8/Z0;
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p2, :cond_0

    .line 3
    .line 4
    invoke-direct {p0, p2, p1}, LM8/i0;->O1(LN8/w;Ljava/lang/String;)LM8/i0$g;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-object v1, v0

    .line 10
    :goto_0
    if-eqz p3, :cond_1

    .line 11
    .line 12
    invoke-direct {p0, p3, p1}, LM8/i0;->O1(LN8/w;Ljava/lang/String;)LM8/i0$g;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    goto :goto_1

    .line 17
    :cond_1
    move-object v2, v0

    .line 18
    :goto_1
    filled-new-array {v1, v2}, [LM8/i0$g;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-static {v1}, LNa/u;->q([Ljava/lang/Object;)Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    :cond_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    if-eqz v3, :cond_3

    .line 35
    .line 36
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    move-object v4, v3

    .line 41
    check-cast v4, LM8/i0$g;

    .line 42
    .line 43
    invoke-virtual {v4}, LM8/i0$g;->b()LM8/c1;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    sget-object v5, LM8/c1;->u:LM8/c1;

    .line 48
    .line 49
    if-ne v4, v5, :cond_2

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_3
    move-object v3, v0

    .line 53
    :goto_2
    check-cast v3, LM8/i0$g;

    .line 54
    .line 55
    if-nez v3, :cond_4

    .line 56
    .line 57
    invoke-static {v1}, LNa/u;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    check-cast v2, LM8/i0$g;

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_4
    move-object v2, v3

    .line 65
    :goto_3
    if-eqz v3, :cond_5

    .line 66
    .line 67
    sget-object p2, LM8/c1;->u:LM8/c1;

    .line 68
    .line 69
    goto :goto_6

    .line 70
    :cond_5
    if-eqz p2, :cond_8

    .line 71
    .line 72
    if-eqz p3, :cond_8

    .line 73
    .line 74
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 75
    .line 76
    .line 77
    move-result p2

    .line 78
    const/4 p3, 0x2

    .line 79
    if-ne p2, p3, :cond_8

    .line 80
    .line 81
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 82
    .line 83
    .line 84
    move-result p2

    .line 85
    if-eqz p2, :cond_6

    .line 86
    .line 87
    goto :goto_5

    .line 88
    :cond_6
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    :goto_4
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 93
    .line 94
    .line 95
    move-result p3

    .line 96
    if-eqz p3, :cond_7

    .line 97
    .line 98
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object p3

    .line 102
    check-cast p3, LM8/i0$g;

    .line 103
    .line 104
    invoke-virtual {p3}, LM8/i0$g;->b()LM8/c1;

    .line 105
    .line 106
    .line 107
    move-result-object p3

    .line 108
    sget-object v1, LM8/c1;->t:LM8/c1;

    .line 109
    .line 110
    if-ne p3, v1, :cond_8

    .line 111
    .line 112
    goto :goto_4

    .line 113
    :cond_7
    :goto_5
    sget-object p2, LM8/c1;->t:LM8/c1;

    .line 114
    .line 115
    goto :goto_6

    .line 116
    :cond_8
    sget-object p2, LM8/c1;->v:LM8/c1;

    .line 117
    .line 118
    :goto_6
    if-eqz v2, :cond_9

    .line 119
    .line 120
    invoke-virtual {v2}, LM8/i0$g;->a()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    :cond_9
    const-string p3, "subs"

    .line 125
    .line 126
    invoke-static {v0, p3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result p3

    .line 130
    if-eqz p3, :cond_a

    .line 131
    .line 132
    new-instance p3, LM8/Z0$b;

    .line 133
    .line 134
    sget-object v0, LP8/a;->a:LP8/a;

    .line 135
    .line 136
    invoke-virtual {v0, p1, p2}, LP8/a;->l(Ljava/lang/String;LM8/c1;)LM8/e1;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    invoke-direct {p3, p1}, LM8/Z0$b;-><init>(LM8/d1;)V

    .line 141
    .line 142
    .line 143
    return-object p3

    .line 144
    :cond_a
    new-instance p3, LM8/Z0$a;

    .line 145
    .line 146
    sget-object v0, LP8/a;->a:LP8/a;

    .line 147
    .line 148
    invoke-virtual {v0, p1, p2}, LP8/a;->k(Ljava/lang/String;LM8/c1;)LM8/W0;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    invoke-direct {p3, p1}, LM8/Z0$a;-><init>(LM8/V0;)V

    .line 153
    .line 154
    .line 155
    return-object p3
.end method

.method public static final synthetic O(LM8/i0;LM8/i;LM8/q;)Ljava/lang/Integer;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LM8/i0;->T0(LM8/i;LM8/q;)Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final O0(Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;ZLM8/i0$f;)Z
    .locals 1

    .line 1
    const-string v0, "pending"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p3}, LM8/i0$f;->d()Lcom/android/billingclient/api/a;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-ne v0, p0, :cond_2

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p3}, LM8/i0$f;->c()Lkotlin/jvm/functions/Function1;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    if-ne p0, p1, :cond_2

    .line 19
    .line 20
    :cond_0
    if-eqz p2, :cond_1

    .line 21
    .line 22
    invoke-virtual {p3}, LM8/i0$f;->f()Ljava/lang/Double;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    if-eqz p0, :cond_2

    .line 27
    .line 28
    :cond_1
    const/4 p0, 0x1

    .line 29
    return p0

    .line 30
    :cond_2
    const/4 p0, 0x0

    .line 31
    return p0
.end method

.method private final O1(LN8/w;Ljava/lang/String;)LM8/i0$g;
    .locals 3

    .line 1
    invoke-virtual {p1}, LN8/w;->b()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    move-object v2, v0

    .line 21
    check-cast v2, Lcom/android/billingclient/api/l;

    .line 22
    .line 23
    invoke-virtual {v2}, Lcom/android/billingclient/api/l;->a()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-static {v2, p2}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    move-object v0, v1

    .line 35
    :goto_0
    check-cast v0, Lcom/android/billingclient/api/l;

    .line 36
    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    new-instance p1, LM8/i0$g;

    .line 40
    .line 41
    invoke-virtual {v0}, Lcom/android/billingclient/api/l;->b()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    const-string v1, "getProductType(...)"

    .line 46
    .line 47
    invoke-static {p2, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    sget-object v1, LP8/a;->a:LP8/a;

    .line 51
    .line 52
    invoke-virtual {v0}, Lcom/android/billingclient/api/l;->c()I

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    invoke-virtual {v1, v0}, LP8/a;->d(I)LM8/c1;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-direct {p1, p2, v0}, LM8/i0$g;-><init>(Ljava/lang/String;LM8/c1;)V

    .line 61
    .line 62
    .line 63
    return-object p1

    .line 64
    :cond_2
    return-object v1
.end method

.method public static final synthetic P(LM8/i0;LM8/T;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LM8/i0;->U0(LM8/T;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final P0(Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;)V
    .locals 3

    .line 1
    iget-object v0, p0, LM8/i0;->e:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, LM8/i0;->u:LM8/i0$f;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {v1}, LM8/i0$f;->d()Lcom/android/billingclient/api/a;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    goto :goto_0

    .line 13
    :catchall_0
    move-exception p1

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    const/4 v2, 0x0

    .line 16
    :goto_0
    if-ne v2, p1, :cond_1

    .line 17
    .line 18
    invoke-virtual {v1}, LM8/i0$f;->c()Lkotlin/jvm/functions/Function1;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    if-ne p1, p2, :cond_1

    .line 23
    .line 24
    invoke-virtual {v1}, LM8/i0$f;->f()Ljava/lang/Double;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    if-nez p1, :cond_1

    .line 29
    .line 30
    invoke-direct {p0}, LM8/i0;->Q0()V

    .line 31
    .line 32
    .line 33
    :cond_1
    sget-object p1, LMa/D;->a:LMa/D;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    .line 35
    monitor-exit v0

    .line 36
    return-void

    .line 37
    :goto_1
    monitor-exit v0

    .line 38
    throw p1
.end method

.method public static final synthetic Q(LM8/i0;Lcom/android/billingclient/api/a;LM8/T;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LM8/i0;->a1(Lcom/android/billingclient/api/a;LM8/T;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final Q0()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LM8/i0;->u:LM8/i0$f;

    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic R(LM8/i0;LM8/i0$c;Lcom/android/billingclient/api/a;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, LM8/i0;->b1(LM8/i0$c;Lcom/android/billingclient/api/a;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic S(LM8/i0;Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;LM8/T;Z)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, LM8/i0;->d1(Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;LM8/T;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final S0()LN8/a;
    .locals 4

    .line 1
    new-instance v0, LN8/a;

    .line 2
    .line 3
    iget-object v1, p0, LM8/i0;->d:Lcom/android/billingclient/api/a;

    .line 4
    .line 5
    iget-wide v2, p0, LM8/i0;->f:J

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, v3}, LN8/a;-><init>(Ljava/lang/Object;J)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public static final synthetic T(LM8/i0;)LM8/c;
    .locals 0

    .line 1
    iget-object p0, p0, LM8/i0;->j:LM8/c;

    .line 2
    .line 3
    return-object p0
.end method

.method private final T0(LM8/i;LM8/q;)Ljava/lang/Integer;
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    const/4 v2, -0x1

    .line 7
    if-nez p2, :cond_0

    .line 8
    .line 9
    move p2, v2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    sget-object v3, LM8/i0$h;->c:[I

    .line 12
    .line 13
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    aget p2, v3, p2

    .line 18
    .line 19
    :goto_0
    if-eq p2, v2, :cond_4

    .line 20
    .line 21
    if-eq p2, v0, :cond_3

    .line 22
    .line 23
    const/4 v0, 0x2

    .line 24
    if-eq p2, v0, :cond_2

    .line 25
    .line 26
    const/4 v0, 0x3

    .line 27
    if-ne p2, v0, :cond_1

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    new-instance p1, LMa/n;

    .line 31
    .line 32
    invoke-direct {p1}, LMa/n;-><init>()V

    .line 33
    .line 34
    .line 35
    throw p1

    .line 36
    :cond_2
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    return-object p1

    .line 41
    :cond_3
    return-object v1

    .line 42
    :cond_4
    :goto_1
    sget-object p2, LM8/i;->x:LM8/i;

    .line 43
    .line 44
    if-ne p1, p2, :cond_5

    .line 45
    .line 46
    return-object v1

    .line 47
    :cond_5
    const/4 p1, 0x0

    .line 48
    return-object p1
.end method

.method public static final synthetic U(LM8/i0;)LN8/h;
    .locals 0

    .line 1
    iget-object p0, p0, LM8/i0;->g:LN8/h;

    .line 2
    .line 3
    return-object p0
.end method

.method private final U0(LM8/T;)V
    .locals 3

    .line 1
    iget-object v0, p0, LM8/i0;->p:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Ldev/hyo/openiap/listener/OpenIapPurchaseErrorListener;

    .line 18
    .line 19
    :try_start_0
    sget-object v2, LMa/q;->r:LMa/q$a;

    .line 20
    .line 21
    invoke-interface {v1, p1}, Ldev/hyo/openiap/listener/OpenIapPurchaseErrorListener;->onPurchaseError(LM8/T;)V

    .line 22
    .line 23
    .line 24
    sget-object v1, LMa/D;->a:LMa/D;

    .line 25
    .line 26
    invoke-static {v1}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :catchall_0
    move-exception v1

    .line 31
    sget-object v2, LMa/q;->r:LMa/q$a;

    .line 32
    .line 33
    invoke-static {v1}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-static {v1}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    return-void
.end method

.method public static final synthetic V(LM8/i0;)Lcom/android/billingclient/api/a;
    .locals 0

    .line 1
    iget-object p0, p0, LM8/i0;->d:Lcom/android/billingclient/api/a;

    .line 2
    .line 3
    return-object p0
.end method

.method private final V0(Lcom/android/billingclient/api/a$a;)V
    .locals 4

    .line 1
    const-string v0, "OpenIapModule"

    .line 2
    .line 3
    :try_start_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-string v2, "enableAutoServiceReconnection"

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-virtual {v1, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v1, p1, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    sget-object p1, LM8/V;->a:LM8/V;

    .line 18
    .line 19
    const-string v1, "\u2713 Auto service reconnection enabled"

    .line 20
    .line 21
    invoke-virtual {p1, v1, v0}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    sget-object v1, LM8/V;->a:LM8/V;

    .line 27
    .line 28
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    new-instance v2, Ljava/lang/StringBuilder;

    .line 33
    .line 34
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 35
    .line 36
    .line 37
    const-string v3, "Failed to enable auto service reconnection: "

    .line 38
    .line 39
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {v1, p1, v0}, LM8/V;->k(Ljava/lang/String;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :catch_0
    sget-object p1, LM8/V;->a:LM8/V;

    .line 54
    .line 55
    const-string v1, "Auto service reconnection unavailable. Requires Billing Library 8.0+."

    .line 56
    .line 57
    invoke-virtual {p1, v1, v0}, LM8/V;->k(Ljava/lang/String;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    :goto_0
    return-void
.end method

.method public static final synthetic W(LM8/i0;)LM8/i0$c;
    .locals 0

    .line 1
    iget-object p0, p0, LM8/i0;->h:LM8/i0$c;

    .line 2
    .line 3
    return-object p0
.end method

.method private final W0(Lcom/android/billingclient/api/a$a;LM8/i;ILN8/c;)V
    .locals 8

    .line 1
    sget-object v0, LM8/V;->a:LM8/V;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "=== BILLING PROGRAM INITIALIZATION WITH DEVELOPER LISTENER: "

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string p2, " ==="

    .line 17
    .line 18
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    const-string v1, "OpenIapModule"

    .line 26
    .line 27
    invoke-virtual {v0, p2, v1}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    const-class p2, Lx3/s;

    .line 31
    .line 32
    invoke-virtual {p2}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    filled-new-array {p2}, [Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    new-instance v4, LM8/g0;

    .line 41
    .line 42
    invoke-direct {v4, p4, p0}, LM8/g0;-><init>(LN8/c;LM8/i0;)V

    .line 43
    .line 44
    .line 45
    invoke-static {v2, v3, v4}, Ljava/lang/reflect/Proxy;->newProxyInstance(Ljava/lang/ClassLoader;[Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p4

    .line 49
    const-class v2, Lcom/android/billingclient/api/g;

    .line 50
    .line 51
    const-string v3, "newBuilder"

    .line 52
    .line 53
    const/4 v4, 0x0

    .line 54
    invoke-virtual {v2, v3, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    invoke-virtual {v3, v4, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    sget-object v5, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 63
    .line 64
    filled-new-array {v5}, [Ljava/lang/Class;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    const-class v6, Lcom/android/billingclient/api/g$a;

    .line 69
    .line 70
    const-string v7, "setBillingProgram"

    .line 71
    .line 72
    invoke-virtual {v6, v7, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 73
    .line 74
    .line 75
    move-result-object v5

    .line 76
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 77
    .line 78
    .line 79
    move-result-object p3

    .line 80
    filled-new-array {p3}, [Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p3

    .line 84
    invoke-virtual {v5, v3, p3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    const-string p3, "setDeveloperProvidedBillingListener"

    .line 88
    .line 89
    filled-new-array {p2}, [Ljava/lang/Class;

    .line 90
    .line 91
    .line 92
    move-result-object p2

    .line 93
    invoke-virtual {v6, p3, p2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    filled-new-array {p4}, [Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object p3

    .line 101
    invoke-virtual {p2, v3, p3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    const-string p2, "build"

    .line 105
    .line 106
    invoke-virtual {v6, p2, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 107
    .line 108
    .line 109
    move-result-object p2

    .line 110
    invoke-virtual {p2, v3, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object p2

    .line 114
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 115
    .line 116
    .line 117
    move-result-object p3

    .line 118
    const-string p4, "enableBillingProgram"

    .line 119
    .line 120
    filled-new-array {v2}, [Ljava/lang/Class;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    invoke-virtual {p3, p4, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 125
    .line 126
    .line 127
    move-result-object p3

    .line 128
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object p2

    .line 132
    invoke-virtual {p3, p1, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    const-string p1, "\u2713 DeveloperProvidedBillingListener registered"

    .line 136
    .line 137
    invoke-virtual {v0, p1, v1}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    const-string p1, "=== END BILLING PROGRAM INITIALIZATION WITH DEVELOPER LISTENER ==="

    .line 141
    .line 142
    invoke-virtual {v0, p1, v1}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    return-void
.end method

.method public static final synthetic X(LM8/i0;)J
    .locals 2

    .line 1
    iget-wide v0, p0, LM8/i0;->f:J

    .line 2
    .line 3
    return-wide v0
.end method

.method private static final X0(LN8/c;LM8/i0;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    invoke-virtual {p3}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    const-string p3, "onUserSelectedDeveloperBilling"

    .line 6
    .line 7
    invoke-static {p2, p3}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    const/4 p3, 0x0

    .line 12
    if-eqz p2, :cond_17

    .line 13
    .line 14
    sget-object p2, LM8/V;->a:LM8/V;

    .line 15
    .line 16
    const-string v0, "=== USER SELECTED DEVELOPER PROVIDED BILLING ==="

    .line 17
    .line 18
    const-string v1, "OpenIapModule"

    .line 19
    .line 20
    invoke-virtual {p2, v0, v1}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    if-eqz p4, :cond_0

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    aget-object p4, p4, v0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move-object p4, p3

    .line 30
    :goto_0
    const-string v0, "DeveloperProvidedBillingDetails received (sensitive fields redacted)"

    .line 31
    .line 32
    invoke-virtual {p2, v0, v1}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    if-eqz p4, :cond_1

    .line 36
    .line 37
    :try_start_0
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    goto :goto_1

    .line 42
    :catch_0
    move-exception v0

    .line 43
    move-object p0, v0

    .line 44
    goto/16 :goto_14

    .line 45
    .line 46
    :cond_1
    move-object p2, p3

    .line 47
    :goto_1
    if-eqz p2, :cond_2

    .line 48
    .line 49
    const-string v0, "getExternalTransactionToken"

    .line 50
    .line 51
    invoke-virtual {p2, v0, p3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    if-eqz v0, :cond_2

    .line 56
    .line 57
    invoke-virtual {v0, p4, p3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    goto :goto_2

    .line 62
    :cond_2
    move-object v0, p3

    .line 63
    :goto_2
    instance-of v2, v0, Ljava/lang/String;

    .line 64
    .line 65
    if-eqz v2, :cond_3

    .line 66
    .line 67
    check-cast v0, Ljava/lang/String;

    .line 68
    .line 69
    goto :goto_3

    .line 70
    :cond_3
    move-object v0, p3

    .line 71
    :goto_3
    if-eqz v0, :cond_4

    .line 72
    .line 73
    invoke-static {v0}, Lvc/q;->i0(Ljava/lang/CharSequence;)Z

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    if-nez v2, :cond_4

    .line 78
    .line 79
    move-object v5, v0

    .line 80
    goto :goto_4

    .line 81
    :cond_4
    move-object v5, p3

    .line 82
    :goto_4
    if-eqz p2, :cond_5

    .line 83
    .line 84
    const-string v0, "getLinkUri"

    .line 85
    .line 86
    invoke-virtual {p2, v0, p3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    if-eqz v0, :cond_5

    .line 91
    .line 92
    invoke-virtual {v0, p4, p3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    goto :goto_5

    .line 97
    :cond_5
    move-object v0, p3

    .line 98
    :goto_5
    instance-of v2, v0, Ljava/lang/String;

    .line 99
    .line 100
    if-eqz v2, :cond_6

    .line 101
    .line 102
    check-cast v0, Ljava/lang/String;

    .line 103
    .line 104
    goto :goto_6

    .line 105
    :cond_6
    move-object v0, p3

    .line 106
    :goto_6
    if-eqz v0, :cond_7

    .line 107
    .line 108
    invoke-static {v0}, Lvc/q;->i0(Ljava/lang/CharSequence;)Z

    .line 109
    .line 110
    .line 111
    move-result v2

    .line 112
    if-nez v2, :cond_7

    .line 113
    .line 114
    move-object v6, v0

    .line 115
    goto :goto_7

    .line 116
    :cond_7
    move-object v6, p3

    .line 117
    :goto_7
    if-eqz p2, :cond_8

    .line 118
    .line 119
    const-string v0, "getOriginalExternalTransactionId"

    .line 120
    .line 121
    invoke-virtual {p2, v0, p3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    if-eqz v0, :cond_8

    .line 126
    .line 127
    invoke-virtual {v0, p4, p3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    goto :goto_8

    .line 132
    :cond_8
    move-object v0, p3

    .line 133
    :goto_8
    instance-of v2, v0, Ljava/lang/String;

    .line 134
    .line 135
    if-eqz v2, :cond_9

    .line 136
    .line 137
    check-cast v0, Ljava/lang/String;

    .line 138
    .line 139
    goto :goto_9

    .line 140
    :cond_9
    move-object v0, p3

    .line 141
    :goto_9
    if-eqz v0, :cond_a

    .line 142
    .line 143
    invoke-static {v0}, Lvc/q;->i0(Ljava/lang/CharSequence;)Z

    .line 144
    .line 145
    .line 146
    move-result v2

    .line 147
    if-nez v2, :cond_a

    .line 148
    .line 149
    move-object v7, v0

    .line 150
    goto :goto_a

    .line 151
    :cond_a
    move-object v7, p3

    .line 152
    :goto_a
    if-eqz p2, :cond_b

    .line 153
    .line 154
    const-string v0, "getProducts"

    .line 155
    .line 156
    invoke-virtual {p2, v0, p3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 157
    .line 158
    .line 159
    move-result-object p2

    .line 160
    if-eqz p2, :cond_b

    .line 161
    .line 162
    invoke-virtual {p2, p4, p3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object p2

    .line 166
    goto :goto_b

    .line 167
    :cond_b
    move-object p2, p3

    .line 168
    :goto_b
    instance-of p4, p2, Ljava/util/List;

    .line 169
    .line 170
    if-eqz p4, :cond_c

    .line 171
    .line 172
    check-cast p2, Ljava/util/List;

    .line 173
    .line 174
    goto :goto_c

    .line 175
    :cond_c
    move-object p2, p3

    .line 176
    :goto_c
    if-nez p2, :cond_d

    .line 177
    .line 178
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 179
    .line 180
    .line 181
    move-result-object p2

    .line 182
    :cond_d
    new-instance v8, Ljava/util/ArrayList;

    .line 183
    .line 184
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 185
    .line 186
    .line 187
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 188
    .line 189
    .line 190
    move-result-object p2

    .line 191
    :cond_e
    :goto_d
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 192
    .line 193
    .line 194
    move-result p4

    .line 195
    if-eqz p4, :cond_16

    .line 196
    .line 197
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object p4

    .line 201
    if-eqz p4, :cond_10

    .line 202
    .line 203
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    const-string v2, "getId"

    .line 208
    .line 209
    invoke-virtual {v0, v2, p3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 210
    .line 211
    .line 212
    move-result-object v2

    .line 213
    invoke-virtual {v2, p4, p3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v2

    .line 217
    instance-of v3, v2, Ljava/lang/String;

    .line 218
    .line 219
    if-eqz v3, :cond_f

    .line 220
    .line 221
    check-cast v2, Ljava/lang/String;

    .line 222
    .line 223
    goto :goto_e

    .line 224
    :cond_f
    move-object v2, p3

    .line 225
    :goto_e
    if-nez v2, :cond_11

    .line 226
    .line 227
    :cond_10
    move-object v0, p3

    .line 228
    goto :goto_13

    .line 229
    :cond_11
    const-string v3, "getType"

    .line 230
    .line 231
    invoke-virtual {v0, v3, p3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 232
    .line 233
    .line 234
    move-result-object v3

    .line 235
    invoke-virtual {v3, p4, p3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    move-result-object v3

    .line 239
    instance-of v4, v3, Ljava/lang/String;

    .line 240
    .line 241
    if-eqz v4, :cond_12

    .line 242
    .line 243
    check-cast v3, Ljava/lang/String;

    .line 244
    .line 245
    goto :goto_f

    .line 246
    :cond_12
    move-object v3, p3

    .line 247
    :goto_f
    const-string v4, "inapp"

    .line 248
    .line 249
    invoke-static {v3, v4}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 250
    .line 251
    .line 252
    move-result v4

    .line 253
    if-eqz v4, :cond_13

    .line 254
    .line 255
    sget-object v3, LM8/g1;->s:LM8/g1;

    .line 256
    .line 257
    goto :goto_10

    .line 258
    :cond_13
    const-string v4, "subs"

    .line 259
    .line 260
    invoke-static {v3, v4}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 261
    .line 262
    .line 263
    move-result v3

    .line 264
    if-eqz v3, :cond_10

    .line 265
    .line 266
    sget-object v3, LM8/g1;->t:LM8/g1;

    .line 267
    .line 268
    :goto_10
    const-string v4, "getOfferToken"

    .line 269
    .line 270
    invoke-virtual {v0, v4, p3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 271
    .line 272
    .line 273
    move-result-object v0

    .line 274
    invoke-virtual {v0, p4, p3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 275
    .line 276
    .line 277
    move-result-object p4

    .line 278
    instance-of v0, p4, Ljava/lang/String;

    .line 279
    .line 280
    if-eqz v0, :cond_14

    .line 281
    .line 282
    check-cast p4, Ljava/lang/String;

    .line 283
    .line 284
    goto :goto_11

    .line 285
    :cond_14
    move-object p4, p3

    .line 286
    :goto_11
    if-eqz p4, :cond_15

    .line 287
    .line 288
    invoke-static {p4}, Lvc/q;->i0(Ljava/lang/CharSequence;)Z

    .line 289
    .line 290
    .line 291
    move-result v0

    .line 292
    if-nez v0, :cond_15

    .line 293
    .line 294
    goto :goto_12

    .line 295
    :cond_15
    move-object p4, p3

    .line 296
    :goto_12
    new-instance v0, LM8/s;

    .line 297
    .line 298
    invoke-direct {v0, v2, p4, v3}, LM8/s;-><init>(Ljava/lang/String;Ljava/lang/String;LM8/g1;)V

    .line 299
    .line 300
    .line 301
    :goto_13
    if-eqz v0, :cond_e

    .line 302
    .line 303
    invoke-interface {v8, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 304
    .line 305
    .line 306
    goto :goto_d

    .line 307
    :cond_16
    new-instance v4, LM8/r;

    .line 308
    .line 309
    invoke-direct {v4, v5, v6, v7, v8}, LM8/r;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V

    .line 310
    .line 311
    .line 312
    new-instance v2, LM8/Y;

    .line 313
    .line 314
    move-object v3, p1

    .line 315
    invoke-direct/range {v2 .. v8}, LM8/Y;-><init>(LM8/i0;LM8/r;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V

    .line 316
    .line 317
    .line 318
    invoke-virtual {p0, v2}, LN8/c;->c(Lab/a;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 319
    .line 320
    .line 321
    goto :goto_15

    .line 322
    :goto_14
    sget-object p1, LM8/V;->a:LM8/V;

    .line 323
    .line 324
    const-string p2, "Error processing developer billing details"

    .line 325
    .line 326
    invoke-virtual {p1, p2, p0, v1}, LM8/V;->d(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 327
    .line 328
    .line 329
    :goto_15
    sget-object p0, LM8/V;->a:LM8/V;

    .line 330
    .line 331
    const-string p1, "=========================================="

    .line 332
    .line 333
    invoke-virtual {p0, p1, v1}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 334
    .line 335
    .line 336
    :cond_17
    return-object p3
.end method

.method public static final synthetic Y(LM8/i0;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LM8/i0;->e:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method private static final Y0(LM8/i0;LM8/r;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)LMa/D;
    .locals 3

    .line 1
    iget-object v0, p0, LM8/i0;->c:Ldev/hyo/openiap/listener/DeveloperProvidedBillingListener;

    .line 2
    .line 3
    const-string v1, "OpenIapModule"

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    :try_start_0
    new-instance v2, Ldev/hyo/openiap/listener/DeveloperProvidedBillingDetails;

    .line 8
    .line 9
    invoke-direct {v2, p2, p3, p4, p5}, Ldev/hyo/openiap/listener/DeveloperProvidedBillingDetails;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0, v2}, Ldev/hyo/openiap/listener/DeveloperProvidedBillingListener;->onUserSelectedDeveloperBilling(Ldev/hyo/openiap/listener/DeveloperProvidedBillingDetails;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catch_0
    move-exception p2

    .line 17
    sget-object p3, LM8/V;->a:LM8/V;

    .line 18
    .line 19
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    new-instance p4, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string p5, "Legacy DeveloperProvidedBilling listener error: "

    .line 29
    .line 30
    invoke-virtual {p4, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    invoke-virtual {p3, p2, v1}, LM8/V;->k(Ljava/lang/String;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    :cond_0
    :goto_0
    iget-object p0, p0, LM8/i0;->r:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 44
    .line 45
    invoke-virtual {p0}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    const-string p2, "iterator(...)"

    .line 50
    .line 51
    invoke-static {p0, p2}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 55
    .line 56
    .line 57
    move-result p2

    .line 58
    if-eqz p2, :cond_1

    .line 59
    .line 60
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    check-cast p2, Ldev/hyo/openiap/listener/OpenIapDeveloperProvidedBillingListener;

    .line 65
    .line 66
    :try_start_1
    invoke-interface {p2, p1}, Ldev/hyo/openiap/listener/OpenIapDeveloperProvidedBillingListener;->onDeveloperProvidedBilling(LM8/r;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 67
    .line 68
    .line 69
    goto :goto_1

    .line 70
    :catch_1
    move-exception p2

    .line 71
    sget-object p3, LM8/V;->a:LM8/V;

    .line 72
    .line 73
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    new-instance p4, Ljava/lang/StringBuilder;

    .line 78
    .line 79
    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    .line 80
    .line 81
    .line 82
    const-string p5, "DeveloperProvidedBilling listener error: "

    .line 83
    .line 84
    invoke-virtual {p4, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    invoke-virtual {p3, p2, v1}, LM8/V;->k(Ljava/lang/String;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_1
    sget-object p0, LMa/D;->a:LMa/D;

    .line 99
    .line 100
    return-object p0
.end method

.method public static final synthetic Z(LM8/i0;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, LM8/i0;->a:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method private final Z0(Lcom/android/billingclient/api/a$a;LM8/i;I)V
    .locals 6

    .line 1
    const-class v0, Lcom/android/billingclient/api/g;

    .line 2
    .line 3
    const-string v1, "newBuilder"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1, v2, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    sget-object v3, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 15
    .line 16
    filled-new-array {v3}, [Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    const-class v4, Lcom/android/billingclient/api/g$a;

    .line 21
    .line 22
    const-string v5, "setBillingProgram"

    .line 23
    .line 24
    invoke-virtual {v4, v5, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 29
    .line 30
    .line 31
    move-result-object p3

    .line 32
    filled-new-array {p3}, [Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p3

    .line 36
    invoke-virtual {v3, v1, p3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    const-string p3, "build"

    .line 40
    .line 41
    invoke-virtual {v4, p3, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 42
    .line 43
    .line 44
    move-result-object p3

    .line 45
    invoke-virtual {p3, v1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p3

    .line 49
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    const-string v2, "enableBillingProgram"

    .line 54
    .line 55
    filled-new-array {v0}, [Ljava/lang/Class;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {v1, v2, v0}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    filled-new-array {p3}, [Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p3

    .line 67
    invoke-virtual {v0, p1, p3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    sget-object p1, LM8/V;->a:LM8/V;

    .line 71
    .line 72
    new-instance p3, Ljava/lang/StringBuilder;

    .line 73
    .line 74
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 75
    .line 76
    .line 77
    const-string v0, "Billing program enabled without developer listener: "

    .line 78
    .line 79
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p2

    .line 89
    const-string p3, "OpenIapModule"

    .line 90
    .line 91
    invoke-virtual {p1, p2, p3}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    return-void
.end method

.method public static final synthetic a0(LM8/i0;)Ljava/lang/ref/WeakReference;
    .locals 0

    .line 1
    iget-object p0, p0, LM8/i0;->k:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    return-object p0
.end method

.method private final a1(Lcom/android/billingclient/api/a;LM8/T;)V
    .locals 6

    .line 1
    const/4 v4, 0x6

    .line 2
    const/4 v5, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x0

    .line 5
    move-object v0, p0

    .line 6
    move-object v1, p1

    .line 7
    invoke-static/range {v0 .. v5}, LM8/i0;->M0(LM8/i0;Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;ZILjava/lang/Object;)LM8/i0$f;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    invoke-virtual {p1}, LM8/i0$f;->h()Ljava/util/Set;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Ljava/lang/Iterable;

    .line 19
    .line 20
    invoke-static {v1}, LNa/u;->J0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {p2, v1}, LM8/T;->i(Ljava/lang/String;)LM8/T;

    .line 27
    .line 28
    .line 29
    invoke-direct {p0, p2}, LM8/i0;->U0(LM8/T;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1}, LM8/i0$f;->c()Lkotlin/jvm/functions/Function1;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    sget-object v1, LMa/q;->r:LMa/q$a;

    .line 37
    .line 38
    invoke-static {p2}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    invoke-static {p2}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    invoke-static {p2}, LMa/q;->a(Ljava/lang/Object;)LMa/q;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    invoke-interface {p1, p2}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public static final synthetic b0(LM8/i0;)LM8/c;
    .locals 0

    .line 1
    iget-object p0, p0, LM8/i0;->i:LM8/c;

    .line 2
    .line 3
    return-object p0
.end method

.method private final b1(LM8/i0$c;Lcom/android/billingclient/api/a;Z)V
    .locals 10

    .line 1
    iget-object v1, p0, LM8/i0;->e:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v1

    .line 4
    :try_start_0
    iget-object v0, p0, LM8/i0;->d:Lcom/android/billingclient/api/a;

    .line 5
    .line 6
    iget-wide v2, p0, LM8/i0;->f:J

    .line 7
    .line 8
    invoke-virtual {p1}, LM8/i0$c;->c()J

    .line 9
    .line 10
    .line 11
    move-result-wide v4

    .line 12
    iget-object v6, p0, LM8/i0;->h:LM8/i0$c;

    .line 13
    .line 14
    const/4 v8, 0x0

    .line 15
    const/4 v9, 0x1

    .line 16
    if-ne v6, p1, :cond_0

    .line 17
    .line 18
    move v6, v9

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move v6, v8

    .line 21
    :goto_0
    if-eqz p2, :cond_2

    .line 22
    .line 23
    iget-object v7, p0, LM8/i0;->d:Lcom/android/billingclient/api/a;

    .line 24
    .line 25
    if-ne v7, p2, :cond_1

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_1
    move v7, v8

    .line 29
    goto :goto_2

    .line 30
    :catchall_0
    move-exception v0

    .line 31
    move-object p1, v0

    .line 32
    goto/16 :goto_5

    .line 33
    .line 34
    :cond_2
    :goto_1
    move v7, v9

    .line 35
    :goto_2
    invoke-static/range {v2 .. v7}, LN8/j;->d(JJZZ)Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    const/4 v3, 0x0

    .line 40
    if-eqz v2, :cond_4

    .line 41
    .line 42
    iput-object v3, p0, LM8/i0;->h:LM8/i0$c;

    .line 43
    .line 44
    if-nez p3, :cond_3

    .line 45
    .line 46
    invoke-direct {p0, v3}, LM8/i0;->H1(Lcom/android/billingclient/api/a;)Lcom/android/billingclient/api/a;

    .line 47
    .line 48
    .line 49
    :cond_3
    iget-object v4, p0, LM8/i0;->v:Ljava/util/Set;

    .line 50
    .line 51
    invoke-virtual {p1}, LM8/i0$c;->d()Ljava/util/Set;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    invoke-virtual {p1}, LM8/i0$c;->b()LM8/i0$a;

    .line 56
    .line 57
    .line 58
    move-result-object v6

    .line 59
    invoke-virtual {v6}, LM8/i0$a;->a()LM8/c;

    .line 60
    .line 61
    .line 62
    move-result-object v6

    .line 63
    invoke-static {p3, v4, v5, v6}, LM8/O0;->e(ZLjava/util/Set;Ljava/util/Set;LM8/c;)LM8/c;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    iput-object v4, p0, LM8/i0;->j:LM8/c;

    .line 68
    .line 69
    :cond_4
    if-eqz p2, :cond_6

    .line 70
    .line 71
    iget-wide v4, p0, LM8/i0;->f:J

    .line 72
    .line 73
    invoke-virtual {p1}, LM8/i0$c;->c()J

    .line 74
    .line 75
    .line 76
    move-result-wide v6

    .line 77
    cmp-long v4, v4, v6

    .line 78
    .line 79
    if-nez v4, :cond_5

    .line 80
    .line 81
    iget-object v4, p0, LM8/i0;->d:Lcom/android/billingclient/api/a;

    .line 82
    .line 83
    if-eq v4, p2, :cond_6

    .line 84
    .line 85
    :cond_5
    move v8, v9

    .line 86
    :cond_6
    invoke-static {v2, p3, v0, p2, v8}, LN8/j;->a(ZZLjava/lang/Object;Ljava/lang/Object;Z)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    check-cast p2, Lcom/android/billingclient/api/a;

    .line 91
    .line 92
    if-eqz v2, :cond_7

    .line 93
    .line 94
    if-nez p3, :cond_7

    .line 95
    .line 96
    goto :goto_3

    .line 97
    :cond_7
    if-nez p2, :cond_8

    .line 98
    .line 99
    move-object v0, v3

    .line 100
    goto :goto_3

    .line 101
    :cond_8
    move-object v0, p2

    .line 102
    :goto_3
    if-eqz v0, :cond_9

    .line 103
    .line 104
    iget-object v3, p0, LM8/i0;->g:LN8/h;

    .line 105
    .line 106
    new-instance v4, LM8/f0;

    .line 107
    .line 108
    invoke-direct {v4}, LM8/f0;-><init>()V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v3, v0, v4}, LN8/h;->i(Ljava/lang/Object;Lab/a;)Ljava/util/List;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    :cond_9
    if-nez v3, :cond_a

    .line 116
    .line 117
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    :cond_a
    new-instance v0, LMa/u;

    .line 122
    .line 123
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    invoke-direct {v0, v2, p2, v3}, LMa/u;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 128
    .line 129
    .line 130
    monitor-exit v1

    .line 131
    invoke-virtual {v0}, LMa/u;->a()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object p2

    .line 135
    check-cast p2, Ljava/lang/Boolean;

    .line 136
    .line 137
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 138
    .line 139
    .line 140
    move-result p2

    .line 141
    invoke-virtual {v0}, LMa/u;->b()Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    check-cast v1, Lcom/android/billingclient/api/a;

    .line 146
    .line 147
    invoke-virtual {v0}, LMa/u;->c()Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    check-cast v0, Ljava/util/List;

    .line 152
    .line 153
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 158
    .line 159
    .line 160
    move-result v2

    .line 161
    if-eqz v2, :cond_b

    .line 162
    .line 163
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    check-cast v2, Lab/a;

    .line 168
    .line 169
    invoke-interface {v2}, Lab/a;->invoke()Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    goto :goto_4

    .line 173
    :cond_b
    if-eqz v1, :cond_c

    .line 174
    .line 175
    new-instance v0, LM8/T$x;

    .line 176
    .line 177
    const-string v2, "Billing connection failed during purchase"

    .line 178
    .line 179
    invoke-direct {v0, v2}, LM8/T$x;-><init>(Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    invoke-direct {p0, v1, v0}, LM8/i0;->a1(Lcom/android/billingclient/api/a;LM8/T;)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v1}, Lcom/android/billingclient/api/a;->c()V

    .line 186
    .line 187
    .line 188
    :cond_c
    if-nez p2, :cond_d

    .line 189
    .line 190
    invoke-virtual {p1}, LM8/i0$c;->a()Lxc/w;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 195
    .line 196
    invoke-interface {p1, p2}, Lxc/w;->Y(Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    return-void

    .line 200
    :cond_d
    invoke-virtual {p1}, LM8/i0$c;->a()Lxc/w;

    .line 201
    .line 202
    .line 203
    move-result-object p1

    .line 204
    invoke-static {p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 205
    .line 206
    .line 207
    move-result-object p2

    .line 208
    invoke-interface {p1, p2}, Lxc/w;->Y(Ljava/lang/Object;)Z

    .line 209
    .line 210
    .line 211
    return-void

    .line 212
    :goto_5
    monitor-exit v1

    .line 213
    throw p1
.end method

.method public static final synthetic c0(LM8/i0;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, LM8/i0;->n:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method private static final c1()LM8/T;
    .locals 2

    .line 1
    new-instance v0, LM8/T$x;

    .line 2
    .line 3
    const-string v1, "Billing connection failed"

    .line 4
    .line 5
    invoke-direct {v0, v1}, LM8/T$x;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public static final synthetic d0(LM8/i0;)Ljava/util/Set;
    .locals 0

    .line 1
    iget-object p0, p0, LM8/i0;->v:Ljava/util/Set;

    .line 2
    .line 3
    return-object p0
.end method

.method private final d1(Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;LM8/T;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p5}, LM8/i0;->L0(Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;Z)LM8/i0$f;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    if-eqz p4, :cond_1

    .line 9
    .line 10
    invoke-virtual {p1}, LM8/i0$f;->h()Ljava/util/Set;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    check-cast p2, Ljava/lang/Iterable;

    .line 15
    .line 16
    invoke-static {p2}, LNa/u;->J0(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    check-cast p2, Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {p4, p2}, LM8/T;->i(Ljava/lang/String;)LM8/T;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    if-eqz p2, :cond_1

    .line 27
    .line 28
    invoke-direct {p0, p2}, LM8/i0;->U0(LM8/T;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    invoke-virtual {p1}, LM8/i0$f;->c()Lkotlin/jvm/functions/Function1;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-static {p3}, LMa/q;->a(Ljava/lang/Object;)LMa/q;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    invoke-interface {p1, p2}, Lkotlin/jvm/functions/Function1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public static final synthetic e0(LM8/i0;)LM8/i0$f;
    .locals 0

    .line 1
    iget-object p0, p0, LM8/i0;->u:LM8/i0$f;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic e1(LM8/i0;Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;LM8/T;ZILjava/lang/Object;)V
    .locals 6

    .line 1
    and-int/lit8 p7, p6, 0x8

    .line 2
    .line 3
    if-eqz p7, :cond_0

    .line 4
    .line 5
    const/4 p4, 0x0

    .line 6
    :cond_0
    move-object v4, p4

    .line 7
    and-int/lit8 p4, p6, 0x10

    .line 8
    .line 9
    if-eqz p4, :cond_1

    .line 10
    .line 11
    const/4 p5, 0x0

    .line 12
    :cond_1
    move-object v0, p0

    .line 13
    move-object v1, p1

    .line 14
    move-object v2, p2

    .line 15
    move-object v3, p3

    .line 16
    move v5, p5

    .line 17
    invoke-direct/range {v0 .. v5}, LM8/i0;->d1(Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;LM8/T;Z)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public static final synthetic f0(LM8/i0;)LN8/v;
    .locals 0

    .line 1
    iget-object p0, p0, LM8/i0;->l:LN8/v;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic g0(LM8/i0;)Ljava/util/concurrent/CopyOnWriteArraySet;
    .locals 0

    .line 1
    iget-object p0, p0, LM8/i0;->o:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic h0(LM8/i0;LM8/I;)I
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LM8/i0;->r1(LM8/I;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic i0(LM8/i0;Ljava/lang/Integer;)LM8/K;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LM8/i0;->s1(Ljava/lang/Integer;)LM8/K;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic j0(LM8/i0;Lcom/android/billingclient/api/a;Ljava/util/Set;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)LM8/T;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, LM8/i0;->t1(Lcom/android/billingclient/api/a;Ljava/util/Set;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)LM8/T;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic k0(LM8/i0;Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;DLjava/util/Map;Lab/a;)LMa/q;
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p6}, LM8/i0;->u1(Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;DLjava/util/Map;Lab/a;)LMa/q;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic l0(LM8/i0;Lcom/android/billingclient/api/a;)LN8/c;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LM8/i0;->w1(Lcom/android/billingclient/api/a;)LN8/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic m0(LM8/i0;Lcom/android/billingclient/api/a;J)LN8/c;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, LM8/i0;->x1(Lcom/android/billingclient/api/a;J)LN8/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic n0(LM8/i0;Ljava/util/List;LN8/c;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LM8/i0;->z1(Ljava/util/List;LN8/c;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic o0(LM8/i0;Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LM8/i0;->D1(Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic p0(LM8/i0;Lcom/android/billingclient/api/a;)Lcom/android/billingclient/api/a;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LM8/i0;->H1(Lcom/android/billingclient/api/a;)Lcom/android/billingclient/api/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic q(Ljava/util/List;LM8/i0;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LM8/i0;->A1(Ljava/util/List;LM8/i0;)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic q0(LM8/i0;LM8/i0$c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM8/i0;->h:LM8/i0$c;

    .line 2
    .line 3
    return-void
.end method

.method public static synthetic r(LM8/i0;LM8/O1;Ljava/lang/String;Ljava/util/List;)LMa/D;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, LM8/i0;->J0(LM8/i0;LM8/O1;Ljava/lang/String;Ljava/util/List;)LMa/D;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic r0(LM8/i0;J)V
    .locals 0

    .line 1
    iput-wide p1, p0, LM8/i0;->f:J

    .line 2
    .line 3
    return-void
.end method

.method private final r1(LM8/I;)I
    .locals 1

    .line 1
    sget-object v0, LM8/i0$h;->d:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p1, v0, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    return v0

    .line 16
    :cond_0
    new-instance p1, LMa/n;

    .line 17
    .line 18
    invoke-direct {p1}, LMa/n;-><init>()V

    .line 19
    .line 20
    .line 21
    throw p1

    .line 22
    :cond_1
    const/4 p1, 0x0

    .line 23
    return p1
.end method

.method public static synthetic s(Ljava/util/concurrent/atomic/AtomicReference;LM8/i0;LN8/c;Lcom/android/billingclient/api/e;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, LM8/i0;->H0(Ljava/util/concurrent/atomic/AtomicReference;LM8/i0;LN8/c;Lcom/android/billingclient/api/e;Ljava/util/List;)V

    return-void
.end method

.method public static final synthetic s0(LM8/i0;LN8/w;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LM8/i0;->L1(LN8/w;Ljava/util/List;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final s1(Ljava/lang/Integer;)LM8/K;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    const/4 v0, 0x1

    .line 9
    if-ne p1, v0, :cond_1

    .line 10
    .line 11
    sget-object p1, LM8/K;->t:LM8/K;

    .line 12
    .line 13
    return-object p1

    .line 14
    :cond_1
    :goto_0
    sget-object p1, LM8/K;->s:LM8/K;

    .line 15
    .line 16
    return-object p1
.end method

.method public static synthetic t(Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;ZLM8/i0$f;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, LM8/i0;->O0(Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;ZLM8/i0$f;)Z

    move-result p0

    return p0
.end method

.method public static final synthetic t0(LM8/i0;LN8/w;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LM8/i0;->M1(LN8/w;Ljava/util/List;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final t1(Lcom/android/billingclient/api/a;Ljava/util/Set;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)LM8/T;
    .locals 13

    .line 1
    iget-object v1, p0, LM8/i0;->e:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v1

    .line 4
    :try_start_0
    iget-object v0, p0, LM8/i0;->d:Lcom/android/billingclient/api/a;

    .line 5
    .line 6
    if-ne v0, p1, :cond_2

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/android/billingclient/api/a;->e()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v0, p0, LM8/i0;->u:LM8/i0$f;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    new-instance p1, LM8/T$d;

    .line 20
    .line 21
    const-string p2, "Another purchase is already in progress"

    .line 22
    .line 23
    invoke-direct {p1, p2}, LM8/T$d;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    goto :goto_1

    .line 27
    :catchall_0
    move-exception v0

    .line 28
    move-object p1, v0

    .line 29
    goto :goto_2

    .line 30
    :cond_1
    new-instance v2, LM8/i0$f;

    .line 31
    .line 32
    iget-wide v4, p0, LM8/i0;->f:J

    .line 33
    .line 34
    check-cast p2, Ljava/lang/Iterable;

    .line 35
    .line 36
    invoke-static {p2}, LNa/u;->Y0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 37
    .line 38
    .line 39
    move-result-object v7

    .line 40
    const/16 v11, 0x60

    .line 41
    .line 42
    const/4 v12, 0x0

    .line 43
    const/4 v9, 0x0

    .line 44
    const/4 v10, 0x0

    .line 45
    move-object v3, p1

    .line 46
    move-object/from16 v8, p3

    .line 47
    .line 48
    move-object/from16 v6, p4

    .line 49
    .line 50
    invoke-direct/range {v2 .. v12}, LM8/i0$f;-><init>(Lcom/android/billingclient/api/a;JLkotlin/jvm/functions/Function1;Ljava/util/Set;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Double;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 51
    .line 52
    .line 53
    iput-object v2, p0, LM8/i0;->u:LM8/i0$f;

    .line 54
    .line 55
    const/4 p1, 0x0

    .line 56
    goto :goto_1

    .line 57
    :cond_2
    :goto_0
    new-instance p1, LM8/T$x;

    .line 58
    .line 59
    const-string p2, "Billing connection ended before the purchase request could start"

    .line 60
    .line 61
    invoke-direct {p1, p2}, LM8/T$x;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 62
    .line 63
    .line 64
    :goto_1
    monitor-exit v1

    .line 65
    return-object p1

    .line 66
    :goto_2
    monitor-exit v1

    .line 67
    throw p1
.end method

.method public static synthetic u(LN8/c;LM8/i0;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, LM8/i0;->X0(LN8/c;LM8/i0;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic u0(LM8/i0;Ljava/lang/String;LN8/w;LN8/w;)LM8/Z0;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, LM8/i0;->N1(Ljava/lang/String;LN8/w;LN8/w;)LM8/Z0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final u1(Lcom/android/billingclient/api/a;Lkotlin/jvm/functions/Function1;DLjava/util/Map;Lab/a;)LMa/q;
    .locals 13

    .line 1
    iget-object v1, p0, LM8/i0;->e:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v1

    .line 4
    :try_start_0
    iget-object v2, p0, LM8/i0;->u:LM8/i0$f;

    .line 5
    .line 6
    iget-object v0, p0, LM8/i0;->d:Lcom/android/billingclient/api/a;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    if-ne v0, p1, :cond_2

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/android/billingclient/api/a;->e()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    invoke-virtual {v2}, LM8/i0$f;->d()Lcom/android/billingclient/api/a;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception v0

    .line 25
    move-object p1, v0

    .line 26
    goto :goto_3

    .line 27
    :cond_0
    move-object v0, v3

    .line 28
    :goto_0
    if-ne v0, p1, :cond_2

    .line 29
    .line 30
    invoke-virtual {v2}, LM8/i0$f;->c()Lkotlin/jvm/functions/Function1;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    if-eq p1, p2, :cond_1

    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_1
    invoke-static/range {p5 .. p5}, LNa/O;->t(Ljava/util/Map;)Ljava/util/Map;

    .line 38
    .line 39
    .line 40
    move-result-object v9

    .line 41
    invoke-static/range {p3 .. p4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 42
    .line 43
    .line 44
    move-result-object v10

    .line 45
    const/16 v11, 0x1f

    .line 46
    .line 47
    const/4 v12, 0x0

    .line 48
    const/4 v3, 0x0

    .line 49
    const-wide/16 v4, 0x0

    .line 50
    .line 51
    const/4 v6, 0x0

    .line 52
    const/4 v7, 0x0

    .line 53
    const/4 v8, 0x0

    .line 54
    invoke-static/range {v2 .. v12}, LM8/i0$f;->b(LM8/i0$f;Lcom/android/billingclient/api/a;JLkotlin/jvm/functions/Function1;Ljava/util/Set;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Double;ILjava/lang/Object;)LM8/i0$f;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    iput-object p1, p0, LM8/i0;->u:LM8/i0$f;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 59
    .line 60
    :try_start_1
    sget-object p1, LMa/q;->r:LMa/q$a;

    .line 61
    .line 62
    invoke-interface/range {p6 .. p6}, Lab/a;->invoke()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-static {p1}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 70
    goto :goto_1

    .line 71
    :catchall_1
    move-exception v0

    .line 72
    move-object p1, v0

    .line 73
    :try_start_2
    sget-object p2, LMa/q;->r:LMa/q$a;

    .line 74
    .line 75
    invoke-static {p1}, LMa/r;->a(Ljava/lang/Throwable;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-static {p1}, LMa/q;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    :goto_1
    invoke-static {p1}, LMa/q;->a(Ljava/lang/Object;)LMa/q;

    .line 84
    .line 85
    .line 86
    move-result-object v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 87
    :cond_2
    :goto_2
    monitor-exit v1

    .line 88
    return-object v3

    .line 89
    :goto_3
    monitor-exit v1

    .line 90
    throw p1
.end method

.method public static synthetic v(LM8/i0;LN8/c;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, LM8/i0;->I0(LM8/i0;LN8/c;Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private static final v0(LM8/i0;)LN8/a;
    .locals 0

    .line 1
    invoke-direct {p0}, LM8/i0;->S0()LN8/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final v1(Lab/a;J)LN8/c;
    .locals 6

    .line 1
    new-instance v0, LN8/c;

    .line 2
    .line 3
    iget-object v1, p0, LM8/i0;->e:Ljava/lang/Object;

    .line 4
    .line 5
    new-instance v2, LM8/i0$C;

    .line 6
    .line 7
    invoke-direct {v2, p0}, LM8/i0$C;-><init>(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    move-object v3, p1

    .line 11
    move-wide v4, p2

    .line 12
    invoke-direct/range {v0 .. v5}, LN8/c;-><init>(Ljava/lang/Object;Lab/a;Lab/a;J)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public static synthetic w(LM8/i0;)LN8/a;
    .locals 0

    .line 1
    invoke-static {p0}, LM8/i0;->v0(LM8/i0;)LN8/a;

    move-result-object p0

    return-object p0
.end method

.method private final w1(Lcom/android/billingclient/api/a;)LN8/c;
    .locals 3

    .line 1
    iget-object v0, p0, LM8/i0;->e:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-wide v1, p0, LM8/i0;->f:J

    .line 5
    .line 6
    invoke-direct {p0, p1, v1, v2}, LM8/i0;->x1(Lcom/android/billingclient/api/a;J)LN8/c;

    .line 7
    .line 8
    .line 9
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    monitor-exit v0

    .line 11
    return-object p1

    .line 12
    :catchall_0
    move-exception p1

    .line 13
    monitor-exit v0

    .line 14
    throw p1
.end method

.method public static synthetic x()LM8/T;
    .locals 1

    .line 1
    invoke-static {}, LM8/i0;->c1()LM8/T;

    move-result-object v0

    return-object v0
.end method

.method private final x1(Lcom/android/billingclient/api/a;J)LN8/c;
    .locals 1

    .line 1
    new-instance v0, LM8/a0;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LM8/a0;-><init>(Lcom/android/billingclient/api/a;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, v0, p2, p3}, LM8/i0;->v1(Lab/a;J)LN8/c;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public static synthetic y(LM8/i0;)LM8/i0$f;
    .locals 0

    .line 1
    invoke-static {p0}, LM8/i0;->N0(LM8/i0;)LM8/i0$f;

    move-result-object p0

    return-object p0
.end method

.method private static final y1(Lcom/android/billingclient/api/a;)Lcom/android/billingclient/api/a;
    .locals 0

    .line 1
    return-object p0
.end method

.method public static synthetic z(Lcom/android/billingclient/api/a;)Lcom/android/billingclient/api/a;
    .locals 0

    .line 1
    invoke-static {p0}, LM8/i0;->y1(Lcom/android/billingclient/api/a;)Lcom/android/billingclient/api/a;

    move-result-object p0

    return-object p0
.end method

.method private final z0(Lcom/android/billingclient/api/d$a;LM8/p;)V
    .locals 12

    .line 1
    const-string v0, "OpenIapModule"

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    :try_start_0
    sget-object v3, LM8/V;->a:LM8/V;

    .line 6
    .line 7
    invoke-virtual {p2}, LM8/p;->a()LM8/i;

    .line 8
    .line 9
    .line 10
    move-result-object v4

    .line 11
    invoke-virtual {p2}, LM8/p;->c()LM8/o;

    .line 12
    .line 13
    .line 14
    move-result-object v5

    .line 15
    invoke-virtual {p2}, LM8/p;->d()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v6

    .line 19
    if-eqz v6, :cond_1

    .line 20
    .line 21
    invoke-static {v6}, Lvc/q;->i0(Ljava/lang/CharSequence;)Z

    .line 22
    .line 23
    .line 24
    move-result v6

    .line 25
    if-eqz v6, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v6, 0x0

    .line 29
    goto :goto_1

    .line 30
    :catch_0
    move-exception p1

    .line 31
    goto/16 :goto_6

    .line 32
    .line 33
    :cond_1
    :goto_0
    move v6, v1

    .line 34
    :goto_1
    xor-int/2addr v6, v1

    .line 35
    new-instance v7, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 38
    .line 39
    .line 40
    const-string v8, "Applying DeveloperBillingOption: program="

    .line 41
    .line 42
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    const-string v4, ", launchMode="

    .line 49
    .line 50
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const-string v4, ", uriPresent="

    .line 57
    .line 58
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    invoke-virtual {v3, v4, v0}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p2}, LM8/p;->a()LM8/i;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    invoke-direct {p0, v4}, LM8/i0;->E0(LM8/i;)I

    .line 76
    .line 77
    .line 78
    move-result v4

    .line 79
    invoke-virtual {p2}, LM8/p;->c()LM8/o;

    .line 80
    .line 81
    .line 82
    move-result-object v5

    .line 83
    const/4 v6, -0x1

    .line 84
    if-nez v5, :cond_2

    .line 85
    .line 86
    move v5, v6

    .line 87
    goto :goto_2

    .line 88
    :cond_2
    sget-object v7, LM8/i0$h;->f:[I

    .line 89
    .line 90
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 91
    .line 92
    .line 93
    move-result v5

    .line 94
    aget v5, v7, v5

    .line 95
    .line 96
    :goto_2
    if-eq v5, v6, :cond_6

    .line 97
    .line 98
    if-eq v5, v1, :cond_5

    .line 99
    .line 100
    const/4 v6, 0x2

    .line 101
    if-eq v5, v6, :cond_4

    .line 102
    .line 103
    const/4 p1, 0x3

    .line 104
    if-eq v5, p1, :cond_3

    .line 105
    .line 106
    new-instance p1, LMa/n;

    .line 107
    .line 108
    invoke-direct {p1}, LMa/n;-><init>()V

    .line 109
    .line 110
    .line 111
    throw p1

    .line 112
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 113
    .line 114
    const-string p2, "Cannot use UNSPECIFIED launch mode"

    .line 115
    .line 116
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    throw p1

    .line 120
    :cond_4
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 121
    .line 122
    .line 123
    move-result-object v5

    .line 124
    goto :goto_3

    .line 125
    :cond_5
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 126
    .line 127
    .line 128
    move-result-object v5

    .line 129
    goto :goto_3

    .line 130
    :cond_6
    move-object v5, v2

    .line 131
    :goto_3
    const-class v6, Lx3/r;

    .line 132
    .line 133
    const-class v7, Lx3/r$a;

    .line 134
    .line 135
    const-string v8, "newBuilder"

    .line 136
    .line 137
    invoke-virtual {v6, v8, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 138
    .line 139
    .line 140
    move-result-object v8

    .line 141
    invoke-virtual {v8, v2, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v8

    .line 145
    const-string v9, "setBillingProgram"

    .line 146
    .line 147
    sget-object v10, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 148
    .line 149
    filled-new-array {v10}, [Ljava/lang/Class;

    .line 150
    .line 151
    .line 152
    move-result-object v11

    .line 153
    invoke-virtual {v7, v9, v11}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 154
    .line 155
    .line 156
    move-result-object v9

    .line 157
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 158
    .line 159
    .line 160
    move-result-object v4

    .line 161
    filled-new-array {v4}, [Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object v4

    .line 165
    invoke-virtual {v9, v8, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    invoke-virtual {p2}, LM8/p;->d()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v4

    .line 172
    if-eqz v4, :cond_8

    .line 173
    .line 174
    invoke-static {v4}, Lvc/q;->i0(Ljava/lang/CharSequence;)Z

    .line 175
    .line 176
    .line 177
    move-result v9

    .line 178
    if-nez v9, :cond_7

    .line 179
    .line 180
    goto :goto_4

    .line 181
    :cond_7
    move-object v4, v2

    .line 182
    :goto_4
    if-eqz v4, :cond_8

    .line 183
    .line 184
    const-string v9, "setLinkUri"

    .line 185
    .line 186
    const-class v11, Landroid/net/Uri;

    .line 187
    .line 188
    filled-new-array {v11}, [Ljava/lang/Class;

    .line 189
    .line 190
    .line 191
    move-result-object v11

    .line 192
    invoke-virtual {v7, v9, v11}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 193
    .line 194
    .line 195
    move-result-object v9

    .line 196
    invoke-static {v4}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 197
    .line 198
    .line 199
    move-result-object v4

    .line 200
    filled-new-array {v4}, [Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v4

    .line 204
    invoke-virtual {v9, v8, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    :cond_8
    if-eqz v5, :cond_9

    .line 208
    .line 209
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 210
    .line 211
    .line 212
    move-result v4

    .line 213
    const-string v5, "setLaunchMode"

    .line 214
    .line 215
    filled-new-array {v10}, [Ljava/lang/Class;

    .line 216
    .line 217
    .line 218
    move-result-object v9

    .line 219
    invoke-virtual {v7, v5, v9}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 220
    .line 221
    .line 222
    move-result-object v5

    .line 223
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 224
    .line 225
    .line 226
    move-result-object v4

    .line 227
    filled-new-array {v4}, [Ljava/lang/Object;

    .line 228
    .line 229
    .line 230
    move-result-object v4

    .line 231
    invoke-virtual {v5, v8, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    :cond_9
    invoke-virtual {p2}, LM8/p;->b()Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object p2

    .line 238
    if-eqz p2, :cond_b

    .line 239
    .line 240
    invoke-static {p2}, Lvc/q;->i0(Ljava/lang/CharSequence;)Z

    .line 241
    .line 242
    .line 243
    move-result v4

    .line 244
    if-nez v4, :cond_a

    .line 245
    .line 246
    goto :goto_5

    .line 247
    :cond_a
    move-object p2, v2

    .line 248
    :goto_5
    if-eqz p2, :cond_b

    .line 249
    .line 250
    const-string v4, "setExternalTransactionToken"

    .line 251
    .line 252
    const-class v5, Ljava/lang/String;

    .line 253
    .line 254
    filled-new-array {v5}, [Ljava/lang/Class;

    .line 255
    .line 256
    .line 257
    move-result-object v5

    .line 258
    invoke-virtual {v7, v4, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 259
    .line 260
    .line 261
    move-result-object v4

    .line 262
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object p2

    .line 266
    invoke-virtual {v4, v8, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    :cond_b
    const-string p2, "build"

    .line 270
    .line 271
    invoke-virtual {v7, p2, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 272
    .line 273
    .line 274
    move-result-object p2

    .line 275
    invoke-virtual {p2, v8, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 276
    .line 277
    .line 278
    move-result-object p2

    .line 279
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 280
    .line 281
    .line 282
    move-result-object v4

    .line 283
    const-string v5, "enableDeveloperBillingOption"

    .line 284
    .line 285
    filled-new-array {v6}, [Ljava/lang/Class;

    .line 286
    .line 287
    .line 288
    move-result-object v6

    .line 289
    invoke-virtual {v4, v5, v6}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 290
    .line 291
    .line 292
    move-result-object v4

    .line 293
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 294
    .line 295
    .line 296
    move-result-object p2

    .line 297
    invoke-virtual {v4, p1, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 298
    .line 299
    .line 300
    const-string p1, "\u2713 DeveloperBillingOption applied successfully"

    .line 301
    .line 302
    invoke-virtual {v3, p1, v0}, LM8/V;->a(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 303
    .line 304
    .line 305
    return-void

    .line 306
    :goto_6
    sget-object p2, LM8/V;->a:LM8/V;

    .line 307
    .line 308
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 309
    .line 310
    .line 311
    move-result-object v1

    .line 312
    new-instance v2, Ljava/lang/StringBuilder;

    .line 313
    .line 314
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 315
    .line 316
    .line 317
    const-string v3, "Failed to apply DeveloperBillingOption: "

    .line 318
    .line 319
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 320
    .line 321
    .line 322
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 323
    .line 324
    .line 325
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    move-result-object v1

    .line 329
    invoke-virtual {p2, v1, p1, v0}, LM8/V;->d(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 330
    .line 331
    .line 332
    throw p1

    .line 333
    :catch_1
    sget-object p1, LM8/V;->a:LM8/V;

    .line 334
    .line 335
    const-string p2, "DeveloperBillingOptionParams class not found. Requires Billing Library 8.3.0+"

    .line 336
    .line 337
    invoke-virtual {p1, p2, v0}, LM8/V;->k(Ljava/lang/String;Ljava/lang/String;)V

    .line 338
    .line 339
    .line 340
    new-instance p1, LM8/T$f;

    .line 341
    .line 342
    invoke-direct {p1, v2, v1, v2}, LM8/T$f;-><init>(Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 343
    .line 344
    .line 345
    throw p1

    .line 346
    :catch_2
    sget-object p1, LM8/V;->a:LM8/V;

    .line 347
    .line 348
    const-string p2, "DeveloperBillingOption not found. Requires Billing Library 8.3.0+"

    .line 349
    .line 350
    invoke-virtual {p1, p2, v0}, LM8/V;->k(Ljava/lang/String;Ljava/lang/String;)V

    .line 351
    .line 352
    .line 353
    new-instance p1, LM8/T$f;

    .line 354
    .line 355
    invoke-direct {p1, v2, v1, v2}, LM8/T$f;-><init>(Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 356
    .line 357
    .line 358
    throw p1
.end method

.method private final z1(Ljava/util/List;LN8/c;)V
    .locals 5

    .line 1
    iget-object v0, p0, LM8/i0;->s:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArraySet;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto/16 :goto_4

    .line 10
    .line 11
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    :cond_1
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_6

    .line 25
    .line 26
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    check-cast v1, LM8/h1;

    .line 31
    .line 32
    instance-of v2, v1, LM8/i1;

    .line 33
    .line 34
    const/4 v3, 0x0

    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    check-cast v1, LM8/i1;

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_2
    move-object v1, v3

    .line 41
    :goto_1
    if-nez v1, :cond_3

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_3
    invoke-virtual {v1}, LM8/i1;->o()Ljava/lang/Boolean;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 49
    .line 50
    invoke-static {v2, v4}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    if-nez v2, :cond_4

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_4
    invoke-virtual {v1}, LM8/i1;->c()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    if-nez v2, :cond_5

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_5
    invoke-static {v1, v2}, LMa/v;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    :goto_2
    if-eqz v3, :cond_1

    .line 69
    .line 70
    invoke-interface {v0, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_6
    new-instance p1, LM8/Z;

    .line 75
    .line 76
    invoke-direct {p1, v0, p0}, LM8/Z;-><init>(Ljava/util/List;LM8/i0;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p2, p1}, LN8/c;->b(Lab/a;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    check-cast p1, Ljava/util/List;

    .line 84
    .line 85
    if-nez p1, :cond_7

    .line 86
    .line 87
    invoke-static {}, LNa/u;->l()Ljava/util/List;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    :cond_7
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    :cond_8
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 96
    .line 97
    .line 98
    move-result p2

    .line 99
    if-eqz p2, :cond_9

    .line 100
    .line 101
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    check-cast p2, LM8/i1;

    .line 106
    .line 107
    iget-object v0, p0, LM8/i0;->s:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 108
    .line 109
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    const-string v1, "iterator(...)"

    .line 114
    .line 115
    invoke-static {v0, v1}, Lbb/n;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 119
    .line 120
    .line 121
    move-result v1

    .line 122
    if-eqz v1, :cond_8

    .line 123
    .line 124
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    check-cast v1, Ldev/hyo/openiap/listener/OpenIapSubscriptionBillingIssueListener;

    .line 129
    .line 130
    :try_start_0
    invoke-interface {v1, p2}, Ldev/hyo/openiap/listener/OpenIapSubscriptionBillingIssueListener;->onSubscriptionBillingIssue(LM8/h1;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 131
    .line 132
    .line 133
    goto :goto_3

    .line 134
    :catchall_0
    move-exception v1

    .line 135
    sget-object v2, LM8/V;->a:LM8/V;

    .line 136
    .line 137
    const-string v3, "subscriptionBillingIssue listener threw"

    .line 138
    .line 139
    const-string v4, "OpenIapModule"

    .line 140
    .line 141
    invoke-virtual {v2, v3, v1, v4}, LM8/V;->d(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    goto :goto_3

    .line 145
    :cond_9
    :goto_4
    return-void
.end method


# virtual methods
.method public E1(Ldev/hyo/openiap/listener/OpenIapDeveloperProvidedBillingListener;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LM8/i0;->r:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArraySet;->remove(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public F1(Ldev/hyo/openiap/listener/OpenIapSubscriptionBillingIssueListener;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LM8/i0;->s:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArraySet;->remove(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public G1(Ldev/hyo/openiap/listener/OpenIapUserChoiceBillingListener;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LM8/i0;->q:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArraySet;->remove(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public J1(Landroid/app/Activity;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 4
    .line 5
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    iput-object v0, p0, LM8/i0;->k:Ljava/lang/ref/WeakReference;

    .line 11
    .line 12
    return-void
.end method

.method public K0(LQa/e;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-static {}, Lxc/c0;->b()Lxc/J;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LM8/i0$k;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, v2}, LM8/i0$k;-><init>(LM8/i0;LQa/e;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0, v1, p1}, Lxc/i;->f(LQa/i;Lkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public K1(Landroid/app/Activity;LQa/e;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-static {}, Lxc/c0;->b()Lxc/J;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LM8/i0$R;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, p1, v2}, LM8/i0$R;-><init>(LM8/i0;Landroid/app/Activity;LQa/e;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0, v1, p2}, Lxc/i;->f(LQa/i;Lkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public R0(LQa/e;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-static {}, Lxc/c0;->b()Lxc/J;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LM8/i0$n;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, v2}, LM8/i0$n;-><init>(LM8/i0;LQa/e;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0, v1, p1}, Lxc/i;->f(LQa/i;Lkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public a(Ldev/hyo/openiap/listener/OpenIapPurchaseErrorListener;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LM8/i0;->p:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArraySet;->remove(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public b()Lkotlin/jvm/functions/Function2;
    .locals 1

    .line 1
    iget-object v0, p0, LM8/i0;->w:Lkotlin/jvm/functions/Function2;

    .line 2
    .line 3
    return-object v0
.end method

.method public c(Ldev/hyo/openiap/listener/OpenIapPurchaseErrorListener;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LM8/i0;->p:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArraySet;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public d()Lkotlin/jvm/functions/Function2;
    .locals 1

    .line 1
    iget-object v0, p0, LM8/i0;->z:Lkotlin/jvm/functions/Function2;

    .line 2
    .line 3
    return-object v0
.end method

.method public e(Ldev/hyo/openiap/listener/OpenIapPurchaseUpdateListener;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LM8/i0;->o:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArraySet;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public f()Lkotlin/jvm/functions/Function2;
    .locals 1

    .line 1
    iget-object v0, p0, LM8/i0;->y:Lkotlin/jvm/functions/Function2;

    .line 2
    .line 3
    return-object v0
.end method

.method public f1()Lkotlin/jvm/functions/Function2;
    .locals 1

    .line 1
    iget-object v0, p0, LM8/i0;->E:Lkotlin/jvm/functions/Function2;

    .line 2
    .line 3
    return-object v0
.end method

.method public g(Landroid/app/Activity;LM8/O;LQa/e;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-static {}, Lxc/c0;->c()Lxc/G0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LM8/i0$B;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, p2, p1, v2}, LM8/i0$B;-><init>(LM8/i0;LM8/O;Landroid/app/Activity;LQa/e;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0, v1, p3}, Lxc/i;->f(LQa/i;Lkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public g1()Lkotlin/jvm/functions/Function2;
    .locals 1

    .line 1
    iget-object v0, p0, LM8/i0;->F:Lkotlin/jvm/functions/Function2;

    .line 2
    .line 3
    return-object v0
.end method

.method public h(Ldev/hyo/openiap/listener/OpenIapPurchaseUpdateListener;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LM8/i0;->o:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArraySet;->remove(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public h1()Lkotlin/jvm/functions/Function2;
    .locals 1

    .line 1
    iget-object v0, p0, LM8/i0;->G:Lkotlin/jvm/functions/Function2;

    .line 2
    .line 3
    return-object v0
.end method

.method public i(Landroid/app/Activity;LM8/k;LQa/e;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-static {}, Lxc/c0;->c()Lxc/G0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LM8/i0$S;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, p2, p1, v2}, LM8/i0$S;-><init>(LM8/i0;LM8/k;Landroid/app/Activity;LQa/e;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0, v1, p3}, Lxc/i;->f(LQa/i;Lkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public i1()Lab/o;
    .locals 1

    .line 1
    iget-object v0, p0, LM8/i0;->D:Lab/o;

    .line 2
    .line 3
    return-object v0
.end method

.method public j(LM8/E;LQa/e;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-static {}, Lxc/c0;->b()Lxc/J;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LM8/i0$w;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, p1, v2}, LM8/i0$w;-><init>(LM8/i0;LM8/E;LQa/e;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0, v1, p2}, Lxc/i;->f(LQa/i;Lkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public j1()Lkotlin/jvm/functions/Function2;
    .locals 1

    .line 1
    iget-object v0, p0, LM8/i0;->A:Lkotlin/jvm/functions/Function2;

    .line 2
    .line 3
    return-object v0
.end method

.method public k(Landroid/app/Activity;LM8/J;LQa/e;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-static {}, Lxc/c0;->c()Lxc/G0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LM8/i0$T;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, p2, p1, v2}, LM8/i0$T;-><init>(LM8/i0;LM8/J;Landroid/app/Activity;LQa/e;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0, v1, p3}, Lxc/i;->f(LQa/i;Lkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public k1()Lkotlin/jvm/functions/Function2;
    .locals 1

    .line 1
    iget-object v0, p0, LM8/i0;->B:Lkotlin/jvm/functions/Function2;

    .line 2
    .line 3
    return-object v0
.end method

.method public l(LM8/i;LM8/q;LQa/e;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-static {}, Lxc/c0;->b()Lxc/J;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LM8/i0$o;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, p1, p2, v2}, LM8/i0$o;-><init>(LM8/i0;LM8/i;LM8/q;LQa/e;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0, v1, p3}, Lxc/i;->f(LQa/i;Lkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public l1()Lkotlin/jvm/functions/Function2;
    .locals 1

    .line 1
    iget-object v0, p0, LM8/i0;->C:Lkotlin/jvm/functions/Function2;

    .line 2
    .line 3
    return-object v0
.end method

.method public m()LM8/Q;
    .locals 1

    .line 1
    iget-object v0, p0, LM8/i0;->R:LM8/Q;

    .line 2
    .line 3
    return-object v0
.end method

.method public m1()Lkotlin/jvm/functions/Function1;
    .locals 1

    .line 1
    iget-object v0, p0, LM8/i0;->H:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    return-object v0
.end method

.method public n(Lcom/android/billingclient/api/e;Ljava/util/List;)V
    .locals 2

    .line 1
    const-string v0, "billingResult"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LM8/i0;->e:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    iget-object v1, p0, LM8/i0;->d:Lcom/android/billingclient/api/a;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    monitor-exit v0

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    invoke-direct {p0, v1}, LM8/i0;->w1(Lcom/android/billingclient/api/a;)LN8/c;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-direct {p0, v1, v0, p1, p2}, LM8/i0;->B1(Lcom/android/billingclient/api/a;LN8/c;Lcom/android/billingclient/api/e;Ljava/util/List;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :catchall_0
    move-exception p1

    .line 24
    monitor-exit v0

    .line 25
    throw p1
.end method

.method public final n1(LQa/e;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-static {}, Lxc/c0;->b()Lxc/J;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LM8/i0$x;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, v2}, LM8/i0$x;-><init>(LM8/i0;LQa/e;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0, v1, p1}, Lxc/i;->f(LQa/i;Lkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public o(LM8/i;LQa/e;)Ljava/lang/Object;
    .locals 3

    .line 1
    invoke-static {}, Lxc/c0;->b()Lxc/J;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LM8/i0$A;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, p1, v2}, LM8/i0$A;-><init>(LM8/i0;LM8/i;LQa/e;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0, v1, p2}, Lxc/i;->f(LQa/i;Lkotlin/jvm/functions/Function2;LQa/e;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public o1()Lkotlin/jvm/functions/Function2;
    .locals 1

    .line 1
    iget-object v0, p0, LM8/i0;->I:Lkotlin/jvm/functions/Function2;

    .line 2
    .line 3
    return-object v0
.end method

.method public p()Lkotlin/jvm/functions/Function1;
    .locals 1

    .line 1
    iget-object v0, p0, LM8/i0;->x:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    return-object v0
.end method

.method public p1()Lkotlin/jvm/functions/Function2;
    .locals 1

    .line 1
    iget-object v0, p0, LM8/i0;->J:Lkotlin/jvm/functions/Function2;

    .line 2
    .line 3
    return-object v0
.end method

.method public q1()Lkotlin/jvm/functions/Function2;
    .locals 1

    .line 1
    iget-object v0, p0, LM8/i0;->K:Lkotlin/jvm/functions/Function2;

    .line 2
    .line 3
    return-object v0
.end method

.method public w0(Ldev/hyo/openiap/listener/OpenIapDeveloperProvidedBillingListener;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LM8/i0;->r:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArraySet;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public x0(Ldev/hyo/openiap/listener/OpenIapSubscriptionBillingIssueListener;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LM8/i0;->s:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArraySet;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public y0(Ldev/hyo/openiap/listener/OpenIapUserChoiceBillingListener;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LM8/i0;->q:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArraySet;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method
