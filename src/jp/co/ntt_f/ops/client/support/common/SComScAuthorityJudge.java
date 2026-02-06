package jp.co.ntt_f.ops.client.support.common;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対応基本・対応履歴テーブル更新権限チェックのユーティリティクラスです。</p>
 * <p>[詳 細] 対応基本・対応履歴 各テーブルへの更新権限チェックを行います。<br>
 * 取得した対応基本情報のユーザ区分と発行者ブロック支店ＣＤと
 * 対応情報更新パラメータ・ユーザ区分と発行者ブロック支店ＣＤを比較し
 * 更新権限のチェックを行ないます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 瀬尾 高史
 */
public class SComScAuthorityJudge  {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComScAuthorityJudge.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 実行機能名を格納し、返却します。
     */
    private static final String FUNCTION_NAME = "対応基本・対応履歴テーブル更新権限チェック";

    /**
     * 権限タイプ.「無条件に可」です。
     */
    private static final int A_OO = 1;

    /**
     * 権限タイプ.「同一ブロック支店の場合のみ可」です。
     */
    private static final int A_OX = 2;

    /**
     * 権限タイプ.「不可」です。
     */
    private static final int A_XX = 3;

    /**
     * 更新権限を決定するための情報を保持する2次元配列です。<br>
     *
     * [発行者のタイプを決定する配列][発行者のタイプを決定する配列]<br>
     * 上記の二つの値を指定することにより、権限タイプを決定できます。<br>
     */
    private static final int[][] C_PB =
    {
        {A_OO, A_OO, A_XX, A_OO, A_XX, A_OO, A_XX, A_OO, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX},
        {A_OO, A_OO, A_XX, A_OO, A_XX, A_OO, A_XX, A_OO, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX},
        {A_OO, A_OO, A_OX, A_OO, A_OX, A_OO, A_OX, A_OO, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX},
        {A_OO, A_OO, A_XX, A_OO, A_XX, A_OO, A_XX, A_OO, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX},
        {A_OO, A_OO, A_OX, A_OO, A_OX, A_OO, A_OX, A_OO, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX},
        {A_OO, A_OO, A_XX, A_OO, A_XX, A_OO, A_XX, A_OO, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX},
        {A_OO, A_OO, A_OX, A_OO, A_OX, A_OO, A_OX, A_OO, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX},
        {A_OO, A_OO, A_XX, A_OO, A_XX, A_OO, A_XX, A_OO, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX},
        {A_OO, A_OO, A_OX, A_OO, A_OX, A_OO, A_OX, A_OO, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX},
        {A_OO, A_OO, A_XX, A_OO, A_XX, A_OO, A_XX, A_OO, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX},
        {A_OO, A_OO, A_OX, A_OO, A_OX, A_OO, A_OX, A_OO, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX},
        {A_OO, A_OO, A_OO, A_OO, A_OO, A_OO, A_OO, A_OO, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX},
        {A_OO, A_OO, A_OO, A_OO, A_OO, A_OO, A_OO, A_OO, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX},
        {A_OO, A_OO, A_OO, A_OO, A_OO, A_OO, A_OO, A_OO, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX},
        {A_OO, A_OO, A_XX, A_OO, A_XX, A_OO, A_XX, A_OO, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX},
        {A_OO, A_OO, A_OO, A_OO, A_OO, A_OO, A_OO, A_OO, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX, A_XX}
    };
    // 以下の発行者のタイプは、このクラスで権限チェックを行うためのみに使用する定数です。
    // 定数クラスの値が変更されても、上記2次元配列との整合性が崩れないために定義します。

    /**
     * 発行者のタイプ.「監視端末」です。
     */
    private static final int UD_MONITOR = 0;

    /**
     * 発行者のタイプ.「統制措置者端末」です。
     */
    private static final int UD_MANAGEMENT = 1;

    /**
     * 発行者のタイプ.「災害／情報表示端末.ブロック支店の設定あり」です。
     */
    private static final int UD_DISASTER_BLOCKON = 2;

    /**
     * 発行者のタイプ.「災害／情報表示端末.ブロック支店の設定なし」です。
     */
    private static final int UD_DISASTER_BLOCKOFF = 3;

    /**
     * 発行者のタイプ.「情報表示端末.ブロック支店の設定あり」です。
     */
    private static final int UD_INFO_BLOCKON = 4;

    /**
     * 発行者のタイプ.「情報表示端末.ブロック支店の設定なし」です。
     */
    private static final int UD_INFO_BLOCKOFF = 5;

    /**
     * 発行者のタイプ.「お客様監視端末.ブロック支店の設定あり」です。
     */
    private static final int UD_USRMONI_BLOCKON = 6;

    /**
     * 発行者のタイプ.「お客様監視端末.ブロック支店の設定なし」です。
     */
    private static final int UD_USRMONI_BLOCKOFF = 7;

    /**
     * 発行者のタイプ.「F社ユーザ.ブロック支店の設定あり」です。
     */
    private static final int UD_FCO_BLOCKON = 8;

    /**
     * 発行者のタイプ.「F社ユーザ.ブロック支店の設定なし」です。
     */
    private static final int UD_FCO_BLOCKOFF = 9;

    /**
     * 発行者のタイプ.「FE社ユーザ.ブロック支店の設定あり」です。
     */
    private static final int UD_FECO = 10;

    /**
     * 発行者のタイプ.「メーカユーザ」です。
     */
    private static final int UD_MAKER  = 11;

    /**
     * 発行者のタイプ.「協力会社ユーザ」です。
     */
    private static final int UD_PARTNER = 12;

    /**
     * 発行者のタイプ.「お客様ユーザ」です。
     */
    private static final int UD_CUSTOMER = 13;

    /**
     * 発行者のタイプ.「システム自動」です。
     */
    private static final int UD_SYSTEM = 14;

    /**
     * 発行者のタイプ.「その他」です。
     */
    private static final int UD_ELSE = 15;

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SComScAuthorityJudge.class);

    /**
     * <p>[概 要] 対応基本・対応履歴テーブル更新権限チェックを行います。</p>
     * <p>[詳 細] 判定にて更新権限がないと判断した場合falseを返却します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param selectUserKbn 対象データのユーザー区分コード
     * @param selectSitenCd 対象データの支店コード
     * @param selectCallOrigin 対象データの呼び元？
     * @param loginUserKbnCd ログインユーザーのユーザー区分コード
     * @param loginSitenCd ログインユーザーの支店コード
     * @param loginCallOrigin ログインユーザーの呼び元
     * @return boolean 判定結果 更新権限がないときfalse、あるときtrue
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    public static boolean judge(int selectUserKbn,
            int selectSitenCd,
            int selectCallOrigin,
            int loginUserKbnCd,
            int loginSitenCd,
            int loginCallOrigin)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("#####対応情報・履歴の登録・更新入力判定BC START");
            MHH.debug("###  selectUserKbn(" + selectUserKbn + "), "
                + "selectSitenCd(" + selectSitenCd + "), "
                + "selectCallOrigin(" + selectCallOrigin + "), "
                + "loginUserKbnCd(" + loginUserKbnCd + "), "
                + "loginSitenCd(" + loginSitenCd + "), "
                + "loginCallOrigin(" + loginCallOrigin + ")");
        }

        // 権限タイプを決定します。
        int authorityType = 0;

        int hakkouUserType = UD_ELSE; // 発行者ユーザのタイプ
        int updUserType = UD_ELSE; // 更新者ユーザのタイプ

        // ユーザのタイプを決定します。
        hakkouUserType = judgeUserType(selectUserKbn, selectSitenCd, selectCallOrigin);
        if (MHH.isDebug()) {
            MHH.debug("###  発行者タイプ：" + hakkouUserType);
        }
        updUserType = judgeUserType(loginUserKbnCd, loginSitenCd, loginCallOrigin);
        if (MHH.isDebug()) {
            MHH.debug("###  更新者タイプ：" + updUserType);
        }
        // 更新権限のタイプを決定します。
        authorityType = C_PB[hakkouUserType][updUserType];

        // 更新権限のタイプを元にして、権限の判定を行います。
        if (A_OO == authorityType) {
            // 権限タイプ.「無条件に可」です。
            if (MHH.isDebug()) {
                MHH.debug("###  権限タイプ：無条件に可");
                MHH.debug("#####対応情報・履歴の登録・更新入力判定BC END");
            }
            return true;
        } else if (A_OX == authorityType) {
            // 権限タイプ.「同一ブロック支店の場合のみ可」です。
            if (MHH.isDebug()) {
                MHH.debug("###  権限タイプ：同一ブロック支店の場合のみ可");
                MHH.debug("#####対応情報・履歴の登録・更新入力判定BC END");
            }
            return selectSitenCd == loginSitenCd;
        } else if (A_XX == authorityType) {
            // 権限タイプ.「不可」です。
            if (MHH.isDebug()) {
                MHH.debug("###  権限タイプ：不可");
                MHH.debug("#####対応情報・履歴の登録・更新入力判定BC END");
            }
            return false;
        } else {
            // 権限タイプが上記以外、通常有り得ません。
            if (MHH.isDebug()) {
                MHH.debug("###  権限タイプ：権限タイプ想定外");
                MHH.debug("#####対応情報・履歴の登録・更新入力判定BC END");
            }
            return false;
        }
    }

    /**
     * <p>[概 要] ユーザのタイプを判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userKbn ユーザー区分コード
     * @param shitenCd 支店コード
     * @param callOrigin 呼び元
     * @return ユーザータイプ
     */
    private static int judgeUserType(
            int userKbn,
            int shitenCd,
            int callOrigin) {

        int userType = UD_ELSE; // ユーザのタイプ（返却値)
        if (UserDivCdConstants.MONITORING_TERMINAL_USER == userKbn) {
            // 発行者のタイプ.「監視端末」です。
            userType = UD_MONITOR;
        } else if (UserDivCdConstants.REGULATION_TERMINAL_USER == userKbn) {
            // 発行者のタイプ.「統制措置者端末」です。
            userType = UD_MANAGEMENT;
        } else if (UserDivCdConstants.RESCUE_TERMINAL_USER == userKbn
                && shitenCd != NullValueConstants.INT_NULL) {
            // 発行者のタイプ.「災害／情報表示端末.ブロック支店の設定あり」です。
            userType = UD_DISASTER_BLOCKON;
        } else if (UserDivCdConstants.RESCUE_TERMINAL_USER == userKbn
                && shitenCd == NullValueConstants.INT_NULL) {
            // 発行者のタイプ.「災害／情報表示端末.ブロック支店の設定なし」です。
            userType = UD_DISASTER_BLOCKOFF;
        } else if (UserDivCdConstants.INFO_TERMINAL_USER == userKbn
                && shitenCd != NullValueConstants.INT_NULL) {
            // 発行者のタイプ.「情報表示端末.ブロック支店の設定あり」です。
            userType = UD_INFO_BLOCKON;
        } else if (UserDivCdConstants.INFO_TERMINAL_USER == userKbn
                && shitenCd == NullValueConstants.INT_NULL) {
            // 発行者のタイプ.「情報表示端末.ブロック支店の設定なし」です。
            userType = UD_INFO_BLOCKOFF;
        } else if (UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER == userKbn
                && shitenCd != NullValueConstants.INT_NULL) {
            // 発行者のタイプ.「お客様監視端末.ブロック支店の設定あり」です。
            userType = UD_USRMONI_BLOCKON;
        } else if (UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER == userKbn
                && shitenCd == NullValueConstants.INT_NULL) {
            // 発行者のタイプ.「お客様監視端末.ブロック支店の設定なし」です。
            userType = UD_USRMONI_BLOCKOFF;
        } else if (UserDivCdConstants.F_CO_USER == userKbn
                && shitenCd != NullValueConstants.INT_NULL) {
            // 発行者のタイプ.「F社ユーザ.ブロック支店の設定あり」です。
            userType = UD_FCO_BLOCKON;
        } else if (UserDivCdConstants.F_CO_USER == userKbn
                && shitenCd == NullValueConstants.INT_NULL) {
            // 発行者のタイプ.「F社ユーザ.ブロック支店の設定なし」です。
            userType = UD_FCO_BLOCKOFF;
        } else if (UserDivCdConstants.FE_CO_USER == userKbn) {
            // 発行者のタイプ.「FE社ユーザ.ブロック支店の設定あり」です。
            userType = UD_FECO;
        } else if (UserDivCdConstants.MAKER_USER == userKbn) {
            // 発行者のタイプ.「メーカユーザ」です。
            userType = UD_MAKER;
        } else if (UserDivCdConstants.PERTNER_USER == userKbn) {
            // 発行者のタイプ.「協力会社ユーザ」です。
            userType = UD_PARTNER;
        } else if (UserDivCdConstants.CUSTOMER_USER == userKbn) {
            // 発行者のタイプ.「お客様ユーザ」です。
            userType = UD_CUSTOMER;
        } else if (NullValueConstants.INT_NULL == userKbn) {
            // 発行者のタイプ.「システム自動」です。
            userType = UD_SYSTEM;
        }
        return userType;
    }

    /**
     * <p>[概 要] 実行機能名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }

}

/*
 * $Log: SComScAuthorityJudge.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
