package jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.mailcontact;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GykFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.mailcontact.MailReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportcontact.mailcontact.MailResBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] メール送信初期表示ビジネスコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/02/07 v2_2-18 変更。
 * <p>        2012/06/25 II-V1-5-7 変更。</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田尻 秀信
 * @author 寺下 真理子 v2_2-18 変更
 * @author 2012/06/25 林 範そく II-V1-5-7 変更
 */
public class MailInitBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MailInitBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "メール送信初期表示BC";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "MailInitBC";

    /**
     * 開始ログのメッセージ ID です。
     */
    private static final String START_MESSAGE = "LZ00106";

    /**
     * 終了ログのメッセージ ID です。
     */
    private static final String END_MESSAGE = "LZ00107";

    /**
     * システム異常ログのメッセージ ID です。
     */
    private static final String SYSTEM_ERROR = "LZ00104";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment("MailInitBC");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MailInitBC.class);

    /**
     * データ格納用Mapです。
     */
    private HashMap dataMap = new HashMap();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MailInitBC(BusinessComponentContext context) {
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
        // ユーザーID格納用です。
        String userId = "";

        // リクエストBOです。
        MailReqBO req = (MailReqBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // レスポンスBOです。
        MailResBO res = null;

        // 開始ログを出力します。
        writeLog(context, FUNCTION_NAME, START_MESSAGE, CLASS_NAME, userId);

        try {
            // コネクションの取得をします。
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 警報履歴を検索します。
            selectKeihoR(conn, req.getKeihoId());
            // ビルを検索します。
            selectBill(conn, req.getBillId());
            // 装置を検索します。
            selectSoti(conn, req.getSotiId());

            // 件名を取得します。
            String subject = getSubject(req.getGamenId());

            // レスポンスBOを設定します。
            res = new MailResBO(req);
            // 件名を設定します。
            res.setSubject(subject);
            // 正常終了を設定します。
            res.setProcessResult(ProcessResultConstants.NORMAL);

            // コンテキストに登録します。
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);

            // 終了ログを出力します。
            writeLog(context, FUNCTION_NAME, END_MESSAGE, CLASS_NAME, userId);

        } catch (BusinessComponentException e) {
            // エラーログを出力します。
            writeErrorLog(e, FUNCTION_NAME, SYSTEM_ERROR, userId);
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 件名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param gamenId 画面ID
     * @return 件名
     */
    public String getSubject(String gamenId) {
        // 件名を設定します。
        StringBuffer subject = new StringBuffer();

        if (gamenId == null) {
            // 画面IDが取得できない場合は件名を設定しません。
            subject.append("");
        //v2_2-18 修正開始
        //} else if (gamenId.equals("A010200")   // A010200 警報確認詳細
        //        || gamenId.equals("A020100")    // A020100 故障発生状況一覧
        //        || gamenId.equals("A020200")    // A020200 故障発生状況一覧（フィルタ）
        //        || gamenId.equals("A020300")    // A020300 停電発生状況一覧
        //        || gamenId.equals("A020400")    // A020400 停電発生状況一覧（フィルタ）
        //        || gamenId.equals("A020500")    // A020500 通信異常発生状況一覧
        //        || gamenId.equals("A020600")    // A020600 通信異常発生状況一覧（フィルタ）
        //        || gamenId.equals("A020700")    // A020700 B系警報発生状況一覧
        //        || gamenId.equals("A020800")    // A020800 B系警報発生状況一覧（フィルタ）
        //        || gamenId.equals("A021200")) { // A021200 ビル状況詳細
        } else if (gamenId.equals("A010200")   // A010200 警報確認詳細
                || gamenId.equals("A020100")    // A020100 故障発生状況一覧
                || gamenId.equals("A020200")    // A020200 故障発生状況一覧（フィルタ）
                || gamenId.equals("A020500")    // A020500 通信異常発生状況一覧
                || gamenId.equals("A020600")    // A020600 通信異常発生状況一覧（フィルタ）
                || gamenId.equals("A020700")    // A020700 B系警報発生状況一覧
                || gamenId.equals("A020800")    // A020800 B系警報発生状況一覧（フィルタ）
                || gamenId.equals("A021200")    // A021200 ビル状況詳細
                || gamenId.equals("A280100")) { // A280100 停電監視表示
        //v2_2-18 修正終了

            //「警報種別」＋「発生：●／復旧：○」＋「ビル名称」＋「半角スペース」＋「警報内容」
            subject.append(dataMap.get("A_KEIHOUSBT_NM"));
            if (dataMap.get("A_HE_HU_FLG") != null) {
                if (Integer.parseInt(String.valueOf(dataMap.get("A_HE_HU_FLG")))
                        == HeHuFlgConstants.GENERATING) {
                    subject.append("●");
                } else if (Integer.parseInt(String.valueOf(dataMap.get("A_HE_HU_FLG")))
                        == HeHuFlgConstants.RESTORATION) {
                    subject.append("○");
                }
            }
            subject.append(dataMap.get("A_BILL_NM"));
            subject.append(" ");
            subject.append(dataMap.get("A_KEIHOU_NM"));

        } else if (gamenId.equals("A021000")   // A021000 ビル状況一覧
                || gamenId.equals("A021100")) { // A021100 ビル状況一覧（フィルタ）

            // 【ビル状況一覧情報】
            subject.append("【ビル状況一覧情報】");

        } else if (gamenId.equals("C080100")) { // C080100 定間隔計測情報表示

            // 【定間隔計測情報】＋「半角スペース」＋「ビル名称」
            subject.append("【定間隔計測情報】");
            subject.append(" ");
            subject.append(dataMap.get("A_BILL_NM"));

        } else if (gamenId.equals("C090200")) { // C090200 運転状態情報表示

            //【運転状態情報】＋「半角スペース」＋「ビル名称」＋「半角スペース」＋「設備名共有」＋「半角スペース」＋「設備名個別」
            subject.append("【運転状態情報】");
            subject.append(" ");
            subject.append(dataMap.get("A_BILL_NM"));
            subject.append(" ");
            subject.append(dataMap.get("A_SOT_NM1"));
            subject.append(" ");
            subject.append(dataMap.get("A_SOT_NM2"));

        } else if (gamenId.equals("C100100")) { // C100100 診断情報表示

            // 【診断情報】＋「半角スペース」＋「ビル名称」＋「半角スペース」＋「設備名共有」＋「半角スペース」＋「設備名個別」
            subject.append("【診断情報】");
            subject.append(" ");
            subject.append(dataMap.get("A_BILL_NM"));
            subject.append(" ");
            subject.append(dataMap.get("A_SOT_NM1"));
            subject.append(" ");
            subject.append(dataMap.get("A_SOT_NM2"));

        // II-V1-5-7 削除開始
        //} else if (gamenId.equals(MailReqBO.GAMEN_ID_TIZU)) { // 地図表示
        //
        //    // 【地図情報】
        //    subject.append("【地図情報】");
        //
        // II-V1-5-7 削除終了
        } else {

            // 上記以外の場合は件名を設定しません。
            subject.append("");

        }

        if (MHH.isDebug()) {
            MHH.debug("画面ID =　" + gamenId + "件名 = " + subject.toString().trim());
        }

        // 件名を返却します。
        return subject.toString().trim();
    }

    /**
     * <p>[概 要] 警報履歴テーブルを検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param keihoId 警報ID
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    public void selectKeihoR(DBConnection conn, long keihoId) throws BusinessComponentException {
        try {
            SelectClause selClause = new SelectClause();
            WhereClause where = new WhereClause();
            OrderByClause ordClause = new OrderByClause();
            HintClause hintClauseSel = new HintClause();

            // ヒント句です。
            hintClauseSel.setComment(HINT_SEL);

            // SELECT文の項目です。
            selClause.setDistinct(true);
            selClause.column("A_HE_HU_FLG");
            selClause.column("A_BILL_ID");
            selClause.column("A_BILL_RID");
            selClause.column("A_BLRANK_CD");
            selClause.column("A_SOTI_ID");
            selClause.column("A_KSOUCHI_RID");
            selClause.column("A_KEIHOUSBT_NM");
            selClause.column("A_KEIHOU_NM");

            // 検索条件です。
            where.longColumn("A_KEIHO_ID").equal(keihoId);

            // 検索を開始します。
            List list = (List)SimpleSQLExecuter.select(conn, "E_KEIHOR", selClause,
                                                                       where, ordClause, hintClauseSel);

            // 警報履歴情報を取得します。
            if (list.size() > 0) {
                HashMap map = (HashMap)list.get(0);
                // ビル履歴IDを設定します。
                if (map.get("A_BILL_RID") != null) {
                    dataMap.put("A_BILL_RID", map.get("A_BILL_RID"));
                } else {
                    dataMap.put("A_BILL_RID", null);
                }
                // 監視装置履歴IDを設定します。
                if (map.get("A_KSOUCHI_RID") != null) {
                    dataMap.put("A_KSOUCHI_RID", map.get("A_KSOUCHI_RID"));
                } else {
                    dataMap.put("A_KSOUCHI_RID", null);
                }
                // 発生・復旧フラグを設定します。
                if (map.get("A_HE_HU_FLG") != null) {
                    dataMap.put("A_HE_HU_FLG", map.get("A_HE_HU_FLG"));
                } else {
                    dataMap.put("A_HE_HU_FLG", null);
                }
                // 警報種別名称を設定します。
                if (map.get("A_KEIHOUSBT_NM") != null) {
                    dataMap.put("A_KEIHOUSBT_NM", map.get("A_KEIHOUSBT_NM"));
                } else {
                    dataMap.put("A_KEIHOUSBT_NM", "");
                }
                // 警報内容名称を設定します。
                if (map.get("A_KEIHOU_NM") != null) {
                    dataMap.put("A_KEIHOU_NM", map.get("A_KEIHOU_NM"));
                } else {
                    dataMap.put("A_KEIHOU_NM", "");
                }
            } else {
                // ビル履歴IDを設定します。
                dataMap.put("A_BILL_RID", null);
                // 監視装置履歴IDを設定します。
                dataMap.put("A_KSOUCHI_RID", null);
                // 発生・復旧フラグを設定します。
                dataMap.put("A_HE_HU_FLG", null);
                // 警報種別名称を設定します。
                dataMap.put("A_KEIHOUSBT_NM", "");
                // 警報内容名称を設定します。
                dataMap.put("A_KEIHOU_NM", "");
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] ビル情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param billId ビルID
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    public void selectBill(DBConnection conn, String billId) throws BusinessComponentException {
        if (dataMap.get("A_BILL_RID") != null) {
            // ビル履歴IDでビル情報を取得します。
            selectBillforRId(conn);
        } else if (billId != null && !billId.equals("")) {
            // ビルIDでビル情報を取得します。
            selectBillforId(conn, billId);
        } else {
            // 取得できない場合は""を設定します。
            dataMap.put("A_BILL_NM", "");
        }
    }

    /**
     * <p>[概 要] ビル履歴IDでビル情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    public void selectBillforRId(DBConnection conn) throws BusinessComponentException {
        try {
            SelectClause selClause = new SelectClause();
            WhereClause where = new WhereClause();
            OrderByClause ordClause = new OrderByClause();
            HintClause hintClauseSel = new HintClause();

            // ヒント句です。
            hintClauseSel.setComment(HINT_SEL);

            //SELECT文の項目です。
            selClause.setDistinct(true);
            selClause.column("A_BILL_ID");
            selClause.column("A_BILL_NM");

            // 検索条件です。
            where.longColumn("A_BILL_RID").equal(Long.parseLong(String.valueOf(dataMap.get("A_BILL_RID"))));

            // 検索を開始します。
            List list = (List)SimpleSQLExecuter.select(conn, "E_KIKIBILL", selClause,
                                                                       where, ordClause, hintClauseSel);

            // ビル名称を取得します。
            if (list.size() > 0) {
                HashMap map = (HashMap)list.get(0);
                dataMap.put("A_BILL_NM", map.get("A_BILL_NM"));
            } else {
                // 取得できない場合は""を設定します。
                dataMap.put("A_BILL_NM", "");
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] ビルIDでビル情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param billId ビルID
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    public void selectBillforId(DBConnection conn, String billId) throws BusinessComponentException {
        try {
            SelectClause selClause = new SelectClause();
            WhereClause where = new WhereClause();
            OrderByClause ordClause = new OrderByClause();
            HintClause hintClauseSel = new HintClause();

            // ヒント句です。
            hintClauseSel.setComment(HINT_SEL);

            //SELECT文の項目です。
            selClause.setDistinct(true);
            selClause.column("A_BILL_ID");
            selClause.column("A_BILL_NM");

            // 検索条件です。
            where.stringColumn("A_BILL_ID").equal(billId);
            where.intColumn("A_GENYOU_FLG").equal(GykFlgConstants.FLAG_ON);

            // 検索を開始します。
            List list = (List)SimpleSQLExecuter.select(conn, "E_KIKIBILL", selClause,
                                                                       where, ordClause, hintClauseSel);

            // ビル名称を取得します。
            if (list.size() > 0) {
                HashMap map = (HashMap)list.get(0);
                dataMap.put("A_BILL_NM", map.get("A_BILL_NM"));
            } else {
                // 取得できない場合はnullを設定します。
                dataMap.put("A_BILL_NM", "");
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 装置情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param sotiId 装置ID
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    public void selectSoti(DBConnection conn, String sotiId) throws BusinessComponentException {
        if (dataMap.get("A_KSOUCHI_RID") != null) {
            // 監視装置履歴IDで装置情報を取得します。
            selectSotiforRId(conn);
        } else if (sotiId != null && !sotiId.equals("")) {
            // 監視装置IDで装置情報を取得します。
            selectSotiforId(conn, sotiId);
        } else {
            dataMap.put("A_SOT_NM1", "");
            dataMap.put("A_SOT_NM2", "");
        }
    }


    /**
     * <p>[概 要] 監視装置履歴IDで装置情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    public void selectSotiforRId(DBConnection conn) throws BusinessComponentException {
        try {
            // データ取得用です。
            List list = null;

            SelectClause selClause = new SelectClause();
            WhereClause where = new WhereClause();
            OrderByClause ordClause = new OrderByClause();
            HintClause hintClauseSel = new HintClause();

            // ヒント句です。
            hintClauseSel.setComment(HINT_SEL);

            // 監視装置を取得します。
            // SELECT文の項目です。
            selClause.setDistinct(true);
            selClause.column("A_SOTI_ID");
            selClause.column("A_SOT_NM1");
            selClause.column("A_SOT_NM2");

            // 検索条件です。
            where.longColumn("A_KSOUCHI_RID").equal(Long.parseLong(String.valueOf(dataMap.get("A_KSOUCHI_RID"))));

            // 検索を開始します。
            list = (List)SimpleSQLExecuter.select(conn, "E_SOTI", selClause,
                                                             where, ordClause, hintClauseSel);

            // 設備名ビル名称を取得します。
            if (list.size() > 0) {
                HashMap map = (HashMap)list.get(0);
                dataMap.put("A_SOT_NM1", map.get("A_SOT_NM1"));
                dataMap.put("A_SOT_NM2", map.get("A_SOT_NM2"));
                return;
            }

            // センタ接続装置を取得します。
            selClause.clear();
            where.clear();
            ordClause.clear();

            // SELECT文の項目です。
            selClause.setDistinct(true);
            selClause.column("A_CENTER_DIV_ID");
            selClause.column("A_CENTER_DIV_C_NM");
            selClause.column("A_CENTER_DIV_K_NM");

            // 検索条件です。
            where.longColumn("A_CENTER_DIV_RID").equal(Long.parseLong(String.valueOf(dataMap.get("A_KSOUCHI_RID"))));

            // 検索を開始します。
            list = (List)SimpleSQLExecuter.select(conn, "E_CENTER_DIV", selClause,
                                                                       where, ordClause, hintClauseSel);

            // 設備名ビル名称を取得します。
            if (list.size() > 0) {
                HashMap map = (HashMap)list.get(0);
                dataMap.put("A_SOT_NM1", map.get("A_CENTER_DIV_C_NM"));
                dataMap.put("A_SOT_NM2", map.get("A_CENTER_DIV_K_NM"));
                return;
            }

            // 情報転送装置を取得します。
            selClause.clear();
            where.clear();
            ordClause.clear();

            // SELECT文の項目です。
            selClause.setDistinct(true);
            selClause.column("A_XFER_ID");
            selClause.column("A_XFER_CNM");
            selClause.column("A_XFER_KNM");

            // 検索条件です。
            where.longColumn("A_XFER_RID").equal(Long.parseLong(String.valueOf(dataMap.get("A_KSOUCHI_RID"))));

            // 検索を開始します。
            list = (List)SimpleSQLExecuter.select(conn, "E_XFER", selClause,
                                                                       where, ordClause, hintClauseSel);

            // 設備名ビル名称を取得します。
            if (list.size() > 0) {
                HashMap map = (HashMap)list.get(0);
                dataMap.put("A_SOT_NM1", map.get("A_XFER_CNM"));
                dataMap.put("A_SOT_NM2", map.get("A_XFER_KNM"));
                return;
            }

            // 情報転送装置ユニットを取得します。
            selClause.clear();
            where.clear();
            ordClause.clear();

            // SELECT文の項目です。
            selClause.setDistinct(true);
            selClause.column("A_XFERUNIT_ID");
            selClause.column("A_XFERUNIT_CNM");
            selClause.column("A_XFERUNIT_KNM");

            // 検索条件です。
            where.longColumn("A_XFERUNIT_RID").equal(Long.parseLong(String.valueOf(dataMap.get("A_KSOUCHI_RID"))));

            // 検索を開始します。
            list = (List)SimpleSQLExecuter.select(conn, "E_XFERUNIT", selClause,
                                                                       where, ordClause, hintClauseSel);

            // 設備名ビル名称を取得します。
            if (list.size() > 0) {
                HashMap map = (HashMap)list.get(0);
                dataMap.put("A_SOT_NM1", map.get("A_XFERUNIT_CNM"));
                dataMap.put("A_SOT_NM2", map.get("A_XFERUNIT_KNM"));
                return;
            }

            // 簡易ＲＥを取得します。
            selClause.clear();
            where.clear();
            ordClause.clear();

            // SELECT文の項目です。
            selClause.setDistinct(true);
            selClause.column("A_KANNIRE_ID");
            selClause.column("A_KANNIRE_CNM");
            selClause.column("A_KANNIRE_KNM");

            // 検索条件です。
            where.longColumn("A_KANNIRE_RID").equal(Long.parseLong(String.valueOf(dataMap.get("A_KSOUCHI_RID"))));

            // 検索を開始します。
            list = (List)SimpleSQLExecuter.select(conn, "E_KANNIRE", selClause,
                                                                       where, ordClause, hintClauseSel);

            // 設備名ビル名称を取得します。
            if (list.size() > 0) {
                HashMap map = (HashMap)list.get(0);
                dataMap.put("A_SOT_NM1", map.get("A_KANNIRE_CNM"));
                dataMap.put("A_SOT_NM2", map.get("A_KANNIRE_KNM"));
                return;
            } else {
            // データが取得できない場合、"を設定します。
                dataMap.put("A_SOT_NM1", "");
                dataMap.put("A_SOT_NM2", "");
                return;
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }


    /**
     * <p>[概 要] 監視装置IDで装置情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param sotiId 装置ID
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    public void selectSotiforId(DBConnection conn, String sotiId) throws BusinessComponentException {
        try {
            // データ取得用です。
            List list = null;

            SelectClause selClause = new SelectClause();
            WhereClause where = new WhereClause();
            OrderByClause ordClause = new OrderByClause();
            HintClause hintClauseSel = new HintClause();

            // ヒント句です。
            hintClauseSel.setComment(HINT_SEL);

            // 監視装置を取得します。
            // SELECT文の項目です。
            selClause.setDistinct(true);
            selClause.column("A_SOTI_ID");
            selClause.column("A_SOT_NM1");
            selClause.column("A_SOT_NM2");

            // 検索条件です。
            where.stringColumn("A_SOTI_ID").equal(sotiId);
            where.intColumn("A_GENYOU_FLG").equal(GykFlgConstants.FLAG_ON);

            // 検索を開始します。
            list = (List)SimpleSQLExecuter.select(conn, "E_SOTI", selClause,
                                                             where, ordClause, hintClauseSel);

            // 設備名ビル名称を取得します。
            if (list.size() > 0) {
                HashMap map = (HashMap)list.get(0);
                dataMap.put("A_SOT_NM1", map.get("A_SOT_NM1"));
                dataMap.put("A_SOT_NM2", map.get("A_SOT_NM2"));
                return;
            }

            // センタ接続装置を取得します。
            selClause.clear();
            where.clear();
            ordClause.clear();

            // SELECT文の項目です。
            selClause.setDistinct(true);
            selClause.column("A_CENTER_DIV_ID");
            selClause.column("A_CENTER_DIV_C_NM");
            selClause.column("A_CENTER_DIV_K_NM");

            // 検索条件です。
            where.stringColumn("A_CENTER_DIV_ID").equal(sotiId);
            where.intColumn("A_GENYOU_FLG").equal(GykFlgConstants.FLAG_ON);

            // 検索を開始します。
            list = (List)SimpleSQLExecuter.select(conn, "E_CENTER_DIV", selClause,
                                                             where, ordClause, hintClauseSel);

            // 設備名ビル名称を取得します。
            if (list.size() > 0) {
                HashMap map = (HashMap)list.get(0);
                dataMap.put("A_SOT_NM1", map.get("A_CENTER_DIV_C_NM"));
                dataMap.put("A_SOT_NM2", map.get("A_CENTER_DIV_K_NM"));
                return;
            }

            // 情報転送装置を取得します。
            selClause.clear();
            where.clear();
            ordClause.clear();

            // SELECT文の項目です。
            selClause.setDistinct(true);
            selClause.column("A_XFER_ID");
            selClause.column("A_XFER_CNM");
            selClause.column("A_XFER_KNM");

            // 検索条件です。
            where.stringColumn("A_XFER_ID").equal(sotiId);
            where.intColumn("A_GENYOU_FLG").equal(GykFlgConstants.FLAG_ON);

            // 検索を開始します。
            list = (List)SimpleSQLExecuter.select(conn, "E_XFER", selClause,
                                                             where, ordClause, hintClauseSel);

            // 設備名ビル名称を取得します。
            if (list.size() > 0) {
                HashMap map = (HashMap)list.get(0);
                dataMap.put("A_SOT_NM1", map.get("A_XFER_CNM"));
                dataMap.put("A_SOT_NM2", map.get("A_XFER_KNM"));
                return;
            }

            // 情報転送装置ユニットを取得します。
            selClause.clear();
            where.clear();
            ordClause.clear();

            // SELECT文の項目です。
            selClause.setDistinct(true);
            selClause.column("A_XFERUNIT_ID");
            selClause.column("A_XFERUNIT_CNM");
            selClause.column("A_XFERUNIT_KNM");

            // 検索条件です。
            where.stringColumn("A_XFERUNIT_ID").equal(sotiId);
            where.intColumn("A_GENYOU_FLG").equal(GykFlgConstants.FLAG_ON);

            // 検索を開始します。
            list = (List)SimpleSQLExecuter.select(conn, "E_XFERUNIT", selClause,
                                                             where, ordClause, hintClauseSel);

            // 設備名ビル名称を取得します。
            if (list.size() > 0) {
                HashMap map = (HashMap)list.get(0);
                dataMap.put("A_SOT_NM1", map.get("A_XFERUNIT_CNM"));
                dataMap.put("A_SOT_NM2", map.get("A_XFERUNIT_KNM"));
                return;
            }

            // 簡易ＲＥを取得します。
            selClause.clear();
            where.clear();
            ordClause.clear();

            // SELECT文の項目です。
            selClause.setDistinct(true);
            selClause.column("A_KANNIRE_ID");
            selClause.column("A_KANNIRE_CNM");
            selClause.column("A_KANNIRE_KNM");

            // 検索条件です。
            where.stringColumn("A_KANNIRE_ID").equal(sotiId);
            where.intColumn("A_GENYOU_FLG").equal(GykFlgConstants.FLAG_ON);

            // 検索を開始します。
            list = (List)SimpleSQLExecuter.select(conn, "E_KANNIRE", selClause,
                                                                       where, ordClause, hintClauseSel);

            // 設備名ビル名称を取得します。
            if (list.size() > 0) {
                HashMap map = (HashMap)list.get(0);
                dataMap.put("A_SOT_NM1", map.get("A_KANNIRE_CNM"));
                dataMap.put("A_SOT_NM2", map.get("A_KANNIRE_KNM"));
                return;
            } else {
            // データが取得できない場合、"を設定します。
                dataMap.put("A_SOT_NM1", "");
                dataMap.put("A_SOT_NM2", "");
                return;
            }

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

    /**
     * <p>[概 要] 情報ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param functionName 実行機能名
     * @param messageId メッセージID
     * @param className クラス名
     * @param userId    ユーザID
     */
    public void writeLog(BusinessComponentContext context, String functionName,
            String messageId, String className, String userId) {
        InformationLogHelper logHelper = new InformationLogHelper();
        String[] valuse = new String[1];
        valuse[0] = className;
        logHelper.setExecutorName(functionName);
        logHelper.setMessageValues(valuse);
        logHelper.setMessageId(messageId);
        logHelper.setUserId(userId);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] Errorログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 警告ログの出力原因となった例外
     * @param functionName 実行機能名
     * @param messageId メッセージID
     * @param userId    ユーザID
     */
    public void writeErrorLog(Exception e,  String functionName,
            String messageId, String userId) {
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(functionName);
        logHelper.setMessageId(messageId);
        logHelper.setException(e);
        logHelper.setUserId(userId);
        logHelper.writeLog();
    }
}

/*
 * $Log: MailInitBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */