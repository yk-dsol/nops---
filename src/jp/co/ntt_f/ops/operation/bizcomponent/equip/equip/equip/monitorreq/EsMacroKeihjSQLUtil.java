package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.SikikhKbnConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.CHasseiFlgConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common.CTaisyoFlgConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 差分マクロ警報作成時のSQL文作成ユーティリティクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/05/16 CWK2-0108SI4 対応。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/05/16 広瀬 直之 初版
 */
public final class EsMacroKeihjSQLUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EsMacroKeihjSQLUtil.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(EsMacroKeihjSQLUtil.class);


    /**
     * 比較条件部分(RE配下－地気－更新前)のSQLです。
     */
    private static String chikiUnderUpdBefCompSQL = null;

    /**
     * 比較条件部分(RE配下以外－地気－更新前)のSQLです。
     */
    private static String chikiNotUnderUpdBefCompSQL = null;

    /**
     * 警報種別CD, 警報内容CD 部分(RE配下－地気)のSQLです。
     */
    private static String chikiUnderColumnSQL = null;

    /**
     * 警報種別CD, 警報内容CD 部分(RE配下以外－地気)のSQLです。
     */
    private static String chikiNotUnderColumnSQL = null;

    /**
     * 比較条件部分(RE配下－地気－更新後)のSQLです。
     */
    private static String chikiUnderUpdAftCompSQL = null;

    /**
     * 比較条件部分(RE配下以外－地気－更新後)のSQLです。
     */
    private static String chikiNotUnderUpdAftCompSQL = null;

    /**
     * 警報種別CD, 警報内容CD 部分(RE配下－計測)のSQLです。
     */
    private static String kskUnderColumnSQL = null;

    /**
     * 警報種別CD, 警報内容CD 部分(RE配下以外－計測)のSQLです。
     */
    private static String kskNotUnderColumnSQL = null;

    /**
     * 比較条件部分(RE配下－計測－更新後)のSQLです。
     */
    private static String kskUnderUpdAftCompSQL = null;

    /**
     * 比較条件部分(RE配下以外－計測－更新後)のSQLです。
     */
    private static String kskNotUnderUpdAftCompSQL = null;

    /**
     * 初期化子です。
     */
    static {
        chikiUnderUpdBefCompSQL = chikiUpdBefCompSQLGet("UNDER");
        chikiNotUnderUpdBefCompSQL = chikiUpdBefCompSQLGet("NOTUNDER");
        chikiUnderColumnSQL = chikiColumnSQLGet("UNDER");
        chikiNotUnderColumnSQL = chikiColumnSQLGet("NOTUNDER");
        chikiUnderUpdAftCompSQL = chikiUpdAftCompSQLGet("UNDER");
        chikiNotUnderUpdAftCompSQL = chikiUpdAftCompSQLGet("NOTUNDER");
        kskUnderColumnSQL = kskColumnSQLGet("UNDER");
        kskNotUnderColumnSQL = kskColumnSQLGet("NOTUNDER");
        kskUnderUpdAftCompSQL = kskUpdAftCompSQLGet("UNDER");
        kskNotUnderUpdAftCompSQL = kskUpdAftCompSQLGet("NOTUNDER");
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private EsMacroKeihjSQLUtil() {
    }

    /**
     * <p>[概 要] 比較条件部分(RE配下－地気－更新前)のSQL文を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SQL文
     */
    public static String chikiUnderUpdateBeforeCompSQL() {
        return chikiUnderUpdBefCompSQL;
    }

    /**
     * <p>[概 要] 比較条件部分(RE配下以外－地気－更新前)のSQL文を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SQL文
     */
    public static String chikiNotUnderUpdateBeforeCompSQL() {
        return chikiNotUnderUpdBefCompSQL;
    }

    /**
     * <p>[概 要] 警報種別CD, 警報内容CD 部分(RE配下－地気－更新後)のSQL文を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SQL文
     */
    public static String chikiUnderColumnSQL() {
        return chikiUnderColumnSQL;
    }

    /**
     * <p>[概 要] 警報種別CD, 警報内容CD 部分(RE配下以外－地気－更新後)のSQL文を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SQL文
     */
    public static String chikiNotUnderColumnSQL() {
        return chikiNotUnderColumnSQL;
    }

    /**
     * <p>[概 要] 比較条件部分(RE配下－地気－更新後)のSQL文を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SQL文
     */
    public static String chikiUnderUpdateAfterCompSQL() {
        return chikiUnderUpdAftCompSQL;
    }

    /**
     * <p>[概 要] 比較条件部分(RE配下以外－地気－更新後)のSQL文を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SQL文
     */
    public static String chikiNotUnderUpdateAfterCompSQL() {
        return chikiNotUnderUpdAftCompSQL;
    }

    /**
     * <p>[概 要] 警報種別CD, 警報内容CD 部分(RE配下－地気－更新後)のSQL文を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SQL文
     */
    public static String kskUnderColumnSQL() {
        return kskUnderColumnSQL;
    }

    /**
     * <p>[概 要] 警報種別CD, 警報内容CD 部分(RE配下以外－地気－更新後)のSQL文を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SQL文
     */
    public static String kskNotUnderColumnSQL() {
        return kskNotUnderColumnSQL;
    }

    /**
     * <p>[概 要] 比較条件部分(RE配下－計測－更新後)のSQL文を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SQL文
     */
    public static String kskUnderUpdateAfterCompSQL() {
        return kskUnderUpdAftCompSQL;
    }

    /**
     * <p>[概 要] 比較条件部分(RE配下以外－計測－更新後)のSQL文を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return SQL文
     */
    public static String kskNotUnderUpdateAfterCompSQL() {
        return kskNotUnderUpdAftCompSQL;
    }

    /**
     * <p>[概 要] 比較条件部分(地気－更新前)のSQL文を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param mode 処理モード
     * @return SQL文
     */
    private static String chikiUpdBefCompSQLGet(String mode) {

        /*
         * A : 設備管理・マクロ警報条件
         * C : 設備監視・マクロ警報条件
         * D : 地気
         * E : 計測
         */
        String keihosbtCd = "D.C_KEIHOSBT_CD";
        String siki1TaisyoFlg = "D.C_SIKI1_TAISYO_FLG";
        String siki2TaisyoFlg = "D.C_SIKI2_TAISYO_FLG";
        String siki1KeihosbtCd = "D.C_SIKI1_KEIHOSBT_CD";
        String siki2KeihosbtCd = "D.C_SIKI2_KEIHOSBT_CD";
        String keihoCd = "D.C_KEIHO_CD";
        String kanmaxTaisyoFlg = "E.C_KANMAX_TAISYO_FLG";
        String kanminTaisyoFlg = "E.C_KANMIN_TAISYO_FLG";
        String keisokuCd = "E.C_KEISOKU_CD";
        String kanmaxSbtCd = "E.C_KANMAX_SBT_CD";
        String kanminSbtCd = "E.C_KANMIN_SBT_CD";
        String hozmaxTaisyoFlg = "E.C_HOZMAX_TAISYO_FLG";
        String hozmaxSbtCd = "E.C_HOZMAX_SBT_CD";
        String hozminTaisyoFlg = "E.C_HOZMIN_TAISYO_FLG";
        String hozminSbtCd = "E.C_HOZMIN_SBT_CD";

        if (mode.equals("NOTUNDER")) {
            keihosbtCd = "D.A_KEIHOUSBT_CD";        // 警報種別CD
            siki1TaisyoFlg = "D.A_TM1_FLG";         // 時間しきい値1対象フラグ
            siki2TaisyoFlg = "D.A_TM2_FLG";         // 時間しきい値2対象フラグ
            siki1KeihosbtCd = "D.A_TM1_KHSBT_CD";   // 時間しきい値1警報種別CD
            siki2KeihosbtCd = "D.A_TM2_KHSBT_CD";   // 時間しきい値2警報種別CD
            keihoCd = "D.A_KEIHOU_CD";              // 警報内容CD
            kanmaxTaisyoFlg = "E.A_KN_UP_FLG";      // 監視上限しきい値対象フラグ
            kanminTaisyoFlg = "E.A_KN_DN_FLG";      // 監視下限しきい値対象フラグ
            keisokuCd = "E.A_KEISOKU_CD";
            kanmaxSbtCd = "E.A_KN_UP_KHSBT_CD";     // 監視上限しきい値警報種別CD
            kanminSbtCd = "E.A_KN_DN_KHSBT_CD";     // 監視下限しきい値警報種別CD
            hozmaxTaisyoFlg = "E.A_HZ_UP_FLG";      // 保全上限しきい値対象フラグ
            hozmaxSbtCd = "E.A_HZ_UP_KHSBT_CD";     // 保全上限しきい値警報種別CD
            hozminTaisyoFlg = "E.A_HZ_DN_FLG";      // 保全下限しきい値対象フラグ
            hozminSbtCd = "E.A_HZ_DN_KHSBT_CD";     // 保全下限しきい値警報種別CD
        }
        StringBuffer bf = new StringBuffer();
        bf.append("C.A_BILL_ID <> RAWTOHEX(A.C_BILL_ID) ");
        bf.append("OR ");
        bf.append("C.A_SOTI_ID <> RAWTOHEX(A.C_KANSI_ID) ");
        bf.append("OR ");
        bf.append("C.A_CHIKI_ID IS NOT NULL AND RAWTOHEX(A.C_TIKI_ID) IS NULL ");
        bf.append("OR ");
        bf.append("C.A_CHIKI_ID IS NULL AND RAWTOHEX(A.C_TIKI_ID) IS NOT NULL ");
        bf.append("OR ");
        bf.append("(C.A_CHIKI_ID IS NOT NULL AND RAWTOHEX(A.C_TIKI_ID) IS NOT NULL AND ");
        bf.append    ("C.A_CHIKI_ID <> RAWTOHEX(A.C_TIKI_ID)) ");
        bf.append("OR ");
        bf.append("C.A_KEISOKU_ID IS NOT NULL AND RAWTOHEX(A.C_KEISOKU_ID) IS NULL ");
        bf.append("OR ");
        bf.append("C.A_KEISOKU_ID IS NULL AND RAWTOHEX(A.C_KEISOKU_ID) IS NOT NULL ");
        bf.append("OR ");
        bf.append("(C.A_KEISOKU_ID IS NOT NULL AND RAWTOHEX(A.C_KEISOKU_ID) IS NOT NULL AND ");
        bf.append    ("C.A_KEISOKU_ID <> RAWTOHEX(A.C_KEISOKU_ID)) ");
        bf.append("OR ");
        bf.append("C.A_SIKIKH_KBN <> A.C_KEIHO_KBN ");
        bf.append("OR ");
        bf.append("C.A_HE_HU_FLG <> DECODE(A.C_HASSEI_FLG, ");
        bf.append    (CHasseiFlgConstants.FLAG_OFF).append(", ");
        bf.append    (HeHuFlgConstants.RESTORATION).append(", A.C_HASSEI_FLG)");
        bf.append("OR ");
        bf.append("( ");
        bf.append    ("C.A_SIKIKH_KBN = A.C_KEIHO_KBN ");
        bf.append    ("AND ");
        bf.append    ("( ");
        bf.append        ("C.A_KEIHOUSBT_CD IS NOT NULL AND DECODE(A.C_KEIHO_KBN, ");
        bf.append            (SikikhKbnConstants.GROUND).append(", " + keihosbtCd + ", ");
        bf.append            (SikikhKbnConstants.TIME_THRHID1).append(", DECODE(NVL(" + siki1TaisyoFlg + ", 0), ");
        bf.append                ("1, NVL(" + siki1KeihosbtCd + ", 101), 0, NULL), ");
        bf.append            (SikikhKbnConstants.TIME_THRHID2).append(", DECODE(NVL(" + siki2TaisyoFlg + ", 0), ");
        bf.append                ("1, NVL(" + siki2KeihosbtCd + ", 101), 0, NULL), ");
        bf.append            (SikikhKbnConstants.MONITOR_MAX).append(", DECODE(NVL(" + kanmaxTaisyoFlg + ", 0), ");
        bf.append                ("1, NVL(" + kanmaxSbtCd + ", 101), 0, NULL), ");
        bf.append            (SikikhKbnConstants.MONITOR_MIN).append(", DECODE(NVL(" + kanminTaisyoFlg + ", 0), ");
        bf.append                ("1, NVL(" + kanminSbtCd + ", 101), 0, NULL), ");
        bf.append            (SikikhKbnConstants.MAINTENANCE_MAX).append(", ");
        bf.append                ("DECODE(NVL(" + hozmaxTaisyoFlg + ", 0), ");
        bf.append                ("1, NVL(" + hozmaxSbtCd + ", 101), 0, NULL), ");
        bf.append            (SikikhKbnConstants.MAINTENANCE_MIN).append(", ");
        bf.append                ("DECODE(NVL(" + hozminTaisyoFlg + ", 0), ");
        bf.append                ("1, NVL(" + hozminSbtCd + ", 101), 0, NULL)) IS NULL ");
        bf.append        ("OR ");
        bf.append        ("C.A_KEIHOUSBT_CD IS NULL AND DECODE(A.C_KEIHO_KBN, ");
        bf.append            (SikikhKbnConstants.GROUND).append(", " + keihosbtCd + ", ");
        bf.append            (SikikhKbnConstants.TIME_THRHID1).append(", DECODE(NVL(" + siki1TaisyoFlg + ", 0), ");
        bf.append                ("1, NVL(" + siki1KeihosbtCd + ", 101), 0, NULL), ");
        bf.append            (SikikhKbnConstants.TIME_THRHID2).append(", DECODE(NVL(" + siki2TaisyoFlg + ", 0), ");
        bf.append                ("1, NVL(" + siki2KeihosbtCd + ", 101), 0, NULL), ");
        bf.append            (SikikhKbnConstants.MONITOR_MAX).append(", DECODE(NVL(" + kanmaxTaisyoFlg + ", 0), ");
        bf.append                ("1, NVL(" + kanmaxSbtCd + ", 101), 0, NULL), ");
        bf.append            (SikikhKbnConstants.MONITOR_MIN).append(", DECODE(NVL(" + kanminTaisyoFlg + ", 0), ");
        bf.append                ("1, NVL(" + kanminSbtCd + ", 101), 0, NULL), ");
        bf.append            (SikikhKbnConstants.MAINTENANCE_MAX).append(", ");
        bf.append                ("DECODE(NVL(" + hozmaxTaisyoFlg + ", 0), ");
        bf.append                ("1, NVL(" + hozmaxSbtCd + ", 101), 0, NULL), ");
        bf.append            (SikikhKbnConstants.MAINTENANCE_MIN).append(", ");
        bf.append                ("DECODE(NVL(" + hozminTaisyoFlg + ", 0), ");
        bf.append                ("1, NVL(" + hozminSbtCd + ", 101), 0, NULL)) IS NOT NULL ");
        bf.append        ("OR ");
        bf.append        ("(C.A_KEIHOUSBT_CD IS NOT NULL AND DECODE(A.C_KEIHO_KBN, ");
        bf.append            (SikikhKbnConstants.GROUND).append(", " + keihosbtCd + ", ");
        bf.append            (SikikhKbnConstants.TIME_THRHID1).append(", DECODE(NVL(" + siki1TaisyoFlg + ", 0), ");
        bf.append                ("1, NVL(" + siki1KeihosbtCd + ", 101), 0, NULL), ");
        bf.append            (SikikhKbnConstants.TIME_THRHID2).append(", DECODE(NVL(" + siki2TaisyoFlg + ", 0), ");
        bf.append                ("1, NVL(" + siki2KeihosbtCd + ", 101), 0, NULL), ");
        bf.append            (SikikhKbnConstants.MONITOR_MAX).append(", DECODE(NVL(" + kanmaxTaisyoFlg + ", 0), ");
        bf.append                ("1, NVL(" + kanmaxSbtCd + ", 101), 0, NULL), ");
        bf.append            (SikikhKbnConstants.MONITOR_MIN).append(", DECODE(NVL(" + kanminTaisyoFlg + ", 0), ");
        bf.append                ("1, NVL(" + kanminSbtCd + ", 101), 0, NULL), ");
        bf.append            (SikikhKbnConstants.MAINTENANCE_MAX).append(", ");
        bf.append                ("DECODE(NVL(" + hozmaxTaisyoFlg + ", 0), ");
        bf.append                ("1, NVL(" + hozmaxSbtCd + ", 101), 0, NULL), ");
        bf.append            (SikikhKbnConstants.MAINTENANCE_MIN).append(", ");
        bf.append                ("DECODE(NVL(" + hozminTaisyoFlg + ", 0), ");
        bf.append                ("1, NVL(" + hozminSbtCd + ", 101), 0, NULL)) IS NOT NULL AND ");
        bf.append            ("C.A_KEIHOUSBT_CD <> DECODE(A.C_KEIHO_KBN, ");
        bf.append            (SikikhKbnConstants.GROUND).append(", " + keihosbtCd + ", ");
        bf.append            (SikikhKbnConstants.TIME_THRHID1).append(", DECODE(NVL(" + siki1TaisyoFlg + ", 0), ");
        bf.append                ("1, NVL(" + siki1KeihosbtCd + ", 101), 0, NULL), ");
        bf.append            (SikikhKbnConstants.TIME_THRHID2).append(", DECODE(NVL(" + siki2TaisyoFlg + ", 0), ");
        bf.append                ("1, NVL(" + siki2KeihosbtCd + ", 101), 0, NULL), ");
        bf.append            (SikikhKbnConstants.MONITOR_MAX).append(", DECODE(NVL(" + kanmaxTaisyoFlg + ", 0), ");
        bf.append                ("1, NVL(" + kanmaxSbtCd + ", 101), 0, NULL), ");
        bf.append            (SikikhKbnConstants.MONITOR_MIN).append(", DECODE(NVL(" + kanminTaisyoFlg + ", 0), ");
        bf.append                ("1, NVL(" + kanminSbtCd + ", 101), 0, NULL), ");
        bf.append            (SikikhKbnConstants.MAINTENANCE_MAX).append(", ");
        bf.append                ("DECODE(NVL(" + hozmaxTaisyoFlg + ", 0), ");
        bf.append                ("1, NVL(" + hozmaxSbtCd + ", 101), 0, NULL), ");
        bf.append            (SikikhKbnConstants.MAINTENANCE_MIN).append(", ");
        bf.append                ("DECODE(NVL(" + hozminTaisyoFlg + ", 0), ");
        bf.append                ("1, NVL(" + hozminSbtCd + ", 101), 0, NULL))) ");
        bf.append        ("OR ");
        bf.append        ("C.A_KEIHOU_CD IS NOT NULL AND DECODE(A.C_KEIHO_KBN, ");
        bf.append            (SikikhKbnConstants.GROUND).append(", " + keihoCd + ", ");
        bf.append            (SikikhKbnConstants.TIME_THRHID1).append(", ");
        bf.append                ("DECODE(NVL(" + siki1TaisyoFlg + ", 0), 1, " + keihoCd + ", 0, NULL), ");
        bf.append            (SikikhKbnConstants.TIME_THRHID2).append(", ");
        bf.append                ("DECODE(NVL(" + siki2TaisyoFlg + ", 0), 1, " + keihoCd + ", 0, NULL), ");
        bf.append            (SikikhKbnConstants.MONITOR_MAX).append(", ");
        bf.append                ("DECODE(NVL(" + kanmaxTaisyoFlg + ", 0), 1, " + keisokuCd + ", 0, NULL), ");
        bf.append            (SikikhKbnConstants.MONITOR_MIN).append(", ");
        bf.append                ("DECODE(NVL(" + kanminTaisyoFlg + ", 0), 1, " + keisokuCd + ", 0, NULL), ");
        bf.append            (SikikhKbnConstants.MAINTENANCE_MAX).append(", ");
        bf.append                ("DECODE(NVL(" + hozmaxTaisyoFlg + ", 0), 1, " + keisokuCd + ", 0, NULL), ");
        bf.append            (SikikhKbnConstants.MAINTENANCE_MIN).append(", ");
        bf.append                ("DECODE(NVL(" + hozminTaisyoFlg + ", 0), 1, " + keisokuCd + ", 0, NULL)) IS NULL ");
        bf.append        ("OR ");
        bf.append        ("C.A_KEIHOU_CD IS NULL AND DECODE(A.C_KEIHO_KBN, ");
        bf.append            (SikikhKbnConstants.GROUND).append(", " + keihoCd + ", ");
        bf.append            (SikikhKbnConstants.TIME_THRHID1).append(", ");
        bf.append                ("DECODE(NVL(" + siki1TaisyoFlg + ", 0), 1, " + keihoCd + ", 0, NULL), ");
        bf.append            (SikikhKbnConstants.TIME_THRHID2).append(", ");
        bf.append                ("DECODE(NVL(" + siki2TaisyoFlg + ", 0), 1, " + keihoCd + ", 0, NULL), ");
        bf.append            (SikikhKbnConstants.MONITOR_MAX).append(", ");
        bf.append                ("DECODE(NVL(" + kanmaxTaisyoFlg + ", 0), 1, " + keisokuCd + ", 0, NULL), ");
        bf.append            (SikikhKbnConstants.MONITOR_MIN).append(", ");
        bf.append                ("DECODE(NVL(" + kanminTaisyoFlg + ", 0), 1, " + keisokuCd + ", 0, NULL), ");
        bf.append            (SikikhKbnConstants.MAINTENANCE_MAX).append(", ");
        bf.append                ("DECODE(NVL(" + hozmaxTaisyoFlg + ", 0), 1, " + keisokuCd + ", 0, NULL), ");
        bf.append            (SikikhKbnConstants.MAINTENANCE_MIN).append(", ");
        bf.append                ("DECODE(NVL(" + hozminTaisyoFlg + ", 0), 1, " + keisokuCd + ", 0, NULL)) ");
        bf.append            ("IS NOT NULL ");
        bf.append        ("OR ");
        bf.append        ("(C.A_KEIHOU_CD IS NOT NULL AND DECODE(A.C_KEIHO_KBN, ");
        bf.append            (SikikhKbnConstants.GROUND).append(", " + keihoCd + ", ");
        bf.append            (SikikhKbnConstants.TIME_THRHID1).append(", ");
        bf.append                ("DECODE(NVL(" + siki1TaisyoFlg + ", 0), 1, " + keihoCd + ", 0, NULL), ");
        bf.append            (SikikhKbnConstants.TIME_THRHID2).append(", ");
        bf.append                ("DECODE(NVL(" + siki2TaisyoFlg + ", 0), 1, " + keihoCd + ", 0, NULL), ");
        bf.append            (SikikhKbnConstants.MONITOR_MAX).append(", ");
        bf.append                ("DECODE(NVL(" + kanmaxTaisyoFlg + ", 0), 1, " + keisokuCd + ", 0, NULL), ");
        bf.append            (SikikhKbnConstants.MONITOR_MIN).append(", ");
        bf.append                ("DECODE(NVL(" + kanminTaisyoFlg + ", 0), 1, " + keisokuCd + ", 0, NULL), ");
        bf.append            (SikikhKbnConstants.MAINTENANCE_MAX).append(", ");
        bf.append                ("DECODE(NVL(" + hozmaxTaisyoFlg + ", 0), 1, " + keisokuCd + ", 0, NULL), ");
        bf.append            (SikikhKbnConstants.MAINTENANCE_MIN).append(", ");
        bf.append                ("DECODE(NVL(" + hozminTaisyoFlg + ", 0), 1, " + keisokuCd + ", 0, NULL)) ");
        bf.append            ("IS NOT NULL AND ");
        bf.append            ("C.A_KEIHOU_CD <> DECODE(A.C_KEIHO_KBN, ");
        bf.append                (SikikhKbnConstants.GROUND).append(", " + keihoCd + ", ");
        bf.append                (SikikhKbnConstants.TIME_THRHID1).append(", ");
        bf.append                    ("DECODE(NVL(" + siki1TaisyoFlg + ", 0), 1, " + keihoCd + ", 0, NULL), ");
        bf.append                (SikikhKbnConstants.TIME_THRHID2).append(", ");
        bf.append                    ("DECODE(NVL(" + siki2TaisyoFlg + ", 0), 1, " + keihoCd + ", 0, NULL), ");
        bf.append                (SikikhKbnConstants.MONITOR_MAX).append(", ");
        bf.append                    ("DECODE(NVL(" + kanmaxTaisyoFlg + ", 0), 1, " + keisokuCd + ", 0, NULL), ");
        bf.append                (SikikhKbnConstants.MONITOR_MIN).append(", ");
        bf.append                    ("DECODE(NVL(" + kanminTaisyoFlg + ", 0), 1, " + keisokuCd + ", 0, NULL), ");
        bf.append                (SikikhKbnConstants.MAINTENANCE_MAX).append(", ");
        bf.append                    ("DECODE(NVL(" + hozmaxTaisyoFlg + ", 0), 1, " + keisokuCd + ", 0, NULL), ");
        bf.append                (SikikhKbnConstants.MAINTENANCE_MIN).append(", ");
        bf.append                    ("DECODE(NVL(" + hozminTaisyoFlg + ", 0), 1, " + keisokuCd + ", 0, NULL))) ");
        bf.append    (") ");
        bf.append(") ");
        return bf.toString();
    }

    /**
     * <p>[概 要] 警報種別CD, 警報内容CD 部分(地気)のSQL文を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param mode 処理モード
     * @return SQL文
     */
    private static String chikiColumnSQLGet(String mode) {

        /*
         * A : マクロ警報条件
         * B : 地気
         * C : 設備監視・マクロ警報条件
         */
        String keihosbtCd = "B.C_KEIHOSBT_CD";
        String keihoCd = "B.C_KEIHO_CD";
        String siki1TaisyoFlg = "B.C_SIKI1_TAISYO_FLG";
        String siki2TaisyoFlg = "B.C_SIKI2_TAISYO_FLG";
        String siki1KeihosbtCd = "B.C_SIKI1_KEIHOSBT_CD";
        String siki2KeihosbtCd = "B.C_SIKI2_KEIHOSBT_CD";
        if (mode.equals("NOTUNDER")) {
            keihosbtCd = "B.A_KEIHOUSBT_CD";            // 警報種別CD
            keihoCd = "B.A_KEIHOU_CD";                  // 警報内容CD
            siki1TaisyoFlg = "B.A_TM1_FLG";             // 時間しきい値1対象フラグ
            siki2TaisyoFlg = "B.A_TM2_FLG";             // 時間しきい値2対象フラグ
            siki1KeihosbtCd = "B.A_TM1_KHSBT_CD";       // 時間しきい値1警報種別CD
            siki2KeihosbtCd = "B.A_TM2_KHSBT_CD";       // 時間しきい値2警報種別CD
        }
        StringBuffer bf = new StringBuffer();
        bf.append   ("DECODE(A.C_KEIHO_KBN, ");
        bf.append       (SikikhKbnConstants.GROUND).append(", " + keihosbtCd + ", ");
        bf.append       (SikikhKbnConstants.TIME_THRHID1);
        bf.append       (", DECODE(NVL(" + siki1TaisyoFlg + ", ");
        bf.append       (CTaisyoFlgConstants.FLAG_OFF);
        bf.append       ("), 1 , NVL(" + siki1KeihosbtCd + ", ");
        bf.append       (KeihouSbtCdConstants.OTHERS).append("), 0, NULL), ");
        bf.append       (SikikhKbnConstants.TIME_THRHID2);
        bf.append       (", DECODE(NVL(" + siki2TaisyoFlg + ", ");
        bf.append       (CTaisyoFlgConstants.FLAG_OFF);
        bf.append       ("), 1 , NVL(" + siki2KeihosbtCd + ", ");
        bf.append       (KeihouSbtCdConstants.OTHERS).append("), 0, NULL)), ");
        bf.append   ("DECODE(A.C_KEIHO_KBN, ");
        bf.append       (SikikhKbnConstants.GROUND).append(", " + keihoCd + ", ");
        bf.append       (SikikhKbnConstants.TIME_THRHID1);
        bf.append       (", DECODE(NVL(" + siki1TaisyoFlg + ", ");
        bf.append       (CTaisyoFlgConstants.FLAG_OFF);
        bf.append       ("), 1 , " + keihoCd + ", 0, NULL), ");
        bf.append       (SikikhKbnConstants.TIME_THRHID2);
        bf.append       (", DECODE(NVL(" + siki2TaisyoFlg + ", ");
        bf.append       (CTaisyoFlgConstants.FLAG_OFF);
        bf.append       ("), 1 , " + keihoCd + ", 0, NULL)), ");

        return bf.toString();
    }

    /**
     * <p>[概 要] 比較条件部分(地気－更新後)のSQL文を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param mode 処理モード
     * @return SQL文
     */
    private static String chikiUpdAftCompSQLGet(String mode) {

        /*
         * A : マクロ警報条件
         * B : 地気
         * C : 設備監視・マクロ警報条件
         */
        String keihosbtCd = "B.C_KEIHOSBT_CD";
        String siki1TaisyoFlg = "B.C_SIKI1_TAISYO_FLG";
        String siki2TaisyoFlg = "B.C_SIKI2_TAISYO_FLG";
        String siki1KeihosbtCd = "B.C_SIKI1_KEIHOSBT_CD";
        String siki2KeihosbtCd = "B.C_SIKI2_KEIHOSBT_CD";
        String keihoCd = "B.C_KEIHO_CD";

        if (mode.equals("NOTUNDER")) {
            keihosbtCd = "B.A_KEIHOUSBT_CD";            // 警報種別CD
            siki1TaisyoFlg = "B.A_TM1_FLG";             // 時間しきい値1対象フラグ
            siki2TaisyoFlg = "B.A_TM2_FLG";             // 時間しきい値2対象フラグ
            siki1KeihosbtCd = "B.A_TM1_KHSBT_CD";       // 時間しきい値1警報種別CD
            siki2KeihosbtCd = "B.A_TM2_KHSBT_CD";       // 時間しきい値2警報種別CD
            keihoCd = "B.A_KEIHOU_CD";                  // 警報内容CD
        }
        StringBuffer bf = new StringBuffer();
        bf.append   ("C.A_BILL_ID <> RAWTOHEX(A.C_BILL_ID) ");
        bf.append   ("OR ");
        bf.append   ("C.A_SOTI_ID <> RAWTOHEX(A.C_KANSI_ID) ");
        bf.append   ("OR ");
        bf.append   ("C.A_CHIKI_ID IS NOT NULL AND RAWTOHEX(A.C_TIKI_ID) IS NULL ");
        bf.append   ("OR ");
        bf.append   ("C.A_CHIKI_ID IS NULL AND RAWTOHEX(A.C_TIKI_ID) IS NOT NULL ");
        bf.append   ("OR ");
        bf.append   ("(C.A_CHIKI_ID IS NOT NULL AND RAWTOHEX(A.C_TIKI_ID) IS NOT NULL AND ");
        bf.append       ("C.A_CHIKI_ID <> RAWTOHEX(A.C_TIKI_ID)) ");
        bf.append   ("OR ");
        bf.append   ("C.A_KEISOKU_ID IS NOT NULL AND RAWTOHEX(A.C_KEISOKU_ID) IS NULL ");
        bf.append   ("OR ");
        bf.append   ("C.A_KEISOKU_ID IS NULL AND RAWTOHEX(A.C_KEISOKU_ID) IS NOT NULL ");
        bf.append   ("OR ");
        bf.append   ("(C.A_KEISOKU_ID IS NOT NULL AND RAWTOHEX(A.C_KEISOKU_ID) IS NOT NULL AND ");
        bf.append       ("C.A_KEISOKU_ID <> RAWTOHEX(A.C_KEISOKU_ID)) ");
        bf.append   ("OR ");
        bf.append   ("C.A_SIKIKH_KBN <> A.C_KEIHO_KBN ");
        bf.append   ("OR ");
        bf.append   ("C.A_HE_HU_FLG <> DECODE(A.C_HASSEI_FLG, ");
        bf.append       (CHasseiFlgConstants.FLAG_OFF).append(", ");
        bf.append       (HeHuFlgConstants.RESTORATION).append(", A.C_HASSEI_FLG)");
        bf.append   ("OR ");
        bf.append   ("( ");
        bf.append       ("C.A_SIKIKH_KBN = A.C_KEIHO_KBN ");
        bf.append       ("AND ");
        bf.append       ("( ");
        bf.append           ("C.A_KEIHOUSBT_CD IS NOT NULL AND DECODE(A.C_KEIHO_KBN, ");
        bf.append               (SikikhKbnConstants.GROUND).append(", " + keihosbtCd + ", ");
        bf.append               (SikikhKbnConstants.TIME_THRHID1).append(", DECODE(NVL(" + siki1TaisyoFlg + ", 0), ");
        bf.append                   ("1, NVL(" + siki1KeihosbtCd + ", 101), 0, NULL), ");
        bf.append               (SikikhKbnConstants.TIME_THRHID2).append(", DECODE(NVL(" + siki2TaisyoFlg + ", 0), ");
        bf.append                   ("1, NVL(" + siki2KeihosbtCd + ", 101), 0, NULL)) IS NULL ");
        bf.append           ("OR ");
        bf.append           ("C.A_KEIHOUSBT_CD IS NULL AND DECODE(A.C_KEIHO_KBN, ");
        bf.append               (SikikhKbnConstants.GROUND).append(", " + keihosbtCd + ", ");
        bf.append               (SikikhKbnConstants.TIME_THRHID1).append(", DECODE(NVL(" + siki1TaisyoFlg + ", 0), ");
        bf.append                   ("1, NVL(" + siki1KeihosbtCd + ", 101), 0, NULL), ");
        bf.append               (SikikhKbnConstants.TIME_THRHID2).append(", DECODE(NVL(" + siki2TaisyoFlg + ", 0), ");
        bf.append                   ("1, NVL(" + siki2KeihosbtCd + ", 101), 0, NULL)) IS NOT NULL ");
        bf.append           ("OR ");
        bf.append           ("(C.A_KEIHOUSBT_CD IS NOT NULL AND DECODE(A.C_KEIHO_KBN, ");
        bf.append               (SikikhKbnConstants.GROUND).append(", " + keihosbtCd + ", ");
        bf.append               (SikikhKbnConstants.TIME_THRHID1).append(", DECODE(NVL(" + siki1TaisyoFlg + ", 0), ");
        bf.append                   ("1, NVL(" + siki1KeihosbtCd + ", 101), 0, NULL), ");
        bf.append               (SikikhKbnConstants.TIME_THRHID2).append(", DECODE(NVL(" + siki2TaisyoFlg + ", 0), ");
        bf.append                   ("1, NVL(" + siki2KeihosbtCd + ", 101), 0, NULL)) IS NOT NULL AND ");
        bf.append               ("C.A_KEIHOUSBT_CD <> DECODE(A.C_KEIHO_KBN, ");
        bf.append                   (SikikhKbnConstants.GROUND).append(", " + keihosbtCd + ", ");
        bf.append                   (SikikhKbnConstants.TIME_THRHID1).append(", ");
        bf.append                       ("DECODE(NVL(" + siki1TaisyoFlg + ", 0), ");
        bf.append                       ("1, NVL(" + siki1KeihosbtCd + ", 101), 0, NULL), ");
        bf.append                   (SikikhKbnConstants.TIME_THRHID2).append(", ");
        bf.append                       ("DECODE(NVL(" + siki2TaisyoFlg + ", 0), ");
        bf.append                       ("1, NVL(" + siki2KeihosbtCd + ", 101), 0, NULL))) ");
        bf.append           ("OR ");
        bf.append           ("C.A_KEIHOU_CD IS NOT NULL AND DECODE(A.C_KEIHO_KBN, ");
        bf.append               (SikikhKbnConstants.GROUND).append(", " + keihoCd + ", ");
        bf.append               (SikikhKbnConstants.TIME_THRHID1).append(", ");
        bf.append                   ("DECODE(NVL(" + siki1TaisyoFlg + ", 0), 1, " + keihoCd + ", 0, NULL), ");
        bf.append               (SikikhKbnConstants.TIME_THRHID2).append(", ");
        bf.append                   ("DECODE(NVL(" + siki2TaisyoFlg + ", 0), 1, " + keihoCd + ", 0, NULL)) IS NULL ");
        bf.append           ("OR ");
        bf.append           ("C.A_KEIHOU_CD IS NULL AND DECODE(A.C_KEIHO_KBN, ");
        bf.append               (SikikhKbnConstants.GROUND).append(", " + keihoCd + ", ");
        bf.append               (SikikhKbnConstants.TIME_THRHID1).append(", ");
        bf.append                   ("DECODE(NVL(" + siki1TaisyoFlg + ", 0), 1, " + keihoCd + ", 0, NULL), ");
        bf.append               (SikikhKbnConstants.TIME_THRHID2).append(", ");
        bf.append                   ("DECODE(NVL(" + siki2TaisyoFlg + ", 0), 1, " + keihoCd + ", 0, NULL)) ");
        bf.append                   ("IS NOT NULL ");
        bf.append           ("OR ");
        bf.append           ("(C.A_KEIHOU_CD IS NOT NULL AND DECODE(A.C_KEIHO_KBN, ");
        bf.append               (SikikhKbnConstants.GROUND).append(", " + keihoCd + ", ");
        bf.append               (SikikhKbnConstants.TIME_THRHID1).append(", ");
        bf.append                   ("DECODE(NVL(" + siki1TaisyoFlg + ", 0), 1, " + keihoCd + ", 0, NULL), ");
        bf.append               (SikikhKbnConstants.TIME_THRHID2).append(", ");
        bf.append                   ("DECODE(NVL(" + siki2TaisyoFlg + ", 0), 1, " + keihoCd + ", 0, NULL)) ");
        bf.append               ("IS NOT NULL AND ");
        bf.append               ("C.A_KEIHOU_CD <> DECODE(A.C_KEIHO_KBN, ");
        bf.append                   (SikikhKbnConstants.GROUND).append(", " + keihoCd + ", ");
        bf.append                   (SikikhKbnConstants.TIME_THRHID1).append(", ");
        bf.append                       ("DECODE(NVL(" + siki1TaisyoFlg + ", 0), 1, " + keihoCd + ", 0, NULL), ");
        bf.append                   (SikikhKbnConstants.TIME_THRHID2).append(", ");
        bf.append                       ("DECODE(NVL(" + siki2TaisyoFlg + ", 0), 1, " + keihoCd + ", 0, NULL))) ");
        bf.append       (") ");
        bf.append   (") ");
        return bf.toString();
    }

    /**
     * <p>[概 要] 警報種別CD, 警報内容CD 部分(計測)のSQL文を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param mode 処理モード
     * @return SQL文
     */
    private static String kskColumnSQLGet(String mode) {

        /*
         * A : マクロ警報条件
         * B : 計測
         */
        String kanmaxTaisyoFlg = "B.C_KANMAX_TAISYO_FLG";
        String kanminTaisyoFlg = "B.C_KANMIN_TAISYO_FLG";
        String keisokuCd = "B.C_KEISOKU_CD";
        String kanmaxSbtCd = "B.C_KANMAX_SBT_CD";
        String kanminSbtCd = "B.C_KANMIN_SBT_CD";
        String hozmaxTaisyoFlg = "B.C_HOZMAX_TAISYO_FLG";
        String hozmaxSbtCd = "B.C_HOZMAX_SBT_CD";
        String hozminTaisyoFlg = "B.C_HOZMIN_TAISYO_FLG";
        String hozminSbtCd = "B.C_HOZMIN_SBT_CD";
        if (mode.equals("NOTUNDER")) {
            kanmaxTaisyoFlg = "B.A_KN_UP_FLG";      // 監視上限しきい値対象フラグ
            kanminTaisyoFlg = "B.A_KN_DN_FLG";      // 監視下限しきい値対象フラグ
            keisokuCd = "B.A_KEISOKU_CD";
            kanmaxSbtCd = "B.A_KN_UP_KHSBT_CD";     // 監視上限しきい値警報種別CD
            kanminSbtCd = "B.A_KN_DN_KHSBT_CD";     // 監視下限しきい値警報種別CD
            hozmaxTaisyoFlg = "B.A_HZ_UP_FLG";      // 保全上限しきい値対象フラグ
            hozmaxSbtCd = "B.A_HZ_UP_KHSBT_CD";     // 保全上限しきい値警報種別CD
            hozminTaisyoFlg = "B.A_HZ_DN_FLG";      // 保全下限しきい値対象フラグ
            hozminSbtCd = "B.A_HZ_DN_KHSBT_CD";     // 保全下限しきい値警報種別CD
        }
        StringBuffer bf = new StringBuffer();
        bf.append   ("DECODE(A.C_KEIHO_KBN, ");
        bf.append       (SikikhKbnConstants.MONITOR_MAX);
        bf.append           (", DECODE(NVL(" + kanmaxTaisyoFlg + ", ").append(CTaisyoFlgConstants.FLAG_OFF);
        bf.append               ("), 1, NVL(" + kanmaxSbtCd + ", ").append(KeihouSbtCdConstants.OTHERS);
        bf.append               ("), 0, NULL), ");
        bf.append       (SikikhKbnConstants.MONITOR_MIN);
        bf.append           (", DECODE(NVL(" + kanminTaisyoFlg + ", ").append(CTaisyoFlgConstants.FLAG_OFF);
        bf.append               ("), 1, NVL(" + kanminSbtCd + ", ").append(KeihouSbtCdConstants.OTHERS);
        bf.append               ("), 0, NULL), ");
        bf.append       (SikikhKbnConstants.MAINTENANCE_MAX);
        bf.append           (", DECODE(NVL(" + hozmaxTaisyoFlg + ", ").append(CTaisyoFlgConstants.FLAG_OFF);
        bf.append               ("), 1, NVL(" + hozmaxSbtCd + ", ").append(KeihouSbtCdConstants.OTHERS);
        bf.append               ("), 0, NULL), ");
        bf.append       (SikikhKbnConstants.MAINTENANCE_MIN);
        bf.append           (", DECODE(NVL(" + hozminTaisyoFlg + ", ").append(CTaisyoFlgConstants.FLAG_OFF);
        bf.append               ("), 1, NVL(" + hozminSbtCd + ", ").append(KeihouSbtCdConstants.OTHERS);
        bf.append               ("), 0, NULL)), ");
        bf.append   ("DECODE(A.C_KEIHO_KBN, ");
        bf.append       (SikikhKbnConstants.MONITOR_MAX);
        bf.append           (", DECODE(NVL(" + kanmaxTaisyoFlg + ", ").append(CTaisyoFlgConstants.FLAG_OFF);
        bf.append               ("), 1, " + keisokuCd + ", 0, NULL), ");
        bf.append       (SikikhKbnConstants.MONITOR_MIN);
        bf.append           (", DECODE(NVL(" + kanminTaisyoFlg + ", ").append(CTaisyoFlgConstants.FLAG_OFF);
        bf.append               ("), 1, " + keisokuCd + ", 0, NULL), ");
        bf.append       (SikikhKbnConstants.MAINTENANCE_MAX);
        bf.append           (", DECODE(NVL(" + hozmaxTaisyoFlg + ", ").append(CTaisyoFlgConstants.FLAG_OFF);
        bf.append               ("), 1, " + keisokuCd + ", 0, NULL), ");
        bf.append       (SikikhKbnConstants.MAINTENANCE_MIN);
        bf.append           (", DECODE(NVL(" + hozminTaisyoFlg + ", ").append(CTaisyoFlgConstants.FLAG_OFF);
        bf.append               ("), 1, " + keisokuCd + ", 0, NULL)), ");

        return bf.toString();
    }

    /**
     * <p>[概 要] 比較条件部分(計測－更新後)のSQL文を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param mode 処理モード
     * @return SQL文
     */
    private static String kskUpdAftCompSQLGet(String mode) {

        /*
         * A : マクロ警報条件
         * B : 計測
         * C : 設備監視・マクロ警報条件
         */
        String kanmaxTaisyoFlg = "B.C_KANMAX_TAISYO_FLG";
        String kanminTaisyoFlg = "B.C_KANMIN_TAISYO_FLG";
        String keisokuCd = "B.C_KEISOKU_CD";
        String kanmaxSbtCd = "B.C_KANMAX_SBT_CD";
        String kanminSbtCd = "B.C_KANMIN_SBT_CD";
        String hozmaxTaisyoFlg = "B.C_HOZMAX_TAISYO_FLG";
        String hozmaxSbtCd = "B.C_HOZMAX_SBT_CD";
        String hozminTaisyoFlg = "B.C_HOZMIN_TAISYO_FLG";
        String hozminSbtCd = "B.C_HOZMIN_SBT_CD";
        if (mode.equals("NOTUNDER")) {
            kanmaxTaisyoFlg = "B.A_KN_UP_FLG";      // 監視上限しきい値対象フラグ
            kanminTaisyoFlg = "B.A_KN_DN_FLG";      // 監視下限しきい値対象フラグ
            keisokuCd = "B.A_KEISOKU_CD";
            kanmaxSbtCd = "B.A_KN_UP_KHSBT_CD";     // 監視上限しきい値警報種別CD
            kanminSbtCd = "B.A_KN_DN_KHSBT_CD";     // 監視下限しきい値警報種別CD
            hozmaxTaisyoFlg = "B.A_HZ_UP_FLG";      // 保全上限しきい値対象フラグ
            hozmaxSbtCd = "B.A_HZ_UP_KHSBT_CD";     // 保全上限しきい値警報種別CD
            hozminTaisyoFlg = "B.A_HZ_DN_FLG";      // 保全下限しきい値対象フラグ
            hozminSbtCd = "B.A_HZ_DN_KHSBT_CD";     // 保全下限しきい値警報種別CD
        }
        StringBuffer bf = new StringBuffer();
        bf.append   ("C.A_BILL_ID <> RAWTOHEX(A.C_BILL_ID) ");
        bf.append   ("OR ");
        bf.append   ("C.A_SOTI_ID <> RAWTOHEX(A.C_KANSI_ID) ");
        bf.append   ("OR ");
        bf.append   ("C.A_CHIKI_ID IS NOT NULL AND RAWTOHEX(A.C_TIKI_ID) IS NULL ");
        bf.append   ("OR ");
        bf.append   ("C.A_CHIKI_ID IS NULL AND RAWTOHEX(A.C_TIKI_ID) IS NOT NULL ");
        bf.append   ("OR ");
        bf.append   ("(C.A_CHIKI_ID IS NOT NULL AND RAWTOHEX(A.C_TIKI_ID) IS NOT NULL AND ");
        bf.append       ("C.A_CHIKI_ID <> RAWTOHEX(A.C_TIKI_ID)) ");
        bf.append   ("OR ");
        bf.append   ("C.A_KEISOKU_ID IS NOT NULL AND RAWTOHEX(A.C_KEISOKU_ID) IS NULL ");
        bf.append   ("OR ");
        bf.append   ("C.A_KEISOKU_ID IS NULL AND RAWTOHEX(A.C_KEISOKU_ID) IS NOT NULL ");
        bf.append   ("OR ");
        bf.append   ("(C.A_KEISOKU_ID IS NOT NULL AND RAWTOHEX(A.C_KEISOKU_ID) IS NOT NULL AND ");
        bf.append       ("C.A_KEISOKU_ID <> RAWTOHEX(A.C_KEISOKU_ID)) ");
        bf.append   ("OR ");
        bf.append   ("C.A_SIKIKH_KBN <> A.C_KEIHO_KBN ");
        bf.append   ("OR ");
        bf.append   ("C.A_HE_HU_FLG <> DECODE(A.C_HASSEI_FLG, ");
        bf.append       (CHasseiFlgConstants.FLAG_OFF).append(", ");
        bf.append       (HeHuFlgConstants.RESTORATION).append(", A.C_HASSEI_FLG)");
        bf.append   ("OR ");
        bf.append   ("( ");
        bf.append       ("C.A_SIKIKH_KBN = A.C_KEIHO_KBN ");
        bf.append       ("AND ");
        bf.append       ("( ");
        bf.append           ("C.A_KEIHOUSBT_CD IS NOT NULL AND DECODE(A.C_KEIHO_KBN, ");
        bf.append               (SikikhKbnConstants.MONITOR_MAX).append(", DECODE(NVL(" + kanmaxTaisyoFlg + ", 0), ");
        bf.append                   ("1, NVL(" + kanmaxSbtCd + ", 101), 0, NULL), ");
        bf.append               (SikikhKbnConstants.MONITOR_MIN).append(", DECODE(NVL(" + kanminTaisyoFlg + ", 0), ");
        bf.append                   ("1, NVL(" + kanminSbtCd + ", 101), 0, NULL), ");
        bf.append               (SikikhKbnConstants.MAINTENANCE_MAX).append(", ");
        bf.append                   ("DECODE(NVL(" + hozmaxTaisyoFlg + ", 0), ");
        bf.append                   ("1, NVL(" + hozmaxSbtCd + ", 101), 0, NULL), ");
        bf.append               (SikikhKbnConstants.MAINTENANCE_MIN).append(", ");
        bf.append                   ("DECODE(NVL(" + hozminTaisyoFlg + ", 0), ");
        bf.append                   ("1, NVL(" + hozminSbtCd + ", 101), 0, NULL)) IS NULL ");
        bf.append           ("OR ");
        bf.append           ("C.A_KEIHOUSBT_CD IS NULL AND DECODE(A.C_KEIHO_KBN, ");
        bf.append               (SikikhKbnConstants.MONITOR_MAX).append(", DECODE(NVL(" + kanmaxTaisyoFlg + ", 0), ");
        bf.append                   ("1, NVL(" + kanmaxSbtCd + ", 101), 0, NULL), ");
        bf.append               (SikikhKbnConstants.MONITOR_MIN).append(", DECODE(NVL(" + kanminTaisyoFlg + ", 0), ");
        bf.append                   ("1, NVL(" + kanminSbtCd + ", 101), 0, NULL), ");
        bf.append               (SikikhKbnConstants.MAINTENANCE_MAX).append(", ");
        bf.append                   ("DECODE(NVL(" + hozmaxTaisyoFlg + ", 0), ");
        bf.append                   ("1, NVL(" + hozmaxSbtCd + ", 101), 0, NULL), ");
        bf.append               (SikikhKbnConstants.MAINTENANCE_MIN).append(", ");
        bf.append                   ("DECODE(NVL(" + hozminTaisyoFlg + ", 0), ");
        bf.append                   ("1, NVL(" + hozminSbtCd + ", 101), 0, NULL)) IS NOT NULL ");
        bf.append           ("OR ");
        bf.append           ("(C.A_KEIHOUSBT_CD IS NOT NULL AND DECODE(A.C_KEIHO_KBN, ");
        bf.append               (SikikhKbnConstants.MONITOR_MAX).append(", DECODE(NVL(" + kanmaxTaisyoFlg + ", 0), ");
        bf.append                   ("1, NVL(" + kanmaxSbtCd + ", 101), 0, NULL), ");
        bf.append               (SikikhKbnConstants.MONITOR_MIN).append(", DECODE(NVL(" + kanminTaisyoFlg + ", 0), ");
        bf.append                   ("1, NVL(" + kanminSbtCd + ", 101), 0, NULL), ");
        bf.append               (SikikhKbnConstants.MAINTENANCE_MAX).append(", ");
        bf.append                   ("DECODE(NVL(" + hozmaxTaisyoFlg + ", 0), ");
        bf.append                   ("1, NVL(" + hozmaxSbtCd + ", 101), 0, NULL), ");
        bf.append               (SikikhKbnConstants.MAINTENANCE_MIN).append(", ");
        bf.append                   ("DECODE(NVL(" + hozminTaisyoFlg + ", 0), ");
        bf.append                   ("1, NVL(" + hozminSbtCd + ", 101), 0, NULL)) IS NOT NULL AND ");
        bf.append               ("C.A_KEIHOUSBT_CD <> DECODE(A.C_KEIHO_KBN, ");
        bf.append               (SikikhKbnConstants.MONITOR_MAX).append(", DECODE(NVL(" + kanmaxTaisyoFlg + ", 0), ");
        bf.append                   ("1, NVL(" + kanmaxSbtCd + ", 101), 0, NULL), ");
        bf.append               (SikikhKbnConstants.MONITOR_MIN).append(", DECODE(NVL(" + kanminTaisyoFlg + ", 0), ");
        bf.append                   ("1, NVL(" + kanminSbtCd + ", 101), 0, NULL), ");
        bf.append               (SikikhKbnConstants.MAINTENANCE_MAX).append(", ");
        bf.append                   ("DECODE(NVL(" + hozmaxTaisyoFlg + ", 0), ");
        bf.append                   ("1, NVL(" + hozmaxSbtCd + ", 101), 0, NULL), ");
        bf.append               (SikikhKbnConstants.MAINTENANCE_MIN).append(", ");
        bf.append                   ("DECODE(NVL(" + hozminTaisyoFlg + ", 0), ");
        bf.append                   ("1, NVL(" + hozminSbtCd + ", 101), 0, NULL))) ");
        bf.append           ("OR ");
        bf.append           ("C.A_KEIHOU_CD IS NOT NULL AND DECODE(A.C_KEIHO_KBN, ");
        bf.append               (SikikhKbnConstants.MONITOR_MAX).append(", ");
        bf.append                   ("DECODE(NVL(" + kanmaxTaisyoFlg + ", 0), 1, " + keisokuCd + ", 0, NULL), ");
        bf.append               (SikikhKbnConstants.MONITOR_MIN).append(", ");
        bf.append                   ("DECODE(NVL(" + kanminTaisyoFlg + ", 0), 1, " + keisokuCd + ", 0, NULL), ");
        bf.append               (SikikhKbnConstants.MAINTENANCE_MAX).append(", ");
        bf.append                   ("DECODE(NVL(" + hozmaxTaisyoFlg + ", 0), 1, " + keisokuCd + ", 0, NULL), ");
        bf.append               (SikikhKbnConstants.MAINTENANCE_MIN).append(", ");
        bf.append                   ("DECODE(NVL(" + hozminTaisyoFlg + ", 0), 1, " + keisokuCd + ", 0, NULL)) ");
        bf.append               ("IS NULL ");
        bf.append           ("OR ");
        bf.append           ("C.A_KEIHOU_CD IS NULL AND DECODE(A.C_KEIHO_KBN, ");
        bf.append               (SikikhKbnConstants.MONITOR_MAX).append(", ");
        bf.append                   ("DECODE(NVL(" + kanmaxTaisyoFlg + ", 0), 1, " + keisokuCd + ", 0, NULL), ");
        bf.append               (SikikhKbnConstants.MONITOR_MIN).append(", ");
        bf.append                   ("DECODE(NVL(" + kanminTaisyoFlg + ", 0), 1, " + keisokuCd + ", 0, NULL), ");
        bf.append               (SikikhKbnConstants.MAINTENANCE_MAX).append(", ");
        bf.append                   ("DECODE(NVL(" + hozmaxTaisyoFlg + ", 0), 1, " + keisokuCd + ", 0, NULL), ");
        bf.append               (SikikhKbnConstants.MAINTENANCE_MIN).append(", ");
        bf.append                   ("DECODE(NVL(" + hozminTaisyoFlg + ", 0), 1, " + keisokuCd + ", 0, NULL)) ");
        bf.append               ("IS NOT NULL ");
        bf.append           ("OR ");
        bf.append           ("(C.A_KEIHOU_CD IS NOT NULL AND DECODE(A.C_KEIHO_KBN, ");
        bf.append               (SikikhKbnConstants.MONITOR_MAX).append(", ");
        bf.append                   ("DECODE(NVL(" + kanmaxTaisyoFlg + ", 0), 1, " + keisokuCd + ", 0, NULL), ");
        bf.append               (SikikhKbnConstants.MONITOR_MIN).append(", ");
        bf.append                   ("DECODE(NVL(" + kanminTaisyoFlg + ", 0), 1, " + keisokuCd + ", 0, NULL), ");
        bf.append               (SikikhKbnConstants.MAINTENANCE_MAX).append(", ");
        bf.append                   ("DECODE(NVL(" + hozmaxTaisyoFlg + ", 0), 1, " + keisokuCd + ", 0, NULL), ");
        bf.append               (SikikhKbnConstants.MAINTENANCE_MIN).append(", ");
        bf.append                   ("DECODE(NVL(" + hozminTaisyoFlg + ", 0), 1, " + keisokuCd + ", 0, NULL)) ");
        bf.append               ("IS NOT NULL ");
        bf.append               ("AND ");
        bf.append               ("C.A_KEIHOU_CD <> DECODE(A.C_KEIHO_KBN, ");
        bf.append                   (SikikhKbnConstants.MONITOR_MAX).append(", ");
        bf.append                       ("DECODE(NVL(" + kanmaxTaisyoFlg + ", 0), 1, " + keisokuCd + ", 0, NULL), ");
        bf.append                   (SikikhKbnConstants.MONITOR_MIN).append(", ");
        bf.append                       ("DECODE(NVL(" + kanminTaisyoFlg + ", 0), 1, " + keisokuCd + ", 0, NULL), ");
        bf.append                   (SikikhKbnConstants.MAINTENANCE_MAX).append(", ");
        bf.append                       ("DECODE(NVL(" + hozmaxTaisyoFlg + ", 0), 1, " + keisokuCd + ", 0, NULL), ");
        bf.append                   (SikikhKbnConstants.MAINTENANCE_MIN).append(", ");
        bf.append                       ("DECODE(NVL(" + hozminTaisyoFlg + ", 0), 1, " + keisokuCd + ", 0, NULL))) ");
        bf.append       (") ");
        bf.append   (") ");
        return bf.toString();
    }
}

/*
 * $Log: EsMacroKeihjSQLUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
