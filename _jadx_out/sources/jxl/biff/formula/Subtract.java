package jxl.biff.formula;

/* JADX INFO: loaded from: classes.dex */
class Subtract extends BinaryOperator implements ParsedThing {
    @Override // jxl.biff.formula.BinaryOperator
    public String getSymbol() {
        return "-";
    }

    @Override // jxl.biff.formula.BinaryOperator
    Token getToken() {
        return Token.SUBTRACT;
    }

    @Override // jxl.biff.formula.Operator
    int getPrecedence() {
        return 4;
    }
}
