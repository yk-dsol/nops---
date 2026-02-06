package jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.equipstatcompare;

import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;

import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatcompare.EquipInfoGetRsltBO;


/**
 * <p>[概 要] 画面表示形式の文字列作成補助です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/15 伊藤正顕 CWK2-0121 FC 対応</p>
 * <p>[履 歴] 2006/07/05 伊藤正顕 CWK2-0070 PT2 対応</p>
 * <p>[履 歴] 2007/01/16 v2_2-15 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 * @author 2006/05/15 伊藤正顕 CWK2-0121 FC 故障改修
 * @author 2006/07/05 伊藤正顕 CWK2-0070 PT2 故障改修
 * @author 2007/01/16 服部 俊平 v2_2-15 変更
 */
final class TextHelper {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TextHelper.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * スラッシュです。
     */
    private static final char SLASH = '/';

    /**
     * コロンです。
     */
    private static final char COLON = ':';

    /**
     * ドットです。
     */
    private static final char DOT = '.';

    /**
     * スペースです。
     */
    private static final String SPACE = " ";

    /**
     * －（ハイフン）です。
     */
    private static final String HYPHEN_ZEN = "－";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private TextHelper() {
    }

    /**
     * <p>[概 要] 設備・号器コンボボックスに表示させるテキストを作成し
     *            その文字列を返します。</p>
     * <p>[詳 細] 監視装置名称(共有) + " " + 監視装置名称(固有) + " " + 号器に編集します。
     * また、号器は63バイト目の ZZZ9 に編集します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEquipInfoGetRsltBO 従属診断情報
     * @return 設備・号器コンボボックスに表示させるテキスト
     */
    static String createEquipGokiText(
                EquipInfoGetRsltBO newEquipInfoGetRsltBO) {

        StringBuffer equip = new StringBuffer();

        if (newEquipInfoGetRsltBO == null) {
            return "";
        }

        if (newEquipInfoGetRsltBO.getSotiCnm() != null) {
            equip.append(newEquipInfoGetRsltBO.getSotiCnm());
        }
        equip.append(" ");
        if (newEquipInfoGetRsltBO.getSotiKnm() != null
                && !newEquipInfoGetRsltBO.getSotiKnm().equals(HYPHEN_ZEN)) {
            equip.append(newEquipInfoGetRsltBO.getSotiKnm());
        }

        equip.append(" ");

        String goki;
        if (newEquipInfoGetRsltBO.getGoki() != NullValueConstants.INT_NULL) {

            goki = String.valueOf(newEquipInfoGetRsltBO.getGoki());
        } else {

            goki = "";
        }

        return StringUtil.rightPadding(equip.toString(), " ", 62)
                        + StringUtil.leftPadding(goki, " ", 4);
    }


    /**
     * <p>[概 要] ビルテキストフィールドに表示させるツールチップテキストを作成し
     *            その文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billKnm ビル読み仮名
     * @param sisnkaiNm 資産管理会社（ビル）
     * @return ビルテキストフィールドに表示させるツールチップテキスト
     */
    static String createBillToolTipText(String billKnm, String sisnkaiNm) {

        StringBuffer tooltipText = new StringBuffer();

        tooltipText.append(ClientUtil.TOOL_TIP_HEAD_TEXT);

        tooltipText.append("ビル読み仮名　　：");

        if (billKnm != null) {
            tooltipText.append(billKnm);
        } else {
            tooltipText.append("－");
        }
        tooltipText.append("<br>");
        tooltipText.append("ビル資産管理会社：");

        if (sisnkaiNm != null) {
            tooltipText.append(sisnkaiNm);
        }

        tooltipText.append(ClientUtil.TOOL_TIP_FOOT_TEXT);

        return tooltipText.toString();
    }


    /**
     * <p>[概 要] 設備・号器セルに表示させるツールチップテキストを作成し
     *            その文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sisnkaiNm 資産管理会社名
     * @param sisnjgshNm 資産管理事業所名
     * @return 設備・号器セルに表示させるツールチップテキスト
     */
    static String createEquipToolTipText(String sisnkaiNm, String sisnjgshNm) {

        StringBuffer tooltipText = new StringBuffer();

        tooltipText.append(ClientUtil.TOOL_TIP_HEAD_TEXT);

        tooltipText.append("設備資産管理会社　：");

        if (sisnkaiNm != null) {
            tooltipText.append(sisnkaiNm);
        }
        tooltipText.append("<br>");
        tooltipText.append("設備資産管理事業所：");

        if (sisnjgshNm != null) {
            tooltipText.append(sisnjgshNm);
        }

        tooltipText.append(ClientUtil.TOOL_TIP_FOOT_TEXT);

        return tooltipText.toString();
    }


    /**
     * <p>[概 要] スプレッドシートに表示させる設備状態のタイトルを作成し
     *            その文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param kirokuMdt 記録日時
     * @return スプレッドシートに表示させる設備状態のタイトル
     */
    static String createKirokuMdtText(String kirokuMdt) {

        if (kirokuMdt == null) {
            return null;
        }

        StringBuffer date = new StringBuffer(kirokuMdt);

        // 記録日時のフォーマットチェックを行う
        // 'YYYY/MM/DD HH:mm' の形式でなかったら体裁を整える
        if (!isYMD(kirokuMdt)) {
            date.insert(4, SLASH);
            date.insert(7, SLASH);
            date.insert(10, SPACE);
            date.insert(13, COLON);
        }

        if (date.charAt(5) == '0') {
            date.replace(5, 6, SPACE);
        }
        if (date.charAt(8) == '0') {
            date.replace(8, 9, SPACE);
        }
        if (date.charAt(11) == '0') {
            date.replace(11, 12, SPACE);
        }

        return date.toString();
    }
    
    
    /**
     * <p>[概 要] スプレッドシートに表示させる警報発生日時を作成し
     *            その文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/01/16 v2_2-15 追加</p>
     * @param keihouMdt 警報発生日時
     * @return スプレッドシートに表示させる警報発生日時
     */
    static String createKeihouMdtText(String keihouMdt) {

        if (keihouMdt == null) {
            return null;
        }

        int length = keihouMdt.length();
        
        if (length == 19) {
            // 'YYYY/MM/DD HH:mm:ss' 形式の場合、月、日、時の前ゼロは半角スペースに変換
            char[] chrKeihouMdt = keihouMdt.toCharArray();
            if (chrKeihouMdt[5] == '0') {
                chrKeihouMdt[5] = ' ';
            }
            if (chrKeihouMdt[8] == '0') {
                chrKeihouMdt[8] = ' ';
            }
            if (chrKeihouMdt[11] == '0') {
                chrKeihouMdt[11] = ' ';
            }
            return new String(chrKeihouMdt);
        } else if (length == 16) {
            // 'YYYY/MM/DD HH:mm' 形式の場合、記録日時と同様の書式編集を行う
            return createKirokuMdtText(keihouMdt);
        } else {
            return keihouMdt;
        }
    }


    /**
     * <p>[概 要] 引数の極性と設定値をあわせた文字列を編集し
     *            その文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pol 極性
     * @param setupVal 設定値
     * @return 数値４．３出力形式の文字列
     */
    static String formatNum43(String pol, BigDecimal setupVal) {

        // 小数第４桁以下を切り捨てた値を取得し編集して返却
        return StringUtil.ltrim(nullToEmpty(pol)
                + setupVal.setScale(3, BigDecimal.ROUND_DOWN).toString());

    }


    /**
     * <p>[概 要] 引数の極性と設定値をあわせた文字列を編集し
     *            その文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pol 極性
     * @param setupVal 設定値
     * @return 数値８桁出力形式の文字列
     */
    static String formatNum8(String pol, BigDecimal setupVal) {

        // 小数点以下を切り捨てた値を取得
        String val = StringUtil.ltrim(nullToEmpty(pol) + setupVal.toString());

        if (val.length() < 9) {
            return val;
        } else {
            int comma = val.indexOf('.');
            if (comma == 7) {
                return val.substring(0, 7);
            } else {
                return val.substring(0, 8);
            }
        }
    }


    /**
     * <p>[概 要] 設定値からZZH:MIの形に編集し、その文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pol 極性
     * @param setupVal 設定値
     * @return 時間出力形式の文字列
     */
    //CWK2-0070PT2 修正開始
    //static String formatTimeAlarm(BigDecimal setupVal) {
    static String formatTimeAlarm(String pol, BigDecimal setupVal) {
    //CWK2-0070PT2 修正終了
        DecimalFormat df = new DecimalFormat("00");

        // 小数点以下を切り捨てた値を取得
        long val = setupVal.setScale(0, BigDecimal.ROUND_DOWN).longValue();

        String hh = String.valueOf((int) Math.abs(val) / 60);
        String mi = df.format((int) Math.abs(val) % 60);
        //CWK2-0070PT2 修正開始
        //return new String((setupVal.signum() < 0 ? "-" : "") + hh + COLON + mi);
        return new String(StringUtil.ltrim(nullToEmpty(pol) +  hh + COLON + mi));
        //CWK2-0070PT2 修正終了
    }


    /**
     * <p>[概 要] 設定値からZZH:MIの形に編集し、その文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0121FC 故障対応により削除。</p>
     * @param setupVal 設定値
     * @return 時間出力形式の文字列
     */
//    static String formatTimeMeas(BigDecimal setupVal) {
//
//        DecimalFormat df = new DecimalFormat("0.00");
//
//        // 小数第 2 位以下を切り捨てた値を取得
//        String val = df.format(setupVal.setScale(2, BigDecimal.ROUND_DOWN));
//
//        return new String(val.replace(DOT, COLON));
//    }


    /**
     * <p>[概 要] 運転可能時間をZZ9時間99分の形に編集し、その文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param val 運転可能時間
     * @return 時間出力形式の文字列
     */
    static String formatTime(int val) {

        DecimalFormat df = new DecimalFormat("00");

        String hh = String.valueOf(val / 60);
        String mi = df.format(val % 60);

        return new String(hh + "時間" + mi + "分");
    }


    /**
     * <p>[概 要] 文字列が、YYYY/MM/DD HH:mm形式の日付として認識できるかをチェックします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dateStr チェックする文字列
     * @return チェック結果
     */
    private static boolean isYMD(String dateStr) {

        //  デフォルトのロケールに対しデフォルトの日付フォーマッタを入手
        SimpleDateFormat df = (SimpleDateFormat)DateFormat.getDateInstance();

        //  日時フォーマットを設定
        df.applyPattern("yyyy/MM/dd HH:mm");

        //  日付の解析を始める
        ParsePosition  pos = new ParsePosition(0);
        try {
            //  dateStr を date 型に変換
            java.util.Date ymd = df.parse(dateStr, pos);
            //  解析できたか？
            if (ymd != null) {
                return true;
            }
        } catch (Exception e) {
        }
        //  parse()に失敗した、例外が発生した場合
        return false;
    }


    /**
     * <p>[概 要] nullを空文字に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param st String 文字列
     * @return 変換後文字列
     */
    static String nullToEmpty(String st) {

        if (st == null) {
            return "";
        }
        return st;
    }
}

/*
 * $Log: TextHelper.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
