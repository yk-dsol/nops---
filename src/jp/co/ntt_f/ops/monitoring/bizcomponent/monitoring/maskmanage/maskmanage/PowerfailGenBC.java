package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.maskmanage.maskmanage;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.EngineFlgConstants;
import jp.co.ntt_f.ops.common.constants.EnsikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.HoudenFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.MessageKindConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskPosFlgConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.YokukaiSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.monitortimermanage.monitortimermanage.MonitorTimerSetupBC;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.MaskManageMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.TimerSetupInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 停電発生警報受信時の処理を行います。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2007/01/24 v2_2-08 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 * @author 2007/01/24 小分校光浩 v2_2-08変更
 */
final class PowerfailGenBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailGenBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "停電警報発生処理";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(PowerfailGenBC.class);

    /**
     * 停電待ちタイムアウト日時です。
     */
    private Timestamp timeoutDt;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public PowerfailGenBC(BusinessComponentContext context) {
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


        // コンテキストから処理対象のビルIDセットを取り出します。
        HashSet bilSet = (HashSet)context.get(PowerfailMaskJudgeBC.GEN_BIL_KEY);

        if (MHH.isDebug()) {
            MHH.debug(bilSet.toString());
        }


        // ワークエリアから停電マスク情報のリストを取り出します。
        MaskManageWorkAreaBO workArea
            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);
        ArrayList maskWorkList = workArea.getMskPos().getTidenMskPosList();
        // ワークエリアから電力共有ビル情報のリストを取り出します。
        // v2_2-08 変更行
//        ArrayList comElecBilList = workArea.getComElecBilInfo().getComElecBilInfoList();

        // 親ビルと子ビルの両方の停電マスク状態を保存するためのマップです。
        // ビルIDをキーにして停電マスク状態フラグをセットします。
        HashMap maskStatMap = new HashMap();


        // 停電マスクタイムアウト日時を算出します。
        calcMatiTimeoutDt(context);

        // 1) このビルとその子ビルの停電発生をビル状態管理Eに反映します。
        try {

            // 処理対象のビル、およびその電力共有ビル(親・子とも)のうち、停電警報が発生中のビルを取得します。
            ArrayList genBilList = getPowerfailGenBil(bilSet, context);


            // 処理対象のビルIDごとにそれぞれ処理をしていきます。
            Iterator it = bilSet.iterator();
            while (it.hasNext()) {

                String bilId = (String)it.next();   // 対象ビル

                // v2_2-08 変更開始
                if (MHH.isDebug()) {
                    MHH.debug("v2_2-08 電力共有ビルの検索処理をスキップします");   
                }
//                // ワークから対象ビルの電力共有ビルを取り出します。
//                String parentBilId = null;                  // 親ビルID
//                ArrayList childBilList = new ArrayList();   // 子ビル情報リスト
//
//                for (int i = 0; i < comElecBilList.size(); i++) {
//                    ComElecBilInfoGroupBO elecBilInfo
//                        = (ComElecBilInfoGroupBO)comElecBilList.get(i);
//                    String workBilId = elecBilInfo.getBilId();
//
//                    // ビルIDが一致:
//                    if (workBilId.equals(bilId)) {
//                        parentBilId = elecBilInfo.getParentBilId();
//                        childBilList = elecBilInfo.getChildBilInfoList();
//                        break;   // 見つけたらもう探さない
//                    }
//                }


                // このビルに停電警報が発生中の場合は(子ビルも含めて)処理しません。
                if (genBilList.contains(bilId)) {
                    continue;
                }
//                // 親ビルに停電警報が発生中の場合も(子ビルも含めて)処理しません。
//                if (parentBilId != null
//                        && genBilList.contains(parentBilId)) {
//                    continue;
//                }
                // v2_2-08 変更終了

                // 停電マスク情報のリストからこのビルIDの停電マスク情報を取り出します。
                PowerfailMaskStatGroupBO maskWork = null;

                for (int i = 0; i < maskWorkList.size(); i++) {
                    maskWork = (PowerfailMaskStatGroupBO)maskWorkList.get(i);  // 停電マスク情報
                    String workBilId = maskWork.getBilId();

                    if (workBilId.equals(bilId)) {
                        break;    // 見つけたらもう探さない
                    }
                }
                // 停電マスク状態フラグを保存しておきます。
                maskStatMap.put(bilId, new Integer(maskWork.getTidenMskPosFlg()));

                // このビルの停電発生をビル状態管理Eに反映します。
                if (isBilStatReflect(bilId, maskWork, context)) {
                    // 停電タイマ日時が更新された場合: 最小のタイムアウト日時を判定してワークに保存します。
                    saveTimeoutDt(bilId, context);
                }


                // v2_2-08 変更開始
                if (MHH.isDebug()) {
                    MHH.debug("v2_2-08 電力共有ビルの検索処理をスキップします");   
                }
//                // 子ビルが存在する場合、子ビルはすべて停電発生になる -> ビル状態管理Eに反映します。
//                for (int i = 0; i < childBilList.size(); i++) {
//
//                    ComElecChildBilInfoGroupBO childBilInfo
//                        = (ComElecChildBilInfoGroupBO)childBilList.get(i);
//                    String childBilId = childBilInfo.getChildBilId();
//
//                    // 停電警報が発生中の場合: この子ビルは処理しません。
//                    if (genBilList.contains(childBilId)) {
//                        continue;
//                    }
//                    // 電文中に存在するビル: ここで子ビルとしてのは処理しません。(自ビルとして処理)
//                    if (bilSet.contains(childBilId)) {
//                        continue;
//                    }
//
//
//                    // 子ビル状態の反映: マスク状態ワークは親ビルと同じものになります。
//                    if (isChildBilStatReflect(childBilInfo, maskWork, context)) {
//                        // 停電タイマ日時が設定された場合: 監視タイマ管理機能を実行します。
//                        setUpTimer(childBilId, context);
//                    }
//
//                    // この子ビルの停電マスク状態フラグ(=親ビルと同じ)を保存しておきます。
//                    maskStatMap.put(childBilId, new Integer(maskWork.getTidenMskPosFlg()));
//                }
                // v2_2-08 変更終了

            } // ビルIDループ おわり

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (maskStatMap.isEmpty()) {
            MHH.debug("処理対象ビルはありません。(すべて停電発生中)");
            return;
        }


        // 2) 発生中の停電待ち中警報を検索します。

        // コンテキストからDB接続を取り出します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // パラメータBOです。
        SrchKeyListBO paramBilId = new SrchKeyListBO();    // 停電待ち警報取得用

        // マップに保存されたすべてのビルIDがパラメータになります。(親と子)
        ArrayList keyList = new ArrayList(maskStatMap.keySet());
        paramBilId.setKeyList(keyList);

        // これらのビルの停電待ち警報を取得します。
        AbstractSelectDAO alarmGetDAO = new PowerfailWaitingAlarmGetDAO();
        ArrayList ret = null;

        try {
            ret = (ArrayList)alarmGetDAO.select(conn, paramBilId);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }


        // 次の処理のパラメータになります。
        ArrayList keihoList = new ArrayList();

        // 取得されたすべての警報について、処理します。
        for (int i = 0; i < ret.size(); i++) {

            UdgenAlarmInfoBO udgen = (UdgenAlarmInfoBO)ret.get(i);

            // 取得した警報のビルの停電マスク状態フラグを取得します。
            String bilId = udgen.getBillId();
            int tidenMskPosFlg = ((Integer)maskStatMap.get(bilId)).intValue();

            // 停電マスク状態フラグから、停電マスク中フラグを導出します。
            int tidenmskcFlg = NullValueConstants.INT_NULL;

            if (tidenMskPosFlg == TidenMskPosFlgConstants.FLAG_ON) {  // "マスク中"なら
                tidenmskcFlg = TidenMskcFlgConstants.FLG_MASK;        // "マスク中"
            } else if (tidenMskPosFlg == TidenMskPosFlgConstants.FLAG_OFF) {  // "マスクなし"なら
                tidenmskcFlg = TidenMskcFlgConstants.FLG_GENERAL;              // "マスクなし"
            }

            // フラグ状態変更通知情報ワークを編集します。
            editFlagChgWork(tidenmskcFlg, udgen, context);
            // 複合フラグ判定情報ワークを編集します。
            editMultiFlagWork(tidenmskcFlg, udgen, context);
            // "マスク中"の場合はシステム確認警報情報ワークを編集します。
            if (tidenmskcFlg == TidenMskcFlgConstants.FLG_MASK) {
                editConfirmWork(udgen, context);
            }

            // 発生の警報の場合、警報IDをリストに追加します。
            if (udgen.getHehuFlg() == HeHuFlgConstants.GENERATING) {
                keihoList.add(new Long(udgen.getGenId()));
            }
        }


        // 3) 停電待ちを解除します。

        if (!keihoList.isEmpty()) {

            // 停電待ち警報の警報IDをパラメータにセットします。
            SrchKeyListBO paramKeihoId = new SrchKeyListBO();
            paramKeihoId.setKeyList(keihoList);

            AbstractDeleteDAO deleteDAO = new PowerfailWaitingDeleteDAO();
            try {
                // 待ちタイマ中警報管理Eから対象警報を削除します。
                // パラメータは先に取得したすべての警報IDです。
                int delCnt = deleteDAO.delete(conn, paramKeihoId);
                MHH.debug("待ちタイマ中警報管理E: " + delCnt + "件削除しました。");

            } catch (SQLException sqlEx) {
                throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
            }
        }


        MHH.debug(FUNCTION_NAME + " 終了");
    }

    /**
     * <p>[概 要] 処理対象のビル、およびその子ビルのうち、停電警報が発生中のビルを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bilSet 処理対象のビルIDセット
     * @param context 共有オブジェクト格納オブジェクト
     * @return 停電警報発生中ビルのリスト
     * @throws SQLException ＤＢアクセスエラー発生時
     */
    private ArrayList getPowerfailGenBil(
            HashSet bilSet,
            BusinessComponentContext context) throws SQLException {

        // 返値です。
        ArrayList genBilList = new ArrayList();


        // コンテキストからDB接続を取り出します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        // ワークエリアから電力共有ビル情報のリストを取り出します。
        MaskManageWorkAreaBO workArea
            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);
        // v2_2-08 変更開始
        if (MHH.isDebug()) {
            MHH.debug("v2_2-08 停電警報発生中の電力共有ビルの検索処理をスキップします");   
        }
//        ArrayList comElecBilList = workArea.getComElecBilInfo().getComElecBilInfoList();
//
//        // 処理対象ビルをパラメータに設定します。
//        //  -> 電文のビルIDと重複する可能性があるため、いったんHashSetに落とします。
//        HashSet paramBilSet = new HashSet(bilSet);
//
//        // 処理対象ビルに電力共有ビルが存在する場合、パラメータに追加します。
//        Iterator it = bilSet.iterator();
//        while (it.hasNext()) {
//
//            String bilId = (String)it.next();
//            for (int i = 0; i < comElecBilList.size(); i++) {
//                ComElecBilInfoGroupBO elecBilInfo
//                    = (ComElecBilInfoGroupBO)comElecBilList.get(i);
//                String workBilId = elecBilInfo.getBilId();
//
//                // ビルIDが一致:
//                if (workBilId.equals(bilId)) {
//
//                    // 親ビルを追加します。
//                    paramBilSet.add(elecBilInfo.getParentBilId());
//
//                    // 子ビルをすべて追加します。
//                    ArrayList childBilList = elecBilInfo.getChildBilInfoList();
//
//                    for (int childIdx = 0; childIdx < childBilList.size(); childIdx++) {
//                        ComElecChildBilInfoGroupBO elecChildInfo
//                            = (ComElecChildBilInfoGroupBO)childBilList.get(childIdx);
//                        paramBilSet.add(elecChildInfo.getChildBilId());
//                    }
//                    break;   // 見つけたらもう探さない(次の対象ビルへ)
//                }
//            }
//        }
//
//        // 親ビルが存在しなかった場合を取り除きます。
//        paramBilSet.remove(null);

        // 検索処理を実行します。発生中の件数があるビルだけが検索されます。
        SrchKeyListBO param = new SrchKeyListBO();
        
        // パラメータで指定されたビルのみを検索対象にする
        //param.getKeyList().addAll(paramBilSet);
        param.getKeyList().addAll(bilSet);
        // v2_2-08 変更終了

        AbstractSelectDAO numGetDAO = new PowerfailUdgenNumGetDAO();
        ArrayList ret = (ArrayList)numGetDAO.select(conn, param);

        // 検索結果からビルIDだけを抜き出します。ない場合は空のリストになります。
        for (int i = 0; i < ret.size(); i++) {
            UdgenAlarmBilNumInfoBO bo = (UdgenAlarmBilNumInfoBO)ret.get(i);
            genBilList.add(bo.getBillId());
        }

        if (MHH.isDebug()) {
            MHH.debug("genBilList = " + ret.toString());
        }


        return genBilList;
    }

    /**
     * <p>[概 要] 停電マスクタイムアウト日時を算出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    private void calcMatiTimeoutDt(BusinessComponentContext context) {

        // コンテキストから警報電文を取得します。
        EditMsgAlarmInfoBO msg
            = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);
        // 最初の警報情報から、登録日時を取得します。
        Timestamp tourokuMdt = msg.getEditAlarmInfoList().get(0).getTourokuMdt();

        // ワークエリアから停電マスクタイマ値を取り出します。
        MaskManageWorkAreaBO workArea
            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);

        int timer = workArea.getTimerVal().getTidenMskTimerVal();


        Calendar cal = Calendar.getInstance();
        cal.setTime(tourokuMdt);
        cal.add(Calendar.SECOND, timer);  // タイマ値の単位は秒です。


        this.timeoutDt = new Timestamp(cal.getTimeInMillis());
    }

    /**
     * <p>[概 要] 停電発生をビル状態管理Eに反映します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bilId 処理対象警報のビルID
     * @param maskWork このビルIDの停電マスク情報ワーク
     * @param context 共有オブジェクト格納オブジェクト
     * @return 停電タイマ日時が設定された場合(=エンジン有ビル)は true, そうでなければ false
     * @throws SQLException ＤＢアクセスエラー発生時
     */
    private boolean isBilStatReflect(
            String bilId,
            PowerfailMaskStatGroupBO maskWork,
            BusinessComponentContext context) throws SQLException {

        // コンテキストからDB接続を取り出します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);


        // パラメータBOを設定します。
        int tidenmskPosFlg = maskWork.getTidenMskPosFlg();   // 停電マスク状態フラグ
        int engineFlg = maskWork.getEngineFlg();             // エンジン有無フラグ

        PowerfailStatBO param = new PowerfailStatBO();
        param.setBillId(bilId);                    // ビルID
        param.setTidenmskPosFlg(tidenmskPosFlg);   // 停電マスク状態フラグ

        // 以下の条件に一致しない場合、停電タイマ日時はNULLに更新されます。
        if (tidenmskPosFlg == TidenMskPosFlgConstants.FLAG_ON) {       // "マスク中"
            if (engineFlg == EngineFlgConstants.EXIST                  // "エンジン有"
                    || engineFlg == EngineFlgConstants.EXIST_COMMON    // "エンジン有(共有)"
                    || engineFlg == EngineFlgConstants.NONE_COMMON) {  // "エンジン無(共有)"

                param.setTimerDt(timeoutDt);       // タイムアウト日時 -> 停電タイマ日時
            }
        }

        // 更新処理を実行します。
        AbstractUpdateDAO reflectDAO = new PowerfailGenReflectDAO();
        reflectDAO.update(conn, param);

        // 停電タイマ日時が設定された(=エンジン有ビル)場合、trueを返します。
        return (param.getTimerDt() != null);
    }

    /**
     * <p>[概 要] 電力共有子ビルの停電発生をビル状態管理Eに反映します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param childBilInfo 電力共有子ビル情報グループ
     * @param maskWork 親ビルの停電マスク情報ワーク
     * @param context 共有オブジェクト格納オブジェクト
     * @return 停電タイマ日時が設定された場合(=エンジン有ビル)は true, そうでなければ false
     * @throws SQLException ＤＢアクセスエラー発生時
     */
    private boolean isChildBilStatReflect(
            ComElecChildBilInfoGroupBO childBilInfo,
            PowerfailMaskStatGroupBO maskWork,
            BusinessComponentContext context) throws SQLException {

        // コンテキストからDB接続を取り出します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);


        // 対象電力共有子ビルのエンジン有無を取得します。1件だけが返されるはずです。
        int engineFlg = NullValueConstants.INT_NULL;

        AbstractSelectDAO getDAO = new EngineFlgGetDAO();
        ArrayList ret = (ArrayList)getDAO.select(conn, childBilInfo);

        if (ret.get(0) != null) {
            engineFlg = ((Integer)ret.get(0)).intValue();
        }


        // ビル状態管理Eを更新するパラメータBOを設定します。
        int tidenmskPosFlg = maskWork.getTidenMskPosFlg();   // 停電マスク状態フラグ(=親ビルと同じ)

        PowerfailStatBO param = new PowerfailStatBO();
        param.setBillId(childBilInfo.getChildBilId());   // 子ビルID
        param.setTidenmskPosFlg(tidenmskPosFlg);         // 停電マスク状態フラグ

        // 以下の条件に一致しない場合、停電タイマ日時はNULLに更新されます。
        if (tidenmskPosFlg == TidenMskPosFlgConstants.FLAG_ON) {       // "マスク中"
            if (engineFlg == EngineFlgConstants.EXIST                  // "エンジン有"
                    || engineFlg == EngineFlgConstants.EXIST_COMMON    // "エンジン有(共有)"
                    || engineFlg == EngineFlgConstants.NONE_COMMON) {  // "エンジン無(共有)"

                param.setTimerDt(timeoutDt);       // タイムアウト日時 -> 停電タイマ日時
            }
        }

        // 更新処理を実行します。
        AbstractUpdateDAO reflectDAO = new PowerfailGenReflectDAO();
        reflectDAO.update(conn, param);

        // 停電タイマ日時が設定された(=エンジン有ビル)場合、trueを返します。
        return (param.getTimerDt() != null);
    }

    /**
     * <p>[概 要] タイムアウト日時保存判定処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param alarmBilId 処理対象警報のビルID
     * @param context 共有オブジェクト格納オブジェクト
     */
    private void saveTimeoutDt(
            String alarmBilId,
            BusinessComponentContext context) {

        // ワークエリアからタイマ設定値のリストを取り出します。
        MaskManageWorkAreaBO workArea
            = (MaskManageWorkAreaBO)context.get(MaskManageWorkAreaBO.MESSAGE_KEY);
        ArrayList timerList = workArea.getTimerVal().getTimerValList();

        // リストから対象ビルのワークを取り出します。
        TimerValWorkGroupBO timer = null;

        for (int i = 0; i < timerList.size(); i++) {

            String workBilId = ((TimerValWorkGroupBO)timerList.get(i)).getBilId();

            if (workBilId.equals(alarmBilId)) {
                timer = (TimerValWorkGroupBO)timerList.get(i);
                break;   // 見つけたらもう探さない
            }
        }

        // このワークの設定日時より、今回のタイムアウト日時のほうが小さい(早い)場合、
        // 今回のタイムアウト日時をワークにセットします。
        Timestamp workDt = timer.getTimerSetupDate();

        if (workDt == null || workDt.after(timeoutDt)) {
            timer.setTimerSetupDate(timeoutDt);
        }
    }

    /**
     * <p>[概 要] 監視タイマ管理機能を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bilId ビルID
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void setUpTimer(
            String bilId,
            BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        // コンテキストから東西OPC識別CDを取得します。
        Integer opcSbtCd = (Integer)context.get(MaskManageMsgKeyConstants.OPC_KEY);


        // タイマ設定電文を生成します。
        TimerSetupInfoBO timer = new TimerSetupInfoBO();

        timer.setFuncId(FunctionConstants.MSK_MANAGE_ID);  // 機能ID
        timer.setBillId(bilId);                            // ビルID
        timer.setTimeoutDt(timeoutDt);                     // タイマ設定日時
        timer.setStartBC(new MaskManageTimeoutBT());       // 起動用BT
        timer.setOpcSbtCd(opcSbtCd.intValue());            // 東西OPC識別CD

        // コンテキストにタイマ設定電文をセットして、監視タイマ管理機能の処理を実行します。
        context.put(MonitoringMsgKeyConstants.MONITOR_TIMER_SETUP_KEY, timer);
        IBusinessComponent bc = new MonitorTimerSetupBC(context);
        bc.action();
    }

    /**
     * <p>[概 要] フラグ状態変更通知情報編集処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param tidenmskcFlg 停電マスク中フラグの更新値
     * @param udgen 発生中警報E検索結果(1レコード)
     * @param context 共有オブジェクト格納オブジェクト
     */
    private void editFlagChgWork(
            int tidenmskcFlg,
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
                flgChg.setTidenMskcFlg(tidenmskcFlg);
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
            newFlgChg.setTidenMskcFlg(tidenmskcFlg);                 // 停電マスク中フラグ(引数)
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
     * @param tidenmskcFlg 停電マスク中フラグの更新値
     * @param udgen 発生中警報E検索結果(1レコード)
     * @param context 共有オブジェクト格納オブジェクト
     */
    private void editMultiFlagWork(
            int tidenmskcFlg,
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
        // 上記のどちらかしかありえません

        // この警報IDが複合フラグ判定情報に存在するかをチェックします。
        int existCnt = 0;    // 存在件数確認用

        for (int i = 0; i < multiFlgList.size(); i++) {
            MultiFlagJudgeInfoGroupBO multiFlg
                = (MultiFlagJudgeInfoGroupBO)multiFlgList.get(i);
            // 存在する場合: 停電マスク中フラグを更新します。
            if (keihoId == multiFlg.getKeihoId()) {
                multiFlg.setTidenMskcFlg(tidenmskcFlg);   // 引数の値に更新
                // このとき、ワーク中のすべてのマスク中フラグが"通常"であれば
                if (multiFlg.getEnsikenFlg() == EnsikenFlgConstants.FLG_NON_TEST
                        && multiFlg.getHoudenFlg() == HoudenFlgConstants.GENERAL
                        && multiFlg.getTidenMskcFlg() == TidenMskcFlgConstants.FLG_GENERAL
                        && multiFlg.getKeihoMskcFlg() == KeihoMskcFlgConstants.NOMAL) {
                    // 抑止解除種別CDを更新します。
                    multiFlg.setYokukaiSbtCd(YokukaiSbtCdConstants.NON_SETUP);  // "未設定"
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
            newMultiFlg.setKeihoId(keihoId);                               // 警報ID
            newMultiFlg.setEnsikenFlg(ensikenFlg);                         // 遠隔試験中フラグ
            newMultiFlg.setHoudenFlg(houdenFlg);                           // 放電マスク中フラグ
            newMultiFlg.setTidenMskcFlg(tidenmskcFlg);                     // 停電マスク中フラグ(引数)
            newMultiFlg.setKeihoMskcFlg(keihoMskcFlg);                     // 警報マスク中フラグ
            newMultiFlg.setBeforeTidenMskcFlg(udgen.getTidenMskcFlg());    // 判定前停電マスク中フラグ(取得値)
            newMultiFlg.setYokukaiSbtCd(YokukaiSbtCdConstants.NON_SETUP);  // 抑止解除種別CD = "未設定"
            // これらすべてのマスク中フラグが"通常"であれば
            if (ensikenFlg == EnsikenFlgConstants.FLG_NON_TEST
                    && houdenFlg == HoudenFlgConstants.GENERAL
                    && tidenmskcFlg == TidenMskcFlgConstants.FLG_GENERAL
                    && keihoMskcFlg == KeihoMskcFlgConstants.NOMAL) {
                // 抑止解除種別CDを更新します。
                newMultiFlg.setYokukaiSbtCd(YokukaiSbtCdConstants.NON_SETUP);  // "未設定"
            }
            // ワークエリアのリストに追加します。
            multiFlgList.add(newMultiFlg);
        }
    }

    /**
     * <p>[概 要] システム確認警報情報ワーク編集処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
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
 * $Log: PowerfailGenBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
