package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupppntterm;

import java.sql.SQLException;
import java.util.ArrayList;

import java.util.Iterator;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupppntterm.SetupPpntTermBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;

/**
 * <p>[概 要] ピンポイント端末設定登録処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 後藤 正樹
 */
public final class SetupPpntTermEntBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupPpntTermEntBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SETUP_PPNT_TERM_ENT_BC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupPpntTermEntBC.class);

    /**
     * テーブルのデータの中に既にピンポイント設定されている場合のエラーIDです。
     */
    private static final String ALREADY_SETTING_DATA = "CB07002";

    /**
     * ヒント句 (DELETE,INSERT) です。
     */
    private String hintComment = DBUtil.createUpdHintComment(this.getClass().getName());

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SetupPpntTermEntBC(BusinessComponentContext context) {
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

            if (MHH.isDebug()) {
                MHH.debug("Start:" + FUNCTION_NAME);
            }

            //コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            //リクエストメッセージを取得
            AbstractCsMessage req = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);

            //BOを作成
            SetupPpntTermBO resMessage = new SetupPpntTermBO();
            resMessage = (SetupPpntTermBO)req;

            //テーブル情報取得
            ArrayList workDetail = (ArrayList)resMessage.getDetail();
            int arraySize = workDetail.size();

            //テーブルに情報がある場合
            if (arraySize != 0) {

               int settingCnt = 0;

               //ビル検索から選択したレコードが、すでにピンポイント設定されているかをチェックする。
               if (resMessage.getRepeatBillSearchInfo().size() != 0) {
                   SelectSetUpPpntTermCheckDAO checkDao
                       = new SelectSetUpPpntTermCheckDAO(req.getPersonalUserId());
                   Iterator retCheckInfoItr = checkDao.select(conn, resMessage).iterator();

                   if (retCheckInfoItr.hasNext()) {
                       settingCnt++;
                   }

                   if (settingCnt != 0) {

                       SetupPpntTermBO bo = new SetupPpntTermBO();
                       // SelectSetUpPpntTermCheckDAOからは必ず１件しかデータを戻さない
                       while (retCheckInfoItr.hasNext()) {
                           bo = (SetupPpntTermBO)retCheckInfoItr.next();
                       }

                       resMessage.setRepeatBillName(bo.getRepeatBillName());

                       if (MHH.isDebug()) {
                           MHH.debug("ピンポイント設定チェック処理で重複していたビル名" + bo.getRepeatBillName());
                       }
                       // エラー電文(ピンポイント端末が登録されていません)
                       resMessage.setDialogMessageId(ALREADY_SETTING_DATA);
                       resMessage.setDialogMessage(MessageHandlerUtil.getMessage(ALREADY_SETTING_DATA));
                       resMessage.setProcessResult(ProcessResultConstants.ERROR);
                       context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resMessage);
                       throw new EscapeBusinessComponentException();
                   }
               }

               //データの削除
               deletePpntData(conn, resMessage);

               //データの登録
               insertPpntData(conn, resMessage);
           } else {
               //データの削除
               deletePpntData(conn, resMessage);
           }

            //コンテキストに結果をセット
           context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resMessage);

           if (MHH.isDebug()) {
               MHH.debug("End  :" + FUNCTION_NAME);
           }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

    }

    /**
     * <p>[概 要] 選択されたピンポイント端末に設定さている情報をピンポイント設定Enから削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データベースコネクション
     * @param bo ビジネスオブジェクト
     * @throws SQLException データベースアクセスエラー
     */
    private void deletePpntData(DBConnection conn, SetupPpntTermBO bo) throws SQLException {

        int count = 0;
        WhereClause  whereClause  = new WhereClause();
        HintClause   hintClause   = new HintClause();

        /*
         * DELETE : ピンポイント設定Enから画面で選択された端末管理IDに紐づくデータを消去します。
         */
        //初期化
        whereClause.clear();
        hintClause.clear();
        hintClause.setComment(hintComment);
        whereClause.stringColumn("A_TERM_ID").equal(bo.getSelectedTermId());

        //DELETE
        count = SimpleSQLExecuter.delete(conn, "E_PIN_PNT", whereClause, hintClause);

        if (MHH.isDebug()) {
            MHH.debug("削除件数" + count);
        }
    }

    /**
     * <p>[概 要] 選択されたピンポイント端末に設定さている情報をピンポイント設定Enに登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データベースコネクション
     * @param bo ビジネスオブジェクト
     * @throws SQLException データベースアクセスエラー
     */
    private void insertPpntData(DBConnection conn, SetupPpntTermBO bo) throws SQLException {

        /*
         * INSERT : ピンポイント設定Enにテーブルの情報を登録する。
         */
        int insCnt = 0;
        InsertClause insClause  = new InsertClause();
        HintClause   hintClause   = new HintClause();

        for (int i = 0; i < bo.getDetail().size(); i++) {

            //登録する行を１件取得
            SetupPpntTermBO row = (SetupPpntTermBO)bo.getDetail().get(i);

            insClause.clear();
            hintClause.clear();
            hintClause.setComment(DBUtil.createUpdHintComment(this.getClass().getName()));

            //登録するカラムをセット
            insClause.longColumn("A_PIN_PNT_ID").
               setValue(OracleSequenceGenerator.nextLongValue(conn, "A_PIN_PNT_ID_SEQ"));
            insClause.stringColumn("A_TERM_ID").setValue(bo.getSelectedTermId());
            insClause.intColumn("A_SITEN_CD").setValue(row.getBlockCd());
            insClause.intColumn("A_EIGYO_CD").setValue(row.getPrefCd());
            insClause.intColumn("A_SC_CD").setValue(row.getScCd());
            insClause.stringColumn("A_BILL_ID").setValue(row.getBillId());
            insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
            insClause.stringColumn("A_REC_UPDATE_ID").setValue(bo.getPersonalUserId());

            //INSERT
            insCnt += SimpleSQLExecuter.insert(conn, "E_PIN_PNT", insClause, hintClause);
        }

        if (MHH.isDebug()) {
            MHH.debug("登録件数" + insCnt);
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
 * $Log: SetupPpntTermEntBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
