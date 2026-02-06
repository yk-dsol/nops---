package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.powerfaillatestinfoentry;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.HashSet;
import java.util.Iterator;
//v2_2-18削除行
//import java.util.List;
import java.util.Set;
//v2_2-18追加開始
import java.util.ArrayList;
//v2_2-18追加終了

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouSbtCd;
//v2_2-18追加開始
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.bilpowerfailmanage.bilpowerfailmanage.PowerfailManageSrchBO;
//v2_2-18追加終了
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditAlarmInfoList;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 停電直前情報登録処理クラスです。</p>
 * <p>[詳 細] 警報分析登録機能より受信した編集用警報情報電文（地気）より、停電が発生したビルとその子ビルを
 *            特定し、それぞれのビルごとに、設備状態一時記録処理を行います。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <P>[履 歴] 2007/01/29 v2_2-08,18 変更</p>
 * <P>[履 歴] 2007/03/06 CW22-0104SI 修正</p>
 * <P>[履 歴] 2007/03/10 CW22-0134SI 修正</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2005/XX/XX 榎本 只広 初版
 * @author 2007/01/29 田中 壮一 v2_2-08,18 変更
 * @author 2007/03/06 田中 壮一 CW22-0104SI 修正
 * @author 2007/03/10 田中 壮一 CW22-0134SI 修正
 */
public final class AlarmInfoAcceptBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmInfoAcceptBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "停電直前情報登録処理";

    /**
     * スナップグループ管理ＩＤ用シーケンス名です。
     */
    private static final String SNAP_GID_SEQ_NAME = "A_SNAP_GID_SEQ";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(AlarmInfoAcceptBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public AlarmInfoAcceptBC(BusinessComponentContext context) {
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

        try {
            if (MHH.isDebug()) {
                MHH.debug(FUNCTION_NAME + " 開始");
            }
            //CW22-0134SI 削除開始
            //// 受信電文の取得
            //AbstractNodeMessage receveMessage
            //    = (AbstractNodeMessage)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);
            //CW22-0134SI 削除終了

            // 編集用警報情報電文の取得
            EditMsgAlarmInfoBO editMsgAlarmInfoBO
                = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);

            // ＤＢコネクション取得
            DBConnection conn = (DBConnection)context.get(IBusinessComponent.DB_CONNECTION_KEY);
            // 警報一覧を取得
            EditAlarmInfoList editAlarmInfoList
                = editMsgAlarmInfoBO.getEditAlarmInfoList();

            Set billIdSet = new HashSet();

            // 以下、警報数分だけ繰り返す
            for (int i = 0; i < editAlarmInfoList.size(); i++) {

                // 編集用警報情報を取得
                AbstractEditAlarmInfoGroup editAlarmInfoGroup
                    = editAlarmInfoList.get(i);

                KeihouSbtCd keihouSbtCd = editAlarmInfoGroup.getAlarmInfoGroup().getKeihouSbtCd(); // 警報種別ＣＤ

                // 警報種別ＣＤ＝停電、かつ、発生復旧フラグ＝発生の場合、ビルＩＤを取得する
                if (keihouSbtCd.isPowerfail() && editAlarmInfoGroup.getHanteiHeHuFlg() == HeHuFlgConstants.GENERATING) {
                    billIdSet.add(editAlarmInfoGroup.getAlarmInfoGroup().getBillId().getValue());

                    //CW22-0104SI 削除開始
                    //v2_2-08追加開始
                    // 警報情報・新設中試験モードフラグに０(:無し)を設定
                    //editAlarmInfoGroup.getAlarmInfoGroup().setSinsetuFlg(SinsetuFlg.NOT_EXIST);
                    //v2_2-08追加終了
                    //CW22-0104SI 削除終了

                }
            }
            // 停電発生が存在しなかった場合は、処理を終了する
            if (billIdSet.size() <= 0) {
                return;
            }

            //v2_2-18削除開始
            // 共有ビル情報を取得する。
            //Set billIdKoSet = new HashSet();
            //Iterator itrBillIdOya = billIdSet.iterator();
            //CommonBillGetDAO commonBillGetDao = new CommonBillGetDAO(null);
            //
            //while (itrBillIdOya.hasNext()) {
            //
            //    BillIdBO billIdBO = new BillIdBO();
            //    billIdBO.setBillId((String)itrBillIdOya.next());
            //    // 共有ビル情報取得処理
            //    List lst = (List)commonBillGetDao.select(conn, billIdBO);
            //
            //    if (lst.size() <= 0) {
            //        continue;
            //    } else {
            //        //  子ビル情報取得
            //        Iterator itrBillIdKo = lst.iterator();
            //
            //        while (itrBillIdKo.hasNext()) {
            //            String billIdKo = ((BillIdBO)itrBillIdKo.next()).getBillId();
            //            billIdKoSet.add(billIdKo.trim());
            //        }
            //    }
            //}
            //// 親ビル情報、子ビル情報をマージする
            //billIdSet.addAll(billIdKoSet);
            //v2_2-18削除終了

            Iterator itrBillId = billIdSet.iterator();
            if (MHH.isDebug()) {
                MHH.debug("billIdSet  " + billIdSet.toString());
            }

            // 組織アカウント名称
            //CW22-0134SI変更開始
            //String strNm = MultipurpCodeManager.getMultipurpCode(
            //                    conn,
            //                    MultipurpCodeManager.OPC_DISTING_NM,
            //                    String.valueOf(receveMessage.getOpcSbtCd().getValue()),
            //                    MultipurpCodeManager.CODE_PROP1
            //                );
            String strNm = MultipurpCodeManager.getMultipurpCode(
                    conn,
                    MultipurpCodeManager.OPC_DISTING_NM,
                    String.valueOf(editMsgAlarmInfoBO.getOpcSbtCd()),
                    MultipurpCodeManager.CODE_PROP1
                );
            if (MHH.isDebug()) {
                MHH.debug("opcStbCd（非同期・時間しきい値タイムアウト）"
                        + editMsgAlarmInfoBO.getOpcSbtCd());
            }
            //CW22-0134SI変更終了

            // ユーザ名称
            String userNm = MultipurpCodeManager.getMultipurpCode(
                                conn,
                                MultipurpCodeManager.LATEST_POWERFAIL_SNAP_ENTRY_USERNM,
                                "01",
                                MultipurpCodeManager.CODE_PROP1
                            );
            SnapGEntryBO snapGEntryBO = new SnapGEntryBO();
            // 組織アカウント名称
            snapGEntryBO.setStrNm(strNm);
            // ユーザ名称
            snapGEntryBO.setUserNm(userNm);
            // 記録日時
            Timestamp kirokuMdt = new Timestamp(System.currentTimeMillis());
            snapGEntryBO.setKirokuMdt(kirokuMdt);

            //CW22-0104SI 削除開始
            //v2_2-18追加開始
            // 設備状態一時記録済みビルＩＤ格納用
            //Set lockbillIdSet = new HashSet();
            //v2_2-18追加終了
            //CW22-0104SI 削除終了

            while (itrBillId.hasNext()) {

                //v2_2-18追加開始
                // ※ビルＩＤからビル停電管理Ｅｎの該当件数を取得する

                // ビル停電管理Ｅｎ検索ＤＡＯ オブジェクト生成
                BilTeidenMngCountDAO bilTeidenMngCountDAO = new BilTeidenMngCountDAO();

                // 検索条件用ＢＯ生成
                PowerfailManageSrchBO srchBo = new PowerfailManageSrchBO();

                // カレントのビルＩＤを取得
                String curbillId = null;
                curbillId = (String)itrBillId.next();

                // 検索条件(ビルＩＤ)セット
                srchBo.setBillId(curbillId);

                if (MHH.isDebug()) {
                    MHH.debug("検索条件=[" + srchBo.toString() + "]");
                }

                // ビル停電管理Ｅｎ検索処理
                ArrayList cntList = (ArrayList) bilTeidenMngCountDAO.select(conn, srchBo);

                // 該当件数を取得する
                long cnt = ((BigDecimal) cntList.get(0)).longValue();

                if (MHH.isDebug()) {
                    MHH.debug("該当件数=[" + cnt + "]");
                }

                //CW22-0104SI 変更開始
                //if (cnt == 0L) {
                if (cnt > 0L) {
                //CW22-0104SI 変更終了
                    // 該当レコードが存在する場合、以降の処理は行わない。
                    continue;

                }

                //CW22-0104SI 削除開始
                //if (lockbillIdSet.contains(curbillId)) {
                //    // 既に設備状態一時記録済み
                //    continue;
                //
                //} else {
                //    // ビル停電管理Ｅｎの該当レコードに排他を掛ける
                //    BilTeidenMngLockSelectDAO lockSelectDao = new BilTeidenMngLockSelectDAO();
                //
                //    List lockList = (List) lockSelectDao.select(conn, srchBo);
                //
                //    // 設備状態一時記録済みビルＩＤセットへ追加する
                //    lockbillIdSet.add(curbillId);
                //}
                //CW22-0104SI 削除終了
                if (MHH.isDebug()) {
                    MHH.debug("設備状態一時記録処理実行");
                }
                //v2_2-18追加終了

                //v2_2-18変更開始
                // ビルＩＤ取得
                //snapGEntryBO.setBillId((String)itrBillId.next());
                snapGEntryBO.setBillId(curbillId);
                //v2_2-18変更終了

                // スナップグループ管理ＩＤ取得
                long snapGId = OracleSequenceGenerator.nextLongValue(conn, SNAP_GID_SEQ_NAME);
                snapGEntryBO.setSnapGid(snapGId);

                context.put(EquipStatTmpRecBC.SNAP_G_ENTRY_INFO_MSG_KEY, snapGEntryBO);

                // 設備状態一時記録処理を行う。
                IBusinessComponent bc = new EquipStatTmpRecBC(context);
                bc.action();

            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 終了");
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
 * $Log: AlarmInfoAcceptBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
