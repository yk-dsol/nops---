package jp.co.ntt_f.ops.base.util.misc;

import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;

/**
 * <p>[概 要] ユーザ情報に関するユーティリティメソッドのコレクションです。</p>
 * <p>[詳 細] ユーザ情報に基づく条件判定のためのユーティリティメソッドを提供します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスは static メソッドのみ提供しますが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西村 正英
 */
public final class UserInfoUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UserInfoUtil.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 激甚区分が「東激甚運用中」であることを示します。
     */
    private static final String SEVERE_KBN_EAST = "1";

    /**
     * 激甚区分が「西激甚運用中」であることを示します。
     */
    private static final String SEVERE_KBN_WEST = "2";

    /**
     * 激甚区分が「通常運用中」であることを示します。
     */
    private static final String SEVERE_KBN_USUALLY = "0";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private UserInfoUtil() {
    }

    /**
     * <p>[概 要] 全国監視端末かどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param blckBrnchCd ブロック支店コード
     * @param estOpcIntnsFlg 東 OPC 激甚フラグ
     * @param wstOpcIntnsFlg 西 OPC 激甚フラグ
     * @param userKbnCd ユーザ区分コード
     * @return 全国監視端末なら true、そうでなければ false
     */
    public static boolean isAllAreasClient(
        int[] blckBrnchCd,
        int estOpcIntnsFlg,
        int wstOpcIntnsFlg,
        int userKbnCd
    ) {

        switch (userKbnCd) {
        case UserDivCdConstants.MONITORING_TERMINAL_USER:
        case UserDivCdConstants.REGULATION_TERMINAL_USER:
            // 監視端末ユーザ、または統制措置端末ユーザの場合は激甚フラグが激甚運用中かどうかを返す。
            return (GekijinFlgConstants.SEVERE_OPERATION == estOpcIntnsFlg
                        || GekijinFlgConstants.SEVERE_OPERATION == wstOpcIntnsFlg);
        case UserDivCdConstants.RESCUE_TERMINAL_USER:
        case UserDivCdConstants.INFO_TERMINAL_USER:
        case UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER:
            // 災害対策用端末ユーザまたは情報表示端末ユーザまたはお客様監視端末ユーザの場合は
            // ブロック支店コードが設定されているかどうかをかえす。
            return (blckBrnchCd == null);
        case UserDivCdConstants.CUSTOMER_USER:
            // お客様ユーザの場合は無条件に全国監視端末とする。
            return true;
        default:
            return false;
        }

    }

    /**
     * <p>[概 要] ログイン可能ユーザかどうかを返します。</p>
     * <p>[詳 細] 設備監視システムを利用できるユーザかどうかを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userKbnCd ユーザ区分コード
     * @return ログイン可能ユーザなら true、そうでなければ false
     */
    public static boolean isAvailableUser(int userKbnCd) {

        switch (userKbnCd) {
        case UserDivCdConstants.MONITORING_TERMINAL_USER:
        case UserDivCdConstants.REGULATION_TERMINAL_USER:
        case UserDivCdConstants.RESCUE_TERMINAL_USER:
        case UserDivCdConstants.INFO_TERMINAL_USER:
        case UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER:
        case UserDivCdConstants.CUSTOMER_USER:
            return true;
        default:
            return false;
        }

    }

    /**
     * <p>[概 要] 監視端末ユーザかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userKbnCd ユーザ区分コード
     * @return 監視端末ユーザなら true、そうでなければ false
     */
    public static boolean isMonitoringTerminalUser(int userKbnCd) {
        return (userKbnCd == UserDivCdConstants.MONITORING_TERMINAL_USER);
    }

    /**
     * <p>[概 要] 統制措置端末ユーザかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userKbnCd ユーザ区分コード
     * @return 統制措置端末ユーザなら true、そうでなければ false
     */
    public static boolean isRegulationTerminalUser(int userKbnCd) {
        return (userKbnCd == UserDivCdConstants.REGULATION_TERMINAL_USER);
    }

    /**
     * <p>[概 要] お客様ユーザかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userKbnCd ユーザ区分コード
     * @return お客様ユーザなら true、そうでなければ false
     */
    public static boolean isCustomerUser(int userKbnCd) {
        return (userKbnCd == UserDivCdConstants.CUSTOMER_USER);
    }

    /**
     * <p>[概 要] 個人ユーザとして識別されているかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param personalUserNm 個人氏名（漢字）
     * @return 個人ユーザとして識別されているなら true、そうでなければ false
     */
    public static boolean isPersonalized(String personalUserNm) {
        return (personalUserNm != null);
    }

    /**
     * <p>[概 要] 激甚区分を返します。</p>
     * <p>[詳 細] 地図 AP に引き渡す激甚区分を判定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param estOpcIntnsFlg 東 OPC 激甚フラグ
     * @param wstOpcIntnsFlg 西 OPC 激甚フラグ
     * @return 激甚区分
     */
    public static String getSvreKbn(int estOpcIntnsFlg,
                                    int wstOpcIntnsFlg) {

        // 東OPC激甚フラグが激甚運用中の場合
        if (GekijinFlgConstants.SEVERE_OPERATION == estOpcIntnsFlg) {
            return SEVERE_KBN_EAST;
        // 西OPC激甚フラグが激甚運用中の場合
        } else if (GekijinFlgConstants.SEVERE_OPERATION == wstOpcIntnsFlg) {
            return SEVERE_KBN_WEST;
        // 上記以外の場合
        } else {
            return SEVERE_KBN_USUALLY;
        }

    }

}

/*
 * $Log: UserInfoUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
