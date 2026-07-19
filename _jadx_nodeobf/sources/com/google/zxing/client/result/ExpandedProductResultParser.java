package com.google.zxing.client.result;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.Result;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ExpandedProductResultParser extends ResultParser {
    @Override // com.google.zxing.client.result.ResultParser
    public ExpandedProductParsedResult parse(Result result) {
        Map<String, String> uncommonAIs;
        BarcodeFormat format = result.getBarcodeFormat();
        if (format != BarcodeFormat.RSS_EXPANDED) {
            return null;
        }
        String rawText = getMassagedText(result);
        Map<String, String> uncommonAIs2 = new HashMap<>();
        String productID = null;
        String sscc = null;
        String lotNumber = null;
        String productionDate = null;
        String packagingDate = null;
        String bestBeforeDate = null;
        String expirationDate = null;
        String weight = null;
        String weightType = null;
        String weightIncrement = null;
        String price = null;
        String priceIncrement = null;
        String priceCurrency = null;
        int i = 0;
        while (i < rawText.length()) {
            String ai = findAIvalue(i, rawText);
            if (ai == null) {
                return null;
            }
            byte b = 2;
            int i2 = i + ai.length() + 2;
            String value = findValue(i2, rawText);
            i = i2 + value.length();
            switch (ai.hashCode()) {
                case 1536:
                    b = !ai.equals("00") ? (byte) -1 : (byte) 0;
                    break;
                case 1537:
                    b = !ai.equals("01") ? (byte) -1 : (byte) 1;
                    break;
                case 1567:
                    if (!ai.equals("10")) {
                        b = -1;
                    }
                    break;
                case 1568:
                    b = !ai.equals("11") ? (byte) -1 : (byte) 3;
                    break;
                case 1570:
                    b = !ai.equals("13") ? (byte) -1 : (byte) 4;
                    break;
                case 1572:
                    b = !ai.equals("15") ? (byte) -1 : (byte) 5;
                    break;
                case 1574:
                    b = !ai.equals("17") ? (byte) -1 : (byte) 6;
                    break;
                case 1567966:
                    b = !ai.equals("3100") ? (byte) -1 : (byte) 7;
                    break;
                case 1567967:
                    b = !ai.equals("3101") ? (byte) -1 : (byte) 8;
                    break;
                case 1567968:
                    b = !ai.equals("3102") ? (byte) -1 : (byte) 9;
                    break;
                case 1567969:
                    b = !ai.equals("3103") ? (byte) -1 : (byte) 10;
                    break;
                case 1567970:
                    b = !ai.equals("3104") ? (byte) -1 : (byte) 11;
                    break;
                case 1567971:
                    b = !ai.equals("3105") ? (byte) -1 : (byte) 12;
                    break;
                case 1567972:
                    b = !ai.equals("3106") ? (byte) -1 : (byte) 13;
                    break;
                case 1567973:
                    b = !ai.equals("3107") ? (byte) -1 : (byte) 14;
                    break;
                case 1567974:
                    b = !ai.equals("3108") ? (byte) -1 : (byte) 15;
                    break;
                case 1567975:
                    b = !ai.equals("3109") ? (byte) -1 : (byte) 16;
                    break;
                case 1568927:
                    b = !ai.equals("3200") ? (byte) -1 : (byte) 17;
                    break;
                case 1568928:
                    b = !ai.equals("3201") ? (byte) -1 : (byte) 18;
                    break;
                case 1568929:
                    b = !ai.equals("3202") ? (byte) -1 : (byte) 19;
                    break;
                case 1568930:
                    b = !ai.equals("3203") ? (byte) -1 : (byte) 20;
                    break;
                case 1568931:
                    b = !ai.equals("3204") ? (byte) -1 : (byte) 21;
                    break;
                case 1568932:
                    b = !ai.equals("3205") ? (byte) -1 : (byte) 22;
                    break;
                case 1568933:
                    b = !ai.equals("3206") ? (byte) -1 : (byte) 23;
                    break;
                case 1568934:
                    b = !ai.equals("3207") ? (byte) -1 : (byte) 24;
                    break;
                case 1568935:
                    b = !ai.equals("3208") ? (byte) -1 : (byte) 25;
                    break;
                case 1568936:
                    b = !ai.equals("3209") ? (byte) -1 : (byte) 26;
                    break;
                case 1575716:
                    b = !ai.equals("3920") ? (byte) -1 : (byte) 27;
                    break;
                case 1575717:
                    b = !ai.equals("3921") ? (byte) -1 : (byte) 28;
                    break;
                case 1575718:
                    b = !ai.equals("3922") ? (byte) -1 : (byte) 29;
                    break;
                case 1575719:
                    b = !ai.equals("3923") ? (byte) -1 : (byte) 30;
                    break;
                case 1575747:
                    b = !ai.equals("3930") ? (byte) -1 : (byte) 31;
                    break;
                case 1575748:
                    b = !ai.equals("3931") ? (byte) -1 : (byte) 32;
                    break;
                case 1575749:
                    b = !ai.equals("3932") ? (byte) -1 : (byte) 33;
                    break;
                case 1575750:
                    b = !ai.equals("3933") ? (byte) -1 : (byte) 34;
                    break;
                default:
                    b = -1;
                    break;
            }
            switch (b) {
                case 0:
                    sscc = value;
                    uncommonAIs = uncommonAIs2;
                    break;
                case 1:
                    productID = value;
                    uncommonAIs = uncommonAIs2;
                    break;
                case 2:
                    lotNumber = value;
                    uncommonAIs = uncommonAIs2;
                    break;
                case 3:
                    productionDate = value;
                    uncommonAIs = uncommonAIs2;
                    break;
                case 4:
                    packagingDate = value;
                    uncommonAIs = uncommonAIs2;
                    break;
                case 5:
                    bestBeforeDate = value;
                    uncommonAIs = uncommonAIs2;
                    break;
                case 6:
                    expirationDate = value;
                    uncommonAIs = uncommonAIs2;
                    break;
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                case 16:
                    String weightIncrement2 = ai.substring(3);
                    weight = value;
                    weightType = ExpandedProductParsedResult.KILOGRAM;
                    weightIncrement = weightIncrement2;
                    uncommonAIs = uncommonAIs2;
                    break;
                case 17:
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                    String weightIncrement3 = ai.substring(3);
                    weight = value;
                    weightType = ExpandedProductParsedResult.POUND;
                    weightIncrement = weightIncrement3;
                    uncommonAIs = uncommonAIs2;
                    break;
                case 27:
                case 28:
                case 29:
                case 30:
                    String priceIncrement2 = ai.substring(3);
                    price = value;
                    priceIncrement = priceIncrement2;
                    uncommonAIs = uncommonAIs2;
                    break;
                case 31:
                case 32:
                case 33:
                case 34:
                    if (value.length() < 4) {
                        return null;
                    }
                    String price2 = value.substring(3);
                    String priceCurrency2 = value.substring(0, 3);
                    String priceIncrement3 = ai.substring(3);
                    price = price2;
                    priceCurrency = priceCurrency2;
                    priceIncrement = priceIncrement3;
                    uncommonAIs = uncommonAIs2;
                    break;
                default:
                    uncommonAIs = uncommonAIs2;
                    uncommonAIs.put(ai, value);
                    break;
            }
            uncommonAIs2 = uncommonAIs;
        }
        return new ExpandedProductParsedResult(rawText, productID, sscc, lotNumber, productionDate, packagingDate, bestBeforeDate, expirationDate, weight, weightType, weightIncrement, price, priceIncrement, priceCurrency, uncommonAIs2);
    }

    private static String findAIvalue(int i, String rawText) {
        char c = rawText.charAt(i);
        if (c != '(') {
            return null;
        }
        CharSequence rawTextAux = rawText.substring(i + 1);
        StringBuilder buf = new StringBuilder();
        for (int index = 0; index < rawTextAux.length(); index++) {
            char currentChar = rawTextAux.charAt(index);
            if (currentChar == ')') {
                return buf.toString();
            }
            if (currentChar < '0' || currentChar > '9') {
                return null;
            }
            buf.append(currentChar);
        }
        return buf.toString();
    }

    private static String findValue(int i, String rawText) {
        StringBuilder buf = new StringBuilder();
        String rawTextAux = rawText.substring(i);
        for (int index = 0; index < rawTextAux.length(); index++) {
            char c = rawTextAux.charAt(index);
            if (c == '(') {
                if (findAIvalue(index, rawTextAux) != null) {
                    break;
                }
                buf.append('(');
            } else {
                buf.append(c);
            }
        }
        return buf.toString();
    }
}
