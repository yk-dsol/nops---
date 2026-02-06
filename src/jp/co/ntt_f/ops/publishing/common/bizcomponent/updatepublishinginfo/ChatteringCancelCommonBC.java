package jp.co.ntt_f.ops.publishing.common.bizcomponent.updatepublishinginfo;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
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
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.UpdatePublishingParameterBO;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
// CWK2-0048SI4 修正開始
//import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
// CWK2-0048SI4 修正終了
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupmonitorareacustterm.SetupMonitorAreaCustTermBO;
import jp.co.ntt_f.ops.message.eis.node.ChatteringCancelInfoReqBO;
import jp.co.ntt_f.ops.message.eis.node.group.ChatteringCancelInfoEis;
import jp.co.ntt_f.ops.message.eis.node.group.ChatteringCancelInfoListEis;
import jp.co.ntt_f.ops.message.eis.node.items.BillId;
import jp.co.ntt_f.ops.message.eis.node.items.KeihoId;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingCommunicationBC;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.severedestruction.SevereDestructionManager;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.ChatteringCancelInfoBO;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.publishing.common.services.station.AlarmPublisherManager;
//III-V1-5-1 削除行
//import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 多発警報設定情報更新汎用クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 新設中設備監視設定変更時、警報確認設定変更時、全国端末の区域設定変更時に呼ばれます。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/04/10 CWK2-0048 SI4 対応。 <br>
 *            2017/06/26 III-V1-5-1 変更。<br>
 *            2018/01/31 CWIII-0671 SI修正。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.12 $</p>
 * @author 上田 直樹
 * @author 2006/04/10 上間 祐芳 CWK2-0048 SI4 多発警報マスクが解除されないバグの対応
 * @author 2017/06/26 陳 ろ III-V1-5-1 変更
 * @author 2018/01/31 陳 ろ CWIII-0671 SI修正
 * @see AbstractPublishingCommunicationBC
 */

public final class ChatteringCancelCommonBC extends AbstractPublishingCommunicationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ChatteringCancelCommonBC.java,v 1.12 2017/07/05 05:30:57 t.tagashira Exp $";

    /**
     * 実行機能IDです。
     */
    private static final String FUNCTION_ID = "";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "多発警報設定情報汎用更新機能";

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "ChatteringCancelCommonBC";

    // CWK2-0048SI4 修正開始
//    /**
//     * コンテキストから設定対象の端末を取得するためのKEYです。
//     */
//    public static final String USERKBN_KEY = "UserKbn";

    /**
     * コンテキストから多発解除処理種別を取得するためのKEYです。
     */
    public static final String CHATTERING_CANCEL_KIND_KEY = "CHATTERING_CANCEL_KEY";

    /**
     * 監視端末（新設中設備監視設定）用の多発解除処理種別です。
     */
    public static final int CHATTERING_CANCEL_KTERM_NEW_EQUIP = 1;

    /**
     * 統制（警報確認設定）の多発解除処理種別です。
     */
    public static final int CHATTERING_CANCEL_CTRLTERM = 2;

    /**
     * お客様用の多発解除処理種別です。
     */
    public static final int CHATTERING_CANCEL_OKTERM = 3;

    /**
     * 災対・情報表示・お客様監視用の多発解除処理種別です。
     */
    public static final int CHATTERING_CANCEL_TSTERM = 4;
    // CWK2-0048SI4 修正終了

    /**
     * コンテキストから多発警報設定解除情報を取得するためのKEYです。
     */
    public static final String MASKINFO_KEY = "MaskInfo";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(ChatteringCancelCommonBC.class);

    /**
     * コネクションです。
     */
    private DBConnection conn;

    /**
     * HINTオブジェクトです。
     */
    private HintClause hint = new HintClause();

    /**
     * WHEREオブジェクトです。
     */
    private WhereClause where = new WhereClause();

    /**
     * ヒント句 (DELETE) です。
     */
    private String hintDel = DBUtil.createDelHintComment("ChatteringCancelCommonBC");

    /**
     * 多発警報設定解除情報ビジネスオブジェクトです。
     */
    private ChatteringCancelInfoBO infoBo = null;

    /**
     * データソースコントロールプロキシクラスのインスタンスです。
     */
    private DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public ChatteringCancelCommonBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 多発警報設定情報を更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/06/26 III-V1-5-1 変更。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 開始<<<<<<<<");
        }

        try {
            // コネクションの取得
            conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // ビジネスオブジェクトの取得
            AbstractCsMessage bo = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

            // CWK2-0048SI4 修正開始
            //// 対象端末の取得
            //int userKbn = ((Integer)context.get(USERKBN_KEY)).intValue();
            // 多発解除の処理種別取得
            int cancelKind = ((Integer)context.get(CHATTERING_CANCEL_KIND_KEY)).intValue();
            // CWK2-0048SI4 修正終了

            // 多発解除ＤＡＯ用パラメータ設定
            UpdatePublishingParameterBO param = new UpdatePublishingParameterBO();
            // CWK2-0048SI4 修正開始
            //param.setUserKbnCd(userKbn);
            // CWK2-0048SI4 修正終了
            param.setUseSchemaName(dscProxy.getPrimarySchema() + ".");
            String userId = bo.getPersonalUserId();

            // 解除情報格納配列
            ArrayList dataList = null;

            // CWK2-0048SI4 修正開始
            //if (userKbn == UserDivCdConstants.MONITORING_TERMINAL_USER) {
            if (cancelKind == CHATTERING_CANCEL_KTERM_NEW_EQUIP) {
            // CWK2-0048SI4 修正終了
                // 監視端末用多発警報設定解除対象情報取得
                ISelectDataAccessObject cancelDao
                    = new SelectChatteringCancelKtermNewEquipDAO(FUNCTION_NAME, userId);
                dataList = (ArrayList)cancelDao.select(conn, param);

                // III-V1-5-1 削除行
                //// セカンダリスキーマの多発警報設定を検索
                //dataList.addAll(addSecondaryList(cancelDao, param));

            // CWK2-0048SI4 修正開始
            //} else if (userKbn == UserDivCdConstants.REGULATION_TERMINAL_USER) {
            } else if (cancelKind == CHATTERING_CANCEL_CTRLTERM) {
            // CWK2-0048SI4 修正終了
                // 統制端末対象設定用多発警報設定解除対象情報取得
                param.setTermId(bo.getTermId());
                ISelectDataAccessObject cancelDao
                    = new SelectChatteringCancelCtrltermDAO(FUNCTION_NAME, userId);
                dataList = (ArrayList)cancelDao.select(conn, param);

                // III-V1-5-1 削除行
                //// セカンダリスキーマの多発警報設定を検索
                //dataList.addAll(addSecondaryList(cancelDao, param));

            // CWK2-0048SI4 修正開始
            //} else if (userKbn == UserDivCdConstants.CUSTOMER_USER) {
            } else if (cancelKind == CHATTERING_CANCEL_OKTERM) {
            // CWK2-0048SI4 修正終了
                // お客様端末用多発警報設定解除対象情報取得
                SetupMonitorAreaCustTermBO custBO = (SetupMonitorAreaCustTermBO)bo;
                param.setTermId(custBO.getTermManageId());
                ISelectDataAccessObject cancelDao
                    = new SelectChatteringCancelOktermDAO(FUNCTION_NAME, userId);
                dataList = (ArrayList)cancelDao.select(conn, param);

                // セカンダリスキーマの多発警報設定を検索
                dataList.addAll(addSecondaryList(cancelDao, param));

            // CWK2-0048SI4 修正開始
            //} else if (userKbn == UserDivCdConstants.RESCUE_TERMINAL_USER) {
            } else if (cancelKind == CHATTERING_CANCEL_TSTERM) {
            // CWK2-0048SI4 修正終了
                // 災対系端末用多発警報設定解除対象情報取得
                param.setTermId(bo.getTermId());
                // CWK2-0048SI4 修正開始
                // 災対系のＤＡＯの呼び出しの場合のみ、
                // ＤＡＯ用パラメータへ電文共通ヘッダのユーザ区分ＣＤを設定する
                param.setUserKbnCd(bo.getUserKbnCd());
                // CWK2-0048SI4 修正終了
                ISelectDataAccessObject cancelDao
                    = new SelectChatteringCancelTstermDAO(FUNCTION_NAME, userId);
                dataList = (ArrayList)cancelDao.select(conn, param);

                // セカンダリスキーマの多発警報設定を検索
                dataList.addAll(addSecondaryList(cancelDao, param));
            }

            // 多発警報設定解除対象情報削除
            int count = deleteChattering(dataList);
            // CWIII-0671 追加開始
            // 全国端末の場合逆OPCの多発警報設定解除対象情報も削除
            if (cancelKind == CHATTERING_CANCEL_OKTERM
                    || cancelKind == CHATTERING_CANCEL_TSTERM) {
                count += deleteSecondaryChattering(dataList);
            }
            // CWIII-0671 追加終了

            if (MHH.isDebug()) {
                MHH.debug("多発警報設定解除レコード数 : " + count);
            }

            if (count > 0) {
                // EIS電文経由で端末に通知
                sendChatteringCancelInfoRequest(bo, dataList);
            }
            // III-V1-5-1 削除開始
            //// 激甚状態フラグを取得
            //SevereDestructionManager manager = SevereDestructionManager.getInstance();

            //// 通常運用時以外は空のリストを返却
            //if (!(manager.getGekijinFlg() == GekijinFlgConstants.USUALLY_OPERATION)) {
                //dataList = null;
            //}
            // III-V1-5-1 削除終了

            // コンテキストに追加してビジネストランザクションへ返却
            context.put(MASKINFO_KEY, dataList);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 終了>>>>>>>>");
        }
    }

    /**
     * <p>[概 要] 多発警報設定の削除を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dataList 多発警報解除情報配列
     * @return 削除行数
     * @throws SQLException SQL実行例外
     */
    private int deleteChattering(ArrayList dataList) throws SQLException {

        hint.clear();
        hint.setComment(hintDel);

        // 解除対象レコード数
        int size = dataList.size();
        // 削除レコード数
        int count = 0;

        for (int cntList = 0; cntList < size; cntList++) {

            where.clear();
            infoBo = (ChatteringCancelInfoBO)dataList.get(cntList);
            where.longColumn("A_CHATTERING_ID").equal(infoBo.getChatteringId());

            // DELETE
            count += SimpleSQLExecuter.delete(conn, "E_CHATTERING", where, hint);
        }
        return count;
    }

    /**
     * <p>[概 要] 多発警報設定解除情報送信要求電文を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/31 III-V1-5-1 変更。</p>
     * @param reqMessage 要求電文
     * @param dataList 多発警報設定解除情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void sendChatteringCancelInfoRequest(AbstractCsMessage reqMessage, ArrayList dataList)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("EisBroadCast開始 >>>>>>");
        }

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

        int size = dataList.size();
        for (int i = 0; i < size; i++) {
            chatteringCancelInfo = (ChatteringCancelInfoBO)dataList.get(i);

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
            // 特に処理はなし。
        }
        if (MHH.isDebug()) {
            MHH.debug("EisBroadCast終了 <<<<<<");
        }
    }

    /**
     * <p>[概 要] セカンダリスキーマの多発警報設定を検索し、結果リストに追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特になし。</p>
     * @param dao 多発警報設定検索ＤＡＯ
     * @param bo 多発警報設定検索パラメータ格納ビジネスオブジェクト
     * @return セカンダリ多発警報設定検索結果コレクション
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private Collection addSecondaryList(ISelectDataAccessObject dao, UpdatePublishingParameterBO bo)
        throws SQLException {

        Collection col = new ArrayList();

        // III-V1-5-1 修正開始
        //if (PublishingUtil.isSvreOpretion()) {
        //    bo.setUseSchemaName(dscProxy.getSecondarySchema() + ".");
        //    col = dao.select(conn, bo);
        //}
        bo.setUseSchemaName(dscProxy.getSecondarySchema() + ".");
        col = dao.select(conn, bo);
        // III-V1-5-1 修正終了

        return col;
    }

    /**
     * <p>[概 要] 全国端末の場合逆OPCの多発警報設定の削除を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2018/01/31 CWIII-0671 新規。</p>
     * @param dataList 多発警報解除情報配列
     * @return 削除行数
     * @throws SQLException SQL実行例外
     */
    private int deleteSecondaryChattering(ArrayList dataList) throws SQLException {

        // DBコネクションからDBリンク名を取得する
        String dbLinkNm = conn.getDbLinkName();

        hint.clear();
        hint.setComment(hintDel);

        // 解除対象レコード数
        int size = dataList.size();
        // 削除レコード数
        int count = 0;

        for (int cntList = 0; cntList < size; cntList++) {

            where.clear();
            infoBo = (ChatteringCancelInfoBO)dataList.get(cntList);
            where.longColumn("A_CHATTERING_ID").equal(infoBo.getChatteringId());

            // DELETE
            count += SimpleSQLExecuter.delete(conn, "E_CHATTERING@" + dbLinkNm, where, hint);
        }
        return count;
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
 * $Log: ChatteringCancelCommonBC.java,v $
 * Revision 1.12  2017/07/05 05:30:57  t.tagashira
 * コメント誤りを修正
 *
 */