package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.regintmeasinfo;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.message.eis.common.items.REUANo;
import jp.co.ntt_f.ops.message.eis.common.items.YoukyuId;
import jp.co.ntt_f.ops.message.eis.mure.RegIntMeasStartReqBO;
import jp.co.ntt_f.ops.message.eis.mure.group.REUANoList;
import jp.co.ntt_f.ops.message.eis.node.MureCommTrblNoticeBO;
import jp.co.ntt_f.ops.message.eis.node.SnmpCommTrblNoticeBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

/**
 * <p>[概 要] 定間隔計測情報ＭＵＲＥ通信異常回復処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 定間隔計測情報ＭＵＲＥ通信異常回復処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/13 CWK2-0023 SI3 対応。
 *            2006/04/19 CWK2-0137 SI4 対応。
 *            2006/07/17 CWK2-0147 PT2 対応。
 *            2006/09/13 CWK2-0103 FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 * @author 2006/03/13 藤本 薫 CWK2-0023 SI3 バグ修正
 * @author 2006/04/19 藤本 薫 CWK2-0137 SI4 バグ修正
 * @author 2006/07/17 野崎 啓史 CWK2-0147 PT2 故障対応
 * @author 2006/09/13 山口 優 CWK2-0103 FC2 ログ改善
 */
public final class RegIntMeasInfoMureCommTrblRecovBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasInfoMureCommTrblRecovBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 機能 ID です。
     */
    private static final String FUNCTION_ID = "A1851";

    /**
     * 実行機能名（処理名）：定間隔計測情報ＭＵＲＥ通信異常回復処理
     */
    private static final String FUNCTION_NAME = "定間隔計測情報 MURE 通信異常回復処理";

    /**
     * 処理開始時のメッセージ ID です。
     */
    private static final String INFO_START = "LZ00106";

    /**
    private static final String INFO_END = "LZ00107";
     */
    private static final String INFO_END = "LZ00107";

    /**
     * 通信異常（接続異常）のメッセージ ID です。
     */
    private static final String ERR_COMMUNICATION = "LZ00102";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(RegIntMeasInfoMureCommTrblRecovBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "RegIntMeasInfoMureCommTrblRecovBC";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RegIntMeasInfoMureCommTrblRecovBC() {
        this(null);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public RegIntMeasInfoMureCommTrblRecovBC(BusinessComponentContext componentContext) {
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

        AbstractNodeMessage req = (AbstractNodeMessage) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 開始ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME });
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 定間隔計測情報ＭＵＲＥ通信異常回復処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 定間隔計測情報ＭＵＲＥ通信異常回復処理に失敗した場合
     * @throws EscapeBusinessComponentException 定間隔計測情報ＭＵＲＥ通信異常回復処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // メッセージ ID を取得
        IEisMessage eisMessage = (IEisMessage)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);
        String messageId = eisMessage.getMessageId();

        try {

            // DB コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            if (messageId.equals(MureCommTrblNoticeBO.MESSAGE_ID.getValue())) {

                // MURE 装置を処理
                executeMure(conn, context);

            } else if (messageId.equals(SnmpCommTrblNoticeBO.MESSAGE_ID.getValue())) {

                // SNMP 装置を処理
                executeSnmp(conn, context);

            }

            if (MHH.isDebug()) {
                MHH.debug(FUNCTION_NAME + "終了");
            }
        } catch (SQLException e) {
            // データベース異常
            // ※ログは基盤で出力
            throw new BusinessComponentException(e.getMessage(), e);

        } catch (ComwareEisConnectionException e) {
            // EIS 通信異常
            // 致命的エラーログ出力
            // CWK2-0103 FC2 修正開始
//            writeFatalErrorLog(eisMessage.getUserId(),
//                            ERR_COMMUNICATION,
//                            new String[] {"通信サーバ～ＭＵＲＥ"},
//                            e);
            writeWarningLog(eisMessage.getUserId(),
                            ERR_COMMUNICATION,
                            new String[] {"通信サーバ～ＭＵＲＥ"},
                            e);
            // CWK2-0103 FC2 修正終了
            throw new EscapeBusinessComponentException();
        }
    }

    /**
     * <p>[概 要] MURE 装置に対する処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DB コネクション
     * @param context 共有オブジェクト格納オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws ComwareEisConnectionException サーバ・EIS 間通信でエラーが発生した場合
     */
    private void executeMure(DBConnection conn, BusinessComponentContext context)
                               throws SQLException, ComwareEisConnectionException {

        // MURE 通信異常通知電文取得
        MureCommTrblNoticeBO recvMureBO = (MureCommTrblNoticeBO) context
                                            .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        if (MHH.isDebug()) {
            MHH.debug("MURE 通信異常通知電文：" + recvMureBO.toString());
        }

        String centerDivId = recvMureBO.getCenterDivId().getValue(); // センタ接続装置 ID を取得


        // 定間隔計測値取得中の情報転送装置を特定
        RegIntMeasDuringInfoTransEquipGetBO duringEquipGetBO =
                                                new RegIntMeasDuringInfoTransEquipGetBO();
        duringEquipGetBO.setCenterDivId(centerDivId);
        duringEquipGetBO.setGenyouFlg(GenyouFlgConstants.FLAG_ON);
        duringEquipGetBO.setYoukyuSbt(YoukyuSbtConstants.REG_INT_MEASUREMENT);

        RegIntMeasDuringInfoTransEquipGetDAO duringEquipGetDAO =
                    new RegIntMeasDuringInfoTransEquipGetDAO(recvMureBO.getUserId());
        if (MHH.isDebug()) {
            MHH.debug("定間隔計測値取得中の情報転送装置取得条件：" + duringEquipGetBO.toString());
        }

        Iterator itDuringEquip = duringEquipGetDAO.select(conn, duringEquipGetBO).iterator();

        if (!itDuringEquip.hasNext()) {
            if (MHH.isDebug()) {
                MHH.debug("情報転送装置が無いので終了します");
            }
            // 定間隔計測値取得中の情報転送装置が無い場合は処理を終了
            return;
        }


        // 定間隔計測値取得中の削除された情報転送装置を特定
        RegIntMeasDelInfoTransEquipIdGetBO delEquipGetBO =
                                                new RegIntMeasDelInfoTransEquipIdGetBO();
        delEquipGetBO.setCenterDivId(centerDivId);

        RegIntMeasDelInfoTransEquipIdGetDAO delEquipGetDAO =
                    new RegIntMeasDelInfoTransEquipIdGetDAO(recvMureBO.getUserId());
        if (MHH.isDebug()) {
            MHH.debug("定間隔計測値取得中の削除された情報転送装置取得条件：" + delEquipGetBO.toString());
        }

        Iterator itDdelEquip = delEquipGetDAO.select(conn, delEquipGetBO).iterator();

        RegIntMeasDelInfoTransEquipIdGetBO recDelEquip;
        List delgXferId = new ArrayList();
        while (itDdelEquip.hasNext()) {

            recDelEquip = (RegIntMeasDelInfoTransEquipIdGetBO) itDdelEquip.next();
            delgXferId.add(recDelEquip.getXferId());
        }
        if (MHH.isDebug()) {
            MHH.debug("定間隔計測値取得中の削除された情報転送装置：" + delgXferId.toString());
        }


        if (!delgXferId.isEmpty()) {

            // 削除された情報転送装置の場合

            // 削除された情報転送装置に対する定間隔計測値を削除
            RegIntMeasValDeleteBO valDelBO = new RegIntMeasValDeleteBO();
            valDelBO.setXferId(delgXferId);
            valDelBO.setYoukyuSbt(YoukyuSbtConstants.REG_INT_MEASUREMENT);

            RegIntMeasValDeleteDAO valDelDAO =
                        new RegIntMeasValDeleteDAO(recvMureBO.getUserId());
            if (MHH.isDebug()) {
                MHH.debug("定間隔計測値削除条件：" + valDelBO.toString());
            }

            valDelDAO.delete(conn, valDelBO);

            // 削除された情報転送装置に対する要求管理を削除
            RegIntMeasReqManageDeleteBO reqManageDelBO = new RegIntMeasReqManageDeleteBO();
            reqManageDelBO.setXferId(delgXferId);
            reqManageDelBO.setYoukyuSbt(YoukyuSbtConstants.REG_INT_MEASUREMENT);

            RegIntMeasReqManageDeleteDAO reqManageDelDAO =
                        new RegIntMeasReqManageDeleteDAO(recvMureBO.getUserId());
            if (MHH.isDebug()) {
                MHH.debug("要求管理削除条件：" + reqManageDelBO.toString());
            }

            reqManageDelDAO.delete(conn, reqManageDelBO);
        }



        // 定間隔計測開始要求を作成
        RegIntMeasStartReqBO sendBO = new RegIntMeasStartReqBO();

        // 定間隔計測中情報転送装置情報取得結果
        RegIntMeasDuringInfoTransEquipGetBO recDuringEquip = null;
        // 要求ID
        long youkyuId = NullValueConstants.LONG_NULL;
        // 前レコードの要求ID
        long lastYoukyuId = NullValueConstants.LONG_NULL;
        // RE・UA 番号のリスト
        REUANoList reUaNoList = new REUANoList();
        // CWK2-0147PT2 修正開始
        // // CWK2-0023 SI3 追加開始
        // // 情報転送装置IDのリスト
        // List xferIdList = new ArrayList();
        // // CWK2-0023 SI3 追加終了

        // 前レコードの情報転送装置ID
        String lastXferId = null;
        // CWK2-0147PT2 修正終了

        // 要求IDごとに定間隔計測開始要求を送信
        while (itDuringEquip.hasNext()) {

            recDuringEquip = (RegIntMeasDuringInfoTransEquipGetBO) itDuringEquip.next();

            // CWK2-0137 SI4 追加開始
            if (delgXferId.contains(recDuringEquip.getXferId())) {
                // 削除された情報転送装置は処理しない
                continue;
            }
            // CWK2-0137 SI4 追加終了

            youkyuId = recDuringEquip.getYoukyuId();

            // CWK2-0147PT2 修正開始
            // // 前レコードの要求IDと等しい場合
            // // CWK2-0137 SI4 修正行
            // // if (lastYoukyuId == NullValueConstants.LONG_NULL || lastYoukyuId == youkyuId) {
            // if (youkyuId != 0 && (lastYoukyuId == NullValueConstants.LONG_NULL || lastYoukyuId == youkyuId)) {
            //
            //   // CWK2-0137 SI4 削除開始
            //   // // CWK2-0023 SI3 追加開始
            //   // if (youkyuId == 0) {
            //   //     // 要求IDが未設定の場合
            //   //     xferIdList.add(recDuringEquip.getXferId());
            //   // }
            //   // // CWK2-0023 SI3 追加終了
            //   // CWK2-0137 SI4 削除終了
            //
            //     // RE・UA 番号のリストにデータを追加します
            //     reUaNoList.add(new REUANo((short)recDuringEquip.getXferuaNo()));
            //     lastYoukyuId = youkyuId;
            //
            // } else {
            //
            //   // CWK2-0137 SI4 削除開始
            //   // // CWK2-0023 SI3 追加開始
            //   // if (lastYoukyuId == 0) {
            //   //     // 要求IDが未設定の場合
            //   //     // 要求ID採番
            //   //     lastYoukyuId = OracleSequenceGenerator.nextLongValue(conn, "A_YOUKYU_ID_SEQ");
            //   //     // 要求管理更新
            //   //     updateRequestManage(conn, lastYoukyuId, xferIdList, recvMureBO.getPersonalUserId().getValue());
            //   //     // 情報転送装置IDのリストをクリア
            //   //     xferIdList.clear();
            //   // }
            //   // // CWK2-0023 SI3 追加終了
            //   // CWK2-0137 SI4 削除終了
            //
            //     // CWK2-0137 SI4 追加行
            //     if (!reUaNoList.isEmpty()) {
            //         // 前レコードの要求IDと等しくなければ電文を送信する
            //         sendBO.setYoukyuId(new YoukyuId(lastYoukyuId));
            //         sendBO.setReUaNoList(reUaNoList);
            //
            //         if (MHH.isDebug()) {
            //             MHH.debug("定間隔計測開始要求電文：" + sendBO.toString());
            //         }
            //         // 電文送信
            //         sendToMureIndirectly(centerDivId, sendBO);
            //     // CWK2-0137 SI4 追加行
            //     }
            //
            //     // CWK2-0137 SI4 削除開始
            //     // // CWK2-0023 SI3 追加開始
            //     // if (youkyuId == 0) {
            //     //     // 要求IDが未設定の場合
            //     //     xferIdList.add(recDuringEquip.getXferId());
            //     // }
            //     // // CWK2-0023 SI3 追加終了
            //     // CWK2-0137 SI4 削除終了
            //
            //     // RE・UA 番号のリストをクリアする
            //     reUaNoList.clear();
            //     // RE・UA 番号のリストにデータを追加します
            //     reUaNoList.add(new REUANo((short)recDuringEquip.getXferuaNo()));
            //     lastYoukyuId = youkyuId;
            //
            //     // CWK2-0137 SI4 追加開始
            //     if (youkyuId == 0) {
            //         // 要求IDが未設定の場合
            //         // 要求ID採番
            //         youkyuId = OracleSequenceGenerator.nextLongValue(conn, "A_YOUKYU_ID_SEQ");
            //         // 要求管理更新
            //         xferIdList.add(recDuringEquip.getXferId());
            //         updateRequestManage(conn, youkyuId, xferIdList, recvMureBO.getPersonalUserId().getValue());
            //         xferIdList.clear();
            //
            //         sendBO.setYoukyuId(new YoukyuId(youkyuId));
            //         sendBO.setReUaNoList(reUaNoList);
            //         if (MHH.isDebug()) {
            //             MHH.debug("定間隔計測開始要求電文：" + sendBO.toString());
            //         }
            //         // 電文送信
            //         sendToMureIndirectly(centerDivId, sendBO);
            //         reUaNoList.clear();
            //     }
            //     // CWK2-0137 SI4 追加終了
            // }

            // 要求IDがある場合
            if (youkyuId != 0) {

                // 送信済み情報転送装置IDとする
                lastXferId = recDuringEquip.getXferId();
            // 要求IDがない場合
            } else {

                // 送信済み情報転送装置IDの場合
                youkyuId = recDuringEquip.getXferId().equals(lastXferId)
                                ? lastYoukyuId : OracleSequenceGenerator.nextLongValue(conn, "A_YOUKYU_ID_SEQ");

                // 要求管理更新
                List updXferIdList = new ArrayList();
                updXferIdList.add(recDuringEquip.getXferId());
                updateRequestManage(conn, youkyuId, updXferIdList, recvMureBO.getPersonalUserId().getValue());
            }

            // 未送信の要求IDの場合
            if (youkyuId != lastYoukyuId) {
                reUaNoList.add(new REUANo((short)recDuringEquip.getXferuaNo()));
                sendBO.setYoukyuId(new YoukyuId(youkyuId));
                sendBO.setReUaNoList(reUaNoList);
                if (MHH.isDebug()) {
                    MHH.debug("定間隔計測開始要求電文：" + sendBO.toString());
                }
                // 電文送信
                sendToMureIndirectly(centerDivId, sendBO);
                reUaNoList.clear();

                lastYoukyuId = youkyuId;
            }
            // CWK2-0147PT2 修正終了
        }

        // CWK2-0137 SI4 削除開始
        // // CWK2-0023 SI3 追加開始
        // if (youkyuId == 0) {
        //     // 要求IDが未設定の場合
        //     // 要求ID採番
        //     lastYoukyuId = OracleSequenceGenerator.nextLongValue(conn, "A_YOUKYU_ID_SEQ");
        //     // 要求管理更新
        //     updateRequestManage(conn, lastYoukyuId, xferIdList, recvMureBO.getPersonalUserId().getValue());
        // }
        // // CWK2-0023 SI3 追加終了
        // CWK2-0137 SI4 削除終了

        // CWK2-0147PT2 削除開始
        // // CWK2-0137 SI4 追加行
        // if (!reUaNoList.isEmpty()) {
        //     // 定間隔計測開始要求電文を送信する
        //     sendBO.setYoukyuId(new YoukyuId(lastYoukyuId));
        //     sendBO.setReUaNoList(reUaNoList);
        //     if (MHH.isDebug()) {
        //         MHH.debug("定間隔計測開始要求電文：" + sendBO.toString());
        //     }
        //     sendToMureIndirectly(centerDivId, sendBO);
        // // CWK2-0137 SI4 追加行
        // }
        // CWK2-0147PT2 削除終了
    }

    /**
     * <p>[概 要] SNMP 装置に対する処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DB コネクション
     * @param context 共有オブジェクト格納オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void executeSnmp(DBConnection conn, BusinessComponentContext context)
                               throws SQLException {

        // SNMP 通信異常通知電文取得
        SnmpCommTrblNoticeBO recvSnmpBO = (SnmpCommTrblNoticeBO) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);
        if (MHH.isDebug()) {
            MHH.debug("SNMP 通信異常通知電文：" + recvSnmpBO.toString());
        }

        // 処理を終了する
        return;

    }

    /**
     * <p>[概 要] 要求管理テーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0023 SI3対応により追加。</p>
     * @param conn DBコネクション
     * @param youkyuId 要求ID
     * @param xferIdList 情報転送装置ID
     * @param recUpdateId レコード更新者
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void updateRequestManage(DBConnection conn, long youkyuId, List xferIdList,
                                       String recUpdateId) throws SQLException {

        if (recUpdateId == null) {
            recUpdateId = FUNCTION_ID;
        }

        UpdateClause update = new UpdateClause();
        update.longColumn("A_YOUKYU_ID").setValue(youkyuId);
        update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        update.stringColumn("A_REC_UPDATE_ID").setValue(recUpdateId);

        WhereClause where = new WhereClause();
        where.stringColumn("A_XFER_ID").in((String[])xferIdList.toArray(new String[xferIdList.size()]));
        where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.REG_INT_MEASUREMENT);

        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createUpdHintComment(PG_NAME));
        SimpleSQLExecuter.update(conn, "E_REQUEST", update, where, hint, true);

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

        AbstractNodeMessage req = (AbstractNodeMessage) context
                        .get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 終了ログ
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(req.getUserId());
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME });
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
 * $Log: RegIntMeasInfoMureCommTrblRecovBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
