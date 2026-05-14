package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.alarmmask;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.soap.ISoapMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.JyotaiKbnCdConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.monitoring.common.monitorserverget.CondSotiId;
import jp.co.ntt_f.ops.operation.common.constants.AlarmMaskResultConstants;
import jp.co.ntt_f.ops.operation.soap.monitoring.AlarmMaskSetupReplyBO;
import jp.co.ntt_f.ops.operation.soap.monitoring.AlarmMaskSetupReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 警報マスク管理編集処理クラスです。</p>
 * <p>[詳 細] 警報マスク設定テーブルより取得したデータを警報マスク管理テーブルに反映します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE21.0.8, Raspberry 1.4.2, WebLogic 14.1.2, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>[履 歴] IV-V1-2-1 対応。</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 貞祥
 * @author 2026/03/17 市川 伸悟 IV-V1-2-1 対応
 */
final class AlarmMaskManageBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmMaskManageBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(AlarmMaskManageBC.class);

    /**
     * 実行機能名。
     */
    private static final String FUNCTION_NAME = "警報マスク設定編集処理";

    /**
     * 警報マスク管理ＩＤを採番するための順序疑似列名です。
     */
    private static final String SEQ_NAME_MNG = "A_KEIHO_MASK_MNG_ID_SEQ";

    /**
     * 警報マスク管理ＩＤの桁数です。
     */
    private static final int PRECISION_MNG = 16;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public AlarmMaskManageBC(BusinessComponentContext context) {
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
            MHH.debug("[AMCBC_Start] " + this.getClass().getName());
        }

        // コネクションの取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // BOの作成
        AlarmMaskSetupReqBO alarmMaskSetupReqBO = (AlarmMaskSetupReqBO)context.get(ISoapMessage.REQUEST_MESSAGE_KEY);
        AlarmMaskSetupEndYmdDeleteBO alarmMaskSetupEndYmdDeleteBO
            = (AlarmMaskSetupEndYmdDeleteBO)context.get(AlarmMaskSetupEndYmdDeleteBO.MESSAGE_KEY);
        AlarmMaskManageBO alarmMaskManageBO = new AlarmMaskManageBO();

        //データ設定
        alarmMaskManageBO.setUserId(alarmMaskSetupReqBO.getUserId());
        Timestamp tspProcBaseDt = new Timestamp(System.currentTimeMillis());
        alarmMaskManageBO.setProcBaseDt(tspProcBaseDt);

        ArrayList dbSguJisiSYmdList = new ArrayList();
        ArrayList dbSguJisiEYmdList = new ArrayList();
        ArrayList sguJisiSYmdList = new ArrayList();
        ArrayList sguJisiEYmdList = new ArrayList();

        try {

            // 監視装置ID
            // IV-V1-2-1 変更開始　String[]→SotiIdIdArrayBO
            // String[] sotiId = alarmMaskSetupEndYmdDeleteBO.getSotiId();
            String[] sotiId = new String[alarmMaskSetupEndYmdDeleteBO.getSotiId().getSotiId().size()];
            for (int i = 0; i < alarmMaskSetupEndYmdDeleteBO.getSotiId().getSotiId().size(); i++) {
                sotiId[i] = alarmMaskSetupEndYmdDeleteBO.getSotiId().getSotiId().get(i);
            }
            // IV-V1-2-1 変更終了　String[]→SotiIdIdArrayBO

            //警報マスク管理テーブルを削除
            for (int i = 0; i < sotiId.length; i++) {
                AlarmMaskManageDeleteDAO alarmMaskManageDeleteDAO
                    = new AlarmMaskManageDeleteDAO(alarmMaskSetupReqBO.getUserId());
                alarmMaskManageBO.setManageSotiIdDel(sotiId[i]);
                alarmMaskManageDeleteDAO.delete(conn, alarmMaskManageBO);
            }

            //警報マスク管理登録
            //DBの作成
            AlarmMaskManageSelectDAO alarmMaskManageSelectDAO
                = new AlarmMaskManageSelectDAO(alarmMaskSetupReqBO.getUserId());


            // 処理済み監視装置ＩＤ保存用
            Set sotiIdSet = new HashSet();

            //監視装置ID分繰り返し
            for (int i = 0; i < sotiId.length; i++) {

                // 同一監視装置の場合は、処理をしません。
                if (sotiIdSet.contains(sotiId[i])) {
                    continue;
                } else {
                    sotiIdSet.add(sotiId[i]);
                }

                //データ設定
                alarmMaskManageBO.setManageSotiId(sotiId[i]);
                //検索処理
                Iterator it = alarmMaskManageSelectDAO.select(conn, alarmMaskManageBO).iterator();
                while (it.hasNext()) {
                    AlarmMaskManageBO row = (AlarmMaskManageBO)it.next();
                    //値を格納
                    dbSguJisiSYmdList.add(row.getSguJisiSYMD());
                    dbSguJisiEYmdList.add(row.getSguJisiEYMD());
                }

                //重複項目のマージ処理
                int selectCount = 0;
                int insertCount = 0;
                Iterator dbSguJisiSYmdRow = dbSguJisiSYmdList.iterator();
                Iterator dbSguJisiEYmdRow = dbSguJisiEYmdList.iterator();
                //データ分繰り返し
                while (dbSguJisiSYmdRow.hasNext()) {

                    String dbSguJisiSYmd = dbSguJisiSYmdRow.next().toString();
                    String dbSguJisiEYmd = dbSguJisiEYmdRow.next().toString();

                    //初期値の場合
                    if (selectCount == 0) {
                        //値を格納
                        sguJisiSYmdList.add(insertCount, dbSguJisiSYmd);
                        sguJisiEYmdList.add(insertCount, dbSguJisiEYmd);
                    //２回目以降
                    } else {
                        //次のデータの開始日時が保存値の終了日時以下の場合
                        if (Long.valueOf(sguJisiEYmdList.get(insertCount).toString().trim()).longValue()
                                >= Long.valueOf(dbSguJisiSYmd.trim()).longValue()) {
                            //保存値の終了日時より次のデータの終了日時が大きい場合
                            if (Long.valueOf(sguJisiEYmdList.get(insertCount).toString()).longValue()
                                    < Long.valueOf(dbSguJisiEYmd).longValue()) {
                                    //保存値の終了日時を変更
                                    sguJisiEYmdList.set(insertCount, dbSguJisiEYmd);
                            }
                        //それ以外の場合は次のマスク期間
                        } else {
                            insertCount++;
                            //値を格納
                            sguJisiSYmdList.add(insertCount, dbSguJisiSYmd);
                            sguJisiEYmdList.add(insertCount, dbSguJisiEYmd);
                        }
                    }
                    selectCount++;
                }

                //警報マスク管理テーブルへ登録
                //DBの作成
                AlarmMaskManageInsertDAO alarmMaskManageInsertDAO
                    = new AlarmMaskManageInsertDAO(alarmMaskSetupReqBO.getUserId());

                // 即時復旧レコードの判定
                // （開始日時の情報が１件も無い場合または、
                //   現在の日時が最初の警報マスクの開始日時に達していない場合。）
                SimpleDateFormat format = new SimpleDateFormat("yyyyMMddHHmmss");
                format.setLenient(false);
                if (sguJisiSYmdList.isEmpty() || tspProcBaseDt.before(
                        format.parse(((String)sguJisiSYmdList.get(0)), new ParsePosition(0)))) {

                    //警報マスク管理ＩＤを採番
                    alarmMaskManageBO.setManageKeihoMaskIdUpd(OracleSequenceGenerator.nextStringValue(
                                             conn, SEQ_NAME_MNG, PRECISION_MNG));
                    //監視装置IDを取得
                    alarmMaskManageBO.setManageSotiIdUpd(sotiId[i]);
                    //状態区分CD
                    alarmMaskManageBO.setJyotaiKbnCd(String.valueOf(JyotaiKbnCdConstants.CANCEL));
                    //設定解除日時
                    alarmMaskManageBO.setSetKaiDt(format.format(tspProcBaseDt));

                    // 登録処理
                    alarmMaskManageInsertDAO.insert(conn, alarmMaskManageBO);
                }

                //データ分繰り返し
                Iterator sguJisiSYmdRow = sguJisiSYmdList.iterator();
                Iterator sguJisiEYmdRow = sguJisiEYmdList.iterator();

                //繰り返し回数（開始日時）
                while (sguJisiSYmdRow.hasNext()) {

                    //警報マスク管理ＩＤを採番
                    alarmMaskManageBO.setManageKeihoMaskIdUpd(OracleSequenceGenerator.nextStringValue(
                                             conn, SEQ_NAME_MNG, PRECISION_MNG));
                    //監視装置IDを取得
                    alarmMaskManageBO.setManageSotiIdUpd(sotiId[i]);
                    //状態区分CD
                    alarmMaskManageBO.setJyotaiKbnCd(String.valueOf(JyotaiKbnCdConstants.SETUP));
                    //設定解除日時
                    alarmMaskManageBO.setSetKaiDt(sguJisiSYmdRow.next().toString());

                    // 登録処理
                    alarmMaskManageInsertDAO.insert(conn, alarmMaskManageBO);
                }

                //繰り返し回数（終了日時）
                while (sguJisiEYmdRow.hasNext()) {

                    //警報マスク管理ＩＤを採番
                    alarmMaskManageBO.setManageKeihoMaskIdUpd(OracleSequenceGenerator.nextStringValue(
                                             conn, SEQ_NAME_MNG, PRECISION_MNG));
                    //監視装置IDを取得
                    alarmMaskManageBO.setManageSotiIdUpd(sotiId[i]);
                    //状態区分CD
                    alarmMaskManageBO.setJyotaiKbnCd(String.valueOf(JyotaiKbnCdConstants.CANCEL));
                    //設定解除日時
                    alarmMaskManageBO.setSetKaiDt(sguJisiEYmdRow.next().toString());

                    // 登録処理
                    alarmMaskManageInsertDAO.insert(conn, alarmMaskManageBO);
                }

                //Listの初期化
                dbSguJisiSYmdList.clear();
                dbSguJisiEYmdList.clear();
                sguJisiSYmdList.clear();
                sguJisiEYmdList.clear();
            }

            //IPアドレス取得
            String ipAdress = CondSotiId.getIpAddress(alarmMaskSetupReqBO.getUserId(), conn, sotiId[0]);

            //IPアドレス取得が取得できない場合
            if (ipAdress == null) {
                //警報マスク設定応答電文の設定
                setAlarmMaskSetupReplyBO(context, AlarmMaskResultConstants.DBERR);
                throw new EscapeBusinessComponentException();
            }

            SelectClause selClause = new SelectClause();
            WhereClause whereClause = new WhereClause();
            HintClause hintClause = new HintClause();

            selClause.clear();
            whereClause.clear();
            hintClause.clear();

            selClause.column("A_BILL_ID");

            whereClause.stringColumn("A_SOTI_ID").equal(sotiId[0]);
            whereClause.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);

            String hintClauseStr = DBUtil.createSelHintComment("MonitoringSVSendBC");
            hintClause.setComment(hintClauseStr);

            Collection records = null;

            try {
                records = SimpleSQLExecuter.select(
                    conn, "E_SOTI", selClause, whereClause, hintClause);
            } catch (SQLException sqlEx) {
                throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
            }

            int size = records.size();
            String billId;

            if (size == 1) {
                Iterator it = records.iterator();
                Map record = (Map)it.next();
                billId = (String)record.get("A_BILL_ID");
            } else {
                //警報マスク設定応答電文の設定
                setAlarmMaskSetupReplyBO(context, AlarmMaskResultConstants.DBERR);
                throw new EscapeBusinessComponentException();
            }

            // BOの作成
            MonitoringSVSendBO monitoringSVSendBO = new MonitoringSVSendBO();
            monitoringSVSendBO.setConnectIpAddress(ipAdress);
            monitoringSVSendBO.setBillId(billId);
            monitoringSVSendBO.setProcBaseDt(alarmMaskManageBO.getProcBaseDt());

            context.put(MonitoringSVSendBO.MESSAGE_KEY, monitoringSVSendBO);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug("[AMCBC_End]   " + this.getClass().getName());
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
    private static void setAlarmMaskSetupReplyBO(BusinessComponentContext context, String errNo) {

        //警報マスク設定応答電文の設定
        AlarmMaskSetupReplyBO res
            = (AlarmMaskSetupReplyBO)context.get(ISoapMessage.RESPONSE_MESSAGE_KEY);
        // 処理結果
        res.setProcResult(errNo);
    }
}

/*
 * $Log: AlarmMaskManageBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
