package jp.co.ntt_f.ops.client.monitoring.monitoring.commonitormanage.commonitormanage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
// CWK2-0150 PT2 追加行
import jp.co.ntt_f.ops.client.common.gui.StartUpErrorFrame;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.message.cs.monitoring.commonitormanage.opcdivget.OpcDivGetReqBO;
import jp.co.ntt_f.ops.message.cs.monitoring.commonitormanage.opcdivget.OpcDivGetRsltBO;
import jp.co.ntt_f.ops.message.cs.monitoring.commonitormanage.opcdivget.OpcDivGetRsltListBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;

/**
 * <p>[概 要] ブロック支店Ｅｎに対するブロック支店ＣＤと東西ＯＰＣ識別ＣＤ取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスは static メソッドのみ提供しますが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/06/14 CWK2-0150 PT2 対応。</p>
 * <p>[履 歴] 2017/05/23 III-V1-5-1 変更</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 服部 真一
 * @author 2006/06/14 梶村 健太 CWK2-0150 PT2 バグ修正
 * @author 2017/05/23 田頭 翼 III-V1-5-1 変更
 */
public final class OpcSbtDivGet {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * デバッグログを出力するための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(OpcSbtDivGet.class);

    /**
     * 実行機能名です。
     */
    public static final String FUNCTION_NAME = "東西OPC区分取得処理";

    /**
     * 接続に失敗した際に使用する異常ログのメッセージ ID です。
     */
    private static final String ID_CONNECT_ERROR = "LZ00102";

    /**
     * 接続タイムアウトの際に使用する異常ログのメッセージ ID です。
     */
    private static final String ID_TIMEOUT_ERROR = "LZ00103";

    /**
     * システムエラーの場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_LOG = "LZ00104";

    // CWK2-0150 PT2 追加開始
    /**
     * システムエラー時にダイアログに表示するエラーメッセージIDです。
     */
    private static final String SYSTEM_ERROR_DIALOG = "CA01011";
    // CWK2-0150 PT2 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 外部からのインスタンス化を禁止します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private OpcSbtDivGet() {
    }

    /**
     * <p>[概 要] ブロック支店Ｅｎに対するブロック支店ＣＤと東西ＯＰＣ識別ＣＤを取得します。</p>
     * <p>[詳 細] 取得したブロック支店ＣＤと東西ＯＰＣ識別ＣＤを
     *            警報キャッシュの東西ＯＰＣ識別情報マップに書き込みます。</p>
     * <p>[備 考] 特にありません。</p>
     * @throws ComwareAppInitFinException 取得処理に失敗した場合
     */
    public static void getOpcInfo() throws ComwareAppInitFinException {

        if (MHH.isDebug()) {
            MHH.debug("東西ＯＰＣ識別取得機能：開始");
        }

        // 東西ＯＰＣ識別ＣＤ取得要求電文を生成
        OpcDivGetReqBO requestMessege = new OpcDivGetReqBO();

        // 送信元機能名をセット
        requestMessege.setSenderFunctionName(FUNCTION_NAME);
        // 東西ＯＰＣ識別ＣＤを設定
        //TODO
        //requestMessege.setOpcSbtCd(getOpcSbtCd());
        requestMessege.setOpcSbtCd(1);

        try {

            // 通信クライアントを取得
            CommunicationClient commClient = CommunicationClient.getInstance();

            // 要求した応答電文を取得
            //TODO
            //ICsMessage csMessage = commClient.sendReceiveByTempraryPath(requestMessege);

            // 処理結果が正常の場合
            //TODO
            //if (csMessage.isProcessResultNormal()) {
              if (true) {

                // 東西ＯＰＣ識別ＣＤ情報を取得
                //OpcDivGetRsltBO responseMessege = (OpcDivGetRsltBO)csMessage;
                //TODO
                OpcDivGetRsltBO responseMessege = new OpcDivGetRsltBO();
                
                //TODO --start
                List<OpcDivGetRsltListBO> opcList = new ArrayList<>();
                OpcDivGetRsltListBO bo = new OpcDivGetRsltListBO();
                bo.setOpssbtCd(1);
                bo.setSitenCd(1);
                opcList.add(bo);
                bo = new OpcDivGetRsltListBO();
                bo.setOpssbtCd(2);
                bo.setSitenCd(3);
                opcList.add(bo);
                bo = new OpcDivGetRsltListBO();
                bo.setOpssbtCd(2);
                bo.setSitenCd(5);
                opcList.add(bo);
                bo = new OpcDivGetRsltListBO();
                bo.setOpssbtCd(2);
                bo.setSitenCd(6);
                opcList.add(bo);
                bo = new OpcDivGetRsltListBO();
                bo.setOpssbtCd(2);
                bo.setSitenCd(8);
                opcList.add(bo);
                bo = new OpcDivGetRsltListBO();
                bo.setOpssbtCd(1);
                bo.setSitenCd(9);
                opcList.add(bo);
                bo = new OpcDivGetRsltListBO();
                bo.setOpssbtCd(1);
                bo.setSitenCd(10);
                opcList.add(bo);
                responseMessege.setOpcDivGetRsltListBO(opcList);
              //TODO --end

                // 警報キャッシュマネージャを取得
                AlarmCacheManager manager = AlarmCacheManager.getInstance();
                // 警報キャッシュの更新処理のオブジェクトを生成
                OpcSbtDivCacheWriter writer = new OpcSbtDivCacheWriter();

                try {

                    // 警報キャッシュの更新処理を実行
                    manager.writeCache(writer, responseMessege);

                } catch (AlarmCacheException e) {

                    // CWK2-0150 PT2 削除開始
                    //// システム異常ログを出力
                    //FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                    //logHelper.setExecutorName(FUNCTION_NAME);
                    //logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
                    //logHelper.setMessageId(SYSTEM_ERROR_LOG);
                    //logHelper.setException(e);
                    //logHelper.writeLog();
                    // CWK2-0150 PT2 削除終了

                    throw new ComwareAppInitFinException(e, e.getMessage());
                }

                if (MHH.isDebug()) {
                    MHH.debug("東西ＯＰＣ識別取得機能：終了");
                }
            // エラー電文の場合
            } else {

                // CWK2-0150 PT2 削除開始
                //// システム異常ログを出力
                //FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
                //logHelper.setExecutorName(FUNCTION_NAME);
                //logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
                //logHelper.setMessageId(SYSTEM_ERROR_LOG);
                //logHelper.writeLog();
                // CWK2-0150 PT2 削除終了

                throw new ComwareAppInitFinException("The OpcInfo could not be written in the cache");
            }
              //TODO
//        } catch (ClientTimeoutException e) {
//
//            // システム異常ログを出力
//            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
//            logHelper.setExecutorName(FUNCTION_NAME);
//            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
//            logHelper.setMessageId(ID_TIMEOUT_ERROR);
//            logHelper.setMessageValues(new String[] {"端末～業務サーバ"});
//            logHelper.setException(e);
//            logHelper.writeLog();
//
//            // CWK2-0150 PT2 追加開始
//            // システム起動時に失敗した事を通知
//            StartUpErrorFrame.showFrame(FUNCTION_NAME, SYSTEM_ERROR_DIALOG);
//            // CWK2-0150 PT2 追加終了
//            throw new ComwareAppInitFinException(e, e.getMessage());
//        } catch (ConnectException e) {
//
//            // システム異常ログを出力
//            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
//            logHelper.setExecutorName(FUNCTION_NAME);
//            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
//            logHelper.setMessageId(ID_CONNECT_ERROR);
//            logHelper.setMessageValues(new String[] {"端末～業務サーバ"});
//            logHelper.setException(e);
//            logHelper.writeLog();
//
//            // CWK2-0150 PT2 追加開始
//            // システム起動時に失敗した事を通知
//            StartUpErrorFrame.showFrame(FUNCTION_NAME, SYSTEM_ERROR_DIALOG);
//            // CWK2-0150 PT2 追加終了
//            throw new ComwareAppInitFinException(e, e.getMessage());
        } catch (Exception e) {

            // システム異常ログを出力
            FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
            logHelper.setExecutorName(FUNCTION_NAME);
            logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
            logHelper.setMessageId(SYSTEM_ERROR_LOG);
            logHelper.setException(e);
            logHelper.writeLog();

            // CWK2-0150 PT2 追加開始
            // システム起動時に失敗した事を通知
            StartUpErrorFrame.showFrame(FUNCTION_NAME, SYSTEM_ERROR_DIALOG);
            // CWK2-0150 PT2 追加終了
            throw new ComwareAppInitFinException(e, e.getMessage());
        }

    }

    /**
     * <p>[概 要] 東西ＯＰＣ識別ＣＤを取得します。</p>
     * <p>[詳 細] 端末共通情報から取得した接続先ＯＰＣ区分で接続確認を行い、接続されている場合その区分を
     *            返します。接続されていない場合は、他の区分で接続確認を行い、接続されている場合その区分を
     *            返します。いずれにも接続されていない場合は、例外を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西ＯＰＣ識別ＣＤ
     * @exception ComwareAppInitFinException 常駐パスが東・西どちらにも接続されていない場合
     */
    private static int getOpcSbtCd() throws ComwareAppInitFinException {

        // 端末共通情報より接続先ＯＰＣ区分取得
        int opcKbn = Integer.parseInt((ClientCommonInfo.getInstance()).getConnOpcKbn());
        if (MHH.isDebug()) {
            MHH.debug("【端末共通情報より取得した接続ＯＰＣ区分：" + opcKbn + "】");
        }

        switch (opcKbn) {

            // 東・西でない場合
            case OpsSbtCdConstants.OTHERS:
            // 東の場合
            case OpsSbtCdConstants.EAST:
                // 常駐パス（東）に接続されている場合
                if (CommunicationClient.getInstance().isConnected(OpsSbtCdConstants.EAST)) {
                    // 東ＯＰＣ
                    if (MHH.isDebug()) {
                        MHH.debug("【接続確認の結果（" + OpsSbtCdConstants.EAST + "）を設定します。】");
                    }
                    return OpsSbtCdConstants.EAST;

                // 常駐パス（西）に接続されている場合
                } else if (CommunicationClient.getInstance().isConnected(OpsSbtCdConstants.WEST)) {
                    // III-V1-5-1 修正開始
                    // // 西ＯＰＣ
                    // if (MHH.isDebug()) {
                    //     MHH.debug("【接続確認の結果（" + OpsSbtCdConstants.WEST + "）を設定します。】");
                    // }
                    // return OpsSbtCdConstants.WEST;
                    return OpsSbtCdConstants.EAST;
                    // III-V1-5-1 修正終了
                // 東・西どちらにも接続されていない場合
                } else {
                    // CWK2-0150 PT2 追加開始
                    // システム起動時に失敗した事を通知
                    StartUpErrorFrame.showFrame(FUNCTION_NAME, SYSTEM_ERROR_DIALOG);
                    // CWK2-0150 PT2 追加終了
                    throw new ComwareAppInitFinException("The OpcKbn could not be be acquired");
                }

            // 西の場合
            case OpsSbtCdConstants.WEST:
                // 常駐パス（西）に接続されている場合
                if (CommunicationClient.getInstance().isConnected(OpsSbtCdConstants.WEST)) {
                    // 西ＯＰＣ
                    if (MHH.isDebug()) {
                        MHH.debug("【接続確認の結果（" + OpsSbtCdConstants.WEST + "）を設定します。】");
                    }
                    return OpsSbtCdConstants.WEST;

                // 常駐パス（東）に接続されている場合
                } else if (CommunicationClient.getInstance().isConnected(OpsSbtCdConstants.EAST)) {
                    // III-V1-5-1 修正開始
                    // // 東ＯＰＣ
                    // if (MHH.isDebug()) {
                    //     MHH.debug("【接続確認の結果（" + OpsSbtCdConstants.EAST + "）を設定します。】");
                    // }
                    // return OpsSbtCdConstants.EAST;
                    return OpsSbtCdConstants.WEST;
                    // III-V1-5-1 修正終了

                // 東・西どちらにも接続されていない場合
                } else {
                    // CWK2-0150 PT2 追加開始
                    // システム起動時に失敗した事を通知
                    StartUpErrorFrame.showFrame(FUNCTION_NAME, SYSTEM_ERROR_DIALOG);
                    // CWK2-0150 PT2 追加終了
                    throw new ComwareAppInitFinException("The OpcKbn could not be be acquired");
                }
            default:
                // CWK2-0150 PT2 追加開始
                // システム起動時に失敗した事を通知
                StartUpErrorFrame.showFrame(FUNCTION_NAME, SYSTEM_ERROR_DIALOG);
                // CWK2-0150 PT2 追加終了
                throw new ComwareAppInitFinException("The OpcKbn could not be be acquired");
        }
    }

    /**
     * <p>[概 要] 東西ＯＰＣ識別マップ更新処理のライターです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision$</p>
     * @author 服部 真一
     */
    private static final class OpcSbtDivCacheWriter extends AbstractAlarmCacheWriter {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id$";

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        protected OpcSbtDivCacheWriter() {
        }

        /**
         * <p>[概 要] 警報キャッシュの東西ＯＰＣ識別情報マップに書き込みます。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param writeHelper 警報キャッシュを更新する際に使用するヘルパーオブジェクト
         */
        public void writeCache(Object writeHelper) {

            if (MHH.isDebug()) {
                MHH.debug("東西ＯＰＣ識別マップ更新処理：開始");
            }

            // 東西ＯＰＣ識別ＣＤ取得の結果電文にキャスト
            OpcDivGetRsltBO opcDivGetRsltBO = (OpcDivGetRsltBO) writeHelper;
            // 東西ＯＰＣ識別ＣＤ情報のリスト取得
            List opcDivGetRsltList = opcDivGetRsltBO.getOpcDivGetRsltListBO();

            // 東西ＯＰＣ識別ＣＤ情報のリスト件数分処理繰返し
            for (Iterator ite = opcDivGetRsltList.iterator(); ite.hasNext();) {

                // 特定作業中状態取得の結果電文取得
                OpcDivGetRsltListBO bo = (OpcDivGetRsltListBO) ite.next();

                // 警報キャッシュの東西ＯＰＣ識別情報マップに東西ＯＰＣ識別ＣＤ取得情報を格納
                putOpcInfoMap(bo.getSitenCd(), bo.getOpssbtCd());
            }

            if (MHH.isDebug()) {
                MHH.debug("東西ＯＰＣ識別マップ更新処理：終了");
            }

        }
    }
}

/*
 * $Log$
 */