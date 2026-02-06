package jp.co.ntt_f.ops.client.monitoring.common.termmanage.util;

import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 端末管理画面で使用するユーティリティメソッドコレクションです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスは static メソッドのみ提供しますが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 直樹
 */
public final class TermManageUtil {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TermManageUtil.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタ。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス生成を禁止します。</p>
     */
    private TermManageUtil() {
    }

    /**
     * <p>[概 要] 更新を行う為の運用状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 切替・切戻し状態は論理NULL値が返却されます。</p>
     * @param  userKbn ユーザ区分CD
     * @return 運用状態
     */
    public static int getUpdOperation(int userKbn) {

        // 端末共通情報を取得する
        ClientCommonInfo info = ClientCommonInfo.getInstance();

        // デバッガ
        MessageHandlingHelper mhh
            = MessageHandlerUtil.getMessageHandlingHelper(TermManageUtil.class);

        // 東西激甚フラグを取得する
        int eastSvreFlg = info.getEastOpcSvreFlag();
        int westSvreFlg = info.getWestOpcSvreFlag();

        if (mhh.isDebug()) {
            mhh.debug("START >>> 更新用運用状態の判定");
            mhh.debug("端末共通情報(激甚フラグ)： EAST >>> " + eastSvreFlg + " WEST >>> " + westSvreFlg);
        }

        // 運用状態
        int operation = NullValueConstants.INT_NULL;

        switch (userKbn) {
            // 統制（お客様端末）
            case UserDivCdConstants.CUSTOMER_USER :

                if (mhh.isDebug()) {
                    mhh.debug(" USER >>> 統制（お客様端末）");
                }

                if (eastSvreFlg == GekijinFlgConstants.USUALLY_OPERATION
                     || westSvreFlg == GekijinFlgConstants.USUALLY_OPERATION) {

                    // 通常運用のフラグを返却
                    operation = GekijinFlgConstants.USUALLY_OPERATION;

                } else if (eastSvreFlg == GekijinFlgConstants.SEVERE_OPERATION
                             || westSvreFlg == GekijinFlgConstants.SEVERE_OPERATION) {

                    // 激甚運用のフラグを返却
                    operation = GekijinFlgConstants.SEVERE_OPERATION;
                }
                break;

            // 災対・情報表示・お客様監視
            case UserDivCdConstants.RESCUE_TERMINAL_USER :
            case UserDivCdConstants.INFO_TERMINAL_USER :
            case UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER :

                if (!info.isCommunicationAllAreasClient()) {

                    if (mhh.isDebug()) {
                        mhh.debug(" USER >>> 災対（片足）");
                    }

                    if (eastSvreFlg == GekijinFlgConstants.USUALLY_OPERATION
                         || westSvreFlg == GekijinFlgConstants.USUALLY_OPERATION) {

                        // 通常運用のフラグを返却
                        operation = GekijinFlgConstants.USUALLY_OPERATION;

                    } else if (eastSvreFlg == GekijinFlgConstants.SEVERE_OPERATION
                                 || westSvreFlg == GekijinFlgConstants.SEVERE_OPERATION) {

                        // 激甚運用のフラグを返却
                        operation = GekijinFlgConstants.SEVERE_OPERATION;
                    }
                } else {

                    if (mhh.isDebug()) {
                        mhh.debug(" USER >>> 災対（両足）");
                    }

                    if (// 東:通常運用 且つ 西:通常運用
                            eastSvreFlg == GekijinFlgConstants.USUALLY_OPERATION
                         && westSvreFlg == GekijinFlgConstants.USUALLY_OPERATION
                         // 東:通常運用 且つ 西:論理NULL
                         || eastSvreFlg == GekijinFlgConstants.USUALLY_OPERATION
                         && westSvreFlg == NullValueConstants.INT_NULL
                         // 東:論理NULL 且つ 西:通常運用
                         || eastSvreFlg == NullValueConstants.INT_NULL
                         && westSvreFlg == GekijinFlgConstants.USUALLY_OPERATION) {

                        // 通常運用のフラグを返却
                        operation = GekijinFlgConstants.USUALLY_OPERATION;

                    } else if (eastSvreFlg == GekijinFlgConstants.SEVERE_OPERATION
                            || westSvreFlg == GekijinFlgConstants.SEVERE_OPERATION) {

                        // 激甚運用のフラグを返却
                        operation = GekijinFlgConstants.SEVERE_OPERATION;
                    }
                }
                break;

            // 不正なユーザ
            default :
                if (mhh.isDebug()) {
                    mhh.debug("### ユーザ区分CDが不正です ###");
                }
                break;
        }

        if (mhh.isDebug()) {
            mhh.debug(" OPERATION >>> " + Integer.toString(operation));
        }

        // 運用状態を返却
        return operation;
    }
}

/*
 * $Log: TermManageUtil.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
