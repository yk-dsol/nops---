package jp.co.ntt_f.ops.common.bizcomponent.supportcontact;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.common.SComContactHeaderGetResBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.custcontactlistofbill.CustContactListOfBillReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.custcontactlistofbill.CustContactListOfBillResBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.custcontactlistofequip.CustContactListOfEquipReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.custcontactlistofequip.CustContactListOfEquipResBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.nttffecontactlist.NTTFFEContactListReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.nttffecontactlist.NTTFFEContactListResBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.common.SupportBasicExistCheckBC;
import jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.common.SupportBasicExistCheckBO;
import jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.common.itemname.ItemNameGetBO;
import jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.common.itemname.ItemNameGetDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対応連絡先ヘッダ部取得ビジネスコンポーネントです。</p>
 * <p>[詳 細] SQL実行用中小クラスを使用したデータベースアクセスクラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/05/08  CWK2-00207 SI4 対応。</p>
 * <p>        2006/05/08  CWK2-00208 SI4 対応。</p>
 * <p>        2006/05/08  CWK2-00209 SI4 対応。
 *            2007/03/10 CW22-0158SI 水平展開 変更。</p>
 * <p>        2007/02/09  v2_2-18 変更。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 白石 昌照
 * @author 2006/05/08 辻本 雅章 CWK2-0207 SI4, CWK2-0208 SI4, CWK2-0209 SI4 バグ修正
 * @author 2007/02/09 松島 寿   v2_2-18 変更
 * @author 2007/03/10 松島 寿   CW22-0158SI 水平展開 変更
 */
public class SComContactHeaderGetBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComContactHeaderGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名を格納し、返却します。
     */
    private static final String FUNCTION_NAME = "対応連絡先ヘッダ部取得";

    /**
     * APエラー：データありません。
     */
    public static final String RESULT_NO_HEADER_DATA = "AE02";

    /**
     * タイマー不正の場合、ダイアログのメッセージＩＤです。
     */
    private static final String TIMER_ERROR_DIALOG = "CZ00114";

    /**
     * システムエラー時のメッセージIDです。
     */
    private static final String SYSTEM_ERROR = "CZ00102";

    /**
     * 汎用コードマスタタイマ設定値のコード値です。
     */
    private static final String A_CODE_PROP_TIMER = "2";

    /**
     * タイマー格納変数です。
     */
    private String strTimer = null;

    /**
     * 設備資産管理会社名称格納変数です。
     */
    private String setubiKaisya = null;

    /**
     * 終報連絡状態名称格納変数です。
     */
    private String shuhouMeishou = null;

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
    private static final String PGNAME = "SComContactHeaderGetBC";

    // CWK2-0207 SI4, CWK2-0208 SI4, CWK2-0209 SI4 修正開始
    /**
     * 検索結果がゼロ件だった場合のメッセージIDです。
     */
    private static final String HEADER_NOT_FOUND = "CZ00121";
    // CWK2-0207 SI4, CWK2-0208 SI4, CWK2-0209 SI4 修正終了

    /**
     * 検索結果がゼロ件だった場合のメッセージIDです。
     */
    private static final String SEARCH_RESULT_ZERO = "CZ00013";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SComContactHeaderGetBC.class);

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PGNAME);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public SComContactHeaderGetBC(BusinessComponentContext componentContext) {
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

        // コネクションの取得をします。
        DBConnection conn = (DBConnection)componentContext.get(DB_CONNECTION_KEY);

        // レスポンスBOを宣言します。
        CustContactListOfEquipResBO resE = null;
        CustContactListOfBillResBO resB = null;
        NTTFFEContactListResBO resN = null;

        // リクエストBOを宣言します。
        CustContactListOfBillReqBO reqB = null;
        CustContactListOfEquipReqBO reqE = null;
        NTTFFEContactListReqBO reqN = null;
        // 画面ヘッダ情報の検索フラグ
        boolean isSelHeader = false;

        // 電文から受け取ったBOをコピーするためのBOです。
        SComContactHeaderGetResBO reS = null;
        // 検索結果保持リストを宣言します。
        ArrayList lst = null;
        // SQL結果格納変数
        HashMap rsetData = new HashMap();

        try {

            if (componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY) instanceof CustContactListOfEquipReqBO) {

                if (MHH.isDebug()) {
                    MHH.debug("電文からリクエストBOを取得します。お客様設備");
                }

                // 電文からリクエストBOを取得します。お客様設備
                reqE = (CustContactListOfEquipReqBO)componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY);
                // 電文共通ヘッダをコピーします。
                reS = new SComContactHeaderGetResBO(reqE);

                reS.setBillId(reqE.getBillId());
                reS.setTaiouId(getTaiouIdFromCsMessage(
                                        // CW22-0158SI 水平展開 追加行
                                        conn,
                                        reqE.getTaiouId(),
                                        reqE.getBillId(),
                                        reqE.getKeihoId(),
                                        reqE.getSotiId(),
                                        reqE.getUserId()));
                reS.setSitenCd(reqE.getSitenCd());
                reS.setEigyoCd(reqE.getEigyoCd());
                reS.setScCd(reqE.getScCd());
                reS.setSotiId(reqE.getSotiId());
                reS.setKeihoId(reqE.getKeihoId());
                // 対応基本が取得できた場合は、リクエスト情報に設定します。(情報配信業務で仕様)
                reqE.setTaiouId(reS.getTaiouId());

                // ヘッダ検索フラグを設定します。
                isSelHeader = reqE.getIsSelHeader();

            } else if (componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY) instanceof CustContactListOfBillReqBO) {

                if (MHH.isDebug()) {
                    MHH.debug("電文からリクエストBOを取得します。お客様ビル");
                }

                // 電文からリクエストBOを取得します。お客様ビル
                reqB = (CustContactListOfBillReqBO)componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY);
                // 電文共通ヘッダをコピーします。
                reS = new SComContactHeaderGetResBO(reqB);

                reS.setBillId(reqB.getBillId());
                reS.setTaiouId(getTaiouIdFromCsMessage(
                                        // CW22-0158SI 水平展開 追加行
                                        conn,
                                        reqB.getTaiouId(),
                                        reqB.getBillId(),
                                        reqB.getKeihoId(),
                                        reqB.getSotiId(),
                                        reqB.getUserId()));
                reS.setSitenCd(reqB.getSitenCd());
                reS.setEigyoCd(reqB.getEigyoCd());
                reS.setScCd(reqB.getScCd());
                reS.setKeihoId(reqB.getKeihoId());

                // 対応基本が取得できた場合は、リクエスト情報に設定します。(情報配信業務で仕様)
                reqB.setTaiouId(reS.getTaiouId());

                // ヘッダ検索フラグを設定します。
                isSelHeader = reqB.getIsSelHeader();

            } else if (componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY) instanceof NTTFFEContactListReqBO) {

                if (MHH.isDebug()) {
                    MHH.debug("電文からリクエストBOを取得します。NTT");
                }

                // 電文からリクエストBOを取得します。NTT
                reqN = (NTTFFEContactListReqBO)componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY);
                // 電文共通ヘッダをコピーします。
                reS = new SComContactHeaderGetResBO(reqN);

                reS.setBillId(reqN.getBillId());
                reS.setTaiouId(getTaiouIdFromCsMessage(
                                        // CW22-0158SI 水平展開 追加行
                                        conn,
                                        reqN.getTaiouId(),
                                        reqN.getBillId(),
                                        reqN.getKeihoId(),
                                        null,
                                        reqN.getUserId()));
                reS.setSitenCd(reqN.getSitenCd());
                reS.setEigyoCd(reqN.getEigyoCd());
                reS.setScCd(reqN.getScCd());
                reS.setKeihoId(reqN.getKeihoId());

                // 対応基本が取得できた場合は、リクエスト情報に設定します。(情報配信業務で仕様)
                reqN.setTaiouId(reS.getTaiouId());

                // ヘッダ検索フラグを設定します。
                isSelHeader = reqN.getIsSelHeader();
            }

//            if (!isSelHeader) {
            /*
             * 何で対応基本IDをCS間ではStringでわたしているかは不明ですが、
             * それに沿った対応をします。
             */
            // 対応基本存在フラグを設定します。
            boolean isTaiou = true;
            final String LONG_NULL_TAIOU = new Long(NullValueConstants.LONG_NULL).toString();

            if (reS.getTaiouId() == null || reS.getTaiouId().equals("") || LONG_NULL_TAIOU.equals(reS.getTaiouId())) {
                isTaiou = false;
            }

            // 再表示時で対応基本IDがある場合、再表示時で対応基本IDも警報IDもない場合はヘッダ情報を取得しない。
            // （ことが正式な仕様だと思いますが、対応が消されたときのことも考えて何度も取得しにいきます）
//            if (isTaiou) {
//                //ヘッダ情報取得済みの場合は正常終了します。
//                if (MHH.isDebug()) {
//                    MHH.debug("##### ヘッダ情報取得済み #####");
//                }
//                reS.setHeader(new HashMap());
//                componentContext.put(SComContactHeaderGetResBO.HEADER_INFO, reS);
//                return;
//            }
             // ヘッダ情報が入っているhashmapです。
            HashMap headHash = null;

            if (MHH.isDebug()) {
                MHH.debug("<szk 1>");
                MHH.debug("ヘッダ情報の取得");
                MHH.debug("対応基本ID = " + reS.getTaiouId());
                MHH.debug("　　警報ID = " + reS.getKeihoId());
            }

            // CW22-0158SI 水平展開 削除開始
            // v2_2-18 追加開始
            //// 対応基本ＩＤが無しで、警報ＩＤがある場合
            //if (reS.getTaiouId() == null && reS.getKeihoId() != NullValueConstants.LONG_NULL) {
            //    // 警報ＩＤで対応基本ＩＤを取得する
            //    SComContactHeaderGet2DAO headDao = new SComContactHeaderGet2DAO();
            //    Long taiouID = headDao.selectTaiou(conn, reS);
            //    if (taiouID != null) {
            //        reS.setTaiouId(taiouID.toString());
            //    }
            //}
            // v2_2-18 追加終了
            // CW22-0158SI 水平展開 削除開始

            if (reS.getTaiouId() != null) {

                // ************************************
                // 対応基本IDでヘッダ情報を取得します。
                // ************************************

                if (MHH.isDebug()) {
                    MHH.debug("<szk 2>");
                    MHH.debug("対応基本ID 有り");
                }

                SComContactHeaderGetDAO headDao = new SComContactHeaderGetDAO();
                lst = (ArrayList)headDao.select(conn, reS);

                if (MHH.isDebug()) {
                    MHH.debug("<szk 2.1>");
                    MHH.debug("ヘッダ情報をレスポンスに設定");
                    MHH.debug("ヘッダ情報検索結果 = " + lst.toString());
                }
                // CWK2-0207 SI4, CWK2-0208 SI4, CWK2-0209 SI4 修正開始
                // ヘッダ情報が見つからなかった場合の条件を正しく修正。
                // 項目にNULLの詰まったMapが帰ってくる。
//                if (lst.size() == 0) {
                if (lst.size() == 0 || ((Map) lst.iterator().next()).get(SComContactHeaderGetResBO.TAIOU_NO) == null) {
                // CWK2-0207 SI4, CWK2-0208 SI4, CWK2-0209 SI4 修正終了
                    // CWK2-0207 SI4, CWK2-0208 SI4, CWK2-0209 SI4 修正開始
//                            instanceof CustContactListOfEquipReqBO) {
//                        // CS間レスポンスメッセージ (共通ヘッダをリクエストからコピー)
//                        resE = new CustContactListOfEquipResBO(reS);
//                        // 検索結果が0件だったら、エラー
//                        // エラー電文
//                        resE.setDialogMessageId(SEARCH_RESULT_ZERO);
//                        resE.setProcessResult(RESULT_NO_HEADER_DATA);
//                        // エラー電文セット(コンポーネントコンテキスト)
//                        componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resE);
//
//                    } else if (componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY)
//                            instanceof CustContactListOfBillReqBO) {
//                        // CS間レスポンスメッセージ (共通ヘッダをリクエストからコピー)
//                        resB = new CustContactListOfBillResBO(reS);
//                        // 検索結果が0件だったら、エラー
//                        // エラー電文
//                        resB.setDialogMessageId(SEARCH_RESULT_ZERO);
//                        resB.setProcessResult(RESULT_NO_HEADER_DATA);
//                        // エラー電文セット(コンポーネントコンテキスト)
//                        componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resB);
//
//                    } else if (componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY)
//                            instanceof NTTFFEContactListReqBO) {
//                        // CS間レスポンスメッセージ (共通ヘッダをリクエストからコピー)
//                        resN = new NTTFFEContactListResBO(reS);
//                        // 検索結果が0件だったら、エラー
//                        // エラー電文
//                        resN.setDialogMessageId(SEARCH_RESULT_ZERO);
//                        resN.setProcessResult(RESULT_NO_HEADER_DATA);
//                        // エラー電文セット(コンポーネントコンテキスト)
//                        componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resN);
//                    }
//
//                    throw new EscapeBusinessComponentException();
                    AbstractCsMessage erroRes = null;
                    // エラー電文をリクエストの方によって設定する。
                    if (componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY)
                            instanceof CustContactListOfEquipReqBO) {
                        erroRes = new CustContactListOfEquipResBO(reS);
                    } else if (componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY)
                            instanceof CustContactListOfBillReqBO) {
                        erroRes = new CustContactListOfBillResBO(reS);
                    } else if (componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY)
                            instanceof NTTFFEContactListReqBO) {
                        erroRes = new NTTFFEContactListResBO(reS);
                    }
                    erroRes.setDialogMessageId(HEADER_NOT_FOUND);
                    erroRes.setProcessResult(RESULT_NO_HEADER_DATA);
                    componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, erroRes);
                    // 処理終了
                    return;
                    // CWK2-0207 SI4, CWK2-0208 SI4, CWK2-0209 SI4 修正終了
                }

                // ヘッダー情報が取得できなかったら、エラーにする。
                if (lst == null || lst.isEmpty()) {
                    //エラー電文
                    headHash = new HashMap();
                } else {
                    headHash = (HashMap)lst.get(0);
                }

                // 検索用のインスタンスです。
                SelectClause selClause = new SelectClause();
                WhereClause where = new WhereClause();
                OrderByClause ordClause = new OrderByClause();
                HintClause hintClauseSel = new HintClause();

                // 資産管理会社名称を取得します。
                // 資産管理会社（設備）ＩＤ
                String sisanID = (String) headHash
                        .get(SComContactHeaderGetResBO.SISNKAI_SO_RID);
                if (sisanID != null && sisanID.length() > 0) {
                    // ヒント句です。
                    hintClauseSel.clear();
                    hintClauseSel.setComment(HINT_SEL);

                    // 簡易SELECT文を発行します。
                    selClause.clear();
                    where.clear();
                    ordClause.clear();

                    // 検索条件です。
                    where.longColumn("A_SISNKAI_RID").equal(
                            Long.parseLong((String)headHash.get(SComContactHeaderGetResBO.SISNKAI_SO_RID)));

                    if (SimpleSQLExecuter.selectCount(conn, "E_SISNKAI", where, hintClauseSel) != 0) {
                        selClause.clear();
                        // SELECT文の項目です。
                        selClause.setDistinct(true);
                        selClause.column("A_SISNKAI_NM");

                        // SQL文を発行します。
                        Iterator it2 =
                            SimpleSQLExecuter.select(conn, "E_SISNKAI", selClause, where, hintClauseSel).iterator();

                        if (it2.hasNext()) {
                            // SQL実行結果をHashMapにキャストし格納します。
                            rsetData = (HashMap)it2.next();
                            setubiKaisya = String.valueOf(rsetData.get("A_SISNKAI_NM"));
                        }
                    } else {
                        setubiKaisya = "？？？？？？？？？？？？？？？？？？？？？？？？？？？？？？";
                    }
                } else {
                    setubiKaisya = "？？？？？？？？？？？？？？？？？？？？？？？？？？？？？？";
                }
                //終報連絡状態ＣＤ
                String renEndCd = (String) headHash.get(SComContactHeaderGetResBO.REN_END_CD);

                if (renEndCd != null && renEndCd.length() > 0) {
                    // ヒント句です。
                    hintClauseSel.clear();
                    hintClauseSel.setComment(HINT_SEL);

                    // 簡易SELECT文を発行します。
                    selClause.clear();
                    where.clear();
                    ordClause.clear();

                    //SELECT文の項目です。
                    selClause.setDistinct(true);
                    selClause.column("A_REN_END_NM");

                    // 検索条件です。
                    where.intColumn("A_REN_END_CD").equal(Integer.parseInt(renEndCd));

                    // SQL文を発行します。
                    Iterator it1 =
                        SimpleSQLExecuter.select(conn, "E_REN_END", selClause, where, hintClauseSel).iterator();

                    if (it1.hasNext()) {
                        // SQL実行結果をHashMapにキャストし格納します。
                        rsetData = (HashMap)it1.next();
                        shuhouMeishou = String.valueOf(rsetData.get("A_REN_END_NM"));
                    }
                }

            } else if (reS.getKeihoId() != NullValueConstants.LONG_NULL) {
                // 対応基本IDが取得できなかった場合
                // 警報IDが取得できた場合

                if (MHH.isDebug()) {
                    MHH.debug("<szk 3>");
                    MHH.debug("対応基本ID なし");
                }

                // ********************************
                // 警報IDでヘッダ情報を取得します。
                // ********************************
                SComContactHeaderGet2DAO headDao = new SComContactHeaderGet2DAO();
                lst = (ArrayList)headDao.select(conn, reS);

                if (MHH.isDebug()) {
                    MHH.debug("ヘッダ情報をレスポンスに設定");
                    MHH.debug("ヘッダ情報検索結果 = " + lst.toString());
                }

                if (lst.size() == 0) {
                    // CWK2-0207 SI4, CWK2-0208 SI4, CWK2-0209 SI4 修正開始
//                    if (componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY)
//                            instanceof CustContactListOfEquipReqBO) {
//                        // CS間レスポンスメッセージ (共通ヘッダをリクエストからコピー)
//                        resE = new CustContactListOfEquipResBO(reS);
//                        // 検索結果が0件だったら、エラー
//                        // エラー電文
//                        resE.setDialogMessageId(SEARCH_RESULT_ZERO);
//                        resE.setProcessResult(RESULT_NO_HEADER_DATA);
//                        // エラー電文セット(コンポーネントコンテキスト)
//                        componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resE);
//
//                    } else if (componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY)
//                            instanceof CustContactListOfBillReqBO) {
//                        // CS間レスポンスメッセージ (共通ヘッダをリクエストからコピー)
//                        resB = new CustContactListOfBillResBO(reS);
//                        // 検索結果が0件だったら、エラー
//                        // エラー電文
//                        resB.setDialogMessageId(SEARCH_RESULT_ZERO);
//                        resB.setProcessResult(RESULT_NO_HEADER_DATA);
//                        // エラー電文セット(コンポーネントコンテキスト)
//                        componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resB);
//
//                    } else if (componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY)
//                            instanceof NTTFFEContactListReqBO) {
//                        // CS間レスポンスメッセージ (共通ヘッダをリクエストからコピー)
//                        resN = new NTTFFEContactListResBO(reS);
//                        // 検索結果が0件だったら、エラー
//                        // エラー電文
//                        resN.setDialogMessageId(SEARCH_RESULT_ZERO);
//                        resN.setProcessResult(RESULT_NO_HEADER_DATA);
//                        // エラー電文セット(コンポーネントコンテキスト)
//                        componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resN);
//                    }
//
//                    throw new EscapeBusinessComponentException();
                    // ヘッダ情報が検索できなかった場合
                    AbstractCsMessage errorRes = null;
                    if (componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY)
                            instanceof CustContactListOfEquipReqBO) {
                        errorRes = new CustContactListOfEquipResBO(reS);
                    } else if (componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY)
                            instanceof CustContactListOfBillReqBO) {
                        errorRes = new CustContactListOfBillResBO(reS);
                    } else if (componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY)
                            instanceof NTTFFEContactListReqBO) {
                        errorRes = new NTTFFEContactListResBO(reS);
                    }

                    // エラーコードをセットする。
                    errorRes.setDialogMessageId(HEADER_NOT_FOUND);
                    errorRes.setProcessResult(RESULT_NO_HEADER_DATA);
                    // エラー電文セット(コンポーネントコンテキスト)
                    componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, errorRes);
                    // 処理終了
                    return;
                    // CWK2-0207 SI4, CWK2-0208 SI4, CWK2-0209 SI4 修正終了
                }

                // ヘッダー情報が取得できなかったら、エラーにする。
                if (lst == null || lst.isEmpty()) {
                    //エラー電文
                    headHash = new HashMap();
                } else {
                    headHash = (HashMap)lst.get(0);
                }

                // 検索用のインスタンスです。
                SelectClause selClause = new SelectClause();
                WhereClause where = new WhereClause();
                OrderByClause ordClause = new OrderByClause();
                HintClause hintClauseSel = new HintClause();

                // 資産管理会社名称を取得します。
                // 資産管理会社（設備）ＩＤ
                String sisanID = (String) headHash
                        .get(SComContactHeaderGetResBO.SISNKAI_SO_RID);
                if (sisanID != null && sisanID.length() > 0) {
                    // ヒント句です。
                    hintClauseSel.clear();
                    hintClauseSel.setComment(HINT_SEL);

                    // 簡易SELECT文を発行します。
                    selClause.clear();
                    where.clear();
                    ordClause.clear();

                    // 検索条件です。
                    where.longColumn("A_SISNKAI_RID").equal(
                            Long.parseLong((String)headHash.get(SComContactHeaderGetResBO.SISNKAI_SO_RID)));

                    if (SimpleSQLExecuter.selectCount(conn, "E_SISNKAI", where, hintClauseSel) != 0) {
                        selClause.clear();
                        // SELECT文の項目です。
                        selClause.setDistinct(true);
                        selClause.column("A_SISNKAI_NM");
                        // SQL文を発行します。
                        Iterator it2 =
                            SimpleSQLExecuter.select(conn, "E_SISNKAI", selClause, where, hintClauseSel).iterator();
                        if (it2.hasNext()) {
                            // SQL実行結果をHashMapにキャストし格納します。
                            rsetData = (HashMap)it2.next();
                            setubiKaisya = String.valueOf(rsetData.get("A_SISNKAI_NM"));
                        }
                    } else {
                        setubiKaisya = "？？？？？？？？？？？？？？？？？？？？？？？？？？？？？？";
                    }
                } else {
                    setubiKaisya = "？？？？？？？？？？？？？？？？？？？？？？？？？？？？？？";
                }
            } else {
                // 対応基本IDが取得できなかった場合
                // 警報IDが取得できなかった場合

                if (MHH.isDebug()) {
                    MHH.debug("対応基本ID なし 警報ID なし");
                }

                // ****************************************************************
                // 連絡先ヘッダ情報名称検索DAOを用いて名称を取得します。
                // ****************************************************************
                ItemNameGetDAO headDao = new ItemNameGetDAO(reS.getUserId());
                ItemNameGetBO itemNameGetBo = new ItemNameGetBO();

                itemNameGetBo.setBillId(reS.getBillId());           // ビルID
                itemNameGetBo.setSitenCd((short)reS.getSitenCd());  // エリア支店CD
                itemNameGetBo.setEigyoCd((short)reS.getEigyoCd());  // 県域支店CD
                itemNameGetBo.setSCCd((short)reS.getScCd());        // サービスセンターCD

                lst = (ArrayList)headDao.select(conn, itemNameGetBo);

                if (MHH.isDebug()) {
                    MHH.debug("ヘッダ情報をレスポンスに設定");
                    MHH.debug("ヘッダ情報検索結果 = " + lst.toString());
                }

                if (lst.size() == 0) {
                    // CWK2-0207 SI4, CWK2-0208 SI4, CWK2-0209 SI4 修正開始
//                    if (componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY)
//                            instanceof CustContactListOfEquipReqBO) {
//                        // CS間レスポンスメッセージ (共通ヘッダをリクエストからコピー)
//                        resE = new CustContactListOfEquipResBO(reS);
//                        // 検索結果が0件だったら、エラー
//                        // エラー電文
//                        resE.setDialogMessageId(SEARCH_RESULT_ZERO);
//                        resE.setProcessResult(RESULT_NO_HEADER_DATA);
//                        // エラー電文セット(コンポーネントコンテキスト)
//                        componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resE);
//
//                    } else if (componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY)
//                            instanceof CustContactListOfBillReqBO) {
//                        // CS間レスポンスメッセージ (共通ヘッダをリクエストからコピー)
//                        resB = new CustContactListOfBillResBO(reS);
//                        // 検索結果が0件だったら、エラー
//                        // エラー電文
//                        resB.setDialogMessageId(SEARCH_RESULT_ZERO);
//                        resB.setProcessResult(RESULT_NO_HEADER_DATA);
//                        // エラー電文セット(コンポーネントコンテキスト)
//                        componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resB);
//
//                    } else if (componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY)
//                            instanceof NTTFFEContactListReqBO) {
//                        // CS間レスポンスメッセージ (共通ヘッダをリクエストからコピー)
//                        resN = new NTTFFEContactListResBO(reS);
//                        // 検索結果が0件だったら、エラー
//                        // エラー電文
//                        resN.setDialogMessageId(SEARCH_RESULT_ZERO);
//                        resN.setProcessResult(RESULT_NO_HEADER_DATA);
//                        // エラー電文セット(コンポーネントコンテキスト)
//                        componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resN);
//                    }
//
//                    throw new EscapeBusinessComponentException();
                    AbstractCsMessage errorRes = null;
                    if (componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY)
                            instanceof CustContactListOfEquipReqBO) {
                        errorRes = new CustContactListOfEquipResBO(reS);

                    } else if (componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY)
                            instanceof CustContactListOfBillReqBO) {
                        errorRes = new CustContactListOfBillResBO(reS);

                    } else if (componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY)
                            instanceof NTTFFEContactListReqBO) {
                        errorRes = new NTTFFEContactListResBO(reS);
                    }
                    resE.setDialogMessageId(HEADER_NOT_FOUND);
                    resE.setProcessResult(RESULT_NO_HEADER_DATA);
                    // エラー電文セット(コンポーネントコンテキスト)
                    componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, errorRes);
                    // 処理終了
                    return;
                    // CWK2-0207 SI4, CWK2-0208 SI4, CWK2-0209 SI4 修正終了
                }

                // ヘッダー情報が取得できなかったら、エラーにする。
                if (lst == null || lst.isEmpty()) {
                    //エラー電文
                    headHash = new HashMap();
                } else {
                    headHash = (HashMap)lst.get(0);
                }
            }

            // タイマーは一回目だけを取得します。
            int intTimer = 0;
            boolean timerErr = false;

            // 汎用コードマスタクラスを使用してタイマー値を取得します。
            strTimer = MultipurpCodeManager.getMultipurpCode(conn,
                                                             MultipurpCodeManager.SCR_REFLESH_VALUE,
                                                             A_CODE_PROP_TIMER,
                                                             MultipurpCodeManager.CODE_PROP1);

            if (MHH.isDebug()) {
                MHH.debug("連絡系画面タイマ値:" + strTimer);
            }

            // タイマー値は数字である、０より大きい
            if (strTimer != null && strTimer.length() > 0) {
                try {
                    intTimer = Integer.parseInt(strTimer);
                    if (intTimer <= 0) {
                        timerErr = true;
                    }
                } catch (NumberFormatException e) {
                    timerErr = true;
                }
            } else {
                timerErr = true;
            }

            if (MHH.isDebug()) {
                MHH.debug("<szk 5>");
                MHH.debug("連絡系画面タイマ値エラー判定");
                MHH.debug("エラー判定結果 = " + timerErr);
            }

            if (timerErr) {
                if (componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY)
                        instanceof CustContactListOfEquipReqBO) {
                    // CS間レスポンスメッセージ (共通ヘッダをリクエストからコピー)
                    resE = new CustContactListOfEquipResBO(reS);
                    // 検索結果が0件だったら、エラー
                    // エラー電文
                    resE.setDialogMessageId(TIMER_ERROR_DIALOG);
                    resE.setProcessResult(RESULT_NO_HEADER_DATA);
                    // エラー電文セット(コンポーネントコンテキスト)
                    componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resE);

                } else if (componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY)
                        instanceof CustContactListOfBillReqBO) {
                    // CS間レスポンスメッセージ (共通ヘッダをリクエストからコピー)
                    resB = new CustContactListOfBillResBO(reS);
                    // 検索結果が0件だったら、エラー
                    // エラー電文
                    resB.setDialogMessageId(TIMER_ERROR_DIALOG);
                    resB.setProcessResult(RESULT_NO_HEADER_DATA);
                    // エラー電文セット(コンポーネントコンテキスト)
                    componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resB);

                } else if (componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY)
                        instanceof NTTFFEContactListReqBO) {
                    // CS間レスポンスメッセージ (共通ヘッダをリクエストからコピー)
                    resN = new NTTFFEContactListResBO(reS);
                    // 検索結果が0件だったら、エラー
                    // エラー電文
                    resN.setDialogMessageId(TIMER_ERROR_DIALOG);
                    resN.setProcessResult(RESULT_NO_HEADER_DATA);
                    // エラー電文セット(コンポーネントコンテキスト)
                    componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resN);
                }
                throw new EscapeBusinessComponentException();
            } else {
                // 取得したヘッダ情報を格納します。
                headHash.put(SComContactHeaderGetResBO.TIMER, strTimer);
                headHash.put(SComContactHeaderGetResBO.SISNKAI_SO_NM, setubiKaisya);
                headHash.put(SComContactHeaderGetResBO.TAIOU_ID, reS.getTaiouId());
                headHash.put(SComContactHeaderGetResBO.REN_END_NM, shuhouMeishou);
                reS.setHeader(headHash);
                // お客様連絡先一覧(ビル)からは、装置IDがわたってこないので、パラメータに設定します。
                if (reqB != null && reqB.getSotiId() == null
                        && headHash.containsKey(SComContactHeaderGetResBO.SOTI_ID)) {
                    reqB.setSotiId((String)headHash.get(SComContactHeaderGetResBO.SOTI_ID));
                    reS.setSotiId((String)headHash.get(SComContactHeaderGetResBO.SOTI_ID));
                }

                componentContext.put(SComContactHeaderGetResBO.HEADER_INFO, reS);

                if (MHH.isDebug()) {
                    MHH.debug("<szk 6>");
                    MHH.debug("ヘッダ情報検索結果の設定終了");
                    MHH.debug("ヘッダ情報検索結果 = " + reS.toString());
                    MHH.debug("");
                }
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 対応基本の存在チェックを行い。存在した場合対応基本IDを返します。</p>
     * <p>[詳 細] ・対応基本の存在チェックは以下のように行われます。
     * １、リクエスト情報に対応基本IDが存在しているか。
     * ２、警報履歴にひもづく対応基本が存在するか。
     * 上記のチェックの結果対応基本が存在していない場合NULLを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  conn    コネクション
     * @param  TaiouId 対応基本ＩＤ
     * @param  BillId  ビルＩＤ
     * @param  KeihoId 警報ＩＤ
     * @param  SotiId  装置ＩＤ
     * @param  UserId  ユーザＩＤ
     * @return 対応基本ＩＤ
     * @throws SQLException DB操作失敗時
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    // CW22-0158SI 水平展開 修正開始
    //private String getTaiouIdFromCsMessage(String TaiouId, String BillId, long KeihoId, String SotiId, String UserId)
    private String getTaiouIdFromCsMessage(DBConnection conn,
            String TaiouId, String BillId, long KeihoId, String SotiId, String UserId)
    // CW22-0158SI 水平展開 修正開始
        throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("対応基本存在チェック start");
            MHH.debug("引数　対応基本ID = " + TaiouId);
            MHH.debug("　　　ビ　ル　ID = " + BillId);
            MHH.debug("　　　警　報　ID = " + KeihoId);
            MHH.debug("　　　装　置　ID = " + SotiId);
            MHH.debug("　　　ユーザーID = " + UserId);
        }

        // 返却用対応基本ID
        long taiouId = NullValueConstants.LONG_NULL;
        String strTaiouID = null;
        final String EMPTY_STRING = "";                                             // 空文字
        final String LONG_NULL = new Long(NullValueConstants.LONG_NULL).toString(); // LONGNULL 文字列表現

        // 対応IDチェック
        if (TaiouId != null  && !EMPTY_STRING.equals(TaiouId) && !LONG_NULL.equals(TaiouId)) {
            // リクエストBOに対応基本IDが設定されている場合
            if (MHH.isDebug()) {
                MHH.debug("リクエスト内で既に対応基本ＩＤが指定されています。");
            }
            taiouId = new Long(TaiouId).longValue();

        } else {
            // CW22-0158SI 水平展開 修正開始
            // 対応基本IDが存在しない場合
            if (MHH.isDebug()) {
                MHH.debug("リクエストに対応基本ＩＤが存在しません、警報ＩＤから対応基本ＩＤを求めます。");
            }
            //
            //BusinessComponentContext context = getBusinessComponentContext();
            //SupportBasicExistCheckBC bc = new SupportBasicExistCheckBC(context);
            //SupportBasicExistCheckBO bo = new SupportBasicExistCheckBO();
            //
            //// 対応基本存在チェック用ＢＯの作成
            //bo.setBillId(BillId);
            //bo.setKeihoId(KeihoId);
            //bo.setSotiId(SotiId);
            //bo.setUserId(UserId);
            //
            //// 存在チェックＢＣを実行し対応基本ＩＤを取得する
            //context.put(SupportBasicExistCheckBO.PARAM_KEY, bo);
            //bc.action();
            //taiouId = ((SupportBasicExistCheckBO)context.get(SupportBasicExistCheckBO.PARAM_KEY)).getTaiouId();
            // 対応基本ＩＤが無しで、警報ＩＤがある場合
            if (KeihoId != NullValueConstants.LONG_NULL) {
                SComContactHeaderGet2DAO selDao = new SComContactHeaderGet2DAO();
                SComContactHeaderGetResBO req = new SComContactHeaderGetResBO();
                req.setKeihoId(KeihoId);
                req.setUserId(UserId);
                Long tempTaiouId = selDao.selectTaiou(conn, req);
                if (tempTaiouId != null) {
                    taiouId = tempTaiouId.longValue();
                }
            }
            // CW22-0158SI 水平展開 修正開始
        }

        if (taiouId != NullValueConstants.LONG_NULL) {
            // 対応IDが null 値で無い場合は取得する
            if (MHH.isDebug()) {
                MHH.debug("対応IDはヌルじゃないよ。");
            }
            strTaiouID = new Long(taiouId).toString();
        }

        if (MHH.isDebug()) {
            MHH.debug("処理結果");
            MHH.debug("対応基本ID = " + strTaiouID);
            MHH.debug("対応基本存在チェック end");
        }

        return strTaiouID;
    }
}
/*
 * $Log: SComContactHeaderGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
