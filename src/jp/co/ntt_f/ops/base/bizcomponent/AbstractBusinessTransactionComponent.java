package jp.co.ntt_f.ops.base.bizcomponent;

//CWK2-0102PT2 削除行
//import java.sql.SQLException;

//CWK2-0102PT2 追加行
import jp.co.ntt_f.ops.base.util.db.DBUtilJdk14;

/**
 * <p>[概 要] トランザクションを管理するコンポーネントの抽象クラスです。</p>
 * <p>[詳 細] Templete Methodパターンを使用しておりフロー制御を行い<br>
 *            以下の順に処理を実行します。<br>
 *            １．業務ロジック【実装必須】<br>
 *            ２．例外時処理  【実装任意】<br>
 *            サブクラスは業務ロジックは実装必須でその他は任意になっています。
 *            また、DB障害の例外をcatchするとデータソースを切り替えて
 *            １．業務ロジック【実装必須】
 *            を退避しておいたビジネスコンポーネントコンテキストを
 *            使用してリトライします。リトライ時にはインスタンス変数
 *            dbProblemRetryFlgをtrueにします。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] CWK2-0039SP  対応。<br>
 *            CWK2-0102PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 上田 友彦
 * @author 2006/04/04 重井 真 CWK2-0039SP  ログ改善
 * @author 2006/09/06 重井 真 CWK2-0102PT2 故障対応
 */
public abstract class AbstractBusinessTransactionComponent implements IBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractBusinessTransactionComponent.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 共有オブジェクト格納オブジェクトです。
     */
    private BusinessComponentContext businessComponentContext = null;

    /**
     * DB 障害オラクルエラーコードです。
     */
    //CWK2-0102PT2 削除行
    //private static final int[] DB_PROBLEM_ORACLE_ERROR_CODES = {28, 17002, 17008, 17410, 2068, 3113};

    /**
     * DB 障害オラクルエラーメッセージです。
     */
    //CWK2-0102PT2 削除行
    //private static final String[] DB_PROBLEM_ORACLE_ERROR_MESSAGES = {"OALL8 is in an inconsistent state"};

    /**
     * 共有オブジェクト格納オブジェクトの退避オブジェクトです。
     */
    protected BusinessComponentContext businessComponentContextStock =
                                            new BusinessComponentContext();

    /**
     * DB障害によるリトライ時にtrueにしています。
     */
    protected boolean dbProblemRetryFlg = false;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] サーバ・EIS 間通信機能からはClass.newInstanceで
     *            インスタンス生成することになるための、引数なしコンストラクタ
     *            ビジネスコンポーネントはセッタメソッドから設定されます。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AbstractBusinessTransactionComponent() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public AbstractBusinessTransactionComponent(BusinessComponentContext context) {
        this.businessComponentContext = context;

    }


    /**
     * <p>[概 要] コンポーネントを実行します。</p>
     * <p>[詳 細] コンポーネントの処理を制御します。</p>
     * <p>[備 考] 基本はシナリオノードで使用します。</p>
     * @throws BusinessComponentException コンポーネントの実行に失敗した場合
     * @throws EscapeBusinessComponentException コンポーネントの実行に失敗した場合
     */
    public final void action()
        throws BusinessComponentException, EscapeBusinessComponentException {

        try {

            //ビジネスコンポーネントコンテキスト退避
            this.businessComponentContextStock =
                        (BusinessComponentContext) businessComponentContext.clone();
            // 処理実行
            doMain(businessComponentContext);

        } catch (EscapeBusinessComponentException e) {

            // 例外受取時処理
            doCatch(businessComponentContext, e);

            throw e;

        } catch (BusinessComponentException e) {

            //例外の原因がDB障害にある場合はリトライ
            if (isCauseDbProblem(e)) {

                //ビジネスコンポーネントコンテキストを退避から取得
                businessComponentContext =
                    (BusinessComponentContext) businessComponentContextStock.clone();

                //DB障害リトライフラグ
                dbProblemRetryFlg = true;

                try {
                    // 処理再実行
                    doMain(businessComponentContext);
                } catch (EscapeBusinessComponentException e1) {
                    // 例外受取時処理
                    doCatch(businessComponentContext, e1);
                    throw e1;
                } catch (BusinessComponentException e1) {
                    // 例外受取時処理
                    doCatch(businessComponentContext, e1);
                    //CWK2-0039SP 追加行
                    e1.setBusinessComponentContext(businessComponentContext);
                    throw e1;
                } catch (Exception e1) {
                    // 例外受取時処理
                    doCatch(businessComponentContext, e1);
                    //CWK2-0039SP 修正開始
                    //throw new BusinessComponentException(e1.getMessage(), e1);
                    BusinessComponentException bizEx
                        = new BusinessComponentException(e1.getMessage(), e1);
                    bizEx.setBusinessComponentContext(businessComponentContext);
                    throw bizEx;
                    //CWK2-0039SP 修正終了
                }
                return;
            }

            // 例外受取時処理
            doCatch(businessComponentContext, e);

            //CWK2-0039SP 追加行
            e.setBusinessComponentContext(businessComponentContext);

            throw e;

        } catch (Exception e) {

            // 例外受取時処理
            doCatch(businessComponentContext, e);

            //CWK2-0039SP 修正開始
            //throw new BusinessComponentException(e.getMessage(), e);
            BusinessComponentException bizEx
                = new BusinessComponentException(e.getMessage(), e);
            bizEx.setBusinessComponentContext(businessComponentContext);
            throw bizEx;
            //CWK2-0039SP 修正終了

        }

    }

    /**
     * <p>[概 要] 業務ロジックを実行します。</p>
     * <p>[詳 細] １メソッドになっている為、処理が複雑であれば、サブクラスにて<br>
     *            メソッドの細分化を行って下さい。</p>
     * <p>[備 考] 必ず実装して下さい。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected abstract void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException;


    /**
     * <p>[概 要] 例外発生時の処理を実行します。</p>
     * <p>[詳 細] 例外発生時の処理を行います。</p>
     * <p>[備 考] 必要に応じて実装して下さい。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param e Exceptionから派生した例外
     * @throws BusinessComponentException 例外発生時処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 例外発生時処理の実行に失敗した場合
     */
    protected void doCatch(BusinessComponentContext context, Exception e)
        throws BusinessComponentException, EscapeBusinessComponentException {
    }

    /**
     * <p>[概 要] 例外の原因がデータベース障害ならTrueを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 調査する例外
     * @return 例外の原因がデータベース障害どうか
     */
    //CWK2-0039SP 修正行
    //private boolean isCauseDbProblem(Exception e) {
    protected final boolean isCauseDbProblem(Exception e) {

        //CWK2-0102PT2 修正開始
        //Throwable cause = e.getCause();
        //SQLException se = null;
        //while (cause != null) {
        //    if (cause instanceof SQLException) {
        //        se = (SQLException) cause;
        //        if (isDbProblemSQLException(se)) {
        //            return true;
        //        }
        //        se = se.getNextException();
        //        while (se != null) {
        //            if (isDbProblemSQLException(se)) {
        //                return true;
        //            }
        //            se = se.getNextException();
        //        }
        //    }
        //    cause = cause.getCause();
        //}
        //return false;
        return DBUtilJdk14.isCauseDbProblem(e);
        //CWK2-0102PT2 修正終了

    }

    /**
     * <p>[概 要] SQLException がデータベース障害ならTrueを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0102PT2 対応により削除。</p>
     * @param e 調査する SQLException
     * @return SQLException がデータベース障害どうか
     */
    //private boolean isDbProblemSQLException(SQLException e) {

    //    int errCode = e.getErrorCode();
    //    String errMessage = e.getMessage();
    //    for (int i = 0; i < DB_PROBLEM_ORACLE_ERROR_CODES.length; i++) {
    //        if (errCode == DB_PROBLEM_ORACLE_ERROR_CODES[i]) {
    //            return true;
    //        }
    //    }
    //    for (int i = 0; i < DB_PROBLEM_ORACLE_ERROR_MESSAGES.length; i++) {
    //        if (errMessage.indexOf(DB_PROBLEM_ORACLE_ERROR_MESSAGES[i]) != -1) {
    //            return true;
    //        }
    //    }
    //    return false;

    //}

    /**
     * <p>[概 要] ビジネスコンポーネントコンテキストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビジネスコンポーネントコンテキスト
     */
    public BusinessComponentContext getBusinessComponentContext() {
        return this.businessComponentContext;
    }

    /**
     * <p>[概 要] ビジネスコンポーネントコンテキストを設定します。</p>
     * <p>[詳 細] サーバ・EIS 間通信機能のみ、このセッタを使用して
     *            ビジネスコンポーネントコンテキストを設定します。
     *            他はコンストラクタで設定。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context ビジネスコンポーネントコンテキスト
     */
    public void setBusinessComponentContext(BusinessComponentContext context) {
        this.businessComponentContext = context;
    }

}

/*
 * $Log: AbstractBusinessTransactionComponent.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

