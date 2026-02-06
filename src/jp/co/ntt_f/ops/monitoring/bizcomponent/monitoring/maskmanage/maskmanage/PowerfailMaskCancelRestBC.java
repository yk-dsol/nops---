package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.PowerfailWaitingJudgeFlagConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskPosFlgConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskcFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.message.eis.node.common.AbstractAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditAlarmInfoList;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 停電マスク解除復旧警報受信時の処理を行います。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2007/03/06 CW22-0075SI 新規。
 *            2007/04/03 CW22-0210SI 対応。</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/03/06 小西仁志 初版
 * @author 2007/04/03 松島 寿  CW22-0210SI 対応
 */
final class PowerfailMaskCancelRestBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMaskCancelRestBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "停電マスク解除復旧処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(PowerfailMaskCancelRestBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public PowerfailMaskCancelRestBC(BusinessComponentContext context) {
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

        // コンテキストから警報情報リストを取得します。
        EditMsgAlarmInfoBO msg
            = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);
        EditAlarmInfoList alarmList = msg.getEditAlarmInfoList();

        // コンテキストからDB接続を取り出します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // コンテキストから停電マスク解除警報復旧のビルIDセットを取り出します。
        HashSet cancelBilRestSet = (HashSet)context.get(PowerfailMaskJudgeBC.CANCEL_BIL_KEY);

        if (MHH.isDebug()) {
            MHH.debug("解除復旧ビル: " + cancelBilRestSet.toString());
        }

        // 処理対象ビルとその停電マスク状態を重複を省いて保持します。
        HashMap bilMap = new HashMap();

        //電文中の停電マスク解除警報発生ビルIDです。
        HashSet cancelBilSet = new HashSet();

        //電文中の停電警報発生ビルIDです。
        HashSet powerfailBilSet = new HashSet();

        // CW22-0210SI 追加開始
        // 停電警報マップ
        HashMap powerfailRestMap = new HashMap();

        //発生中警報Ｅｎの停電警報発生ビルIDです。
        // CW22-0210SI 削除行
        //HashSet powerfailEnBilSet = new HashSet();

        HashMap haKeihoMap = new HashMap();

        for (int alarmIndex = 0; alarmIndex < alarmList.size(); alarmIndex++) {

            AbstractEditAlarmInfoGroup edit = alarmList.get(alarmIndex);
            AbstractAlarmInfoGroup alarm = edit.getAlarmInfoGroup();
            String bilId = alarm.getBillId().getValue();  // 自ビルID

            if (edit.getHanteiHeHuFlg() == HeHuFlgConstants.RESTORATION
                    && alarm.getTidenMskFlg().isRelease()) {
            // 7.対象警報: "復旧" かつ 停電マスクフラグ = "解除"

                PowerfailMaskStatGroupBO maskStat = getMaskStat(bilId, context);

                // 7.1.停電待ち中のビルは処理対象にしません。
                if (maskStat.getTidenmachiFlg()
                        == PowerfailWaitingJudgeFlagConstants.NOT_EXEC) {
                    bilMap.put(bilId, maskStat);
                    setHaKeihoMap(bilId, edit.getHAKeihoId(), haKeihoMap);

                }
            } else if (edit.getHanteiHeHuFlg() == HeHuFlgConstants.GENERATING
                    && alarm.getTidenMskFlg().isRelease()) {
                //7.2.電文中の停電マスク解除警報発生取得

                cancelBilSet.add(bilId);
            }

            if (edit.getHanteiHeHuFlg() == HeHuFlgConstants.GENERATING
                    && alarm.getKeihouSbtCd().isPowerfail()) {
                //7.3.電文中の停電警報発生取得

                powerfailBilSet.add(bilId);
            }
            // CW22-0210SI 追加開始
            // 電文中の停電警報復旧を取得
            if (edit.getHanteiHeHuFlg() == HeHuFlgConstants.RESTORATION
                    && alarm.getKeihouSbtCd().isPowerfail()) {
                setHaKeihoMap(bilId, edit.getHAKeihoId(), powerfailRestMap);
            }
            // CW22-0210SI 追加終了
        } // 警報ループ おわり


        if (bilMap.isEmpty()) {
            MHH.debug("処理対象のビルはありません。");
            return;
        }

        Set bilSet = bilMap.keySet();
        Iterator it = bilSet.iterator();

        //7.4.発生中警報Ｅｎの停電警報発生取得
        // CW22-0210SI 削除行
        //powerfailEnBilSet.addAll(getPowerfailBillList(bilSet, conn));

            while (it.hasNext()) {

                String bilId = (String)it.next();

                // CW22-0210SI 変更開始
                //if (cancelBilSet.contains(bilId) || powerfailBilSet.contains(bilId)
                //        || powerfailEnBilSet.contains(bilId)) {
                //
                //    if (MHH.isDebug()) {
                //        MHH.debug("電文中のマスク解除発生警報:" + cancelBilSet.contains(bilId)
                //                + " 電文中の停電発生警報:" + powerfailBilSet.contains(bilId)
                //                + " 発生中警報Ｅｎの停電発生警報:" + powerfailEnBilSet.contains(bilId));
                //    }
                //
                //    continue;
                if (cancelBilSet.contains(bilId) || powerfailBilSet.contains(bilId)) {
                    //該当ビルの停電マスク解除警報発生か停電警報発生がある場合、処理しない
                    if (MHH.isDebug()) {
                        MHH.debug("電文中のマスク解除発生警報:" + cancelBilSet.contains(bilId)
                                + " 電文中の停電発生警報:" + powerfailBilSet.contains(bilId));
                    }

                    continue;
                }

                // 発生警報中の停電警報リスト取得
                ArrayList powerfailEnKeihoList = getPowerfailBillList(bilId, conn);
                // 電文中の停電警報(復旧)リスト取得
                ArrayList powerfailRestList = getHaKeihoList(bilId, powerfailRestMap);

                // 発生中の停電警報が有りで、電文中の停電警報(復旧)がない場合 処理しない
                if (powerfailEnKeihoList.size() > 0 && powerfailRestList.size() == 0) {
                    continue;
                }

                // 7.4 該当ビルの停電警報の発生を取得し、停電警報が1件でも存在した場合
                boolean isTeidenAri = false;
                if (powerfailEnKeihoList.size() > 0) {
                    // 7.4.1 発生中警報・警報ＩＤを元に以下の処理を繰り返す
                    for (int i = 0; i < powerfailEnKeihoList.size(); i++) {
                        boolean isHukkyu = false;
                        UdgenAlarmInfoBO row = (UdgenAlarmInfoBO)powerfailEnKeihoList.get(i);
                        for (int j = 0; j < powerfailRestList.size(); j++) {
                            //7.4.1.1.電文中の発生中警報IDを元に処理を行う
                            Long haKeihoId = (Long)powerfailRestList.get(j);

                            // 7.4.1.1.1 発生中警報・警報ＩＤと電文中・停電（復旧)・発生中警報ＩＤを比較し同じだった場合
                            if (row.getGenId() == haKeihoId.longValue()) {
                                isHukkyu = true;
                                if ((powerfailEnKeihoList.size() - 1) == i) {
                                    // 発生中警報Ｅｎの警報ＩＤがもうない場合 処理7.4.1に戻る
                                    break;
                                } else {
                                    // 存在した場合 処理7.4.1.1に戻る
                                    continue;
                                }
                            } else {
                                if ((powerfailRestList.size() - 1) == j) {
                                    // 電文中の発生中警報ＩＤがもうない場合 処理7.4.1に戻る
                                    if (!isHukkyu) {
                                        isTeidenAri = true;
                                    }
                                    break;
                                } else {
                                    // 存在した場合 処理7.4.1.1に戻る
                                    continue;
                                }
                            }
                        }
                    }
                }
                // 7.4.1 発生中警報と電文中・停電(復旧)が合致しない警報がある場合処理終了
                if (isTeidenAri) {
                    continue;
                }
                // CW22-0210SI 変更終了

                //7.5.発生中警報Ｅｎの停電マスク解除警報取得
                ArrayList maskKeihoList = getPowerfailMaskCancelBillList(bilId, conn);
                ArrayList haKeihoList = getHaKeihoList(bilId, haKeihoMap);

                if (maskKeihoList.size() == 0) {

                    if (MHH.isDebug()) {
                        MHH.debug("警報ＩＤ取得0件");
                    }

                    //7.6.1.警報ＩＤが取得できなかった場合
                    reflectPowerfailGen(bilId, conn, context);

                } else {
                    //7.6.2.1.取得した警報IDを元に処理を行う
                    for (int i = 0; i < maskKeihoList.size(); i++) {
                        boolean isKeihoAri = true;
                        UdgenAlarmInfoBO row = (UdgenAlarmInfoBO)maskKeihoList.get(i);

                        for (int j = 0; j < haKeihoList.size(); j++) {
                        //7.6.2.1.1.電文中の発生中警報IDを元に処理を行う
                            Long haKeihoId = (Long)haKeihoList.get(j);

                            if (row.getGenId() == haKeihoId.longValue()) {
                                if ((maskKeihoList.size() - 1) == i) {
                                //発生中警報Ｅｎの警報ＩＤがもうない場合
                                    reflectPowerfailGen(bilId, conn, context);
                                }
                                break;
                            } else {
                                if ((haKeihoList.size() - 1) == j) {
                                //電文中の発生中警報ＩＤがもうない場合
                                    isKeihoAri = false;
                                } else {
                                    continue;
                                }
                            }
                        }

                        if (!isKeihoAri) {
                            break;
                        }
                    }
                }
            }

        MHH.debug(FUNCTION_NAME + " 終了");
    }

    /**
     * <p>[概 要] 発生中警報Ｅｎから停電情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billId ビルID
     * @param conn DB接続
     * @return 発生中警報Ｅｎの停電警報発生ビルID
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    // CW22-0210SI 変更開始
//    private HashSet getPowerfailBillList(
//            Set bilSet, DBConnection conn) throws BusinessComponentException {
//
//        //発生中警報Ｅｎの停電警報発生ビルID
//        HashSet powerfailEnBilSet = new HashSet();
//
//        // 検索処理を実行します。発生中の件数があるビルだけが検索されます。
//        SrchKeyListBO param = new SrchKeyListBO();
//
//        // パラメータで指定されたビルのみを検索対象にする
//        param.getKeyList().addAll(bilSet);
//
//        try {
//            AbstractSelectDAO numGetDAO = new PowerfailUdgenNumGetDAO();
//            ArrayList ret = (ArrayList)numGetDAO.select(conn, param);
//            // 検索結果からビルIDだけを抜き出します。ない場合は空のリストになります。
//            for (int i = 0; i < ret.size(); i++) {
//                UdgenAlarmBilNumInfoBO bo = (UdgenAlarmBilNumInfoBO)ret.get(i);
//                powerfailEnBilSet.add(bo.getBillId());
//            }
//
//        } catch (SQLException sqlEx) {
//            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
//        }
//
//        return powerfailEnBilSet;
//    }
    private ArrayList getPowerfailBillList(
            String billId, DBConnection conn) throws BusinessComponentException {

        // 返値を格納します。
        ArrayList ret = new ArrayList();

        try {
            // パラメータBOを設定します。
            PowerfailStatBO param = new PowerfailStatBO();
            param.setBillId(billId);                   // ビルID

            AbstractSelectDAO getDAO = new PowerfailGetDAO();
            ret = (ArrayList)getDAO.select(conn, param);
        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }
        return ret;
    }
    // CW22-0210SI 変更終了

    /**
     * <p>[概 要] 発生中警報Ｅｎから停電マスク解除警報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billId ビルID
     * @param conn DB接続
     * @return 発生中警報Ｅｎの停電警報発生ビルID
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private ArrayList getPowerfailMaskCancelBillList(
            String billId, DBConnection conn) throws BusinessComponentException {

        // 返値を格納します。
        ArrayList ret = new ArrayList();

        try {
            // パラメータBOを設定します。
            PowerfailStatBO param = new PowerfailStatBO();
            param.setBillId(billId);                   // ビルID

            AbstractSelectDAO getDAO = new PowerfailMaskCancelGetDAO();
            ret = (ArrayList)getDAO.select(conn, param);
        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }
        return ret;
    }

    /**
     * <p>[概 要] 停電発生の更新を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billId ビルID
     * @param conn DB接続
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void  reflectPowerfailGen(
            String billId, DBConnection conn, BusinessComponentContext context)
    throws BusinessComponentException {

        int updCnt = 0;

        try {
            AbstractUpdateDAO reflectDAO = new PowerfailGenBefReflectDAO();
            // パラメータBOを設定します。
            PowerfailStatBO param = new PowerfailStatBO();
            param.setBillId(billId);                   // ビルID
            updCnt = reflectDAO.update(conn, param);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (MHH.isDebug()) {
            MHH.debug("ビルID:" + billId + " ビル状態管理Ｅｎ更新件数:" + updCnt);
        }

        // CW22-0210SI 削除開始
        ////ワークファイルの更新を行います。
        //PowerfailMaskStatGroupBO maskStat = getMaskStat(billId, context);
        //
        //maskStat.setTidenmachiFlg(TidenMskPosFlgConstants.FLAG_ON); //待ち中
        //maskStat.setTidenMskPosFlg(TidenMskcFlgConstants.FLG_GENERAL); //マスクなし
        // CW22-0210SI 削除終了
    }

    /**
     * <p>[概 要] 発生中警報ＩＤのハッシュマップを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bilId 自ビルID
     * @param haKeihoId 発生中警報ＩＤ
     * @param haKeihoMap 発生中警報ＩＤハッシュマップ
     */
    private void setHaKeihoMap(
            String bilId, long haKeihoId, HashMap haKeihoMap) {

        int i = 0;
        ArrayList keys = new ArrayList();

        //検索用キーセット,ビルＩＤと連番
        keys.add(0, bilId);
        keys.add(1, new Integer(i));

        //同じビルＩＤですでに登録されている場合は、連番と変えて登録する
        while (haKeihoMap.containsKey(keys)) {
            keys.clear();
            i++;
            keys.add(0, bilId);
            keys.add(1, new Integer(i));
        }
        haKeihoMap.put(keys, new Long(haKeihoId));
    }

    /**
     * <p>[概 要] 該当ビルの発生中警報ＩＤリストを返却します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bilId 自ビルID
     * @param haKeihoMap 発生中警報ＩＤハッシュマップ
     * @return haKeihoList 発生中警報ＩＤリスト
     */
    private ArrayList getHaKeihoList(
            String bilId, HashMap haKeihoMap) {

        // 返値を格納します。
        ArrayList haKeihoList = new ArrayList();

        int i = 0;
        ArrayList keys = new ArrayList();

        //検索用キーセット,ビルＩＤと連番
        keys.add(0, bilId);
        keys.add(1, new Integer(i));

        while (haKeihoMap.containsKey(keys)) {
            haKeihoList.add(haKeihoMap.get(keys));
            keys.clear();
            i++;
            keys.add(0, bilId);
            keys.add(1, new Integer(i));
        }

        return haKeihoList;
    }

    /**
     * <p>[概 要] ワークエリアから停電マスク情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bilId 自ビルID
     * @param context 共有オブジェクト格納オブジェクト
     * @return 停電マスク情報ワークグループ
     */
    private PowerfailMaskStatGroupBO getMaskStat(
            String bilId,
            BusinessComponentContext context) {

        // ワークエリアから停電マスク情報のリストを取り出します。
        MaskManageWorkAreaBO workArea
            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);
        ArrayList workList = workArea.getMskPos().getTidenMskPosList();


        // 停電マスク情報のリストからこのビルIDの停電マスク情報を取り出します。
        PowerfailMaskStatGroupBO maskStat = null;

        for (int i = 0; i < workList.size(); i++) {
            maskStat = (PowerfailMaskStatGroupBO)workList.get(i);  // 停電マスク情報
            String workBilId = maskStat.getBilId();

            if (workBilId.equals(bilId)) {
                break;    // 見つけたらもう探さない
            }
        }

        return maskStat;
    }

}

/*
 * $Log: PowerfailMaskCancelRestBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 * Revision 1.1  2007/03/09 11:19:45  h-konishi
 * CW22-0075SI修正
 *
 */
