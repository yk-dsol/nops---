package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.alarmanalyzenotice;

import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.MikakuFlgConstants;
import jp.co.ntt_f.ops.message.cs.common.AlarmBO;
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.ntt_f.ops.message.eis.node.group.MURECommAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoSistCd;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouSbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.MsgKind;
import jp.co.ntt_f.ops.message.eis.node.items.TikitansiSbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.TusinSvOperationFlg;
//CWK2-0144PT2 追加行
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.alarmanalyzeentry.CheckInfoPublishingStatChgBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.comalarmanalyze.ComAlarmEntryDeleteBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.equipstat.EquipStatUpdBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.publishcomm.MsgSendReqPublishingBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmpublishing.changemonitoralarm.ChangeMonitorAlarmBC;
//v2_2-18追加開始
import java.sql.SQLException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.message.cs.common.PowerfailBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.bilpowerfailmanage.bilpowerfailmanage.PowerfailManageBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.bilpowerfailmanage.bilpowerfailmanage.PowerfailManageSrchBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.powerfaillatestinfoentry.AlarmInfoAcceptBC;
import jp.co.ntt_f.ops.message.eis.node.items.SinsetuFlg;
//v2_2-18追加終了
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.macroalarmmaking.macroalarmmaking.MacroAlarmMakingBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage.MaskManageBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.supportalarmanalyze.SupportAlarmAnalyzeLoadBC;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.SendMessageKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditAlarmInfoList;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

//v2_2-25,28追加開始
import jp.co.ntt_f.ops.message.eis.node.items.AutoDevFlg;
//CW22-7013SI 削除開始
//import jp.co.ntt_f.ops.message.eis.node.group.MeasAlarmInfoBO;
//import jp.co.ntt_f.ops.message.eis.node.items.SetteiJyotaisbtCd;
//import jp.co.ntt_f.ops.message.eis.node.items.SetteisbtCd;
//CW22-7013SI 削除終了
//v2_2-25,28追加終了

/**
 * <p>[概 要] 警報分析通知処理クラスです。</p>
 * <p>[詳 細] 警報分析登録と時間しきい値管理機能・通信異常管理気の・基板異常管理機能
 *            から編集用警報情報電文を受信し、各機能への処理依頼、発生中警報の更新と
 *            警報履歴への登録・配信サーバへの送信を行います。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <P>[履 歴] 2006/06/16 CWK2-0187 PT2 対応。
 *            2006/08/25 CWK2-0144 PT2 対応。
 *            2006/12/20 v2_2-28 変更
 *            2007/01/30 v2_2-08,18 変更
 *            2007/02/09 CW22-7013SI 修正</p>
 *            2010/01/22 故障管理ID:0001000 対応</p>
 * <p>Copyright(c) 2005,2010 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 大介
 * @author 2006/06/16 津崎 真一 CWK2-0187 PT2 故障対応
 * @author 2006/08/25 広瀬 直之 CWK2-0144 PT2 対応
 * @author 2006/12/20 田中 壮一 v2_2-28 変更
 * @author 2007/01/30 田中 壮一 v2_2-08,18 変更
 * @author 2007/02/09 田中 壮一 CW22-7013SI 修正
 * @author 2010/01/22 方　頴慧  故障管理ID:0001000 対応
 */
public final class AlarmAnalyzeNoticeBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmAnalyzeNoticeBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報分析通知処理";

    /**
     * 送信依頼されている電文のキーです。
     */
    static final String EDIT_MSG_KEY = "AlarmAnalyzeNoticeBC";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(AlarmAnalyzeNoticeBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public AlarmAnalyzeNoticeBC(BusinessComponentContext context) {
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

        IBusinessComponent bc;

        // 編集用警報電文を受取ります。
        EditMsgAlarmInfoBO editMsgAlarmInfoBO
            = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);
        if (MHH.isDebug()) {
            MHH.debug("|" + FUNCTION_NAME + "|受信電文 >>>" + editMsgAlarmInfoBO.toString());
        }
        // 編集用警報情報のリストを取得します。
        EditAlarmInfoList editAlarmInfoLst = editMsgAlarmInfoBO.getEditAlarmInfoList();

        // マクロ警報生成機能へ編集用警報電文を渡して処理を依頼します。
        bc = new MacroAlarmMakingBC(context);
        bc.action();

        //v2_2-08追加開始
        // 以下、警報数分繰り返し、ビル停電管理Ｅｎに排他をかける
        for (int i = 0; i < editAlarmInfoLst.size(); i++) {

            // 編集用警報情報を取得
            AbstractEditAlarmInfoGroup editAlarmInfoGroup
                = editAlarmInfoLst.get(i);

            KeihouSbtCd keihouSbtCd = editAlarmInfoGroup.getAlarmInfoGroup().getKeihouSbtCd(); // 警報種別ＣＤ

            // 警報種別ＣＤ＝停電　の場合
            // ビル停電管理Ｅｎに排他を掛ける
            if (keihouSbtCd.isPowerfail()) {

                // 警報情報・新設中試験モードフラグに０(:無し)を設定
                editAlarmInfoGroup.getAlarmInfoGroup().setSinsetuFlg(SinsetuFlg.NOT_EXIST);

                // ＤＢコネクション取得
                DBConnection conn = (DBConnection)context.get(IBusinessComponent.DB_CONNECTION_KEY);

                // ビル停電管理Ｅｎ該当レコード排他ＤＡＯ生成
                BilTeidenMngLockSelectDAO lockSelectDao = new BilTeidenMngLockSelectDAO();
                // 検索条件用ＢＯ生成
                PowerfailManageSrchBO srchBo = new PowerfailManageSrchBO();
                // 検索条件(ビルＩＤ)セット
                srchBo.setBillId(editAlarmInfoGroup.getAlarmInfoGroup().getBillId().getValue());

                try {
                    if (MHH.isDebug()) {
                        MHH.debug("ビル停電管理Ｅｎ排他処理実行");
                    }
                    // ＤＡＯ実行
                    List lockList = (List) lockSelectDao.select(conn, srchBo);
                } catch (SQLException e) {
                    throw new BusinessComponentException(e.getMessage(), e);
                }
            }
        }
        // 停電直前情報記録機能へ編集用電文を渡して処理を依頼します。
        bc = new AlarmInfoAcceptBC(context);
        bc.action();
        //v2_2-08追加終了

        // 設備状態管理機能へ編集用警報電文を渡して処理を依頼します。
        bc = new EquipStatUpdBC(context);
        bc.action();

        // 共有警報分析機能へ編集用警報電文を渡して処理を依頼します。
        bc = new ComAlarmEntryDeleteBC(context);
        bc.action();

        // マスク管理機能へ編集用警報電文を渡して処理を依頼します。
        bc = new MaskManageBC(context);
        bc.action();

        // 受取った編集用警報数分繰り返す。
        for (int i = 0; i < editAlarmInfoLst.size(); i++) {

            AbstractEditAlarmInfoGroup editAlarmInfoGBO = editAlarmInfoLst.get(i);
            if (MHH.isDebug()) {
                MHH.debug("|" + FUNCTION_NAME + "|警報情報 >>>" + editAlarmInfoGBO.toString());
            }

            if (editAlarmInfoGBO.getHanteiHeHuFlg()  == HeHuFlgConstants.GENERATING
                || editAlarmInfoGBO.getHanteiHeHuFlg()  == HeHuFlgConstants.RESTORATION) {

                context.put(MonitoringMsgKeyConstants.EDIT_ALARM_GROUP_KEY, editAlarmInfoGBO);

                // 対応中フラグ編集処理を実行します。
                bc = new TaiocyuFlgEditBC(context);
                bc.action();

                // 警報内容名称編集処理を実行します。
                bc = new AlarmNameEditBC(context);
                bc.action();

                AbstractAlarmInfoGroup alarmInfoGroup = editAlarmInfoGBO.getAlarmInfoGroup();
                KeihouSbtCd keihouSbtCd = alarmInfoGroup.getKeihouSbtCd();
                TikitansiSbtCd tikitansiSbtCd = alarmInfoGroup.getTikitansiSbtCd();
                KeihoSistCd keihoSistCd = alarmInfoGroup.getKeihoSistCd();

                // 故障管理ID:0001000 修正開始
                //if (keihouSbtCd.isUS()) {
                //    // 警報種別ＣＤがＵＳの場合、電文の配信対象フラグに「1：確認済み」を設定します。
                if (keihouSbtCd.isUS() || keihouSbtCd.isDI() || keihouSbtCd.isDT() || keihouSbtCd.isRETest()) {
                    // 警報種別ＣＤがＵＳ、ＤＩ、ＤＴ、ＲＥ試験中の場合、電文の配信対象フラグに「1：確認済み」を設定します。
                // 故障管理ID:0001000 修正終了
                    editAlarmInfoGBO.setMikakuFlg(MikakuFlgConstants.CONFIRMED);
                } else if (tikitansiSbtCd.isLostJudge()) {
                    // 地気端子種別ＣＤが劣化判定中の場合、電文の配信対象フラグに「1：確認済み」を設定します。
                    editAlarmInfoGBO.setMikakuFlg(MikakuFlgConstants.CONFIRMED);
                } else if (keihoSistCd.isRglt()) {
                    // 警報識別詳細ＣＤが業務規制の場合、電文の配信対象フラグに「1：確認済み」を設定します。
                    editAlarmInfoGBO.setMikakuFlg(MikakuFlgConstants.CONFIRMED);
                }

// CWK2-0187 PT2 追加開始
                // 警報情報電文より電文種別を取得します。
                MsgKind msgKind = alarmInfoGroup.getMsgKind();
                if (msgKind.isMureComm()) {

                    // MURE通信異常電文の場合です。

                    // 警報情報電文よりSV操作フラグを取得します。
                    TusinSvOperationFlg tusinSvOpeFlg = ((MURECommAlarmInfoBO)alarmInfoGroup).getTusinSvOperationFlg();

                    if (tusinSvOpeFlg.isON()) {
                        // 通信ＳＶ操作フラグがサーバ操作中の場合、電文の配信対象フラグに「1：確認済み」を設定します。
                        editAlarmInfoGBO.setMikakuFlg(MikakuFlgConstants.CONFIRMED);
                    }
                }
// CWK2-0187 PT2 追加終了

                // 激甚切替後５分間以内であれば全ての警報をシステム確認とする。

                // 発生中警報登録更新処理を実行します。
                bc = new UdgenAlarmEntryUpdBC(context);
                bc.action();

                // 警報履歴登録更新処理を実行します。
                bc = new AlarmHistoryEntryBC(context);
                bc.action();
            }
        }

        //v2_2-18追加開始
        // 停電管理機能へ編集用警報電文を渡して処理を依頼します。
        bc = new PowerfailManageBC(context);
        bc.action();
        //v2_2-18追加終了


        // 対応状況管理機能へ編集用警報電文を渡して処理を依頼します。
        bc = new SupportAlarmAnalyzeLoadBC(context);
        bc.action();

        // 判定後発生・復旧フラグ編集処理(警報落し)を実行します。
        bc = new HanteiHeHuFlgEditBC(context);
        bc.action();


        //v2_2-25,28追加開始
        if (MHH.isDebug()) {
            MHH.debug("※※※ [v2_2-25,v2_2-28]送信電文フラグ編集処理開始 ※※※");
        }

        // 受取った編集用警報数分繰り返す。
        for (int i = 0; i < editAlarmInfoLst.size(); i++) {

            AbstractEditAlarmInfoGroup editAlarmInfoGBO = editAlarmInfoLst.get(i);

            // 自動配信対象フラグ
            AutoDevFlg autoDevFlg = editAlarmInfoGBO.getAlarmInfoGroup().getAutoDevFlg();

            // 対応中フラグ
            int taiocyuFlg = editAlarmInfoGBO.getTaiocyuFlg();

            if (MHH.isDebug()) {
                MHH.debug("AutoDevFlg:" + autoDevFlg.getValue());
                MHH.debug("TaiocyuFlg:" + taiocyuFlg);
            }

            // 対応中フラグ変換は、すべての警報に対して処理する
            // 自動配信対象フラグ判定
            //CW22-7028SI 修正開始
            //if (autoDevFlg == AutoDevFlg.TARGET) {
            if (autoDevFlg.isTarget()) {
            //CW22-7028SI 修正終了
                // 自動配信対象フラグ＝１：対象の場合
                if (taiocyuFlg == 0) {

                    // 対応中フラグを0⇒100に変換する
                    editAlarmInfoGBO.setTaiocyuFlg(100);

                } else {

                    // 対応中フラグを1⇒101に変換する
                    editAlarmInfoGBO.setTaiocyuFlg(101);

                }
            }

            //CW22-7013SI 削除開始
            ////v2_2-28
            ////計測しきい値逸脱変化/初期電文のとき
            //if (editAlarmInfoGBO.getAlarmInfoGroup().getMsgKind().isMeasChg()
            //  || editAlarmInfoGBO.getAlarmInfoGroup().getMsgKind().isMeasInit()) {
            //
            //   if (MHH.isDebug()) {
            //      MHH.debug("【計測しきい値逸脱初期/変化電文の場合】");
            //   }
            //
            //   // 警報情報（計測）にフォーマット変換する
            //   MeasAlarmInfoBO measAlarmInfoBO =
            //                (MeasAlarmInfoBO)editAlarmInfoGBO.getAlarmInfoGroup();
            //
            //   // 設定値状態識別コード
            //   SetteiJyotaisbtCd setteiJyotaisbtCd = measAlarmInfoBO.getSetteiJyotaisbtCd();
            //
            //   if (MHH.isDebug()) {
            //       MHH.debug("SetteiJyotaisbtCd:" + setteiJyotaisbtCd.getValue());
            //       MHH.debug("SetteisbtCd:" + measAlarmInfoBO.getSetteisbtCd().getValue());
            //   }
            //
            //   // 設定値状態識別コードが「データ作成中」の場合
            //   if (setteiJyotaisbtCd == SetteiJyotaisbtCd.DATA_MAKE_DURING) {
            //
            //       // 設定識別コードを元の値に応じて変換する
            //       if (measAlarmInfoBO.getSetteisbtCd() == SetteisbtCd.NON_VAL) {
            //           // (値なし)⇒(値なし)[データ作成中] に変換
            //           measAlarmInfoBO.setSetteisbtCd(SetteisbtCd.NON_VAL_D);
            //
            //       } else if (measAlarmInfoBO.getSetteisbtCd() == SetteisbtCd.SETUP_VAL_1) {
            //           // 設定値１⇒設定値１[データ作成中] に変換
            //           measAlarmInfoBO.setSetteisbtCd(SetteisbtCd.SETUP_VAL_1_D);
            //
            //       } else if (measAlarmInfoBO.getSetteisbtCd() == SetteisbtCd.SETUP_VAL_2) {
            //           // 設定値２⇒設定値２[データ作成中] に変換
            //           measAlarmInfoBO.setSetteisbtCd(SetteisbtCd.SETUP_VAL_2_D);
            //
            //       } else if (measAlarmInfoBO.getSetteisbtCd() == SetteisbtCd.SETUP_VAL_MAX) {
            //           // 設定値(上限)⇒設定値(上限)[データ作成中] に変換
            //           measAlarmInfoBO.setSetteisbtCd(SetteisbtCd.SETUP_VAL_MAX_D);
            //
            //       } else if (measAlarmInfoBO.getSetteisbtCd() == SetteisbtCd.SETUP_VAL_MIN) {
            //           // 設定値(下限)⇒設定値(下限)[データ作成中] に変換
            //           measAlarmInfoBO.setSetteisbtCd(SetteisbtCd.SETUP_VAL_MIN_D);
            //       }
            //
            //   }
            //
            //}
            //CW22-7013SI 削除終了

        }

        if (MHH.isDebug()) {
            MHH.debug("※※※ [v2_2-25,v2_2-28]送信電文フラグ編集処理終了 ※※※");
        }
        //v2_2-25,28追加終了


        // 電文変換機能へ編集用警報電文を渡して処理を依頼します。
        bc = new ChangeMonitorAlarmBC(context);
        bc.action();
        // 電文の変換結果をListで受け取る
        List monitorAlarmLst = (List)context.get(ChangeMonitorAlarmBC.CHANGE_ALARM_LIST_KEY);

        Iterator iter = monitorAlarmLst.iterator();
        while (iter.hasNext()) {
            AlarmBO alarmBO = (AlarmBO)iter.next();

            alarmBO.setSenderFunctionId(FunctionConstants.ALARM_ANALYZE_NOTICE_ID);     // 機能ＩＤを設定します。
            alarmBO.setSenderFunctionName(FunctionConstants.ALARM_ANALYZE_NOTICE_NM);   // 機能名称を設定します。

            if (MHH.isDebug()) {
                MHH.debug("|" + FUNCTION_NAME + "|配信サーバ蓄積電文 >>>" + alarmBO.toString());
            }

            context.put(SendMessageKeyConstants.PUBLISHING_SEND_MSG_KEY, alarmBO);

            // サーバ間通信機能（監視・対配信）・電文送信開始処理の実行します。
            bc = new MsgSendReqPublishingBC(context);
            bc.action();
        }


        //v2_2-18追加終了
        // ここでcontextから停電電文を取り出して
        // 電文蓄積処理へ渡します。
        List powerFailLst = (List)context.get(PowerfailManageBC.POWER_ALARM_LIST_KEY);

        Iterator pfiter = powerFailLst.iterator();
        while (pfiter.hasNext()) {
            PowerfailBO powerfailBO = (PowerfailBO)pfiter.next();

            powerfailBO.setSenderFunctionId(FunctionConstants.ALARM_ANALYZE_NOTICE_ID);     // 機能ＩＤを設定します。
            powerfailBO.setSenderFunctionName(FunctionConstants.ALARM_ANALYZE_NOTICE_NM);   // 機能名称を設定します。

            if (MHH.isDebug()) {
                MHH.debug("|" + FUNCTION_NAME + "|配信サーバ蓄積電文（停電） >>>" + powerfailBO.toString());
            }

            context.put(SendMessageKeyConstants.PUBLISHING_SEND_MSG_KEY, powerfailBO);

            // サーバ間通信機能（監視・対配信）・電文蓄積処理を実行します。
            bc = new MsgSendReqPublishingBC(context);
            bc.action();
        }
        //v2_2-18追加終了

        // CWK2-0144PT2 追加開始
        // 診断情報要求通知処理(診断情報(配信)電文作成)を実行します。
        bc = new CheckInfoPublishingStatChgBC(context);
        bc.action();
        CheckInfoPublishingStatChgBC.clearFunctionRelatedKey(context);
        // CWK2-0144PT2 追加終了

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
 * $Log: AlarmAnalyzeNoticeBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
