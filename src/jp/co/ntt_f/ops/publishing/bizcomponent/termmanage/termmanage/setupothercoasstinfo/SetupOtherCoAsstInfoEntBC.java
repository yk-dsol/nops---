package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupothercoasstinfo;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.InitLoadKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.TidenEngSbtConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupothercoasstinfo.SetupOtherCoAsstInfoBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 他社資産情報設定の登録処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/04/28 CWK2-0144SI4 対応。<br>
 *            2017/06/27 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.6 $</p>
 * @author 平田 幸士
 * @author 2006/04/28 瀧宮 善正 CWK2-0144SI4 バグ修正
 * @author 2017/06/27 田頭 翼 III-V1-5-1 変更
 */
public final class SetupOtherCoAsstInfoEntBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupOtherCoAsstInfoEntBC.java,v 1.6 2017/06/27 01:33:44 t.tagashira Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupOtherCoAsstInfoEntBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SETUP_OTHER_CO_ASST_INFO_ENT_BC";

    //CWK2-0144SI4 削除開始
//    /**
//     * パターンが設定されている場合のメッセージ ID です。
//     */
//    private static final String C_PATTERN_SET_ERROR = "CZ00106";
    //CWK2-0144SI4 削除終了

    /**
     * 停電エンジン資産識別チェックフラグです。
     */
    private static final int CHECK_ON = 1;

    /**
     * ヒント句(UPDATE)です。
     */
    private String hintUpdComment = DBUtil.createUpdHintComment("SetupOtherCoAsstInfoEntBC");

    /**
     * ヒント句(DELETE)です。
     */
    private String hintDelComment = DBUtil.createDelHintComment("SetupOtherCoAsstInfoEntBC");

    /**
     * ヒント句(INSERT)です。
     */
    private String hintInsComment = DBUtil.createInsHintComment("SetupOtherCoAsstInfoEntBC");

    /**
     * ヒント句(SELECT)です。
     */
    private String hintSelComment = DBUtil.createSelHintComment("SetupOtherCoAsstInfoEntBC");

    /**
     * ヒント節です。
     */
    private HintClause hintClause = new HintClause();

    /**
     * 条件節です。
     */
    private WhereClause where = new WhereClause();

    /**
     * 更新節です。
     */
    private UpdateClause updClause = new UpdateClause();

    /**
     * 抽出項目節です。
     */
    private SelectClause selClause = new SelectClause();

    /**
     * 挿入項目節です。
     */
    private InsertClause insClause = new InsertClause();

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SetupOtherCoAsstInfoEntBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException       SQLエラー
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        //返信用BOの作成
        SetupOtherCoAsstInfoBO asstInfoBo = new SetupOtherCoAsstInfoBO();
        try {
            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            AbstractCsMessage req = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            asstInfoBo = (SetupOtherCoAsstInfoBO)req;

            // DBLINK名
            String dbLinkNm = "";

            // III-V1-5-1 修正開始
            //DBリンク名を取得
            //DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
            //dbLinkNm = dscProxy.getEastAndWestDbLinkName();
            dbLinkNm = conn.getDbLinkName();
            // III-V1-5-1 修正終了


            // 資産管理会社情報の差分を判定し差分の有る場合のみ
            // 初期ロード区分を全初期に設定します。
            if (compareInfoList(conn, asstInfoBo)) {
                updateInitLoadFlg(conn, asstInfoBo, dbLinkNm);
            }

            //シーケンス取得用BOの生成
            SetupOtherCoAsstInfoBO seqBo = new SetupOtherCoAsstInfoBO();
            //シーケンス取得用DAOの生成
            SelectSetupOtherCoAsstInfoEngInfoSeqDAO seqDao
            = new SelectSetupOtherCoAsstInfoEngInfoSeqDAO(asstInfoBo.getPersonalUserId());
            //シーケンス取得結果用リスト
            List seqList = new ArrayList();

            if (req != null) {
                asstInfoBo.setUserId(req.getUserId());
            }
            if (MHH.isDebug()) {
                MHH.debug("他社資産設定情報・他社資産エンジン設定解除情報を登録する");
            }

            //他社資産設定情報の削除処理（SimpleSQLExecuter使用）
            where.clear();
            insClause.clear();
            hintClause.clear();
            hintClause.setComment(hintDelComment);
            //条件(端末管理ID（画面間パラメータ）)
            where.stringColumn("A_TERM_ID").equal(asstInfoBo.getSelectedTermId());
            //DELETE(接続センタ)
            SimpleSQLExecuter.delete(conn, "E_TAS_SIS", where, hintClause);
            //DELETE(対向センタ)
            //通常時
            if (!asstInfoBo.isOperationFlg()) {
                dblinkFlg = new Boolean(true);    //DBリンクフラグをセット
                SimpleSQLExecuter.delete(conn, "E_TAS_SIS@" + dbLinkNm, where, hintClause);
            }

            //他社資産エンジン設定解除情報の削除処理（SimpleSQLExecuter使用）
            where.clear();
            insClause.clear();
            hintClause.clear();
            hintClause.setComment(hintDelComment);
            //条件(端末管理ID（画面間パラメータ）)
            where.stringColumn("A_TERM_ID").equal(asstInfoBo.getSelectedTermId());
            //DELETE(接続センタ)
            SimpleSQLExecuter.delete(conn, "E_TAS_SISENG_KAI", where, hintClause);
            //DELETE(対向センタ)
            //通常時
            if (!asstInfoBo.isOperationFlg()) {
                SimpleSQLExecuter.delete(conn, "E_TAS_SISENG_KAI@" + dbLinkNm, where, hintClause);
            }

            //登録情報リストの取得
            List asstInfoList = new ArrayList();
            Iterator engIt = null;
            asstInfoList = asstInfoBo.getDetail();

            //他社資産設定情報の登録
            if (asstInfoList != null) {
                for (int i = 0; i < asstInfoList.size(); i++) {
                    //他社資産設定情報を1件取り出す
                    SetupOtherCoAsstInfoBO asstDetailBo = (SetupOtherCoAsstInfoBO)asstInfoList.get(i);

                    //他社資産情報（停電）設定の登録（SimpleSQLExecuter使用）
                    if (asstDetailBo.getTidenSbt() == CHECK_ON) {
                        insClause.clear();
                        where.clear();
                        hintClause.clear();
                        hintClause.setComment(hintInsComment);
                        //他社資産設定ID(接続センタのシーケンス)
                        seqBo.setSeq("A_TAS_SIS_ID_SEQ");
                        seqBo.setDbLinkNm(null);
                        seqList = (List)seqDao.select(conn, seqBo);
                        //他社資産設定ID
                        insClause.longColumn("A_TAS_SIS_ID").setValue(Long.parseLong(seqList.get(0).toString()));

                        //端末管理ID(画面間パラメータ)
                        insClause.stringColumn("A_TERM_ID").setValue(asstInfoBo.getSelectedTermId());
                        //停電エンジン資産識別(固定値)
                        insClause.intColumn("A_TIDEN_ENG_SBT").setValue(TidenEngSbtConstants.POWER_FAILURE);
                        //資産管理会社CD
                        insClause.intColumn("A_SISNKAI_CD").setValue(asstDetailBo.getSisnkaiCd());
                        //レコード更新日時
                        insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
                        //レコード更新者
                        insClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getPersonalUserId());
                        //INSERT(接続センタ)
                        SimpleSQLExecuter.insert(conn, "E_TAS_SIS", insClause, hintClause);

                        //通常時
                        if (!asstInfoBo.isOperationFlg()) {
                            insClause.clear();
                            where.clear();
                            hintClause.clear();
                            hintClause.setComment(hintInsComment);

                            //他社資産設定ID(対向センタのシーケンス)
                            seqBo.setSeq("A_TAS_SIS_ID_SEQ");
                            seqBo.setDbLinkNm(dbLinkNm);
                            seqList = (List)seqDao.select(conn, seqBo);
                            //他社資産設定ID
                            insClause.longColumn("A_TAS_SIS_ID")
                                .setValue(Long.parseLong(seqList.get(0).toString()));

                            //端末管理ID(画面間パラメータ)
                            insClause.stringColumn("A_TERM_ID").setValue(asstInfoBo.getSelectedTermId());
                            //停電エンジン資産識別(固定値)
                            insClause.intColumn("A_TIDEN_ENG_SBT").setValue(TidenEngSbtConstants.POWER_FAILURE);
                            //資産管理会社CD
                            insClause.intColumn("A_SISNKAI_CD").setValue(asstDetailBo.getSisnkaiCd());
                            //レコード更新日時
                            insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
                            //レコード更新者
                            insClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getPersonalUserId());
                            //INSERT(対向センタ)
                            SimpleSQLExecuter.insert(conn, "E_TAS_SIS@" + dbLinkNm, insClause, hintClause);
                        }
                    }

                    //他社資産情報（エンジン）設定の登録（SimpleSQLExecuter使用）
                    if (asstDetailBo.getEngSbt() == CHECK_ON) {
                        where.clear();
                        insClause.clear();
                        hintClause.clear();
                        hintClause.setComment(hintInsComment);

                        //他社資産設定ID(接続センタのシーケンス)
                        seqBo.setSeq("A_TAS_SIS_ID_SEQ");
                        seqBo.setDbLinkNm(null);
                        seqList = (List)seqDao.select(conn, seqBo);
                        //他社資産設定ID
                        insClause.longColumn("A_TAS_SIS_ID").setValue(Long.parseLong(seqList.get(0).toString()));

                        //端末管理ID(画面間パラメータ)
                        insClause.stringColumn("A_TERM_ID").setValue(asstInfoBo.getSelectedTermId());
                        //停電エンジン資産識別(固定値)
                        insClause.intColumn("A_TIDEN_ENG_SBT").setValue(TidenEngSbtConstants.ENGINE);
                        //資産管理会社CD
                        insClause.intColumn("A_SISNKAI_CD").setValue(asstDetailBo.getSisnkaiCd());
                        //レコード更新日時
                        insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
                        //レコード更新者
                        insClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getPersonalUserId());
                        //INSERT(接続センタ)
                        SimpleSQLExecuter.insert(conn, "E_TAS_SIS", insClause, hintClause);

                        //通常時
                        if (!asstInfoBo.isOperationFlg()) {
                            insClause.clear();
                            where.clear();
                            hintClause.clear();
                            hintClause.setComment(hintInsComment);

                            //他社資産設定ID(対向センタのシーケンス)
                            seqBo.setSeq("A_TAS_SIS_ID_SEQ");
                            seqBo.setDbLinkNm(dbLinkNm);
                            seqList = (List)seqDao.select(conn, seqBo);
                            //他社資産設定ID
                            insClause.longColumn("A_TAS_SIS_ID")
                                .setValue(Long.parseLong(seqList.get(0).toString()));

                            //端末管理ID(画面間パラメータ)
                            insClause.stringColumn("A_TERM_ID").setValue(asstInfoBo.getSelectedTermId());
                            //停電エンジン資産識別(固定値)
                            insClause.intColumn("A_TIDEN_ENG_SBT").setValue(TidenEngSbtConstants.ENGINE);
                            //資産管理会社CD
                            insClause.intColumn("A_SISNKAI_CD").setValue(asstDetailBo.getSisnkaiCd());
                            //レコード更新日時
                            insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
                            //レコード更新者
                            insClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getPersonalUserId());
                            //INSERT(対向センタ)
                            SimpleSQLExecuter.insert(conn, "E_TAS_SIS@" + dbLinkNm, insClause, hintClause);
                        }

                        //エンジン解除情報配列の取得
                        engIt = asstDetailBo.getEngList().iterator();

                        while (engIt.hasNext()) {

                            //他社資産エンジン設定解除情報を1件取り出す
                            SetupOtherCoAsstInfoBO engData = (SetupOtherCoAsstInfoBO)engIt.next();

                            //他社資産エンジン設定解除情報の登録
                            where.clear();
                            insClause.clear();
                            hintClause.clear();
                            hintClause.setComment(hintInsComment);

                            //他社資産エンジン設定解除ID(接続センタのシーケンス)
                            seqBo.setSeq("A_TAS_SISENG_KAI_ID_SEQ");
                            seqBo.setDbLinkNm(null);
                            seqList = (List)seqDao.select(conn, seqBo);
                            //他社資産エンジン設定解除ID
                            insClause.longColumn("A_TAS_SISENG_KAI_ID")
                            .setValue(Long.parseLong(seqList.get(0).toString()));

                            //端末管理ID(画面間パラメータ)
                            insClause.stringColumn("A_TERM_ID").setValue(asstInfoBo.getSelectedTermId());
                            //ビルID
                            insClause.stringColumn("A_BILL_ID").setValue(engData.getBillId());
                            //監視装置ID
                            insClause.stringColumn("A_SOTI_ID").setValue(engData.getSotiId());
                            //レコード更新日時
                            insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
                            //レコード更新者
                            insClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getPersonalUserId());
                            //INSERT(接続センタ)
                            SimpleSQLExecuter.insert(conn, "E_TAS_SISENG_KAI", insClause, hintClause);

                            //通常時
                            if (!asstInfoBo.isOperationFlg()) {
                                where.clear();
                                insClause.clear();
                                hintClause.clear();
                                hintClause.setComment(hintInsComment);

                                //他社資産エンジン設定解除ID(接続センタのシーケンス)
                                seqBo.setSeq("A_TAS_SISENG_KAI_ID_SEQ");
                                seqBo.setDbLinkNm(dbLinkNm);
                                seqList = (List)seqDao.select(conn, seqBo);
                                //他社資産エンジン設定解除ID
                                insClause.longColumn("A_TAS_SISENG_KAI_ID")
                                .setValue(Long.parseLong(seqList.get(0).toString()));

                                //端末管理ID(画面間パラメータ)
                                insClause.stringColumn("A_TERM_ID").setValue(asstInfoBo.getSelectedTermId());
                                //ビルID
                                insClause.stringColumn("A_BILL_ID").setValue(engData.getBillId());
                                //監視装置ID
                                insClause.stringColumn("A_SOTI_ID").setValue(engData.getSotiId());
                                //レコード更新日時
                                insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
                                //レコード更新者
                                insClause.stringColumn("A_REC_UPDATE_ID").setValue(req.getPersonalUserId());
                                //INSERT(対向センタ)
                                SimpleSQLExecuter
                                .insert(conn, "E_TAS_SISENG_KAI@" + dbLinkNm, insClause, hintClause);
                            }
                        }
                    }
                }
            }

            //端末グループ情報のセット
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, asstInfoBo);
            context.put("IP_ADDRESS", selectIpAddress(conn, req.getPersonalUserId(), asstInfoBo, "E_TERM"));

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 端末管理EnのIPアドレス取得処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn   コネクション
     * @param userId ユーザーID
     * @param bo     ビジネスオブジェクト
     * @param entity    エンティティ
     * @return IPアドレス
     * @throws BusinessComponentException SQLエラー
     */
    private String selectIpAddress(DBConnection conn,
                                    String userId,
                                    SetupOtherCoAsstInfoBO bo,
                                    String entity)
                                                  throws BusinessComponentException {
        String ipAddress = null;
        where.clear();
        selClause.clear();
        hintClause.clear();

        hintClause.setComment(hintSelComment);
        selClause.column("A_IP_ADDRESS");
        where.stringColumn("A_TERM_ID").equal(bo.getSelectedTermId());             //端末管理ID
        where.intColumn("A_USERKBN_CD").equal(UserDivCdConstants.CUSTOMER_USER);   //ユーザ区分ＣＤ

        try { // 処理実行
            Iterator it
            = SimpleSQLExecuter.select(conn, entity, selClause, where, hintClause).iterator();

            while (it.hasNext()) {
                ipAddress = ((HashMap)it.next()).get("A_IP_ADDRESS").toString();
            }

            return ipAddress;
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 端末管理Enの初期ロードフラグを更新する処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn     コネクション
     * @param bo       ビジネスオブジェクト
     * @param dbLinkNm DBLINK名称
     * @throws BusinessComponentException SQLエラー
     */
    private void updateInitLoadFlg(
                                     DBConnection conn,
                                     SetupOtherCoAsstInfoBO bo,
                                     String dbLinkNm)
    throws BusinessComponentException {
        where.clear();
        updClause.clear();
        hintClause.clear();

        hintClause.setComment(hintUpdComment);
        updClause.intColumn("A_INIT_LOAD_KBN_CD").setValue(InitLoadKbnCdConstants.ALL);     //初期ロード区分CD(2:全初期ロード)
        updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        updClause.stringColumn("A_REC_UPDATE_ID").setValue(bo.getPersonalUserId());
        //CWK2-0144SI4 修正開始
//        where.stringColumn("A_TERM_ID").equal(bo.getTermId());                             //端末管理ID
        where.stringColumn("A_TERM_ID").equal(bo.getSelectedTermId());  //端末管理ID
        //CWK2-0144SI4 修正終了
        where.intColumn("A_USERKBN_CD").equal(UserDivCdConstants.CUSTOMER_USER);   //ユーザ区分ＣＤ

        try {
            //UPDATE(端末管理)
            SimpleSQLExecuter.update(conn, "E_TERM", updClause, where, hintClause, true);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        //自センタが通常運用中の場合、対向センタも更新
        if (!bo.isOperationFlg()) {
            where.clear();
            updClause.clear();
            hintClause.clear();

            hintClause.setComment(hintUpdComment);
            updClause.intColumn("A_INIT_LOAD_KBN_CD").setValue(InitLoadKbnCdConstants.ALL); //初期ロード区分CD(2:全初期ロード)
            updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
            updClause.stringColumn("A_REC_UPDATE_ID").setValue(bo.getPersonalUserId());
            //CWK2-0144SI4 修正開始
//            where.stringColumn("A_TERM_ID").equal(bo.getTermId());   //端末管理ID
            where.stringColumn("A_TERM_ID").equal(bo.getSelectedTermId());  //端末管理ID
            //CWK2-0144SI4 修正終了
            where.intColumn("A_USERKBN_CD").equal(UserDivCdConstants.CUSTOMER_USER);   //ユーザ区分ＣＤ

            try {
                //UPDATE(端末管理)
                SimpleSQLExecuter.update(conn, "E_TERM@" + dbLinkNm,
                        updClause, where, hintClause, true);
            } catch (SQLException e) {
                throw new BusinessComponentException(e.getMessage(), e);
            }
        }
    }

    /**
     * <p>[概 要] 他社資産設定情報の差分の判定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param bo   ビジネスオブジェクト
     * @return 比較結果 差分有の場合、true、そうでなければ、false
     * @throws BusinessComponentException ビジネスコンポーネント例外
     */
    private boolean compareInfoList(DBConnection conn, SetupOtherCoAsstInfoBO bo)
    throws BusinessComponentException {

        boolean flag = false;


        // 他社資産情報設定を取得する
        SelectSetupOtherCoAsstInfoSetupInfoDAO infoDao
                      = new SelectSetupOtherCoAsstInfoSetupInfoDAO(bo.getPersonalUserId());

        // 現在登録されている設定情報
        ArrayList beforeData;

        try {
            // 現在登録されている設定情報
            beforeData = (ArrayList)infoDao.select(conn, bo);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // 画面上の設定情報
        ArrayList afterData  = (ArrayList)bo.getDetail();

        // 比較ループ
        for (int aryLoop = 0; aryLoop < beforeData.size(); aryLoop++) {

            // 前停電設定情報
            int beforeTidenSbt = ((SetupOtherCoAsstInfoBO)beforeData.get(aryLoop)).getTidenSbt();

            // 前エンジン設定情報
            int beforeEngSbt = ((SetupOtherCoAsstInfoBO)beforeData.get(aryLoop)).getEngSbt();

            // 後停電設定情報
            int afterTidenSbt = ((SetupOtherCoAsstInfoBO)afterData.get(aryLoop)).getTidenSbt();

            // 後エンジン設定情報
            int afterEngSbt = ((SetupOtherCoAsstInfoBO)afterData.get(aryLoop)).getEngSbt();

            if (MHH.isDebug()) {
                String sisNm = ((SetupOtherCoAsstInfoBO)beforeData.get(aryLoop)).getSisnkaiNm();
                MHH.debug("[" + sisNm + "]" + "停電     >>> (BEF)" + beforeTidenSbt + " : (AFT)" + afterTidenSbt);
                MHH.debug("[" + sisNm + "]" + "エンジン >>> (BEF)" + beforeEngSbt + " : (AFT)" + afterEngSbt);
            }

            // 設定比較
            if (beforeTidenSbt != afterTidenSbt || beforeEngSbt != afterEngSbt) {
                flag = true;
                break;
            }
        }

        if (MHH.isDebug()) {
            if (flag) {
                MHH.debug("他社資産設定情報て差分が発見されました。");
            } else {
                MHH.debug("他社資産設定情報て差分が発見されませんでした。");
            }
        }

        return flag;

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
 * $Log: SetupOtherCoAsstInfoEntBC.java,v $
 * Revision 1.6  2017/06/27 01:33:44  t.tagashira
 * DBLink名取得方法の変更
 *
 */