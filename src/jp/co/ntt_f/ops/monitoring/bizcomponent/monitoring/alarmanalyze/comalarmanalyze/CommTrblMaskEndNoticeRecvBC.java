package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.comalarmanalyze;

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
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 通信異常マスク終了通知受信処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 */
public final class CommTrblMaskEndNoticeRecvBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommTrblMaskEndNoticeRecvBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "通信異常マスク終了通知受信処理";

    /**
     * 機能ＩＤです。
     */
    private static final String FUNCTION_ID = "A1009";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(CommTrblMaskEndNoticeRecvBC.class);


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public CommTrblMaskEndNoticeRecvBC(BusinessComponentContext context) {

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
            MHH.debug("通信異常マスク終了通知受信処理を開始します。");
        }

        // 編集用警報情報電文の取得
        EditMsgAlarmInfoBO recvBo = (EditMsgAlarmInfoBO) context
                        .get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);

        if (MHH.isDebug()) {
            MHH.debug("編集用警報情報電文受信 : " + recvBo.toString());
        }

        // 共有警報通知電文のインスタンス生成
        ComAlarmNoticeBO comAlarmNoticeBO = new ComAlarmNoticeBO();
        comAlarmNoticeBO.setOpcSbtCd(recvBo.getOpcSbtCd());
        comAlarmNoticeBO.setMessageKind(MessageKindConstants.COM_ALARM);

        try {

            //コネクション取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 警報情報の数分、以下の処理を繰り返す
            for (int i = 0; i < recvBo.getEditAlarmInfoList().size(); i++) {

                // 警報情報繰返し部取得
                AbstractEditAlarmInfoGroup group = recvBo.getEditAlarmInfoList().get(i);

                // 電文種別がRE通信異常、UNIT通信異常マスク終了通知電文以外の場合、以下の処理を行わない
                if (!(group.getAlarmInfoGroup().getMsgKind().isRECommEndNotice()
                        || group.getAlarmInfoGroup().getMsgKind().isUnitCommEndNotice())) {
                    continue;
                }

                // 共有警報の検索
                ComAlarmSrchBO paramBo = new ComAlarmSrchBO();
                paramBo.setKeihoId(group.getHAKeihoId());

                ComAlarmSrchDAO dao = new ComAlarmSrchDAO(null);
                Iterator it = dao.select(conn, paramBo).iterator();

                while (it.hasNext()) {

                    ComAlarmSrchBO row = (ComAlarmSrchBO) it.next();

                    // 共有警報通知情報の編集（通信異常マスク終了）
                    ComAlarmNoticeGroup comGroup = new ComAlarmNoticeGroup();

                    // 監視設備資産管理会社CD
                    if (group.getAlarmInfoGroup().getMsgKind().isRECommEndNotice()) {
                        //電文種別が「RE通信異常マスク数量通知」の場合
                        comGroup.setSSisnkaiCd(row.getXferSisnkaiCd());
                    } else if (group.getAlarmInfoGroup().getMsgKind().isUnitCommEndNotice()) {
                        //電文種別が「UNIT通信異常マスク終了通知」の場合
                        comGroup.setSSisnkaiCd(row.getUnitSisnkaiCd());
                    }

                    // ブロック支店CD
                    comGroup.setSitenCd(row.getSitenCd());
                    // 県域支店CD
                    comGroup.setEigyoCd(row.getEigyoCd());
                    // サービスセンタCD
                    comGroup.setScCd(row.getScCd());
                    //ビルID
                    comGroup.setBillId(row.getBillId());
                    //発生警報ID
                    comGroup.setGenId(row.getKeihoId());
                    //発生・復旧フラグ
                    comGroup.setHeHuFlg(HeHuFlgConstants.RESTORATION);
                    //監視装置ID
                    comGroup.setSotiId(row.getSotiId());
                    //警報種別CD
                    comGroup.setKeihousbtCd(row.getKeihousbtCd());
                    //地気端子種別CD
                    comGroup.setTikitansisbtCd(row.getTikitansisbtCd());
                    //M系・簡易RE種別フラグ
                    comGroup.setMbFlg(row.getMbFlg());
                    //停電マスクフラグ
                    comGroup.setTidenmskFlg(row.getTidenmskFlg());
                    //警報マスクフラグ
                    comGroup.setKeihoMskFlg(row.getKeihoMskFlg());
                    //警報識別CD
                    comGroup.setKeihoSibtCd(row.getKeihoSibtCd());
                    //警報識別詳細CD
                    comGroup.setKeihoSistCd(row.getKeihoSistCd());

                    //共有警報通知情報格納
                    comAlarmNoticeBO.getComAlarmNoticeList().add(comGroup);

                    // 共有警報の削除
                    comAlarmDelete(conn, group);
                }
            }

            // 共有警報の発生・復旧が１件以上ある場合
            if (comAlarmNoticeBO.getComAlarmNoticeList().size() > 0) {

                context.put(MonitoringMsgKeyConstants.COM_ALARM_NOTICE_KEY, comAlarmNoticeBO);

                // 共有警報通知電文を監視配信間電文変換機能に送信する
                ChangeMonitorAlarmBC changeMonitorAlarmBC = new ChangeMonitorAlarmBC(context);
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
                MHH.debug("通信異常マスク終了通知受信処理を終了します。");
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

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

        paramBo.setKeihoId(group.getHAKeihoId()); //警報ID

        dao.delete(conn, paramBo);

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
 * $Log: CommTrblMaskEndNoticeRecvBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
