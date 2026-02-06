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
import jp.co.ntt_f.ops.common.constants.EnsikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.HoudenFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.MessageKindConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.PowerfailWaitingJudgeFlagConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.TidenmatiFlgConstants;
import jp.co.ntt_f.ops.common.constants.YokukaiSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.YokusiSbtCdConstants;
// CW22-0302SI,0303SI 追加行
import jp.co.ntt_f.ops.common.constants.TidenMskPosFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO;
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
 * <p>[概 要] 停電マスク解除発生警報受信時の処理を行います。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/01/24 v2_2-08 変更。
 *            2007/04/03 CW22-0210SI 対応。
 *            2007/04/10 CW22-0302SI,0303SI,0304SI</p>
 *            2010/02/15 故障管理ID:000589 対応</p>
 *            2010/09/21 故障管理ID:0001112 対応</p>
 * <p>Copyright(c) 2005,2010 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 * @author 2007/01/24 小分校光浩 v2_2-08変更
 * @author 2007/04/03 松島 寿 CW22-0210SI 対応
 * @author 2007/04/10 松島 寿 CW22-0302SI,0303SI,0304SI 対応
 * @author 2010/02/15 方 頴慧 故障管理ID:000589 対応
 * @author 2010/09/21 方 頴慧 故障管理ID:0001112 対応
 */
final class PowerfailMaskCancelBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailMaskCancelBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "停電マスク解除発生処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(PowerfailMaskCancelBC.class);

    // 故障管理ID:0001112 追加開始
    /**
     * 待ち中警報解除コンテキスト格納用定義です。
     */
    private static final String WAITING_CANCEL = "WAITING_CANCEL";
    // 故障管理ID:0001112 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public PowerfailMaskCancelBC(BusinessComponentContext context) {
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

        // コンテキストから停電マスク解除警報発生のビルIDセットを取り出します。
        HashSet cancelBilSet = (HashSet)context.get(PowerfailMaskJudgeBC.CANCEL_BIL_KEY);

        if (MHH.isDebug()) {
            MHH.debug("解除発生ビル: " + cancelBilSet.toString());
        }

        // 1) 電文中の停電マスク解除警報のビルを、処理対象に追加していきます。

        // 処理対象ビルとその停電マスク状態を重複を省いて保持します。
        HashMap bilMap = new HashMap();

        // CW22-0303SI 追加開始
        // ビルが子ビルかどうかを保持します
        HashMap isChildMap = new HashMap();
        final Boolean parentFlg = new Boolean(false);
        final Boolean childFlg = new Boolean(true);
        // CW22-0303SI 追加終了

        // CW22-0302SI,0303SI,0304SI 削除開始
        // v2_2-01 変更開始
        //ArrayList keihoList = new ArrayList();
        //ArrayList cancelBilList = new ArrayList();
        // v2_2-01 変更終了
        // CW22-0302SI,0303SI,0304SI 削除終了

        for (int alarmIndex = 0; alarmIndex < alarmList.size(); alarmIndex++) {

            AbstractEditAlarmInfoGroup edit = alarmList.get(alarmIndex);
            AbstractAlarmInfoGroup alarm = edit.getAlarmInfoGroup();

            // 対象警報: "発生" かつ 停電マスクフラグ = "解除"
            if (edit.getHanteiHeHuFlg() == HeHuFlgConstants.GENERATING
                    && alarm.getTidenMskFlg().isRelease()) {

                String bilId = alarm.getBillId().getValue();  // 自ビルID

                // ワークからこのビルの停電マスク情報を取得します。
                PowerfailMaskStatGroupBO maskStat = getMaskStat(bilId, context);

                // CW22-0302SI,0303SI 変更開始
                //// 停電待ち中のビルは処理しません。
                //// CW22-0210SI 変更開始
                ////if (maskStat.getTidenmachiFlg()
                ////        == PowerfailWaitingJudgeFlagConstants.NOT_EXEC) {
                //if (maskStat.getTidenmachiFlg()
                //        == PowerfailWaitingJudgeFlagConstants.NOT_EXEC
                //        && maskStat.getTidenmachiFlg2()
                //        == PowerfailWaitingJudgeFlagConstants.NOT_EXEC) {
                //    // CW22-0210SI 変更終了
                //
                //    bilMap.put(bilId, maskStat);
                //// CW22-0210SI 変更開始
                ////}
                //// v2_2-01 変更開始
                ////else if (maskStat.getTidenmachiFlg()
                ////        == PowerfailWaitingJudgeFlagConstants.EXEC) {
                //} else if (maskStat.getTidenmachiFlg()
                //        == PowerfailWaitingJudgeFlagConstants.EXEC
                //        || (maskStat.getTidenmachiFlg()
                //                == PowerfailWaitingJudgeFlagConstants.NOT_EXEC
                //                && maskStat.getTidenmachiFlg2()
                //                == PowerfailWaitingJudgeFlagConstants.EXEC)) {
                //    // CW22-0210SI 変更終了
                //
                //    // CW22-0210SI 追加開始
                //    // 2つ目以降の警報は上の処理を行う
                //    maskStat.setTidenmachiFlg2(PowerfailWaitingJudgeFlagConstants.NOT_EXEC);
                //    // CW22-0210SI 追加終了
                //
                //    // 6.1.1　停電マスク状態を解除する
                //    cancelTidenMsk(conn, edit, context);
                //    // 後でビル単位で6.1.2処理を行うために、リスト追加
                //    cancelBilList.add(bilId);
                //}
                // v2_2-01 変更終了

                // 影響を与える子ビルが存在する場合、処理対象に追加していきます。
                //  -> 子ビルの停電マスク状態は親ビルと同じになります。

                // 該当ビルの情報を処理リストに登録する
                bilMap.put(bilId, maskStat);
                isChildMap.put(bilId, parentFlg);
                // CW22-0302SI,0303SI 変更終了

                // 子ビルIDを一時的に保持します。
                ArrayList childBilList;

                // v2_2-08 変更開始
                if (MHH.isDebug()) {
                    MHH.debug("v2_2-08 電力共有ビルの追加処理をスキップします");
                }
//                // 電力共有子ビルを追加します。
//                childBilList = getComElecChildBilId(bilId, context);
//                for (int i = 0; i < childBilList.size(); i++) {
//                    String childBilId = (String)childBilList.get(i);
//                    // 電文中に解除警報があるビルは自ビルとして処理するため、ここでは対象外になります。
//                    if (!cancelBilSet.contains(childBilId)) {
//                        bilMap.put(childBilId, maskStat);
//                    }
//                }
                // v2_2-08 変更終了

                // "エンジン故障""エンジン運転"警報の場合のみ、エンジン共有子ビルを追加します。
                if (alarm.getTikitansiSbtCd().isEngTrbl()
                        || alarm.getTikitansiSbtCd().isEngWork()) {
                    childBilList = getComEngChildBilId(bilId, context);
                    for (int i = 0; i < childBilList.size(); i++) {
                        String childBilId = (String)childBilList.get(i);
                        // 電文中に解除警報があるビルは自ビルとして処理するため、ここでは対象外になります。
                        if (!cancelBilSet.contains(childBilId)) {
                            bilMap.put(childBilId, maskStat);
                            isChildMap.put(childBilId, childFlg);
                        }
                    }
                }
                // 装置共有子ビルを追加します。
                childBilList = getComEquipChildBilId(context);
                for (int i = 0; i < childBilList.size(); i++) {
                    String childBilId = (String)childBilList.get(i);
                    // 電文中に解除警報があるビルは自ビルとして処理するため、ここでは対象外になります。
                    if (!cancelBilSet.contains(childBilId)) {
                        bilMap.put(childBilId, maskStat);
                        isChildMap.put(childBilId, childFlg);
                    }
                }
            }
        } // 警報ループ おわり

        // CW22-0302SI,0303SI 削除開始
        //// v2_2-01 変更開始
        //// 6.1.2 発生中警報テーブルから停電マスク中フラグを取得する
        //if (!cancelBilList.isEmpty()) {
        //    SrchKeyListBO param2 = new SrchKeyListBO();
        //    param2.setKeyList(cancelBilList);
        //
        //    PowerfailMaskCancelDeterAlarmGetDAO dao = new PowerfailMaskCancelDeterAlarmGetDAO();
        //    ArrayList ret;
        //    try {
        //        ret = (ArrayList)dao.select(conn, param2);
        //    } catch (SQLException sqlEx) {
        //        throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        //    }
        //
        //
        //    for (int i = 0; i < ret.size(); i++) {
        //        UdgenAlarmInfoBO udgen = (UdgenAlarmInfoBO)ret.get(i);
        //        // 6.1.2.1.1 フラグ状態変更通知情報ワークを編集します。
        //        editFlagChgWork(udgen, context);
        //        // 6.1.2.1.2 複合フラグ判定情報ワークを編集します。
        //        editMultiFlagWork(udgen, context);
        //        // 6.1.2.1.3 抑止解除種別コードが「停電抑止」の場合、抑止解除種別コードに０を設定する
        //        updateMultiFlagWork(udgen, context);
        //        // 6.1.2.1.4 該当ビルの発生警報IDを待避する
        //        editConfirmWork(udgen, context);
        //        // 発生の警報の場合、警報IDをリストに追加します。
        //        // (E_KEIHOから取得するので必ず発生警報です)
        //        keihoList.add(new Long(udgen.getGenId()));
        //    }
        //
        //}
        //
        //// 6.1.2.1.4 (2)(AI)停電待ちを解除します。
        //if (!keihoList.isEmpty()) {
        //    // 停電待ち警報の警報IDをパラメータにセットします。
        //    SrchKeyListBO paramKeihoId = new SrchKeyListBO();
        //    paramKeihoId.setKeyList(keihoList);
        //
        //    AbstractDeleteDAO deleteDAO = new PowerfailWaitingDeleteDAO();
        //    try {
        //        // 待ちタイマ中警報管理Eから対象警報を削除します。
        //        // パラメータは先に取得したすべての警報IDです。
        //        int delCnt = deleteDAO.delete(conn, paramKeihoId);
        //        MHH.debug("6.1.2.1.4 待ちタイマ中警報管理E: " + delCnt + "件削除しました。");
        //
        //    } catch (SQLException sqlEx) {
        //        throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        //    }
        //}
        //// v2_2-01 変更終了
        //
        //if (bilMap.isEmpty()) {
        //    MHH.debug("処理対象のビルはありません。(すべて停電待ち中)");
        //    return;
        //}
        //
        //if (MHH.isDebug()) {
        //    MHH.debug("待ちなしビルと子ビル: " + bilMap.toString());
        //}
        // CW22-0302SI,0303SI 削除終了

        // CW22-0302SI,0303SI,0304SI 変更開始
        // 処理リスト数分、以下の処理を行う
        Set bilSet = bilMap.keySet();
        Iterator it = bilSet.iterator();

        try {
            while (it.hasNext()) {
                String bilId = (String)it.next();
                PowerfailMaskStatGroupBO maskStat
                    = (PowerfailMaskStatGroupBO)bilMap.get(bilId);

                if (MHH.isDebug()) {
                    MHH.debug("処理対象ビルID: " + bilId);
                }

                // 復電待ちタイマ日時を取得する

                // 停電マスク状態フラグ、停電待ち状態フラグを取得する
                ArrayList bilStatGetBilList = new ArrayList();
                ArrayList bilStatList = new ArrayList();

                SrchKeyListBO bilStatGetParam = new SrchKeyListBO();

                bilStatGetBilList.add(bilId);
                bilStatGetParam.setKeyList(bilStatGetBilList);

                AbstractSelectDAO bilStatGetDao = new PowerfailMaskStatGetDAO();
                bilStatList = (ArrayList)bilStatGetDao.select(conn, bilStatGetParam);

                if (MHH.isDebug()) {
                    MHH.debug("ビル状態: " + bilStatList.toString());
                }

                PowerfailMaskStatGroupBO bilStat = (PowerfailMaskStatGroupBO)bilStatList.get(0);

                // 停電マスク状態フラグが「マスク中」の場合、以下の処理を行う
                if (bilStat.getTidenMskPosFlg() == TidenMskPosFlgConstants.FLAG_ON) {

                    // 2) 処理対象ビルの停電解除状態をビル状態管理Eに反映します。

                    // 実際に停電マスク解除の処理をしたビルIDを格納します。
                    ArrayList bilList = new ArrayList();

                    //Set bilSet = bilMap.keySet();
                    //Iterator it = bilSet.iterator();

                    //try {
                        //while (it.hasNext()) {

                        //    String bilId = (String)it.next();
                        //    PowerfailMaskStatGroupBO maskStat
                        //        = (PowerfailMaskStatGroupBO)bilMap.get(bilId);

                    // パラメータBOを設定します。
                    PowerfailStatBO param = new PowerfailStatBO();

                    param.setBillId(bilId);    // ビルID
                    param.setTidenmskPosFlg(maskStat.getTidenMskPosFlg());  // 停電マスク状態フラグ

                    AbstractUpdateDAO dao = new PowerfailCancelReflectDAO();
                    int updCnt = dao.update(conn, param);

                    if (MHH.isDebug()) {
                        MHH.debug("ビル状態管理E: " + updCnt + "件更新しました。");
                    }

                    // 更新したビル(=マスク中だったビル)を保管しておきます。
                    if (updCnt > 0) {
                        bilList.add(bilId);
                    }

                        //}

                    //} catch (SQLException sqlEx) {
                    //    throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
                    //}

                    //if (bilList.isEmpty()) {
                    //    MHH.debug("処理対象のビルはありません。(すべて停電マスクなし)");
                    //    return;
                    //}

                    //if (MHH.isDebug()) {
                    //    MHH.debug("マスク中ビル: " + bilList.toString());
                    //}

                    // 3) 停電マスク中の抑止対象警報を取得して、"マスクなし"に状態変化させます。

                    //SrchKeyListBO param = new SrchKeyListBO();
                    //param.setKeyList(bilList);
                    SrchKeyListBO getParam = new SrchKeyListBO();
                    getParam.setKeyList(bilList);

                    //PowerfailMaskDeterAlarmGetDAO dao = new PowerfailMaskDeterAlarmGetDAO();
                    PowerfailMaskDeterAlarmGetDAO getDao = new PowerfailMaskDeterAlarmGetDAO();
                    ArrayList ret;
                    //try {
                        //ret = (ArrayList)dao.select(conn, param);
                    ret = (ArrayList)getDao.select(conn, getParam);

                    //} catch (SQLException sqlEx) {
                    //    throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
                    //}

                    if (MHH.isDebug()) {
                        MHH.debug("マスク中.停電抑止対象警報: " + ret.toString());
                    }

                    for (int i = 0; i < ret.size(); i++) {
                        UdgenAlarmInfoBO udgen = (UdgenAlarmInfoBO)ret.get(i);
                        // フラグ状態変更通知情報ワークを編集します。
                        editFlagChgWork(udgen, context);
                        // 複合フラグ判定情報ワークを編集します。
                        editMultiFlagWork(udgen, context);
                    }
                // 停電マスクフラグが「マスクなし」待ちフラグが「待ち中」の場合、以下の処理を行う。
                } else if (bilStat.getTidenMskPosFlg() == TidenMskPosFlgConstants.FLAG_OFF
                        && bilStat.getTidenmachiFlg() == TidenmatiFlgConstants.FLG_WAITING) {

                    // 停電待ちの解除をビル状態管理テーブルに更新する
                    // 子ビルの場合は更新しない
                    if (parentFlg.equals(isChildMap.get(bilId))) {
                        cancelTidenMsk(conn, bilId, context);
                    }

                    // 停電マスク中の抑止対象存在チェックをする
                    SrchKeyListBO param = new SrchKeyListBO();
                    ArrayList bilList = new ArrayList();
                    bilList.add(bilId);
                    param.setKeyList(bilList);
                    // 故障管理ID:0001112 修正開始
                    //AbstractSelectDAO dao = new PowerfailWaitingAlarmGetDAO();
                    AbstractSelectDAO dao = new PowerfailWaitingAlarmCancelGetDAO();
                    // 故障管理ID:0001112 修正終了
                    ArrayList ret;
                    ret = (ArrayList)dao.select(conn, param);

                    if (MHH.isDebug()) {
                        MHH.debug("マスクなし.停電抑止対象警報: " + ret.toString());
                    }

                    // 該当データが存在する場合
                    if (ret.size() > 0) {
                        ArrayList keihoList = new ArrayList();
                        for (int i = 0; i < ret.size(); i++) {
                            UdgenAlarmInfoBO udgen = (UdgenAlarmInfoBO)ret.get(i);
                            // フラグ状態変更通知情報編集処理を行う
                            editFlagChgWorkKeihor(udgen, context);
                            // 複合フラグ判定情報ワークを編集します。
                            //editMultiFlagWork(udgen, context);
                            // 故障管理ID:000589 修正開始
                            // 複合フラグ判定情報ワークを編集します。
                            editMultiFlagUptWork(udgen, context);
                            // 故障管理ID:000589 修正終了

                            keihoList.add(new Long(udgen.getGenId()));
                        }

                        // 該当ビルの停電待ちを解除する
                        // 停電待ち警報の警報IDをパラメータにセットします。
                        SrchKeyListBO paramKeihoId = new SrchKeyListBO();
                        paramKeihoId.setKeyList(keihoList);

                        AbstractDeleteDAO deleteDAO = new PowerfailWaitingDeleteDAO();
                        // 待ちタイマ中警報管理Eから対象警報を削除します。
                        // パラメータは先に取得したすべての警報IDです。
                        int delCnt = deleteDAO.delete(conn, paramKeihoId);
                        if (MHH.isDebug()) {
                            MHH.debug("待ちタイマ中警報管理E: " + delCnt + "件削除しました。");
                        }
                    }
                }
//                // 停電マスクフラグが「マスクなし」待ちフラグが「待ちなし」の場合、以下の処理を行う。
//                } else if (bilStat.getTidenMskPosFlg() == TidenMskPosFlgConstants.FLAG_OFF
//                        && bilStat.getTidenmachiFlg() == TidenmatiFlgConstants.FLG_NOT_WAIT) {
//                    // 停電待ちの解除をビル状態管理テーブルに更新する
//                    cancelTidenMsk(conn, bilId, context);
//
//                    // 停電マスク中の抑止対象存在チェックをする
//                    SrchKeyListBO param = new SrchKeyListBO();
//                    ArrayList bilList = new ArrayList();
//                    bilList.add(bilId);
//                    param.setKeyList(bilList);
//
//                    PowerfailMaskCancelDeterAlarmGetDAO dao = new PowerfailMaskCancelDeterAlarmGetDAO();
//                    ArrayList ret;
//                    ret = (ArrayList)dao.select(conn, param);
//
//                    if (MHH.isDebug()) {
//                        MHH.debug("マスクなし.停電抑止対象警報: " + ret.toString());
//                    }
//
//                    // フラグ状態変更通知情報編集処理を行う
//                    for (int i = 0; i < ret.size(); i++) {
//                        UdgenAlarmInfoBO udgen = (UdgenAlarmInfoBO)ret.get(i);
//                        // フラグ状態変更通知情報編集処理を行う
//                        editFlagChgWork(udgen, context);
//                        // 複合フラグ判定情報ワークを編集します。
//                        editMultiFlagWork(udgen, context);
//                    }
//                }
            }
        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 終了");
        }
        // CW22-0302SI,0303SI,0304SI 変更終了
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

    /**
     * <p>[概 要] 電力共有子ビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bilId 自ビルID
     * @param context 共有オブジェクト格納オブジェクト
     * @return 電力共有子ビルのリスト
     */
    private ArrayList getComElecChildBilId(
            String bilId,
            BusinessComponentContext context) {

        // 取得した子ビルIDを格納します。
        ArrayList childBilList = new ArrayList();


        // ワークエリアから電力共有ビル情報のリストを取り出します。
        MaskManageWorkAreaBO workArea
            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);
        ArrayList workList = workArea.getComElecBilInfo().getComElecBilInfoList();

        // ワークの子ビル情報リストを格納します。存在しない場合は空です。
        ArrayList workChildList = new ArrayList();

        for (int i = 0; i < workList.size(); i++) {

            ComElecBilInfoGroupBO comElec = (ComElecBilInfoGroupBO)workList.get(i);
            String workBilId = comElec.getBilId();

            // 同じビルIDがあれば、子ビル情報リストを取り出します。
            if (workBilId.equals(bilId)) {
                workChildList = comElec.getChildBilInfoList();
                break;    // 見つけたらもう探さない
            }
        }

        // 子ビル情報リストから子ビルIDを取得します。存在しない場合は空です。
        for (int i = 0; i < workChildList.size(); i++) {

            ComElecChildBilInfoGroupBO elecChild
                = (ComElecChildBilInfoGroupBO)workChildList.get(i);
            childBilList.add(elecChild.getChildBilId());
        }

        return childBilList;
    }

    /**
     * <p>[概 要] エンジン共有子ビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bilId 自ビルID
     * @param context 共有オブジェクト格納オブジェクト
     * @return エンジン共有子ビルのリスト
     */
    private ArrayList getComEngChildBilId(
            String bilId,
            BusinessComponentContext context) {

        // 取得した子ビルIDを格納します。
        ArrayList childBilList = new ArrayList();


        // ワークエリアからエンジン共有ビル情報のリストを取り出します。
        MaskManageWorkAreaBO workArea
            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);
        ArrayList workList = workArea.getComEngBilInfo().getComEngBilInfoList();

        // ワークの子ビル情報リストを格納します。存在しない場合は空です。
        ArrayList workChildList = new ArrayList();

        for (int i = 0; i < workList.size(); i++) {

            ComEngBilInfoGroupBO comEng = (ComEngBilInfoGroupBO)workList.get(i);
            String workBilId = comEng.getBilId();

            // 同じビルIDがあれば、子ビル情報リストを取り出します。
            if (workBilId.equals(bilId)) {
                workChildList = comEng.getChildBilInfoList();
                break;    // 見つけたらもう探さない
            }
        }

        // 子ビル情報リストから子ビルIDを取得します。存在しない場合は空です。
        for (int i = 0; i < workChildList.size(); i++) {

            ComEngChildBilInfoGroupBO engChild
                = (ComEngChildBilInfoGroupBO)workChildList.get(i);
            childBilList.add(engChild.getChildBilId());
        }

        return childBilList;
    }

    /**
     * <p>[概 要] 装置共有子ビルを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @return 装置共有子ビルのリスト
     */
    private ArrayList getComEquipChildBilId(BusinessComponentContext context) {

        // 取得した子ビルIDを格納します。
        //  -> ワークは装置単位なので、ビルIDの重複を省きます。
        HashSet childBilSet = new HashSet();


        // ワークエリアから下位方向装置共有情報のリストを取り出します。
        MaskManageWorkAreaBO workArea
            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);
        ArrayList workList = workArea.getLowerSotiInfo().getLowerEquipInfoList();

        for (int i = 0; i < workList.size(); i++) {
            LowerComEquipInfoGroupBO lower = (LowerComEquipInfoGroupBO)workList.get(i);
            // 装置共有子ビルは、ワーク内のすべてのビルが対象になります。
            childBilSet.add(lower.getChildBilId());
        }

        // リストにして返します。存在しない場合は空です。
        return new ArrayList(childBilSet);
    }

    /**
     * <p>[概 要] 停電マスクの解除をビル状態管理Eに反映します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param maskStat 停電マスク状態ワーク
     * @param conn DB接続
     * @return DB更新件数
     * @throws SQLException DBアクセスエラーが発生した場合
     */
    private int reflectCancelStat(
            PowerfailMaskStatGroupBO maskStat,
            DBConnection conn) throws SQLException {

        // 返値を格納します。
        int updCnt = 0;

        // パラメータBOを設定します。
        PowerfailStatBO param = new PowerfailStatBO();
        param.setBillId(maskStat.getBilId());                   // ビルID
        param.setTidenmskPosFlg(maskStat.getTidenMskPosFlg());  // 停電マスク状態フラグ

        AbstractUpdateDAO dao = new PowerfailCancelReflectDAO();
        updCnt = dao.update(conn, param);


        return updCnt;
    }

    /**
     * <p>[概 要] フラグ状態変更通知情報編集処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param udgen 発生中警報E検索結果(1レコード)
     * @param context 共有オブジェクト格納オブジェクト
     */
    private void editFlagChgWork(
            UdgenAlarmInfoBO udgen,
            BusinessComponentContext context) {

        // ワークエリアからフラグ状態変更通知情報のリストを取り出します。
        MaskManageWorkAreaBO workArea
            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);
        ArrayList flgChgList
            = workArea.getFlgPosChgNoticeInfo().getFlgPosChgNoticeInfoList();

        // 検索結果からキーとする値を取り出します。
        long genId = udgen.getGenId();               // 発生警報ID
        long recvId = NullValueConstants.LONG_NULL;  // 復旧警報ID = NULL
        int hehuFlg = HeHuFlgConstants.GENERATING;   // 発生・復旧フラグ = "発生"

        // これらがフラグ状態変更通知情報に存在するかをチェックします。
        int existCnt = 0;    // 存在件数確認用
        for (int workIndex = 0; workIndex < flgChgList.size(); workIndex++) {

            FlagStatChgInfoGroupBO flgChg
                = (FlagStatChgInfoGroupBO)flgChgList.get(workIndex);
            if (genId == flgChg.getGenId()
                    && recvId == flgChg.getRecvId()
                    && hehuFlg == flgChg.getHehuFlg()) {
                // 存在する場合: 停電マスク中フラグを更新します。
                flgChg.setTidenMskcFlg(TidenMskcFlgConstants.FLG_GENERAL);  // "マスクなし"
                existCnt++;
            }
        }
        // 存在しない場合: 取得値をもとに新しく作成します。
        if (existCnt == 0) {
            FlagStatChgInfoGroupBO newFlgChg = new FlagStatChgInfoGroupBO();
            newFlgChg.setGenId(genId);                               // 発生警報ID
            newFlgChg.setHehuFlg(HeHuFlgConstants.GENERATING);       // 発生・復旧フラグ
            newFlgChg.setSotiId(udgen.getSotiId());                  // 監視装置ID
            newFlgChg.setSisnkaiCd(udgen.getSisnkaiCd());            // 設備資産管理会社CD
            newFlgChg.setKeihouCd(udgen.getKeihouCd());              // 警報内容CD
            newFlgChg.setKeihouSbtCd(udgen.getKeihouSbtCd());        // 警報種別CD
            newFlgChg.setKeihoSibtCd(udgen.getKeihoSibtCd());        // 警報識別CD
            newFlgChg.setKeihoSistCd(udgen.getKeihoSistCd());        // 警報識別詳細CD
            newFlgChg.setTikitansiSbtCd(udgen.getTikitansiSbtCd());  // 地気端子種別CD
            newFlgChg.setTidenMskcFlg(TidenMskcFlgConstants.FLG_GENERAL);  // 停電マスク中フラグ = "マスクなし"
            newFlgChg.setSinsetuFlg(udgen.getSinsetuFlg());          // 新設試験中モードフラグ
            newFlgChg.setMsgKind(MessageKindConstants.STATUS_CHG);   // 電文種別 = "状態変化"
            newFlgChg.setSitenCd(udgen.getSitenCd());                // ブロック支店CD
            newFlgChg.setEigyoCd(udgen.getEigyoCd());                // 県域支店CD
            newFlgChg.setScCd(udgen.getScCd());                      // サービスセンタCD
            newFlgChg.setBilId(udgen.getBillId());                   // ビルID
            // ワークエリアのリストに追加します。
            flgChgList.add(newFlgChg);
        }
    }

    /**
     * <p>[概 要] 警報履歴用フラグ状態変更通知情報編集処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CW22-0304SI 追加。</p>
     * @param udgen 発生中警報E検索結果(1レコード)
     * @param context 共有オブジェクト格納オブジェクト
     */
    private void editFlagChgWorkKeihor(
            UdgenAlarmInfoBO udgen,
            BusinessComponentContext context) {

        // ワークエリアからフラグ状態変更通知情報のリストを取り出します。
        MaskManageWorkAreaBO workArea
            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);
        ArrayList flgChgList
            = workArea.getFlgPosChgNoticeInfo().getFlgPosChgNoticeInfoList();

        // 検索結果からキーとする値を取り出します。
        long genId = udgen.getGenId();      // 発生警報ID
        long recvId = udgen.getRecvId();    // 復旧警報ID
        int hehuFlg = udgen.getHehuFlg();   // 発生・復旧フラグ

        // これらがフラグ状態変更通知情報に存在するかをチェックします。
        int existCnt = 0;    // 存在件数確認用
        for (int workIndex = 0; workIndex < flgChgList.size(); workIndex++) {

            FlagStatChgInfoGroupBO flgChg
                = (FlagStatChgInfoGroupBO)flgChgList.get(workIndex);
            if (genId == flgChg.getGenId()
                    && recvId == flgChg.getRecvId()
                    && hehuFlg == flgChg.getHehuFlg()) {
                // 存在する場合: 停電マスク中フラグを更新します。
                flgChg.setTidenMskcFlg(TidenMskcFlgConstants.FLG_GENERAL);  // "マスクなし"
                existCnt++;
            }
        }
        // 存在しない場合: 取得値をもとに新しく作成します。
        if (existCnt == 0) {
            FlagStatChgInfoGroupBO newFlgChg = new FlagStatChgInfoGroupBO();
            newFlgChg.setGenId(genId);                               // 発生警報ID
            newFlgChg.setRecvId(recvId);                             // 復旧警報ID
            newFlgChg.setHehuFlg(hehuFlg);                           // 発生・復旧フラグ
            newFlgChg.setSotiId(udgen.getSotiId());                  // 監視装置ID
            newFlgChg.setSisnkaiCd(udgen.getSisnkaiCd());            // 設備資産管理会社CD
            newFlgChg.setKeihouCd(udgen.getKeihouCd());              // 警報内容CD
            newFlgChg.setKeihouSbtCd(udgen.getKeihouSbtCd());        // 警報種別CD
            newFlgChg.setKeihoSibtCd(udgen.getKeihoSibtCd());        // 警報識別CD
            newFlgChg.setKeihoSistCd(udgen.getKeihoSistCd());        // 警報識別詳細CD
            newFlgChg.setTikitansiSbtCd(udgen.getTikitansiSbtCd());  // 地気端子種別CD
            newFlgChg.setTidenMskcFlg(TidenMskcFlgConstants.FLG_GENERAL);  // 停電マスク中フラグ = "マスクなし"
            newFlgChg.setSinsetuFlg(udgen.getSinsetuFlg());          // 新設試験中モードフラグ
            newFlgChg.setMsgKind(MessageKindConstants.STATUS_CHG);   // 電文種別 = "状態変化"
            newFlgChg.setSitenCd(udgen.getSitenCd());                // ブロック支店CD
            newFlgChg.setEigyoCd(udgen.getEigyoCd());                // 県域支店CD
            newFlgChg.setScCd(udgen.getScCd());                      // サービスセンタCD
            newFlgChg.setBilId(udgen.getBillId());                   // ビルID
            // ワークエリアのリストに追加します。
            flgChgList.add(newFlgChg);
        }
    }

    /**
     * <p>[概 要] 複合フラグ判定情報編集処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param udgen 発生中警報E検索結果(1レコード)
     * @param context 共有オブジェクト格納オブジェクト
     */
    private void editMultiFlagWork(
            UdgenAlarmInfoBO udgen,
            BusinessComponentContext context) {

        // ワークエリアから複合フラグ判定情報のリストを取り出します。
        MaskManageWorkAreaBO workArea
            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);
        ArrayList multiFlgList
            = workArea.getMultiFlgJudgeInfo().getMultiFlgJudgeInfoList();

        // 検索結果からキーとする値を取り出します。
        long genId = udgen.getGenId();     // 発生警報ID

        // この発生警報IDが複合フラグ判定情報に存在するかをチェックします。
        int existCnt = 0;    // 存在件数確認用

        for (int i = 0; i < multiFlgList.size(); i++) {
            MultiFlagJudgeInfoGroupBO multiFlg
                = (MultiFlagJudgeInfoGroupBO)multiFlgList.get(i);
            // 存在する場合: 停電マスク中フラグを更新します。
            if (genId == multiFlg.getKeihoId()) {
                multiFlg.setTidenMskcFlg(TidenMskcFlgConstants.FLG_GENERAL);  // "マスクなし(通常)"
                // このとき、ワーク中のすべてのマスク中フラグが"通常"であれば(停電マスク中は省略)
                if (multiFlg.getEnsikenFlg() == EnsikenFlgConstants.FLG_NON_TEST
                        && multiFlg.getHoudenFlg() == HoudenFlgConstants.GENERAL
                        && multiFlg.getKeihoMskcFlg() == KeihoMskcFlgConstants.NOMAL) {
                    // 抑止解除種別CDを更新します。
                    multiFlg.setYokukaiSbtCd(YokukaiSbtCdConstants.POWERFAIL_DETER);  // "停電抑止"
                }
                existCnt++;
            }
        }
        // 存在しない場合：検索結果をもとに新しく作成します。
        if (existCnt == 0) {
            // 検索結果を格納しておきます。
            int ensikenFlg = udgen.getEnsikenFlg();        // 遠隔試験中フラグ
            int houdenFlg = udgen.getHoudenFlg();          // 放電マスク中フラグ
            int keihoMskcFlg = udgen.getKeihoMskcFlg();    // 警報マスク中フラグ

            MultiFlagJudgeInfoGroupBO newMultiFlg = new MultiFlagJudgeInfoGroupBO();
            newMultiFlg.setKeihoId(genId);                                   // (発生)警報ID
            newMultiFlg.setEnsikenFlg(ensikenFlg);                           // 遠隔試験中フラグ
            newMultiFlg.setHoudenFlg(houdenFlg);                             // 放電マスク中フラグ
            newMultiFlg.setTidenMskcFlg(TidenMskcFlgConstants.FLG_GENERAL);  // 停電マスク中フラグ = "マスクなし"
            newMultiFlg.setKeihoMskcFlg(keihoMskcFlg);                       // 警報マスク中フラグ
            newMultiFlg.setYokukaiSbtCd(YokukaiSbtCdConstants.NON_SETUP);    // 抑止解除種別CD = "未設定"
            // これらすべてのマスク中フラグが"通常"であれば(停電マスク中は省略)
            if (ensikenFlg == EnsikenFlgConstants.FLG_NON_TEST
                    && houdenFlg == HoudenFlgConstants.GENERAL
                    && keihoMskcFlg == KeihoMskcFlgConstants.NOMAL) {
                // 抑止解除種別CDを更新します。
                newMultiFlg.setYokukaiSbtCd(YokukaiSbtCdConstants.POWERFAIL_DETER);  // "停電抑止"
            }
            // ワークエリアのリストに追加します。
            multiFlgList.add(newMultiFlg);
        }
    }

    /**
     * <p>[概 要] 停電待ち用複合フラグ判定情報編集処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2010/02/15 故障管理ID:000589 追加。
     *      　　  2010/09/21 故障管理ID:0001112 修正。</p>
     * @param udgen　警報履歴E、停電待ち中警報から検索結果
     * @param context 共有オブジェクト格納オブジェクト
     */
    private void editMultiFlagUptWork(
            UdgenAlarmInfoBO udgen,
            BusinessComponentContext context) {

        // ワークエリアから複合フラグ判定情報のリストを取り出します。
        MaskManageWorkAreaBO workArea
            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);
        ArrayList multiFlgList
            = workArea.getMultiFlgJudgeInfo().getMultiFlgJudgeInfoList();

        // 検索結果からキーとする警報IDを取り出します。
        long keihoId = NullValueConstants.LONG_NULL;

        if (udgen.getHehuFlg() == HeHuFlgConstants.GENERATING) {
            keihoId = udgen.getGenId();     // 発生警報の場合、発生警報ID
        } else if (udgen.getHehuFlg() == HeHuFlgConstants.RESTORATION) {
            keihoId = udgen.getRecvId();    // 復旧警報の場合、復旧警報ID
        }

        // この発生警報IDが複合フラグ判定情報に存在するかをチェックします。
        int existCnt = 0;    // 存在件数確認用

        for (int i = 0; i < multiFlgList.size(); i++) {
            MultiFlagJudgeInfoGroupBO multiFlg
                = (MultiFlagJudgeInfoGroupBO)multiFlgList.get(i);
            // 存在する場合: 停電マスク中フラグを更新します。
            if (keihoId == multiFlg.getKeihoId()) {
                multiFlg.setTidenMskcFlg(TidenMskcFlgConstants.FLG_GENERAL);  // "マスクなし(通常)"
                // 故障管理ID:0001112 修正開始
                //multiFlg.setYokukaiSbtCd(YokukaiSbtCdConstants.NON_SETUP); // 抑止解除種別CD = "未設定"
                // このとき、ワーク中のすべてのマスク中フラグが"通常"であれば(停電マスク中は省略)
                if (multiFlg.getEnsikenFlg() == EnsikenFlgConstants.FLG_NON_TEST
                        && multiFlg.getHoudenFlg() == HoudenFlgConstants.GENERAL
                        && multiFlg.getKeihoMskcFlg() == KeihoMskcFlgConstants.NOMAL) {
                    // 抑止解除種別CDを更新します。
                    multiFlg.setYokukaiSbtCd(YokukaiSbtCdConstants.POWERFAIL_DETER);  // "停電抑止"
                    // コンテキストに設定（状態変化電文編集処理で判定するため）
                    context.put(WAITING_CANCEL, FUNCTION_NAME);
                }
                // 故障管理ID:0001112 修正終了
                existCnt++;
            }
        }
        // 存在しない場合：検索結果をもとに新しく作成します。
        if (existCnt == 0) {
            // 検索結果を格納しておきます。

            MultiFlagJudgeInfoGroupBO newMultiFlg = new MultiFlagJudgeInfoGroupBO();
            newMultiFlg.setKeihoId(keihoId);                                 // 警報ID
            newMultiFlg.setEnsikenFlg(udgen.getEnsikenFlg());                           // 遠隔試験中フラグ
            newMultiFlg.setHoudenFlg(udgen.getHoudenFlg());                             // 放電マスク中フラグ
            newMultiFlg.setTidenMskcFlg(TidenMskcFlgConstants.FLG_GENERAL);  // 停電マスク中フラグ = "マスクなし"
            newMultiFlg.setKeihoMskcFlg(udgen.getKeihoMskcFlg());                       // 警報マスク中フラグ
            newMultiFlg.setBeforeTidenMskcFlg(udgen.getTidenMskcFlg());    // 判定前停電マスク中フラグ(取得値)
            newMultiFlg.setYokukaiSbtCd(YokukaiSbtCdConstants.NON_SETUP);    // 抑止解除種別CD = "未設定"
            // 故障管理ID:0001112 追加開始
            // これらすべてのマスク中フラグが"通常"であれば(停電マスク中は省略)
            if (udgen.getEnsikenFlg() == EnsikenFlgConstants.FLG_NON_TEST
                    && udgen.getHoudenFlg() == HoudenFlgConstants.GENERAL
                    && udgen.getKeihoMskcFlg() == KeihoMskcFlgConstants.NOMAL) {
                // 抑止解除種別CDを更新します。
                newMultiFlg.setYokukaiSbtCd(YokukaiSbtCdConstants.POWERFAIL_DETER);  // "停電抑止"
                // コンテキストに設定（状態変化電文編集処理で判定するため）
                context.put(WAITING_CANCEL, FUNCTION_NAME);
            }
            // 故障管理ID:0001112 追加終了
            // ワークエリアのリストに追加します。
            multiFlgList.add(newMultiFlg);
        }
    }

    /**
     * <p>[概 要] 停電マスク解除処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-01追加</p>
     * @param conn DBコネクション
     * @param bilId 対象のビルID
     * @param context 共有コンテキスト
     * @throws BusinessComponentException DBエラーが発生した場合
     */
    private void cancelTidenMsk(
            DBConnection conn,
            // CW22-0302SI,0303SI 変更行
            //AbstractEditAlarmInfoGroup edit,
            String bilId,
            BusinessComponentContext context
            )
        throws BusinessComponentException
    {
        // CW22-0302SI,0303SI 削除開始
        ////対象ビルIDを取得する
        //AbstractAlarmInfoGroup alarm = edit.getAlarmInfoGroup();
        //String bilId = alarm.getBillId().getValue();  // 自ビルID
        // CW22-0302SI,0303SI 削除終了

        try {
            // 6.1.1 停電マスク状態を解除する
            // (2)(EB)ビル状態・停電マスク解除更新
            // パラメータBOを設定します。
            PowerfailStatBO param = new PowerfailStatBO();
            param.setBillId(bilId);    // ビルID
            AbstractUpdateDAO dao = new PowerfailMaskCancelReflectDAO();
            int updCnt = dao.update(conn, param);
            if (MHH.isDebug()) {
                MHH.debug("ビル状態管理E: " + updCnt + "件更新しました。");
            }

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

    }

    /**
     * <p>[概 要] 複合フラグ判定情報編集処理（追加処理）です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-01追加</p>
     * @param udgen 発生中警報E検索結果(1レコード)
     * @param context 共有オブジェクト格納オブジェクト
     */
    private void updateMultiFlagWork(
            UdgenAlarmInfoBO udgen,
            BusinessComponentContext context) {

        // ワークエリアから複合フラグ判定情報のリストを取り出します。
        MaskManageWorkAreaBO workArea
            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);
        ArrayList multiFlgList
            = workArea.getMultiFlgJudgeInfo().getMultiFlgJudgeInfoList();

        // 検索結果からキーとする値を取り出します。
        long genId = udgen.getGenId();     // 発生警報ID

        for (int i = 0; i < multiFlgList.size(); i++) {
            MultiFlagJudgeInfoGroupBO multiFlg
                = (MultiFlagJudgeInfoGroupBO)multiFlgList.get(i);
            // 存在する場合: 停電マスク中フラグを更新します。
            if (genId == multiFlg.getKeihoId()) {
                // ４つのマスクフラグがすべて立っていない（マスクされていない）、
                // かつ、抑止解除種別コードが「停電抑止」の場合、
                // 画面上スペースに見せるために「未設定」を再設定する。
                if (multiFlg.getYokukaiSbtCd() == YokukaiSbtCdConstants.POWERFAIL_DETER
                    && multiFlg.getEnsikenFlg() == EnsikenFlgConstants.FLG_NON_TEST
                    && multiFlg.getHoudenFlg() == HoudenFlgConstants.GENERAL
                    && multiFlg.getKeihoMskcFlg() == KeihoMskcFlgConstants.NOMAL
                    && multiFlg.getTidenMskcFlg() == TidenMskcFlgConstants.FLG_GENERAL)
                {
                    multiFlg.setYokukaiSbtCd(YokukaiSbtCdConstants.NON_SETUP);  // "未設定"
                }
            }
        }
    }

    /**
     * <p>[概 要] システム確認警報情報ワーク編集処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] PowerfailGenBCからコピーしました。</p>
     * <p>[履 歴] v2_2-01追加</p>
     * @param udgen 処理対象警報情報
     * @param context 共有オブジェクト格納オブジェクト
     */
    private void editConfirmWork(
            UdgenAlarmInfoBO udgen,
            BusinessComponentContext context) {

        // システム確認ワークから警報IDセットを取り出します。
        MaskManageWorkAreaBO workArea
            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);
        HashSet keihoIdSet = workArea.getConfirmAlarm().getKeihoIdSet();


        long recvId = udgen.getRecvId();   // 復旧警報ID

        // 復旧警報IDがセットされている場合(待ち警報が復旧後・タイムアウト前):
        //  -> ワークに両方の警報IDを保存します。
        if (recvId != NullValueConstants.LONG_NULL) {
            keihoIdSet.add(new Long(recvId));            // 復旧警報ID
            keihoIdSet.add(new Long(udgen.getGenId()));  // 発生警報ID
        }
    }
}

/*
 * $Log: PowerfailMaskCancelBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
