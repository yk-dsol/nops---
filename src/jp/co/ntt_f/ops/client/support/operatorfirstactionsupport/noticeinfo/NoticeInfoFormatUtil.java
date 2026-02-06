package jp.co.ntt_f.ops.client.support.operatorfirstactionsupport.noticeinfo;

import java.text.SimpleDateFormat;
import java.util.Date;

import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] アラーム通知画面表示形式の文字列作成ユーティリティクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2008/01/23 v3_2-35 新規</p>
 * <p>Copyright(c) 2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2008/01/23 方 頴慧 初版
 */
final class NoticeInfoFormatUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: NoticeInfoFormatUtil.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private NoticeInfoFormatUtil() {
    }

    /**
     * <p>[概 要] 日付変換を返すです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param date 日付
     * @return 99/99 Z9:99変換後形式を返す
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
     * <p>[概 要] ビルセルに表示させるツールチップテキストを作成し
     *            その文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billNm ビル名称
     * @param billKnm ビル読み仮名
     * @param sisnkaiNm 資産管理会社名
     * @return ビルセルに表示させるツールチップテキスト
     */
    public static String createBillToolTip(String billNm, String billKnm, String sisnkaiNm) {

        StringBuffer toolTipText = new StringBuffer();

        toolTipText.append(ClientUtil.TOOL_TIP_HEAD_TEXT);

        toolTipText.append(billNm);
        toolTipText.append(" ");
        toolTipText.append(" (");
        toolTipText.append(billKnm);
        toolTipText.append(") ");
        toolTipText.append(" ");
        toolTipText.append(sisnkaiNm);

        toolTipText.append(ClientUtil.TOOL_TIP_FOOT_TEXT);

        return toolTipText.toString();
    }

    /**
     * <p>[概 要] 設備セルに表示させるツールチップテキストを作成し
     *            その文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sotiSisnkaiNm ツールチップ文字列
     * @return セルに表示させるツールチップテキスト
     */
    public  static String createEquipToolTip(String sotiSisnkaiNm) {

        StringBuffer toolTipText = new StringBuffer();

        toolTipText.append(ClientUtil.TOOL_TIP_HEAD_TEXT);
        toolTipText.append("資産管理会社：");
        toolTipText.append(sotiSisnkaiNm);
        toolTipText.append(ClientUtil.TOOL_TIP_FOOT_TEXT);

        return toolTipText.toString();
    }

    /**
     * <p>[概 要] ツールチップテキストを作成しその文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param toolTip ツールチップ文字列
     * @return セルに表示させるツールチップテキスト
     */
    public  static String createToolTip(String toolTip) {

        StringBuffer toolTipText = new StringBuffer();

        toolTipText.append(ClientUtil.TOOL_TIP_HEAD_TEXT);

        if (toolTip != null) {
            toolTipText.append(toolTip);
        }

        toolTipText.append(ClientUtil.TOOL_TIP_FOOT_TEXT);

        return toolTipText.toString();
    }

    /**
     * <p>[概 要] 比較用号器を変換する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param goki String号器
     * @return　int　整数号器
     */
    public static int compareFormat(String goki) {

        if (goki == null || goki.equals("????")) {

            // "????"or null場合INT_NULLを返す
            return NullValueConstants.INT_NULL;

        } else {
            // 整数を返す
            return Integer.parseInt(goki);
        }
    }
}

/*
 * $Log: NoticeInfoFormatUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
