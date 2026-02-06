package jp.co.ntt_f.ops.monitoring.bizcomponent.remotectrl.remotectrlsetup.aircontemptsetupvaltrblnotice;

import java.sql.SQLException;
import java.util.Iterator;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.aircontemptsetupvaltrblnotice.AirconTemptSetupValTrblNoticeBO;
import jp.co.ntt_f.ops.message.eis.node.MacsAirconTemptSetupValTrblBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.base.AbstractMonitoringBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 空調温度設定値異常通知処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/12 CWK2-0263 SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 * @author 2006/5/12 梅崎 聡 CWK2-0263 SI4 故障対応
 */
public class AirconTemptSetupValTrblNoticeBC extends AbstractMonitoringBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AirconTemptSetupValTrblNoticeBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "空調温度設定値異常通知処理";

    /**
     * 機能ＩＤです。
     */
    private static final String FUNCTION_ID = "D0108";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(AirconTemptSetupValTrblNoticeBC.class);

    /**
     * 処理開始時のメッセージ ID です。
     */
    public static final String MSG_INFO_START = "LZ00106";

    /**
     * 処理終了時のメッセージ ID です。
     */
    public static final String MSG_INFO_END = "LZ00107";

    /**
     * DB検索結果なしのメッセージIDです。
     */
    public static final String DB_ERR = "LZ00108";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public AirconTemptSetupValTrblNoticeBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        MacsAirconTemptSetupValTrblBO req = (MacsAirconTemptSetupValTrblBO) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        // 開始ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(MSG_INFO_START);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 診断情報取得完了受付処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 診断情報取得完了受付処理に失敗した場合
     * @throws EscapeBusinessComponentException 診断情報取得完了受付処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        // MACS空調温度設定値異常電文受信
        MacsAirconTemptSetupValTrblBO recvBo = (MacsAirconTemptSetupValTrblBO) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        try {
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
            TrblGenEquipInfoGetBO paramBo = new TrblGenEquipInfoGetBO();
            paramBo.setSotiId(recvBo.getSotiId().getValue());
            paramBo.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
            paramBo.setMultcodeId(MultipurpCodeManager.BILL_RANK);
            TrblGenEquipInfoGetDAO dao = new TrblGenEquipInfoGetDAO(FUNCTION_NAME, recvBo
                            .getUserId());
            Iterator it = dao.select(conn, paramBo).iterator();
            if (it.hasNext()) {
                TrblGenEquipInfoGetBO row = (TrblGenEquipInfoGetBO) it.next();
                // 空調温度設定値異常通知電文編集
                AirconTemptSetupValTrblNoticeBO sendBo = editBo(recvBo, row);
                // 空調温度設定値異常配信機能に空調温度設定値異常通知電文を送信
                sendToPublishingServer(sendBo);
            } else {
                // 該当データなしの場合はエラーログ(LZ00108)を出力
                writeDBErrorLog(FUNCTION_NAME, recvBo.getUserId(), "E_SOTI",
                                "A_SOTI_ID = " + paramBo.getSotiId()
                                                + ", A_GENYOU_FLG = "
                                                + paramBo.getGenyouFlg());
                // 当該処理を終了
                return;
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 空調温度設定値異常通知電文を編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param recvBo MACS空調温度設定値異常電文
     * @param row 異常発生設備情報取得結果
     * @return 空調温度設定値異常通知電文
     */
    private AirconTemptSetupValTrblNoticeBO editBo(MacsAirconTemptSetupValTrblBO recvBo,
                    TrblGenEquipInfoGetBO row) {
        AirconTemptSetupValTrblNoticeBO sendBo = new AirconTemptSetupValTrblNoticeBO();
        // 共通ヘッダ部
        sendBo.setMessageId(AirconTemptSetupValTrblNoticeBO.MESSAGE_ID);
        sendBo.setOpcSbtCd(recvBo.getOpcSbtCd().getValue());
        sendBo.setUserId(recvBo.getEisUserId().getValue());
        sendBo.setPersonalUserId(recvBo.getPersonalUserId().getValue());
        sendBo.setPersonalUserName(recvBo.getPersonalUserName().getValue());
        sendBo.setCompanyNm(recvBo.getCompanyNm().getValue());
        sendBo.setBusyoNm(recvBo.getBusyoNm().getValue());
        sendBo.setTermId(recvBo.getTermId().getValue());
        sendBo.setUserKbnCd(recvBo.getUserKbnCd().getValue());
        sendBo.setSenderFunctionId(FUNCTION_ID);
        sendBo.setSenderFunctionName(FUNCTION_NAME);
        // 個別部
        sendBo.setZoneNo(recvBo.getZoneNo().getValue());
        sendBo.setSitenCd(row.getSotiSitenCd());
        sendBo.setSitenNm(row.getSitenNm());
        sendBo.setEigyoCd(row.getSotiEigyoCd());
        sendBo.setEigyoNm(row.getEigyoNm());
        sendBo.setScCd(row.getSotiScCd());
        sendBo.setScNm(row.getScNm());
        sendBo.setBillId(row.getSotiBillId());
        sendBo.setBillNm(row.getCodePropNm().trim() + row.getBillNm());
        sendBo.setSotiId(recvBo.getSotiId().getValue());
        sendBo.setSotNm1(row.getSotNm1());
        // CWK2-0234 SI4 修正開始
//      if (row.getSotNm2() != null && "null".equals(row.getSotNm2())) {
        if (row.getSotNm2() != null && !("null".equals(row.getSotNm2()))) {
        // CWK2-0234 SI4 修正終了
            sendBo.setSotNm2(row.getSotNm2());
        } else {
            sendBo.setSotNm2("");
        }
        sendBo.setGoki(row.getGoki());
        return sendBo;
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
        MacsAirconTemptSetupValTrblBO req = (MacsAirconTemptSetupValTrblBO) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        // 終了ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(MSG_INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] DB検索結果がない場合のエラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     * @param table テーブル名
     * @param key 検索キー
     */
    public static void writeDBErrorLog(String functionName, String userId, String table,
                    String key) {
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(DB_ERR);
        logHelper.setMessageValues(new Object[] {table, key});
        logHelper.writeLog();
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
 * $Log: AirconTemptSetupValTrblNoticeBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
