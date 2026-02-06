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
import jp.co.ntt_f.ops.common.constants.PowerfailWaitingJudgeFlagConstants;
// CW22-0210SI 追加行
import jp.co.ntt_f.ops.common.constants.TidenmatiFlgConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskPosFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.eis.node.items.KeihouSbtCd;
import jp.co.ntt_f.ops.message.eis.node.items.TidenMskFlg;
import jp.co.ntt_f.ops.message.eis.node.items.TikitansiSbtCd;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MaskManageMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditAlarmInfoList;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] ビルごとの停電マスク状態を取得するビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/11/28 CWK2-0116 MA 対応。</p>
 * <p>[履 歴] 2007/01/24 v2_2-08 変更。</p>
 * <p>[履 歴] 2007/04/03 CW22-0210SI 対応。</p>
 * <p>[履 歴] 2007/04/13 CW22-0210SI 対応。</p>
 * <p>Copyright(c) 2005, 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 * @author 2006/11/28 鈴木 加奈 CWK2-0116 MA 故障対応
 * @author 2007/01/24 小分校光浩 v2_2-08変更
 * @author 2007/04/03 松島 寿 CW22-0210SI 対応
 * @author 2007/04/13 松島 寿 CW22-0303SI 対応
 */
final class PowerfailMaskStatGetBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMaskStatGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "停電マスク状態取得処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(PowerfailMaskStatGetBC.class);

    /**
     * 電文中の停電マスク解除警報発生ビルIDです。
     */
    private HashSet cancelBilSet = new HashSet();

    /**
     * 電文中の停電マスク解除警報(エンジン警報)発生ビルIDです。
     */
    private HashSet cancelEngBilSet = new HashSet();

    // CWK2-0116 MA 追加開始
    /**
     * 電文中の停電マスク解除警報(通信異常)復旧件数です。
     */
    private int commTrblRestCnt = 0;
    // CWK2-0116 MA 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public PowerfailMaskStatGetBC(BusinessComponentContext context) {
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

        // 停電待ち判定フラグの定数です。
        final int notExec = PowerfailWaitingJudgeFlagConstants.NOT_EXEC;  // (待ち)"なし"

        // 停電マスク状態フラグの定数の定数です。
        final int flagOn = TidenMskPosFlgConstants.FLAG_ON;    // "マスク中"
        final int flagOff = TidenMskPosFlgConstants.FLAG_OFF;  // "マスクなし"

        // CW22-0210SI 追加行
        final int matiFlgOn = TidenmatiFlgConstants.FLG_WAITING; // "待ち中"


        // 停電マスク状態をDBから検索します。
        try {
            selectPowerfailMaskPos(context);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }


        // 電文中の、停電マスク解除警報発生のビルIDを取得します。
        getCancelGenBil(context);
        // 電文中の、停電警報発生/復旧のビルIDを取得します。
        HashSet powerfailBilSet = getPowerfailGenRestBil(context);

        // ワークエリアから、DBから取得した停電マスク状態リストを取り出します。
        MaskManageWorkAreaBO workArea
            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);
        ArrayList mskPosList = workArea.getMskPos().getTidenMskPosList();


        // 停電マスク状態をそれぞれ判定していきます。

        for (int statIndex = 0; statIndex < mskPosList.size(); statIndex++) {

            PowerfailMaskStatGroupBO mskPos
                = (PowerfailMaskStatGroupBO)mskPosList.get(statIndex);

            String bilId = mskPos.getBilId();                  // ビルID
            int tidenMskPosFlg = mskPos.getTidenMskPosFlg();   // 停電マスク状態フラグ

            // CW22-0210SI 追加開始
            int tidenMatiFlg = mskPos.getTidenmachiFlg();      // 停電待ちフラグ
            mskPos.setTidenmachiFlg2(tidenMatiFlg);            // 停電待ちフラグ2
            // CW22-0210SI 追加終了

            // このビルの電力共有親ビルを取得します。
            // v2_2-08 変更行
            //String comElecBilId = getComElecParentBilId(bilId, context);
            // このビルのエンジン共有親ビルを取得します。
            ArrayList comEngBilIdList = getComEngParentBilIdList(bilId, context);


            // (1) 停電マスク状態フラグが"マスク中"の場合:
            if (tidenMskPosFlg == flagOn) {

                // v2_2-08 変更開始
                if (MHH.isDebug()) {
                    MHH.debug("v2_2-08 電力共有ビルを検索する処理をスキップします(マスク中/" + statIndex + ")");
                }
                // 電文中に自ビル[削除：・電力共有親ビル]の停電マスク解除警報が存在する場合:
                //if (cancelBilSet.contains(bilId)
                //        || cancelBilSet.contains(comElecBilId)) {
                if (cancelBilSet.contains(bilId)) {
                // v2_2-08 変更終了

                    mskPos.setTidenmachiFlg(notExec);   // (待ち)"なし"
                    mskPos.setTidenMskPosFlg(flagOff);  // "マスクなし"
                    continue;  // 次のビルへ
                }
                // もしくは電文中にひとつでもエンジン共有親ビルの停電マスク解除警報が存在する場合:
                for (int bilIndex = 0; bilIndex < comEngBilIdList.size(); bilIndex++) {
                    String comEngBilId = (String)comEngBilIdList.get(bilIndex);
                    if (cancelEngBilSet.contains(comEngBilId)) {

                        mskPos.setTidenmachiFlg(notExec);   // (待ち)"なし"
                        mskPos.setTidenMskPosFlg(flagOff);  // "マスクなし"
                        break;  // 該当あればもう探さない
                    }
                }
                // いずれにも該当しない場合: フラグの編集はしません。


            // (2) 停電マスク状態フラグが"マスクなし"の場合で:
            } else if (tidenMskPosFlg == flagOff) {
                // v2_2-08 変更開始
                if (MHH.isDebug()) {
                    MHH.debug("v2_2-08 電力共有ビルの判断をスキップします(マスクなし/" + statIndex + ")");
                }
                // なおかつ電文中に自ビル[削除：もしくは電力共有親ビル]の停電発生/復旧警報が存在する場合:
                //if (powerfailBilSet.contains(bilId)
                //        || powerfailBilSet.contains(comElecBilId)) {
                if (powerfailBilSet.contains(bilId)) {
                // v2_2-08 変更終了

                    boolean cancelFlg = false;   // 解除警報存在フラグ

                    // v2_2-08 変更開始
                    if (MHH.isDebug()) {
                        MHH.debug("v2_2-08 電力共有ビルの判断をスキップします(マスクなし,停電発生/" + statIndex + ")");
                    }
                    // 電文中に自ビル[削除：・電力共有親ビル]の停電マスク解除警報が存在する場合:
                    //if (cancelBilSet.contains(bilId)
                    //        || cancelBilSet.contains(comElecBilId)) {
                    if (cancelBilSet.contains(bilId)) {
                    // v2_2-08 変更終了

                        mskPos.setTidenmachiFlg(notExec);   // (待ち)"なし"
                        mskPos.setTidenMskPosFlg(flagOff);  // "マスクなし"
                        cancelFlg = true;

                    // もしくは電文中にひとつでもエンジン共有親ビルの停電マスク解除警報が存在する場合:
                    } else {

                        for (int bilIndex = 0; bilIndex < comEngBilIdList.size(); bilIndex++) {
                            String comEngBilId = (String)comEngBilIdList.get(bilIndex);
                            if (cancelEngBilSet.contains(comEngBilId)) {

                                mskPos.setTidenmachiFlg(notExec);   // (待ち)"なし"
                                mskPos.setTidenMskPosFlg(flagOff);  // "マスクなし"
                                cancelFlg = true;
                                break;  // 該当あればもう探さない
                            }
                        }
                    }

                    // 電文中に解除警報が存在しない場合: 発生中警報Eを検索します。
                    if (!cancelFlg) {

                        // v2_2-08 変更開始
                        // CWK2-0116 MA 修正行
                        //if (isUdgenPowerfailCancel(bilId, comElecBilId, context)) {
                        //if (isUdgenPowerfailCancel(bilId, comElecBilId, context) || commTrblRestCnt > 0) {
                        if (MHH.isDebug()) {
                            MHH.debug("v2_2-08 発生中警報Enを検索するとき、関連ビルをたどりません(" + statIndex + ")");
                        }
                        if (isUdgenPowerfailCancel(bilId, null, context) || commTrblRestCnt > 0) {
                        // v2_2-08 変更終了
                            // 自ビル・上位ビルに停電解除警報が発生中の場合:
                            mskPos.setTidenmachiFlg(notExec);   // (待ち)"なし"
                            mskPos.setTidenMskPosFlg(flagOff);  // "マスクなし"
                        } else {
                            // 停電解除警報が発生中でない場合:
                            mskPos.setTidenmachiFlg(notExec);   // (待ち)"なし"
                            mskPos.setTidenMskPosFlg(flagOn);   // "マスク中"
                        }
                    }
                // CW22-0210SI 変更開始
                //}
                // 停電待ち状態が"待ち中"の場合
                } else if (tidenMatiFlg == matiFlgOn) {
                    // 電文中に自ビル[削除：・電力共有親ビル]の停電マスク解除警報が存在する場合:
                    if (cancelBilSet.contains(bilId)) {

                        mskPos.setTidenmachiFlg(notExec);   // (待ち)"なし"
                        mskPos.setTidenMskPosFlg(flagOff);  // "マスクなし"
                        continue;  // 次のビルへ
                    }
                    // もしくは電文中にひとつでもエンジン共有親ビルの停電マスク解除警報が存在する場合:
                    for (int bilIndex = 0; bilIndex < comEngBilIdList.size(); bilIndex++) {
                        String comEngBilId = (String)comEngBilIdList.get(bilIndex);
                        if (cancelEngBilSet.contains(comEngBilId)) {

                            mskPos.setTidenmachiFlg(notExec);   // (待ち)"なし"
                            mskPos.setTidenMskPosFlg(flagOff);  // "マスクなし"
                            break;  // 該当あればもう探さない
                        }
                    }

                    // CW22-0303SI 追加開始
                    if (isUdgenPowerfailCancel(bilId, null, context) || commTrblRestCnt > 0) {
                        // 自ビル・上位ビルに停電解除警報が発生中の場合:
                        mskPos.setTidenmachiFlg(notExec);   // (待ち)"なし"
                        mskPos.setTidenMskPosFlg(flagOff);  // "マスクなし"
                    }
                    // CW22-0303SI 追加終了
                    // いずれにも該当しない場合: フラグの編集はしません。
                }
                // CW22-0210SI 変更終了
                // 停電発生/復旧警報が存在しない場合: フラグの編集はしません。
            }

            // (3) 停電マスク状態フラグが"判断前"の場合: フラグの編集はしません。
        }

        if (MHH.isDebug()) {
            MHH.debug("判定後停電マスク状態ワーク: " + mskPosList.toString());
        }
    }

    /**
     * <p>[概 要] 停電マスク状態をDBから検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws SQLException ＤＢアクセスエラー発生時
     */
    private void selectPowerfailMaskPos(BusinessComponentContext context)
        throws SQLException {

        // コンテキストからビルIDリストを取り出します。
        ArrayList bilIdList = (ArrayList)context.get(MaskManageMsgKeyConstants.BIL_ID_LIST);

        if (MHH.isDebug()) {
            MHH.debug("停電マスク状態検索ビルID: " + bilIdList.toString());
        }


        // コンテキストからDB接続を取り出します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        ArrayList ret = new ArrayList();

        // リストが空の場合は検索しません。(万が一のエラー回避)
        if (!bilIdList.isEmpty()) {

            // ビルIDリストをパラメータにセットして、検索処理を実行します。
            SrchKeyListBO param = new SrchKeyListBO();
            param.setKeyList(bilIdList);

            AbstractSelectDAO mskPosSelDAO = new PowerfailMaskStatGetDAO();
            ret = (ArrayList)mskPosSelDAO.select(conn, param);
        }

        // ビル状態管理Eに該当ビルのレコードがない場合、あとでエラーになります。
        if (bilIdList.size() > ret.size()) {
            MHH.debug("!!!!! ビル状態管理Eにレコードがないビルがあるので、停電マスク状態が判定できません !!!!!");
        }

        if (MHH.isDebug()) {
            MHH.debug("判定前停電マスク状態ワーク: " + ret.toString());
        }

        // ワークエリアの停電マスク状態リストに検索結果をセットします。
        MaskManageWorkAreaBO workArea
            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);
        workArea.getMskPos().setTidenMskPosList(ret);
    }

    /**
     * <p>[概 要] 電文中の、停電マスク解除警報発生のビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    private void getCancelGenBil(BusinessComponentContext context) {

        // コンテキストから警報情報電文を取得します。
        EditMsgAlarmInfoBO msg =
            (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);
        EditAlarmInfoList alarmInfoList = msg.getEditAlarmInfoList();


        // 電文中の停電マスク解除警報発生のビルIDをすべて取得します。

        for (int i = 0; i < alarmInfoList.size(); i++) {

            AbstractEditAlarmInfoGroup edit = alarmInfoList.get(i);

            int hanteiHeHuFlg = edit.getHanteiHeHuFlg();                          // 判定後発生・復旧フラグ
            TidenMskFlg tidenMskFlg = edit.getAlarmInfoGroup().getTidenMskFlg();  // 停電マスクフラグ
            TikitansiSbtCd tiki = edit.getAlarmInfoGroup().getTikitansiSbtCd();   // 地気端子種別CD
            String bilId = edit.getAlarmInfoGroup().getBillId().getValue();       // ビルID
            // CWK2-0116 MA 追加行
            KeihouSbtCd keihouSbtCd = edit.getAlarmInfoGroup().getKeihouSbtCd();  // 警報種別CD

            // 停電マスクフラグ = "解除" かつ 判定後発生・復旧フラグ = "発生"の場合:
            if (tidenMskFlg.isRelease()
                    && hanteiHeHuFlg == HeHuFlgConstants.GENERATING) {

                cancelBilSet.add(bilId);

                // エンジン警報だった場合: 別セットにも保存します。
                if (tiki.isEngTrbl() || tiki.isEngWork()) {
                    cancelEngBilSet.add(bilId);
                }
            }
            // CWK2-0116 MA 追加開始
            // 停電マスクフラグ = "解除" かつ 判定後発生・復旧フラグ = "復旧"かつ警報種別CD = "通信異常"の場合
            if (tidenMskFlg.isRelease()
                    && hanteiHeHuFlg == HeHuFlgConstants.RESTORATION
                    && keihouSbtCd.isCommTrbl()) {
                commTrblRestCnt++;
            }
            // CWK2-0116 MA 追加終了
        }
        // 念のため
        cancelBilSet.remove(null);
        cancelEngBilSet.remove(null);

        if (MHH.isDebug()) {
            MHH.debug("停電マスク解除発生ビル: " + cancelBilSet.toString());
            MHH.debug("停電マスク解除エンジン警報発生ビル: " + cancelEngBilSet.toString());
        }
    }

    /**
     * <p>[概 要] 電文中の、停電警報発生/復旧のビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @return 停電警報発生/復旧のビルIDセット
     */
    private HashSet getPowerfailGenRestBil(BusinessComponentContext context) {

        // コンテキストから警報情報電文を取得します。
        EditMsgAlarmInfoBO msg =
            (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);
        EditAlarmInfoList alarmInfoList = msg.getEditAlarmInfoList();

        // 電文中の停電警報発生/復旧のビルIDをすべて取り出して、重複を省きます。
        HashSet bilIdSet = new HashSet();

        for (int i = 0; i < alarmInfoList.size(); i++) {
            AbstractEditAlarmInfoGroup edit = alarmInfoList.get(i);
            KeihouSbtCd keihouSbtCd = edit.getAlarmInfoGroup().getKeihouSbtCd();  // 警報種別CD
            int hanteiHeHuFlg = edit.getHanteiHeHuFlg();                          // 判定後発生・復旧フラグ

            // 警報種別CD = "停電" かつ 判定後発生・復旧フラグ = "発生""復旧"の場合:
            if (keihouSbtCd.isPowerfail()) {
                if (hanteiHeHuFlg == HeHuFlgConstants.GENERATING
                        || hanteiHeHuFlg == HeHuFlgConstants.RESTORATION) {

                    bilIdSet.add(edit.getAlarmInfoGroup().getBillId().getValue());
                }
            }
        }
        // 念のため
        bilIdSet.remove(null);

        if (MHH.isDebug()) {
            MHH.debug("停電警報発生/復旧ビル:  " + bilIdSet.toString());
        }

        return bilIdSet;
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

    /**
     * <p>[概 要] 発生中警報Eを検索して、停電解除警報が発生中かどうかを調べます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param thisBilId 対象ビルID
     * @param comElecBilId 電力共有親ビルID
     * @param context 共有オブジェクト格納オブジェクト
     * @return 発生中であればtrue, なければfalse
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private boolean isUdgenPowerfailCancel(
            String thisBilId,
            String comElecBilId,
            BusinessComponentContext context)
        throws BusinessComponentException {

        // コンテキストからDB接続を取り出します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // ワークエリアの項目から、検索用パラメータを作成します。(該当ない項目はnull)
        PowerfailRestAlarmSrchBilBO param = new PowerfailRestAlarmSrchBilBO();
        param.setThisBilId(thisBilId);        // 自ビルID
        param.setComElecBilId(comElecBilId);  // 電力共有親ビルID


        AbstractSelectDAO numSelDAO = new PowerfailRestAlarmNumGetDAO();
        ArrayList ret = new ArrayList();
        try {
            ret = (ArrayList)numSelDAO.select(conn, param);

        // 呼び出し元が煩雑になるので、ここでひろってしまいます。
        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        // 検索結果は発生件数になります。
        int alarmNum = ((Integer)ret.get(0)).intValue();

        // 発生件数があればtrueを返します。
        return (alarmNum > 0);
    }
}

/*
 * $Log: PowerfailMaskStatGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
