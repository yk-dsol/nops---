package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupmonitorpattern;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.common.constants.KansipCdConstants;
import jp.co.ntt_f.ops.common.constants.KansipHenkoFlgConstants;
import jp.co.ntt_f.ops.common.constants.KansipUnyoFlgConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupmonitorpattern.SetupMonitorPatternBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.ntt_f.ops.publishing.common.services.db.UpdateInitLoadKbnMonitorTermDAO;
import jp.co.ntt_f.ops.publishing.common.services.util.DRChangeExclusCtrlUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視パターン切替処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/02/17 CWK2-0089 SI3 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 木下 章子
 * @author 2006/2/17 瀧宮 善正 CWK2-0089 SI3 リソ－ス改善
 */
public final class SetupMonitorPatternCngPtnBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupMonitorPatternCngPtnBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SETUP_MONITOR_PATTERN_CNG_PTN_BC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupMonitorPatternCngPtnBC.class);

    /**
     * ヒント句(UPDATE)です。
     */
    private String hintComment = DBUtil.createUpdHintComment(this.getClass().getName());

    /**
     * ヒント句(SELECT)です。
     */
    private String hintCommentSel = DBUtil.createSelHintComment(this.getClass().getName());

    /**
     * 監視パターン管理情報格納リストです。
     */
    private List knsPtnInfoList = null;

    /**
     * 監視区域情報格納リストです。
     */
    private List knsAreaInfoList = null;

    /**
     * 監視警報区分情報格納リストです。
     */
    private List knsKeiKbnInfoList = null;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SetupMonitorPatternCngPtnBC(BusinessComponentContext context) {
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

        SelectClause selClause = new SelectClause();
        InsertClause insClause = new InsertClause();
        UpdateClause updClause = new UpdateClause();
        HintClause hintClause = new HintClause();
        WhereClause where = new WhereClause();

        try {
            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            AbstractCsMessage req = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            // 電文返信用BOの作成
            SetupMonitorPatternBO resMessage = new SetupMonitorPatternBO();
            resMessage = (SetupMonitorPatternBO)req;

            // 激甚切替画面からの処理との排他制御をおこなうため、監視パターンＣＤが運用中のレコードをロックします。
            // SELECT ～ FOR UPDATE でロックします。
            DRChangeExclusCtrlUtil.getUnyoKansipCdWait(conn);

            // 切替先のパターンが妥当かどうかチェックします。
            // 名称＝’’または、画面の名称＜＞ＤＢの名称の場合は EscapeBusinessComponentException をスローします。
            where.clear();
            updClause.clear();
            hintClause.clear();
            hintClause.setComment(hintCommentSel);
            selClause.column("A_KANSIP_NM");

            where.stringColumn("A_KANSIP_CD").equal(resMessage.getKansipCd());
            // 監視パターン名を取得します。
            Iterator it = SimpleSQLExecuter.select(
                    conn, "E_KANSI_PTN", selClause, where, hintClause).iterator();

            String kansiipNm = null;
            if (it.hasNext()) {
                kansiipNm = ((String)(((HashMap)it.next()).get("A_KANSIP_NM"))).trim();
            }
            // 監視パターン名（ＤＢ）＝ＮＵＬＬ、または、監視パターン名（ＤＢ）＜＞監視パターン名（画面）
            if (kansiipNm == null || !kansiipNm.equals(resMessage.getKansipNm())) {

                if (MHH.isDebug()) {
                    MHH.debug("監視パターンＣＤ（切替先） = '" + resMessage.getKansipCd()
                            + "', 監視パターン名（切替先） = '" + kansiipNm
                            + "' が不正のため処理を終了します。");
                }
                // 監視パターンＣＤ（保存先）が運用中のため EscapeBusinessComponentException をスローします。
                resMessage.setDialogMessageId("CB09009");
                resMessage.setDialogMessage(MessageHandlerUtil.getMessage("CB09009"));
                resMessage.setProcessResult(ProcessResultConstants.ERROR);
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resMessage);
                throw new EscapeBusinessComponentException();

            }

            //変更された端末を取得します。
            Set changeTermSet = new HashSet();

            //初期ロード用に、変更された端末管理Enのレコードに初期ロード区分FLGをONにセットする
            //変更された端末管理IDを取得
            SelectSetupMonitorPatternKnsKeiKbnOffDAO offDao
                  = new SelectSetupMonitorPatternKnsKeiKbnOffDAO(req.getPersonalUserId());

            Iterator itr;
            itr = offDao.select(conn, resMessage).iterator();

            // 警報確認フラグＯＦＦで変更のあった端末管理ＩＤを追加
            while (itr.hasNext()) {
                changeTermSet.add(itr.next());
            }

            //変更された端末管理IDを取得
            SelectSetupMonitorPatternKnsKeiKbnOnDAO onDao
                  = new SelectSetupMonitorPatternKnsKeiKbnOnDAO(req.getPersonalUserId());

            itr = onDao.select(conn, resMessage).iterator();
            // 警報確認フラグＯＮで変更のあった端末管理ＩＤを追加
            while (itr.hasNext()) {
                changeTermSet.add(itr.next());
            }

            if (MHH.isDebug()) {
               MHH.debug("changeTermSet:" + changeTermSet);
            }

            // 監視端末、統制措置者端末ユーザ用 初期ロードフラグ更新処理
            UpdateInitLoadKbnMonitorTermDAO updateDao =
                new UpdateInitLoadKbnMonitorTermDAO(FUNCTION_NAME, req.getPersonalUserId());

            //端末管理更新処理(変更のあった端末に初期ロード区分を立てる)
            itr = changeTermSet.iterator();

            //CWK2-0089 SI3 修正開始
//            while (itr.hasNext()) {

//                TerminalBO param = new TerminalBO();
//                param.setRecUpdateId(req.getPersonalUserId());  //個人ＩＤ
//                param.setTermId((String)itr.next());    // 端末管理ＩＤ

//                try {
//                    //UPDATE(端末管理)
//                    updateDao.update(conn, param, true);
//                } catch (SQLException e) {
//                    throw new BusinessComponentException(e.getMessage(), e);
//                }

//            }

            try {

                while (itr.hasNext()) {

                    TerminalBO param = new TerminalBO();
                    param.setRecUpdateId(req.getPersonalUserId());  //個人ＩＤ
                    param.setTermId((String)itr.next());    // 端末管理ＩＤ

                    //UPDATE(端末管理)
                    updateDao.update(conn, param, true);
                }
            } catch (SQLException e) {
                throw new BusinessComponentException(e.getMessage(), e);
            }
            //CWK2-0089 SI3 修正終了

            //監視パターン名称、修正区分更新
            where.clear();
            updClause.clear();
            hintClause.clear();
            hintClause.setComment(hintComment);
            updClause.stringColumn("A_KANSIP_NM").setValue(resMessage.getKansipNm());  //監視パターン名称
            updClause.intColumn("A_KANSIP_HENKO_FLG").setValue(KansipHenkoFlgConstants.FLAG_OFF);   //パターン修正区分
            updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
            updClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getPersonalUserId());
            where.stringColumn("A_KANSIP_CD").equal(KansipCdConstants.USINGPATTERN);       //監視パターンCD

            //UPDATE
            SimpleSQLExecuter.update(conn, "E_KANSI_PTN", updClause, where, hintClause, true);

            //現在運用中パターンの監視パターン.パターン運用フラグをOFFにする
            where.clear();
            updClause.clear();
            hintClause.clear();
            hintClause.setComment(hintComment);
            updClause.intColumn("A_KANSIP_UNYO_FLG").setValue(KansipUnyoFlgConstants.FLAG_OFF); //パターン修正区分
            updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
            updClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getPersonalUserId());
            where.intColumn("A_KANSIP_UNYO_FLG").equal(KansipUnyoFlgConstants.FLAG_ON);     //パターン運用フラグ = 1(運用中)

            //UPDATE
            SimpleSQLExecuter.update(conn, "E_KANSI_PTN", updClause, where, hintClause, true);

            //切替後に運用中となるパターンの監視パターン.パターン運用フラグをONにする
            where.clear();
            updClause.clear();
            hintClause.clear();
            hintClause.setComment(hintComment);
            updClause.intColumn("A_KANSIP_UNYO_FLG").setValue(KansipUnyoFlgConstants.FLAG_ON); //パターン修正区分
            updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
            updClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getPersonalUserId());
            where.stringColumn("A_KANSIP_CD").equal(resMessage.getKansipCd());        //監視パターンCD

            //UPDATE
            SimpleSQLExecuter.update(conn, "E_KANSI_PTN", updClause, where, hintClause, true);

            //監視パターン管理の取得
            SelectSetupMonitorPatternPtnManageDAO getMonitorPtnDao =
                new SelectSetupMonitorPatternPtnManageDAO(req.getPersonalUserId());
            //監視パターン管理情報のをワークにセット
            knsPtnInfoList = new ArrayList();
            knsPtnInfoList = (List)getMonitorPtnDao.select(conn, resMessage);

            //監視区域の取得
            SelectSetupMonitorPatternKnsAreaDAO knsAreaDao =
                new SelectSetupMonitorPatternKnsAreaDAO(req.getPersonalUserId());
            //監視区域情報のをワークにセット
            knsAreaInfoList = new ArrayList();
            knsAreaInfoList = (List)knsAreaDao.select(conn, resMessage);

            //監視警報区分の取得
            SelectSetupMonitorPatternKnsKeiKbnDAO knsKeiKbnDao =
                new SelectSetupMonitorPatternKnsKeiKbnDAO(req.getPersonalUserId());
            //監視警報区分情報のをワークにセット
            knsKeiKbnInfoList = new ArrayList();
            knsKeiKbnInfoList = (List)knsKeiKbnDao.select(conn, resMessage);

            //監視区域の削除
            where.clear();
            hintClause.clear();
            hintClause.setComment(hintComment);

            //条件(監視パターンCD(コンボボックス情報))
            where.stringColumn("A_KANSIP_CD").equal(KansipCdConstants.USINGPATTERN);

            //DELETE
            SimpleSQLExecuter.delete(conn, "E_KANSI_AREA", where, hintClause);

            //監視警報区分の削除
            where.clear();
            hintClause.clear();
            hintClause.setComment(hintComment);

            //条件(監視パターンCD(コンボボックス情報))
            where.stringColumn("A_KANSIP_CD").equal(KansipCdConstants.USINGPATTERN);

            //DELETE
            SimpleSQLExecuter.delete(conn, "E_KNS_KEI_KBN", where, hintClause);
            //監視パターン管理の削除
            where.clear();
            hintClause.clear();
            hintClause.setComment(hintComment);

            //条件(監視パターンCD)
            where.stringColumn("A_KANSIP_CD").equal(KansipCdConstants.USINGPATTERN);

            //DELETE
            SimpleSQLExecuter.delete(conn, "E_KANSI_PTN_M", where, hintClause);

            //監視パターン管理の登録
            if (knsPtnInfoList != null) {
                for (int i = 0; i < knsPtnInfoList.size(); i++) {
                    //監視パターン管理情報を1件取り出す
                    SetupMonitorPatternBO knsPtnManageBo = (SetupMonitorPatternBO)knsPtnInfoList.get(i);
                    insClause.clear();
                    hintClause.clear();
                    hintClause.setComment(hintComment);

                    //監視パターンCD
                    insClause.stringColumn("A_KANSIP_CD").setValue(KansipCdConstants.USINGPATTERN);
                    //端末グループID
                    insClause.longColumn("A_TERM_GID").setValue(knsPtnManageBo.getTermGid());
                    insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
                    insClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getPersonalUserId());

                    //INSERT
                    SimpleSQLExecuter.insert(conn, "E_KANSI_PTN_M", insClause, hintClause);
                }
            }


            //監視区域の登録
            List knsAreaList = new ArrayList();
            if (knsAreaInfoList != null) {
                for (int i = 0; i < knsAreaInfoList.size(); i++) {
                    //監視区域情報を1件取り出す
                    knsAreaList = (List)knsAreaInfoList.get(i);
                    insClause.clear();
                    hintClause.clear();
                    hintClause.setComment(hintComment);

                    //監視区域ID
                    insClause.longColumn("A_KANSI_ARE_ID")
                        .setValue(OracleSequenceGenerator.nextLongValue(conn, "A_KANSI_ARE_ID_SEQ"));
                    //監視パターンCD
                    insClause.stringColumn("A_KANSIP_CD").setValue(KansipCdConstants.USINGPATTERN);
                    //端末グループID
                    insClause.longColumn("A_TERM_GID").setValue(Long.parseLong((String)knsAreaList.get(0)));
                    //ブロック支店CD
                    insClause.intColumn("A_SITEN_CD").setValue(Integer.parseInt((String)knsAreaList.get(1)));
                    //県域支店CD
                    insClause.intColumn("A_EIGYO_CD").setValue(Integer.parseInt((String)knsAreaList.get(2)));
                    //サービスセンターCD
                    insClause.intColumn("A_SC_CD").setValue(Integer.parseInt((String)knsAreaList.get(3)));
                    insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
                    insClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getPersonalUserId());

                    //INSERT
                    SimpleSQLExecuter.insert(conn, "E_KANSI_AREA", insClause, hintClause);
                }
            }

            //監視警報区分の登録
            List knsKeiKbnList = new ArrayList();
            if (knsAreaInfoList != null) {
                for (int i = 0; i < knsKeiKbnInfoList.size(); i++) {
                    //監視区域情報を1件取り出す
                    knsKeiKbnList = (List)knsKeiKbnInfoList.get(i);
                    insClause.clear();
                    hintClause.clear();
                    hintClause.setComment(hintComment);

                    //監視警報区分ID
                    insClause.longColumn("A_K_KEIHO_KBN_ID")
                        .setValue(OracleSequenceGenerator.nextLongValue(conn, "A_K_KEIHO_KBN_ID_SEQ"));
                    //監視パターンCD
                    insClause.stringColumn("A_KANSIP_CD").setValue(KansipCdConstants.USINGPATTERN);
                    //端末グループID
                    insClause.longColumn("A_TERM_GID").setValue(Long.parseLong((String)knsKeiKbnList.get(0)));
                    //端末管理ID
                    insClause.stringColumn("A_TERM_ID").setValue((String)knsKeiKbnList.get(1));
                    //警報区分CD
                    insClause.intColumn("A_KEIHOU_KBN").setValue(Integer.parseInt((String)knsKeiKbnList.get(2)));
                    //警報確認FLG
                    insClause.intColumn("A_KEIHO_KAKUNIN_FLG").setValue(Integer.parseInt((String)knsKeiKbnList.get(3)));
                    insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
                    insClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getPersonalUserId());

                    //INSERT
                    SimpleSQLExecuter.insert(conn, "E_KNS_KEI_KBN", insClause, hintClause);
                }
            }

            //返信用電文のセット
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resMessage);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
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
 * $Log: SetupMonitorPatternCngPtnBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

