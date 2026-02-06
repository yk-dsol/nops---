package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.bkuprecomalarmanalyze;

import java.sql.SQLException;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KyoyuFlgConstants;
import jp.co.ntt_f.ops.common.constants.MessageKindConstants;
import jp.co.ntt_f.ops.message.cs.common.AlarmBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.publishcomm.MsgSendReqPublishingBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmpublishing.changemonitoralarm.ChangeMonitorAlarmBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.SendMessageKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.ComAlarmNoticeBO;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.common.message.group.ComAlarmNoticeGroup;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditAlarmInfoList;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 簡易ＲＥ共有警報登録・削除処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 */
public final class BkupREComAlarmEntryDeleteBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BkupREComAlarmEntryDeleteBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "簡易ＲＥ共有警報登録・削除処理";

    /**
     * 機能ＩＤです。
     */
    private static final String FUNCTION_ID = "A1011";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(BkupREComAlarmEntryDeleteBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public BkupREComAlarmEntryDeleteBC(BusinessComponentContext context) {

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

        if (MHH.isDebug()) {
            MHH.debug("簡易ＲＥ共有警報登録・削除処理を開始します。");
        }

        // 編集用警報情報電文の取得
        EditMsgAlarmInfoBO recvBo = (EditMsgAlarmInfoBO) context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);

        if (MHH.isDebug()) {
            MHH.debug("編集用警報情報電文受信：" + recvBo.toString());
        }

        //コネクション取得
        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
        EditAlarmInfoList alarmList = recvBo.getEditAlarmInfoList();

        // 共有警報通知電文のインスタンス生成
        ComAlarmNoticeBO comAlarmNoticeBO = new ComAlarmNoticeBO();

        try {

            // 電文・監視装置ＩＤ取得（繰返し部の値だが、毎回同じ値が取得できる）
            String sotiId = recvBo.getEditAlarmInfoList().get(0).getAlarmInfoGroup().getSotiId().getValue();

            // 簡易ＲＥの共有判定を行う
            BkupREComJudgeBO bkupREComJudgeBO = new BkupREComJudgeBO();
            bkupREComJudgeBO.setKnnniSyuuId(sotiId);
            BkupREComJudgeDAO bkupREComJudgeDAO = new BkupREComJudgeDAO(null);
            List bkupREComJudgeLst = (List)bkupREComJudgeDAO.select(conn, bkupREComJudgeBO);

            // 簡易ＲＥの共有判定
            boolean bkupREComJudge = false;

            if (bkupREComJudgeLst.size() > 0) {

                if (MHH.isDebug()) {
                    MHH.debug("【簡易RE共有 有り】");
                }

                // ビルＩＤが取得できた場合は共有ビル有り
                bkupREComJudge = true;
            }

            // 警報情報の数分、以下の処理を繰り返す
            for (int i = 0; i < alarmList.size(); i++) {
                // 警報情報繰返し部取得
                AbstractEditAlarmInfoGroup group = alarmList.get(i);

                if (group.getHanteiHeHuFlg() == HeHuFlgConstants.GENERATING) {
                    // 判定後発生・復旧フラグが「発生」の場合
                    if (MHH.isDebug()) {
                        MHH.debug("判定後発生・復旧フラグが「発生」です。");
                    }

                    // 編集用警報情報の編集
                    if (bkupREComJudge) {
                        // 共有ビルがある場合は共有フラグ（1）
                        group.setKyoyuFlg(KyoyuFlgConstants.EXIST);

                    } else {
                        // 共有ビルがない場合は共有フラグ（0）
                        group.setKyoyuFlg(KyoyuFlgConstants.NONE);
                    }
                } else if (group.getHanteiHeHuFlg() == HeHuFlgConstants.RESTORATION) {
                    // 判定後発生・復旧フラグが「復旧」の場合
                    if (MHH.isDebug()) {
                        MHH.debug("判定後発生・復旧フラグが「復旧」です。");
                    }

                    if (bkupREComJudge) {
                        // 共有警報の削除
                        comAlarmDelete(conn, group);
                        // 共有ビルがある場合は共有フラグ（1）
                        group.setKyoyuFlg(KyoyuFlgConstants.EXIST);
                    } else {
                        // 共有ビルがない場合は共有フラグ（0）
                        group.setKyoyuFlg(KyoyuFlgConstants.NONE);
                    }
                }

                // 共有ビルがある場合
                if (bkupREComJudge) {
                    for (int j = 0; j < bkupREComJudgeLst.size(); j++) {
                        // 簡易ＲＥ共有判定の結果を取得
                        BkupREComJudgeBO row = (BkupREComJudgeBO)bkupREComJudgeLst.get(j);

                        if (group.getHanteiHeHuFlg() == HeHuFlgConstants.GENERATING) {
                            // 共有警報の登録
                            comAlarmEntry(conn, group, row.getBillId());
                        }

                        if (group.getHanteiHeHuFlg() == HeHuFlgConstants.GENERATING
                            || group.getHanteiHeHuFlg() == HeHuFlgConstants.RESTORATION) {

                            // 東西OPC識別CD
                            comAlarmNoticeBO.setOpcSbtCd(recvBo.getOpcSbtCd());
                            // 電文種別
                            comAlarmNoticeBO.setMessageKind(MessageKindConstants.COM_ALARM);

                            // 共有警報通知情報の編集
                            comAlarmNoticeBO.getComAlarmNoticeList().add(comAlarmNoticeBoEdit(row, group));
                        }
                    }
                }
            }

            // 共有警報の発生・復旧が１件以上ある場合
            if (comAlarmNoticeBO.getComAlarmNoticeList().size() > 0) {

                if (MHH.isDebug()) {
                    MHH.debug("共有警報の発生・復旧が一件以上ありました。");
                    MHH.debug("共有警報通知電文送信：" + comAlarmNoticeBO.toString());
                }

                // 共有警報通知電文を監視配信間電文変換機能に送信
                context.put(MonitoringMsgKeyConstants.COM_ALARM_NOTICE_KEY, comAlarmNoticeBO);
                IBusinessComponent changeMonitorAlarmBC = new ChangeMonitorAlarmBC(context);
                changeMonitorAlarmBC.action();

                // 誤作動を防ぐ為、パラメータを削除します
                context.put(MonitoringMsgKeyConstants.COM_ALARM_NOTICE_KEY, null);

                // 監視配信間電文変換機能から共有警報詳細電文のリストを受信する
                List comAlarmDetailBoList = (List) context.get(ChangeMonitorAlarmBC.CHANGE_ALARM_LIST_KEY);
                Iterator it = comAlarmDetailBoList.iterator();

                while (it.hasNext()) {

                    AlarmBO bo = (AlarmBO) it.next();
                    bo.setSenderFunctionId(FUNCTION_ID);
                    bo.setSenderFunctionName(FUNCTION_NAME);

                    if (MHH.isDebug()) {
                        MHH.debug("警報電文送信：" + bo);
                    }

                    // サーバ間通信機能（監視 対配信）に共有警報詳細電文を送信
                    context.put(SendMessageKeyConstants.PUBLISHING_SEND_MSG_KEY, bo);
                    // 電文送信依頼処理実行
                    IBusinessComponent msgSendReqPublishingBC = new MsgSendReqPublishingBC(context);
                    msgSendReqPublishingBC.action();
                }
            }

            if (MHH.isDebug()) {
                MHH.debug("編集用警報情報を返却：" + recvBo.toString());
            }

            if (MHH.isDebug()) {
                MHH.debug("簡易ＲＥ共有警報登録・削除処理を終了します。");
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }


    /**
     * <p>[概 要] 共有警報の登録を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param group 警報情報
     * @param billId ビルＩＤ
     * @throws SQLException データベースアクセスに失敗した場合
     */
    private void comAlarmEntry(DBConnection conn, AbstractEditAlarmInfoGroup group,
                               String billId) throws SQLException {

        // 共有警報の登録
        ComAlarmEntryBO paramBo = new ComAlarmEntryBO();
        ComAlarmEntryDAO dao = new ComAlarmEntryDAO(null);

        //警報ＩＤ
        paramBo.setKeihoId(group.getKeihoId());
        //ビルＩＤ
        paramBo.setBillId(billId);
        //監視装置ＩＤ
        paramBo.setSotiId(group.getAlarmInfoGroup().getSotiId().getValue());
        //警報種別ＣＤ
        paramBo.setKeihousbtCd(group.getAlarmInfoGroup().getKeihouSbtCd().getValue());
        //警報識別ＣＤ
        paramBo.setKeihoSibtCd(group.getAlarmInfoGroup().getKeihoSibtCd().getValue());
        //警報識別詳細ＣＤ
        paramBo.setKeihoSistCd(group.getAlarmInfoGroup().getKeihoSistCd().getValue());
        //地気端子種別ＣＤ
        paramBo.setTikitansisbtCd(group.getAlarmInfoGroup().getTikitansiSbtCd().getValue());
        //停電マスクフラグ
        paramBo.setTidenmskFlg(group.getAlarmInfoGroup().getTidenMskFlg().getValue());
        //警報マスクフラグ
        paramBo.setKeihoMskFlg(group.getAlarmInfoGroup().getKeihoMskFlg().getValue());
        //レコード更新者
        paramBo.setRecUpdateId(FUNCTION_ID);

        dao.insert(conn, paramBo);

    }

    /**
     * <p>[概 要] 共有警報の削除を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param group 警報情報
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void comAlarmDelete(DBConnection conn, AbstractEditAlarmInfoGroup group)
                    throws SQLException {

        // 共有警報の削除
        ComAlarmDeleteBO paramBo = new ComAlarmDeleteBO();
        ComAlarmDeleteDAO dao = new ComAlarmDeleteDAO(null);

        //警報ＩＤ(電文・発生中警報ＩＤを入れる)
        paramBo.setKeihoId(group.getHAKeihoId());

        dao.delete(conn, paramBo);

    }


    /**
     * <p>[概 要] 共有警報通知情報の編集をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bkupREComJudge 簡易ＲＥ共有情報
     * @param group 警報情報
     * @return 共有警報通知電文のグループ部
     */
    private ComAlarmNoticeGroup comAlarmNoticeBoEdit(BkupREComJudgeBO bkupREComJudge,
                                                      AbstractEditAlarmInfoGroup group) {
        // 共有警報通知電文のグループ部を生成します。
        ComAlarmNoticeGroup comAlarmNoticeGroup = new ComAlarmNoticeGroup();

        // ブロック支店CD
        comAlarmNoticeGroup.setSitenCd(bkupREComJudge.getSitenCd());
        // 県域支店CD
        comAlarmNoticeGroup.setEigyoCd(bkupREComJudge.getEigyoCd());
        // サービスセンタCD
        comAlarmNoticeGroup.setScCd(bkupREComJudge.getScCd());
        // ビルID
        comAlarmNoticeGroup.setBillId(bkupREComJudge.getBillId());
        // 発生警報ID
        if (group.getHanteiHeHuFlg() == HeHuFlgConstants.GENERATING) {
            // 判定後発生・復旧フラグ＝発生の場合は警報IDをセット
            comAlarmNoticeGroup.setGenId(group.getKeihoId());
        } else if (group.getHanteiHeHuFlg() == HeHuFlgConstants.RESTORATION) {
            // 判定後発生・復旧フラグ＝復旧の場合は発生中警報IDをセット
            comAlarmNoticeGroup.setGenId(group.getHAKeihoId());
        }
        // 発生・復旧フラグ
        comAlarmNoticeGroup.setHeHuFlg(group.getHanteiHeHuFlg());
        // 監視装置ID
        comAlarmNoticeGroup.setSotiId(group.getAlarmInfoGroup().getSotiId().getValue());
        // 監視設備資産会社CD
        comAlarmNoticeGroup.setSSisnkaiCd(group.getAlarmInfoGroup().getSisnkaiSoCd().getValue());
        // 警報種別CD
        comAlarmNoticeGroup.setKeihousbtCd(group.getAlarmInfoGroup().getKeihouSbtCd().getValue());
        // 地気端子種別CD
        comAlarmNoticeGroup.setTikitansisbtCd(group.getAlarmInfoGroup().getTikitansiSbtCd().getValue());
        // M系・簡易RE種別フラグ
        comAlarmNoticeGroup.setMbFlg(group.getAlarmInfoGroup().getMbFlg().getValue());
        // 停電マスクフラグ
        comAlarmNoticeGroup.setTidenmskFlg(group.getAlarmInfoGroup().getTidenMskFlg().getValue());
        // 警報マスクフラグ
        comAlarmNoticeGroup.setKeihoMskFlg(group.getAlarmInfoGroup().getKeihoMskFlg().getValue());
        // 警報識別CD
        comAlarmNoticeGroup.setKeihoSibtCd(group.getAlarmInfoGroup().getKeihoSibtCd().getValue());
        // 警報識別詳細CD
        comAlarmNoticeGroup.setKeihoSistCd(group.getAlarmInfoGroup().getKeihoSistCd().getValue());

        return comAlarmNoticeGroup;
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
 * $Log: BkupREComAlarmEntryDeleteBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
