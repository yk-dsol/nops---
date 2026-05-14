package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.alarmmask;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.soap.ISoapMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.common.constants.AlarmMaskResultConstants;
import jp.co.ntt_f.ops.operation.common.constants.AlarmMaskUpdKindConstants;
import jp.co.ntt_f.ops.operation.soap.monitoring.AlarmMaskSetupReplyBO;
import jp.co.ntt_f.ops.operation.soap.monitoring.AlarmMaskSetupReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 警報マスク設定編集処理クラスです。</p>
 * <p>[詳 細] 電文により取得したデータを警報マスク設定テーブルに反映します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE21.0.8, Raspberry 1.4.2, WebLogic 14.1.2, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>[履 歴] IV-V1-2-1 対応。</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 貞祥
 * @author 2026/03/17 市川 伸悟 IV-V1-2-1 対応
 */
final class AlarmMaskSetupBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmMaskSetupBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(AlarmMaskSetupBC.class);

    /**
     * 警報マスク設定ＩＤを採番するための順序疑似列名です。
     */
    private static final String SEQ_NAME_SET = "A_KEIHO_MSK_ID_SEQ";

    /**
     * 実行機能名。
     */
    private static final String FUNCTION_NAME = "警報マスク設定編集処理";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public AlarmMaskSetupBC(BusinessComponentContext context) {
        super(context);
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

        if (MHH.isDebug()) {
            MHH.debug("[AMSBC_Start] " + this.getClass().getName());
        }

        // コネクションの取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // BOの作成
        AlarmMaskSetupReqBO alarmMaskSetupReqBO
            = (AlarmMaskSetupReqBO)context.get(ISoapMessage.REQUEST_MESSAGE_KEY);

        //終了日時削除処理用
        AlarmMaskSetupEndYmdDeleteBO alarmMaskSetupEndYmdDeleteBO = new AlarmMaskSetupEndYmdDeleteBO();

        //更新種別により処理を分岐
        try {
            int updKind = Integer.valueOf(alarmMaskSetupReqBO.getUpdKind()).intValue();
            //追加の場合
            if (updKind == AlarmMaskUpdKindConstants.ADD) {

                // 接続済みの監視装置件数を取得します。
                MonitoringConnectCountSelectDAO countSelectDAO = new MonitoringConnectCountSelectDAO(null);
                MHH.debug("MonitoringConnectCountSelectDAO 起動：");
                ArrayList ret = (ArrayList)countSelectDAO.select(conn, alarmMaskSetupReqBO);
                int connectCnt = ((Integer)ret.get(0)).intValue();

                // 監視装置ＩＤの繰返し件数を取得します。
                int sotiCnt = Integer.valueOf(alarmMaskSetupReqBO.getRepeatSotiId().trim()).intValue();
                if (sotiCnt != connectCnt) {
                    // 接続済み監視装置件数と電文の監視装置繰返し回数が一致いない場合
                    MHH.debug("監視システム未接続の監視装置が存在します。");

                    //警報マスク設定応答電文の設定
                    setAlarmMaskSetupReplyBO(context, AlarmMaskResultConstants.MONITORING_SYSTEM_CONNECTERR);
                    throw new EscapeBusinessComponentException();
                }

                // IV-V1-2-1 変更開始　String[]→SotiIdArrayBO
                //String[] sotiId = alarmMaskSetupReqBO.getSotiId();
                List<String> sotiId = alarmMaskSetupReqBO.getSotiId().getSotiId();

                //終了日時削除処理用の監視装置IDを格納
                //alarmMaskSetupEndYmdDeleteBO.setSotiId(sotiId);
                alarmMaskSetupEndYmdDeleteBO.getSotiId().setSotiId(sotiId);
                // IV-V1-2-1 変更終了　String[]→SotiIdArrayBO
                context.put(AlarmMaskSetupEndYmdDeleteBO.MESSAGE_KEY, alarmMaskSetupEndYmdDeleteBO);

                //DBの作成
                AlarmMaskSetupInsertDAO alarmMaskSetInsertDAO
                    = new AlarmMaskSetupInsertDAO(alarmMaskSetupReqBO.getUserId());
                //BOの作成
                AlarmMaskSetupInsertBO alarmMaskSetupInsertBO = new AlarmMaskSetupInsertBO();

                //データセット
                alarmMaskSetupInsertBO.setUserId(alarmMaskSetupReqBO.getUserId());
                alarmMaskSetupInsertBO.setSguJisiSYMD(alarmMaskSetupReqBO.getSguJisiSYMD());
                alarmMaskSetupInsertBO.setSguJisiEYMD(alarmMaskSetupReqBO.getSguJisiEYMD());

                //繰り返し回数（監視装置ID）
                for (int i = 0; i < Integer.valueOf(alarmMaskSetupReqBO.getRepeatSotiId().trim()).intValue(); i++) {

                    //警報マスクIDを採番
                    long lngKeihoMskId = OracleSequenceGenerator.nextLongValue(conn, SEQ_NAME_SET);
                    alarmMaskSetupInsertBO.setInsKeihoMskId(Long.toString(lngKeihoMskId));

                    MHH.debug("採番した警報マスクID=" + lngKeihoMskId);

                    //監視装置IDを取得
                    // IV-V1-2-1 変更開始　String[]→SotiIdArrayBO
                    //alarmMaskSetupInsertBO.setInsSotiId(sotiId[i]);
                    alarmMaskSetupInsertBO.setInsSotiId(sotiId.get(i));
                    // IV-V1-2-1 変更終了　String[]→SotiIdArrayBO
                    // 登録処理
                    alarmMaskSetInsertDAO.insert(conn, alarmMaskSetupInsertBO);
                }

            //変更の場合
            } else if (updKind == AlarmMaskUpdKindConstants.UPDATE) {

                // IV-V1-2-1 変更開始　String[]→keihoMskIdArrayBO
                //String[] keihoMskId = alarmMaskSetupReqBO.getKeihoMskId();
                List<String> keihoMskId = alarmMaskSetupReqBO.getKeihoMskId().getkeihoMskId();

                //終了日時削除処理用の警報マスク設定IDを格納
                //alarmMaskSetupEndYmdDeleteBO.setKeihoMskId(keihoMskId);
                alarmMaskSetupEndYmdDeleteBO.getKeihoMskId().setKeihoMskId(keihoMskId);
                // IV-V1-2-1 変更終了　String[]→KeihoMskArrayBO

                //DBの作成
                AlarmMaskSetupUpdDAO alarmMaskSetupUpdDAO
                    = new AlarmMaskSetupUpdDAO(alarmMaskSetupReqBO.getUserId());

                // 更新処理
                int count = alarmMaskSetupUpdDAO.update(conn, alarmMaskSetupReqBO);
                if (count != 1) {
                    //警報マスク設定応答電文の設定
                    setAlarmMaskSetupReplyBO(context, AlarmMaskResultConstants.MONITORING_EQUIP_LOGICALERR);
                    //ログの設定
                    // IV-V1-2-1 変更開始　String[]→keihoMskIdArrayBO
                    //setErrorLogHelper(alarmMaskSetupReqBO.getUserId(), keihoMskId[0]);
                    setErrorLogHelper(alarmMaskSetupReqBO.getUserId(), (String)keihoMskId.get(0));
                    // IV-V1-2-1 変更終了　String[]→keihoMskIdArrayBO
                    throw new EscapeBusinessComponentException();
                }

            //削除の場合
            } else if (updKind == AlarmMaskUpdKindConstants.DELETE) {

                // IV-V1-2-1 変更開始　String[]→keihoMskIdArrayBO
                //String[] keihoMskId = alarmMaskSetupReqBO.getKeihoMskId();
                List<String> keihoMskId = alarmMaskSetupReqBO.getKeihoMskId().getkeihoMskId();

                //終了日時削除処理用の警報マスク設定IDを格納
                //alarmMaskSetupEndYmdDeleteBO.setKeihoMskId(keihoMskId);
                alarmMaskSetupEndYmdDeleteBO.getKeihoMskId().setKeihoMskId(keihoMskId);
                // IV-V1-2-1 変更終了　String[]→keihoMskIdArrayBO

                // DBの作成
                AlarmMaskSetupDeleteDAO alarmMaskSetupDeleteDAO
                    = new AlarmMaskSetupDeleteDAO(alarmMaskSetupReqBO.getUserId());
                //BOの作成
                AlarmMaskSetupDeleteBO alarmMaskSetupDeleteBO = new AlarmMaskSetupDeleteBO();

                //データセット
                alarmMaskSetupDeleteBO.setUserId(alarmMaskSetupReqBO.getUserId());

                //繰り返し回数（警報マスク設定ID）
                for (int i = 0; i < Integer.valueOf(alarmMaskSetupReqBO.getRepeatKeihoMskId().trim()).intValue(); i++) {

                    //警報マスク設定IDを取得
                    // IV-V1-2-1 変更開始　String[]→keihoMskIdArrayBO
                    //alarmMaskSetupDeleteBO.setDelKeihoMskId(keihoMskId[i]);
                    alarmMaskSetupDeleteBO.setDelKeihoMskId(keihoMskId.get(i));
                    // IV-V1-2-1 変更終了　String[]→keihoMskIdArrayBO 

                    // 論理削除処理
                    int count = alarmMaskSetupDeleteDAO.update(conn, alarmMaskSetupDeleteBO);
                    if (count != 1) {
                        //警報マスク設定応答電文の設定
                        setAlarmMaskSetupReplyBO(context, AlarmMaskResultConstants.MONITORING_EQUIP_LOGICALERR);
                        //ログの設定
                        // IV-V1-2-1 変更開始　String[]→keihoMskIdArrayBO
                        //setErrorLogHelper(alarmMaskSetupReqBO.getUserId(), keihoMskId[i]);
                        setErrorLogHelper(alarmMaskSetupReqBO.getUserId(), keihoMskId.get(i));
                        // IV-V1-2-1 変更終了　String[]→keihoMskIdArrayBO
                        throw new EscapeBusinessComponentException();
                    }
                }
            }

            //データ設定
            alarmMaskSetupEndYmdDeleteBO.setUserId(alarmMaskSetupReqBO.getUserId());

            //終了日削除処理用監視装置IDの取得
            if (Integer.valueOf(alarmMaskSetupReqBO.getUpdKind().trim()).intValue()
                    == AlarmMaskUpdKindConstants.UPDATE
                || Integer.valueOf(alarmMaskSetupReqBO.getUpdKind().trim()).intValue()
                == AlarmMaskUpdKindConstants.DELETE) {

                //DBの作成
                AlarmMaskSetupSotiIdSelectDAO alarmMaskSetupSotiIdSelectDAO
                    = new AlarmMaskSetupSotiIdSelectDAO(alarmMaskSetupReqBO.getUserId());

                //終了日削除処理用警報マスク設定IDの取得
                // IV-V1-2-1 変更開始　String[]→keihoMskIdArrayBO
                //String[] endKeihoMskId = alarmMaskSetupEndYmdDeleteBO.getKeihoMskId();
                List<String> endKeihoMskId = alarmMaskSetupEndYmdDeleteBO.getKeihoMskId().getkeihoMskId();
                // IV-V1-2-1 変更終了　String[]→keihoMskIdArrayBO

                ArrayList sotiIdList = new ArrayList();

                //警報マスク設定ID分繰り返し
                // IV-V1-2-1 変更開始　String[]→keihoMskIdArrayBO
                // String[] endSotiId = null;
                List<String> endSotiId = null;
                // for (int i = 0; i < endKeihoMskId.length; i++) {
                //     alarmMaskSetupEndYmdDeleteBO.setEndYmdKeihoMaskId(endKeihoMskId[i]);
                for (int i = 0; i < endKeihoMskId.size(); i++) {
                    alarmMaskSetupEndYmdDeleteBO.setEndYmdKeihoMaskId(endKeihoMskId.get(i));
                    // IV-V1-2-1 変更終了　String[]→keihoMskIdArrayBO

                    //検索処理
                    Iterator it = alarmMaskSetupSotiIdSelectDAO.select(conn, alarmMaskSetupEndYmdDeleteBO).iterator();

                    if (it.hasNext()) {
                        AlarmMaskSetupEndYmdDeleteBO row = (AlarmMaskSetupEndYmdDeleteBO)it.next();
                        sotiIdList.add(row.getEndYmdSotiId());
                    // ０件の場合エラー
                    } else {
                        //警報マスク設定応答電文の設定
                        setAlarmMaskSetupReplyBO(context, AlarmMaskResultConstants.DBERR);
                        //ログの設定
                        // IV-V1-2-1 変更開始　String[]→keihoMskIdArrayBO
                        // setErrorLogHelper(alarmMaskSetupReqBO.getUserId(), endKeihoMskId[i]);
                        setErrorLogHelper(alarmMaskSetupReqBO.getUserId(), endKeihoMskId.get(i));
                        // IV-V1-2-1 変更終了　String[]→keihoMskIdArrayBO
                        throw new EscapeBusinessComponentException();
                    }

                }

                // IV-V1-2-1 変更開始　String[]→SotiIdIdArrayBO
                // int ii = 0;
                // endSotiId = new String[sotiIdList.size()];
                // endSotiId = new ArrayList<String>();
                // Iterator endSotiIdRow = sotiIdList.iterator();
                // while (endSotiIdRow.hasNext()) {
                //     endSotiId[ii] = endSotiIdRow.next().toString();
                //     ii++;
                // }

                //終了日削除処理用監視装置IDの設定
                // alarmMaskSetupEndYmdDeleteBO.setSotiId(endSotiId);
                alarmMaskSetupEndYmdDeleteBO.getSotiId().setSotiId(sotiIdList);
                // IV-V1-2-1 変更終了　String[]→SotiIdIdArrayBO

                context.put(AlarmMaskSetupEndYmdDeleteBO.MESSAGE_KEY, alarmMaskSetupEndYmdDeleteBO);
            }

            //警報マスク設定テーブルの物理削除（終了日時）
            // DBの作成
            AlarmMaskSetupDeleteEndDAO alarmMaskSetupDeleteEndDAO
                = new AlarmMaskSetupDeleteEndDAO(alarmMaskSetupReqBO.getUserId());

            //終了日削除処理用監視装置IDの取得
            // IV-V1-2-1 変更開始　String[]→SotiIdIdArrayBO
            // String[] delSotiId = alarmMaskSetupEndYmdDeleteBO.getSotiId();
            List<String> delSotiId = alarmMaskSetupEndYmdDeleteBO.getSotiId().getSotiId();

            //監視装置ID分繰り返し
            // for (int i = 0; i < delSotiId.length; i++) {

            //     alarmMaskSetupEndYmdDeleteBO.setEndYmdSotiId(delSotiId[i]);
            for (int i = 0; i < delSotiId.size(); i++) {

                alarmMaskSetupEndYmdDeleteBO.setEndYmdSotiId(delSotiId.get(i));
            // IV-V1-2-1 変更終了　String[]→SotiIdIdArrayBO

                alarmMaskSetupDeleteEndDAO.delete(conn, alarmMaskSetupEndYmdDeleteBO);
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug("[AMSBC_End]   " + this.getClass().getName());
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

    /**
     * <p>[概 要] 警報マスク設定応答電文の設定。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @param errNo エラー番号
     */
    private void setAlarmMaskSetupReplyBO(BusinessComponentContext context, String errNo) {

        // 警報マスク設定応答電文の設定
        AlarmMaskSetupReplyBO res
            = (AlarmMaskSetupReplyBO)context.get(ISoapMessage.RESPONSE_MESSAGE_KEY);
        // 処理結果
        res.setProcResult(errNo);
    }

    /**
     * <p>[概 要] ログの設定。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザーＩＤ
     * @param keihoMskId 警報マスク設定ＩＤ
     */
    private void setErrorLogHelper(String userId, String keihoMskId) {

        // ログの設定
        String[] messageValue = new String[]{"警報マスク設定", "警報マスク設定ＩＤ＝" + keihoMskId};
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setUserId(userId);
        logHelper.setExecutorName(getFunctionName());
        logHelper.setMessageId("LZ00108");
        logHelper.setMessageValues(messageValue);
        logHelper.writeLog();
    }
}

/*
 * $Log: AlarmMaskSetupBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
