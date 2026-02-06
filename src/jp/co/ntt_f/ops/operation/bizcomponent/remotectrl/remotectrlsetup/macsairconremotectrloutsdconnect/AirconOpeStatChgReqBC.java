package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrloutsdconnect;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HWebFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.common.bizcomponent.util.SendJmsQueueBO;
import jp.co.ntt_f.ops.common.constants.JmsConnectionFactoryConstants;
import jp.co.ntt_f.ops.common.util.db.SimpleSQLExecuterUtil;
import jp.co.ntt_f.ops.operation.mdb.remotectrl.remotectrl.remotectrl.MacsAirconOpeStatChgReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 空調運転状態変更要求処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 */
final class AirconOpeStatChgReqBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AirconOpeStatChgReqBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "空調運転状態変更要求処理";

    /**
     * 機能IDです。
     */
    private static final String FUNCTION_ID = "D0107";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "AirconOpeStatChgReqBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PG_NAME);

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHintComment(PG_NAME);

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(AirconOpeStatChgReqBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public AirconOpeStatChgReqBC(BusinessComponentContext context) {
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
        AbstractCsMessage req = (AbstractCsMessage) context
                        .get(AbstractMacsAirconRemoteCtrlBO.PARAM_KEY);
        // 開始ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(MacsAirconLogUtil.INFO_START);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 空調運転状態変更要求処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 空調運転状態変更要求処理に失敗した場合
     * @throws EscapeBusinessComponentException 空調運転状態変更要求処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        AbstractMacsAirconRemoteCtrlBO req = (AbstractMacsAirconRemoteCtrlBO) context
                        .get(AbstractMacsAirconRemoteCtrlBO.PARAM_KEY);
        try {
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
            // MACS空調シリアル制御要求電文受信
            TemptInfoGetBO row = new TemptInfoGetBO();
            MacsAirconSerialCtrlReqBO reqBo = (MacsAirconSerialCtrlReqBO) req;
            for (int i = 0; i < reqBo.getZoneInfoNum() && i < reqBo.getGroup().length; i++) {
                // ゾーン情報繰り返し部を取得
                MacsAirconSerialCtrlReqGroup zoneInfoGroup = reqBo.getGroup()[i];
                for (int j = 0; j < zoneInfoGroup.getUnitInfoNum() && j < zoneInfoGroup.getGroup().length; j++) {
                    // ユニット情報繰り返し部を取得
                    MacsAirconSerialCtrlReqGroupGroup unitInfoGroup = zoneInfoGroup.getGroup()[j];

                    if (reqBo.getHwebFlg() == HWebFlgConstants.FLAG_ON) {
                        // 保守支援ｗｅｂから要求の場合(温度情報Ｅｎを参照しない)

                        // 遠隔制御設定ＩＤの取得
                        Iterator enkIt = selectEnkseId(conn, reqBo).iterator();
                        if (enkIt.hasNext()) {
                            row = (TemptInfoGetBO)enkIt.next();
                        }

                        // MACS空調遠隔制御関係情報を更新
                        int updCount = macsUpd(conn, reqBo, zoneInfoGroup, unitInfoGroup, row);
                        if (updCount == 0) {
                            // 処理結果が該当データなしの場合はログ(LZ00108)
                            MacsAirconLogUtil.writeDBErrorLog(FUNCTION_NAME, reqBo.getUserId(),
                                            "E_MACS_REMCONTL_S", "A_ENKSE_ID = "
                                                            + row.getEnkseId());

                            throw new EscapeBusinessComponentException();
                        }

                    } else {
                        // ＭＡＣＳ遠隔制御設定画面からの要求の場合

                        // 温度情報取得処理
                        TemptInfoGetBO paramBo = new TemptInfoGetBO();
                        paramBo.setYoukyukId(reqBo.getYoukyukId());
                        paramBo.setSotiId(reqBo.getSotiId());
                        paramBo.setYoukyuSbt(YoukyuSbtConstants.REMOTE_CONTROL);
                        paramBo.setZoneNo(zoneInfoGroup.getZoneNo());
                        paramBo.setUnitNo(unitInfoGroup.getUnitNo());
                        TemptInfoGetDAO temptDao = new TemptInfoGetDAO(FUNCTION_NAME, reqBo.getUserId());
                        Iterator temptIt = temptDao.select(conn, paramBo).iterator();
                        row = new TemptInfoGetBO();
                        if (temptIt.hasNext()) {
                            row = (TemptInfoGetBO)temptIt.next();
                        } else {
                            // 遠隔制御設定ＩＤの取得
                            Iterator enkIt = selectEnkseId(conn, reqBo).iterator();
                            if (enkIt.hasNext()) {
                                row = (TemptInfoGetBO)enkIt.next();
                            }
                        }
                        // MACS空調遠隔制御関係情報を更新
                        int updCount = macsUpd(conn, reqBo, zoneInfoGroup, unitInfoGroup, row);
                        if (updCount == 0) {
                            // 処理結果が該当データなしの場合はログ(LZ00108)
                            MacsAirconLogUtil.writeDBErrorLog(FUNCTION_NAME, reqBo.getUserId(),
                                            "E_MACS_REMCONTL_S", "A_ENKSE_ID = "
                                                            + row.getEnkseId()
                                                            + ", A_ZONE_NO = "
                                                            + zoneInfoGroup.getZoneNo()
                                                            + ", A_UNIT_NO = "
                                                            + unitInfoGroup.getUnitNo());

                            throw new EscapeBusinessComponentException();
                        }
                    }
                }
            }
            // MACS空調シリアル制御応答電文編集(正常)
            MacsAirconSerialCtrlReplyBO resBo = new MacsAirconSerialCtrlReplyBO();
            resBo.setSenderFunctionId(FUNCTION_ID);
            resBo.setSenderFunctionName(FUNCTION_NAME);
            resBo.setStatus(MacsAirconSerialCtrlReplyBO.STATUS_NORMAL);
            // MACS空調遠隔制御機能へ空調温度設定値取得応答電文を送信
            context.put(MacsAirconSerialCtrlReplyBO.PARAM_KEY, resBo);
            // MACS空調運転状態変更要求電文を編集
            MacsAirconOpeStatChgReqBO macsReqBo = new MacsAirconOpeStatChgReqBO(reqBo);
            macsReqBo.setSenderFunctionId(FUNCTION_ID);
            macsReqBo.setSenderFunctionName(FUNCTION_NAME);
            macsReqBo.setEnkseId(row.getEnkseId());
            if (MHH.isDebug()) {
                MHH.debug("MACS空調運転状態変更要求電文: " + macsReqBo.toString());
            }

            // JMSキューに送信する電文の編集
            SendJmsQueueBO sendBO = new SendJmsQueueBO();
            sendBO.setUserId(reqBo.getUserId());
            sendBO.setConnectionFactory(JmsConnectionFactoryConstants.JMS_CONNECTION_FACTORY);
            sendBO.setQueueName(MacsAirconOpeStatChgReqBO.QUEUE);
            sendBO.setMessage(macsReqBo);

            // JMSキュー送信用電文をコンテキストに設定する。
            context.put(SendJmsQueueBO.PARAM_KEY, sendBO);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 遠隔制御設定ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqBo MACS空調シリアル制御要求電文
     * @return 遠隔制御設定ＩＤ
     * @throws SQLException DBエラー
     */
    private List selectEnkseId(DBConnection conn, MacsAirconSerialCtrlReqBO reqBo)
                    throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("遠隔制御設定処理 開始");
        }
        HintClause hintClauseSel = new HintClause();
        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        hintClauseSel.clear();
        where.clear();
        selClause.clear();
        hintClauseSel.setComment(HINT_SEL);

        // 検索条件
        where.longColumn("A_YOUKYUK_ID").equal(reqBo.getYoukyukId());       // 要求管理IDを設定
        where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.REMOTE_CONTROL);     // 要求種別に(遠隔制御設定)を設定
        // 取得項目
        selClause.column("A_ENKSE_ID");           // 遠隔制御設定ID
        Iterator it = SimpleSQLExecuter.select(conn, "E_REQUEST", selClause, where, hintClauseSel).iterator();

        // このメソッドからの戻り値
        List result = new ArrayList();
        while (it.hasNext()) {
            // 取得結果分、定間隔管理IDを取得
            HashMap row = (HashMap) it.next();
            TemptInfoGetBO group = new TemptInfoGetBO();
            group.setEnkseId(((BigDecimal)row.get("A_ENKSE_ID")).longValue());
            result.add(group);
        }

        // 検索結果を返却
        return result;
    }


    /**
     * <p>[概 要] MACS空調遠隔制御設定テーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqBo MACS空調シリアル制御要求電文
     * @param zoneInfoGroup ゾーン情報部分
     * @param unitInfoGroup ユニット情報部分
     * @param row 温度情報取得結果
     * @return 更新件数
     * @throws SQLException DBエラー
     */
    private int macsUpd(DBConnection conn, MacsAirconSerialCtrlReqBO reqBo,
                    MacsAirconSerialCtrlReqGroup zoneInfoGroup,
                    MacsAirconSerialCtrlReqGroupGroup unitInfoGroup, TemptInfoGetBO row)
                    throws SQLException {
        int count = 0;
        if (row != null) {
            UpdateClause updClause = new UpdateClause();
            WhereClause where = new WhereClause();
            HintClause hint = new HintClause();
            hint.setComment(HINT_UPD);
            updClause.stringColumn("A_SEIGYOKOMOKU").setValue(
                            unitInfoGroup.getSeigyokomoku());
            updClause.intColumn("A_SEIGYO_NO")
                            .setValue(unitInfoGroup.getSeigyoRelayNo());

            // 保守支援web以外からの処理の時、温度情報関連の更新を行う
            if (reqBo.getHwebFlg() != HWebFlgConstants.FLAG_ON) {
                if (row.getUntnCd() != NullValueConstants.INT_NULL) {
                    SimpleSQLExecuterUtil.setIntNull(updClause, "A_UNTN_CD", row.getUntnCd());
                }
                if (row.getOndo() != null) {
                    updClause.stringColumn("A_SITU_ONDO_MAE").setValue(row.getOndo());
                }
                if (row.getOndoSetS() != null) {
                    updClause.stringColumn("A_ONDO_MAE_S").setValue(row.getOndoSetS());
                }
                if (row.getOndoSetH() != null) {
                    updClause.stringColumn("A_ONDO_MAE_H").setValue(row.getOndoSetH());
                }
            }

            updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
            updClause.stringColumn("A_REC_UPDATE_ID").setValue(reqBo.getPersonalUserId());
            where.longColumn("A_ENKSE_ID").equal(row.getEnkseId());
            where.stringColumn("A_ZONE_NO").equal(zoneInfoGroup.getZoneNo());
            where.stringColumn("A_UNIT_NO").equal(unitInfoGroup.getUnitNo());
            count = SimpleSQLExecuter.update(conn, "E_MACS_REMCONTL_S", updClause, where,
                            hint, true);
        }
        return count;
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
        AbstractCsMessage req = (AbstractCsMessage) context
                        .get(AbstractMacsAirconRemoteCtrlBO.PARAM_KEY);
        // 終了ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(MacsAirconLogUtil.INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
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
 * $Log: AirconOpeStatChgReqBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
