package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.wattmeterextr.wattmeterextr;

import java.sql.SQLException;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.items.common.CenterDivId;
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.ntt_f.ops.common.util.db.MediationServerResolver;
import jp.co.ntt_f.ops.measurement.bizcomponent.base.AbstractMeasurementBusinessComponent;
import jp.co.ntt_f.ops.message.eis.node.WattmeterMeasReqInfoBO;
import jp.co.ntt_f.ops.message.eis.node.items.DenKeiMdt;
import jp.co.ntt_f.ops.message.eis.node.items.SerialChNo;
import jp.co.ntt_f.ops.message.eis.node.items.SotiId;
import jp.co.ntt_f.ops.message.eis.node.items.XferId;
import jp.co.ntt_f.ops.message.eis.node.items.XferuaNo;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;


/**
 * <p>[概 要] 電力量採取要求情報送信クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/10/05 CWK2-0145 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 * @author 2006/10/05 野崎 啓史 CWK2-0145 FC2 故障対応
 */
public class WattmeterUnitInfoSendBC extends AbstractMeasurementBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: WattmeterUnitInfoSendBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行処理名です。
     */
    private static final String FUNCTION_NAME = "電力量採取要求情報送信処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(WattmeterUnitInfoSendBC.class);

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
     */
    public WattmeterUnitInfoSendBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public WattmeterUnitInfoSendBC(BusinessComponentContext context) {
        super(context);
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
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(null);
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[]
            {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 電力量採取要求情報送信処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 電力量採取要求情報送信処理に失敗した場合
     * @throws EscapeBusinessComponentException 電力量採取要求情報送信処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        try {
            // 電力量採取要求情報送信処理

            // 電力積算ユニット情報受信
            WattmeterUnitInfoBO recvBo = (WattmeterUnitInfoBO) context.get(WattmeterUnitInfoBO.PARAM_KEY);

            if (MHH.isDebug()) {
                MHH.debug("電力積算ユニット情報受信：" + recvBo.toString());
            }

            // DBコネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            List wattUnitList = recvBo.getWattUnitList();

            //電力積算ユニット情報を順番に見に行く
            for (int count = 0; count < wattUnitList.size(); count++) {
                if (MHH.isDebug()) {
                    MHH.debug("電力積算ユニット情報 [ " + count  + " ]" + "件目");
                }
                // 電力積算ユニット情報の編集
                AdtionUnitInfoGetBO row = (AdtionUnitInfoGetBO) wattUnitList.get(count);
                //電力量採取要求情報の編集
                if (MHH.isDebug()) {
                    MHH.debug("電力量採取要求情報の編集");
                }
                String newSotiId = null;

                if (wattUnitList.size() > count + 1) {
                    // 次の監視装置IDを取得
                    newSotiId = ((AdtionUnitInfoGetBO)wattUnitList.get(count + 1)).getSotiId();
                }

                if (MHH.isDebug()) {
                    MHH.debug("現・監視装置ID [ " + row.getSotiId() + "]");
                    MHH.debug("新・監視装置ID [ " + newSotiId + "]");
                }

                if (!row.getSotiId().equals(newSotiId)) {
                    if (MHH.isDebug()) {
                        MHH.debug("電力量計測要求処理  開始");
                    }

                    // 電力量計測要求電文を作成
                    WattmeterMeasReqInfoBO wattExtrReq = insertWattmeterExtrReqBO(row, recvBo);
                    // 通信サーバのＩＰアドレスを取得
                    String ipAdress = MediationServerResolver.resolveByCenterDivId(conn, row.getCenterdivId());

                    if (MHH.isDebug()) {
                        MHH.debug("IPアドレス [ " + ipAdress + "]");
                    }

                    // CWK2-0145FC2 追加開始
                    if (ipAdress == null) {
                        // 電力情量報記録テーブル更新
                        updateWattInfoTbl(conn, row, recvBo.getUserId(), recvBo.getStartTime());

                        // エラーログ出力
                        WattmeterExtrLog.writeLogNoMediationServerIp(
                                FUNCTION_NAME, recvBo.getUserId(), row.getCenterdivId());
                    } else {
                    // CWK2-0145FC2 追加終了

                    try {
                        sendMessage(ipAdress, wattExtrReq);
                    } catch (ComwareEisConnectionException e) {
                        // EIS通信異常
                        // 電力情量報記録テーブル更新
                        updateWattInfoTbl(conn, row, recvBo.getUserId(), recvBo.getStartTime());

                        // 致命的エラーログ出力
                        WattmeterExtrLog.writeFatalLogComm(
                            WattmeterExtrConstants.FUNCTION_NAME_REQUEST, recvBo.getUserId(), e);

                    }
                    // CWK2-0145FC2 追加行
                    }

                    if (MHH.isDebug()) {
                        MHH.debug("電力量計測要求処理  終了");
                    }
                }
            }

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }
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
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(null);
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[]
            {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 電力量計測要求電文を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param adtionBO 電力積算ユニット情報
     * @param recvBo 電力積算ユニット情報
     * @return 電力量計測要求電文
     */
    private WattmeterMeasReqInfoBO insertWattmeterExtrReqBO
                (AdtionUnitInfoGetBO adtionBO, WattmeterUnitInfoBO recvBo) {
        WattmeterMeasReqInfoBO wattExtrReq = new WattmeterMeasReqInfoBO();

        if (MHH.isDebug()) {
            MHH.debug("電力量計測要求電文作成処理 開始");
        }
        // 東西ＯＰＣ識別ＣＤを設定
        wattExtrReq.setOpcSbtCd(new OpcSbtCd(recvBo.getOpcSbtCd()));
        // センタ接続装置ＩＤを設定
        wattExtrReq.setCenterDivId(new CenterDivId(adtionBO.getCenterdivId()));
        // 情報転送装置ＩＤを設定
        wattExtrReq.setXferId(new XferId(adtionBO.getXfeRid()));
        // 情報転送装置ＵＡを設定
        wattExtrReq.setXferuaNo(new XferuaNo((short)adtionBO.getXferuaNo()));
        // シリアルチャネル番号を設定
        wattExtrReq.setSerialChNo(new SerialChNo((short)adtionBO.getSerialchNo()));
        // 監視装置ＩＤを設定
        wattExtrReq.setSotiId(new SotiId(adtionBO.getSotiId()));
        // 計測日時を設定
        wattExtrReq.setDenKeiMdt(new DenKeiMdt(recvBo.getStartTime()));

        if (MHH.isDebug()) {
            MHH.debug("電力量計測要求電文 [ " + wattExtrReq.toString() + "]");
            MHH.debug("電力量計測要求電文作成処理 終了");
        }
        return wattExtrReq;

    }

    /**
    *
    * <p>[概 要] 電力情量報記録テーブルを更新します。</p>
    * <p>[詳 細] 通信異常発生時、計測値エラーコードを更新します。</p>
    * <p>[備 考] 特にありません。</p>
    * @param conn DBConnectionオブジェクト
    * @param adtionBO 電力積算ユニット情報
    * @param userId ユーザID
    * @param startTime 起動開始時刻
    * @throws SQLException データベースアクセスエラーが発生した場合
    */
   private final void updateWattInfoTbl(DBConnection conn, AdtionUnitInfoGetBO adtionBO,
                   String userId, String startTime)  throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("電力情量報記録テーブル更新処理 開始");
        }
        // 電力量情報記録更新格納クラスの生成
        WattmeterInfoRecUpdBO wattRecUpdBO = new WattmeterInfoRecUpdBO();
        // 監視装置IDを設定
        wattRecUpdBO.setSotiId(adtionBO.getSotiId());
        // 計測日時を設定
        wattRecUpdBO.setDenKeiMdt(startTime);
        // 計測値エラーコードを設定
        wattRecUpdBO.setKeisokuErrCd(KeisokuErrCdConstants.COMMUNICATION_TROUBLE);
        // レコード更新を設定
        wattRecUpdBO.setRecUpdateId(WattmeterExtrConstants.FUNCTION_ID);
        // 電力量情報記録異常更新オブジェクト
        WattmeterInfoRecTrblUpdDAO trblUpdDAO =
                            new WattmeterInfoRecTrblUpdDAO(userId);

        wattRecUpdBO.setRecUpdateId(WattmeterExtrConstants.FUNCTION_ID);

        // 電力量情報記録異常更新処理
        trblUpdDAO.update(conn, wattRecUpdBO, true);
        if (MHH.isDebug()) {
            MHH.debug("電力量情報記録異常更新情報 [ " + wattRecUpdBO.toString() + "]");
            MHH.debug("電力情量報記録テーブル更新処理 終了");
        }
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
 * $Log: WattmeterUnitInfoSendBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */