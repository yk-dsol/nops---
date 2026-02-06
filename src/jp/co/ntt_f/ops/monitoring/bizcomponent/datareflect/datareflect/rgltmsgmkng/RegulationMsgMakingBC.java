package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.rgltmsgmkng;

import java.sql.SQLException;
import java.sql.Timestamp;
// CWK2-0048MA 削除開始
//import java.util.HashMap;
// CWK2-0048MA 削除終了
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
// CWK2-0048MA 削除開始
//import jp.co.ntt_f.ops.base.util.db.DBUtil;
//import jp.co.ntt_f.ops.base.util.db.HintClause;
//import jp.co.ntt_f.ops.base.util.db.SelectClause;
//import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
//import jp.co.ntt_f.ops.base.util.db.WhereClause;
// CWK2-0048MA 削除終了
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.constants.DataSasbtCdConstants;
// CWK2-0085 MA 追加行
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
// CWK2-0085 MA 追加行
import jp.co.ntt_f.ops.common.constants.ReSbtCdConstants;
// CWK2-0048MA 削除開始
//import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
// CWK2-0048MA 削除終了
import jp.co.ntt_f.ops.common.constants.TushinCdConstants;
import jp.co.ntt_f.ops.message.cs.common.AlarmBO;
import jp.co.ntt_f.ops.message.eis.common.items.ClockInfo;
import jp.co.ntt_f.ops.message.eis.node.MsgAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.group.AlarmInfoList;
import jp.co.ntt_f.ops.message.eis.node.group.RECommAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.items.HeHuFlg;
import jp.co.ntt_f.ops.message.eis.node.items.KeihodtSbt;
import jp.co.ntt_f.ops.message.eis.node.items.MbFlg;
import jp.co.ntt_f.ops.message.eis.node.items.MsgKind;
import jp.co.ntt_f.ops.message.eis.node.items.SinsetuFlg;
import jp.co.ntt_f.ops.message.eis.node.items.TikitansiSbtCd;
import jp.co.ntt_f.ops.monitoring.bizcomponent.base.AbstractMonitoringBusinessComponent;
// CWK2-0048MA 削除開始
//import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.commonalarmnewest.CenterDivIdGetBO;
// CWK2-0048MA 削除終了
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.alarmanalyzeentry.AlarmAnalyzeEntryBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.alarmanalyzenotice.AlarmAnalyzeNoticeBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.publishcomm.MsgSendReqPublishingBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmpublishing.changemonitoralarm.ChangeMonitorAlarmBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.synchroctrl.synchroctrl.DataReflectSynchroCtrlBC;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.SendMessageKeyConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
//CW22-7014SI 追加開始
import jp.co.ntt_f.ops.message.eis.node.items.TaioubunruiCd;
import jp.co.ntt_f.ops.message.eis.node.items.TaioubunruiNm;
//CW22-7014SI 追加終了

/**
 * <p>[概 要] 業務規制電文生成処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, Weblogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/07/27 CWK2-0048 MA 対応。
 *            2006/10/06 CWK2-0085 MA 対応。
 *          　2006/12/20 v2_2-13追加
 *            2007/02/13 CW22-7014SI バグ修正</p>
 * <p>Copyright(c) 2005,2006,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 野崎 啓史
 * @author 2006/07/27 野崎 啓史 CWK2-0048 MA 故障対応
 * @author 2006/10/06 鈴木 加奈 CWK2-0085 MA 故障対応
 * @author 2006/12/20 増子 涼介 v2_2-13追加
 * @author 2007/02/13 増子 涼介 CW22-7014SI バグ修正
 */

public class RegulationMsgMakingBC extends AbstractMonitoringBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegulationMsgMakingBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(RegulationMsgMakingBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "業務規制電文生成処理";

    /**
     * 不正電文受信のメッセージIDです。
     */
    private static final String ERR_ABNORMAL_MSG_RECEIPT = "LZ00105";

    /**
     * DB検索結果なしのメッセージIDです。
     */
    private static final String NO_DB = "LZ00108";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public RegulationMsgMakingBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException コンポーネント実行時例外
     * @throws EscapeBusinessComponentException コンポーネント実行時例外
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {
        // 1. 業務規制電文生成要求データを取得する。（コンテキストから取得するデータ作成要求BOより）
        DataSakuseiBO reqBo = (DataSakuseiBO)context.get(DataSakuseiBO.DATASAKUSEI_MESSAGE_KEY);
        if (reqBo == null) {
            if (MHH.isDebug()) {
                MHH.debug("× 1.1 処理終了");
            }
            // 不正な電文種別の場合は電文の妥当性エラー
            writeErrorLogMsg(FUNCTION_NAME, null);
            reqBo.setErrorNaiyo(MessageHandlerUtil.getMessage(ERR_ABNORMAL_MSG_RECEIPT));
            context.put(DataSakuseiBO.DATASAKUSEI_MESSAGE_KEY, reqBo);
            throw new EscapeBusinessComponentException();
        }

        int dataSasbtCd = reqBo.getDataSasbtCd();
        // 1.2 業務規制電文生成要求データが存在しない場合は当該処理を終了する。
        if (dataSasbtCd != DataSasbtCdConstants.RE_EN) {
            if (MHH.isDebug()) {
                MHH.debug("■1.2 処理終了（データ作成識別CD≠RE）");
            }
            return;
        }

        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        String dataSatblId = reqBo.getDataSatblId();
        // 上位センタ接続装置の情報を取得する。
        // CWK2-0048MA 修正開始
        // CenterDivIdGetBO centerDivBo = (CenterDivIdGetBO)context.get(CenterDivIdGetBO.PARAM_KEY);
        // String centerDivId = selectCenterDivId(conn, dataSatblId);
        // centerDivBo.setCenterDivId(centerDivId);
        // context.put(CenterDivIdGetBO.PARAM_KEY, centerDivBo);
        WkXferInfoBO wkXferInfoBo = (WkXferInfoBO)context.get(WkXferInfoBO.PARAM_KEY);
        WkXferInfoGetDAO wkInfoGetDao = new WkXferInfoGetDAO(reqBo.getUserId());
        try {
            wkXferInfoBo.setWkXferInfoList((List)wkInfoGetDao.select(conn, reqBo));
            MHH.debug("＊wkXferInfoBo : " + wkXferInfoBo);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        // CWK2-0048MA 修正終了

        // 2. データ反映イベントテーブルを検索し、業務規制電文生成要否を判定します。
        RegulationMsgMakingNecessityGetDAO regulationMsgMakingNecessityGetDAO
            = new RegulationMsgMakingNecessityGetDAO();
        List resultList;
        try {
            resultList = (List)regulationMsgMakingNecessityGetDAO.select(conn, reqBo);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        Integer resultCount = (Integer)resultList.get(0);
        // １件以上なら業務規制電文生成不要です。
        if (resultCount.intValue() > 0) {
            if (MHH.isDebug()) {
                MHH.debug("■１件以上なら業務規制電文生成不要です。");
            }
            return;
        }

        // CWK2-0085 MA 追加開始
        // 処理対象の情報転送装置のＲＥ種別を判定し、ＥＬＣＥの場合は当処理を終了します。
        EXferSbtCdSelectDAO xferSbtSelectDao = new EXferSbtCdSelectDAO(reqBo.getUserId());
        List reSbtCdList;
        try {
            reSbtCdList = (List)xferSbtSelectDao.select(conn, reqBo);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        int reSbtCd = NullValueConstants.INT_NULL;
        if (!reSbtCdList.isEmpty()) {
            reSbtCd = ((EXferSbtCdBO)reSbtCdList.get(0)).getResbtCd().intValue();
        }

        if (reSbtCd == ReSbtCdConstants.ELCE) {
            if (MHH.isDebug()) {
                MHH.debug("■処理対象ＲＥのＲＥ種別がＥＬＣＥの為、当処理を終了します。");
            }
            return;
        }
        // CWK2-0085 MA 追加終了

        List resultAlarmList = null;
        List resultTroubleList = null;
        String userId = reqBo.getUserId();

        // 3. 警報情報、通信異常情報を取得する。
        AlarmInfoSelectDAO alarmInfoSelectDao = new AlarmInfoSelectDAO(userId);
        CommTroubleInfoSelectDAO commTroubleInfoSelectDao = new CommTroubleInfoSelectDAO(userId);
        try {
            resultAlarmList = (List)alarmInfoSelectDao.select(conn, reqBo);
        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }
        if (resultAlarmList.size() == 0) {
            // SQLで取得件数が0件だった場合の処理。
            String tableName = "E_XFER, E_TAIO_BUNRUI, E_STFOOR, E_KIKIBILL"
                             + ", E_SITEN, E_EIGYO, E_SC, E_SISNKAI, E_SISNKAI";
            String key = "A_XFER_ID = " + reqBo.getDataSaId();
            writeDBErrorLog(FUNCTION_NAME, reqBo.getUserId(), tableName, key);
            reqBo.setErrorNaiyo(MessageHandlerUtil.getMessage(NO_DB, new String[] {tableName, key}));
            throw new EscapeBusinessComponentException();
        }
        try {
            resultTroubleList = (List)commTroubleInfoSelectDao.select(conn, reqBo);
        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }
        if (resultTroubleList.size() == 0) {
            // SQLで取得件数が0件だった場合の処理。
            String tableName = "E_KEIHOUSBT, E_TUSHIN";
            String key = "E_TUSHIN.A_TUSHIN_CD = " + TushinCdConstants.RGLT
                       + ", E_KEIHOUSBT.A_KEIHOUSBT_CD = E_TUSHIN.A_KEIHOUSBT_CD";
            writeDBErrorLog(FUNCTION_NAME, reqBo.getUserId(), tableName, key);
            reqBo.setErrorNaiyo(MessageHandlerUtil.getMessage(NO_DB, new String[] {tableName, key}));
            throw new EscapeBusinessComponentException();
        }

        // 4. 警報情報電文の編集を行う。
        if (MHH.isDebug()) {
            MHH.debug("◆4. 警報情報電文編集");
        }
        MsgAlarmInfoBO msgAlarmInfoBo = new MsgAlarmInfoBO();
        AlarmInfoList alarmInfoList = new AlarmInfoList();
        // 警報情報取得結果のBOを取得
        RECommAlarmInfoBO reCommAlarmInfoBo = (RECommAlarmInfoBO)resultAlarmList.get(0);
        // 定数設定
        reCommAlarmInfoBo.setMsgKind(MsgKind.REGULATION_KIND);              // 電文種別
        reCommAlarmInfoBo.setHeHuFlg(HeHuFlg.GEN);                          // 発生・復旧フラグ
        reCommAlarmInfoBo.setKeihodtSbt(KeihodtSbt.CHG);                    // 警報日時識別：変化情報
        reCommAlarmInfoBo.setTikitansiSbtCd(TikitansiSbtCd.GENERAL);        // 地気端子種別ＣＤ：一般
        reCommAlarmInfoBo.setMbFlg(MbFlg.MKEI);                             // Ｍ系・簡易ＲＥ識別フラグ：M系
        reCommAlarmInfoBo.setSinsetuFlg(SinsetuFlg.NOT_EXIST);              // 新設中試験モードフラグ：なし
        // 通信異常情報取得結果から必要項目を抜き出して追加
        RECommAlarmInfoBO rsTrblBo = (RECommAlarmInfoBO)resultTroubleList.get(0);
        reCommAlarmInfoBo.setKeihouCd(rsTrblBo.getKeihouCd());              // 通信異常CD
        reCommAlarmInfoBo.setKeihouNm(rsTrblBo.getKeihouNm());              // 通信異常名称
        reCommAlarmInfoBo.setKeihouSbtCd(rsTrblBo.getKeihouSbtCd());        // 警報種別CD
        reCommAlarmInfoBo.setKeihoSibtCd(rsTrblBo.getKeihoSibtCd());        // 警報識別CD
        reCommAlarmInfoBo.setKeihoSistCd(rsTrblBo.getKeihoSistCd());        // 警報識別詳細CD
        reCommAlarmInfoBo.setTidenMskFlg(rsTrblBo.getTidenMskFlg());        // 停電マスクフラグ
        reCommAlarmInfoBo.setKeihoMskFlg(rsTrblBo.getKeihoMskFlg());        // 警報マスクフラグ
        reCommAlarmInfoBo.setKeihouSbtNm(rsTrblBo.getKeihouSbtNm());        // 警報種別名称
        //v2_2-13追加開始
        //電文種別が業務規制の場合に、対応分類ＣＤと対応分類名称に
        //nullをいれる
        //CW22-7014SI 変更開始
        //reCommAlarmInfoBo.setTaioubunruiCd(null);                          // 対応分類コード
        //reCommAlarmInfoBo.setTaioubunruiNm(null);                          // 対応分類名称
        reCommAlarmInfoBo.setTaioubunruiCd(new TaioubunruiCd());            // 対応分類コード
        reCommAlarmInfoBo.setTaioubunruiNm(new TaioubunruiNm());            // 対応分類名称
        //CW22-7014SI 変更終了
        //v2_2-13追加終了
        alarmInfoList.add(reCommAlarmInfoBo);
        msgAlarmInfoBo.setAlarmInfoList(alarmInfoList);                     // 警報情報リスト
        msgAlarmInfoBo.setOpcSbtCd(new OpcSbtCd(reqBo.getOpcSbtCd()));      // 共通ヘッダ 東西OPC識別CD
        msgAlarmInfoBo.setMsgKind(MsgKind.REGULATION_KIND);                 // 電文種別 業務規制
        Timestamp time = new Timestamp(System.currentTimeMillis());
        msgAlarmInfoBo.setClockInfo(new ClockInfo(time));                   // 共通項目 時計情報
        if (MHH.isDebug()) {
            MHH.debug("◆警報情報電文：" + msgAlarmInfoBo.toString());
        }

        // 3.2 編集した電文をコンテキストにセットする。
        if (MHH.isDebug()) {
            MHH.debug("◆ 警報情報電文を設定");
        }
        context.put(IEisMessage.RECEIVED_MESSAGE_KEY, msgAlarmInfoBo);

        IBusinessComponent bc;

        if (MHH.isDebug()) {
            MHH.debug("◆5. 業務規制状態更新処理");
        }
        // 5. データ作成要求管理En、情報転送装置状態管理Enの
        // 業務規制状態を「規制中」に更新
        bc = new RegulationStateOnUpdateBC(context);
        bc.action();

        if (MHH.isDebug()) {
            MHH.debug("◆6. データ反映処理同期制御処理");
        }
        bc = new DataReflectSynchroCtrlBC(context);
        bc.action();

        // 7. 警報分析登録処理を呼び出す。
        if (MHH.isDebug()) {
            MHH.debug("◆7. 警報分析登録処理（外部機能）");
        }
        bc = new AlarmAnalyzeEntryBC(context);
        bc.action();

        // 8. 警報分析通知処理を呼び出す。
        if (MHH.isDebug()) {
            MHH.debug("◆8. 警報分析通知処理（外部機能）");
        }
        bc = new AlarmAnalyzeNoticeBC(context);
        bc.action();

        // 8. （警報分析通知へ移動の為、処理無し）
        // 9. 電文の送信を行う。
        // 電文の変換結果をListで受け取る
        List monitorAlarmLst = (List)context.get(ChangeMonitorAlarmBC.CHANGE_ALARM_LIST_KEY);

        // 8.1 サーバ間通信機能（監視・対配信）を呼び出す。
        if (MHH.isDebug()) {
            MHH.debug("◆9.1 サーバ間通信機能（監視・対配信）");
        }
        Iterator iter = monitorAlarmLst.iterator();
        while (iter.hasNext()) {
            AlarmBO alarmBO = (AlarmBO)iter.next();
            alarmBO.setSenderFunctionId(FunctionConstants.DATA_REFLECT_ID);     // 機能ＩＤを設定します
            alarmBO.setSenderFunctionName(FunctionConstants.DATA_REFLECT_NM);   // 機能名称を設定します。
            if (MHH.isDebug()) {
                MHH.debug("|" + FUNCTION_NAME + "|配信サーバ送信電文 >>>" + alarmBO.toString());
            }
            context.put(SendMessageKeyConstants.PUBLISHING_SEND_MSG_KEY, alarmBO);
            // サーバ間通信機能（監視・対配信）・電文送信開始処理の実行します。
            bc = new MsgSendReqPublishingBC(context);
            bc.action();
        }
    }

// CWK2-0048MA 削除開始
//    /**
//     * <p>[概 要] 情報転送装置ユニットを検索します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param conn DBConnection
//     * @param dataSatblId データ作成対象ID
//     * @return センタ接続装置ID
//     * @throws BusinessComponentException コンポーネント実行時例外
//     */
//    private String selectCenterDivId(DBConnection conn, String dataSatblId) throws BusinessComponentException {
//
//        // センタ接続装置ID
//        String centerDivId = "";
//
//        try {
//
//            HintClause hint = new HintClause();
//            hint.setComment(DBUtil.createSelHintComment("RegulationMsgMakingBC"));
//
//            SelectClause select = new SelectClause();
//            // センタ接続装置ID
//            select.column("A_CENTER_DIV_ID");
//
//            WhereClause where = new WhereClause();
//            // 情報転送装置ID
//            where.stringColumn("A_XFER_ID").equal(dataSatblId);
//            // 現用フラグ
//            where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);
//
//            List list = (List)SimpleSQLExecuter.select(conn, "E_XFER", select, where, hint);
//
//            Iterator it = list.iterator();
//
//            while (it.hasNext()) {
//                // センタ接続装置ID
//                centerDivId = ((HashMap)it.next()).get("A_CENTER_DIV_ID").toString();
//            }
//
//        } catch (SQLException e) {
//            throw new BusinessComponentException(e.getMessage(), e);
//        }
//
//        return centerDivId;
//    }
// CWK2-0048MA 削除終了

    /**
     * <p>[概 要] 不正電文受信時のエラーログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param functionName 実行機能名
     * @param userId ユーザID
     */
    private static void writeErrorLogMsg(String functionName, String userId) {
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(ERR_ABNORMAL_MSG_RECEIPT);
        logHelper.writeLog();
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
    private static void writeDBErrorLog(String functionName, String userId, String table,
                    String key) {
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setUserId(userId);
        logHelper.setMessageId(NO_DB);
        logHelper.setMessageValues(new Object[]
            {table, key});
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
 * $Log: RegulationMsgMakingBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
