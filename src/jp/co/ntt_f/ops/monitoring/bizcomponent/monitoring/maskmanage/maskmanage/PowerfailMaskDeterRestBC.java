package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.SQLException;
import java.util.ArrayList;
// CWK2-0099 MA 削除行
//import java.util.HashSet;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//CWK2-0099 MA 削除行
//import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.PowerfailWaitingJudgeFlagConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskPosFlgConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.TidenmatiFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
//CWK2-0099 MA 削除行
//import jp.co.ntt_f.ops.message.eis.node.items.KeihouSbtCd;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
//CWK2-0099 MA 削除開始
//import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
//import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
//CWK2-0099 MA 削除終了
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
//CWK2-0099 MA 削除行
//import jp.co.ntt_f.ops.monitoring.common.message.group.EditAlarmInfoList;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 停電マスク抑止対象復旧警報受信時の処理を行います。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/08/15 CWK2-0099 MA 対応。</p>
 * <p>Copyright(c) 2005, 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 * @author 2006/08/15 鈴木 加奈 CWK2-0099 MA 故障対応
 */
final class PowerfailMaskDeterRestBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMaskDeterRestBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "停電マスク抑止対象警報復旧処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(PowerfailMaskDeterRestBC.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public PowerfailMaskDeterRestBC(BusinessComponentContext context) {
        super(context);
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
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        MHH.debug(FUNCTION_NAME + " 開始");


        // コンテキストから処理対象の警報情報を取り出します。
        AbstractEditAlarmInfoGroup edit
            = (AbstractEditAlarmInfoGroup)context.get(PowerfailMaskJudgeBC.ALARM_KEY);

        // ワークエリアから停電マスク情報のリストを取り出します。
        MaskManageWorkAreaBO workArea
            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);
        ArrayList maskWorkList = workArea.getMskPos().getTidenMskPosList();

        // コンテキストからDB接続を取り出します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);


        // 停電マスク情報のリストからこのビルIDの停電マスク情報を取り出します。
        String bilId = edit.getAlarmInfoGroup().getBillId().getValue();
        PowerfailMaskStatGroupBO maskWork = null;

        for (int i = 0; i < maskWorkList.size(); i++) {
            maskWork = (PowerfailMaskStatGroupBO)maskWorkList.get(i);  // 停電マスク情報
            String workBilId = maskWork.getBilId();

            if (workBilId.equals(bilId)) {
                break;    // 見つけたらもう探さない
            }
        }


        // 1) このビルの停電待ち判定フラグ = "あり"の場合:
        if (maskWork.getTidenmachiFlg() == PowerfailWaitingJudgeFlagConstants.EXEC) {

            MHH.debug(bilId + ": ワークは「あり」(停電待ち中)");

            // 待ちタイマ中警報管理Eの復旧警報IDを、警報情報の警報IDに更新します。
            int updCnt = 0;   // 更新件数

            AbstractUpdateDAO updDAO = new PowerfailWaitingRestUpdDAO();
            try {
                updCnt = updDAO.update(conn, edit);
                MHH.debug("待ちタイマ中警報管理E: " + updCnt + "件更新しました。");

            } catch (SQLException sqlEx) {
                throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
            }

            // 停電待ちタイマ中のレコードが存在した: 停電待ち中(タイムアウト前)です。
            if (updCnt > 0) {
                edit.setTidenmatiFlg(TidenmatiFlgConstants.FLG_WAITING);   // "待ち中"
                edit.setTidenMskcFlg(TidenMskcFlgConstants.BEFORE_JUDGE);  // "判断前"

            // レコードが存在しない: 停電待ちではない
            } else {
                edit.setTidenmatiFlg(TidenmatiFlgConstants.FLG_NOT_WAIT);  // "待ちなし"
                edit.setTidenMskcFlg(TidenMskcFlgConstants.FLG_GENERAL);   // "マスクなし"
            }

        // 2) "待ちなし"の場合:
        } else {

            MHH.debug(bilId + ": ワークは「なし」(停電待ちなし)");

// CWK2-0099 MA 削除開始
//            // 電文中にこのビルまたは電力共有親ビルの停電発生警報が存在する場合:
//            if (isPowerfailGen(bilId, context)) {
//                // 停電待ちフラグ = "待ち中"
//                edit.setTidenmatiFlg(TidenmatiFlgConstants.FLG_WAITING);
//
//                if (maskWork.getTidenMskPosFlg() == TidenMskPosFlgConstants.FLAG_ON) {
//                    // 停電マスク状態フラグ = "マスク中" -> 停電マスク中フラグ = "マスク中"
//                    edit.setTidenMskcFlg(TidenMskcFlgConstants.FLG_MASK);
//                } else  {
//                    // それ以外("マスクなし") -> 停電マスク中フラグ = "マスクなし"
//                    edit.setTidenMskcFlg(TidenMskcFlgConstants.FLG_GENERAL);
//                }
//
//            // 停電発生警報が存在しない場合:
//            } else {
// CWK2-0099 MA 削除終了
                // 発生中警報Eから停電マスク中フラグを取得します。
                AbstractSelectDAO flgGetDAO = new TidenmskcFlgGetDAO();
                ArrayList ret;
                try {
                    ret = (ArrayList)flgGetDAO.select(conn, edit);

                } catch (SQLException sqlEx) {
                    throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
                }
                // 返値は停電マスク中フラグです。取得できないことはないはずです。
                int tidenmskcFlg = ((Integer)ret.get(0)).intValue();


                // 取得した停電マスク中フラグ = "マスクなし"の場合:
                if (tidenmskcFlg == TidenMskcFlgConstants.FLG_GENERAL) {

                    MHH.debug("発生中警報E・停電マスク状態フラグ: マスクなし");

                    edit.setTidenmatiFlg(TidenmatiFlgConstants.FLG_NOT_WAIT);   // "待ちなし"
                    edit.setTidenMskcFlg(TidenMskcFlgConstants.FLG_GENERAL);    // "マスクなし"

                // "マスク中"の場合:
                } else {

                    MHH.debug("発生中警報E・停電マスク状態フラグ: マスク中");

                    // 停電待ちフラグ = "待ちなし"
                    edit.setTidenmatiFlg(TidenmatiFlgConstants.FLG_NOT_WAIT);

                    if (maskWork.getTidenMskPosFlg() == TidenMskPosFlgConstants.FLAG_ON) {
                        // 停電マスク状態フラグ = "マスク中" -> 停電マスク中フラグ = "マスク中"
                        edit.setTidenMskcFlg(TidenMskcFlgConstants.FLG_MASK);
                    } else {
                        // それ以外("マスクなし") -> 停電マスク中フラグ = "マスクなし"
                        edit.setTidenMskcFlg(TidenMskcFlgConstants.FLG_GENERAL);
                    }
                }
// CWK2-0099 MA 削除行
//            }
        }

        MHH.debug(FUNCTION_NAME + " 終了");
    }

    /**
     * <p>[概 要] 電文中にこのビルまたは電力共有親ビルの、停電発生警報が存在するかどうか調べます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0099 MA 対応により削除。</p>
     * @param bilId 対象ビルID
     * @param context 共有オブジェクト格納オブジェクト
     * @return 存在する場合、true 存在しない場合、false
     */
//    private boolean isPowerfailGen(
//            String bilId,
//            BusinessComponentContext context) {
//
//        // 停電発生警報のビルIDを格納します。
//        HashSet genBilSet = new HashSet();
//
//
//        // コンテキストから警報電文を取得します。
//        EditMsgAlarmInfoBO msg
//            = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);
//        EditAlarmInfoList alarmList = msg.getEditAlarmInfoList();
//
//        // 停電警報発生ビルを検索します。
//        for (int i = 0; i < alarmList.size(); i++) {
//
//            AbstractEditAlarmInfoGroup edit = alarmList.get(i);
//            int hehu = edit.getHanteiHeHuFlg();   // 判定後発生・復旧フラグ
//            KeihouSbtCd sbt = edit.getAlarmInfoGroup().getKeihouSbtCd();  // 警報種別CD
//
//            if (hehu == HeHuFlgConstants.GENERATING && sbt.isPowerfail()) {
//                genBilSet.add(edit.getAlarmInfoGroup().getBillId().getValue());
//            }
//        }
//
//        // 停電警報発生ビルが存在しない場合:
//        if (genBilSet.isEmpty()) {
//            return false;
//        }
//
//        // 自ビルに停電警報が発生していた場合:
//        if (genBilSet.contains(bilId)) {
//            return true;
//        }
//
//
//        // 電力共有親ビルを取得します。
//        String parentBilId = null;
//
//        // コンテキストから電力共有ビル情報を取り出します。
//        MaskManageWorkAreaBO workArea
//            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);
//        ArrayList comElecList = workArea.getComElecBilInfo().getComElecBilInfoList();
//
//        for (int i = 0; i < comElecList.size(); i++) {
//            ComElecBilInfoGroupBO bilInfo = (ComElecBilInfoGroupBO)comElecList.get(i);
//
//            if (bilId.equals(bilInfo.getBilId())) {
//                parentBilId = bilInfo.getParentBilId();
//                break;   // 見つけたらもう探さない
//            }
//        }
//
//        // 電力共有親ビルが存在する かつ その親ビルに停電警報発生の場合:
//        if (parentBilId != null && genBilSet.contains(parentBilId)) {
//            return true;
//        }
//
//        // 停電警報発生ビルが親ビルでもなかった場合:
//        return false;
//    }

}

/*
 * $Log: PowerfailMaskDeterRestBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
