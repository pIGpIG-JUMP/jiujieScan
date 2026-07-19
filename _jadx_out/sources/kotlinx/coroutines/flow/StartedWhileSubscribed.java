package kotlinx.coroutines.flow;

import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: SharingStarted.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m54d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0096\u0002J\b\u0010\u0010\u001a\u00020\u000bH\u0017J\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m55d2 = {"Lkotlinx/coroutines/flow/StartedWhileSubscribed;", "Lkotlinx/coroutines/flow/SharingStarted;", "stopTimeout", "", "replayExpiration", "(JJ)V", "command", "Lkotlinx/coroutines/flow/Flow;", "Lkotlinx/coroutines/flow/SharingCommand;", "subscriptionCount", "Lkotlinx/coroutines/flow/StateFlow;", "", "equals", "", "other", "", "hashCode", "toString", "", "kotlinx-coroutines-core"}, m56k = 1, m57mv = {1, 6, 0}, m59xi = 48)
final class StartedWhileSubscribed implements SharingStarted {
    private final long replayExpiration;
    private final long stopTimeout;

    public StartedWhileSubscribed(long stopTimeout, long replayExpiration) {
        this.stopTimeout = stopTimeout;
        this.replayExpiration = replayExpiration;
        if (!(stopTimeout >= 0)) {
            throw new IllegalArgumentException(("stopTimeout(" + stopTimeout + " ms) cannot be negative").toString());
        }
        if (replayExpiration >= 0) {
        } else {
            throw new IllegalArgumentException(("replayExpiration(" + replayExpiration + " ms) cannot be negative").toString());
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.StartedWhileSubscribed$command$1 */
    /* JADX INFO: compiled from: SharingStarted.kt */
    @Metadata(m54d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, m55d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lkotlinx/coroutines/flow/SharingCommand;", "count", ""}, m56k = 3, m57mv = {1, 6, 0}, m59xi = 48)
    @DebugMetadata(m63c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$1", m64f = "SharingStarted.kt", m65i = {1, 2, 3}, m66l = {178, 180, 182, 183, 185}, m67m = "invokeSuspend", m68n = {"$this$transformLatest", "$this$transformLatest", "$this$transformLatest"}, m69s = {"L$0", "L$0", "L$0"})
    static final class C15781 extends SuspendLambda implements Function3<FlowCollector<? super SharingCommand>, Integer, Continuation<? super Unit>, Object> {
        /* synthetic */ int I$0;
        private /* synthetic */ Object L$0;
        int label;

        C15781(Continuation<? super C15781> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super SharingCommand> flowCollector, Integer num, Continuation<? super Unit> continuation) {
            return invoke(flowCollector, num.intValue(), continuation);
        }

        public final Object invoke(FlowCollector<? super SharingCommand> flowCollector, int i, Continuation<? super Unit> continuation) {
            C15781 c15781 = StartedWhileSubscribed.this.new C15781(continuation);
            c15781.L$0 = flowCollector;
            c15781.I$0 = i;
            return c15781.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0077  */
        /* JADX WARN: Code duplicated, block: B:25:0x0087 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:28:0x009c A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:31:0x00ae A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:32:0x00af  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws Throwable {
            C15781 c15781;
            FlowCollector $this$transformLatest;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    c15781 = this;
                    $this$transformLatest = (FlowCollector) c15781.L$0;
                    int count = c15781.I$0;
                    if (count > 0) {
                        c15781.label = 1;
                        if ($this$transformLatest.emit(SharingCommand.START, c15781) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        c15781.L$0 = $this$transformLatest;
                        c15781.label = 2;
                        if (DelayKt.delay(StartedWhileSubscribed.this.stopTimeout, c15781) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (StartedWhileSubscribed.this.replayExpiration > 0) {
                            c15781.L$0 = $this$transformLatest;
                            c15781.label = 3;
                            if ($this$transformLatest.emit(SharingCommand.STOP, c15781) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            c15781.L$0 = $this$transformLatest;
                            c15781.label = 4;
                            if (DelayKt.delay(StartedWhileSubscribed.this.replayExpiration, c15781) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        c15781.L$0 = null;
                        c15781.label = 5;
                        if ($this$transformLatest.emit(SharingCommand.STOP_AND_RESET_REPLAY_CACHE, c15781) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                case 2:
                    c15781 = this;
                    $this$transformLatest = (FlowCollector) c15781.L$0;
                    ResultKt.throwOnFailure($result);
                    if (StartedWhileSubscribed.this.replayExpiration > 0) {
                        c15781.L$0 = $this$transformLatest;
                        c15781.label = 3;
                        if ($this$transformLatest.emit(SharingCommand.STOP, c15781) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        c15781.L$0 = $this$transformLatest;
                        c15781.label = 4;
                        if (DelayKt.delay(StartedWhileSubscribed.this.replayExpiration, c15781) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    c15781.L$0 = null;
                    c15781.label = 5;
                    if ($this$transformLatest.emit(SharingCommand.STOP_AND_RESET_REPLAY_CACHE, c15781) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 3:
                    c15781 = this;
                    $this$transformLatest = (FlowCollector) c15781.L$0;
                    ResultKt.throwOnFailure($result);
                    c15781.L$0 = $this$transformLatest;
                    c15781.label = 4;
                    if (DelayKt.delay(StartedWhileSubscribed.this.replayExpiration, c15781) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    c15781.L$0 = null;
                    c15781.label = 5;
                    if ($this$transformLatest.emit(SharingCommand.STOP_AND_RESET_REPLAY_CACHE, c15781) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 4:
                    c15781 = this;
                    $this$transformLatest = (FlowCollector) c15781.L$0;
                    ResultKt.throwOnFailure($result);
                    c15781.L$0 = null;
                    c15781.label = 5;
                    if ($this$transformLatest.emit(SharingCommand.STOP_AND_RESET_REPLAY_CACHE, c15781) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 5:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // kotlinx.coroutines.flow.SharingStarted
    public Flow<SharingCommand> command(StateFlow<Integer> subscriptionCount) {
        return FlowKt.distinctUntilChanged(FlowKt.dropWhile(FlowKt.transformLatest(subscriptionCount, new C15781(null)), new C15792(null)));
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.StartedWhileSubscribed$command$2 */
    /* JADX INFO: compiled from: SharingStarted.kt */
    @Metadata(m54d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, m55d2 = {"<anonymous>", "", "it", "Lkotlinx/coroutines/flow/SharingCommand;"}, m56k = 3, m57mv = {1, 6, 0}, m59xi = 48)
    @DebugMetadata(m63c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$2", m64f = "SharingStarted.kt", m65i = {}, m66l = {}, m67m = "invokeSuspend", m68n = {}, m69s = {})
    static final class C15792 extends SuspendLambda implements Function2<SharingCommand, Continuation<? super Boolean>, Object> {
        /* synthetic */ Object L$0;
        int label;

        C15792(Continuation<? super C15792> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15792 c15792 = new C15792(continuation);
            c15792.L$0 = obj;
            return c15792;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SharingCommand sharingCommand, Continuation<? super Boolean> continuation) {
            return ((C15792) create(sharingCommand, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    SharingCommand it = (SharingCommand) this.L$0;
                    return Boxing.boxBoolean(it != SharingCommand.START);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public String toString() {
        List $this$toString_u24lambda_u2d2 = CollectionsKt.createListBuilder(2);
        if (this.stopTimeout > 0) {
            $this$toString_u24lambda_u2d2.add("stopTimeout=" + this.stopTimeout + "ms");
        }
        if (this.replayExpiration < Long.MAX_VALUE) {
            $this$toString_u24lambda_u2d2.add("replayExpiration=" + this.replayExpiration + "ms");
        }
        List params = CollectionsKt.build($this$toString_u24lambda_u2d2);
        return "SharingStarted.WhileSubscribed(" + CollectionsKt.joinToString$default(params, null, null, null, 0, null, null, 63, null) + ')';
    }

    public boolean equals(Object other) {
        return (other instanceof StartedWhileSubscribed) && this.stopTimeout == ((StartedWhileSubscribed) other).stopTimeout && this.replayExpiration == ((StartedWhileSubscribed) other).replayExpiration;
    }

    public int hashCode() {
        return (Long.hashCode(this.stopTimeout) * 31) + Long.hashCode(this.replayExpiration);
    }
}
