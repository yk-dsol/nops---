package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.severedestruction;

import java.sql.SQLException;
import java.util.List;
import java.util.Set;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.services.rmi.severe.SevereDestructionContextConstants;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.common.util.db.AlterSessionCloseDblinkDAO;
//CWK2-0230PT 修正開始
//import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingCommunicationBC;
//CWK2-0230PT 修正終了
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBT;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction.AbstractCheckMonitorSetupUtil;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction.CheckMonitorSetupMonitorUtil;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction.IInitialLoadingDaoUtil;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction.InitialLoadingPrimeDaoUtil;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionNameConstants;

/**
 * <p>[概 要] 激甚処理機能抽象コンポーネントクラスです。</p>
 * <p>[詳 細] 激甚フラグ更新要求の値が０の場合に、このコンポーネントクラスが呼び出されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2005/12/14 CWK2-0290PT 対応。
 *            2006/4/11 CWK2-0054SI4 対応。
 *            2006/4/19 CWK2-0230PT 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 後藤 正樹
 * @author 2006/4/11 戸谷 孝太郎 CWK2-0054SI4 バグ修正
 * @author 2006/4/19 戸谷 孝太郎 CWK2-0230PT バグ修正
 * @see AbstractPublishingCommunicationBC
 */
//CWK2-0230PT 修正開始
//public abstract class AbstractSevereDestructionBC extends AbstractPublishingBC {
public abstract class AbstractSevereDestructionBC extends AbstractPublishingCommunicationBC {
//CWK2-0230PT 修正終了

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractSevereDestructionBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 激甚処理機能切替時ユーティリティークラスです。
     */
    private SevereDestructionUtil svreUtil = null;

    /**
     * 実行機能名です。
     */
    public static final String FUNCTION_NAME = PublishingFunctionNameConstants.SVRE_CHANGE_MANAGER;

    /**
     * 前激甚状態の値です。
     */
     protected static int beforeSvreFlg = 0;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AbstractSevereDestructionBC() {
    }

    /**
     * <p>[概 要] コンストラクタ。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public AbstractSevereDestructionBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 激甚切替処理の初期処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {
        // 親メソッドの呼び出し
        super.init(context);
        // 検索処理格納オブジェクトを取得
        IInitialLoadingDaoUtil initSecondLoadDao = new InitialLoadingPrimeDaoUtil();
        context.put(InitialLoadingPrimeDaoUtil.INIT_LOAD_PRIME_DAO, initSecondLoadDao);
        // 監視端末監視設定チェック処理
        context.put(AbstractCheckMonitorSetupUtil.CHECK_UTIL, new CheckMonitorSetupMonitorUtil(context));
        // ユーティリティクラスをセット
        svreUtil = new SevereDestructionUtil(context, getFunctionName());
    }

    /**
     * <p>[概 要] 激甚切替要求に対して、激甚状態フラグを更新します。</p>
     * <p>[詳 細] SevereDestructionRecoverUtilクラスに処理を委譲しています。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    protected void updateRecoverSvreFlg(BusinessComponentContext context) {

        // ユーティリティクラスに処理を委譲
        svreUtil.updateRecoverSvreFlg(context);
    }

    /**
     * <p>[概 要] 配信情報を取得します。</p>
     * <p>[詳 細] SevereDestructionRecoverUtilクラスに処理を委譲しています。</p>
     * <p>[備 考] 特にありません。</p>
     * @return itr 配信情報リスト
     */
    protected Set getPublishInfo() {

        // ユーティリティクラスに処理を委譲
        Set set = svreUtil.getPublishInfo();

        return set;
    }

    /**
     * <p>[概 要] 取得した配信情報を元に、該当する端末に激甚フラグ更新要求電文を送信します。</p>
     * <p>[詳 細] SevereDestructionRecoverUtilクラスに処理を委譲しています。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param set 配信情報リスト
     */
    protected void sendUpdSvreFlgRequest(BusinessComponentContext context, Set set) {
        // ユーティリティクラスに処理を委譲
        svreUtil.sendUpdSvreFlgRequest(context, set);
    }

    /**
     * <p>[概 要] 被災センタ・復旧センタで、激甚センタのデータを出力されない様にデータを振り分けて</p>
     * <p>        データのビルIDを削除し、リストを作成します。
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param set 配信情報リスト
     * @return billList ビル情報リスト
     * @throws SQLException データベースアクセスエラー
     */
    protected List getDeleteBillList(BusinessComponentContext context, Set set) throws SQLException {
        // ユーティリティクラスに処理を委譲
        List billList = svreUtil.getDeleteBillList(context, set);
        return billList;
    }

    /**
     * <p>[概 要] 削除情報を配信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param billList ビル情報リスト
     */
    protected void sendDeleteRequest(BusinessComponentContext context, List billList) {
        // ユーティリティクラスに処理を委譲
        svreUtil.sendDeleteRequest(context, billList);
    }

    /**
     * <p>[概 要] 激甚センタ側の共通スキーマ２のデータを復旧センタ側の共通スキーマ２にコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param set 配信情報リスト
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void copyDbData(BusinessComponentContext context, Set set) throws EscapeBusinessComponentException {
        // ユーティリティクラスに処理を委譲
        svreUtil.copyDbData(context, set);
    }

    /**
     * <p>[概 要] ビル設備情報を端末に配信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param set 配信情報リスト
     * @throws SQLException データベースアクセスエラー
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void publishBillEquipInfo(BusinessComponentContext context, Set set)
        throws SQLException, BusinessComponentException {
        // ユーティリティクラスに処理を委譲
        svreUtil.publishBillEquipInfo(context, set);
    }

    /**
     * <p>[概 要] サーバに統制端末が接続されているかをチェックします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @return 判定結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected boolean checkDBCopyServer(BusinessComponentContext context) throws SQLException {
        // ユーティリティクラスに処理を委譲
        return svreUtil.checkDBCopyServer(context);
    }

    /**
     * <p>[概 要] ピンポイント、新設中設備設定、新設中設備設定スナップEnの対向センタ側のデータを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected void deletePinSinsetu(BusinessComponentContext context) throws SQLException {
        // ユーティリティクラスに処理を委譲
        svreUtil.deletePinSinsetu(context);
    }

    /**
     * <p>[概 要] DBLINKのセッションをクローズします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] DBLINKフラグを参照し、実行可否を決定します。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected final void closeDblinkCursor(BusinessComponentContext context) throws SQLException {

        Boolean dblinkFlg = (Boolean)context.get(AbstractPublishingBT.DBLINK_FLG);

        if (dblinkFlg.booleanValue()) {

            DBConnection conn = (DBConnection)context.get(IBusinessComponent.DB_CONNECTION_KEY);
            String functionName = getFunctionName();

            String userId = (String)context.get(SevereDestructionContextConstants.USER_ID_KEY);

            AlterSessionCloseDblinkDAO.execute(functionName, userId, conn);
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
     * <p>[概 要] 前激甚フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return beforeSvreFlg 前激甚フラグ
     */
    public static int getBeforeSvreFlg() {
        return beforeSvreFlg;
    }

    /**
     * <p>[概 要] 前激甚フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBeforeSvreFlg 前激甚フラグ
     */
    public static void setBeforeSvreFlg(int newBeforeSvreFlg) {
        beforeSvreFlg = newBeforeSvreFlg;
    }

    /**
     * <p>[概 要] ループカウントをチェックします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @return 初回の呼び出しであるならばtrue、そうでなければ false
     */
    protected boolean checkLoopCount(BusinessComponentContext context) {

        int loopCount = ((Integer)context.get(SevereDestructionContextConstants.LOOP_COUNT)).intValue();
        if (loopCount == 0) {
            return true;
        }

        return false;
    }

    /**
     * <p>[概 要] 多発警報設定解除情報を配信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param termList 配信端末リスト
     * @throws SQLException データベースアクセスエラー
     */
    protected void sendManyMaskCancel(BusinessComponentContext context, Set termList) throws SQLException {
        // ユーティリティクラスに処理を委譲
        svreUtil.sendManyMaskCancel(context, termList);
    }

    /**
     * <p>[概 要] 切り戻し・引き取り中に接続した端末の初期ロードを依頼します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
   　* <p>[履 歴] CWK2-0054SI4 対応により追加。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param connectTermList 接続端末リスト
     * @throws SQLException データベースアクセスエラー
     * @throws BusinessComponentException コンポーネント実行例外
     */
    protected void initLoadRequest(BusinessComponentContext context, Set connectTermList)
            throws SQLException, BusinessComponentException {
        // ユーティリティクラスに処理を委譲
        svreUtil.initLoadRequest(context, connectTermList);
    }
}

/*
 * $Log: AbstractSevereDestructionBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */