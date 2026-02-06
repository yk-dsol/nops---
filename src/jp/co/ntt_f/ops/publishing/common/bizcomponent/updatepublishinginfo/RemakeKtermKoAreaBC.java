package jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo;

import java.util.Iterator;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.sql.SQLException;
import java.math.BigDecimal;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.base.message.eis.items.common.OpcSbtCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.BusyoNm;
import jp.co.ntt_f.ops.base.message.eis.items.node.CompanyNm;
import jp.co.ntt_f.ops.base.message.eis.items.node.EisUserId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.message.eis.items.node.TermId;
import jp.co.ntt_f.ops.base.message.eis.items.node.UserKbnCd;
import jp.co.ntt_f.ops.base.message.eis.items.node.UserName;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.message.eis.node.ChatteringCancelInfoReqBO;
import jp.co.ntt_f.ops.message.eis.node.items.BillId;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoId;
import jp.co.ntt_f.ops.message.eis.node.group.ChatteringCancelInfoEis;
import jp.co.ntt_f.ops.message.eis.node.group.ChatteringCancelInfoListEis;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingCommunicationBC;
// CWK2-0132SP 削除開始
//import jp.co.ntt_f.ops.publishing.bizcomponent.support.supporthistory.supporthistory.ManyMaskInfoBO;
//import jp.co.ntt_f.ops.publishing.bizcomponent.support.supporthistory.supporthistory.ManyMaskInfoListBO;
//import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.severedestruction.SevereDestructionManager;
// CWK2-0132SP 削除終了
import jp.co.ntt_f.ops.publishing.common.services.bizobject.ChatteringCancelInfoBO;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.publishing.common.services.station.AlarmPublisherManager;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.DeleteHaisinsakiDAO;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.DeleteKtermKoAreaPinDAO;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.DeleteKtermKoAreaSpareDAO;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.InsertHaisinsakiDAO;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.InsertKtermKoAreaDAO;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.InsertKtermKoAreaPinDAO;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.InsertKtermKoAreaSpareDAO;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.SelectPinpointTermDAO;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.UpdateDisconnectTermDAO;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.UpdateInitLoadKbnCdDAO;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.UpdateInitLoadKbnCdSpareDAO;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.UpdateKansiFlgDAO;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.UpdateMonitorBaseSpareInfoDAO;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.UpdatePublishingParameterBO;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.UpdateSpareMonitorSttnDAO;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.UpdateTermPosDAO;
//CWK2-0132SP 修正開始
//import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
//CWK2-0132SP 修正終了
import jp.co.ntt_f.ops.common.constants.KTermSbtConstants;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.TermPosCdConstants;
import jp.co.ntt_f.ops.common.constants.InitLoadKbnCdConstants;

/**
 * <p>[概 要] 監視端末用配信情報を更新します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/02/15 CWK2-0089SI3 対応。<br>
 *            2006/4/19 CWK2-0230PT 対応。<br>
 *            2006/4/21 CWK2-0132SP 対応。<br>
 *            2017/06/01 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 戸谷 孝太郎
 * @author 2006/2/15 大藪 有理 CWK2-0089SI3 リソース改善
 * @author 2006/4/19 戸谷 孝太郎 CWK2-0230PT バグ修正
 * @author 2006/4/21 戸谷 孝太郎 CWK2-0132SP バグ修正
 * @author 2017/06/01 陳 ろ III-V1-5-1 変更。
 * @see AbstractPublishingCommunicationBC
 */
public final class RemakeKtermKoAreaBC extends AbstractPublishingCommunicationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RemakeKtermKoAreaBC.java,v 1.4 2017/06/13 08:47:24 chin Exp $";

    /**
     * 実行機能IDです。
     */
    private static final String FUNCTION_ID = "B0136";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "監視端末用配信情報更新機能";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(RemakeKtermKoAreaBC.class);

    /**
     * コネクションです。
     */
    private DBConnection conn;

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "RemakeKtermKoAreaBC";

    /**
     * ヒント句 (DELETE) です。
     */
    private static final String HINT_DEL =
        DBUtil.createDelHintComment(PGNAME);

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL =
        DBUtil.createSelHintComment(PGNAME);

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD =
        DBUtil.createUpdHintComment(PGNAME);

// CWK2-0132SP 削除開始
//    /**
//     * 多発警報設定の解除情報を取得するキーです。
//     */
//    public static final String CANCEL_CHATTERING_INFO_REMAKE = "CANCEL_CHATTERING_INFO_REMAKE";
// CWK2-0132SP 削除終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public RemakeKtermKoAreaBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 監視端末用配信情報を更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 開始<<<<<<<<");
        }

        // コネクションの取得
        conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        Object obj = context.get(ICsMessage.REQUEST_MESSAGE_KEY);

        AbstractCsMessage reqMessage = null;
        UpdatePublishingParameterBO param = new UpdatePublishingParameterBO();

        // CWK2-0230PT 修正開始
//        if (obj != null) {
//            reqMessage = (AbstractCsMessage)obj;
//            param.setRecUpdateId(reqMessage.getPersonalUserId());
//
//        } else {
//            param.setRecUpdateId(FUNCTION_ID);
//        }

        if (obj != null) {
            reqMessage = (AbstractCsMessage)obj;
            param.setRecUpdateId(reqMessage.getPersonalUserId());
        }

        if (param.getRecUpdateId() == null) {
            param.setRecUpdateId(FUNCTION_ID);
        }
        // CWK2-0230PT 修正終了

        if (MHH.isDebug()) {
            MHH.debug("param = " + param.toString());
        }

        // 監視端末用個別区域を初期化
        remakeKtermKoArea(param);

        // ピンポイント端末の監視端末用個別区域設定を更新
        updateKtermKoAreaPinpoint(param);

        // 初期ロード区分CDを更新
        UpdateInitLoadKbnCdDAO updInitLoadKbnCd
                = new UpdateInitLoadKbnCdDAO(FUNCTION_NAME, param.getRecUpdateId());
        try {
            updInitLoadKbnCd.update(conn, param);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        // 個別監視フラグを更新
        UpdateKansiFlgDAO updKansiFlg
                = new UpdateKansiFlgDAO(FUNCTION_NAME, param.getRecUpdateId());
        try {
            updKansiFlg.update(conn, param);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        // 端末状態を更新
        UpdateTermPosDAO updTermPos
                = new UpdateTermPosDAO(FUNCTION_NAME, param.getRecUpdateId());
        try {
            updTermPos.update(conn, param);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        // 予備端末の監視端末用個別区域設定を更新
        updateKtermKoAreaSpare(param);

        // 警報配信先を再作成
        remakeHaisinsaki(param);

        // 多発警報設定解除情報を検索
        // III-V1-5-1 削除行
        //DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        ArrayList resultAl = new ArrayList();
        // III-V1-5-1 削除行
        //param.setUseSchemaName(dscProxy.getPrimarySchema() + ".");

        SelectChatteringCancelKtermTroubleDAO selChatteringCancelKtermTrouble
                = new SelectChatteringCancelKtermTroubleDAO(FUNCTION_NAME, param.getRecUpdateId());
        SelectChatteringCancelKtermPowerfailDAO selChatteringCancelKtermPowerfail
                = new SelectChatteringCancelKtermPowerfailDAO(FUNCTION_NAME, param.getRecUpdateId());
        SelectChatteringCancelSpareTroubleDAO selChatteringCancelSpareTrouble
                = new SelectChatteringCancelSpareTroubleDAO(FUNCTION_NAME, param.getRecUpdateId());
        SelectChatteringCancelSparePowerfailDAO selChatteringCancelSparePowerfail
                = new SelectChatteringCancelSparePowerfailDAO(FUNCTION_NAME, param.getRecUpdateId());
        SelectChatteringCancelPinDAO selChatteringCancelPin
                = new SelectChatteringCancelPinDAO(FUNCTION_NAME, param.getRecUpdateId());

        try {
            resultAl.addAll(selChatteringCancelKtermTrouble.select(conn, param));
            resultAl.addAll(selChatteringCancelKtermPowerfail.select(conn, param));
            resultAl.addAll(selChatteringCancelSpareTrouble.select(conn, param));
            resultAl.addAll(selChatteringCancelSparePowerfail.select(conn, param));
            resultAl.addAll(selChatteringCancelPin.select(conn, param));

            // III-V1-5-1 削除開始
//            // 激甚時はセカンダリスキーマの多発警報設定を検索する
//            if (PublishingUtil.isSvreOpretion()) {
//                param.setUseSchemaName(dscProxy.getSecondarySchema() + ".");
//                resultAl.addAll(selChatteringCancelKtermTrouble.select(conn, param));
//                resultAl.addAll(selChatteringCancelKtermPowerfail.select(conn, param));
//                resultAl.addAll(selChatteringCancelSpareTrouble.select(conn, param));
//                resultAl.addAll(selChatteringCancelSparePowerfail.select(conn, param));
//                resultAl.addAll(selChatteringCancelPin.select(conn, param));
//            }
            // III-V1-5-1 削除終了

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);

        }

        // 多発警報設定解除情報をソート
        ArrayList sortList = sortChatteringCancelInfoList(resultAl);

        if (sortList.size() > 0) {
            // 多発警報設定を削除
            deleteChattering(sortList);

        // CWK2-0132SP 修正開始
//            SevereDestructionManager manager = SevereDestructionManager.getInstance();
//            if (manager.getGekijinFlg() == GekijinFlgConstants.USUALLY_OPERATION) {
//                // 多発警報設定の解除情報を編集
//                editCancelChatteringInfo(sortList);
//            }
        // CWK2-0132SP 修正終了

            // 多発警報設定解除要求電文を送信
            sendChatteringCancelInfoRequest(reqMessage, sortList);
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 終了>>>>>>>>");
        }
    }

    /**
     * <p>[概 要] 監視端末用個別区域を初期化します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 更新情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void remakeKtermKoArea(UpdatePublishingParameterBO param)
        throws BusinessComponentException {

        try {
            // 監視端末用個別区域を削除
            HintClause hintClause = new HintClause();
            WhereClause where = new WhereClause();
            hintClause.setComment(HINT_DEL);
            where.clear();

            SimpleSQLExecuter.delete(conn, "E_KTERM_KOAREA", where, hintClause);


            // 監視端末用個別区域を初期化
            InsertKtermKoAreaDAO insKtermKoArea
                  = new InsertKtermKoAreaDAO(FUNCTION_NAME, param.getRecUpdateId());
            insKtermKoArea.insert(conn, param);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }
    }

    /**
     * <p>[概 要] ピンポイント端末の監視端末用個別区域設定を更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 更新情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void updateKtermKoAreaPinpoint(UpdatePublishingParameterBO param)
        throws BusinessComponentException {

        try {

            // ピンポイント端末を検索
            ArrayList resultPinTermAl;
            SelectPinpointTermDAO selPinpointTerm
                    = new SelectPinpointTermDAO(FUNCTION_NAME, param.getRecUpdateId());
            resultPinTermAl = (ArrayList)selPinpointTerm.select(conn, null);


            TerminalBO pinTermInfo = new TerminalBO();
            pinTermInfo.setRecUpdateId(param.getRecUpdateId());

            DeleteKtermKoAreaPinDAO delKtermKoAreaPin
                    = new DeleteKtermKoAreaPinDAO(FUNCTION_NAME, param.getRecUpdateId());

            InsertKtermKoAreaPinDAO insKtermKoAreaPin
                    = new InsertKtermKoAreaPinDAO(FUNCTION_NAME, param.getRecUpdateId());

            // ピンポイント端末の監視端末用個別区域を更新
            for (int i = 0; i < resultPinTermAl.size(); i++) {
                pinTermInfo.setTermId((String)resultPinTermAl.get(i));

                delKtermKoAreaPin.delete(conn, pinTermInfo);
                insKtermKoAreaPin.insert(conn, pinTermInfo);
            }

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }
    }

    /**
     * <p>[概 要] 予備端末の監視端末用個別区域設定を更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 更新情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void updateKtermKoAreaSpare(UpdatePublishingParameterBO param)
        throws BusinessComponentException {

        try {
            HintClause hintClause = new HintClause();
            WhereClause where = new WhereClause();


            // 予備端末を検索
            SelectClause selClause = new SelectClause();
            selClause.column("A_TERM_ID");
            selClause.column("A_TERM_POS_CD");

            hintClause.clear();
            hintClause.setComment(HINT_SEL);

            where.clear();
            where.intColumn("A_KTERM_SBT").equal(KTermSbtConstants.SPARE);

            Iterator it = SimpleSQLExecuter.select(conn, "E_TERM", selClause, where, hintClause).iterator();

            HashMap data = new HashMap();
            TerminalBO termInfo = new TerminalBO();

            // 予備端末が存在しない場合、予備端末切替は行わない
            if (it.hasNext()) {
                data = (HashMap)it.next();
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("予備端末が存在しない為、予備端末個別区域更新処理を停止します");
                }
                return;
            }

            termInfo.setTermId((String)data.get("A_TERM_ID"));
            termInfo.setTermPosCd(((BigDecimal)data.get("A_TERM_POS_CD")).intValue());
            termInfo.setRecUpdateId(param.getRecUpdateId());

            // 監視端末の予備端末管理IDを初期化
            UpdateMonitorBaseSpareInfoDAO updateTermSpare
                    = new UpdateMonitorBaseSpareInfoDAO(FUNCTION_NAME, param.getRecUpdateId());
            updateTermSpare.update(conn, param);

            // 異常端末に予備端末切替情報を更新
            UpdateDisconnectTermDAO updTermDisconnectTerm
                    = new UpdateDisconnectTermDAO(FUNCTION_NAME, param.getRecUpdateId());
            updTermDisconnectTerm.update(conn, termInfo);

            // 予備端末の個別区域設定を削除
            DeleteKtermKoAreaSpareDAO delKtermKoAreaSpare
                    = new DeleteKtermKoAreaSpareDAO(FUNCTION_NAME, param.getRecUpdateId());
            delKtermKoAreaSpare.delete(conn, termInfo);

            // 予備端末の個別区域設定を登録
            int count = 0;
            InsertKtermKoAreaSpareDAO insKtermKoAreaSpare
                    = new InsertKtermKoAreaSpareDAO(FUNCTION_NAME, param.getRecUpdateId());
            count = insKtermKoAreaSpare.insert(conn, termInfo);

            // 予備端末の初期ロード区分CDを更新
            if (count > 0) {
                UpdateClause updClause = new UpdateClause();
                updClause.clear();
                updClause.intColumn("A_INIT_LOAD_KBN_CD").setValue(InitLoadKbnCdConstants.ALL);
                updClause.stringColumn("A_REC_UPDATE_ID").setValue(param.getRecUpdateId());
                updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();

                hintClause.clear();
                hintClause.setComment(HINT_UPD);

                where.clear();
                where.stringColumn("A_TERM_ID").equal(termInfo.getTermId());

                SimpleSQLExecuter.update(conn, "E_TERM", updClause, where, hintClause, false);

            } else {
                UpdateInitLoadKbnCdSpareDAO updInitLoadKbnCdSpare
                        = new UpdateInitLoadKbnCdSpareDAO(FUNCTION_NAME, param.getRecUpdateId());
                updInitLoadKbnCdSpare.update(conn, param);
            }

            // 予備端末の監視状態を更新
            if (count == 0) {
                termInfo.setKansiFlg(KansiFlagConstants.BASIC);

                if (termInfo.getTermPosCd() == TermPosCdConstants.BASIC
                        || termInfo.getTermPosCd() == TermPosCdConstants.INDIVIDUAL) {
                    termInfo.setTermPosCd(TermPosCdConstants.BASIC);

                }

            } else {
                termInfo.setKansiFlg(KansiFlagConstants.INDIVIDUAL);

                if (termInfo.getTermPosCd() == TermPosCdConstants.BASIC
                        || termInfo.getTermPosCd() == TermPosCdConstants.INDIVIDUAL) {
                    termInfo.setTermPosCd(TermPosCdConstants.INDIVIDUAL);

                } else {
                    termInfo.setTermPosCd(TermPosCdConstants.TROUBLE);
                }
            }

            UpdateSpareMonitorSttnDAO updSpareMonitorSttn
                    = new UpdateSpareMonitorSttnDAO(FUNCTION_NAME, param.getRecUpdateId());
            updSpareMonitorSttn.update(conn, termInfo);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }
    }

    /**
     * <p>[概 要] 警報配信先を再作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 更新情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void remakeHaisinsaki(UpdatePublishingParameterBO param)
        throws BusinessComponentException {

        try {
            // 警報配信先を削除
            DeleteHaisinsakiDAO delHaisinsaki
                    = new DeleteHaisinsakiDAO(FUNCTION_NAME, param.getRecUpdateId());
            delHaisinsaki.delete(conn, null);

            // 警報配信先を登録
            InsertHaisinsakiDAO insHaisinsaki
                    = new InsertHaisinsakiDAO(FUNCTION_NAME, param.getRecUpdateId());
            insHaisinsaki.insert(conn, param);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }
    }

    /**
     * <p>[概 要] 多発警報設定解除情報リストをソートします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param list 多発警報設定解除情報リスト
     * @return ソートされた多発警報設定解除情報リスト
     */
    private ArrayList sortChatteringCancelInfoList(ArrayList list) {

        int size = list.size();

        String[] termIdList = new String[size];

        for (int i = 0; i < size; i++) {
            termIdList[i] = ((ChatteringCancelInfoBO)list.get(i)).getTermId();
        }

        int idx;
        int compareResult;
        String termId;
        int[] idxList = new int[size];

        for (int i = 0; i < size; i++) {
            idx = 0;
            termId = termIdList[i];

            for (int j = 0; j < size; j++) {
                compareResult = termId.compareTo(termIdList[j]);

                if (compareResult > 0) {
                    idx++;

                } else if (compareResult == 0) {
                    if (i > j) {
                        idx++;
                    }
                }
            }

            idxList[i] = idx;
        }

        Object[] objList = new Object[size];
        for (int i = 0; i < size; i++) {
            objList[idxList[i]] = list.get(i);
        }

        return new ArrayList(Arrays.asList(objList));
    }

    /**
     * <p>[概 要] 多発警報設定を削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param list 多発警報設定解除情報リスト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void deleteChattering(ArrayList list)
        throws BusinessComponentException {

        HintClause hintClause = new HintClause();
        hintClause.setComment(HINT_DEL);

        WhereClause where = new WhereClause();

        ChatteringCancelInfoBO chatteringCancelInfo;

        int size = list.size();
        //CWK2-0089SI3 修正開始
        //for (int i = 0; i < size; i++) {
        //    chatteringCancelInfo = (ChatteringCancelInfoBO)list.get(i);

        //    where.clear();
        //    where.longColumn("A_CHATTERING_ID").equal(chatteringCancelInfo.getChatteringId());

        //    try {
        //        SimpleSQLExecuter.delete(conn, "E_CHATTERING", where, hintClause);

        //    } catch (SQLException e) {
        //        throw new BusinessComponentException(e.getMessage(), e);
        //    }
        //}
        try {

            for (int i = 0; i < size; i++) {

                chatteringCancelInfo = (ChatteringCancelInfoBO)list.get(i);

                where.clear();
                where.longColumn("A_CHATTERING_ID").equal(chatteringCancelInfo.getChatteringId());

                SimpleSQLExecuter.delete(conn, "E_CHATTERING", where, hintClause);
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        //CWK2-0089SI3 修正終了
    }

    /**
     * <p>[概 要] 多発警報設定の解除情報を編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0132SP対応により削除。</p>
     * @param list 多発警報設定解除情報
     */
//    private void editCancelChatteringInfo(ArrayList list) {
//
//        ManyMaskInfoListBO manyMaskInfoList = new ManyMaskInfoListBO();
//        ManyMaskInfoBO manyMaskInfo;
//
//        int size = list.size();
//        for (int i = 0; i < size; i++) {
//            manyMaskInfo = (ManyMaskInfoBO)list.get(i);
//
//            manyMaskInfo.setSetKaiFlg(0);
//            manyMaskInfoList.addList(manyMaskInfo);
//        }
//
//        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
//        manyMaskInfoList.setOpcSbtCd(dscProxy.getPrimaryOpcSbtCd());
//
//        getBusinessComponentContext().put(
//                CANCEL_CHATTERING_INFO_REMAKE, manyMaskInfoList);
//    }

    /**
     * <p>[概 要] 多発警報設定解除情報送信要求電文を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/01 III-V1-5-1 変更。</p>
     * @param reqMessage 要求電文
     * @param list 多発警報設定解除情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void sendChatteringCancelInfoRequest(AbstractCsMessage reqMessage, ArrayList list)
        throws BusinessComponentException {

        // 多発警報設定解除要求電文を作成
        ChatteringCancelInfoReqBO message = new ChatteringCancelInfoReqBO();

        // 電文共通ヘッダを設定
        createPublishingEisMessage(message);
        // III-V1-5-1 追加行
        AlarmPublisherManager publishManager = AlarmPublisherManager.getInstance();
        if (reqMessage != null) {
            message.setEisUserId(new EisUserId(reqMessage.getUserId()));
            message.setPersonalUserId(new EisUserId(reqMessage.getPersonalUserId()));
            message.setPersonalUserName(new UserName(reqMessage.getPersonalUserName()));
            message.setCompanyNm(new CompanyNm(reqMessage.getCompanyNm()));
            message.setBusyoNm(new BusyoNm(reqMessage.getBusyoNm()));
            message.setTermId(new TermId(reqMessage.getTermId()));
            message.setUserKbnCd(new UserKbnCd(reqMessage.getUserKbnCd()));
            // III-V1-5-1 追加開始
            // 東西OPC識別CDを取得
            int opcSbtCd = publishManager.getOpcSbtCd(reqMessage.getTermId());
            message.setOpcSbtCd(new OpcSbtCd(opcSbtCd));
            // III-V1-5-1 追加終了
        }
        message.setSenderFunctionId(new SenderFunctionId(FUNCTION_ID));
        message.setSenderFunctionName(new SenderFunctionName(FUNCTION_NAME));

        // 業務固有項目を設定
        ChatteringCancelInfoBO chatteringCancelInfo;

        ChatteringCancelInfoListEis infoListEis = new ChatteringCancelInfoListEis();
        ChatteringCancelInfoEis infoEis;

        int size = list.size();
        for (int i = 0; i < size; i++) {
            chatteringCancelInfo = (ChatteringCancelInfoBO)list.get(i);

            infoEis = new ChatteringCancelInfoEis();
            infoEis.setTermId(new TermId(chatteringCancelInfo.getTermId()));
            infoEis.setBillId(new BillId(chatteringCancelInfo.getBillId()));
            infoEis.setGenId(new KeihoId(chatteringCancelInfo.getHaKeihoId()));

            infoListEis.add(infoEis);
        }
        message.setChatteringCancelInfoListEis(infoListEis);


        // 多発警報設定解除要求電文を全配信サーバに送信
        try {
            eisBroadcast(getBusinessComponentContext(), message);

        } catch (EscapeBusinessComponentException e) {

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
 * $Log: RemakeKtermKoAreaBC.java,v $
 * Revision 1.4  2017/06/13 08:47:24  chin
 * III-V1-5-1 変更 コーディング完了(プライマリスキーマ名固定取得箇所の修正)
 *
 */
