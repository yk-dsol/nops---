package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.alarmanalyzeentry;

import java.sql.SQLException;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.MessageKindConstants;
// CWK2-0144PT2 追加行
import jp.co.ntt_f.ops.common.constants.ShindanStateFlgConstants;
import jp.co.ntt_f.ops.message.cs.common.AlarmBO;
import jp.co.ntt_f.ops.message.eis.node.CheckInfoExtrEndNoticeBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.publishcomm.MsgSendReqPublishingBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmpublishing.changemonitoralarm.ChangeMonitorAlarmBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.SendMessageKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.AlarmStatChgBO;
import jp.co.ntt_f.ops.monitoring.common.message.group.AlarmStatChgGroup;
import jp.co.ntt_f.ops.monitoring.common.message.group.AlarmStatChgList;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

//v2_2-22追加開始
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.text.ParsePosition;
import java.sql.Timestamp;
import jp.co.ntt_f.ops.message.eis.node.items.SotiId;
//v2_2-22追加終了

/**
 * <p>[概 要] 診断情報応答通知処理クラスです。</p>
 * <p>[詳 細] 通信サーバより診断情報採取終了通知電文を受信し、
 *            診断情報の取得が完了した警報ＩＤを配信サーバに通知します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2006/08/16 CWK2-0144PT2 対応。</p>
 * <p>[履 歴] 2006/12/25 v2_2-22 変更</p>
 * <p>Copyright(c) 2005,2006,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伴 宏瑛
 * @author 2006/08/16 広瀬 直之 CWK2-0144PT2 対応
 * @author 2006/12/25 田中 壮一 v2_2-22 変更
 */
public final class CheckInfoReplyNoticeBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckInfoReplyNoticeBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "診断情報応答通知処理";

    //v2_2-22追加開始
    /**
     * 60秒を示します。
     */
    private static final long SECOND = 60L;

    /**
     * ミリ秒を示します。
     */
    private static final long MILISECOND = 1000L;
    //v2_2-22追加終了

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(CheckInfoReplyNoticeBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public CheckInfoReplyNoticeBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // コネクションの取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 診断情報採取終了通知電文の取得
        CheckInfoExtrEndNoticeBO receivedMessage
            = (CheckInfoExtrEndNoticeBO)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        //v2_2-22追加開始
        if (MHH.isDebug()) {
            MHH.debug("■■■---------- v2_2-22 START ------------■■■");
        }

        // 電文の装置ID(親装置ID)を元に、子装置IDすべてを求める。
        // 子装置ＩＤ取得用ＤＡＯオブジェクト
        CheckInfoChildEquipGetDAO checkInfoChildEquipGetDAO = new CheckInfoChildEquipGetDAO();

        // 検索条件格納用ＢＯ生成
        CheckInfoEquipSrchBO sotiIdBO = new CheckInfoEquipSrchBO();

        //装置IDを検索条件ＢＯにセットする
        sotiIdBO.setSotiId(receivedMessage.getSotiId().getValue());

        // 親装置ＩＤの一致するデータを検索する(=子装置IDを一括取得)
        List dbIdLst = null;
        try {
            dbIdLst = (List)checkInfoChildEquipGetDAO.select(conn, sotiIdBO);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug("検索結果CheckInfoChildEquipGetDAO=" + dbIdLst.toString());
        }

        // システム日時取得
        SimpleDateFormat format = new SimpleDateFormat("yyyyMMddHHmmss");
        format.setLenient(false);
        Date date = format.parse(format.format(new Date()), new ParsePosition(0));
        Timestamp ts = new Timestamp(date.getTime());

        if (MHH.isDebug()) {
            MHH.debug("システム日時取得=" + ts.toString());
        }

        // 診断情報括り付け対象時間ワーク
        long alarmTime = 0L;
        // 括り付け補助時間ワーク
        long hojoTime = 0L;

        // 汎用コードEnから「診断情報括り付け対象時間」「括り付け補助時間」
        // を取得する。
        try {
            // 「診断情報括り付け対象時間」
            alarmTime = MultipurpCodeManager.getTimerProperty(conn, MultipurpCodeManager.CHECK_BOUND_TIME,
                    "0", MultipurpCodeManager.CODE_PROP1, 10);
            // 「括り付け補助時間」
            hojoTime = MultipurpCodeManager.getTimerProperty(conn, MultipurpCodeManager.CHECK_BOUND_TIME,
                    "2", MultipurpCodeManager.CODE_PROP1, 3);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // 警報発生予測日時の計算
        Timestamp khatuDt = new Timestamp(ts.getTime() - (alarmTime * SECOND * MILISECOND)
                                                       - (hojoTime * SECOND * MILISECOND));

        if (MHH.isDebug()) {
            MHH.debug("括り付け対象時間(m)=" + alarmTime);
            MHH.debug("括り付け補助時間(m)=" + hojoTime);
            MHH.debug("警報発生予測日時の計算=" + khatuDt.toString());
        }

        // ここで検索条件用ＢＯオブジェクトを生成する
        CheckInfoUdgenAlarmSelectBO selectBo = new CheckInfoUdgenAlarmSelectBO();

        // 検索条件ＢＯへ設定する
        selectBo.setKhatuDt(khatuDt);                //警報発生予測日時
        selectBo.setShindanG(receivedMessage.getShindanG()); //診断Ｇ識別


        // 電文の親装置IDをdbIdLstへセットする
        dbIdLst.add(receivedMessage.getSotiId().getValue());

        if (MHH.isDebug()) {
            MHH.debug("検索装置ID=[" + dbIdLst.toString() + "]");
            MHH.debug("検索param[" + selectBo.toString() + "]");
        }

        // dbIdLst数分繰り返す（ループを追加）
        for (int i = 0; i < dbIdLst.size(); i++) {

            // ここでリストから要素を取り出し、
            // 検索条件受渡しクラス[receivedMessage]の
            // 装置IDを取得した親子装置IDより再設定する
            Object row = dbIdLst.get(i);
            String sotiId = (String) row;
            selectBo.setSotiId(new SotiId(sotiId));

            //v2_2-22追加終了


            // 警報履歴Ｅより警報ＩＤを取得
            CheckInfoUdgenAlarmGetDAO checkInfoUdgenAlarmGetDAO = new CheckInfoUdgenAlarmGetDAO(null);
            List lst;
            try {
                //v2_2-22変更開始
                // 検索条件ＢＯを変更
                //lst = (List)checkInfoUdgenAlarmGetDAO.select(conn, receivedMessage);
                lst = (List)checkInfoUdgenAlarmGetDAO.select(conn, selectBo);
                //v2_2-22変更終了
            } catch (SQLException e) {
                throw new BusinessComponentException(e.getMessage(), e);
            }
    
            // 警報ＩＤが１件以上、取得できた場合
            if (!lst.isEmpty()) {
    
                // 警報状態変化電文を作成
                AlarmStatChgBO alarmStatChgBO = new AlarmStatChgBO();
                AlarmStatChgList alarmStatChgList = alarmStatChgBO.getAlarmStatChgList();
    
                // 東西ＯＰＣ識別ＣＤを設定
                alarmStatChgBO.setOpcSbtCd(receivedMessage.getOpcSbtCd().getValue());
    
                // 状態変化電文種別を設定
                alarmStatChgBO.setMessageKind(MessageKindConstants.STATUS_CHG);
    
                // 取得した警報ＩＤ分だけ繰り返す
                Iterator iter = lst.iterator();
                while (iter.hasNext()) {
    
                    CheckInfoUdgenAlarmGetBO checkInfoUdgenAlarmGetBO = (CheckInfoUdgenAlarmGetBO)iter.next();

                    //v2_2-22追加開始
                    if (MHH.isDebug()) {
                        MHH.debug("SELECT結果CheckInfoUdgenAlarmGetBO：" + checkInfoUdgenAlarmGetBO.toString());
                    }
                    //v2_2-22追加終了

                    // 警報状態変化グループを作成
                    AlarmStatChgGroup alarmStatChgGroup = new AlarmStatChgGroup();
    
                    alarmStatChgGroup.setSitenCd(checkInfoUdgenAlarmGetBO.getSitenCd());
                    alarmStatChgGroup.setEigyoCd(checkInfoUdgenAlarmGetBO.getEigyoCd());
                    alarmStatChgGroup.setScCd(checkInfoUdgenAlarmGetBO.getScCd());
                    //v2_2-22変更開始
                    //alarmStatChgGroup.setBillId(receivedMessage.getBillId().getValue());
                    alarmStatChgGroup.setBillId(checkInfoUdgenAlarmGetBO.getBillId());
                    //v2_2-22変更終了
                    alarmStatChgGroup.setGenId(checkInfoUdgenAlarmGetBO.getKeihoId());
                    alarmStatChgGroup.setHeHuFlg(HeHuFlgConstants.GENERATING);
                    //v2_2-22変更開始
                    //alarmStatChgGroup.setSotiId(receivedMessage.getSotiId().getValue());
                    alarmStatChgGroup.setSotiId(checkInfoUdgenAlarmGetBO.getSotiId());
                    //v2_2-22変更終了
                    alarmStatChgGroup.setSSisnkaiCd(checkInfoUdgenAlarmGetBO.getSSisnkaiCd());
                    alarmStatChgGroup.setSinsetuFlg(checkInfoUdgenAlarmGetBO.getSinsetuFlg());
                    alarmStatChgGroup.setShindanG(receivedMessage.getShindanG().getValue());
                    alarmStatChgGroup.setKeihoSibtCd(checkInfoUdgenAlarmGetBO.getKeihoSibtCd());
                    alarmStatChgGroup.setKeihoSistCd(checkInfoUdgenAlarmGetBO.getKeihoSistCd());
                    alarmStatChgGroup.setKeihousbtCd(checkInfoUdgenAlarmGetBO.getKeihousbtCd());
                    alarmStatChgGroup.setKeihouCd(checkInfoUdgenAlarmGetBO.getKeihouCd());
                    alarmStatChgGroup.setTikitansisbtCd(checkInfoUdgenAlarmGetBO.getTikitansisbtCd());
                    // CWK2-0144PT2 追加開始
                    //v2_2-22変更開始
                    //alarmStatChgGroup.setShindanStateFlg(ShindanStateFlgConstants.FINISHED);
                    if(checkInfoUdgenAlarmGetBO.getShindanG() == null) {
                        //診断グループ識別がnullの場合、３：他装置診断有をセットする
                        alarmStatChgGroup.setShindanStateFlg(ShindanStateFlgConstants.OTHER);
                    } else {
                        //診断グループ識別が電文と同じ場合、２：採取済みをセットする
                        alarmStatChgGroup.setShindanStateFlg(ShindanStateFlgConstants.FINISHED);
                    }
                    //v2_22-22変更終了
                    // CWK2-0144PT2 追加終了
    
                    // 警報状態変化電文リストに警報状態変化グループを追加
                    alarmStatChgList.add(alarmStatChgGroup);
                }
    
                if (MHH.isDebug()) {
                    MHH.debug("電文変換直前: " + alarmStatChgBO.toString());
                }
    
                // 状態変化ではパラメータの設定が必要
                context.put(MonitoringMsgKeyConstants.STAT_CHG_MSG_KEY, alarmStatChgBO);
    
                // 電文変換機能を呼び出す
                IBusinessComponent bc = new ChangeMonitorAlarmBC(context);
                bc.action();
    
                // 誤作動を防ぐため、パラメータを必ず削除(nullクリア)すること
                context.put(MonitoringMsgKeyConstants.STAT_CHG_MSG_KEY, null);
    
                // 結果をListで受け取る
                List lstChgAlarm = (List)context.get(ChangeMonitorAlarmBC.CHANGE_ALARM_LIST_KEY);
    
                Iterator iterChgAlarm = lstChgAlarm.iterator();
                while (iterChgAlarm.hasNext()) {
                    AlarmBO bo = (AlarmBO)iterChgAlarm.next();
    
                    bo.setSenderFunctionId(FunctionConstants.ALARM_ANALYZE_ENTRY_ID);   // 機能ＩＤを設定
                    bo.setSenderFunctionName(FunctionConstants.ALARM_ANALYZE_ENTRY_NM); // 機能名称を設定
    
                    // サーバ間通信機能（監視・対配信）に電文送信を依頼
                    context.put(SendMessageKeyConstants.PUBLISHING_SEND_MSG_KEY, bo);
                    bc = new MsgSendReqPublishingBC(context);
                    bc.action();
                }
    
            }

        //v2_2-22追加開始
        }
        //v2_2-22追加終了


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
 * $Log: CheckInfoReplyNoticeBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
