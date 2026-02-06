package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfochg.losttestinfoget;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.soap.AbstractSoapRequestMessage;
import jp.co.ntt_f.ops.base.message.soap.ISoapMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HWebFlgConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.AbstractEquipStatManageBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.EquipStatManageDistrbBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.OpeStatGroupIdExpenReplyBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.OpeStatGroupIdExpenReqBO;
import jp.co.ntt_f.ops.operation.mdb.equipinfoget.opestatinfochg.opestatinfochg.OpeStatInfoReqBO;
import jp.co.ntt_f.ops.operation.soap.lostjudgetestinfochg.ReqLostJudgeTestInfoChg;
import jp.co.ntt_f.ops.operation.soap.lostjudgetestinfochg.ResLostJudgeTestInfoChg;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 劣化判定試験変更要求受付処理を実行するクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/20 CWK2-0082 SI4 対応。
 *            2006/04/27 CWK2-0011 SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 * @author 2006/3/20 山中 泉 CWK2-0082 SI4 バグ修正
 * @author 2006/4/27 野崎 啓史 CWK2-0011 SP 故障対応
 */
public final class LostJudgeTestChgReqAcceptBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: LostJudgeTestChgReqAcceptBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(LostJudgeTestChgReqAcceptBC.class);

    /**
     * 実行機能名。
     */
    private static final String FUNCTION_NAME = "劣化判定試験変更要求受付処理";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "C0503";

    /**
     * 画面IDです。
     */
    private static final String GAMEN_ID = "C050300000000";

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "LostJudgeTestChgReqAcceptBC";

    /**
     * 処理開始時のメッセージ ID です。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 処理終了時のメッセージ ID です。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public LostJudgeTestChgReqAcceptBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログ、サーバ実行ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        AbstractSoapRequestMessage req = (AbstractSoapRequestMessage) context
                        .get(ISoapMessage.REQUEST_MESSAGE_KEY);
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[]
            {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        // 劣化判定試験情報変更要求を受信
        ReqLostJudgeTestInfoChg reqBo = (ReqLostJudgeTestInfoChg) context
                        .get(ISoapMessage.REQUEST_MESSAGE_KEY);
        if (MHH.isDebug()) {
            MHH.debug("劣化判定試験情報変更要求：" + reqBo);
        }
        try {
            // DBコネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
            // 監視装置情報を取得する。
            MonitorEquipInfoGetBO monitorEquipBo = new MonitorEquipInfoGetBO();
            monitorEquipBo.setSotiId(reqBo.getSotiId());
            MonitorEquipInfoGetDAO monitorEquipDao = new MonitorEquipInfoGetDAO(reqBo
                            .getUserId());
            Iterator monitorEquipIt = monitorEquipDao.select(conn, monitorEquipBo)
                            .iterator();
            ResLostJudgeTestInfoChg resBo = new ResLostJudgeTestInfoChg();
            if (monitorEquipIt.hasNext()) {
                MonitorEquipInfoGetBO monitorRow = (MonitorEquipInfoGetBO) monitorEquipIt
                                .next();
                // 運転状態グループID払出要求を作成
                OpeStatGroupIdExpenReqBO opeIdExpenReqBo = idExpen(monitorRow, reqBo,
                                reqBo.getIpAddress());
                // CWK2-0082 SI4 修正行
                opeIdExpenReqBo.setLockFlg(true);
                // CWK2-0011SP 追加開始
                opeIdExpenReqBo.setLimitCheckFlg(false);
                // CWK2-0011SP 追加終了
                if (MHH.isDebug()) {
                    MHH.debug("運転状態グループID払出要求 : " + opeIdExpenReqBo);
                }
                // 設備状態管理振分処理に運転状態グループID払出要求を依頼
                context.put(AbstractEquipStatManageBO.PARAM_KEY, opeIdExpenReqBo);
                EquipStatManageDistrbBC equipStatManageDistrbBC = new EquipStatManageDistrbBC(
                                context);
                equipStatManageDistrbBC.action();
                // 運転状態取得要求管理処理から運転状態グループID払出応答を受信
                OpeStatGroupIdExpenReplyBO opeIdExpenReplyBo = (OpeStatGroupIdExpenReplyBO) context
                                .get(OpeStatGroupIdExpenReplyBO.PARAM_KEY);
                if (MHH.isDebug()) {
                    MHH.debug("運転状態グループID払出応答受信 : " + opeIdExpenReplyBo);
                }
                // 処理結果が"正常"又は"既に要求中"の場合
                if ((opeIdExpenReplyBo.getProcResult() == OpeStatGroupIdExpenReplyBO.PROCRESULT_NORMAL)
                        || (opeIdExpenReplyBo.getProcResult() == OpeStatGroupIdExpenReplyBO.PROCRESULT_DEMANDING)) {
                    List untngIdList = new ArrayList(); // 運転状態グループIDを格納するList
                    List sotiIdList = new ArrayList(); // 監視装置IDを格納するList
                    // 運転状態グループIDをListに格納
                    untngIdList.add(Long.toString(opeIdExpenReplyBo.getUntngId()));
                    sotiIdList.add(reqBo.getSotiId());
                    // 運転状態情報要求送信情報格納クラス編集
                    LostOpeStatInfoReqSendBO sendBo = new LostOpeStatInfoReqSendBO(
                                    opeIdExpenReplyBo);
                    sendBo.setUntngIdList(untngIdList);
                    sendBo.setSotiIdList(sotiIdList);
                    // 運転状態情報要求送信電文をコンテキストに格納
                    context.put(LostOpeStatInfoReqSendBO.PARAM_KEY, sendBo);
                    // ステータスに"正常"を設定する。
                    resBo.setStat(ResLostJudgeTestInfoChg.STAT_NORMAL);
                } else {
                    // 処理結果が"正常"または"既に要求中"でない場合は処理結果を応答電文に設定
                    resBo.setStat(Integer.toString(opeIdExpenReplyBo.getProcResult()));
                }
            } else {
                // ステータスに"対象監視装置なし"を設定
                resBo.setStat(ResLostJudgeTestInfoChg.STAT_NOT_LOST_JUDGE);
            }
            context.put(ISoapMessage.RESPONSE_MESSAGE_KEY, resBo);
        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 運転状態グループID払出要求電文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param monitorRow 監視装置情報
     * @param reqBo 劣化判定試験情報変更要求
     * @param mineIP 自ホストのIPアドレス
     * @return 運転状態グループID払出要求
     */
    private OpeStatGroupIdExpenReqBO idExpen(MonitorEquipInfoGetBO monitorRow,
                    ReqLostJudgeTestInfoChg reqBo, String mineIP) {
        OpeStatGroupIdExpenReqBO opeIdExpenReqBO = new OpeStatGroupIdExpenReqBO();
        opeIdExpenReqBO.setOpcSbtCd(Integer.parseInt(reqBo.getOpcSbtCd()));
        opeIdExpenReqBO.setUserId(reqBo.getUserId());
        opeIdExpenReqBO.setPersonalUserName(reqBo.getUserName());
        opeIdExpenReqBO.setCompanyNm(reqBo.getCompanyNm());
        opeIdExpenReqBO.setBusyoNm(reqBo.getBusyoNm());
        opeIdExpenReqBO.setSenderFunctionId(FUNCTION_ID);
        opeIdExpenReqBO.setSenderFunctionName(FUNCTION_NAME);
        opeIdExpenReqBO.setSenderIpAddress(mineIP);
        opeIdExpenReqBO.setYoukyuSbt(YoukyuSbtConstants.OPE_STATE_INFO_COLLECT);
        opeIdExpenReqBO.setProcSbt(AbstractEquipStatManageBO.PROCSBT_ENTRY);
        opeIdExpenReqBO.setGamenId(GAMEN_ID);
        opeIdExpenReqBO.setSessionId(null);
        opeIdExpenReqBO.setHwebFlg(HWebFlgConstants.FLAG_OFF);
        opeIdExpenReqBO.setShoriNo(monitorRow.getShoriNo());
        opeIdExpenReqBO.setSotiId(reqBo.getSotiId());
        return opeIdExpenReqBO;
    }

    /**
     * <p>[概 要] 運転状態情報要求電文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqBo 劣化判定試験情報変更要求
     * @param opeIdExpenReplyBO 運転状態グループID払出要求
     * @return 運転状態情報要求
     */
    private OpeStatInfoReqBO opeStatInfoReqEdit(ReqLostJudgeTestInfoChg reqBo,
                    OpeStatGroupIdExpenReplyBO opeIdExpenReplyBO) {
        OpeStatInfoReqBO opeStatInfoReqBO = new OpeStatInfoReqBO(opeIdExpenReplyBO);
        opeStatInfoReqBO.setSenderFunctionId(FUNCTION_ID);
        opeStatInfoReqBO.setSenderFunctionName(FUNCTION_NAME);
        opeStatInfoReqBO.setSotiId(reqBo.getSotiId());
        opeStatInfoReqBO.setUntngId(opeIdExpenReplyBO.getUntngId());
        return opeStatInfoReqBO;
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        AbstractSoapRequestMessage req = (AbstractSoapRequestMessage) context
                        .get(ISoapMessage.REQUEST_MESSAGE_KEY);
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[]
            {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }
}
/*
 * $Log: LostJudgeTestChgReqAcceptBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
