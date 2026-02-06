package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import java.sql.SQLException;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessTransactionComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.AbstractMACSAirconRemoteCtrlRequestMsgBO;
//CWK2-0228PT2 追加開始
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.IOpeStatGetInfo;
//CWK2-0228PT2 追加終了
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.MACSAirconOpeStatGetStationReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.MACSAirconOpeStatGetStationReqMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 運転状態取得常駐処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/10 伊藤 正顕 CWK2-0011 SP 対応。
              2006/05/09 梅崎 聡 CWK2-0168 SI4 対応。
              2006/05/19 梅崎 聡 CWK2-0083 SP 対応。
              2006/08/22 瀧宮 善正 CWK2-0228PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 * @author 2006/04/10 伊藤 正顕 CWK2-0011 SP 故障対応
 * @author 2006/05/09 梅崎 聡 CWK2-0168 SI4 故障対応
 * @author 2006/05/19 梅崎 聡 CWK2-0083 SP 故障対応
 * @author 2006/08/22 瀧宮 善正 CWK2-0228PT2 故障対応
 */
public class OpeStatGetStationCtrlBT
        extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpeStatGetStationCtrlBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(OpeStatGetStationCtrlBT.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＭＡＣＳ空調遠隔制御";

    /**
     * リソースの解放に失敗した場合に出力する警告ログのメッセージＩＤです。
     */
    private static final String RELEASE_ERROR = "LZ00110";

    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String CONNECTION_TIMEOUT_ERROR = "LZ00112";

    /**
     * 接続の取得に失敗した場合に出力する画面用のメッセージ ID です。
     */
    private static final String C_CONNECTION_TIMEOUT_ERROR = "CZ00108";


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpeStatGetStationCtrlBT() {

        super();
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public OpeStatGetStationCtrlBT(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] 運転状態取得常駐処理処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        // データソースコントローラ
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        DBConnection conn = null;
        // クライアント要求電文
        MACSAirconOpeStatGetStationReqMsgBO req
                = (MACSAirconOpeStatGetStationReqMsgBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // クライアント応答電文
        MACSAirconOpeStatGetStationReplyMsgBO reply
                = (MACSAirconOpeStatGetStationReplyMsgBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

        if (MHH.isDebug()) {
            MHH.debug("運転状態取得常駐処理（開始）");
        }

        try {
            // ＤＢコネクション
            conn = dscProxy.getDBConnection(req.getOpcSbtCd());
            if (conn == null) {
                // システム異常ログ
                writeFatalLog(context);

                // 応答電文
                reply.setDialogMessageId(C_CONNECTION_TIMEOUT_ERROR);
                reply.setDialogMessage(MessageHandlerUtil.getMessage(C_CONNECTION_TIMEOUT_ERROR));
                // 処理ステータス「異常」
                reply.setProcessResult(ProcessResultConstants.ERROR);
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, reply);

                throw new EscapeBusinessComponentException();
            }
            context.put(DB_CONNECTION_KEY, conn);

            // CWK2-0083 SP 削除開始
//          /*
//           * 運転状態取得処理
//           */
//          // 要求パラメータ
//          ReqMACSAirconOpeStatGetParamBO reqMACSAirconOpeStatGetParamBO
//                  = new ReqMACSAirconOpeStatGetParamBO(req);
//          context.put(ReqMACSAirconOpeStatGetParamBO.PARAM_KEY,
//                  reqMACSAirconOpeStatGetParamBO);
//          // 応答パラメータ
//          ReplyMACSAirconOpeStatGetParamBO replyMACSAirconOpeStatGetParamBO
//                  = new ReplyMACSAirconOpeStatGetParamBO();
//          context.put(ReplyMACSAirconOpeStatGetParamBO.PARAM_KEY,
//                  replyMACSAirconOpeStatGetParamBO);
//          // コンポーネント実行
//          doMACSAirconOpeStatGet(reqMACSAirconOpeStatGetParamBO,
//                  replyMACSAirconOpeStatGetParamBO, context);
            // CWK2-0083 SP 削除終了

            /*
             * 画面初期表示処理
             */
            // 要求パラメータ
            ReqMACSAirconScrInitDispParamBO reqMACSAirconScrInitDispParamBO
                    = new ReqMACSAirconScrInitDispParamBO(req);
            context.put(ReqMACSAirconScrInitDispParamBO.PARAM_KEY,
                    reqMACSAirconScrInitDispParamBO);
            // 応答パラメータ
            ReplyMACSAirconScrInitDispParamBO replyMACSAirconScrInitDispParamBO
                    = new ReplyMACSAirconScrInitDispParamBO();
            context.put(ReplyMACSAirconScrInitDispParamBO.PARAM_KEY,
                    replyMACSAirconScrInitDispParamBO);
            // コンポーネント実行
            doMACSAirconScrInitDisp(reqMACSAirconScrInitDispParamBO,
                    replyMACSAirconScrInitDispParamBO, context);

            // CWK2-0083 SP 追加開始
            /*
             * 運転状態取得処理
             */
            // 要求パラメータ
            ReqMACSAirconOpeStatGetParamBO reqMACSAirconOpeStatGetParamBO
                    = new ReqMACSAirconOpeStatGetParamBO(req);
            context.put(ReqMACSAirconOpeStatGetParamBO.PARAM_KEY,
                    reqMACSAirconOpeStatGetParamBO);
            // 応答パラメータ
            ReplyMACSAirconOpeStatGetParamBO replyMACSAirconOpeStatGetParamBO
                    = new ReplyMACSAirconOpeStatGetParamBO();
            context.put(ReplyMACSAirconOpeStatGetParamBO.PARAM_KEY,
                    replyMACSAirconOpeStatGetParamBO);
            // コンポーネント実行
            doMACSAirconOpeStatGet(reqMACSAirconOpeStatGetParamBO,
                    replyMACSAirconOpeStatGetParamBO, context);
            // CWK2-0083 SP 追加終了

            // コミット
            conn.commit();
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (EscapeBusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            if (MHH.isDebug()) {
                reply.toString();
            }
            throw e;
        } catch (BusinessComponentException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException es) {
                    throw new BusinessComponentException(es.getMessage(), es);
                }
            }
            if (MHH.isDebug()) {
                reply.toString();
            }
            throw e;
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    writeWarningLog(context, e);
                }
            }

            if (MHH.isDebug()) {
                MHH.debug("運転状態取得常駐処理（終了）");
            }
        }

        // 結果を設定
        setResult(reply, context);
    }


    /**
     * <p>[概 要] 機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機能名
     */
    public String getFunctionName() {

        return FUNCTION_NAME;
    }


    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    private void writeFatalLog(BusinessComponentContext context) {

        AbstractCsMessage req
                = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(CONNECTION_TIMEOUT_ERROR);
        logHelper.writeLog();
    }


    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @param e 警告ログの出力原因となった例外
     */
    private void writeWarningLog(BusinessComponentContext context, Exception e) {

        AbstractCsMessage req
                = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        WarningLogHelper logHelper = new WarningLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(RELEASE_ERROR);
        logHelper.setException(e);
        logHelper.writeLog();
    }


    /**
     * <p>[概 要] 運転状態取得処理を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqParamBO 運転状態取得処理（要求）パラメータ
     * @param replyParamBO 運転状態取得処理（応答）パラメータ
     * @param context ビジネスコンポネントコンテキスト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void doMACSAirconOpeStatGet(ReqMACSAirconOpeStatGetParamBO reqParamBO,
            ReplyMACSAirconOpeStatGetParamBO replyParamBO,
            BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // クライアント要求電文
        MACSAirconOpeStatGetStationReqMsgBO reqMsg
                = (MACSAirconOpeStatGetStationReqMsgBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // クライアント応答電文
        MACSAirconOpeStatGetStationReplyMsgBO replyMsg
                = (MACSAirconOpeStatGetStationReplyMsgBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

        //CWK2-0228PT2 修正開始
//        // CWK2-0011SP 修正開始
//        if (reqMsg.isRequestLimitFlg()) {
//        // 装置要求数制限オーバーの場合
//        // CWK2-0011SP 修正終了
//        // 要求パラメータ
//        // 画面ID
//        reqParamBO.setGamenId(reqMsg.getGamenId());
//        // セッションID
//        reqParamBO.setSessId(reqMsg.getSessionId());
//        // 監視装置ID
//        reqParamBO.setSotiId(reqMsg.getSotiId());
//        // 運転状態グループID
//        reqParamBO.setUntngId(reqMsg.getUntngId());
//
//        try {
//            // コンポーネント
//            MACSAirconOpeStatGetBC bc = new MACSAirconOpeStatGetBC(context);
//            bc.action();
//        } catch (EscapeBusinessComponentException e) {
//            // 処理結果
//            replyMsg.setProcessResult(replyParamBO.getProcessResult());
//            // ダイアログメッセージID
//            replyMsg.setDialogMessageId(replyParamBO.getDialogMessageId());
//            // メッセージ
//            replyMsg.setDialogMessage(replyParamBO.getDialogMessage());
//
//            throw e;
//        }
        if (!reqMsg.isRequestLimitFlg()
                && reqMsg.getOpeStatKomokuKekka() == IOpeStatGetInfo.OPESTATKOMOKU_KEKKA_ARI) {
            // 装置要求数制限無かつ運転状態取得無の場合

            // 要求パラメータ
            // 画面ID
            reqParamBO.setGamenId(reqMsg.getGamenId());
            // セッションID
            reqParamBO.setSessId(reqMsg.getSessionId());
            // 監視装置ID
            reqParamBO.setSotiId(reqMsg.getSotiId());
            // 運転状態グループID
            reqParamBO.setUntngId(reqMsg.getUntngId());

            try {
                // コンポーネント
                MACSAirconOpeStatGetBC bc = new MACSAirconOpeStatGetBC(context);
                bc.action();
            } catch (EscapeBusinessComponentException e) {
                // 処理結果
                replyMsg.setProcessResult(replyParamBO.getProcessResult());
                // ダイアログメッセージID
                replyMsg.setDialogMessageId(replyParamBO.getDialogMessageId());
                // メッセージ
                replyMsg.setDialogMessage(replyParamBO.getDialogMessage());

               throw e;
            }
        }
        //CWK2-0228PT2 修正終了
    }


    /**
     * <p>[概 要] 画面初期表示処理を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqParamBO 画面初期表示処理（要求）パラメータ
     * @param replyParamBO 画面初期表示処理（応答）パラメータ
     * @param context ビジネスコンポネントコンテキスト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void doMACSAirconScrInitDisp(
            ReqMACSAirconScrInitDispParamBO reqParamBO,
            ReplyMACSAirconScrInitDispParamBO replyParamBO,
            BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // クライアント要求電文
        MACSAirconOpeStatGetStationReqMsgBO reqMsg
                = (MACSAirconOpeStatGetStationReqMsgBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // クライアント応答電文
        MACSAirconOpeStatGetStationReplyMsgBO replyMsg
                = (MACSAirconOpeStatGetStationReplyMsgBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

        // 要求パラメータ
        // 画面ID
        reqParamBO.setGamenId(reqMsg.getGamenId());
        // セッションID
        reqParamBO.setSessId(reqMsg.getSessionId());
        // 要求管理ID
        reqParamBO.setYoukyukId(reqMsg.getYoukyukId());
        // 監視装置ID
        reqParamBO.setSotiId(reqMsg.getSotiId());
        // 起動元区分（運転状態取得常駐）
        reqParamBO.setStartKbn(AbstractMACSAirconRemoteCtrlRequestMsgBO.STARTKBN_OPESTATGETSTATION);
        // CWK2-0168 SI4 追加開始
        // 前回取得日時
        reqParamBO.setBeforeGetTime(reqMsg.getBeforeGetTime());
        // CWK2-0168 SI4 追加終了

        try {
            // コンポーネント
            MACSAirconScrInitDispBC bc
                    = new MACSAirconScrInitDispBC(context);
            bc.action();
        } catch (EscapeBusinessComponentException e) {
            // 処理結果
            replyMsg.setProcessResult(replyParamBO.getProcessResult());
            // ダイアログメッセージID
            replyMsg.setDialogMessageId(replyParamBO.getDialogMessageId());
            // メッセージ
            replyMsg.setDialogMessage(replyParamBO.getDialogMessage());

            throw e;
        }
    }


    /**
     * <p>[概 要] 結果を設定を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param replyMsg クライアント応答電文
     * @param context コンテキスト
     */
    private void setResult(MACSAirconOpeStatGetStationReplyMsgBO replyMsg,
            BusinessComponentContext context) {

        // 運転状態取得処理（応答）パラメータ
        ReplyMACSAirconOpeStatGetParamBO opeStatGetBO
                = (ReplyMACSAirconOpeStatGetParamBO)
                context.get(ReplyMACSAirconOpeStatGetParamBO.PARAM_KEY);
        // 画面初期表示処理（応答）パラメータ
        ReplyMACSAirconScrInitDispParamBO scrInitDispBO
                = (ReplyMACSAirconScrInitDispParamBO)
                context.get(ReplyMACSAirconScrInitDispParamBO.PARAM_KEY);

        //CWK2-0228PT2 追加開始
        // クライアント要求電文
        MACSAirconOpeStatGetStationReqMsgBO reqMsg
                = (MACSAirconOpeStatGetStationReqMsgBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        //CWK2-0228PT2 追加終了

        // 処理結果（正常）
        replyMsg.setProcessResult(ProcessResultConstants.NORMAL);
        // メッセージID
        replyMsg.setDialogMessageId(opeStatGetBO.getDialogMessageId());
        // メッセージ
        replyMsg.setDialogMessageId(opeStatGetBO.getDialogMessage());

        // 運転状態取得結果
        replyMsg.setUntnKekka(opeStatGetBO.getUntnKekka());
        // 運転状態取得状況
        replyMsg.setUntnJyokyo(opeStatGetBO.getUntnJyokyo());
        // 運転状態取得状況メッセージ
        replyMsg.setUntnJyokyoMsg(opeStatGetBO.getUntnJyokyoMsg());
        // 運転状態情報繰り返し数
        replyMsg.setOpeStatGetGroupNum(opeStatGetBO.getOpeStatGetGroupNum());
        // 運転状態情報
        replyMsg.setOpeStatGetGroup(opeStatGetBO.getOpeStatGetGroup());
        // 運転状態項目取得結果
        replyMsg.setOpeStatKomokuKekka(opeStatGetBO.getOpeStatKomokuKekka());
        // 試験項目名称
        replyMsg.setSknkomokuNm(opeStatGetBO.getSknkomokuNm());
        // 処理番号
        replyMsg.setShoriNo(opeStatGetBO.getShoriNo());
        // CWK2-0083 SP 削除開始
//      // ビル表示1
//      replyMsg.setBillDisp1(scrInitDispBO.getBillDisp1());
//      // ビル表示2
//      replyMsg.setBillDisp2(scrInitDispBO.getBillDisp2());
//      // ブロック支店CD
//      replyMsg.setSitenCd(scrInitDispBO.getSitenCd());
//      // 県域支店CD
//      replyMsg.setEigyoCd(scrInitDispBO.getEigyoCd());
//      // サービスセンタCD
//      replyMsg.setScCd(scrInitDispBO.getScCd());
//      // ビルID
//      replyMsg.setBillId(scrInitDispBO.getBillId());
//      // ビル名称
//      replyMsg.setBillNm(scrInitDispBO.getBillNm());
//      // ビル読み仮名称
//      replyMsg.setBillKnm(scrInitDispBO.getBillKnm());
//      // ビルランクCD
//      replyMsg.setBlrankCd(scrInitDispBO.getBlrankCd());
//      // 資産管理会社CD(ビル)
//      replyMsg.setSisnkaiBiCd(scrInitDispBO.getSisnkaiBiCd());
//      // ブロック支店名称
//      replyMsg.setSitenNm(scrInitDispBO.getSitenNm());
//      // 県域支店名称
//      replyMsg.setEigyoNm(scrInitDispBO.getEigyoNm());
//      // サービスセンタ名称
//      replyMsg.setScNm(scrInitDispBO.getScNm());
//      // 資産管理会社名称(ビル)
//      replyMsg.setSisnkaiBiNm(scrInitDispBO.getSisnkaiBiNm());
//      // ビルランク
//      replyMsg.setBlrank(scrInitDispBO.getBlrank());
//      // 監視装置ID
//      replyMsg.setSotiId(scrInitDispBO.getSotiId());
//      // 監視装置名称(共有)
//      replyMsg.setSotNm1(scrInitDispBO.getSotNm1());
//      // 監視装置名称(個別)
//      replyMsg.setSotNm2(scrInitDispBO.getSotNm2());
//      // 号器
//      replyMsg.setGoki(scrInitDispBO.getGoki());
//      // 機器品名CD
//      replyMsg.setKikiCd(scrInitDispBO.getKikiCd());
//      // 装置区分CD
//      replyMsg.setSotikbnCd(scrInitDispBO.getSotikbnCd());
//      // 設置フロアCD
//      replyMsg.setFloorCd(scrInitDispBO.getFloorCd());
//      // 装置群CD
//      replyMsg.setSotignCd(scrInitDispBO.getSotignCd());
//      // 資産管理会社CD(設備)
//      replyMsg.setSisnkaiSoCd(scrInitDispBO.getSisnkaiSoCd());
//      // 資産管理事業所CD
//      replyMsg.setSisnjgshCd(scrInitDispBO.getSisnjgshCd());
//      // 設置フロア名称
//      replyMsg.setFloorNm(scrInitDispBO.getFloorNm());
//      // 装置群名称
//      replyMsg.setSotignNm(scrInitDispBO.getSotignNm());
//      // 資産管理会社名称(設備)
//      replyMsg.setSisnkaiSoNm(scrInitDispBO.getSisnkaiSoNm());
//      // 資産管理事業所名称
//      replyMsg.setSisnjgshNm(scrInitDispBO.getSisnjgshNm());
        // CWK2-0083 SP 削除終了
        // MACS空調制御結果数
        replyMsg.setMacsAirconCtrlRsltGroupNum(scrInitDispBO.getMacsAirconCtrlRsltGroupNum());
        // MACS空調制御結果情報
        replyMsg.setMacsAirconCtrlRsltGroup(scrInitDispBO.getMacsAirconCtrlRsltGroup());
        // MACS空調制御結果数（運転状態）
        replyMsg.setMacsAirconCtrlOpeRsltGroupNum(
                opeStatGetBO.getMacsAirconCtrlOpeStatRsltGroupNum());
        // MACS空調制御結果情報（運転状態）
        replyMsg.setMacsAirconCtrlOpeRsltGroup(
                opeStatGetBO.getMacsAirconCtrlOpeStatRsltGroup());
        // CWK2-0168 SI4 追加開始
        replyMsg.setBeforeGetTime(scrInitDispBO.getBeforeGetTime());
        // CWK2-0168 SI4 追加終了
        //CWK2-0228PT2 追加開始
        replyMsg.setOpeStatKomokuKekka(reqMsg.getOpeStatKomokuKekka());
        //CWK2-0228PT2 追加終了
    }
}
/*
 * $Log: OpeStatGetStationCtrlBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
