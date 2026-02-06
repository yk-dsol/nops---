package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.savemonitorpattern;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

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
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KansipCdConstants;
import jp.co.ntt_f.ops.common.constants.KansipHenkoFlgConstants;
import jp.co.ntt_f.ops.common.constants.KansipUnyoFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.savemonitorpattern.SaveMonitorPatternBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.ntt_f.ops.publishing.common.services.util.DRChangeExclusCtrlUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視パターン保存画面登録処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 木下 章子
 */
public final class SaveMonitorPatternSaveBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SaveMonitorPatternSaveBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SAVE_MONITOR_PATTERN_SAVE";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SaveMonitorPatternSaveBC.class);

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
     * ＤＢ件数です。
     */
    private int count = NullValueConstants.INT_NULL;

    /**
     * ヒントカラムです。
     */
    private HintClause hintClause = new HintClause();

    /**
     * 条件カラムです。
     */
    private WhereClause where = new WhereClause();

    /**
     * セレクトカラムです。
     */
    private SelectClause selClause = new SelectClause();

    /**
     * ORDER BYカラムです。
     */
    private OrderByClause ordClause = new OrderByClause();

    /**
     * Insertカラムです。
     */
    private InsertClause insClause = new InsertClause();

    /**
     * Updateカラムです。
     */
    private UpdateClause updClause = new UpdateClause();

    /**
     * ヒント句です。
     */
    private String hintComment = DBUtil.createUpdHintComment(this.getClass().getName());


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SaveMonitorPatternSaveBC(BusinessComponentContext context) {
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

        try {
            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            AbstractCsMessage req = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            // 電文返信用BOの作成
            SaveMonitorPatternBO patternBo = new SaveMonitorPatternBO();
            patternBo = (SaveMonitorPatternBO)req;

            if (MHH.isDebug()) {
                MHH.debug("SAVE_MONITOR_PATTERN_SAVE ビジネスコンポーネント：" + patternBo.toString());
            }

            if (req != null) {
                patternBo.setUserId(req.getUserId());
            }

            // 激甚切替画面からの処理との排他制御をおこなうため、監視パターンＣＤが運用中かを確認します。
            // 運用中の場合は、EscapeBusinessComponentException がスローされます。
            DRChangeExclusCtrlUtil.checkUnyoKansipCd(
                    context,
                    patternBo,
                    patternBo.getKansipCdCp(),
                    patternBo.getKansipCdCmb(),
                    DRChangeExclusCtrlUtil.UNYO_KANSIP_INSERT_ERR_MSG_ID);

            //監視状況表示画面が親画面の場合
            if (patternBo.getKansipCdCp().trim().equals(KansipCdConstants.USINGPATTERN)) {
                //運用中の基パターンの更新
                count = 0;
                where.clear();
                updClause.clear();
                hintClause.clear();
                hintClause.setComment(hintComment);
                //更新項目
                updClause.intColumn("A_KANSIP_UNYO_FLG").setValue(KansipUnyoFlgConstants.FLAG_OFF);
                updClause.intColumn("A_KANSIP_HENKO_FLG").setValue(KansipHenkoFlgConstants.FLAG_OFF);
                updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
                updClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getPersonalUserId());
                //条件
                where.intColumn("A_KANSIP_UNYO_FLG").equal(KansipUnyoFlgConstants.FLAG_ON);

                //UPDATE SQL発行
                count = SimpleSQLExecuter.update(conn, "E_KANSI_PTN", updClause, where, hintClause, true);

                //運用中のパターン（０）のパターン名を更新し、変更中フラグをＯＦＦにする
                count = 0;
                where.clear();
                updClause.clear();
                hintClause.clear();
                hintClause.setComment(hintComment);
                //更新項目
                updClause.stringColumn("A_KANSIP_NM").setValue(patternBo.getKansipNm());
                updClause.intColumn("A_KANSIP_HENKO_FLG").setValue(KansipHenkoFlgConstants.FLAG_OFF);
                updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
                updClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getPersonalUserId());
                // 運用中パターンＣＤ
                where.stringColumn("A_KANSIP_CD").equal(KansipCdConstants.USINGPATTERN);

                //UPDATE SQL発行
                count = SimpleSQLExecuter.update(conn, "E_KANSI_PTN", updClause, where, hintClause, true);

                //保存先のパターン（コンボのＣＤ）のパターン名称を更新し、運用中フラグをＯＮにする
                count = 0;
                where.clear();
                updClause.clear();
                hintClause.clear();
                hintClause.setComment(hintComment);
                //更新項目
                updClause.stringColumn("A_KANSIP_NM").setValue(patternBo.getKansipNm());
                updClause.intColumn("A_KANSIP_HENKO_FLG").setValue(KansipHenkoFlgConstants.FLAG_OFF);
                updClause.intColumn("A_KANSIP_UNYO_FLG").setValue(KansipUnyoFlgConstants.FLAG_ON);
                updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
                updClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getPersonalUserId());
                // 保存先パターンＣＤ
                where.stringColumn("A_KANSIP_CD").equal(patternBo.getKansipCdCmb());

                //UPDATE SQL発行
                count = SimpleSQLExecuter.update(conn, "E_KANSI_PTN", updClause, where, hintClause, true);

            } else {

                //保存先のパターン（コンボのＣＤ）のパターン名称を更新し変更フラグをＯＦＦにする
                count = 0;
                where.clear();
                updClause.clear();
                hintClause.clear();
                hintClause.setComment(hintComment);
                //更新項目
                updClause.stringColumn("A_KANSIP_NM").setValue(patternBo.getKansipNm());
                updClause.intColumn("A_KANSIP_HENKO_FLG").setValue(KansipHenkoFlgConstants.FLAG_OFF);
                updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
                updClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getPersonalUserId());

                where.stringColumn("A_KANSIP_CD").equal(patternBo.getKansipCdCmb());

                //UPDATE SQL発行
                count = SimpleSQLExecuter.update(conn, "E_KANSI_PTN", updClause, where, hintClause, true);
            }


            //監視パターン管理の取得
            SelectSaveMonitorPatternPtnManageDAO getMonitorPtnDao =
                new SelectSaveMonitorPatternPtnManageDAO(req.getPersonalUserId());
            //監視パターン管理情報のをワークにセット
            knsPtnInfoList = new ArrayList();
            knsPtnInfoList = (List)getMonitorPtnDao.select(conn, patternBo);

            //監視区域の取得
            SelectSaveMonitorPatternKnsAreaDAO knsAreaDao =
                new SelectSaveMonitorPatternKnsAreaDAO(req.getPersonalUserId());
            //監視区域情報のをワークにセット
            knsAreaInfoList = new ArrayList();
            knsAreaInfoList = (List)knsAreaDao.select(conn, patternBo);

            //監視警報区分の取得
            SelectSaveMonitorPatternKnsKeiKbnDAO knsKeiKbnDao =
                new SelectSaveMonitorPatternKnsKeiKbnDAO(req.getPersonalUserId());
            //監視警報区分情報のをワークにセット
            knsKeiKbnInfoList = new ArrayList();
            knsKeiKbnInfoList = (List)knsKeiKbnDao.select(conn, patternBo);

            //監視区域の削除
            where.clear();
            hintClause.clear();
            hintClause.setComment(hintComment);

            //条件(監視パターンCD(コンボボックス情報))
            where.stringColumn("A_KANSIP_CD").equal(patternBo.getKansipCdCmb());

            //DELETE
            count = SimpleSQLExecuter.delete(conn, "E_KANSI_AREA", where, hintClause);

            //監視警報区分の削除
            where.clear();
            hintClause.clear();
            hintClause.setComment(hintComment);

            //条件(監視パターンCD(コンボボックス情報))
            where.stringColumn("A_KANSIP_CD").equal(patternBo.getKansipCdCmb());

            //DELETE
            count = SimpleSQLExecuter.delete(conn, "E_KNS_KEI_KBN", where, hintClause);

            //監視パターン管理の削除
            where.clear();
            hintClause.clear();
            hintClause.setComment(hintComment);

            //条件(監視パターンCD(コンボボックス情報))
            where.stringColumn("A_KANSIP_CD").equal(patternBo.getKansipCdCmb());

            //DELETE
            count = SimpleSQLExecuter.delete(conn, "E_KANSI_PTN_M", where, hintClause);

            //監視パターン管理の登録
            count = 0;
            if (knsPtnInfoList != null) {
                for (int i = 0; i < knsPtnInfoList.size(); i++) {
                    //監視パターン管理情報を1件取り出す
                    SaveMonitorPatternBO knsPtnManageBo = (SaveMonitorPatternBO)knsPtnInfoList.get(i);
                    insClause.clear();
                    hintClause.clear();
                    hintClause.setComment(hintComment);

                    //監視パターンCD(コンボボックス情報)
                    insClause.stringColumn("A_KANSIP_CD").setValue(patternBo.getKansipCdCmb());
                    //端末グループID
                    insClause.longColumn("A_TERM_GID").setValue(knsPtnManageBo.getTermGid());
                    insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
                    insClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getPersonalUserId());

                    //INSERT
                    count = SimpleSQLExecuter.insert(conn, "E_KANSI_PTN_M", insClause, hintClause);
                }
            }


            //監視区域の登録
            count = 0;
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
                    insClause.stringColumn("A_KANSIP_CD").setValue(patternBo.getKansipCdCmb());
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
                    count = SimpleSQLExecuter.insert(conn, "E_KANSI_AREA", insClause, hintClause);
                }
            }

            //監視警報区分の登録
            count = 0;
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
                    insClause.stringColumn("A_KANSIP_CD").setValue(patternBo.getKansipCdCmb());
                    //端末グループID
                    insClause.longColumn("A_TERM_GID").setValue(Long.parseLong((String)knsKeiKbnList.get(0)));
                    //端末管理ID
                    insClause.stringColumn("A_TERM_ID").setValue((String)knsKeiKbnList.get(1));
                    //警報区分CD
                    insClause.intColumn("A_KEIHOU_KBN").setValue(Integer.parseInt((String)knsKeiKbnList.get(2)));
                    //警報確認フラグ
                    insClause.intColumn("A_KEIHO_KAKUNIN_FLG").setValue(Integer.parseInt((String)knsKeiKbnList.get(3)));
                    insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
                    insClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getPersonalUserId());

                    //INSERT
                    count = SimpleSQLExecuter.insert(conn, "E_KNS_KEI_KBN", insClause, hintClause);
                }
            }

            //登録した日付を返信電文にセット
            SelectSaveMonitorPatternPtnInfoDAO dateDao = new SelectSaveMonitorPatternPtnInfoDAO(
                     req.getPersonalUserId());
            Iterator it = dateDao.select(conn, patternBo).iterator();
            SaveMonitorPatternBO bo = new SaveMonitorPatternBO();
            while (it.hasNext()) {
                bo = (SaveMonitorPatternBO)it.next();
                if (bo.getKansipCd().equals(patternBo.getKansipCdCmb())) {
                    patternBo.setRecTimestamp(bo.getRecTimestamp());
                    MHH.debug("更新年月日:" + patternBo.getRecTimestamp());
                }
            }

            //監視パターン情報をコンテキストにPUT
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, patternBo);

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
 * $Log: SaveMonitorPatternSaveBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
