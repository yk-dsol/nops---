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
// CWK2-0083 SP 追加開始
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.AbstractMACSAirconRemoteCtrlRequestMsgBO;
// CWK2-0083 SP 追加終了
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.MACSAirconTemptSetupValGetStationReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.MACSAirconTemptSetupValGetStationReqMsgBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ＭＡＣＳ空調温度設定値取得常駐処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/19 CWK2-0083 SP 対応。</p>
 * <p>[履 歴] 2007/12/10 v3_2-365 変更。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 * @author 2006/05/19 梅崎 聡 CWK2-0083 SP 故障対応
 * @author 2007/12/10 原口 雅則 v3_2-365 変更
 */
public class MACSAirconTemptSetupValGetStationCtrlBT
        extends AbstractBusinessTransactionComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconTemptSetupValGetStationCtrlBT.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(MACSAirconTemptSetupValGetStationCtrlBT.class);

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
    public MACSAirconTemptSetupValGetStationCtrlBT() {

        super();
    }


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public MACSAirconTemptSetupValGetStationCtrlBT(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] ＭＡＣＳ空調温度設定値取得常駐処理を実行します。</p>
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
        MACSAirconTemptSetupValGetStationReqMsgBO req
                = (MACSAirconTemptSetupValGetStationReqMsgBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // クライアント応答電文
        MACSAirconTemptSetupValGetStationReplyMsgBO reply
                = (MACSAirconTemptSetupValGetStationReplyMsgBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

        if (MHH.isDebug()) {
            MHH.debug("ＭＡＣＳ空調温度設定値取得常駐処理（開始）");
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

            // CWK2-0083 SP 追加開始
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
            // CWK2-0083 SP 追加終了

            /*
             * ＭＡＣＳ空調温度設定値取得処理
             */
            // 要求パラメータ
            ReqMACSAirconTemptSetupValGetParamBO reqMACSAirconTemptSetupValGetParamBO
                    = new ReqMACSAirconTemptSetupValGetParamBO(req);
            context.put(ReqMACSAirconTemptSetupValGetParamBO.PARAM_KEY,
                    reqMACSAirconTemptSetupValGetParamBO);
            // 応答パラメータ
            ReplyMACSAirconTemptSetupValGetParamBO replyMACSAirconTemptSetupValGetParamBO
                    = new ReplyMACSAirconTemptSetupValGetParamBO();
            context.put(ReplyMACSAirconTemptSetupValGetParamBO.PARAM_KEY,
                    replyMACSAirconTemptSetupValGetParamBO);
            // コンポーネント実行
            doMACSAirconTemptSetupValGet(reqMACSAirconTemptSetupValGetParamBO,
                    replyMACSAirconTemptSetupValGetParamBO, context);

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
                MHH.debug("ＭＡＣＳ空調温度設定値取得常駐処理（終了）");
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
     * <p>[概 要] 画面初期表示処理を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0083SP対応により追加。</p>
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
        MACSAirconTemptSetupValGetStationReqMsgBO reqMsg
                = (MACSAirconTemptSetupValGetStationReqMsgBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // クライアント応答電文
        MACSAirconTemptSetupValGetStationReplyMsgBO replyMsg
                = (MACSAirconTemptSetupValGetStationReplyMsgBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

        // 要求パラメータ
        // 画面ID
        reqParamBO.setGamenId(reqMsg.getGamenId());
        // セッションID
        reqParamBO.setSessId(reqMsg.getSessionId());
        // 要求管理ID
        reqParamBO.setYoukyukId(reqMsg.getYoukyukId());
        // 監視装置ID
        reqParamBO.setSotiId(reqMsg.getSotiId());
        // 起動元区分（温度設定設定値取得常駐）
        reqParamBO.setStartKbn(AbstractMACSAirconRemoteCtrlRequestMsgBO.STARTKBN_TEMPTSETUPVALSTATION);
        // 前回取得日時
        reqParamBO.setBeforeGetTime(reqMsg.getBeforeGetTime());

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
     * <p>[概 要] ＭＡＣＳ空調温度設定値取得処理を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqParamBO ＭＡＣＳ空調温度設定値取得処理（要求）パラメータ
     * @param replyParamBO ＭＡＣＳ空調温度設定値取得処理（応答）パラメータ
     * @param context ビジネスコンポネントコンテキスト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void doMACSAirconTemptSetupValGet(
            ReqMACSAirconTemptSetupValGetParamBO reqParamBO,
            ReplyMACSAirconTemptSetupValGetParamBO replyParamBO,
            BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // クライアント要求電文
        MACSAirconTemptSetupValGetStationReqMsgBO reqMsg
                = (MACSAirconTemptSetupValGetStationReqMsgBO) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // クライアント応答電文
        MACSAirconTemptSetupValGetStationReplyMsgBO replyMsg
                = (MACSAirconTemptSetupValGetStationReplyMsgBO) context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

        // 要求パラメータ
        // 監視装置ID
        reqParamBO.setSotiId(reqMsg.getSotiId());
        // 温度情報グループID
        reqParamBO.setOndgId(reqMsg.getOndgId());

        try {
            // コンポーネント
            MACSAirconTemptSetupValGetBC bc
                    = new MACSAirconTemptSetupValGetBC(context);
            bc.action();
        } catch (EscapeBusinessComponentException e) {
            // 処理結果（正常）
            replyMsg.setProcessResult(ProcessResultConstants.NORMAL);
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
    private void setResult(MACSAirconTemptSetupValGetStationReplyMsgBO replyMsg,
            BusinessComponentContext context) {

        // ＭＡＣＳ空調温度設定値取得処理（応答）パラメータ
        ReplyMACSAirconTemptSetupValGetParamBO temptSetupValGetBO
                = (ReplyMACSAirconTemptSetupValGetParamBO)
                context.get(ReplyMACSAirconTemptSetupValGetParamBO.PARAM_KEY);
        // CWK2-0083 SP 追加開始
        // 画面初期表示処理（応答）パラメータ
        ReplyMACSAirconScrInitDispParamBO scrInitDispBO
                = (ReplyMACSAirconScrInitDispParamBO)
                context.get(ReplyMACSAirconScrInitDispParamBO.PARAM_KEY);
        // CWK2-0083 SP 追加終了

        // 処理結果（正常）
        replyMsg.setProcessResult(temptSetupValGetBO.getProcessResult());
        // メッセージID
        replyMsg.setDialogMessageId(temptSetupValGetBO.getDialogMessageId());
        // メッセージ
        replyMsg.setDialogMessage(temptSetupValGetBO.getDialogMessage());

        // 代表点温度情報件数
        replyMsg.setDaihyoOndoGroupNum(temptSetupValGetBO.getDaihyoOndoGroupNum());
        // 代表点温度情報
        replyMsg.setDaihyoOndoGroup(temptSetupValGetBO.getDaihyoOndoGroup());
        // 空調温度設定取得結果
        replyMsg.setOndoKekka(temptSetupValGetBO.getOndoKekka());
        // 採取時刻
        replyMsg.setTime(temptSetupValGetBO.getTime());
        // ユニット設定値情報件数
        replyMsg.setUnitSetupStatGroupNum(temptSetupValGetBO.getUnitSetupStatGroupNum());
        // ユニット設定値情報
        replyMsg.setUnitSetupStatGroup(temptSetupValGetBO.getUnitSetupStatGroup());
        // MACS空調制御結果数（温度設定値）
        replyMsg.setMacsAirconCtrlTemptRsltGroupNum(
                temptSetupValGetBO.getMacsAirconCtrlOpeStatRsltGroupNum());
        // MACS空調制御結果情報（温度設定値）
        replyMsg.setMacsAirconCtrlTemptRsltGroup(
                temptSetupValGetBO.getMacsAirconCtrlOpeStatRsltGroup());
        // CWK2-0083 SP 追加開始
        // ビル表示1
        replyMsg.setBillDisp1(scrInitDispBO.getBillDisp1());
        // ビル表示2
        replyMsg.setBillDisp2(scrInitDispBO.getBillDisp2());
        // ブロック支店CD
        replyMsg.setSitenCd(scrInitDispBO.getSitenCd());
        // 県域支店CD
        replyMsg.setEigyoCd(scrInitDispBO.getEigyoCd());
        // サービスセンタCD
        replyMsg.setScCd(scrInitDispBO.getScCd());
        // ビルID
        replyMsg.setBillId(scrInitDispBO.getBillId());
        // ビル名称
        replyMsg.setBillNm(scrInitDispBO.getBillNm());
        // ビル読み仮名称
        replyMsg.setBillKnm(scrInitDispBO.getBillKnm());
        // ビルランクCD
        replyMsg.setBlrankCd(scrInitDispBO.getBlrankCd());
        // 資産管理会社CD(ビル)
        replyMsg.setSisnkaiBiCd(scrInitDispBO.getSisnkaiBiCd());
        // ブロック支店名称
        replyMsg.setSitenNm(scrInitDispBO.getSitenNm());
        // 県域支店名称
        replyMsg.setEigyoNm(scrInitDispBO.getEigyoNm());
        // サービスセンタ名称
        replyMsg.setScNm(scrInitDispBO.getScNm());
        // 資産管理会社名称(ビル)
        replyMsg.setSisnkaiBiNm(scrInitDispBO.getSisnkaiBiNm());
        // ビルランク
        replyMsg.setBlrank(scrInitDispBO.getBlrank());
        // 監視装置ID
        replyMsg.setSotiId(scrInitDispBO.getSotiId());
        // 監視装置名称(共有)
        replyMsg.setSotNm1(scrInitDispBO.getSotNm1());
        // 監視装置名称(個別)
        replyMsg.setSotNm2(scrInitDispBO.getSotNm2());
        // 号器
        replyMsg.setGoki(scrInitDispBO.getGoki());
        // 機器品名CD
        replyMsg.setKikiCd(scrInitDispBO.getKikiCd());
        // 装置区分CD
        replyMsg.setSotikbnCd(scrInitDispBO.getSotikbnCd());
        // 設置フロアCD
        replyMsg.setFloorCd(scrInitDispBO.getFloorCd());
        // 装置群CD
        replyMsg.setSotignCd(scrInitDispBO.getSotignCd());
        // 資産管理会社CD(設備)
        replyMsg.setSisnkaiSoCd(scrInitDispBO.getSisnkaiSoCd());
        // 資産管理事業所CD
        replyMsg.setSisnjgshCd(scrInitDispBO.getSisnjgshCd());
        // 設置フロア名称
        replyMsg.setFloorNm(scrInitDispBO.getFloorNm());
        // 装置群名称
        replyMsg.setSotignNm(scrInitDispBO.getSotignNm());
        // 資産管理会社名称(設備)
        replyMsg.setSisnkaiSoNm(scrInitDispBO.getSisnkaiSoNm());
        // 資産管理事業所名称
        replyMsg.setSisnjgshNm(scrInitDispBO.getSisnjgshNm());
        // CWK2-0083 SP 追加終了

        // v3_2-365 追加開始
        // ビル特異情報有無
        replyMsg.setBillTokuiUmFlg(scrInitDispBO.getBillTokuiUmFlg());
        // 設備特異情報有無
        replyMsg.setSotiTokuiUmFlg(scrInitDispBO.getSotiTokuiUmFlg());
        // v3_2-365 追加終了
    }
}
/*
 * $Log: MACSAirconTemptSetupValGetStationCtrlBT.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
