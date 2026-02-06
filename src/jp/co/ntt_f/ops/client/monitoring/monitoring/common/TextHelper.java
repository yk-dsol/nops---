package jp.co.ntt_f.ops.client.monitoring.monitoring.common;

import java.text.SimpleDateFormat;
import java.util.Date;

import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.ntt_f.ops.common.constants.KeisokuTansiSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;

/**
 * <p>[概 要] 画面表示形式の文字列作成クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/xx/xx 初版。
 *            2006/12/20 v2_2-15 変更。
 *            2007/01/31 v2_2-15 変更。
 *            2008/01/29 v3_2-365 変更。</p>
 * <p>Copyright(c) 2005,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 * @author 2006/12/20 鄭林琳 v2_2-15 変更
 * @author 2007/01/31 中嶋善夫 v2_2-15 変更
 * @author 2008/01/29 方頴慧 v3_2-365 変更
 */
public final class TextHelper {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TextHelper.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * ツールチップに表示させる改行コードです。
     */
    private static final String BR = "<br>";

    /**
     * ツールチップに表示する項目（エリア名）です。
     */
    private static final String SITEN_NM = "エリア名：";

    /**
     * ツールチップに表示する項目（ビル読み仮名）です。
     */
    private static final String BILL_KNM = "ビル読み仮名　　：";

    /**
     * 警報確認一覧画面のツールチップに表示する項目（ビル読み仮名）です。
     */
    private static final String BILL_KNM_CONFIRMALARMLIST = "ビル読み仮名：";

    /**
     * ツールチップに表示させる項目（ビル資産管理会社）です。
     */
    private static final String BILL_SISNKAI_NM = "ビル資産管理会社：";

    /**
     * ツールチップに表示させる項目（設備資産管理事業所）です。
     */
    private static final String EQUIP_SISNJGSH_NM = "設備資産管理事業所：";

    /**
     * ツールチップに表示させる項目（ユニット台数）です。
     */
    private static final String UNIT_SU = "ユニット台数　　　：";
    // v3_2-365 追加開始
    /**
     * ツールチップに表示させる項目（特異情報有り）です。
     */
    private static final String TOKUI_INFO = "特異情報有り";
    // v3_2-365 追加終了
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private TextHelper() {
    }

    /**
     * <p>[概 要] 指定された Date を "yyyy/MM/dd HH:mm" パターンに編集した文字列から
     *            時の前ゼロは半角スペースに変換した文字列を作成しそれを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param date Date
     * @return MM/DD△HH:MM に編集した文字列
     */
    public static String formatDate(Date date) {

        if (date == null) {
            return "null";
        }
        SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd HH:mm");
        String stringDate = dateFormat.format(date);
        char[] charArray = stringDate.toCharArray();
        if (charArray[6] == '0') {
            charArray[6] = ' ';
        }
        return new String(charArray);
    }

    /**
     * <p>[概 要] 指定された Date を "MM/dd HH:mm:ss" パターンに編集した文字列から
     *            時の前ゼロは半角スペースに変換した文字列を作成しそれを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-15 追加</p>
     * @param date Date
     * @return MM/DD△HH:MM:SS に編集した文字列
     */
    public static String formatDate2(Date date) {

        if (date == null) {
            return "null";
        }
        SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd HH:mm:ss");
        String stringDate = dateFormat.format(date);
        char[] charArray = stringDate.toCharArray();
        if (charArray[6] == '0') {
            charArray[6] = ' ';
        }
        return new String(charArray);
    }

    /**
     * <p>[概 要] 指定された Date を "yyyy/MM/dd HH:mm:ss" パターンに編集した文字列から
     *            月日時の前ゼロは半角スペースに変換した文字列を作成しそれを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-15 追加</p>
     * @param date Date
     * @return yyyy/MM/dd△HH:mm:ss に編集した文字列
     */
    public static String formatDate3(Date date) {

        if (date == null) {
            return "null";
        }
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        String stringDate = dateFormat.format(date);

        char[] charArray = stringDate.toCharArray();
        // 月の"0"サプレス
        if (charArray[5] == '0') {
            charArray[5] = ' ';
        }
        // 日の"0"サプレス
        if (charArray[8] == '0') {
            charArray[8] = ' ';
        }
        // 時の"0"サプレス
        if (charArray[11] == '0') {
            charArray[11] = ' ';
        }
        return new String(charArray);
    }

    /**
     * <p>[概 要] 時間しきい値の編集を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keihoSibtCd 警報識別ＣＤ
     * @param sotiIfCd 装置Ｉ／Ｆ種別ＣＤ
     * @param setteisbtCd1 設定値識別ＣＤ１
     * @param tm1Value 時間しきい値１設定値
     * @param setteisbtCd2 設定値識別ＣＤ２
     * @param tm2Value 時間しきい値２設定値
     * @return 時間しきい値
     */
    public static String[] createTimeThrhld(
            int keihoSibtCd,
            int sotiIfCd,
            int setteisbtCd1,
            int tm1Value,
            int setteisbtCd2,
            int tm2Value) {

        MeasureValueUtil.MeasureValueParameters params = new MeasureValueUtil.MeasureValueParameters();

        // 計測単位名称
        params.setUnit("H");
        // 計測端子種別CD
        params.setKeisokutansisbtCd(KeisokuTansiSbtCdConstants.TIME);
        // 計測値エラーコード
        params.setMeasValueErrorCd(KeisokuErrCdConstants.NORMAL);

        // 警報識別CD
        params.setKeihoSibtCd(keihoSibtCd);
        // 設備I/F種別
        params.setEquipIFKind(sotiIfCd);
        // 設定値識別ＣＤ１
        params.setSetteisbtCd1(setteisbtCd1);
        // 時間しきい値1設定値
        params.setTm1Value(tm1Value);
        // 設定値識別ＣＤ２
        params.setSetteisbtCd2(setteisbtCd2);
        // 時間しきい値2設定値
        params.setTm2Value(tm2Value);

        return MeasureValueUtil.getDispMeasValue(params);
    }

    /**
     * <p>[概 要] 文字列がnullの場合、桁数分の「？」に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 入力値
     * @param length 文字列長
     * @return 変換後文字列
     */
    public static String nullToQuestion(String value, int length) {

        if (value == null) {
            return StringUtil.rightPadding(new String(), PaddingCharConstants.DOUBLE_QUEST, length);
        }
        return value;
    }

    /**
     * <p>[概 要] 県域・サービスセンタセルに表示させるツールチップテキストを作成し
     *            その文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param areaNm ブロック支店名
     * @return 県域・サービスセンタセルに表示させるツールチップテキスト
     */
    public static String createAreaToolTip(String areaNm) {

        StringBuffer toolTipText = new StringBuffer();

        toolTipText.append(ClientUtil.TOOL_TIP_HEAD_TEXT);

        toolTipText.append(SITEN_NM);
        if (areaNm != null) {
            toolTipText.append(areaNm);
        }

        toolTipText.append(ClientUtil.TOOL_TIP_FOOT_TEXT);

        return toolTipText.toString();
    }

    /**
     * <p>[概 要] ビルセルに表示させるツールチップテキストを作成し
     *            その文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billKnm ビル読み仮名
     * @return ビルセルに表示させるツールチップテキスト
     */
    public static String createBilToolTip(String billKnm) {

        StringBuffer toolTipText = new StringBuffer();

        toolTipText.append(ClientUtil.TOOL_TIP_HEAD_TEXT);

        toolTipText.append(BILL_KNM_CONFIRMALARMLIST);
        if (billKnm != null) {
            toolTipText.append(billKnm);
        }

        toolTipText.append(ClientUtil.TOOL_TIP_FOOT_TEXT);

        return toolTipText.toString();
    }

    /**
     * <p>[概 要] ビルセルに表示させるツールチップテキストを作成し
     *            その文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billKnm ビル読み仮名
     * @param sisnkaiNm 資産管理会社名
     * @return ビルセルに表示させるツールチップテキスト
     */
    public static String createBilToolTip(String billKnm, String sisnkaiNm) {

        StringBuffer toolTipText = new StringBuffer();

        toolTipText.append(ClientUtil.TOOL_TIP_HEAD_TEXT);

        toolTipText.append(BILL_KNM);
        if (billKnm != null) {
            toolTipText.append(billKnm);
        }

        toolTipText.append(BR);

        toolTipText.append(BILL_SISNKAI_NM);
        if (sisnkaiNm != null) {
            toolTipText.append(sisnkaiNm);
        }

        toolTipText.append(ClientUtil.TOOL_TIP_FOOT_TEXT);

        return toolTipText.toString();
    }

    /**
     * <p>[概 要] 設備・号器セルに表示させるツールチップテキストを作成し
     *            その文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sisnjgshNm 資産管理事業所名
     * @return 設備・号器セルに表示させるツールチップテキスト
     */
    public static String createEquipToolTipText(String sisnjgshNm) {

        return createEquipToolTipText(NullValueConstants.INT_NULL, sisnjgshNm);
    }

    /**
     * <p>[概 要] 設備・号器セルに表示させるツールチップテキストを作成し
     *            その文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param unitSu ユニット数
     * @param sisnjgshNm 資産管理事業所名
     * @return 設備・号器セルに表示させるツールチップテキスト
     */
    public static String createEquipToolTipText(int unitSu, String sisnjgshNm) {

        StringBuffer toolTipText = new StringBuffer();

        toolTipText.append(ClientUtil.TOOL_TIP_HEAD_TEXT);

        if (unitSu != NullValueConstants.INT_NULL) {
            toolTipText.append(UNIT_SU);
            toolTipText.append(unitSu);
            toolTipText.append(BR);
        }

        toolTipText.append(EQUIP_SISNJGSH_NM);
        if (sisnjgshNm != null) {
            toolTipText.append(sisnjgshNm);
        }

        toolTipText.append(ClientUtil.TOOL_TIP_FOOT_TEXT);

        return toolTipText.toString();
    }

    /**
     * <p>[概 要] 特異情報マークセルに表示させるツールチップテキストを作成し
     *            その文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v3_2-365 新規。</p>
     * @return 特異情報マークセルに表示させるツールチップテキスト
     */
    public static String createTokuiInfoToolTipText() {

        StringBuffer toolTipText = new StringBuffer();
        toolTipText.append(ClientUtil.TOOL_TIP_HEAD_TEXT);
        toolTipText.append(TOKUI_INFO);
        toolTipText.append(ClientUtil.TOOL_TIP_FOOT_TEXT);

        return toolTipText.toString();
    }
}

/*
 * $Log: TextHelper.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
