package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashSet;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskPosFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoMskFlg;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouSbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.TikitansiSbtCd;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditAlarmInfoList;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視装置ごとの警報マスク状態を取得するビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/01/24 v2_2-08 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 * @author 2007/01/24 小分校光浩 v2_2-08変更
 */
final class AlarmMaskStatGetBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AlarmMaskStatGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "警報マスク状態取得処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(AlarmMaskStatGetBC.class);

    /**
     * 電文中の警報マスク中断警報発生ビルIDです。
     */
    private HashSet suspendBilSet = new HashSet();

    /**
     * 電文中の警報マスク中断警報(停電警報)発生ビルIDです。
     */
    private HashSet suspendPowerfailBilSet = new HashSet();

    /**
     * 電文中の警報マスク中断警報(エンジン警報)発生ビルIDです。
     */
    private HashSet suspendEngBilSet = new HashSet();


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public AlarmMaskStatGetBC(BusinessComponentContext context) {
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

        // 警報マスク状態をDBから検索します。
        try {
            selectAlarmMaskStat(context);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        // 電文中の、警報マスク中断警報発生のビルIDを取得します。
        getSuspendGenBil(context);


        // コンテキストから、設定済みの警報マスク状態リストを取り出します。
        MaskManageWorkAreaBO workArea
            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);
        ArrayList statList = workArea.getMskPos().getKeihouMskPosList();

        // 電文中に警報マスク中断警報が発生していない場合: 処理なし
        if (suspendBilSet.isEmpty()) {
            MHH.debug("電文中に警報マスク中断警報はありません。");
            return;
        }


        // 警報マスク状態フラグが"マスク中"の装置が、中断になるかどうかを調べます。

        for (int statIndex = 0; statIndex < statList.size(); statIndex++) {

            AlarmMaskStatGroupBO statWork = (AlarmMaskStatGroupBO)statList.get(statIndex);
            int keihoMskPosFlg = statWork.getKeihoMskPosFlg();    // 警報マスク状態フラグ

            // "マスク中"の場合:
            if (keihoMskPosFlg == KeihoMskPosFlgConstants.FLG_MSK) {

                String workBilId = statWork.getBilId();   // ビルID

                // この監視装置が属するビルに中断警報が発生していれば:
                if (suspendBilSet.contains(workBilId)) {
                    // 警報マスク状態フラグは"中断中"とします。
                    statWork.setKeihoMskPosFlg(KeihoMskPosFlgConstants.FLG_SUSPEND);

                // 中断警報の発生が所属ビルではない場合:
                } else {
                    // v2_2-08 変更開始
                    if (MHH.isDebug()) {
                        MHH.debug("v2_2-08 電力共有ビルを検索する処理をスキップします("+statIndex+")");   
                    }
                    // このビルの電力共有親ビルを取得します。
//                    String comElecBilId = getComElecParentBilId(workBilId, context);
//                    // 電力共有親ビルが存在する かつ その親ビルが停電警報で中断発生の場合
//                    if (comElecBilId != null
//                            && suspendPowerfailBilSet.contains(comElecBilId)) {
//                        // 警報マスク状態フラグは"中断中"とします。
//                        statWork.setKeihoMskPosFlg(KeihoMskPosFlgConstants.FLG_SUSPEND);
//
//                    // 中断警報の発生が電力共有親ビルでもない場合:
//                    } else {
                    // v2_2-08 変更終了
                        // このビルのエンジン共有親ビルを取得します。
                        ArrayList comEngBilIdList
                            = getComEngParentBilIdList(workBilId, context);
                        // エンジン共有親ビルがひとつでもエンジン警報で中断発生の場合
                        for (int bilIndex = 0; bilIndex < comEngBilIdList.size(); bilIndex++) {
                            String comEngBilId = (String)comEngBilIdList.get(bilIndex);
                            if (suspendEngBilSet.contains(comEngBilId)) {
                                // 警報マスク状態フラグは"中断中"とします。
                                statWork.setKeihoMskPosFlg(KeihoMskPosFlgConstants.FLG_SUSPEND);
                                break;  // 該当あればもう探さない
                            }
                        }
                    // v2_2-08 変更行
//                    }
                }

                // いずれにも該当なければ、"マスク中"のままです。
            }
        }


        if (MHH.isDebug()) {
            MHH.debug("判定後警報マスク状態ワーク: " + statList.toString());
        }
    }

    /**
     * <p>[概 要] 警報マスク状態をDBから検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws SQLException ＤＢアクセスエラー発生時
     */
    private void selectAlarmMaskStat(BusinessComponentContext context)
        throws SQLException {

        // コンテキストから警報情報電文を取得します。
        EditMsgAlarmInfoBO msg =
            (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);
        EditAlarmInfoList alarmList = msg.getEditAlarmInfoList();

        // 電文中の監視装置IDをすべて(発生/復旧だけ)取り出して、重複を省きます。
        HashSet sotiIdSet = new HashSet();

        for (int i = 0; i < alarmList.size(); i++) {

            AbstractEditAlarmInfoGroup edit = alarmList.get(i);
            int hehu = edit.getHanteiHeHuFlg();        // 判定後発生・復旧フラグ

            if (hehu == HeHuFlgConstants.GENERATING
                    || hehu == HeHuFlgConstants.RESTORATION) {
                sotiIdSet.add(edit.getAlarmInfoGroup().getSotiId().getValue());
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("警報マスク状態検索監視装置ID: " + sotiIdSet.toString());
        }


        // コンテキストからDB接続を取り出します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        ArrayList ret = new ArrayList();

        // 監視装置がなかった場合は検索しません。(万が一のエラー回避)
        if (!sotiIdSet.isEmpty()) {

            // 監視装置IDリストをパラメータにセットして、検索処理を実行します。
            SrchKeyListBO param = new SrchKeyListBO();
            param.setKeyList(new ArrayList(sotiIdSet));

            AbstractSelectDAO flgGetDAO = new KeihoMaskPosFlgGetDAO();
            ret = (ArrayList)flgGetDAO.select(conn, param);
        }

        // 監視装置状態管理Eに該当監視装置のレコードがない場合、あとでエラーになります。
        if (sotiIdSet.size() > ret.size()) {
            MHH.debug("!!!!! 監視装置状態管理Eにレコードがない装置があるので、警報マスク状態が判定できません !!!!!");
        }

        if (MHH.isDebug()) {
            MHH.debug("判定前警報マスク状態ワーク: " + ret.toString());
        }

        // ワークエリアの警報マスク状態リストに検索結果をセットします。
        MaskManageWorkAreaBO workArea
            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);
        workArea.getMskPos().setKeihouMskPosList(ret);
    }

    /**
     * <p>[概 要] 電文中の、警報マスク中断警報発生のビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    private void getSuspendGenBil(BusinessComponentContext context) {

        // コンテキストから警報情報電文を取得します。
        EditMsgAlarmInfoBO msg =
            (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);
        EditAlarmInfoList alarmList = msg.getEditAlarmInfoList();


        // 電文中の警報マスク中断警報発生のビルIDをすべて取得します。

        for (int i = 0; i < alarmList.size(); i++) {

            AbstractEditAlarmInfoGroup edit = alarmList.get(i);

            int hanteiHeHuFlg = edit.getHanteiHeHuFlg();                          // 判定後発生・復旧フラグ
            KeihoMskFlg keihoMskFlg = edit.getAlarmInfoGroup().getKeihoMskFlg();  // 警報マスクフラグ
            KeihouSbtCd keihouSbtCd = edit.getAlarmInfoGroup().getKeihouSbtCd();  // 警報種別CD
            TikitansiSbtCd tiki = edit.getAlarmInfoGroup().getTikitansiSbtCd();   // 地気端子種別CD
            String bilId = edit.getAlarmInfoGroup().getBillId().getValue();       // ビルID

            // 警報マスクフラグ = "中断" かつ 判定後発生・復旧フラグ = "発生"の場合:
            if (keihoMskFlg.isSuspend()
                    && hanteiHeHuFlg == HeHuFlgConstants.GENERATING) {

                suspendBilSet.add(bilId);

                // 停電警報だった場合: 別セットにも保存します。
                if (keihouSbtCd.isPowerfail()) {
                    suspendPowerfailBilSet.add(bilId);
                }
                // エンジン警報だった場合: これも別セットに保存します。
                if (tiki.isEngTrbl() || tiki.isEngWork()) {
                    suspendEngBilSet.add(bilId);
                }
            }
        }

        // 念のため
        suspendBilSet.remove(null);
        suspendPowerfailBilSet.remove(null);
        suspendEngBilSet.remove(null);

        if (MHH.isDebug()) {
            MHH.debug("警報マスク中断発生ビル: " + suspendBilSet.toString());
            MHH.debug("警報マスク中断停電警報発生ビル: " + suspendPowerfailBilSet.toString());
            MHH.debug("警報マスク中断エンジン警報発生ビル: " + suspendEngBilSet.toString());
        }
    }

    /**
     * <p>[概 要] 電力共有親ビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bilId 対象ビルID
     * @param context 共有オブジェクト格納オブジェクト
     * @return 電力共有親ビルID(存在しない場合はnull)
     */
    private String getComElecParentBilId(
            String bilId,
            BusinessComponentContext context) {

        // 返値を格納します。
        String parentBilId = null;


        // コンテキストから電力共有情報を取り出します。
        MaskManageWorkAreaBO workArea
            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);
        ArrayList comElecList = workArea.getComElecBilInfo().getComElecBilInfoList();

        for (int i = 0; i < comElecList.size(); i++) {
            ComElecBilInfoGroupBO bilInfo = (ComElecBilInfoGroupBO)comElecList.get(i);

            if (bilId.equals(bilInfo.getBilId())) {
                parentBilId = bilInfo.getParentBilId();
                break;   // 見つけたらもう探さない
            }
        }

        return parentBilId;
    }

    /**
     * <p>[概 要] エンジン共有親ビルIDのリストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bilId 対象ビルID
     * @param context 共有オブジェクト格納オブジェクト
     * @return エンジン共有親ビルIDのリスト(存在しない場合は空のリスト)
     */
    private ArrayList getComEngParentBilIdList(
            String bilId,
            BusinessComponentContext context) {

        // 返値を格納します。
        ArrayList parentBilIdList = new ArrayList();


        // コンテキストからエンジン共有情報を取り出します。
        MaskManageWorkAreaBO workArea
            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);
        ArrayList comEngList = workArea.getComEngBilInfo().getComEngBilInfoList();

        for (int i = 0; i < comEngList.size(); i++) {
            ComEngBilInfoGroupBO bilInfo = (ComEngBilInfoGroupBO)comEngList.get(i);

            if (bilId.equals(bilInfo.getBilId())) {
                parentBilIdList = bilInfo.getParentBilIdList();
                break;   // 見つけたらもう探さない
            }
        }

        return parentBilIdList;
    }

}

/*
 * $Log: AlarmMaskStatGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
