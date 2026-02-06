package jp.co.ntt_f.ops.client.support.eventhistory.common;

import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.support.common.SComFomatter;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorydisp.eventhistorydisp.EventHistoryDispAlarmCL;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoDtSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.KyoyuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchDataBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] イベント履歴表示用のフォーマットクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/04/05 CWK2-0066SI4 対応。
 *            2006/05/01 CWK2-0141FC  対応。
 *            2006/05/10 CWK2-0040SI4 対応。
 *            2006/07/27 CWK2-0024MA  対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * @author 千葉 哲也 初版
 * @author 2006/04/05 千葉 哲也 CWK2-0066SI4 バグ修正
 * @author 2006/05/01 山口 優   CWK2-0141FC  対応
 * @author 2006/05/10 千葉 哲也 CWK2-0040SI4 診断情報修正に伴いソートキー設定部分修正
 * @author 2006/05/10 森 照寿   CWK2-0040SI4 バグ修正
 * @author 2006/07/27 山口 優   CWK2-0024MA  温度値表示編集メソッドの追加
 */
public class EventHistoryDispFormat {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EventHistoryDispFormat.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(EventHistoryDispAlarmCL.class);

    /**
     * 定数「-（半角）」です。
     */
    public static final String STR_NULL_HALF = "-";

    /**
     * 定数「－」です。
     */
    public static final String STR_NULL = "－";

    /**
     * 定数「?」です。
     */
    public static final String STR_NO_DATA_HALF = "?";

    /**
     * 定数「？」です。
     */
    public static final String STR_NO_DATA = "？";

    /**
     * 定数０です。
     */
    public static final int ZERO = 0;

    // CWK2-0040SI4 追加開始
    /**
     * 定数｢ ｣（全角スペース）です。
     */
    public static final String EM_SPACE = "　";
    // CWK2-0040SI4 追加終了

    /**
     * 有無の表示項目です。
     */
    public static final String[] SONZAI_STR = {STR_NULL, "有り"};

    /**
     * 診断情報表示用です。
     */
    public static final String[] SINDAN_STR = {STR_NULL, "●"};

    /**
     * 発生・復旧フラグの表示項目です。
     */
    public static final String[] HE_HU_FLG_STR = {"復旧", "発生"};

    // CWK2-0141FC 修正開始
//    /**
//     * 試験中フラグの表示項目です。
//     */
//    public static final String[] SIKEN_FLG_STR = {"未試験", "試験中"};
    /**
     * 試験中フラグの表示項目です。
     */
    public static final String[] SIKEN_FLG_STR = {STR_NULL, "試験中"};
    // CWK2-0141FC 修正終了

    /**
     * 遠隔試験中フラグの表示項目です。
     */
    public static final String[] ENK_SIKEN_FLG_STR = {"試験未実施", "試験実施中"};

    // CWK2-0141FC 修正開始
//    /**
//     * 新設中フラグの表示項目です。
//     */
//    public static final String[] SINSETU_FLG_STR = {"無し", "有り"};
    /**
     * 新設中フラグの表示項目です。
     */
    public static final String[] SINSETU_FLG_STR = {STR_NULL, "新設中"};
    // CWK2-0141FC 修正終了

    /**
     * マスク中フラグの表示項目です。
     */
    public static final String[] MASK_FLG_STR = {"通常", "マスク中"};

    /**
     * 停電マスク中フラグの表示項目です。
     */
    public static final String[] TIDEN_MASK_FLG_STR = {"通常", "マスク中"};

    /**
     * 放電マスク中フラグの表示項目です。
     */
    public static final String[] HOUDEN_MASK_FLG_STR = {"通常", "マスク中"};

    /**
     * 警報マスク設定の表示項目です。
     */
    public static final String[] KEIHO_MASK_STR = {"対象外", "対象", "中断する", "中断"};

    /**
     * 停電マスク設定の表示項目です。
     */
    public static final String[] TIDEN_MASK_STR = {"対象外", "対象", "解除する"};

    /**
     * エンジンの表示項目です。
     */
    public static final String[] ENGINE_FLG_STR = {"無", "有", "有（共有）", "無（共有）"};

    /**
     * 1行の最大文字数です。
     */
    public static final int MAX_ROW_STR_LEN = 130;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private EventHistoryDispFormat() { }

    /**
     * <p>[概 要] 名称の置き換え処理(「－」)をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param val 名称
     * @return 置き換えた文字列
     */
    public static String replaceFullHyphen(String val) {
        // 返却値です。
        StringBuffer result = new StringBuffer();

        // 名称がNULLの場合、「－（全角）」に置き換えます。
        if (val == null || val.equals("")) {
            result.append(STR_NULL);
        // 名称が？の場合、「－（全角）」に置き換えます。
        } else if (val.equals(STR_NO_DATA)) {
            result.append(STR_NULL);
        // その他の場合はそのまま設定します。
        } else {
            result.append(val);
        }
        return result.toString();
    }

    /**
     * <p>[概 要] 名称の置き換え処理(「？」 or 「－」)をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param val 名称
     * @param len 長さ
     * @return 置き換えた文字列
     */
    public static String replaceFull(String val, int len) {
        // 返却値です。
        StringBuffer result = new StringBuffer();

        // 名称がNULLの場合、「－（全角）」に置き換えます。
        if (val == null || val.equals("")) {
            result.append(STR_NULL);
        // 名称が「？」の場合、桁数分「？」に置き換えます。
        } else if (val.equals(STR_NO_DATA)) {
            for (int i = 0; i < len; i++) {
                result.append(STR_NO_DATA);
            }
        // その他の場合はそのまま設定します。
        } else {
            result.append(val);
        }
        return result.toString();
    }

    /**
     * <p>[概 要] 名称の置き換え処理(「？」 or 「-」)をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param val 名称
     * @param len 長さ
     * @return 置き換えた文字列
     */
    public static String replaceHalf(String val, int len) {
        // 返却値です。
        StringBuffer result = new StringBuffer();

        // 名称がNULLの場合、「-（半角）」に置き換えます。
        if (val == null || val.equals("")) {
            result.append(STR_NULL_HALF);
        // 名称が「？」の場合、桁数分「？」に置き換えます。
        } else if (val.equals(STR_NO_DATA)) {
            for (int i = 0; i < len; i++) {
                result.append(STR_NO_DATA_HALF);
            }
            // 名称が「－」の場合、「-（半角）」に置き換えます。
        } else if (val.equals(STR_NULL)) {
            result.append(STR_NULL_HALF);
        // その他の場合はそのまま設定します。
        } else {
            result.append(val);
        }
        return result.toString();
    }

    /**
     * <p>[概 要] イベント日付を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param tsVal 変換する日付
     * @param keihodtSbt 警報日時種別
     * @return 書式変換後の日付文字列 （yyyy/MM/dd）
     */
    public static String getEventDate(Timestamp tsVal, int keihodtSbt) {
        // 返却値です。
        StringBuffer result = new StringBuffer();

        // 日付がNULLの場合は半角ハイフンをセットします。
        if (tsVal == null) {
            result.append(STR_NULL_HALF);
        } else {
            // 整形します。
            DateFormat df = new SimpleDateFormat("yyyy/MM/dd");
            // 警報日時識別が（０:初期情報)の場合、括弧をつける
            if (keihodtSbt == KeihoDtSbtFlgConstants.INIT_INFO) {
                result.append("(").append(df.format(tsVal)).append(")");
            } else {
                result.append(df.format(tsVal));
            }
        }
        return result.toString();
    }

    /**
     * <p>[概 要] イベント時間を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param tsVal 変換する日付
     * @param keihodtSbt 警報日時種別
     * @return 書式変換後の日付文字列 （HH:mm:ss）
     */
    public static String getEventTime(Timestamp tsVal, int keihodtSbt) {
        // 返却値です。
        StringBuffer result = new StringBuffer();

        // 日付がNULLの場合は半角ハイフンをセットします。
        if (tsVal == null) {
            result.append(STR_NULL_HALF);
        } else {
            // 整形します。
            DateFormat df = new SimpleDateFormat("HH:mm:ss");
            // 警報日時識別が（０:初期情報)の場合、括弧をつける
            if (keihodtSbt == KeihoDtSbtFlgConstants.INIT_INFO) {
                result.append("(").append(df.format(tsVal)).append(")");
            } else {
                result.append(df.format(tsVal));
            }
        }
        return result.toString();
    }

    /**
     * <p>[概 要] 発生日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param tsVal 変換する日付
     * @param keihodtSbt 警報日時種別
     * @return 書式変換後の日付文字列 （yyyy/MM/dd HH:mm:ss）
     */
    public static String getHatuDate(Timestamp tsVal, int keihodtSbt) {
        // 返却値です。
        StringBuffer result = new StringBuffer();

        // 日付がNULLの場合は半角ハイフンをセットします。
        if (tsVal == null) {
            result.append(STR_NULL_HALF);
        } else {
            // 整形します。
            DateFormat df = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
            // 警報日時識別が（０:初期情報)の場合、括弧をつける
            if (keihodtSbt == KeihoDtSbtFlgConstants.INIT_INFO) {
                result.append("(").append(df.format(tsVal)).append(")");
            } else {
                result.append(df.format(tsVal));
            }
        }
        return result.toString();
    }

    /**
     * <p>[概 要] 復旧日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param tsVal 変換する日付
     * @param keihodtSbt 警報日時種別
     * @return 書式変換後の日付文字列 （yyyy/MM/dd HH:mm:ss）
     */
    public static String getHukuDate(Timestamp tsVal, int keihodtSbt) {
        // 返却値です。
        StringBuffer result = new StringBuffer();

        // 日付がNULLの場合は半角ハイフンをセットします。
        if (tsVal == null) {
            result.append(STR_NULL_HALF);
        } else {
            // 整形します。
            DateFormat df = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
            // 警報日時識別が（０:初期情報)の場合、括弧をつける
            if (keihodtSbt == KeihoDtSbtFlgConstants.INIT_INFO) {
                result.append("(").append(df.format(tsVal)).append(")");
            } else {
                result.append(df.format(tsVal));
            }
        }
        return result.toString();
    }

    /**
     * <p>[概 要] 診断情報１の編集をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param shindan1 診断情報
     * @return 編集結果 0:－, 1:有り
     */
    public static String checkShindan1(Object shindan1) {
        String result = "";
        if (shindan1 == null || ((ArrayList)shindan1).size() < 1) {
            // 無し
            result = SONZAI_STR[0];
        } else {
            // 有り
            result = SONZAI_STR[1];
        }
        return result;
    }

    /**
     * <p>[概 要] 診断情報の編集をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param shindan 診断情報
     * @return 編集結果 0:－, 1:有り
     */
    public static String checkShindanDisp(String shindan) {
        String result = "";
        if (shindan == null || shindan.equals("")) {
            // －
            result = SINDAN_STR[0];
        } else {
            // ●
            result = SINDAN_STR[1];
        }
        return result;
    }
    /**
     * <p>[概 要] 診断情報の編集をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param shindan 診断情報
     * @return 編集結果 0:－, 1:有り
     */
    public static String checkShindanInfo(String shindan) {
        String result = "";
        if (shindan == null || shindan.equals("")) {
            // －
            result = SONZAI_STR[0];
        } else {
            // 有り
            result = SONZAI_STR[1];
        }
        return result;
    }

    /**
     * <p>[概 要] 警報測定値グループの編集をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keisokuGid 警報測定値グループＩＤ
     * @return 編集結果 0:－, 1:有り
     */
    public static String checkKeisokuGID(long keisokuGid) {
        String result = "";
        if (keisokuGid == NullValueConstants.LONG_NULL) {
            // －
            result = SONZAI_STR[0];
        } else {
            // 有り
            result = SONZAI_STR[1];
        }
        return result;
    }

    /**
     * <p>[概 要] 診断グループ識別の編集をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param shindanG 診断グループ識別
     * @return 編集結果 0:－, 1:有り
     */
    public static String checkShindanG(String shindanG) {
        String result = "";
        if (shindanG == null || shindanG.equals("")) {
            // －
            result = SONZAI_STR[0];
        } else {
            // 有り
            result = SONZAI_STR[1];
        }
        return result;
    }


    /**
     * <p>[概 要] int型のnullを0に置き換えます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param intVal 確認する数値
     * @return 置き換え後の値
     */
    public static int replaceZero(int intVal) {
        int result = 0;

        if (intVal == NullValueConstants.INT_NULL) {
            result = ZERO;
        } else {
            result = intVal;
        }
        return result;
    }

    /**
     * <p>[概 要] int型のnullを「-（半角）」に置き換えます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param val 確認する数値
     * @return 置き換え後の値
     */
    public static String replaceInt(int val) {
        // 返却値です。
        StringBuffer result = new StringBuffer();

        // valがNULLの場合、「-（半角）」に置き換えます。
        if (val == NullValueConstants.INT_NULL) {
            result.append(STR_NULL_HALF);
        // その他の場合はそのまま設定します。
        } else {
            result.append(String.valueOf(val));
        }
        return result.toString();
    }

    /**
     * <p>[概 要] int型のnullを「-」に置き換えます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param val 確認する数値
     * @param len 長さ
     * @return 置き換え後の値
     */
    public static String replaceInt(int val, int len) {
        // 返却値です。
        StringBuffer result = new StringBuffer();

        // valがNULLの場合、「-（半角）」に置き換えます。
        if (val == NullValueConstants.INT_NULL) {
            result.append(STR_NULL_HALF);
        // その他の場合はそのまま設定します。
        } else {
            result.append(String.valueOf(val));
        }
        return result.toString();
    }

    /**
     * <p>[概 要] フラグのnullを「－」に置き換えます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param flg フラグ
     * @param val フラグを変換した文字
     * @param len 長さ
     * @return 置き換え後の値
     */
    public static String replaceFlg(int flg, String val, int len) {
        // 返却値です。
        StringBuffer result = new StringBuffer();

        // フラグの値がNULLの場合、「－（全角）」に置き換えます。
        if (flg == NullValueConstants.INT_NULL) {
            result.append(STR_NULL);
        // フラグの値がセットされていて、文字がNULLの場合、桁数分「？」に置き換えます。
        } else if (flg != NullValueConstants.INT_NULL && val == null || val.equals("")) {
            for (int i = 0; i < len; i++) {
                result.append(STR_NO_DATA);
            }
        // その他の場合はそのまま設定します。
        } else {
            result.append(val);
        }
        return result.toString();
    }

    /**
     * <p>[概 要] 対応装置名称の項目表示です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param val 名称
     * @param eventLCd イベント大区分
     * @param eventMCd イベント中区分
     * @return 置き換えた文字列
     */
    public static String repTaiouSot(String val, int eventLCd, int eventMCd) {
        // 返却値です。
        StringBuffer result = new StringBuffer();
        // 固定長です。
        int len = 40;
        // 名称が登録されていてコードがない場合の処理です。
        if (val == null || val.equals("")) {
            // 警報、対応基本、対応履歴、アラーム通知の場合は、
            // ？で置き換えします。
            if (eventLCd == EventHistorySrchDataBO.L_CD_KEIHO
                 || eventMCd == EventHistorySrchDataBO.M_CD_KIHON
                 || eventMCd == EventHistorySrchDataBO.M_CD_RIREKI
                 || eventMCd == EventHistorySrchDataBO.M_CD_ALARM) {
                result.append(STR_NULL);
            } else {
                result.append(STR_NULL);
            }
        } else if (val.equals(STR_NO_DATA)) {
            for (int i = 0; i < len; i++) {
                result.append(STR_NO_DATA);
            }
        // その他の場合はそのまま設定します。
        } else {
            result.append(val);
        }
        return result.toString();
    }

    /**
     * <p>[概 要] 置き換え処理(ビル仮名)をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param val 名称
     * @param eventMCd イベント中区分
     * @return 置き換えた文字列
     */
    public static String repBillKnm(String val, int eventMCd) {
        // 返却値です。
        StringBuffer result = new StringBuffer();
        // 固定長です。
        int len = 30;

        // 名称がNULLの場合、「－（全角）」に置き換えます。
        if (val == null || val.equals("")) {
            if (eventMCd == EventHistorySrchDataBO.M_CD_KINOU) {
                result.append(STR_NULL);
            } else {
                result.append(STR_NULL);
            }
        // 名称が「？」の場合、桁数分「？」に置き換えます。
        } else if (val.equals(STR_NO_DATA)) {
            for (int i = 0; i < len; i++) {
                result.append(STR_NO_DATA);
            }
        // その他の場合はそのまま設定します。
        } else {
            result.append(val);
        }
        return result.toString();
    }

    /**
     * <p>[概 要] ビル名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param blrankNm ビルランク
     * @param billNm ビル名称
     * @param len 長さ
     * @return ビル名称
     */
    public static String getDispBillNm(String blrankNm, String billNm, int len) {
        // 返却文字列です。
        StringBuffer result = new StringBuffer();

        // ビルランク名称です。
        if (blrankNm != null) {
            result.append(blrankNm);
        }

        // ビル名称がNULLの場合、「－（全角）」に置き換えます。
        if (billNm == null || billNm.equals("")) {
            result.append(STR_NULL);
        // ビル名称が「？」の場合、桁数分「？」に置き換えます。
        } else if (billNm.equals(STR_NO_DATA)) {
            for (int i = 0; i < len; i++) {
                result.append(STR_NO_DATA);
            }
        // その他の場合はそのまま設定します。
        } else {
            // CWK2-0040SI4 追加開始
            if ((blrankNm == null || blrankNm.equals("")) && !STR_NULL.equals(billNm)) {
                result.append(EM_SPACE);
            }
            // CWK2-0040SI4 追加終了
            result.append(billNm);
        }

        return result.toString();
    }

    /**
     * <p>[概 要] ビル履歴ＩＤよりビルランクの表示を調整します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billRid ビル履歴ＩＤ
     * @param billTaNm ビル名称（混在）
     * @param billNm ビル名称
     * @param blrankNm ビルランク名称
     * @param len 長さ
     * @return ビル名称
     */
    public static String getDispBillLank(long billRid, String billTaNm, String billNm, String blrankNm, int len) {

        // 返却文字列です。
        StringBuffer result = new StringBuffer();

        // 履歴ＩＤの存在確認
        if (billRid == NullValueConstants.LONG_NULL) {
            if (billTaNm == null || billTaNm.equals("")) {
                result.append(STR_NULL);
            } else if (billNm.equals(STR_NO_DATA)) {
                for (int i = 0; i < len; i++) {
                    result.append(STR_NO_DATA);
                }
            } else {
                // CWK2-0040SI4 追加開始
                result.append(EM_SPACE);
                // CWK2-0040SI4 追加終了
                result.append(billTaNm);
            }
        } else {
            // CWK2-0040SI4 削除開始
            //result.append(blrankNm);
            // CWK2-0040SI4 削除終了
            if (billNm == null || billNm.equals("")) {
                result.append(STR_NULL);
            } else if (billNm.equals(STR_NO_DATA)) {
                for (int i = 0; i < len; i++) {
                    result.append(STR_NO_DATA);
                }
            } else {
                // CWK2-0040SI4 追加開始
                result.append(blrankNm);
                // CWK2-0040SI4 追加終了
                result.append(billNm);
            }
        }
        return result.toString();

    }

    /**
     * <p>[概 要] 装置を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param kyoyuFlg 共有フラグ
     * @return 表示文字列
     */
    public static String getDispKyoyuFlg(int kyoyuFlg) {
        String result = null;
        // 共有フラグが１の場合、(共有)を表示します。
        if (kyoyuFlg == KyoyuFlgConstants.EXIST) {
            result = "(共有)";
        } else {
            result = "";
        }
        return result;
    }

    /**
     * <p>[概 要] 日付のnullを変換処理です。空に置き換えます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param tsVal 確認する数値
     * @return 置き換え後の値
     */
    public static String getDateFormat(Timestamp tsVal) {
        // 返却値です。
        StringBuffer result = new StringBuffer();

        if (tsVal == null) {
            result.append(STR_NULL_HALF);
        } else {
            // 整形します。
            DateFormat df = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
            result.append(df.format(tsVal));
        }
        return result.toString();
    }

    /**
     * <p>[概 要] 装置を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sotNm2 監視装置名称(個別)
     * @param goki 号器
     * @param sotilen 装置の長さ
     * @return 出力装置名称
     */
    public static String getDispSetsubiNm(String sotNm2, int goki, int sotilen) {
        // 返却文字列です。
        StringBuffer result = new StringBuffer();
        // 設備・号器
        result.append(SComFomatter.padding(replaceFull(sotNm2, 30), sotilen, " ", true));

        // 設備がNULL以外の場合、号器を付加します。
        if (sotNm2 != null && !sotNm2.equals("")) {
            result.append("　　　").append(SComFomatter.padding(replaceInt(goki, 4), 4, " ", false));
        }

        return result.toString();
    }

    /**
     * <p>[概 要] 設備状態を取得します。</p>
     * <p>[詳 細] 警報一覧の設備状態に表示する書式です。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sikenFlg 装置試験中フラグ
     * @param sinsetuFlg 新設中モードフラグ
     * @return 表示用設備状態
     */
    public static String getDispSetsubijyotaiNm(int sikenFlg, int sinsetuFlg) {
        // 返却文字列です。
        StringBuffer result = new StringBuffer();

        // 装置試験中フラグ
        result.append(replaceFlg(sikenFlg, getConstValue(SIKEN_FLG_STR, replaceZero(sikenFlg)), 3))
                .append("　")
                .append(replaceFlg(sinsetuFlg, getConstValue(SINSETU_FLG_STR, replaceZero(sinsetuFlg)), 3));

        return result.toString();
    }

    /**
     * <p>[概 要] 定数を取得する場合のラッパメソッドです。</p>
     * <p>[詳 細] 配列の定数を安全に使用するためのメソッドです。</p>
     * <p>[備 考] 配列内に対応する値が存在しない場合は、空文字("")を返します。</p>
     * @param cnVal 対象の定数
     * @param objVal 定数
     * @return 置き換え後の値
     */
    public static String getConstValue(String[] cnVal, int objVal) {
        // 定数の範囲を超えた値の場合
        if (cnVal.length <= objVal || objVal < 0) {
            if (MHH.isDebug()) {
                MHH.debug("宣言された定数の範囲を超えたデータです。"
                    + "定数内容［" + cnVal.length + "］ ＝ [" + cnVal.toString() + "] 値 ＝ [" + objVal + "]");
            }
            return "";
        }
        return cnVal[objVal];
    }

    /**
     * <p>[概 要] 手入力データを考慮した名称を設定します。</p>
     * <p>[詳 細] 履歴ＩＤの有無によって手入力名称もしくは履歴名称を設定する。</p>
     * <p>[備 考] ＩＤがｌｏｎｇ型の場合に使用する。</p>
     * @param rID 履歴ＩＤ
     * @param kNm 名称（混在）
     * @param rNm 名称
     * @return 条件で判断された名称
     */
    public static String getViewNm(long rID, String kNm, String rNm) {
        // 返却文字列です。
        StringBuffer result = null;

        // 履歴ＩＤの存在確認
        if (rID == NullValueConstants.LONG_NULL) {
            if (kNm == null || kNm.equals("")) {
                result = new StringBuffer(STR_NULL);
            } else {
                result = new StringBuffer(kNm);
            }
        } else {
            if (rNm == null || rNm.equals("")) {
                result = new StringBuffer(STR_NULL);
            } else {
                result = new StringBuffer(rNm);
            }
        }
        return result.toString();
    }

    /**
     * <p>[概 要] 手入力データを考慮した名称を設定します。</p>
     * <p>[詳 細] 履歴ＩＤの有無によって手入力名称もしくは履歴名称を設定する。</p>
     * <p>[備 考] ＩＤがＩｎｔ型の場合に使用する。</p>
     * @param rID 履歴ＩＤ
     * @param kNm 名称（混在）
     * @param rNm 名称
     * @return 条件で判断された名称
     */
    public static String getViewNm(int rID, String kNm, String rNm) {
        // 返却文字列です。
        StringBuffer result = null;

        // 履歴ＩＤの存在確認
        if (rID == NullValueConstants.INT_NULL) {
            if (kNm == null || kNm.equals("")) {
                result = new StringBuffer(STR_NULL);
            } else {
                result = new StringBuffer(kNm);
            }
        } else {
            if (rNm == null || rNm.equals("")) {
                result = new StringBuffer(STR_NULL);
            } else {
                result = new StringBuffer(rNm);
            }
        }
        return result.toString();
    }

    /**
     * <p>[概 要] 画面に表示する日付を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param tsVal 変換する日付
     * @return 書式変換後の日付文字列 （yyyy/MM/dd）
     */
    public static String getEventDate(Timestamp tsVal) {
        // 返却値です。
        StringBuffer result = new StringBuffer();

        // 日付がNULLの場合は半角ハイフンをセットします。
        if (tsVal == null) {
            result.append(STR_NULL_HALF);
        } else {
            // 整形します。
            DateFormat df = new SimpleDateFormat("yyyy/MM/dd");
            result.append(df.format(tsVal));
        }
        return result.toString();
    }

    /**
     * <p>[概 要] 画面に表示する時間を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param tsVal 変換する日付
     * @return 書式変換後の日付文字列 （HH:mm:ss）
     */
    public static String getEventTime(Timestamp tsVal) {
        // 返却値です。
        StringBuffer result = new StringBuffer();

        // 日付がNULLの場合は半角ハイフンをセットします。
        if (tsVal == null) {
            result.append(STR_NULL_HALF);
        } else {
            // 整形します。
            DateFormat df = new SimpleDateFormat("HH:mm:ss");
            result.append(df.format(tsVal));
        }
        return result.toString();
    }

    /**
     * <p>[概 要] 警報画面用のソートキーを返します。</p>
     * <p>[詳 細] 発生復旧を判断してソートキーを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0066SI4対応により追加。</p>
     * @param sortDate 設定対象の日付
     * @param keihoID 警報ＩＤ
     * @param eventLKbn イベント大区分
     * @param hehuflg 発生復旧フラグ
     * @param shindanG 診断グループ識別
     * @param sotiID 監視装置ＩＤ
     * @param kosotiID 子監視装置ＩＤ
     * @return 作成後のソートキー（固定長）
     *          イベント日付＋分類（イベント大区分）＋警報ＩＤ ＋ソート区分（０発生、１復旧、２その他）
     *                  ＋ 診断グループ識別 + 監視装置ＩＤ + 子監視装置ＩＤ
     */
    public static String getKeihoSortKey(Timestamp sortDate, long keihoID, int eventLKbn, int hehuflg,
            String shindanG, String sotiID, String kosotiID) {

        StringBuffer sbfRetrun = new StringBuffer();

        // CWK2-0040SI4 修正開始
        // 子装置ＩＤの設定
        String strKoSotiID = kosotiID == null ? EventHistorySrchDataBO.S_KBN_KOSOTI_ID : kosotiID;

        // 診断情報の場合
//        if (eventLKbn == EventHistorySrchDataBO.S_KBN_BRN_SINDAN) {
//            // 親監視装置の場合、子監視装置に最小値を設定
//            if (sotiID.equals(kosotiID)) {
//                kosotiID = EventHistorySrchDataBO.S_KBN_KOSOTI_ID;
//            }
//        }
        // CWK2-0040SI4 修正終了

        // 発生警報の場合
        if (hehuflg == HeHuFlgConstants.GENERATING) {
            sbfRetrun.append(EventHistoryDispFormat.getDateFormat(sortDate))
                        .append(eventLKbn)
                        .append(StringUtil.leftPadding(String.valueOf(keihoID), "0", 16))
            // CWK2-0040SI4 修正開始
//                        .append(EventHistorySrchDataBO.S_KBN_HASSEI);
                        .append(EventHistorySrchDataBO.S_KBN_HASSEI)
                        .append(StringUtil.leftPadding(shindanG, "0", 12))
                        .append(StringUtil.leftPadding(sotiID, "0", 32))
                        .append(StringUtil.leftPadding(strKoSotiID, "0", 32));
            // CWK2-0040SI4 修正終了
        // 復旧警報の場合
        } else if (hehuflg == HeHuFlgConstants.RESTORATION) {
            sbfRetrun.append(EventHistoryDispFormat.getDateFormat(sortDate))
                        .append(eventLKbn)
                        .append(StringUtil.leftPadding(String.valueOf(keihoID), "0", 16))
            // CWK2-0040SI4 修正開始
//                        .append(EventHistorySrchDataBO.S_KBN_FUKKYU);
                        .append(EventHistorySrchDataBO.S_KBN_FUKKYU)
                        .append(StringUtil.leftPadding(shindanG, "0", 12))
                        .append(StringUtil.leftPadding(sotiID, "0", 32))
                        .append(StringUtil.leftPadding(strKoSotiID, "0", 32));
            // CWK2-0040SI4 修正終了
        } else {
            sbfRetrun.append(EventHistoryDispFormat.getDateFormat(sortDate))
                        .append(eventLKbn)
                        .append(StringUtil.leftPadding(String.valueOf(keihoID), "0", 16))
            // CWK2-0040SI4 修正開始
//                        .append(EventHistorySrchDataBO.S_KBN_SONOTA);
                        .append(EventHistorySrchDataBO.S_KBN_SONOTA)
                        .append(StringUtil.leftPadding(shindanG, "0", 12))
                        .append(StringUtil.leftPadding(sotiID, "0", 32))
                        .append(StringUtil.leftPadding(strKoSotiID, "0", 32));
            // CWK2-0040SI4 修正終了
        }

        if (MHH.isDebug()) {
            MHH.debug("ソートキー ＝ [" + sbfRetrun + "]");
        }

        return sbfRetrun.toString();
    }

    /**
     * <p>[概 要] 複合画面用のソートキーを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0066SI4対応により追加。</p>
     * @param sortOyaDate 設定対象の日付
     * @param taiouId 対応基本ＩＤ
     * @param eventLKbn イベント大区分
     * @param sortKoDate 設定対象の日付
     * @param shindanG 診断グループ識別
     * @param sotiID 監視装置ＩＤ
     * @param kosotiID 子監視装置ＩＤ
     * @return 作成後のソートキー（固定長）
     *          イベント日付＋分類（イベント大区分）＋対応基本ＩＤ＋イベント日付（対応履歴）
     *                  ＋ 診断グループ識別 + 監視装置ＩＤ + 子監視装置ＩＤ
     */
    public static String getMultSortKey(Timestamp sortOyaDate, int eventLKbn, long taiouId, Timestamp sortKoDate,
                                            String shindanG, String sotiID, String kosotiID) {

        StringBuffer sbfRetrun = new StringBuffer();

        // CWK2-0040SI4 修正開始
        // 子装置ＩＤの設定
        String strKoSotiID = kosotiID == null ? EventHistorySrchDataBO.S_KBN_KOSOTI_ID : kosotiID;

        // 診断情報の場合
//        if (eventLKbn == EventHistorySrchDataBO.S_KBN_BRN_SINDAN) {
//            // 親監視装置の場合、子監視装置に最小値を設定
//            if (sotiID.equals(kosotiID)) {
//                kosotiID = EventHistorySrchDataBO.S_KBN_KOSOTI_ID;
//            }
//        }
        // CWK2-0040SI4 修正終了

        sbfRetrun.append(EventHistoryDispFormat.getDateFormat(sortOyaDate))
                    .append(eventLKbn)
                    .append(StringUtil.leftPadding(String.valueOf(taiouId), "0", 16))
            // CWK2-0040SI4 修正開始
//                    .append(sortKoDate);
                    .append(sortKoDate)
                    .append(StringUtil.leftPadding(shindanG, "0", 12))
                    .append(StringUtil.leftPadding(sotiID, "0", 32))
                    .append(StringUtil.leftPadding(strKoSotiID, "0", 32));
            // CWK2-0040SI4 修正終了

        if (MHH.isDebug()) {
            MHH.debug("ソートキー ＝ [" + sbfRetrun + "]");
        }

        return sbfRetrun.toString();
    }

    // CWK2-0024MA 追加開始
    /**
     * <p>[概 要] ＭＡＣＳ遠隔制御の詳細表示における、計測値、設定値（温度）の表示編集を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] CWK2-0024MA 対応により追加。</p>
     * @param val 温度値
     * @return 編集文字列
     */
    public static String getOndoFormat(String val) {
        // 入力値がnullまたは、スペースの場合は半角ハイフンを返します。
        if (val == null || (val != null && val.trim().equals(""))) {
            return STR_NULL_HALF;
        }

        StringBuffer buff = new StringBuffer();
        // 室内温度（制御前）の場合
        if (val.length() == 4) {
            if (val.startsWith("+")) {
                // 十の位
                if (!"0".equals(val.substring(1, 2))) {
                    buff.append(val.substring(1, 2));
                } else {
                    buff.append(" ");
                }
            } else if (val.startsWith("-")) {
                // 符号
                buff.append(val.substring(0, 1));
                // 十の位
                if (!"0".equals(val.substring(1, 2))) {
                    buff.append(val.substring(1, 2));
                }
            }
            // 一の位
            buff.append(val.substring(2, 3));
            // ドット
            buff.append(".");
            // 小数部第一桁
            buff.append(val.substring(3, 4));

        // 吸込み温度設定値（制御前）、吹出し温度設定値（制御前）、温度設定値（設定）、温度設定値（設定結果）の場合
        } else if (val.length() == 3) {
            // 十の位
            if (!"0".equals(val.substring(0, 1))) {
                buff.append(val.substring(0, 1));
            } else {
                buff.append(" ");
            }
            // 一の位
            buff.append(val.substring(1, 2));
            // ドット
            buff.append(".");
            // 小数部第一桁
            buff.append(val.substring(2, 3));
        }
        return buff.toString() + "℃";
    }
    // CWK2-0024MA 追加終了
}

/*
 * $Log: EventHistoryDispFormat.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */