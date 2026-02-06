package jp.co.ntt_f.ops.common.bizcomponent.reportinfo;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.SupportRenrakuKbnCdConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 連絡先表示管理ID有無判断とIDの取得と連絡情報配信履歴テーブルの
 * <p>　　　　登録処理の共通クラスです。</p>
 * <p>[詳 細] SQL実行用中小クラスを使用したデータベースアクセスクラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[履 歴] 2006/02/16 CWK2-0089 SI3 リソース改善対応。</p>
 * <p>        2006/05/17 CWK2-0145 SI4 対応。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 白石 昌照 初版
 * @author 2006/02/16 内海 淳 CWK2-0089 SI3 リソース改善対応
 * @author 2006/05/17 辻本 雅章 CWK2-0145 SI4 故障対応
 */
public class SComPublishHistoryAndDispEntryBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComPublishHistoryAndDispEntryBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名を格納し、返却します。
     */
    private static final String FUNCTION_NAME = "連絡先表示管理ID有無判断";

    /**
     * 連絡表示管理IDを格納します。
     */
    private String renrakuHyoujiKanriID = null;

    /**
     * 連絡情報配信履歴IDを格納します。
     */
    private String renrakuJyouhouHaisinRID = null;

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
     * プログラム名です。
     */
    private static final String PGNAME = "SComPublishHistoryAndDispEntryBC";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SComPublishHistoryAndDispEntryBC.class);

    /**
     * ヒント句 (INSERT) です。
     */
    private static final String HINT_INS = DBUtil.createInsHintComment(PGNAME);

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PGNAME);

    /**
     * ORA-00001 「ORA-00001 一意制約：(XXXXXXX)に反しています。」のエラーコード値を示します。
     */
    public static final int ORA_00001 = 1;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public SComPublishHistoryAndDispEntryBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext componentContext)
            throws BusinessComponentException, EscapeBusinessComponentException {

        // BO
        SComPublishHistoryAndDispEntryBO reqBo = null;

        try {
            // SQL結果格納変数
            HashMap rsetData = new HashMap();
            // 結果取得数カウント変数
            int count = 0;

            SelectClause selClause = new SelectClause();
            WhereClause where = new WhereClause();
            OrderByClause ordClause = new OrderByClause();
            HintClause hintClauseSel = new HintClause();
            InsertClause insClause = new InsertClause();
            HintClause hintClauseIns = new HintClause();

            // コネクションの取得をします。
            DBConnection conn = (DBConnection)componentContext.get(DB_CONNECTION_KEY);

            // 電文からリクエストBOを取得
            reqBo = (SComPublishHistoryAndDispEntryBO)componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY);

            // ３回リトライ
            int kaisyu = 3;
            // １秒
            int sleep = 1000;
            for (int i = 0; i < kaisyu; i++) {
                try {
                    // 連絡表示管理テーブルの登録をします。
                    renrakuHyoujiKanriID = getInsertRenHaisnTable(conn, reqBo);
                    // 正常の場合、for分を抜けます。
                    break;
                } catch (SQLException sqle) {
                    // 一意制約違反の場合、リトライします。
                    if (sqle.getErrorCode() == ORA_00001) {
                        // リトライ数文繰り返します。
                        if (i == kaisyu - 1) {
                            throw sqle;
                        }
                        //CWK2-0089 SI3 リソース改善 修正開始
                        //try {
                        //    Thread.sleep(sleep);
                        //} catch (Exception e) {
                        //    throw new BusinessComponentException(e.getMessage(), e);
                        //}
                        Thread.sleep(sleep);
                        //CWK2-0089 SI3 リソース改善 修正終了
                    } else {
                        // そのたのSQLエラーの場合は、エラーをなげます。
                        throw sqle;
                    }
                }
            }

            // 連絡情報配信履歴テーブルに連絡表示管理ID登録SQLです。
            // ヒント句です。
            hintClauseIns.clear();
            hintClauseIns.setComment(HINT_INS);

            // 簡易インサート文を発行します。
            insClause.clear();

            // 連絡情報配信履歴テーブル簡易インサート文作成処理を呼び出します。
            insClause = getInsClauseHaisinS(reqBo);

            // 連絡情報配信履歴IDを登録します。
            insClause.longColumn("A_REN_HAISN_S_ID").setValue(
                    OracleSequenceGenerator.nextLongValue(conn, "A_REN_HAISN_S_ID_SEQ"));

            // SQLを発行します。
            SimpleSQLExecuter.insert(conn, "E_REN_HAISN_S", insClause, hintClauseIns);

            // 結果を格納するhashmapをクリアします。
            rsetData.clear();

            // 連絡情報配信履歴ID取得SQL
            // ヒント句です。
            hintClauseSel.clear();
            hintClauseSel.setComment(HINT_SEL);

            // 簡易SELECT文を発行します。
            selClause.clear();
            where.clear();
            ordClause.clear();
            // SELECT文の項目です。
            selClause.setDistinct(true);
            selClause.column("A_REN_HAISN_S_ID");
            // 検索条件です。
            where.longColumn("A_REN_HAISN_ID").equal(Long.parseLong(renrakuHyoujiKanriID));
            ordClause.column("A_REN_HAISN_S_ID").asc();

            // SQL文を発行します。
            Iterator it2 = SimpleSQLExecuter.select(
                    conn, "E_REN_HAISN_S", selClause, where, ordClause, hintClauseSel).iterator();

            count = 0;

            while (it2.hasNext()) {
                count++;
                // SQL実行結果をHashMapにキャストし格納します。
                rsetData = (HashMap)it2.next();
                // 実行結果から連絡情報配信履歴IDを取得します。
                renrakuJyouhouHaisinRID = String.valueOf(rsetData.get("A_REN_HAISN_S_ID"));
            }

            // 連絡情報配信履歴IDをSComContactEntryReqBOインスタンスにセットします。
            reqBo.setRenrakuJyouhouHaisinRID(renrakuJyouhouHaisinRID);
            // リクエストBOをコンテキストに再登録
            componentContext.put(ICsMessage.REQUEST_MESSAGE_KEY, reqBo);
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        //CWK2-0089 SI3 リソース改善 追加開始
        } catch (Exception e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        //CWK2-0089 SI3 リソース改善 追加終了
    }

    /**
     * <p>[概 要] 連絡表示管理のINSERT節作成クラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param reqBo リクエストBO
     * @return 連絡先表示管理ID
     * @throws SQLException SQLエラー
     */
    private String getInsertRenHaisnTable(
            DBConnection conn, SComPublishHistoryAndDispEntryBO reqBo) throws SQLException {
        // SQL結果格納変数です。
        HashMap rsetData = new HashMap();
        // 検索実行フラグです。
        boolean selectFlg = true;
        // 結果取得数カウント変数です。
        int count = 0;

        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        OrderByClause ordClause = new OrderByClause();
        HintClause hintClauseSel = new HintClause();
        InsertClause insClause = new InsertClause();
        HintClause hintClauseIns = new HintClause();

        // 連絡表示管理ID取得SQL
        // ヒント句です。
        hintClauseSel.clear();
        hintClauseSel.setComment(HINT_SEL);

        // 簡易SELECT文を発行します。
        selClause.clear();
        where.clear();
        // SELECT文の項目です。
        selClause.setDistinct(true);
        selClause.column("A_REN_HAISN_ID");
        // 検索条件です。

        // 対応基本IDをセットします。
        if (reqBo.getTaiouId() != null
                && !reqBo.getTaiouId().equals(String.valueOf(NullValueConstants.LONG_NULL))) {
            where.longColumn("A_TAIOU_ID").equal(Long.parseLong(reqBo.getTaiouId()));
        } else {
            where.longColumn("A_TAIOU_ID").isNull();
        }

        if (reqBo.getRenrakusakiKubun().equals(String.valueOf(SupportRenrakuKbnCdConstants.MAKER))) {
            // メーカの場合は、メーカ名ＣＤ、メーカ連絡先ＣＤを条件とします。
            // メーカ名CDをセットします。
            if (reqBo.getMakerNmCD() != null
                    && !reqBo.getMakerNmCD().equals(String.valueOf(NullValueConstants.INT_NULL))) {
                where.intColumn("A_MAKER_CD").equal(Integer.parseInt(reqBo.getMakerNmCD()));
            } else {
                where.intColumn("A_MAKER_CD").isNull();
            }

            // メーカ連絡先CDをセットします。
            if (reqBo.getMakerRenCD() != null
                    && !reqBo.getMakerRenCD().equals(String.valueOf(NullValueConstants.INT_NULL))) {
                where.intColumn("A_MAKERREN_CD").equal(Integer.parseInt(reqBo.getMakerRenCD()));
            } else {
                where.intColumn("A_MAKERREN_CD").isNull();
            }

            // 条件がnullの場合は、Insert文を発行します。
            if ((reqBo.getTaiouId() == null
                    || reqBo.getTaiouId().equals(String.valueOf(NullValueConstants.LONG_NULL)))
                    && (reqBo.getMakerNmCD() == null
                            || reqBo.getMakerNmCD().equals(String.valueOf(NullValueConstants.INT_NULL)))
                    && (reqBo.getMakerRenCD() == null
                            || reqBo.getMakerRenCD().equals(String.valueOf(NullValueConstants.INT_NULL)))
                    ) {
                // 検索処理を行いません。
                selectFlg = false;
            }

        } else {
            // その他の場合は連絡先ＩＤを条件とします。
            // 連絡先IDをセットします。
            if (reqBo.getRenrakusakiID() != null) {
                where.stringColumn("A_RENRAKU_ID").equal(reqBo.getRenrakusakiID());
            } else {
                where.stringColumn("A_RENRAKU_ID").isNull();
            }

            // CWK2-0145 SI4 修正開始
            if (reqBo.getRenrakusakiKubun() != null) {
                where.intColumn("A_RENRAKU_KBN").equal(Integer.parseInt(reqBo.getRenrakusakiKubun()));
            } else {
                where.intColumn("A_RENRAKU_KBN").isNull();
            }
            // CWK2-0145 SI4 修正終了

            // 条件がnullの場合は、Insert文を発行します。
            if ((reqBo.getTaiouId() == null
                    || reqBo.getTaiouId().equals(String.valueOf(NullValueConstants.LONG_NULL)))
                    && reqBo.getRenrakusakiID() == null) {
                // 検索処理を行いません。
                selectFlg = false;
            }
        }

        // 条件がnull場合は検索せずに発行します。
        if (selectFlg) {
            // SQL文を発行します。
            Iterator it1 = SimpleSQLExecuter.select(
                    conn, "E_REN_HAISN", selClause, where, ordClause, hintClauseSel).iterator();

            while (it1.hasNext()) {
                count++;
                // SQL実行結果をHashMapにキャストし格納します。
                rsetData = (HashMap)it1.next();
                // 実行結果から連絡表示管理IDを取得します。
                renrakuHyoujiKanriID = String.valueOf(rsetData.get("A_REN_HAISN_ID"));
            }

            if (MHH.isDebug()) {
                MHH.debug("連絡先表示管理登録済み件数: " + count);
            }
        }

        // 取得件数をチェックします。
        if (count < 1) {
            // 連絡表示管理IDが1つも検索されなかった場合の処理です。
            // 連絡表示管理ID登録SQL
            // ヒント句です。
            hintClauseIns.clear();
            hintClauseIns.setComment(HINT_INS);
            // 簡易インサート文を発行します。
            insClause.clear();

            // 連絡表示管理テーブル簡易インサート文作成処理を呼び出します。
            insClause = getInsClauseHaisin(reqBo);

            // 連絡表示管理IDをセットします。
            long renHaisnId = OracleSequenceGenerator.nextLongValue(conn, "A_REN_HAISN_ID_SEQ");
            insClause.longColumn("A_REN_HAISN_ID").setValue(renHaisnId);

            // SQLを発行します。
            SimpleSQLExecuter.insert(conn, "E_REN_HAISN", insClause, hintClauseIns);

            // 連絡先表示管理IDを設定します。
            renrakuHyoujiKanriID = String.valueOf(renHaisnId);
        }

        return renrakuHyoujiKanriID;
    }

    /**
     * <p>[概 要] 連絡表示管理のINSERT節作成クラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqBo リクエストBO
     * @return InsertClause 連絡表示管理のINSERT節格納クラス
     */
    protected InsertClause getInsClauseHaisin(SComPublishHistoryAndDispEntryBO reqBo)
    {
        // 返却値用INSERT節
        InsertClause insClause = new InsertClause();

        // 対応基本IDをセットします。
        if (reqBo.getTaiouId() != null
                && !reqBo.getTaiouId().equals(String.valueOf(NullValueConstants.LONG_NULL))) {
            insClause.longColumn("A_TAIOU_ID").setValue(Long.parseLong(reqBo.getTaiouId()));
        } else {
            insClause.longColumn("A_TAIOU_ID").setNull();
        }

        // 連絡先IDをセットします。
        if (reqBo.getRenrakusakiID() != null) {
            insClause.stringColumn("A_RENRAKU_ID").setValue(reqBo.getRenrakusakiID());
        } else {
            insClause.stringColumn("A_RENRAKU_ID").setNull();
        }

        // 連絡先区分をセットします。
        if (reqBo.getRenrakusakiKubun() != null) {
            insClause.intColumn("A_RENRAKU_KBN").setValue(Integer.parseInt(reqBo.getRenrakusakiKubun()));
        } else {
            insClause.intColumn("A_RENRAKU_KBN").setNull();
        }

        // メーカ名CDをセットします。
        if (reqBo.getMakerNmCD() != null
                && !reqBo.getMakerNmCD().equals(String.valueOf(NullValueConstants.INT_NULL))) {
            insClause.intColumn("A_MAKER_CD").setValue(Integer.parseInt(reqBo.getMakerNmCD()));
        } else {
            insClause.intColumn("A_MAKER_CD").setNull();
        }

        // メーカ連絡先CDをセットします。
        if (reqBo.getMakerRenCD() != null
                && !reqBo.getMakerRenCD().equals(String.valueOf(NullValueConstants.INT_NULL))) {
            insClause.intColumn("A_MAKERREN_CD").setValue(Integer.parseInt(reqBo.getMakerRenCD()));
        } else {
            insClause.intColumn("A_MAKERREN_CD").setNull();
        }

        // 更新日時をセットします。
        insClause.timestampColumn("A_REC_TIMESTAMP").setValue(new Timestamp((new Date()).getTime()));

        // 更新者を登録します。個人ユーザIDが登録されていない場合はユーザIDを登録します。
        if (reqBo.getPersonalUserId() != null && !reqBo.getPersonalUserId().equals("")) {
            // 個人ユーザID
            insClause.stringColumn("A_REC_UPDATE_ID").setValue(reqBo.getPersonalUserId());
        } else if (reqBo.getUserId() != null && !reqBo.getUserId().equals("")) {
            // ユーザID
            insClause.stringColumn("A_REC_UPDATE_ID").setValue(reqBo.getUserId());
        } else {
            // どちらも取得できない場合、対応者名称を設定します。
            insClause.stringColumn("A_REC_UPDATE_ID").setValue(reqBo.getTaioumotoNm());
        }

        return insClause;
    }

    /**
     * <p>[概 要] 連絡情報配信履歴のINSERT節作成クラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqBo リクエストBO
     * @return InsertClause 連絡情報配信履歴のINSERT節格納クラス
     */
    protected InsertClause getInsClauseHaisinS(SComPublishHistoryAndDispEntryBO reqBo)
    {
        // 返却値用INSERT節
        InsertClause insClause = new InsertClause();

        // 連絡先表示管理IDをセットします。
        if (renrakuHyoujiKanriID.equals(null)) {
            insClause.longColumn("A_REN_HAISN_ID").setNull();
        } else {
            insClause.longColumn("A_REN_HAISN_ID").setValue(Long.parseLong(renrakuHyoujiKanriID));
        }

        // 連絡・情報配信識別CDをセットします。
        if (reqBo.getRenrakujyouhouHaisinCD() == null) {
            insClause.intColumn("A_REN_HAISN_SBT").setNull();
        } else {
            insClause.intColumn("A_REN_HAISN_SBT").setValue(Integer.parseInt(reqBo.getRenrakujyouhouHaisinCD()));
        }

        // 自動/手動区分CDをセットします。
        if (reqBo.getJidouSyudouCD() == null) {
            insClause.intColumn("A_AUTO_KBN_CD").setNull();
        } else {
            insClause.intColumn("A_AUTO_KBN_CD").setValue(Integer.parseInt(reqBo.getJidouSyudouCD()));
        }

        // 実行者会社名称をセットします。
        if (reqBo.getJikkousyaKaisyaNm() == null) {
            insClause.stringColumn("A_JIKKOU_COMP_NM").setNull();
        } else {
            insClause.stringColumn("A_JIKKOU_COMP_NM").setValue(reqBo.getJikkousyaKaisyaNm());
        }

        // 実行者部署名称をセットします。
        if (reqBo.getJikkousyaBsyoNm() == null) {
            insClause.stringColumn("A_JIKKOU_BUMN_NM").setNull();
        } else {
            insClause.stringColumn("A_JIKKOU_BUMN_NM").setValue(reqBo.getJikkousyaBsyoNm());
        }

        // 実行者名称をセットします。
        if (reqBo.getJikkousyaNm() == null) {
            insClause.stringColumn("A_JIKKOU_NM").setNull();
        } else {
            insClause.stringColumn("A_JIKKOU_NM").setValue(reqBo.getJikkousyaNm());
        }

        // ユーザ区分名称をセットします。
        if (reqBo.getUserKbnNm() == null) {
            insClause.stringColumn("A_USERKBN_NM").setNull();
        } else {
            insClause.stringColumn("A_USERKBN_NM").setValue(reqBo.getUserKbnNm());
        }

        // IPアドレスをセットします。
        if (reqBo.getSenderIpAddress() == null || reqBo.getSenderIpAddress().equals("")) {
            // IPアドレスがnullの場合は、「0000」を設定します。
            insClause.stringColumn("A_IP_ADDRESS").setValue("0000");
        } else {
            insClause.stringColumn("A_IP_ADDRESS").setValue(reqBo.getSenderIpAddress());
        }

        // 対応元会社名称をセットします。
        if (reqBo.getTaiouKNm() == null) {
            insClause.stringColumn("A_TAIOU_COMP_NM").setNull();
        } else {
            insClause.stringColumn("A_TAIOU_COMP_NM").setValue(reqBo.getTaiouKNm());
        }

        // 対応部署をセットします。
        if (reqBo.getTaiouBS() == null) {
            insClause.stringColumn("A_TAIOU_BUMN_NM").setNull();
        } else {
            insClause.stringColumn("A_TAIOU_BUMN_NM").setValue(reqBo.getTaiouBS());
        }

        // 対応元担当者名称をセットします。
        if (reqBo.getTaioumotoNm() == null) {
            insClause.stringColumn("A_TAIOUMOTO_NM").setNull();
        } else {
            insClause.stringColumn("A_TAIOUMOTO_NM").setValue(reqBo.getTaioumotoNm());
        }

        // 連絡先会社名称をセットします。
        if (reqBo.getRenrakusakiKNm() == null) {
            insClause.stringColumn("A_RENRAKU_COMP_NM").setNull();
        } else {
            insClause.stringColumn("A_RENRAKU_COMP_NM").setValue(reqBo.getRenrakusakiKNm());
        }

        // 連絡先部署をセットします。
        if (reqBo.getRenrakusakiBS() == null) {
            insClause.stringColumn("A_RENRAKU_BUMN_NM").setNull();
        } else {
            insClause.stringColumn("A_RENRAKU_BUMN_NM").setValue(reqBo.getRenrakusakiBS());
        }

        // 連絡先相手名称をセットします。
        if (reqBo.getRenrakuAiteNm() == null) {
            insClause.stringColumn("A_RENRAKU_AITE_NM").setNull();
        } else {
            insClause.stringColumn("A_RENRAKU_AITE_NM").setValue(reqBo.getRenrakuAiteNm());
        }

        // 送信手段CDをセットします。
        if (reqBo.getSousinCD() == null) {
            insClause.intColumn("A_SOSHIN_CD").setNull();
        } else {
            insClause.intColumn("A_SOSHIN_CD").setValue(Integer.parseInt(reqBo.getSousinCD()));
        }

        // 連絡先をセットします。
        if (reqBo.getRenrakusaki() == null) {
            insClause.stringColumn("A_RENRAKU_TFM").setNull();
        } else {
            insClause.stringColumn("A_RENRAKU_TFM").setValue(reqBo.getRenrakusaki());
        }

        // 連絡日時をセットします。
        insClause.timestampColumn("A_RENRAKU_DT").setValue(new Timestamp((new Date()).getTime()));

        // 連絡内容をセットします。
        if (reqBo.getRenrakuNaiyou() == null) {
            insClause.stringColumn("A_RENRAKU_NAIYO").setNull();
        } else {
            insClause.stringColumn("A_RENRAKU_NAIYO").setValue(reqBo.getRenrakuNaiyou());
        }

        // 連絡結果をセットします。
        if (reqBo.getRenrakuKekka() == null) {
            insClause.intColumn("A_RENRAKU_KEKA").setNull();
        } else {
            insClause.intColumn("A_RENRAKU_KEKA").setValue(Integer.parseInt(reqBo.getRenrakuKekka()));
        }

        // NG要因をセットします。
        if (reqBo.getNGyouin() == null) {
            insClause.stringColumn("A_NG_YOUIN").setNull();
        } else {
            insClause.stringColumn("A_NG_YOUIN").setValue(reqBo.getNGyouin());
        }

        // メール受領確認日時をセットします。
        if (reqBo.getAudiJryoDt() == null) {
            insClause.timestampColumn("A_AUDI_JRYO_DT").setNull();
        } else {
            insClause.timestampColumn("A_AUDI_JRYO_DT").setValue(reqBo.getAudiJryoDt());
        }

        // 警報IDをセットします。
        if (reqBo.getKeihouID() == null
                || reqBo.getKeihouID().equals(String.valueOf(NullValueConstants.LONG_NULL))) {
            insClause.longColumn("A_KEIHO_ID").setNull();
        } else {
            insClause.longColumn("A_KEIHO_ID").setValue(Long.parseLong(reqBo.getKeihouID()));
        }

        // 更新日時をセットします。
        insClause.timestampColumn("A_REC_TIMESTAMP").setValue(new Timestamp((new Date()).getTime()));

        // 更新者を登録します。個人ユーザIDが登録されていない場合はユーザIDを登録します。
        if (reqBo.getPersonalUserId() != null && !reqBo.getPersonalUserId().equals("")) {
            // 個人ユーザID
            insClause.stringColumn("A_REC_UPDATE_ID").setValue(reqBo.getPersonalUserId());
        } else if (reqBo.getUserId() != null && !reqBo.getUserId().equals("")) {
            // ユーザID
            insClause.stringColumn("A_REC_UPDATE_ID").setValue(reqBo.getUserId());
        } else {
            // どちらも取得できない場合、対応者名称を設定します。
            insClause.stringColumn("A_REC_UPDATE_ID").setValue(reqBo.getTaioumotoNm());
        }

        return insClause;
    }

}

/*
 * $Log: SComPublishHistoryAndDispEntryBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
