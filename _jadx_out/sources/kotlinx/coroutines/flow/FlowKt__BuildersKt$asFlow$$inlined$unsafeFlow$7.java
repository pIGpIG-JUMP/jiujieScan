package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: SafeCollector.common.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m54d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, m55d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m56k = 1, m57mv = {1, 6, 0}, m59xi = 48)
public final class FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$7 implements Flow<Integer> {
    final /* synthetic */ int[] $this_asFlow$inlined;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$7$1 */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(m56k = 3, m57mv = {1, 6, 0}, m59xi = 48)
    @DebugMetadata(m63c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$7", m64f = "Builders.kt", m65i = {0}, m66l = {115}, m67m = "collect", m68n = {"$this$asFlow_u24lambda_u2d13"}, m69s = {"L$0"})
    public static final class C14841 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C14841(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$7.this.collect(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // kotlinx.coroutines.flow.Flow
    public Object collect(FlowCollector<? super Integer> flowCollector, Continuation<? super Unit> continuation) throws Throwable {
        C14841 c14841;
        int i;
        FlowCollector $this$asFlow_u24lambda_u2d13;
        int[] iArr;
        int $i$f$forEach;
        if (continuation instanceof C14841) {
            c14841 = (C14841) continuation;
            if ((c14841.label & Integer.MIN_VALUE) != 0) {
                c14841.label -= Integer.MIN_VALUE;
            } else {
                c14841 = new C14841(continuation);
            }
        } else {
            c14841 = new C14841(continuation);
        }
        C14841 c14842 = c14841;
        Object $result = c14842.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c14842.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                int[] $this$forEach$iv = this.$this_asFlow$inlined;
                i = 0;
                $this$asFlow_u24lambda_u2d13 = flowCollector;
                iArr = $this$forEach$iv;
                $i$f$forEach = $this$forEach$iv.length;
                break;
            case 1:
                $i$f$forEach = c14842.I$1;
                i = c14842.I$0;
                iArr = (int[]) c14842.L$1;
                $this$asFlow_u24lambda_u2d13 = (FlowCollector) c14842.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (i < $i$f$forEach) {
            int value = iArr[i];
            i++;
            Integer numBoxInt = Boxing.boxInt(value);
            c14842.L$0 = $this$asFlow_u24lambda_u2d13;
            c14842.L$1 = iArr;
            c14842.I$0 = i;
            c14842.I$1 = $i$f$forEach;
            c14842.label = 1;
            if ($this$asFlow_u24lambda_u2d13.emit(numBoxInt, c14842) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    public FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$7(int[] iArr) {
        this.$this_asFlow$inlined = iArr;
    }
}
