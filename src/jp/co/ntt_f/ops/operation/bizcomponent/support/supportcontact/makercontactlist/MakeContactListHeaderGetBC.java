package jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.makercontactlist;

import java.sql.SQLException;
import java.util.Collection;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.supportcontact.SComContactHeaderGet2DAO;
import jp.co.ntt_f.ops.common.bizcomponent.supportcontact.SComContactHeaderGetDAO;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.common.SComContactHeaderGetResBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.makercontactlist.MakerContactListReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.makercontactlist.MakerContactListResBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.common.SupportBasicExistCheckBC;
import jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.common.SupportBasicExistCheckBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] メーカ連絡先一覧ヘッダ部取得ビジネスコンポーネントです。</p>
 * <p>[詳 細] SQL実行用抽象クラスを使用したデータベースアクセスクラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/05/08 CWK2-0210 SI4 対応。
 *            2006/09/20 CWK2-0170 MA 対応。
 *            2007/02/13 v2_2-18 変更。
 *            2007/03/10 CW22-0158SI 水平展開 変更。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝
 * @author 2006/05/08 辻本 雅章 CWK2-0210 SI4 故障対応
 * @author 2006/09/20 武正 貴嗣 CWK2-0170 MA 故障対応
 * @author 2007/02/13 松島 寿   v2_2-18 変更
 * @author 2007/03/10 松島 寿   CW22-0158SI 水平展開 変更
 */
public class MakeContactListHeaderGetBC extends
        AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MakeContactListHeaderGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名を格納し、返却します。
     */
    private static final String FUNCTION_NAME = "メーカ連絡先一覧ヘッダ部取得BC";

    /**
     * 検索結果がゼロ件だった場合のメッセージIDです。
     */
    private static final String SEARCH_RESULT_ZERO = "CZ00013";

    // CWK2-0210 SI4 修正開始
    /**
     * 検索結果がゼロ件だった場合のメッセージIDです。
     */
    private static final String HEADER_NOT_FOUND = "CZ00121";
    // CWK2-0210 SI4 修正終了

    /**
     * タイマー不正の場合、ダイアログのメッセージＩＤです。
     */
    private static final String TIMER_ERROR_DIALOG = "CZ00114";

    /**
     * 汎用コードマスタタイマ設定値のコード値です。
     */
    private static final String A_CODE_PROP_TIMER = "2";

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "MakeContactListHeaderGetBC";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(MakeContactListHeaderGetBC.class);

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PGNAME);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MakeContactListHeaderGetBC(BusinessComponentContext context) {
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

        // リクエストBOを宣言します。
        MakerContactListReqBO req = (MakerContactListReqBO) context
                .get(ICsMessage.REQUEST_MESSAGE_KEY);

        // レスポンスBOを宣言します。
        MakerContactListResBO res = new MakerContactListResBO(req);
        try {
            // コネクションの取得をします。
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 簡易SQL
            SelectClause selClause = new SelectClause();
            WhereClause where = new WhereClause();
            OrderByClause ordClause = new OrderByClause();
            HintClause hintClauseSel = new HintClause();

            // ヒント句です。
            hintClauseSel.setComment(HINT_SEL);

            // タイマーは一回目だけを取得します。
            String strTimer = null;
            int intTimer = 0;
            boolean timerErr = false;

            if (req.getTimerFlg() == 0) {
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

                // タイマー値が不正の場合、エラーにする。
                if (timerErr) {
                    // エラー電文
                    res.setDialogMessageId(TIMER_ERROR_DIALOG);
                    res.setDialogMessage(MessageHandlerUtil
                            .getMessage(TIMER_ERROR_DIALOG));
                    res
                            .setProcessResult(MakerContactListResBO.RESULT_NO_TIMER_DATA);

                    // エラー電文セット(コンポーネントコンテキスト)
                    context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
                    throw new EscapeBusinessComponentException();
                }
            }

            // ヘッダーデータを取得するためのBOです。
            SComContactHeaderGetResBO sreq = new SComContactHeaderGetResBO(req);

            // リクエストBOから対応IDを取得します。
            long taiouId = getTaiouIdFromCsMessage(conn, req);

            // ヘッダー情報検索結果
            Collection headResult = null;

            Map headMap = null;

            // CW22-0158SI 水平展開 削除開始
            // v2_2-18 追加開始
            // 対応基本ＩＤが無しで、警報ＩＤがある場合
            //if (taiouId == NullValueConstants.LONG_NULL && req.getKeihoId() != NullValueConstants.LONG_NULL) {
            //    // 警報ＩＤで対応基本ＩＤを取得する
            //    SComContactHeaderGetResBO resBo = new SComContactHeaderGetResBO();
            //    resBo.setKeihoId(req.getKeihoId());
            //    SComContactHeaderGet2DAO headDao = new SComContactHeaderGet2DAO();
            //    Long wkTaiouId = headDao.selectTaiou(conn, resBo);
            //    if (wkTaiouId != null) {
            //        taiouId = wkTaiouId.longValue();
            //    }
            //}
            // v2_2-18 追加終了
            // CW22-0158SI 水平展開 削除終了

            // 対応IDがあれば、対応IDでヘッダー情報を取得します。
            if (taiouId != NullValueConstants.LONG_NULL) {
                // リクエストBOに取得した対応IDの設定を行う。
                req.setTaiouId(taiouId);

                // 検索条件をセットします。
                sreq = new SComContactHeaderGetResBO(req);
                sreq.setTaiouId(Long.toString(taiouId));

                // DAOを生成します。
                ISelectDataAccessObject headDao = new SComContactHeaderGetDAO();

                // DAOを実行します。
                headResult = headDao.select(conn, sreq);

                // CWK2-0210 SI4 修正開始
                // ヘッダ取得が取得できなかった場合（対応番号がNULLの場合）
                if (headResult == null
                        || headResult.isEmpty()
                        || ((Map) headResult.iterator().next()).get(
                                SComContactHeaderGetResBO.TAIOU_NO) == null) {

                    res.setDialogMessageId(HEADER_NOT_FOUND);
                    res.setDialogMessage(MessageHandlerUtil.getMessage(HEADER_NOT_FOUND));
                    res.setProcessResult(MakerContactListResBO.RESULT_NO_HEADER_DATA);

                    // エラー電文セット(コンポーネントコンテキスト)
                    context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
                    // ヘッダ取得処理を終了する。

                    if (MHH.isDebug()) {
                        MHH.debug("ヘッダ情報が取得できませんでした。");
                    }

                    // 処理終了
                    return;
                }
                // CWK2-0210 SI4 修正終了

                if (MHH.isDebug()) {
                    MHH.debug("ヘッダ情報をレスポンスに設定");
                    MHH.debug("ヘッダ情報検索結果 = " + headResult.toString());
                }

                // 対応IDがなければ、警報IDでヘッダー情報を取得します。
            } else {

                // 検索条件をセットします。
                sreq = new SComContactHeaderGetResBO(req);
                sreq.setKeihoId(req.getKeihoId());
                // CWK2-0170 MA 追加行
                sreq.setSotiId(req.getSotiId());

                // DAOを生成します。
                SComContactHeaderGet2DAO headDao2 = new SComContactHeaderGet2DAO();
                headResult = headDao2.select(conn, sreq);

                // CWK2-0210 SI4 修正開始
                // ヘッダ情報が取得できなかった場合
                if (headResult == null || headResult.isEmpty()) {

                    // エラー情報をレスポンスに設定する。
                    res.setDialogMessageId(HEADER_NOT_FOUND);
                    res.setDialogMessage(MessageHandlerUtil.getMessage(HEADER_NOT_FOUND));
                    res.setProcessResult(MakerContactListResBO.RESULT_NO_HEADER_DATA);

                    // エラー電文セット(コンポーネントコンテキスト)
                    context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
                    // ヘッダ取得処理を終了する。

                    if (MHH.isDebug()) {
                        MHH.debug("ヘッダ情報が取得できませんでした。");
                    }

                    // 処理終了
                    return;
                }
                // CWK2-0210 SI4 修正終了

                if (MHH.isDebug()) {
                    MHH.debug("ヘッダ情報をレスポンスに設定");
                    MHH.debug("ヘッダ情報検索結果 = " + headResult.toString());
                }
            }

            // CWK2-0210 SI4 修正開始
            // ヘッダー情報が取得できなかったら、エラーにする。
//            if (headResult == null || headResult.isEmpty()) {
//                // エラー電文
//                headMap = new HashMap();
//                res.setDialogMessageId(SEARCH_RESULT_ZERO);
//                res.setDialogMessage(MessageHandlerUtil
//                        .getMessage(SEARCH_RESULT_ZERO));
//                res.setProcessResult(MakerContactListResBO.RESULT_NO_HEADER_DATA);
//
//                // エラー電文セット(コンポーネントコンテキスト)
//                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
//                throw new EscapeBusinessComponentException();
//            } else {
//                headMap = (Map) headResult.iterator().next();
//            }
            headMap = (Map) headResult.iterator().next();
            // CWK2-0210 SI4 修正終了

            // 資産管理会社名称を取得します。
            String sisanRid = (String) headMap
                    .get(SComContactHeaderGetResBO.SISNKAI_SO_RID);
            if (sisanRid != null && sisanRid.length() > 0) {
                selClause.clear();
                where.clear();
                ordClause.clear();

                // SELECT文の項目です。
                selClause.setDistinct(true);
                selClause.column("A_SISNKAI_NM");

                // 検索条件です。
                where.longColumn("A_SISNKAI_RID").equal(Long.parseLong(
                        (String) headMap.get(SComContactHeaderGetResBO.SISNKAI_SO_RID)));

                // SQL文を発行します。
                Collection sisanResult = SimpleSQLExecuter.select(conn,
                        "E_SISNKAI", selClause, where, hintClauseSel);
                if (sisanResult != null && !sisanResult.isEmpty()) {
                    Map sisanMap = (Map) sisanResult.iterator().next();
                    headMap.put(SComContactHeaderGetResBO.SISNKAI_SO_NM,
                            sisanMap.get("A_SISNKAI_NM"));
                }
            }

            // ヘッダー情報を格納するレスポンスBOを作成します。
            SComContactHeaderGetResBO sres = new SComContactHeaderGetResBO(req);

            // 取得したヘッダ情報を格納します。
            if (taiouId != NullValueConstants.LONG_NULL) {
                headMap.put(SComContactHeaderGetResBO.TAIOU_ID, Long
                        .toString(taiouId));
                sres.setTaiouId(Long.toString(taiouId));
            }

            if (MHH.isDebug()) {
                MHH.debug("ヘッダ情報" + headMap);
            }

            // タイマーをセットします。
            if (intTimer > 0) {
                headMap.put(SComContactHeaderGetResBO.TIMER, Integer
                        .toString(intTimer));
            }
            sres.setHeader(headMap);
            context.put(SComContactHeaderGetResBO.HEADER_INFO, sres);
            res.setProcessResult(ProcessResultConstants.NORMAL);
        } catch (EscapeBusinessComponentException e) {
            throw e;
        } catch (Exception e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
        }
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug(getFunctionName() + " ###### 処理開始 #####");
            MHH.debug("req:" + context.get(ICsMessage.REQUEST_MESSAGE_KEY));
        }
    }

    /**
     * <p>[概 要] 入力チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 入力チェック実行に失敗した場合
     * @throws EscapeBusinessComponentException 入力チェック実行に失敗した場合
     */
    protected void validate(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug(getFunctionName() + " ###### 入力チェック #####");
        }
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug("res:" + context.get(ICsMessage.RESPONSE_MESSAGE_KEY));
            MHH.debug(getFunctionName() + " ###### 処理終了 #####");
        }
    }

    /**
     * <p>[概 要] 対応基本の存在チェックを行い。存在した場合対応基本IDを返します。</p>
     * <p>[詳 細] ・対応基本の存在チェックは以下のように行われます。
     * １、リクエスト情報に対応基本IDが存在しているか。
     * ２、警報履歴にひもづく対応基本が存在するか。
     * 上記のチェックの結果対応基本が存在していない場合NullValueConstants.LONG_NULLを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param req リクエストメッセージオブジェクト
     * @return 対応基本ＩＤ
     * @throws SQLException DB操作失敗時
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    // CW22-0158SI 水平展開 修正開始
    //private long getTaiouIdFromCsMessage(MakerContactListReqBO req)
    private long getTaiouIdFromCsMessage(DBConnection conn, MakerContactListReqBO req)
    // CW22-0158SI 水平展開 修正開始
        throws SQLException, BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("対応基本存在チェック start");
        }

        // 返却用対応基本ID
        long taiouId = NullValueConstants.LONG_NULL;

        if (req.getTaiouId() != NullValueConstants.LONG_NULL) {
            // リクエストBOに対応基本IDが設定されている場合
            if (MHH.isDebug()) {
                MHH.debug("リクエスト内で既に対応基本ＩＤが指定されています。");
            }
            taiouId = req.getTaiouId();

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
            //bo.setBillId(req.getBillId());
            //bo.setKeihoId(req.getKeihoId());
            //bo.setSotiId(req.getSotiId());
            //bo.setUserId(req.getUserId());
            //
            //// 存在チェックＢＣを実行し対応基本ＩＤを取得する
            //context.put(SupportBasicExistCheckBO.PARAM_KEY, bo);
            //bc.action();
            //taiouId = ((SupportBasicExistCheckBO)context.get(SupportBasicExistCheckBO.PARAM_KEY)).getTaiouId();
            if (req.getKeihoId() != NullValueConstants.LONG_NULL) {
                SComContactHeaderGet2DAO selDao = new SComContactHeaderGet2DAO();
                SComContactHeaderGetResBO req2 = new SComContactHeaderGetResBO();
                req2.setKeihoId(req.getKeihoId());
                req2.setUserId(req.getUserId());
                Long tempTaiouId = selDao.selectTaiou(conn, req2);
                if (tempTaiouId != null) {
                    taiouId = tempTaiouId.longValue();
                }
            }
            // CW22-0158SI 水平展開 修正終了
        }

        if (MHH.isDebug()) {
            MHH.debug("対応基本ID = " + taiouId);
            MHH.debug("対応基本存在チェック end");
        }
        return taiouId;
    }
}

/*
 * $Log: MakeContactListHeaderGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
