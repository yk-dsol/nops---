package jp.co.ntt_f.ops.client.base.net;

import java.util.Hashtable;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.exception.SevereDestructionException;
// CWK2-0260PT 対応により追加
import jp.co.ntt_f.ops.client.common.gui.StartUpErrorFrame;
// CWK2-0001FC 対応により追加
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
// II-V1-5-2 追加行
import jp.co.ntt_f.ops.publishing.common.services.station.TermRequestLimitManager;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.services.control.ComwareAppInitFinException;
import jp.co.nttcom.raspberry.services.control.IRaspberryInitializer;
import jp.co.nttcom.raspberry.services.control.IRaspberryFinalizer;

/**
 * <p>[概 要] 常駐パスの初期処理及び終了処理を定義します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/02/14 CWK2-0260PT 対応
 *            2006/04/19 CWK2-0001FC 対応。
 *            2012/03/08 II-V1-5-2 変更</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 西村 正英
 * @author 2006/02/14 西村 正英 CWK2-0260PT 対応
 * @author 2006/04/19 西村 正英 CWK2-0001FC 対応
 * @author 林 範そく II-V1-5-2 変更
 */
public final class StationedPathInitFin implements IRaspberryInitializer, IRaspberryFinalizer {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: StationedPathInitFin.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(StationedPathInitFin.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public StationedPathInitFin() {
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 引数の Hashtable に常駐パスの初期設定値を格納しています。</p>
     * <p>[履 歴] 2012/03/08 II-V1-5-2 変更</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 初期処理に必要なパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void initialize(Hashtable args) throws ComwareAppInitFinException {

        // デバック出力の場合
        if (MHH.isDebug()) {

            MHH.debug("常駐パスの処理開始");
        }

        try {

            // 常駐パスの初期処理を実行
            CommunicationClient.getInstance().initializeStationedPath(args);
        } catch (ConnectException e) {

            // 常駐パスを切断
            CommunicationClient commClient = CommunicationClient.getInstance();
            commClient.closeEastOpcPath(true);
            commClient.closeWestOpcPath(true);

            // 端末共通情報を取得
            ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();

            // システム異常ログを出力
            FatalErrorLogHelper fatalLogHelper = new FatalErrorLogHelper();
            fatalLogHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
            fatalLogHelper.setMessageId("CJ01001");
            fatalLogHelper.setMessageValues(new String[]{String.valueOf(clientInfo.getEastOpcSvreFlag()),
                                                         String.valueOf(clientInfo.getWestOpcSvreFlag())});
            fatalLogHelper.setException(e);
            fatalLogHelper.writeLog();

            // システム起動時に失敗した事を通知
            StartUpErrorFrame.showFrame("常駐パス接続エラー", "CJ01001");
            throw new ComwareAppInitFinException("StationedPath connection error of initialize.");
        } catch (SevereDestructionException e) {

            // 常駐パスを切断
            CommunicationClient commClient = CommunicationClient.getInstance();
            commClient.closeEastOpcPath(true);
            commClient.closeWestOpcPath(true);

            // II-V1-5-2 追加開始
            if (CommunicationClient.GEKIJIN_FLAG_FAILED_MESSAGE.equals(e.getMessage())) {
            // 配信サーバの端末要求処理同時実行数制御により、
            // 激甚フラグ取得ができなかった場合はダイアログ表示後、APを停止します。
                StartUpErrorFrame.showFrame(
                                    "クライアント基底機能",
                                    TermRequestLimitManager.FAILED_DIALOG_MESSAGE_ID);
                throw new ComwareAppInitFinException(e.getMessage());
            }
            // II-V1-5-2 追加終了

            // 端末共通情報を取得
            ClientCommonInfo clientInfo = ClientCommonInfo.getInstance();

            // システム異常ログを出力
            FatalErrorLogHelper fatalLogHelper = new FatalErrorLogHelper();
            fatalLogHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
            fatalLogHelper.setMessageId("CJ01004");
            fatalLogHelper.setMessageValues(new String[]{String.valueOf(clientInfo.getEastOpcSvreFlag()),
                                                         String.valueOf(clientInfo.getWestOpcSvreFlag())});
            fatalLogHelper.setException(e);
            fatalLogHelper.writeLog();

            // システム起動時に失敗した事を通知
            // CWK2-0001FC 修正開始
//            StartUpErrorFrame.showFrame("激甚フラグエラー", "CJ01002");
            String eastOpcSvreFlag;
            if (clientInfo.getEastOpcSvreFlag() == NullValueConstants.INT_NULL) {

                eastOpcSvreFlag = null;
            } else {

                eastOpcSvreFlag = String.valueOf(clientInfo.getEastOpcSvreFlag());
            }

            String westOpcSvreFlag;
            if (clientInfo.getWestOpcSvreFlag() == NullValueConstants.INT_NULL) {

                westOpcSvreFlag = null;
            } else {

                westOpcSvreFlag = String.valueOf(clientInfo.getWestOpcSvreFlag());
            }
            StartUpErrorFrame.showFrame("激甚フラグエラー", "CJ01004", new String[]{eastOpcSvreFlag, westOpcSvreFlag});
            // CWK2-0001FC 修正終了
            throw new ComwareAppInitFinException("eastOpcSvreFlag and westOpcSvreFlag error of initialize.");
        } catch (Exception e) {

            // 常駐パスを切断
            CommunicationClient commClient = CommunicationClient.getInstance();
            commClient.closeEastOpcPath(true);
            commClient.closeWestOpcPath(true);

            // システム異常ログを出力
            FatalErrorLogHelper fatalLogHelper = new FatalErrorLogHelper();
            fatalLogHelper.setUserId(AdhocConfigMap.get(AdhocConfigMapKeys.BASE_USER_ID));
            fatalLogHelper.setMessageId("CZ00102");
            fatalLogHelper.setException(e);
            fatalLogHelper.writeLog();

            // システム起動時に失敗した事を通知
            StartUpErrorFrame.showFrame("システム異常", "CZ00102");
            throw new ComwareAppInitFinException("Client system error of initialize.");
        }
    }

    /**
     * <p>[概 要] 終了処理を実行します。</p>
     * <p>[詳 細] 常駐パスを切断します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param args 終了処理に必要なパラメータを格納した Hashtable
     * @throws ComwareAppInitFinException 初期処理に失敗した場合
     */
    public void terminate(Hashtable args) throws ComwareAppInitFinException {

        // デバック出力の場合
        if (MHH.isDebug()) {

            MHH.debug("常駐パスの処理終了");
        }
        // 常駐パスの終了処理を実行
        CommunicationClient commClient = CommunicationClient.getInstance();
        commClient.finalizeStationedPath();
    }
}

/*
 * $Log: StationedPathInitFin.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */