package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.termmanageupdate;

import java.sql.SQLException;
// 故障管理ID:0000634 追加行
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
// CWK2-0116PT2 削除行
//import java.util.Iterator;
// III-V1-5-1 削除行
//// CWK2-0116PT2 追加行
//import java.util.Map;
import java.math.BigDecimal;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.AbstractNodeMessage;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.HintClause;
// CWK2-0102PT2 追加行
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
// 故障管理ID:0000634 追加行
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
// II-V1-5(mantis530,1099) 削除行
//import jp.co.ntt_f.ops.common.constants.SetteiCdAllValConstants;
// CWK2-0102PT2 削除開始
//import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.LockTermBO;
//import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.LockTermDAO;
// CWK2-0102PT2 削除終了
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.MesrTerminalBO;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.CustTerminalBO;
import jp.co.ntt_f.ops.message.cs.datareflect.datareflect.datareflect.InitLoadTermBO;
import jp.co.ntt_f.ops.monitoring.common.constants.FunctionConstants;

/**
 * <p>[概 要] 端末管理更新機能のビジネスコンポーネントです。</p>
 * <p>[詳 細] データ作成機能が行ったマスタ更新を、端末管理のデータに反映します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/5/15 CWK2-0145SP 対応。<br>
 *            2006/6/13 CWK2-0116PT2 対応。<br>
 *            2006/8/7 CWK2-0040MA 対応。<br>
 *            2006/9/11 CWK2-0102PT2 対応。<br>
 *            2009/10/5 故障管理ID:0000634 対応。<br>
 *            2010/04/12 故障管理ID:0000550 対応。<br>
 *            2012/03/21 II-V1-5(mantis530,1099) 対応。<br>
 *            2017/06/23 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.5 $</p>
 * @author 戸谷 孝太郎
 * @author 2006/5/15 西田 淳 CWK2-0145SP バグ修正
 * @author 2006/6/13 西田 淳 CWK2-0116PT2 バグ修正
 * @author 2006/8/7 瀧宮 善正 CWK2-0040MA バグ修正
 * @author 2006/9/11 西田 淳 CWK2-0102PT2 機能改善
 * @author 2009/10/5 阿部 雄太 故障管理ID:0000634 対応
 * @author 2010/04/12 方 頴慧 故障管理ID:0000550 修正
 * @author 2012/03/21 京谷 和浩 II-V1-5(mantis530,1099) 変更
 * @author 2017/06/23 陳 ろ III-V1-5-1 変更
 * @see AbstractTermManageUpdateBC
 */
public final class TermManageUpdateBC extends AbstractTermManageUpdateBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TermManageUpdateBC.java,v 1.5 2017/06/26 04:18:26 chin Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = FunctionConstants.TERM_MANAGE_UPDATE_NM;

    /**
     * コネクションです。
     */
    private DBConnection conn;

    // III-V1-5-1 削除行
    ///**
     //* 激甚状態です。
     //*/
    //private boolean svreStatFlg = false;

    /**
     * 東西OPC識別CDです。
     */
    private int opcSbtCd = NullValueConstants.INT_NULL;

    /**
     * 初期ロード対象端末リストを取得するキーです。
     */
    public static final String INIT_LOAD_TERM_LIST = "INIT_LOAD_TERM_LIST";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL
        = DBUtil.createSelHintComment("TermManageUpdateBC");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(TermManageUpdateBC.class);

    // III-V1-5-1 削除開始
//// CWK2-0116PT2 追加開始
    ///**
     //* 正スキーマ用DBLink使用可否判定マップ
     //*/
    //private static Map PRIMARY_SCHEMA_MAP = new HashMap();

    ///**
     //* 副スキーマ用DBLink使用可否判定マップ
     //*/
    //private static Map SECONDARY_SCHEMA_MAP = new HashMap();

    //static {
        //PRIMARY_SCHEMA_MAP.put(
                //String.valueOf(GekijinFlgConstants.USUALLY_OPERATION), new Boolean(true));
        //PRIMARY_SCHEMA_MAP.put(
                //String.valueOf(GekijinFlgConstants.SEVERE_OPERATION), new Boolean(false));
        //PRIMARY_SCHEMA_MAP.put(
                //String.valueOf(GekijinFlgConstants.CHANGE_RECEIPT), new Boolean(false));
        //PRIMARY_SCHEMA_MAP.put(
                //String.valueOf(GekijinFlgConstants.CHANGE_DELIVERY), new Boolean(false));
        //PRIMARY_SCHEMA_MAP.put(
                //String.valueOf(GekijinFlgConstants.RETURN_DELIVERY), new Boolean(true));
        //PRIMARY_SCHEMA_MAP.put(
                //String.valueOf(GekijinFlgConstants.RETURN_RECEIPT), new Boolean(true));
    //}

    //static {
        //SECONDARY_SCHEMA_MAP.put(
                //String.valueOf(GekijinFlgConstants.USUALLY_OPERATION), new Boolean(true));
        //SECONDARY_SCHEMA_MAP.put(
                //String.valueOf(GekijinFlgConstants.SEVERE_OPERATION), new Boolean(false));
        //SECONDARY_SCHEMA_MAP.put(
                //String.valueOf(GekijinFlgConstants.CHANGE_RECEIPT), new Boolean(false));
        //SECONDARY_SCHEMA_MAP.put(
                //String.valueOf(GekijinFlgConstants.CHANGE_DELIVERY), new Boolean(false));
        //SECONDARY_SCHEMA_MAP.put(
                //String.valueOf(GekijinFlgConstants.RETURN_DELIVERY), new Boolean(true));
        //SECONDARY_SCHEMA_MAP.put(
                //String.valueOf(GekijinFlgConstants.RETURN_RECEIPT), new Boolean(true));
    //}
//// CWK2-0116PT2 追加終了
    // III-V1-5-1 削除終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public TermManageUpdateBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 端末管理更新機能を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/23 III-V1-5-1 変更。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(getFunctionName() + "  開始");
        }

        conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        AbstractNodeMessage reqMessage =
            (AbstractNodeMessage)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);
        opcSbtCd = reqMessage.getOpcSbtCd().getValue();

        UpdateBillInfoBO updateBillInfo = (UpdateBillInfoBO)context.get(UpdateBillInfoBO.PARAM_KEY);

        if (MHH.isDebug()) {
            MHH.debug(reqMessage.toString());
            MHH.debug(updateBillInfo.toString());
        }

        try {
            // III-V1-5-1 削除開始
//// CWK2-0116PT2 修正開始
////            // 激甚状態を取得
////            svreStatFlg = getSvreOperationFlg();
            //svreStatFlg = !canUseDBLink(opcSbtCd);
//// CWK2-0116PT2 修正終了

            //if (MHH.isDebug()) {
                //MHH.debug("svreStatFlg=" + svreStatFlg);
            //}
            // III-V1-5-1 削除終了

// CWK2-0102PT2 修正開始
            // 端末管理をレコードロックします。
//            lockTerm();
            selectTermForUpdate(updateBillInfo);
// CWK2-0102PT2 修正終了

            List initLoadTermList = new ArrayList();
            // 故障管理ID:0000550 修正開始
            // 初期ロード対象端末を取得（設備削除）
            //initLoadTermList.addAll(getInitLoadTermDelEquip(reqMessage, updateBillInfo.getUpdateBillInfoList()));

            // 端末管理データを更新
            //updateTermManageData(reqMessage, updateBillInfo.getUpdateBillInfoList());

            if (!updateBillInfo.getUpdateBillInfoList().isEmpty()) {
                // 初期ロード対象端末を取得（設備削除）
                initLoadTermList.addAll(getInitLoadTermDelEquip(reqMessage, updateBillInfo.getUpdateBillInfoList()));
                // 端末管理データを更新
                updateTermManageData(reqMessage, updateBillInfo.getUpdateBillInfoList());
            }
            // ビル追加・削除場合
            if (updateBillInfo.getAddDelBillBO().getBillId() != null) {

                if (updateBillInfo.getAddDelBillBO().isDeleteBill()) {
                    // 初期ロード対象端末を取得（ビル削除）
                    initLoadTermList.addAll(getInitLoadTermDelBill(reqMessage, updateBillInfo.getAddDelBillBO().getBillId()));
                }
                // 監視端末管理データ更新
                updateTermManageMonitorData(reqMessage, updateBillInfo);
            }

            // 故障管理ID:0000550 修正終了

// CWK2-0102PT2 削除開始
//            // 初期ロード対象端末を取得
//            initLoadTermList.addAll(getInitLoadTerm(reqMessage, updateBillInfo.getInitLoadBillIdList()));
// CWK2-0102PT2 削除終了

            // 初期ロード対象端末リストを編集して、共通コンテキストに設定
            initLoadTermList = deleteRepetitionInitLoadTerm(initLoadTermList);
            context.put(INIT_LOAD_TERM_LIST, initLoadTermList);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (MHH.isDebug()) {
            MHH.debug(getFunctionName() + "  終了");
        }
    }

    /**
     * <p>[概 要] 端末管理データを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/23 III-V1-5-1 変更。</p>
     * @param reqMessage 要求電文
     * @param updateBillInfoList 更新ビルデータリスト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException SQL例外の場合
     */
    private void updateTermManageData(AbstractNodeMessage reqMessage, List updateBillInfoList)
        throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        if (MHH.isDebug()) {
            MHH.debug("updateBillInfoList=" + updateBillInfoList.size());
        }

        // 更新ビルデータの有無をチェック
        if (updateBillInfoList.size() == 0) {
            return;
        }
        // 故障管理ID:0000550 削除開始
// CWK2-0102PT2 修正開始
        // 監視端末の端末管理データを更新
//        RemakeKtermKoAreaBC remakeKtermKoarea = new RemakeKtermKoAreaBC(getBusinessComponentContext());
//        remakeKtermKoarea.action();
        //UpdateBillInfoBO param = new UpdateBillInfoBO();
        //param.setUpdateBillInfoList(updateBillInfoList);
        //if (!isGyokakuOnly(param)) {
        //    // 監視端末の端末管理データを更新
        //    RemakeKtermKoAreaBC remakeKtermKoarea = new RemakeKtermKoAreaBC(getBusinessComponentContext());
        //    remakeKtermKoarea.action();
        //}
// CWK2-0102PT2 修正終了
        // 故障管理ID:0000550 削除終了

        // 故障管理ID:0000634 追加開始
        // ビルＩＤに紐付くサービスセンタＣＤを取得します。
        // ビルリストの一件目からビルＩＤを取得し、そのビルＩＤに紐付くサービスセンタＣＤを取得する。
        UpdateBillDetailBO billId = (UpdateBillDetailBO)updateBillInfoList.get(0);

        int scCd = selectScCd(billId);
        // 故障管理ID:0000634 追加終了

        // II-V1-5(mantis530,1099) 変更開始
        // 更新対象の対象設定端末を取得
        //List tsTermList = new ArrayList();

        //SelectUpdateTsTermAddEquipDAO selTsTermAdd
        //    = new SelectUpdateTsTermAddEquipDAO(reqMessage.getUserId());
        //SelectUpdateTsTermDelEquipDAO selTsTermDel
        //    = new SelectUpdateTsTermDelEquipDAO(reqMessage.getUserId());

        InsertTempTsTermAddDelEquipDAO insTsTermAddDel
            = new InsertTempTsTermAddDelEquipDAO(FUNCTION_NAME, reqMessage.getUserId());
        // II-V1-5(mantis530,1099) 変更終了

        int updBillInfoSize = updateBillInfoList.size();
        for (int i = 0; i < updBillInfoSize; i++) {
            UpdateBillDetailBO detail = (UpdateBillDetailBO)updateBillInfoList.get(i);

            // II-V1-5(mantis530,1099) 変更開始
            //// 設備追加の場合
            //if (detail.getEquipAddFlg()) {
            //    tsTermList.addAll(selTsTermAdd.select(conn, detail));
            //}

            //// 設備削除の場合
            //if (detail.getEquipDelFlg()) {
            //    tsTermList.addAll(selTsTermDel.select(conn, detail));
            //}

            // 設備の追加・削除
            insTsTermAddDel.insert(conn, detail);
            // II-V1-5(mantis530,1099) 変更終了
        }

        // II-V1-5(mantis530,1099) 削除開始
        // 重複端末データを削除
        //List updTsTermList = deleteRepetitionUpdTerm(tsTermList);
        // II-V1-5(mantis530,1099) 削除終了

        // 対象設定端末の端末管理データを更新
        RemakeTstermKoAreaBC remakeTstermKoarea
            = new RemakeTstermKoAreaBC(getBusinessComponentContext());

        // II-V1-5(mantis530,1099) 変更開始
        //int updTsTermSize = updTsTermList.size();
        //for (int i = 0; i < updTsTermSize; i++) {
        //    MesrTerminalBO tsTerm = (MesrTerminalBO)updTsTermList.get(i);
        //    tsTerm.setAllAreasClientFlg(getAllAreasClientFlg(tsTerm));
        //    tsTerm.setOpcSbtCd(opcSbtCd);
        //    tsTerm.setSvreStatFlg(svreStatFlg);
        //    // 故障管理ID:0000634 追加開始
        //    // 災対・情報・お客様監視端末情報にサービスセンタＣＤを設定
        //    tsTerm.setScCd(scCd);
        //    // 故障管理ID:0000634 追加終了

        //    getBusinessComponentContext().put(MesrTerminalBO.MESR_TERMINAL, tsTerm);
        //    remakeTstermKoarea.action();
        //}

        MesrTerminalBO tsTerm = new MesrTerminalBO();
        tsTerm.setOpcSbtCd(opcSbtCd);
        // III-V1-5-1 削除行
        //tsTerm.setSvreStatFlg(svreStatFlg);

        // 災対・情報・お客様監視端末情報にサービスセンタＣＤを設定
        tsTerm.setScCd(scCd);

        getBusinessComponentContext().put(MesrTerminalBO.MESR_TERMINAL, tsTerm);
        remakeTstermKoarea.action();
        // II-V1-5(mantis530,1099) 変更終了

        // II-V1-5(mantis530,1099) 削除開始
        // 対象設定用個別確認区域の更新対象である対象設定端末を取得
        //List tsTermKakuList = new ArrayList();
        // II-V1-5(mantis530,1099) 削除終了

        // II-V1-5(mantis530,1099) 変更開始
        //SelectUpdateTsTermKakuAddEquipDAO selTsTermKakuAdd
        //    = new SelectUpdateTsTermKakuAddEquipDAO(reqMessage.getUserId());
        //SelectUpdateTsTermKakuDelEquipDAO selTsTermKakuDel
        //    = new SelectUpdateTsTermKakuDelEquipDAO(reqMessage.getUserId());

        InsertTsTermKakuAddDelEquipDAO insTsTermKakuAddDel
            = new InsertTsTermKakuAddDelEquipDAO(FUNCTION_NAME, reqMessage.getUserId());
        // II-V1-5(mantis530,1099) 変更終了

        for (int i = 0; i < updBillInfoSize; i++) {
            UpdateBillDetailBO detail = (UpdateBillDetailBO)updateBillInfoList.get(i);

            // II-V1-5(mantis530,1099) 変更開始
            //// 設備追加の場合
            //if (detail.getEquipAddFlg()) {
            //    tsTermKakuList.addAll(selTsTermKakuAdd.select(conn, detail));
            //}

            //// 設備削除の場合
            //if (detail.getEquipDelFlg()) {
            //    tsTermKakuList.addAll(selTsTermKakuDel.select(conn, detail));
            //}

            // 設備の追加・削除
            insTsTermKakuAddDel.insert(conn, detail);
            // II-V1-5(mantis530,1099) 変更終了
        }

        // II-V1-5(mantis530,1099) 削除開始
        // 重複端末データを削除
        //List updTsTermKakuList = deleteRepetitionUpdTerm(tsTermKakuList);
        // II-V1-5(mantis530,1099) 削除終了

        // 対象設定用個別確認区域を更新
        RemakeTstermKakuKoAreaBC remakeTstermKakuKoarea
            = new RemakeTstermKakuKoAreaBC(getBusinessComponentContext());

        // II-V1-5(mantis530,1099) 変更開始
        //int updTsTermKakuSize = updTsTermKakuList.size();
        //for (int i = 0; i < updTsTermKakuSize; i++) {
        //    MesrTerminalBO tsTermKaku = (MesrTerminalBO)updTsTermKakuList.get(i);
        //    tsTermKaku.setOpcSbtCd(opcSbtCd);
        //    tsTermKaku.setSvreStatFlg(svreStatFlg);
        //    // 故障管理ID:0000634 追加開始
        //    // 災対・情報・お客様監視端末情報にサービスセンタＣＤを設定
        //    tsTermKaku.setScCd(scCd);
        //    // 故障管理ID:0000634 追加終了

        //    getBusinessComponentContext().put(MesrTerminalBO.MESR_TERMINAL, tsTermKaku);
        //    remakeTstermKakuKoarea.action();
        //}

        MesrTerminalBO tsTermKaku = new MesrTerminalBO();

        tsTermKaku.setOpcSbtCd(opcSbtCd);
        // III-V1-5-1 削除行
        //tsTermKaku.setSvreStatFlg(svreStatFlg);
        // 災対・情報・お客様監視端末情報にサービスセンタＣＤを設定
        tsTermKaku.setScCd(scCd);

        getBusinessComponentContext().put(MesrTerminalBO.MESR_TERMINAL, tsTermKaku);
        remakeTstermKakuKoarea.action();
        // II-V1-5(mantis530,1099) 変更終了


        // II-V1-5(mantis530,1099) 削除開始
        // 更新対象のお客様端末を取得
        //List okTermList = new ArrayList();
        // II-V1-5(mantis530,1099) 削除終了

        // II-V1-5(mantis530,1099) 変更開始
        //SelectUpdateOkTermAddEquipDAO selOkTermAdd
        //    = new SelectUpdateOkTermAddEquipDAO(reqMessage.getUserId());
        //SelectUpdateOkTermDelEquipDAO selOkTermDel
        //    = new SelectUpdateOkTermDelEquipDAO(reqMessage.getUserId());

        InsertOkTermAddDelEquipDAO insOkTermAddDel
            = new InsertOkTermAddDelEquipDAO(FUNCTION_NAME, reqMessage.getUserId());
        // II-V1-5(mantis530,1099) 変更終了

        for (int i = 0; i < updBillInfoSize; i++) {
            UpdateBillDetailBO detail = (UpdateBillDetailBO)updateBillInfoList.get(i);

            // II-V1-5(mantis530,1099) 変更開始
            //// 設備追加の場合
            //if (detail.getEquipAddFlg()) {
            //    okTermList.addAll(selOkTermAdd.select(conn, detail));
            //}

            //// 設備削除の場合
            //if (detail.getEquipDelFlg()) {
            //    okTermList.addAll(selOkTermDel.select(conn, detail));
            //}

            // 設備の追加・削除
            insOkTermAddDel.insert(conn, detail);
            // II-V1-5(mantis530,1099) 変更終了
        }

        // II-V1-5(mantis530,1099) 削除開始
        // 重複端末データを削除
        //HashMap okTermMap = new HashMap();

        //int okTermSize = okTermList.size();
        //for (int i = 0; i < okTermSize; i++) {
        //    CustTerminalBO okTerm = (CustTerminalBO)okTermList.get(i);
        //    okTermMap.put(okTerm.getTermId(), okTerm);
        //}
        //List updOkTermList = new ArrayList(okTermMap.values());
        // II-V1-5(mantis530,1099) 削除終了

        // お客様端末の端末管理データを更新
        RemakeOktermKoAreaBC remakeOktermKoarea = new RemakeOktermKoAreaBC(getBusinessComponentContext());

        // II-V1-5(mantis530,1099) 変更開始
        //int updOkTermSize = updOkTermList.size();
        //for (int i = 0; i < updOkTermSize; i++) {
        //    CustTerminalBO okTerm = (CustTerminalBO)updOkTermList.get(i);
        //    okTerm.setOpcSbtCd(opcSbtCd);
        //    okTerm.setSvreStatFlg(svreStatFlg);
        //    // 故障管理ID:0000634 追加開始
        //    // 災対・情報・お客様監視端末情報にサービスセンタＣＤを設定
        //    okTerm.setScCd(scCd);
        //    // 故障管理ID:0000634 追加終了

        //    getBusinessComponentContext().put(CustTerminalBO.SETUP_CUST_TERMINAL, okTerm);
        //    remakeOktermKoarea.action();
        //}

        CustTerminalBO okTerm = new CustTerminalBO();

        okTerm.setOpcSbtCd(opcSbtCd);
        // III-V1-5-1 削除行
        //okTerm.setSvreStatFlg(svreStatFlg);
        // 災対・情報・お客様監視端末情報にサービスセンタＣＤを設定
        okTerm.setScCd(scCd);

        getBusinessComponentContext().put(CustTerminalBO.SETUP_CUST_TERMINAL, okTerm);
        remakeOktermKoarea.action();
        // II-V1-5(mantis530,1099) 変更終了

    }

    /**
     * <p>[概 要] 監視端末管理データを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 故障管理ID:0000550 新規</p>
     * @param reqMessage 要求電文
     * @param updateBillInfoBO 更新ビルデータBO
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException SQL例外の場合
     */
    private void updateTermManageMonitorData(AbstractNodeMessage reqMessage, UpdateBillInfoBO updateBillInfoBO)
        throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // 業拡SC配下かどうかチェックを行う
        if (!isGyokakuOnly(updateBillInfoBO)) {
            // 業務SC以外に所属するビル場合、監視端末の端末管理データを更新
            RemakeDataRefKtermKoAreaBC remakeDataRefKtermKoarea
                = new RemakeDataRefKtermKoAreaBC(getBusinessComponentContext());
            // 監視端末管理更新データ更新パラメータＢＯ設定
            AddDelBillBO addDelBillBO = updateBillInfoBO.getAddDelBillBO();
            getBusinessComponentContext().put(AddDelBillBO.ADDDEL_BILL, addDelBillBO);
            remakeDataRefKtermKoarea.action();
        }
    }


    /**
     * <p>[概 要] 設備削除がされたビルを監視している端末を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMessage 要求電文
     * @param updateBillInfoList 更新ビルデータリスト
     * @return 初期ロード対象端末リスト
     * @throws SQLException SQL例外の場合
     */
    private List getInitLoadTermDelEquip(AbstractNodeMessage reqMessage, List updateBillInfoList) throws SQLException {

        List resultInitLoadTermList = new ArrayList();

        SelectInitLoadTermIndividualDAO selTermIndividual = new SelectInitLoadTermIndividualDAO(reqMessage.getUserId());
        InitLoadBillBO initLoadBill = new InitLoadBillBO();

        int updateBillInfoSize = updateBillInfoList.size();
        for (int i = 0; i < updateBillInfoSize; i++) {
            UpdateBillDetailBO detail = (UpdateBillDetailBO)updateBillInfoList.get(i);

            // 設備削除されたビルの場合
            if (detail.getEquipDelFlg()) {
                initLoadBill.setInitLoadBillId(detail.getUpdateBillId());
                resultInitLoadTermList.addAll(selTermIndividual.select(conn, initLoadBill));
            }
        }

        return resultInitLoadTermList;
    }

    /**
     * <p>[概 要] 削除されたビルを監視している端末を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 故障管理ID:0000550 新規</p>
     * @param reqMessage 要求電文
     * @param delBillId 削除ビルＩＤ
     * @return 初期ロード対象端末リスト
     * @throws SQLException SQL例外の場合
     */
    private List getInitLoadTermDelBill(AbstractNodeMessage reqMessage, String delBillId) throws SQLException {

        List resultInitLoadTermList = new ArrayList();
         // 初期ロード対象個別監視端末検索
        SelectInitLoadTermIndividualDAO selTermIndividual = new SelectInitLoadTermIndividualDAO(reqMessage.getUserId());
        InitLoadBillBO initLoadBill = new InitLoadBillBO();
        initLoadBill.setInitLoadBillId(delBillId);
        resultInitLoadTermList.addAll(selTermIndividual.select(conn, initLoadBill));

        return resultInitLoadTermList;
    }

    /**
     * <p>[概 要] 初期ロード対象端末リストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0102PT2 対応により削除</p>
     * @param reqMessage 要求電文
     * @param initLoadBillIdList 初期ロード対象ビルIDリスト
     * @return 初期ロード対象端末リスト
     * @throws SQLException SQL例外の場合
     */
//    private List getInitLoadTerm(AbstractNodeMessage reqMessage, List initLoadBillIdList) throws SQLException {
//
//        if (MHH.isDebug()) {
//            MHH.debug("initLoadBillIdList=" + initLoadBillIdList.size());
//        }
//
//        List resultInitLoadTermList = new ArrayList();
//
//        // CWK2-0145SP 修正開始
//        SelectInitLoadTermBasicRegulationDAO selTermBasicRegulation = new SelectInitLoadTermBasicRegulationDAO(reqMessage.getUserId());
//        resultInitLoadTermList.addAll(selTermBasicRegulation.select(conn, null));
//        // CWK2-0145SP 修正終了
//
//        SelectInitLoadTermIndividualDAO selTermIndividual = new SelectInitLoadTermIndividualDAO(reqMessage.getUserId());
//        SelectInitLoadTermBasicDAO selTermBasic = new SelectInitLoadTermBasicDAO(reqMessage.getUserId());
//        InitLoadBillBO initLoadBill = new InitLoadBillBO();
//
//        int initLoadBillIdSize = initLoadBillIdList.size();
//        for (int i = 0; i < initLoadBillIdSize; i++) {
//            initLoadBill.setInitLoadBillId((String)initLoadBillIdList.get(i));
//
//            resultInitLoadTermList.addAll(selTermIndividual.select(conn, initLoadBill));
//            resultInitLoadTermList.addAll(selTermBasic.select(conn, initLoadBill));
//        }
//
//        return resultInitLoadTermList;
//    }

    /**
     * <p>[概 要] 全国端末フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/03/21 II-V1-5(mantis530,1099) 対応により削除</p>
     * @param termInfo 端末データ
     * @return 全国端末
     * @throws SQLException SQL例外の場合
     */
//    private boolean getAllAreasClientFlg(MesrTerminalBO termInfo) throws SQLException {
//
//        HintClause hint = new HintClause();
//        hint.setComment(HINT_SEL);
//
//        WhereClause where = new WhereClause();
//        where.stringColumn("A_TERM_ID").equal(termInfo.getTermId());
//        where.intColumn("A_USERKBN_CD").equal(termInfo.getUserKbnCd());
//        where.intColumn("A_SITEN_CD").equal(SetteiCdAllValConstants.ALL_VAL);
//
//        int count = SimpleSQLExecuter.selectCount(conn, "E_USER", where, hint);
//
//        return count > 0;
//    }

    /**
     * <p>[概 要] 激甚状態を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0116PT2対応により削除。</p>
     * @return 激甚状態
     * @throws SQLException SQL例外の場合
     */
//    private boolean getSvreOperationFlg() throws SQLException {
//
//        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
//        int primeOpcSbtCd = dscProxy.getPrimaryOpcSbtCd();
//
//        HintClause hint = new HintClause();
//        hint.setComment(HINT_SEL);
//
//        SelectClause selClause = new SelectClause();
//        selClause.column("A_GEKIJIN_FLG");
//
//        WhereClause where = new WhereClause();
//        where.intColumn("A_OPSSBT_CD").equal(primeOpcSbtCd);
//
//
//        Iterator it = SimpleSQLExecuter.select(
//            conn, "E_EW_OPC", selClause, where, hint).iterator();
//
//        if (it.hasNext()) {
//            int gekijinFlg =
//                    (((BigDecimal)((HashMap)it.next()).get("A_GEKIJIN_FLG")).intValue());
//            if (gekijinFlg == GekijinFlgConstants.SEVERE_OPERATION
//                    || gekijinFlg == GekijinFlgConstants.CHANGE_RECEIPT) {
//                    return true;
//            }
//        }
//
//        return false;
//    }

    /**
     * <p>[概 要] 激甚状態を取得し、対向センタへのDBLink使用可否を判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0116PT2対応により追加。<br>
     *            2017/06/08 III-V1-5-1 削除。</p>
     * @param opcSbtCd データ反映依頼電文の東西OPC識別CD
     * @return DBLink使用可否
     * @throws SQLException SQL例外の場合
     * @throws EscapeBusinessComponentException コンポーネントの実行に失敗した場合
     */
    //private boolean canUseDBLink(int opcSbtCd) throws SQLException, EscapeBusinessComponentException {
        //DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        //int primeOpcSbtCd = dscProxy.getPrimaryOpcSbtCd();
        //if (MHH.isDebug()) {
            //MHH.debug("[@@]監視SVの東西OPC識別CD = " + primeOpcSbtCd);
            //MHH.debug("[@@]データ反映依頼電文の東西OPC識別CD = " + opcSbtCd);
        //}
        //// DBLink使用可否判定マップ
        //Map map;
        //String gekijinFlg;
        //if (primeOpcSbtCd == opcSbtCd) {
            //if (MHH.isDebug()) {
                //MHH.debug("[@@]正スキーマの激甚フラグによって激甚状態を判定します。");
            //}
            //map = PRIMARY_SCHEMA_MAP;
            //gekijinFlg = String.valueOf(getGekijinFlg(conn, opcSbtCd));
        //} else {
            //if (MHH.isDebug()) {
                //MHH.debug("[@@]副スキーマの激甚フラグによって激甚状態を判定します。");
            //}
            //map = SECONDARY_SCHEMA_MAP;
            ////CWK2-0040MA 修正開始
//            //DBConnection secondaryDBConnection = getSecondaryDBConnection();
//            //gekijinFlg = String.valueOf(getGekijinFlg(secondaryDBConnection, opcSbtCd));
            //gekijinFlg = String.valueOf(getGekijinFlg(conn, opcSbtCd));
            ////CWK2-0040MA 修正終了

        //}
        //if (MHH.isDebug()) {
            //MHH.debug("[@@]gekijinFlg = " + gekijinFlg);
        //}
        //Object result = map.get(gekijinFlg);
        //boolean ret;
        //if (result != null) {
            //ret = ((Boolean)result).booleanValue();
        //} else {
            //if (MHH.isDebug()) {
                //MHH.debug("[@@]激甚フラグが想定外です。");
            //}
            //ret = true;
        //}
        //if (MHH.isDebug()) {
            //MHH.debug("[@@]DBLink使用可否判定 = " + ret);
        //}
        //return ret;
    //}

    /**
     * <p>[概 要] 激甚状態を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0116PT2対応により追加。<br>
     *            2017/06/08 III-V1-5-1 削除。</p>
     * @param conn データベースコネクション
     * @param opcSbtCd 東西OPC種別CD
     * @return 激甚状態
     * @throws SQLException SQL例外の場合
     */
    //private int getGekijinFlg(DBConnection conn, int opcSbtCd) throws SQLException {
        //HintClause hint = new HintClause();
        //hint.setComment(HINT_SEL);
        //SelectClause selClause = new SelectClause();
        //selClause.column("A_GEKIJIN_FLG");
        //WhereClause where = new WhereClause();
        //where.intColumn("A_OPSSBT_CD").equal(opcSbtCd);
        //List resultList = (List)SimpleSQLExecuter.select(
            //conn, "E_EW_OPC", selClause, where, hint);
        //Map map = (Map)resultList.get(0);
        //BigDecimal gekijinFlg = (BigDecimal)map.get("A_GEKIJIN_FLG");
        //return gekijinFlg.intValue();
    //}

    /**
     * <p>[概 要] 副スキーマ用のデータベースコネクションを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0116PT2対応により追加。
     *            CWK2-0040MA対応により削除。</p>
     * @return 副スキーマ用のデータベースコネクション
     * @throws EscapeBusinessComponentException コンポーネントの実行に失敗した場合
     */
//     private DBConnection getSecondaryDBConnection() throws EscapeBusinessComponentException {
//        DataSourceControllerProxy dscProxy = null;
//        dscProxy = DataSourceControllerProxy.getInstance();
//        try {
//            return dscProxy.getSecondaryDBConnection();
//        } catch (SQLException e) {
//            throw new EscapeBusinessComponentException();
//        }
//    }

    /**
     * <p>[概 要] 更新対象対象設定端末リストから、重複した端末データを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/03/21 II-V1-5(mantis530,1099) 対応により削除</p>
     * @param termList 更新対象対象設定端末リスト
     * @return 更新対象対象設定端末リスト
     */
//    private List deleteRepetitionUpdTerm(List termList)  {

//        List resultTermList = new ArrayList();

//        int tsTermSize = termList.size();
//        for (int idx = 0; idx < tsTermSize; idx++) {
//            MesrTerminalBO tsTerm = (MesrTerminalBO)termList.get(idx);
//            boolean repetitionFlg = false;
//            int resultTsTermSize = resultTermList.size();
//            for (int resIdx = 0; resIdx < resultTsTermSize; resIdx++) {
//                MesrTerminalBO resultTsTerm = (MesrTerminalBO)resultTermList.get(resIdx);
//                if (tsTerm.getTermId().equals(resultTsTerm.getTermId())
//                        && tsTerm.getUserKbnCd() == resultTsTerm.getUserKbnCd()) {
//                    repetitionFlg = true;
//                    break;
//                }
//            }

//            if (!repetitionFlg) {
//                resultTermList.add(tsTerm);
//            }
//        }

//        return resultTermList;
//    }

    /**
     * <p>[概 要] 初期ロード対象端末リストから、重複した端末データを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param termList 初期ロード対象端末リスト
     * @return 初期ロード対象端末リスト
     */
    private List deleteRepetitionInitLoadTerm(List termList)  {

        List resultTermList = new ArrayList();

        int initLoadTermSize = termList.size();
        for (int idx = 0; idx < initLoadTermSize; idx++) {
            InitLoadTermBO initLoadTerm = (InitLoadTermBO)termList.get(idx);
            boolean repetitionFlg = false;
            int resultInitLoadTermSize = resultTermList.size();
            for (int resIdx = 0; resIdx < resultInitLoadTermSize; resIdx++) {
                InitLoadTermBO resultInitLoadTerm = (InitLoadTermBO)resultTermList.get(resIdx);
                if (initLoadTerm.getTermId().equals(resultInitLoadTerm.getTermId())
                        && initLoadTerm.getUserkbnCd() == resultInitLoadTerm.getUserkbnCd()) {
                    repetitionFlg = true;
                    break;
                }
            }

            if (!repetitionFlg) {
                resultTermList.add(initLoadTerm);
            }
        }

        return resultTermList;
    }

    /**
     * <p>[概 要] 東西の端末管理をロックします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0102PT2 対応により削除。</p>
     * @throws SQLException SQL例外の場合
     */
//    private void lockTerm() throws SQLException {
//
//        LockTermBO lockTermParam = new LockTermBO();
//        lockTermParam.setLockModeKbnCd(LockTermBO.LOCK_EXCLUSIVE);
//
//        LockTermDAO lockTerm = new LockTermDAO(null);
//
//        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
//        int primeOpcSbtCd = dscProxy.getPrimaryOpcSbtCd();
//
//        // 東の端末管理をロック
//        if (primeOpcSbtCd == OpsSbtCdConstants.EAST) {
//            lockTermParam.setReverseLockFlg(false);
//            lockTerm.select(conn, lockTermParam);
//
//        } else {
//            // 激甚状態で無い場合
//            if (!svreStatFlg) {
//                dblinkFlg = new Boolean(true);
//
//                lockTermParam.setReverseLockFlg(true);
//                lockTerm.select(conn, lockTermParam);
//            }
//        }
//
//        // 西の端末管理をロック
//        if (primeOpcSbtCd == OpsSbtCdConstants.WEST) {
//            lockTermParam.setReverseLockFlg(false);
//            lockTerm.select(conn, lockTermParam);
//
//        } else {
//            // 激甚状態で無い場合
//            if (!svreStatFlg) {
//                dblinkFlg = new Boolean(true);
//
//                lockTermParam.setReverseLockFlg(true);
//                lockTerm.select(conn, lockTermParam);
//            }
//        }
//    }

    /**
     * <p>[概 要] 端末管理をレコードロックします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0102PT2 対応により追加。</p>
     *            2017/06/23 III-V1-5-1 変更。</p>
     * @param updateBillInfoBO 更新ビルデータ
     * @throws SQLException SQL例外の場合
     */
    private void selectTermForUpdate(UpdateBillInfoBO updateBillInfoBO) throws SQLException {
        // III-V1-5-1 削除開始
        //DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        //int primeOpcSbtCd = dscProxy.getPrimaryOpcSbtCd();
        // III-V1-5-1 削除終了
        SelectTermForUpdateBO param = new SelectTermForUpdateBO();
        param.setUpdateBillInfoBO(updateBillInfoBO);
        // 故障管理ID:0000550 修正開始
        //   if (primeOpcSbtCd == OpsSbtCdConstants.EAST) {
        //     param.setDbLinkUseFlg(false);
        //     // 監視・統制端末をレコードロックします。
        //     selectTermForUpdateMonitor(param);
        //     // 東OPCの災対・情報・お客様監視端末をレコードロックします。
        //     selectTermForUpdateMesrInfo(param);
        //     // 東OPCのお客様端末をレコードロックします。
        //     selectTermForUpdateCustomer(param);
        //     // 通常運用時
        //     if (!svreStatFlg) {
        //         // CWK2-0102PT2 追加行
        //         dblinkFlg = new Boolean(true);
        //         param.setDbLinkUseFlg(true);
        //         // 西OPCの災対・情報・お客様監視端末をレコードロックします。
        //         selectTermForUpdateMesrInfo(param);
        //         // 西OPCのお客様端末をレコードロックします。
        //         selectTermForUpdateCustomer(param);
        //     }
        // } else {
        //     param.setDbLinkUseFlg(false);
        //     // 監視・統制端末をレコードロックします。
        //     selectTermForUpdateMonitor(param);
        //     // 通常運用時
        //     if (!svreStatFlg) {
        //         // CWK2-0102PT2 追加行
        //         dblinkFlg = new Boolean(true);
        //         param.setDbLinkUseFlg(true);
        //         // 東OPCの災対・情報・お客様監視端末をレコードロックします。
        //         selectTermForUpdateMesrInfo(param);
        //         // 東OPCのお客様端末をレコードロックします。
        //         selectTermForUpdateCustomer(param);
        //     }
        //     param.setDbLinkUseFlg(false);
        //     // 西OPCの災対・情報・お客様監視端末をレコードロックします。
        //     selectTermForUpdateMesrInfo(param);
        //     // 西OPCのお客様端末をレコードロックします。
        //     selectTermForUpdateCustomer(param);
        // }

        // ビル追加・削除の場合
        if (null != updateBillInfoBO.getAddDelBillBO().getBillId()) {
            //  監視・統制端末をレコードロックします。
            param.setDbLinkUseFlg(false);
            // 監視・統制端末をレコードロックします。
            selectTermForUpdateMonitor(param);
        }
        // 装置追加・削除の場合
        if (!updateBillInfoBO.getUpdateBillInfoList().isEmpty()) {
            // III-V1-5-1 変更行
            //if (primeOpcSbtCd == OpsSbtCdConstants.EAST) {
            if (opcSbtCd == OpsSbtCdConstants.EAST) {
                param.setDbLinkUseFlg(false);
                // 東OPCの災対・情報・お客様監視端末をレコードロックします。
                selectTermForUpdateMesrInfo(param);
                // 東OPCのお客様端末をレコードロックします。
                selectTermForUpdateCustomer(param);
                // III-V1-5-1 削除行
                //// 通常運用時
                //if (!svreStatFlg) {
                // CWK2-0102PT2 追加行
                dblinkFlg = new Boolean(true);
                param.setDbLinkUseFlg(true);
                // 西OPCの災対・情報・お客様監視端末をレコードロックします。
                selectTermForUpdateMesrInfo(param);
                // 西OPCのお客様端末をレコードロックします。
                selectTermForUpdateCustomer(param);
                // III-V1-5-1 削除行
                //}
            } else {
                param.setDbLinkUseFlg(false);
                // III-V1-5-1 削除行
                //// 通常運用時
                //if (!svreStatFlg) {
                // CWK2-0102PT2 追加行
                dblinkFlg = new Boolean(true);
                param.setDbLinkUseFlg(true);
                // 東OPCの災対・情報・お客様監視端末をレコードロックします。
                selectTermForUpdateMesrInfo(param);
                // 東OPCのお客様端末をレコードロックします。
                selectTermForUpdateCustomer(param);
                // III-V1-5-1 削除行
                //}
                param.setDbLinkUseFlg(false);
                // 西OPCの災対・情報・お客様監視端末をレコードロックします。
                selectTermForUpdateMesrInfo(param);
                // 西OPCのお客様端末をレコードロックします。
                selectTermForUpdateCustomer(param);
            }
        }
       // 故障管理ID:0000550 修正終了
    }

    /**
     * <p>[概 要] 監視・統制端末をレコードロックします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0102PT2 対応により追加。</p>
     * @param param 端末管理レコードロックパラメータ
     * @throws SQLException SQL例外の場合
     */
    private void selectTermForUpdateMonitor(SelectTermForUpdateBO param) throws SQLException {
        // 監視・統制端末をロックします。
        ISelectDataAccessObject dao = new SelectTermForUpdateMonitorDAO(null);
        dao.select(conn, param);
    }

    /**
     * <p>[概 要] 災対・情報・お客様監視端末をレコードロックします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0102PT2 対応により追加。
     * @param param 端末管理レコードロックパラメータ
     * @throws SQLException SQL例外の場合
     */
    private void selectTermForUpdateMesrInfo(SelectTermForUpdateBO param) throws SQLException {
        // 災対・情報・お客様監視端末をロックします。
        ISelectDataAccessObject dao = new SelectTermForUpdateMesrInfoDAO(null);
        dao.select(conn, param);
    }

    /**
     * <p>[概 要] お客様端末をレコードロックします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0102PT2 対応により追加。</p>
     * @param param 端末管理レコードロックパラメータ
     * @throws SQLException SQL例外の場合
     */
    private void selectTermForUpdateCustomer(SelectTermForUpdateBO param) throws SQLException {
        // お客様端末をロックします。
        ISelectDataAccessObject dao = new SelectTermForUpdateCustomerDAO(null);
        dao.select(conn, param);
    }

    /**
     * <p>[概 要] 業拡ＳＣに属するビルだけで構成されているか判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0102PT2 対応により追加。</p>
     * @param param 端末管理レコードロックパラメータ
     * @return 判定結果（true: 業拡ＳＣに属するビルだけで構成されている / false: 左記以外）
     * @throws SQLException SQL例外の場合
     */
    private boolean isGyokakuOnly(UpdateBillInfoBO param) throws SQLException {
        // ＢＬＳＣビルの件数を取得します。
        ISelectDataAccessObject dao = new SelectBlScBillDAO(null);
        List list = (List)dao.select(conn, param);
        if (list.size() > 0) {
            Integer count = (Integer)list.get(0);
            if (count.intValue() == 0) {
                return true;
            }
        }
        return false;
    }

    /**
     * <p>[概 要] ビルＩＤに紐付くサービスセンタＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2009/10/5 故障管理ID:0000634 追加<p>
     * @param sccdgetbo 更新ビル詳細データ
     * @throws SQLException SQL例外
     * @return scCd サービスセンタCD
     */
    protected int selectScCd(UpdateBillDetailBO sccdgetbo) throws SQLException {

        HintClause hintClauseSel = new HintClause();
        hintClauseSel.clear();
        SelectClause selClause = new SelectClause();
        selClause.clear();
        WhereClause where = new WhereClause();
        where.clear();

        // ヒント句です。
        hintClauseSel.setAccessPath("INDEX(BILL E_KIKIBILL_N1)");
        hintClauseSel.setComment(HINT_SEL);

        // 簡易SELECT文を発行します。
        // SELECT文の項目です。
        selClause.column("BILL.A_SC_CD");
        // 検索条件です。
        // ビルリストから取得したビルＩＤをＳＱＬの条件に設定する。
        where.stringColumn("BILL.A_BILL_ID").equal(sccdgetbo.getUpdateBillId());
        where.intColumn("BILL.A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);

        Iterator it = SimpleSQLExecuter.select(conn, "E_KIKIBILL BILL", selClause,
        where, hintClauseSel).iterator();

        int scCd = NullValueConstants.INT_NULL;

        // 取得結果は必ずひとつとなる。
        if (it.hasNext()) {
            scCd =
            (((BigDecimal)((HashMap)it.next()).get("A_SC_CD")).intValue());
        }

        if (MHH.isDebug()) {
            MHH.debug("対象設定端末に紐付くサービスエリアＣＤ=" + scCd);
        }

        return scCd;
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
 * $Log: TermManageUpdateBC.java,v $
 * Revision 1.5  2017/06/26 04:18:26  chin
 * III-V1-5-1 変更 CDレビュー反映（不要な激甚フラグの修正を削除）
 *
 */