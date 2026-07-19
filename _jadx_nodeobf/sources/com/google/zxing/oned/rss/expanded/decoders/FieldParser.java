package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.NotFoundException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class FieldParser {
    private static final Map<String, DataLength> FOUR_DIGIT_DATA_LENGTH;
    private static final Map<String, DataLength> THREE_DIGIT_DATA_LENGTH;
    private static final Map<String, DataLength> THREE_DIGIT_PLUS_DIGIT_DATA_LENGTH;
    private static final Map<String, DataLength> TWO_DIGIT_DATA_LENGTH;

    static {
        HashMap map = new HashMap();
        TWO_DIGIT_DATA_LENGTH = map;
        map.put("00", DataLength.fixed(18));
        map.put("01", DataLength.fixed(14));
        map.put("02", DataLength.fixed(14));
        map.put("10", DataLength.variable(20));
        map.put("11", DataLength.fixed(6));
        map.put("12", DataLength.fixed(6));
        map.put("13", DataLength.fixed(6));
        map.put("15", DataLength.fixed(6));
        map.put("17", DataLength.fixed(6));
        map.put("20", DataLength.fixed(2));
        map.put("21", DataLength.variable(20));
        map.put("22", DataLength.variable(29));
        map.put("30", DataLength.variable(8));
        map.put("37", DataLength.variable(8));
        for (int i = 90; i <= 99; i++) {
            TWO_DIGIT_DATA_LENGTH.put(String.valueOf(i), DataLength.variable(30));
        }
        HashMap map2 = new HashMap();
        THREE_DIGIT_DATA_LENGTH = map2;
        map2.put("240", DataLength.variable(30));
        map2.put("241", DataLength.variable(30));
        map2.put("242", DataLength.variable(6));
        map2.put("250", DataLength.variable(30));
        map2.put("251", DataLength.variable(30));
        map2.put("253", DataLength.variable(17));
        map2.put("254", DataLength.variable(20));
        map2.put("400", DataLength.variable(30));
        map2.put("401", DataLength.variable(30));
        map2.put("402", DataLength.fixed(17));
        map2.put("403", DataLength.variable(30));
        map2.put("410", DataLength.fixed(13));
        map2.put("411", DataLength.fixed(13));
        map2.put("412", DataLength.fixed(13));
        map2.put("413", DataLength.fixed(13));
        map2.put("414", DataLength.fixed(13));
        map2.put("420", DataLength.variable(20));
        map2.put("421", DataLength.variable(15));
        map2.put("422", DataLength.fixed(3));
        map2.put("423", DataLength.variable(15));
        map2.put("424", DataLength.fixed(3));
        map2.put("425", DataLength.fixed(3));
        map2.put("426", DataLength.fixed(3));
        THREE_DIGIT_PLUS_DIGIT_DATA_LENGTH = new HashMap();
        for (int i2 = 310; i2 <= 316; i2++) {
            THREE_DIGIT_PLUS_DIGIT_DATA_LENGTH.put(String.valueOf(i2), DataLength.fixed(6));
        }
        for (int i3 = 320; i3 <= 336; i3++) {
            THREE_DIGIT_PLUS_DIGIT_DATA_LENGTH.put(String.valueOf(i3), DataLength.fixed(6));
        }
        for (int i4 = 340; i4 <= 357; i4++) {
            THREE_DIGIT_PLUS_DIGIT_DATA_LENGTH.put(String.valueOf(i4), DataLength.fixed(6));
        }
        for (int i5 = 360; i5 <= 369; i5++) {
            THREE_DIGIT_PLUS_DIGIT_DATA_LENGTH.put(String.valueOf(i5), DataLength.fixed(6));
        }
        Map<String, DataLength> map3 = THREE_DIGIT_PLUS_DIGIT_DATA_LENGTH;
        map3.put("390", DataLength.variable(15));
        map3.put("391", DataLength.variable(18));
        map3.put("392", DataLength.variable(15));
        map3.put("393", DataLength.variable(18));
        map3.put("703", DataLength.variable(30));
        HashMap map4 = new HashMap();
        FOUR_DIGIT_DATA_LENGTH = map4;
        map4.put("7001", DataLength.fixed(13));
        map4.put("7002", DataLength.variable(30));
        map4.put("7003", DataLength.fixed(10));
        map4.put("8001", DataLength.fixed(14));
        map4.put("8002", DataLength.variable(20));
        map4.put("8003", DataLength.variable(30));
        map4.put("8004", DataLength.variable(30));
        map4.put("8005", DataLength.fixed(6));
        map4.put("8006", DataLength.fixed(18));
        map4.put("8007", DataLength.variable(30));
        map4.put("8008", DataLength.variable(12));
        map4.put("8018", DataLength.fixed(18));
        map4.put("8020", DataLength.variable(25));
        map4.put("8100", DataLength.fixed(6));
        map4.put("8101", DataLength.fixed(10));
        map4.put("8102", DataLength.fixed(2));
        map4.put("8110", DataLength.variable(70));
        map4.put("8200", DataLength.variable(70));
    }

    private FieldParser() {
    }

    static String parseFieldsInGeneralPurpose(String rawInformation) throws NotFoundException {
        if (rawInformation.isEmpty()) {
            return null;
        }
        if (rawInformation.length() < 2) {
            throw NotFoundException.getNotFoundInstance();
        }
        DataLength twoDigitDataLength = TWO_DIGIT_DATA_LENGTH.get(rawInformation.substring(0, 2));
        if (twoDigitDataLength != null) {
            if (twoDigitDataLength.variable) {
                return processVariableAI(2, twoDigitDataLength.length, rawInformation);
            }
            return processFixedAI(2, twoDigitDataLength.length, rawInformation);
        }
        if (rawInformation.length() < 3) {
            throw NotFoundException.getNotFoundInstance();
        }
        String firstThreeDigits = rawInformation.substring(0, 3);
        DataLength threeDigitDataLength = THREE_DIGIT_DATA_LENGTH.get(firstThreeDigits);
        if (threeDigitDataLength != null) {
            if (threeDigitDataLength.variable) {
                return processVariableAI(3, threeDigitDataLength.length, rawInformation);
            }
            return processFixedAI(3, threeDigitDataLength.length, rawInformation);
        }
        if (rawInformation.length() < 4) {
            throw NotFoundException.getNotFoundInstance();
        }
        DataLength threeDigitPlusDigitDataLength = THREE_DIGIT_PLUS_DIGIT_DATA_LENGTH.get(firstThreeDigits);
        if (threeDigitPlusDigitDataLength != null) {
            if (threeDigitPlusDigitDataLength.variable) {
                return processVariableAI(4, threeDigitPlusDigitDataLength.length, rawInformation);
            }
            return processFixedAI(4, threeDigitPlusDigitDataLength.length, rawInformation);
        }
        DataLength firstFourDigitLength = FOUR_DIGIT_DATA_LENGTH.get(rawInformation.substring(0, 4));
        if (firstFourDigitLength != null) {
            if (firstFourDigitLength.variable) {
                return processVariableAI(4, firstFourDigitLength.length, rawInformation);
            }
            return processFixedAI(4, firstFourDigitLength.length, rawInformation);
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private static String processFixedAI(int aiSize, int fieldSize, String rawInformation) throws NotFoundException {
        if (rawInformation.length() < aiSize) {
            throw NotFoundException.getNotFoundInstance();
        }
        String ai = rawInformation.substring(0, aiSize);
        if (rawInformation.length() < aiSize + fieldSize) {
            throw NotFoundException.getNotFoundInstance();
        }
        String field = rawInformation.substring(aiSize, aiSize + fieldSize);
        String remaining = rawInformation.substring(aiSize + fieldSize);
        String result = '(' + ai + ')' + field;
        String parsedAI = parseFieldsInGeneralPurpose(remaining);
        return parsedAI == null ? result : result + parsedAI;
    }

    private static String processVariableAI(int aiSize, int variableFieldSize, String rawInformation) throws NotFoundException {
        String ai = rawInformation.substring(0, aiSize);
        int maxSize = Math.min(rawInformation.length(), aiSize + variableFieldSize);
        String field = rawInformation.substring(aiSize, maxSize);
        String remaining = rawInformation.substring(maxSize);
        String result = '(' + ai + ')' + field;
        String parsedAI = parseFieldsInGeneralPurpose(remaining);
        return parsedAI == null ? result : result + parsedAI;
    }

    private static final class DataLength {
        final int length;
        final boolean variable;

        private DataLength(boolean variable, int length) {
            this.variable = variable;
            this.length = length;
        }

        static DataLength fixed(int length) {
            return new DataLength(false, length);
        }

        static DataLength variable(int length) {
            return new DataLength(true, length);
        }
    }
}
