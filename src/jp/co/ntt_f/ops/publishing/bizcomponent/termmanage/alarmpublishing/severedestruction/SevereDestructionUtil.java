package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.severedestruction;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
import jp.co.ntt_f.ops.base.services.rmi.severe.SevereDestructionContextConstants;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
//CWK2-0075FC2 追加行
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
//CWIII-0524SI 追加行
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ServerSbtConstants;
import jp.co.ntt_f.ops.common.constants.SvrJotaiFlgConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.initialloadingaction.DeleteBuildingRequestBO;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.severedestruction.DeleteAlarmRequestBO;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.severedestruction.SvreFlagUpdBO;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.updatepublishinginfo.ManyMaskCancelMessageBO;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.updatepublishinginfo.ManyMaskCancelBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction.AbstractInitialLoadingActionBC;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction.InitialLoadingBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction.InitialLoadingPrimeDaoUtil;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionIdConstants;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionNameConstants;
import jp.co.ntt_f.ops.publishing.common.services.station.AlarmPublisherManager;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.ChatteringCancelInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
//CWK2-0054SI4 修正開始
import jp.co.ntt_f.ops.publishing.common.constants.InitialLoadingModeConstants;
import jp.co.ntt_f.ops.publishing.common.services.station.InitialLoadingManager;
import jp.co.ntt_f.ops.publishing.common.services.station.InitialLoadingTermInfo;
//CWK2-0054SI4 修正終了

/**
 * <p>[概 要] 激甚処理機能切替時ユーティリティークラスです。</p>
 * <p>[詳 細] フラグ更新、配信情報取得、端末配信、ビル削除処理を行います。
 *            各切替時に応じたビジネスコンポーネントクラスから呼び出されます。</p>
 * <p>[備 考] ビル設備情報配信処理のため、初期ロード実行機能の抽象コンポーネントクラスを継承しています。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2005/12/14 CWK2-0290PT 対応。<br>
 *            2006/4/11 CWK2-0054SI4 対応。<br>
 *            2006/4/24 CWK2-0077SP 対応。<br>
 *            2006/8/7 CWK2-0075FC2 対応。<br>
 *            2007/06/18 故障管理ID:0000356 対応。<br>
 *            2017/06/23 III-V1-5-1 変更<br>
 *            2017/12/13 CWIII-0524SI 対応。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision$</p>
 * @author 後藤 正樹
 * @author 2006/4/11 戸谷 孝太郎 CWK2-0054SI4 バグ修正
 * @author 2006/4/24 戸谷 孝太郎 CWK2-0077SP バグ修正
 * @author 2006/8/7 上間 祐芳 CWK2-0075FC2 メッセージ種別修正
 * @author 2007/6/18 山田 直樹 故障管理ID:0000356 対応
 * @author 2017/06/23 田頭 翼 III-V1-5-1 変更
 * @author 2017/12/13 飯島 健一 CWIII-0524SI 対応
 * @see AbstractInitialLoadingActionBC
 */
public final class SevereDestructionUtil extends AbstractInitialLoadingActionBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id$";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SevereDestructionUtil.class);

    /**
     * 端末管理IDを格納するためのキーです。
     */
    private static final String TERM_ID_KEY = "TERM_ID";

    /**
     * 削除対象のビルIDを格納するためのキーです。
     */
    private static final String BILL_INFO_KEY = "BILL_INFO";

    /**
     * DBコピー処理で、delete対象のテーブル名を格納するためのキーです。
     */
    private static final String DELETE_ENTITY = "DELETE_ENTITY";

    /**
     * DBコピー処理で、insert処理を行うためのDAOを格納するためのキーです。
     */
    private static final String INSERT_DAO    = "INSERT_DAO";

    /**
     * 実行機能名です。
     */
    private String functionName = null;

    /**
     * 実行機能IDです。
     */
    private static final String FUNCTION_ID = PublishingFunctionIdConstants.SVRE_CHANGE_MANAGER;

    /**
     * リトライ最大カウントです。
     */
    private static final int RETRY_MAX_CNT = 3;

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "SevereDestructionUtil";

    /**
     * ヒント句 (UPDATE) です。
     */
    private String hintComment = DBUtil.createUpdHintComment(PGNAME);

    /**
     * ヒント句 (DELETE) です。
     */
    private static final String HINT_DEL = DBUtil.createDelHintComment(PGNAME);

    /**
     * 激甚状態更新後(激甚切替要求)の値です。
     */
    private int currentSvreFlg = 0;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param functionName 機能名
     */
    public SevereDestructionUtil(BusinessComponentContext context, String functionName) {
        super(context);
        this.functionName = functionName;
    }

    /**
     * <p>[概 要] 激甚切替要求に対して、激甚状態フラグを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    protected void updateRecoverSvreFlg(BusinessComponentContext context) {

        if (MHH.isDebug()) {
            MHH.debug("<<激甚状態フラグ更新処理 start>> ");
        }

        // 激甚フラグを取得
        int svreFlg = ((Integer)context.get(IBusinessComponent.GEKIJIN_FLG_KEY)).intValue();
        // 激甚状態管理クラスより現在の激甚状態(フラグ)を取得
        SevereDestructionManager manager = SevereDestructionManager.getInstance();
        // 現在の激甚状態(前激甚状態)を退避する
        AbstractSevereDestructionBC.setBeforeSvreFlg(manager.getGekijinFlg());
        // 激甚フラグ更新要求の値で現在の激甚状態を更新する
        manager.setGekijinFlg(svreFlg);
        // 更新要求の激甚状態をクラス変数にセット
        currentSvreFlg = svreFlg;

        if (MHH.isDebug()) {
            MHH.debug("更新前：" + getBeforeSvreFlg());
            MHH.debug("更新後：" + currentSvreFlg);
            MHH.debug("<<激甚状態フラグ更新処理 end>> ");
        }
    }

    /**
     * <p>[概 要] 前激甚状態の値を取得します。</p>
     * <p>[詳 細] updateRecoverSvreFlgメソッドまたは、updateChcangeSvreFlgメソッド実行後</p>
     * <p>        の前激甚状態の値を取得する場合のみ呼び出されることを前提としています。</p>
     * <p>[備 考] 上記メソッド呼び出し前に呼び出されると常に０を戻します。</p>
     * @return beforeSvreFlg フラグ更新後の前激甚状態の値
     */
    public int getBeforeSvreFlg() {
        return AbstractSevereDestructionBC.getBeforeSvreFlg();
    }

    /**
     * <p>[概 要] 配信情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return itr 配信情報
     */
    protected Set getPublishInfo() {

        if (MHH.isDebug()) {
            MHH.debug("<<配信情報取得処理 start>> ");
        }

        // 配信先端末を取得
        AlarmPublisherManager publisherManager = AlarmPublisherManager.getInstance();
        // CWIII-0524SI 修正行
        //Set set = publisherManager.keySet();
        Set set = publisherManager.keySet(OpsSbtCdConstants.OTHERS);

        if (MHH.isDebug()) {
            Iterator itr = set.iterator();
            if (itr != null) {
                while (itr.hasNext()) {
                    MHH.debug("配信該当端末：" + (String)itr.next());
                }
            } else {
                MHH.debug("配信該当端末はありません。");
            }
            MHH.debug("<<配信情報取得処理 end>> ");
        }

        return set;
    }

    /**
     * <p>[概 要] 取得した配信情報を元に、該当する端末に激甚フラグ更新要求電文を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param set 配信情報
     */
    protected void sendUpdSvreFlgRequest(BusinessComponentContext context, Set set) {

        if (MHH.isDebug()) {
            MHH.debug("<<激甚フラグ更新要求電文送信処理 start>> ");
        }

        Iterator itr = set.iterator();
        while (itr.hasNext()) {

            // 端末管理IDを取得
            String clientId = (String)itr.next();
            // 更新要求電文に更新フラグを設定
            SvreFlagUpdBO updReqMessage = new SvreFlagUpdBO();
            updReqMessage.setGekijinFlg(currentSvreFlg);

            try {
                setCommonHeader(context, clientId, updReqMessage);

                if (MHH.isDebug()) {
                    MHH.debug("送信対象端末：" + clientId);
                    MHH.debug("更新要求電文 = " + updReqMessage.toString());
                }
                sendSpecificTerminal(clientId, updReqMessage);
            } catch (EscapeBusinessComponentException e) {
                // 全端末に送信するため何もしない
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("<<激甚フラグ更新要求電文送信処理 end>> ");
        }

    }

    /**
     * <p>[概 要] 自サーバが正常稼動しており、一番小さいIPアドレスかをチェックします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @return 判定結果
     * @throws SQLException データベースアクセスエラー
     */
    protected boolean checkDBCopyServer(BusinessComponentContext context) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("<<DBコピー処理チェック start>> ");
        }

        // 東西２台ずつのサーバでDBコピー処理が実行されると負荷がかかるので
        // 現在稼動中のサーバでなおかつ、IPアドレスが一番小さいサーバのみDBコピー処理を行う
        boolean terminalFlg = false;

        //コネクションの取得
        DBConnection conn = (DBConnection)context.get(IBusinessComponent.DB_CONNECTION_KEY);

        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        int opcSbtCd = dscProxy.getPrimaryOpcSbtCd();

        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        OrderByClause ordClause = new OrderByClause();
        HintClause hintClauseSel = new HintClause();
        selClause.clear();
        where.clear();
        HashMap data = null;
        // 項目
        selClause.setDistinct(true);
        selClause.column("A_IP_ADDRESS");
        // 検索条件
        where.stringColumn("A_SERVER_SBT").equal(ServerSbtConstants.PUBLISHING);
        where.intColumn("A_OPSSBT_CD").equal(opcSbtCd);
        where.intColumn("A_SVR_JOTAI_FLG").equal(SvrJotaiFlgConstants.NORMAL);
        // ソート順
        ordClause.column("A_IP_ADDRESS").asc();

        // 処理実行
        Iterator it = SimpleSQLExecuter.select(conn, "E_SERVER", selClause, where, ordClause, hintClauseSel).iterator();

        // 1件目のみ取得
        data = (HashMap)it.next();
        String termId = data.get("A_IP_ADDRESS").toString();

        // 激甚フラグ更新電文の端末管理IDが同じ場合
        if (termId.equals(AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS))) {
            terminalFlg = true;
            MHH.debug("このサーバでDBコピー処理を行います。");
        }

        // 統制端末が存在しなかった場合はDBコピー処理は行わない
        if (!terminalFlg) {
            if (MHH.isDebug()) {
                MHH.debug("このサーバは、DBコピー処理を行いません。");
            }
            return false;
        }

        if (MHH.isDebug()) {
            MHH.debug("<<DBコピー処理チェック end>> ");
        }

        return true;
    }

    /**
     * <p>[概 要] 激甚センタ側の共通スキーマ２のデータを</p>
     * <p>        復旧センタ側の共通スキーマ２にコピーを行います。</p>
     * <p>[詳 細] １テーブル単位でコミットします。またリトライ処理は３度行います。(５秒間隔)</p>
     * <p>[備 考] 対象テーブルはメソッド内のコメントを参照してください。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param set 配信情報
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void copyDbData(BusinessComponentContext context, Set set) throws EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("<<DBコピー処理 start>> ");
        }

        List dBEntityList = new ArrayList();
        // ユーザIDを取得
        String userId = (String)context.get(SevereDestructionContextConstants.USER_ID_KEY);

        // 下記のテーブルに対して、激甚センタ側のデータを復旧センタ側にコピー(delete&insert)する
        // 対象設定用確認ビル設定
        setInitCopyData("E_TS_KAKU_BILL", new InsertSevereDestructionTsKakuBillDAO(userId), dBEntityList);

        // 対象設定用確認区域設定
        setInitCopyData("E_TS_KAKU_AREA", new InsertSevereDestructionTsKakuAreaDAO(userId), dBEntityList);

        // 対象設定用確認資産管理会社
        setInitCopyData("E_TS_KAKU_SISN", new InsertSevereDestructionTsKakuSisnDAO(userId), dBEntityList);

        // 対象設定用確認設備資産管理会社
        setInitCopyData("E_TS_KAKU_SET_SISN", new InsertSevereDestructionTsKakuSetSisnDAO(userId), dBEntityList);

        // 対象設定用監視ビル設定
        setInitCopyData("E_TS_KAN_BILL", new InsertSevereDestructionTsKanBillDAO(userId), dBEntityList);

        // 対象設定用監視区域設定
        setInitCopyData("E_TS_KAN_AREA", new InsertSevereDestructionTsKanAreaDAO(userId), dBEntityList);

        // 対象設定用監視資産管理会社
        setInitCopyData("E_TS_KAN_SISN", new InsertSevereDestructionTsKanSisnDAO(userId), dBEntityList);

        // 対象設定用監視設備資産管理会社
        setInitCopyData("E_TS_KAN_SET_SISN", new InsertSevereDestructionTsKanSetSisnDAO(userId), dBEntityList);

        // 対象設定用個別確認区域
        setInitCopyData("E_TS_KAAREA", new InsertSevereDestructionTsKaareaDAO(userId), dBEntityList);

        // 対象設定用個別区域
        setInitCopyData("E_TS_KOAREA", new InsertSevereDestructionTsKoareaDAO(userId), dBEntityList);

        // 対象設定用個別区域スナップ
        setInitCopyData("E_TS_KOAREA_SNAP", new InsertSevereDestructionTsKoareaSnapDAO(userId), dBEntityList);

        // 対象設定用新設中設備監視設定
        // 故障管理ID:0000356 変更行
        //setInitCopyData("E_TS_SIN_SET_KAN", new InsertSevereDestructionTsSinSetKanDAO(userId), dBEntityList);
        setInitCopyData("E_TS_SIN_SET_KANS22", new InsertSevereDestructionTsSinSetKanDAO(userId), dBEntityList);

        // 対象設定用新設中設備監視設定スナップ
        // 故障管理ID:0000356 変更行
        //setInitCopyData("E_TS_SIN_SET_KAN_SNAP", new InsertSevereDestructionTsSinSetKanSnapDAO(userId), dBEntityList);
        setInitCopyData("E_TS_SIN_SET_KAN_SNAPS22", new InsertSevereDestructionTsSinSetKanSnapDAO(userId), dBEntityList);

        // お客様用ビル資産管理会社
        setInitCopyData("E_OK_BILL_SISN", new InsertSevereDestructionOkBillSisnDAO(userId), dBEntityList);

        // お客様用監視区域設定
        setInitCopyData("E_OK_KAN_AREA", new InsertSevereDestructionOkKanAreaDAO(userId), dBEntityList);

        // お客様用監視設備資産管理会社
        setInitCopyData("E_OK_KAN_SET_SISN", new InsertSevereDestructionOkKanSetSisnDAO(userId), dBEntityList);

        // お客様用個別区域
        setInitCopyData("E_OK_KOAREA", new InsertSevereDestructionOkKoareaDAO(userId), dBEntityList);

        // お客様用個別区域スナップ
        setInitCopyData("E_OK_KOAREA_SNAP", new InsertSevereDestructionOkKoareaSnapDAO(userId), dBEntityList);

        // 他社資産エンジン設定解除
        setInitCopyData("E_TAS_SISENG_KAI", new InsertSevereDestructionTasSisengKaiDAO(userId), dBEntityList);

        // 他社資産エンジン設定解除スナップ
        setInitCopyData("E_TAS_SISENG_KAI_SNAP", new InsertSevereDestructionTasSisengKaiSnapDAO(userId), dBEntityList);

        // 他社資産設定
        setInitCopyData("E_TAS_SIS", new InsertSevereDestructionTasSisDAO(userId), dBEntityList);

        // 端末管理
        setInitCopyData("E_TERM", new InsertSevereDestructionTermDAO(userId), dBEntityList);

        // ユーザ
        setInitCopyData("E_USER", new InsertSevereDestructionUserDAO(userId), dBEntityList);

        // 警報配信先
        setInitCopyData("E_HAISINSAKI", new InsertSevereDestructionHaisinSakiDAO(userId), dBEntityList);

        // 監視警報種別
        setInitCopyData("E_KANSI_KEIHOSBT", new InsertSevereDestructionKansiKeihosbtDAO(userId), dBEntityList);

        // 監視端子種別
        setInitCopyData("E_KANSI_TIKISBT", new InsertSevereDestructionKansiTikisbtDAO(userId), dBEntityList);

        // 削除・登録処理を実行
        executeDBCopy(context, dBEntityList, userId);

        if (MHH.isDebug()) {
            MHH.debug("<<DBコピー処理 end>> ");
        }

    }

    /**
     * <p>[概 要] Delete&Insert処理を行うために、削除対象テーブル名と登録用のDAOをListに詰め込みます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dbName テーブル名
     * @param inserdao データアクセスオブジェクト
     * @param dbEntityList コピー情報格納List
     * @return コピー情報格納List
     */
    private List setInitCopyData(String dbName, IInsertDataAccessObject inserdao, List dbEntityList) {

        Map entityMap = new HashMap();
        entityMap.put(DELETE_ENTITY, dbName);
        entityMap.put(INSERT_DAO, inserdao);
        dbEntityList.add(entityMap);
        return dbEntityList;

    }

    /**
     * <p>[概 要] 削除・登録処理を実行します。</p>
     * <p>[詳 細] 1テーブルに対して、3回リトライ処理を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param dbEntityList コピー情報格納List
     * @param userId ユーザID
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void executeDBCopy(BusinessComponentContext context, List dbEntityList, String userId)
        throws EscapeBusinessComponentException {

        //コネクションの取得
        DBConnection conn = (DBConnection)context.get(IBusinessComponent.DB_CONNECTION_KEY);

        Iterator dbItr = dbEntityList.iterator();
        while (dbItr.hasNext()) {

            // リトライカウント(最大3回まで)
            int retryCnt = 0;
            // 削除・登録完了フラグ(初期値はfalse)
            boolean commitFlg = false;
            // リストからDB情報を取得する
            Map entityMap = (Map)dbItr.next();
            // 削除するエンティティー名を取得
            String dbName = (String)entityMap.get(DELETE_ENTITY);
            // 登録処理をするDAOを取得
            IInsertDataAccessObject insertDAO = (IInsertDataAccessObject)entityMap.get(INSERT_DAO);

            // コミット未完了で、リトライ回数の間以下の処理を繰り返す
            while (!commitFlg && retryCnt < RETRY_MAX_CNT) {
                try {
                    // 削除処理を実行
                    deleteEntity(conn, dbName, userId);
                    // 登録処理を実行
                    int insertCnt = insertDAO.insert(conn, null);

                    if (MHH.isDebug()) {
                        MHH.debug(dbName + "テーブル登録件数" + insertCnt);
                    }

                    // コミット
                    conn.commit();
                    // 削除・登録完了フラグをオン
                    commitFlg = true;

                    if (MHH.isDebug()) {
                        MHH.debug(dbName + "コミット完了" + insertCnt);
                    }
                } catch (Exception ex) {

                    if (MHH.isDebug()) {
                        MHH.debug("エラーが発生しました。下のエラーが発生したのでリトライします。 "
                                   + (retryCnt + 1) + "回目");
                        MHH.debug(ex);
                    }
                    // リトライカウントをカウントアップ
                    retryCnt++;
                    try {
                        Thread.sleep(5000);
                    } catch (InterruptedException e) {
                        throw new EscapeBusinessComponentException();
                    }
                }
            }

            // リトライ回数行っても正常終了しない場合
            if (retryCnt >= RETRY_MAX_CNT) {
                if (MHH.isDebug()) {
                    MHH.debug("リトライを" + RETRY_MAX_CNT + "回試みましたが、正常処理することができませんでした。【" + dbName  + "】");
                }
            }

        }
    }

    /**
     * <p>[概 要] 対象テーブルのデータを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データベースコネクション
     * @param dbName テーブル名
     * @param userId ユーザID
     * @throws SQLException データベースアクセスエラー
     */
    private void deleteEntity(DBConnection conn, String dbName, String userId) throws SQLException {

        int count = 0;

        // 端末管理、ユーザ、警報配信先、監視警報種別、監視端子種別テーブルの場合DAOによって削除する
        if ("E_TERM".equals(dbName)) {

            DeleteSevereDestructionTermDAO termDao = new DeleteSevereDestructionTermDAO(userId);
            // DELETE
            count = termDao.delete(conn, null);

        } else if ("E_USER".equals(dbName)) {

            DeleteSevereDestructionUserDAO userDao = new DeleteSevereDestructionUserDAO(userId);
            // DELETE
            count = userDao.delete(conn, null);

        } else if ("E_HAISINSAKI".equals(dbName)) {

            DeleteSevereDestructionHaisinsakiDAO haisinsakiDao = new DeleteSevereDestructionHaisinsakiDAO(userId);
            // DELETE
            count = haisinsakiDao.delete(conn, null);

        } else if ("E_KANSI_KEIHOSBT".equals(dbName)) {

            DeleteSevereDestructionKansiKeihosbtDAO keihosbtDao = new DeleteSevereDestructionKansiKeihosbtDAO(userId);
            // DELETE
            count = keihosbtDao.delete(conn, null);

        } else if ("E_KANSI_TIKISBT".equals(dbName)) {

            DeleteSevereDestructionKansiTikiSbtDAO tikisbtDao = new DeleteSevereDestructionKansiTikiSbtDAO(userId);
            // DELETE
            count = tikisbtDao.delete(conn, null);

        } else {
            HintClause   hintClause   = new HintClause();
            WhereClause  whereClause  = new WhereClause();

            //初期化
            whereClause.clear();
            hintClause.clear();
            hintClause.setComment(hintComment);

            //DELETE
            // III-V1-5-1 修正行
            //count = SimpleSQLExecuter.delete(conn, dbName + getDbLinkName(), whereClause, hintClause);
            count = SimpleSQLExecuter.delete(conn, dbName + "@" + conn.getDbLinkName(), whereClause, hintClause);
        }

        if (MHH.isDebug()) {
            MHH.debug(dbName + "テーブル削除件数" + count);
        }

    }

    /**
     * <p>[概 要] ビル設備情報を端末に配信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param publishInfoSet 配信情報
     * @throws SQLException データベースアクセスエラー
     * @throws BusinessComponentException コンポーネント実行例外
     */
    protected void publishBillEquipInfo(BusinessComponentContext context, Set publishInfoSet)
        throws SQLException, BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("<<ビル設備情報配信 start>> ");
        }

        // 配信管理機能を取得(ユーザ区分を取得するため)
        AlarmPublisherManager publisherManager = AlarmPublisherManager.getInstance();

        Iterator publishInfoItr = publishInfoSet.iterator();

        // ビル設備情報の配信対象のリストを作成します
        while (publishInfoItr.hasNext()) {

            // 端末管理IDを取得
            String clientId = (String)publishInfoItr.next();
            // 端末管理IDよりユーザ区分CDを取得
            int userKbnCd = publisherManager.getUserkbnCd(clientId);
            // CWK2-0075FC2 追加開始
            if (userKbnCd == NullValueConstants.INT_NULL) {
                if (MHH.isDebug()) {
                    MHH.debug("ビル設備情報を端末に配信実行時、ユーザ区分CD取得失敗");
                }
                continue;
            }
            // CWK2-0075FC2 追加終了
            // CWK2-0077SP 修正開始
            // ユーザIDを取得
            String userId = (String)context.get(SevereDestructionContextConstants.USER_ID_KEY);
            // 個別監視フラグ
            int kansiFlg = 0;
            kansiFlg = getKansiFlg(userId, userKbnCd, clientId);
            // CWK2-0077SP 修正終了

            // CWK2-0077SP 修正開始
//            // 取得した端末管理IDが監視端末または統制措置者端末の場合、ビル設備情報を送信します。
//            if (UserDivCdConstants.MONITORING_TERMINAL_USER == userKbnCd
//                    || UserDivCdConstants.REGULATION_TERMINAL_USER == userKbnCd) {
            // 統制端末か、個別監視の監視端末の場合
            if (userKbnCd == UserDivCdConstants.REGULATION_TERMINAL_USER
                || (userKbnCd == UserDivCdConstants.MONITORING_TERMINAL_USER
                    && kansiFlg == KansiFlagConstants.INDIVIDUAL)
            ) {
            // CWK2-0077SP 修正終了

                // 端末管理IDに紐づくビル情報を取得します
                // CWK2-0077SP 修正開始
//                List billList = getBillList(context, clientId, userKbnCd);
                List billList = getBillList(context, clientId, kansiFlg);
                // CWK2-0077SP 修正終了
                // 端末管理IDを初期ロード用BOにセット
                InitialLoadingBO initLoadInfo = new InitialLoadingBO();
                initLoadInfo.setTermId(clientId);

                // 設備運転状態情報電文を送信
                sendEngStrgbatAddBill(initLoadInfo, billList);
                // RE情報電文を送信
                sendReAddBill(initLoadInfo, billList);
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("<<ビル設備情報配信 start>> ");
        }
    }

    /**
     * <p>[概 要] 端末管理IDに紐づくビル情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param clientId 端末管理ID
     * @param kansiFlg 個別監視フラグ
     * @return billList ビル情報
     * @throws SQLException データベースアクセスエラー
     */
    // CWK2-0077SP 修正開始
//    private List getBillList(BusinessComponentContext context, String clientId, int userKbnCd) throws SQLException {
    private List getBillList(BusinessComponentContext context, String clientId, int kansiFlg) throws SQLException {
    // CWK2-0077SP 修正終了

        // 情報取得結果を格納するエリアを初期化
        List billList = new ArrayList();
        // CWK2-0077SP 修正開始
//        // 個別監視フラグ
//        int kansiFlg = 0;
        // CWK2-0077SP 修正終了
        // DAOオブジェクト
        ISelectDataAccessObject billDao = null;
        // コネクションの取得
        DBConnection conn = (DBConnection)context.get(IBusinessComponent.DB_CONNECTION_KEY);
        // ユーザIDを取得
        String userId = (String)context.get(SevereDestructionContextConstants.USER_ID_KEY);
        // 東西OPC識別CDを取得
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        int  opcSbtCd = dscProxy.getPrimaryOpcSbtCd();

        // CWK2-0077SP 修正開始
//        // 個別監視フラグを取得
//        kansiFlg = getKansiFlg(userId, userKbnCd, clientId);
        // CWK2-0077SP 修正終了

        // 個別監視の場合
        if (KansiFlagConstants.INDIVIDUAL == kansiFlg) {
            // ビル情報取得DAO(個別監視区域設定Enから抽出)
            billDao = new SelectSevereDestructionBillEquipInfoIndividualDAO(userId, clientId, opcSbtCd);
        // 基本監視の場合
        } else if (KansiFlagConstants.BASIC == kansiFlg) {
            // ビル情報取得DAO(ビルEnから抽出)
            billDao = new SelectSevereDestructionBillEquipInfoBasicDAO(userId, opcSbtCd);
        }

        // ビル情報取得
        Iterator billItr = billDao.select(conn, null).iterator();

        while (billItr.hasNext()) {
            billList.add(billItr.next());
        }

        if (MHH.isDebug()) {
            Iterator delBillItr = billList.iterator();
            while (delBillItr.hasNext()) {
                 MHH.debug("削除対象ビル：" + delBillItr.next());
            }
        }

        return billList;
    }

    /**
     * <p>[概 要] 監視フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     * @param userKbnCd ユーザ区分CD
     * @param clientId 端末管理ID
     * @return kansiFlg 監視フラグ
     * @throws SQLException データベースアクセスエラー
     */
    private int getKansiFlg(String userId, int userKbnCd, String clientId) throws SQLException {

        int kansiFlg = 0;
        // 該当端末が、個別監視か基本監視か判断します
        SelectSevereDestructionKansiFlgDAO kansiFlgDao
            = new SelectSevereDestructionKansiFlgDAO(userId, userKbnCd, clientId);

        // 個別監視フラグ取得
        Iterator kansiFlgItr = kansiFlgDao.select(conn, null).iterator();

        while (kansiFlgItr.hasNext()) {
            kansiFlg = ((Integer)kansiFlgItr.next()).intValue();
        }

        if (MHH.isDebug()) {
            MHH.debug("個別監視フラグ" + kansiFlg);
        }

        return kansiFlg;

    }

    /**
     * <p>[概 要] 設備運転状態情報電文を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param billList 監視ビル情報
     * @throws BusinessComponentException コンポーネント実行例外
     */
    private void sendEngStrgbatAddBill(
            InitialLoadingBO initLoadInfo,
            List billList)
            throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("<<<<設備運転状態情報電文送信処理（追加監視ビル）>>>> " + initLoadInfo.getTermId());
        }

        ArrayList engStrgbatCollectAl = new ArrayList();

        if (MHH.isDebug()) {
            MHH.debug("<<設備運転状態情報取得処理（他OPC）>> " + initLoadInfo.getTermId());
        }

        // 他OPC追加監視ビルの設備運転状態情報を取得
        setDataAccessObject(
                (InitialLoadingPrimeDaoUtil)getBusinessComponentContext().get(
                InitialLoadingPrimeDaoUtil.INIT_LOAD_PRIME_DAO));
        initLoadInfo.setUseSchemaName(getSchemaName());

        int addSecondBillListCount = billList.size();
        for (int i = 0; i < addSecondBillListCount; i++) {
            engStrgbatCollectAl.add(getEngStrgbat(initLoadInfo, (String)billList.get(i)));
        }

        // 設備運転状態情報電文を送信（全端末に送信するため、通信異常が起きても何もしない）
        try {
            sendEngStrgbat(initLoadInfo, engStrgbatCollectAl);
        } catch (EscapeBusinessComponentException e) {

        }
    }

    /**
     * <p>[概 要] RE情報電文を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @param billList 監視ビル情報
     * @throws BusinessComponentException コンポーネント実行例外
     */
    private void sendReAddBill(
            InitialLoadingBO initLoadInfo,
            List billList)
            throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("<<<<RE情報電文送信処理>>>> " + initLoadInfo.getTermId());
        }

        ArrayList reInfoAl = new ArrayList();

        if (MHH.isDebug()) {
            MHH.debug("<<RE情報取得処理（他OPC）>> " + initLoadInfo.getTermId());
        }

        // 他OPCの追加監視ビルの設備運転状態情報を取得
        setDataAccessObject(
                (InitialLoadingPrimeDaoUtil)getBusinessComponentContext().get(
                InitialLoadingPrimeDaoUtil.INIT_LOAD_PRIME_DAO));
        initLoadInfo.setUseSchemaName(getSchemaName());

        int addSecondBillListCount = billList.size();
        for (int i = 0; i < addSecondBillListCount; i++) {
            reInfoAl.add(getRe(initLoadInfo, (String)billList.get(i)));
        }

        // RE情報電文を送信（全端末に送信するため、通信異常が起きても何もしない）
        try {
            sendRe(initLoadInfo, reInfoAl);
        } catch (EscapeBusinessComponentException e) {

        }
    }

    /**
     * <p>[概 要] 被災、復旧センタで、激甚センタのデータを出力されない様に</p>
     * <p>        データを振り分けて、削除するビルIDのリストを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param set 配信情報
     * @return billList ビル削除リスト
     * @throws SQLException DBエラー
     */
    protected List getDeleteBillList(BusinessComponentContext context, Set set) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("<<ビル削除リスト作成処理 start>> ");
        }

        Iterator itr = set.iterator();

        List delBillInfo = new ArrayList();
        ISelectDataAccessObject delBillInfoDao = null;
        //コネクションの取得
        DBConnection conn = (DBConnection)context.get(IBusinessComponent.DB_CONNECTION_KEY);
        // 東西OPC識別CDを取得
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        int  opcSbtCd = dscProxy.getPrimaryOpcSbtCd();
        // ユーザIDを取得
        String userId = (String)context.get(SevereDestructionContextConstants.USER_ID_KEY);
        // 配信管理機能を取得(ユーザ区分を取得するため)
        AlarmPublisherManager publisherManager = AlarmPublisherManager.getInstance();

        if (MHH.isDebug()) {
            MHH.debug("前激甚フラグ" + getBeforeSvreFlg());
        }

        while (itr.hasNext()) {

            // 情報取得結果を格納するエリアを初期化
            List billList = new ArrayList();
            // 端末管理IDを取得
            String clientId = (String)itr.next();
            // 端末管理IDよりユーザ区分CDを取得
            int userKbnCd = publisherManager.getUserkbnCd(clientId);
            // 個別監視フラグを取得
            int kansiFlg = getKansiFlg(userId, userKbnCd, clientId);

            // 切り替え・引き取り中、もしくは切り戻し・引き取り中の場合
            if (getBeforeSvreFlg() == GekijinFlgConstants.CHANGE_RECEIPT
                    || getBeforeSvreFlg() == GekijinFlgConstants.RETURN_RECEIPT) {
                // 個別監視の場合
                if (kansiFlg == KansiFlagConstants.INDIVIDUAL) {
                    // 災対・情報表示・お客様監視の場合、以下の処理を実行する
                    if (userKbnCd == UserDivCdConstants.RESCUE_TERMINAL_USER
                            || userKbnCd == UserDivCdConstants.INFO_TERMINAL_USER
                            || userKbnCd == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER) {
                        if (MHH.isDebug()) {
                            MHH.debug("災対・情報表示・お客様監視で、個別監視の場合");
                        }

                        delBillInfoDao =
                            new SelectSevereDestructionDelBillCountryIndivisualDAO(userId,
                                                                                   clientId,
                                                                                   userKbnCd,
                                                                                   opcSbtCd,
                                                                                   getBeforeSvreFlg());

                    // お客様端末の場合、以下の処理を実行する
                    } else if (userKbnCd == UserDivCdConstants.CUSTOMER_USER) {
                        if (MHH.isDebug()) {
                            MHH.debug("お客様端末で、個別監視の場合");
                        }
                        delBillInfoDao =
                            new SelectSevereDestructionDelBillCustomerIndivisualDAO(userId,
                                                                                    clientId,
                                                                                    userKbnCd,
                                                                                    opcSbtCd,
                                                                                    getBeforeSvreFlg());
                    }
                // 基本監視の場合
                } else if (kansiFlg == KansiFlagConstants.BASIC) {
                    // 災対・情報表示・お客様監視の場合、以下の処理を実行する
                    if (userKbnCd == UserDivCdConstants.RESCUE_TERMINAL_USER
                            || userKbnCd == UserDivCdConstants.INFO_TERMINAL_USER
                            || userKbnCd == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER) {
                        if (MHH.isDebug()) {
                            MHH.debug("災対・情報表示・お客様監視で、基本監視の場合");
                        }
                        delBillInfoDao =
                            new SelectSevereDestructionDelBillCountryBasicDAO(userId,
                                                                              clientId,
                                                                              userKbnCd,
                                                                              opcSbtCd,
                                                                              getBeforeSvreFlg());
                    }
                }
            // 切り戻し・引き渡し中の場合
            } else if (getBeforeSvreFlg() == GekijinFlgConstants.RETURN_DELIVERY) {
                // 個別監視の場合
                if (kansiFlg == KansiFlagConstants.INDIVIDUAL) {
                    // 監視端末・統制措置者端末の場合
                    if (userKbnCd == UserDivCdConstants.MONITORING_TERMINAL_USER
                           || userKbnCd == UserDivCdConstants.REGULATION_TERMINAL_USER) {
                        if (MHH.isDebug()) {
                            MHH.debug("監視・統制措置者端末で、個別監視の場合");
                        }
                        delBillInfoDao =
                            new SelectSevereDestructionDelBillTerminalIndivisualDAO(userId,
                                                                                    clientId,
                                                                                    opcSbtCd);
                    }
                // 基本監視の場合
                } else if (kansiFlg == KansiFlagConstants.BASIC) {
                    // CWK2-0077SP 修正開始
//                    // 監視端末・統制措置者端末の場合
//                    if (userKbnCd == UserDivCdConstants.MONITORING_TERMINAL_USER
//                           || userKbnCd == UserDivCdConstants.REGULATION_TERMINAL_USER) {
                    // 統制措置者端末の場合
                    if (userKbnCd == UserDivCdConstants.REGULATION_TERMINAL_USER) {
                    // CWK2-0077SP 修正終了
                        if (MHH.isDebug()) {
                            MHH.debug("統制措置者端末で、基本監視の場合");
                        }
                        delBillInfoDao =
                            new SelectSevereDestructionDelBillBasicDAO(userId,
                                                                       opcSbtCd,
                                                                       getBeforeSvreFlg());
                    }
                }
            }

            if (delBillInfoDao != null) {
                // 情報取得
                Iterator billItr = delBillInfoDao.select(conn, null).iterator();

                while (billItr.hasNext()) {
                    billList.add(billItr.next());
                }

                // ビル情報が存在する場合
                if (billList.size() > 0) {
                    // 端末管理IDと取得したビル情報を紐づけてリストに追加
                    Map delBillInfoMap = new HashMap();
                    delBillInfoMap.put(TERM_ID_KEY,   clientId);
                    delBillInfoMap.put(BILL_INFO_KEY, billList);
                    delBillInfo.add(delBillInfoMap);
                }
                delBillInfoDao = null;
            }
        }

        if (MHH.isDebug()) {
            if (delBillInfo != null) {
                Iterator delBillItr = delBillInfo.iterator();
                while (delBillItr.hasNext()) {
                    Map resultMap = (Map)delBillItr.next();
                    MHH.debug("対象端末管理ID：" + (String)resultMap.get(TERM_ID_KEY));
                    Iterator termIdItr = ((List)resultMap.get(BILL_INFO_KEY)).iterator();
                    while (termIdItr.hasNext()) {
                         MHH.debug("削除対象ビル：" + termIdItr.next());
                    }
                }
            } else {
                MHH.debug("ビル削除リストを作成していません。");
            }
            MHH.debug("<<ビル削除リスト作成処理 end>> ");
        }
        return delBillInfo;
    }

    /**
     * <p>[概 要] 削除要求電文を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param billList ビル削除情報
     */
    protected void sendDeleteRequest(BusinessComponentContext context, List billList) {

        // 監視・統制端末の場合
        if (getBeforeSvreFlg() == GekijinFlgConstants.RETURN_DELIVERY) {
            // ビル削除要求電文を送
            sendDeleteBillRequest(context, billList);
        // 全国端末の場合
        } else {
            //  警報削除要求電文を送信
            sendDeleteAlarmRequest(context, billList);
        }
    }

    /**
     * <p>[概 要] ビル削除要求電文を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param billList ビル削除情報
     */
    protected void sendDeleteBillRequest(BusinessComponentContext context, List billList) {

        if (MHH.isDebug()) {
            MHH.debug("<<ビル削除要求電文送信処理 start>> ");
        }

        Iterator delBillItr = billList.iterator();
        while (delBillItr.hasNext()) {

            Map billInfoMap = (Map)delBillItr.next();
            // 端末管理IDを取得
            String clientId = (String)billInfoMap.get(TERM_ID_KEY);
            // ビル情報を取得
            List billInfo = (List)billInfoMap.get(BILL_INFO_KEY);
            // 電文の編集
            DeleteBuildingRequestBO delReqMessage = new DeleteBuildingRequestBO();
            delReqMessage.setDelBuildingList(billInfo);

            try {
                setCommonHeader(context, clientId, delReqMessage);
                if (MHH.isDebug()) {
                    MHH.debug("ビル削除要求電文 = " + delReqMessage.toString());
                }
                sendSpecificTerminal(clientId, delReqMessage);

            } catch (EscapeBusinessComponentException e) {

            }
        }

        if (MHH.isDebug()) {
            MHH.debug("<<ビル削除要求電文送信処理 end>> ");
        }
    }

    /**
     * <p>[概 要] 警報削除要求電文を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param billList ビル削除情報
     */
    protected void sendDeleteAlarmRequest(BusinessComponentContext context, List billList) {

        if (MHH.isDebug()) {
            MHH.debug("<<警報削除要求電文送信処理 start>> ");
        }

        Iterator delBillItr = billList.iterator();
        while (delBillItr.hasNext()) {

            Map billInfoMap = (Map)delBillItr.next();
            // 端末管理IDを取得
            String clientId = (String)billInfoMap.get(TERM_ID_KEY);
            // ビル情報を取得
            List billInfo = (List)billInfoMap.get(BILL_INFO_KEY);
            // 電文の編集
            DeleteAlarmRequestBO delReqMessage = new DeleteAlarmRequestBO();
            delReqMessage.setDelBuildingList(billInfo);

            try {
                setCommonHeader(context, clientId, delReqMessage);
                if (MHH.isDebug()) {
                    MHH.debug("警報削除要求電文 = " + delReqMessage.toString());
                }
                sendSpecificTerminal(clientId, delReqMessage);

            } catch (EscapeBusinessComponentException e) {

            }
        }

        if (MHH.isDebug()) {
            MHH.debug("<<警報削除要求電文送信処理 end>> ");
        }
    }

    /**
     * <p>[概 要] ピンポイント、新設中設備設定、新設中設備設定スナップEnの対向センタ側のデータを削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected void deletePinSinsetu(BusinessComponentContext context) throws SQLException {

        int count = 0;
        // ユーザIDを取得
        String userId = (String)context.get(SevereDestructionContextConstants.USER_ID_KEY);
        //コネクションの取得
        DBConnection conn = (DBConnection)context.get(IBusinessComponent.DB_CONNECTION_KEY);

        DeleteSevereDestructionPinPntDAO pinpntDao = new DeleteSevereDestructionPinPntDAO(userId);
        // DELETE
        count = pinpntDao.delete(conn, null);

        if (MHH.isDebug()) {
            MHH.debug("テーブル削除件数[DeleteSevereDestructionPinPntDAO]" + count);
        }

        DeleteSevereDestructionSinsetuDAO sinsetuDao = new DeleteSevereDestructionSinsetuDAO(userId);
        // DELETE
        count = sinsetuDao.delete(conn, null);

        if (MHH.isDebug()) {
            MHH.debug("テーブル削除件数[DeleteSevereDestructionSinsetuDAO]" + count);
        }

        DeleteSevereDestructionSinsetuSnapDAO sinsetuSnapDao = new DeleteSevereDestructionSinsetuSnapDAO(userId);
        // DELETE
        count = sinsetuSnapDao.delete(conn, null);

        if (MHH.isDebug()) {
            MHH.debug("テーブル削除件数[DeleteSevereDestructionSinsetuSnapDAO]" + count);
        }

    }

    /**
     * <p>[概 要] 電文に電文共通ヘッダを設定します。(激甚フラグ更新要求電文用)</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param clientId 端末管理ID
     * @param csMessage 電文
     */
    protected void setCommonHeader(BusinessComponentContext context,
            String clientId,
            AbstractCsMessage csMessage) {

        // 東西OPC識別CDを取得
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        int  opcSbtCd = dscProxy.getPrimaryOpcSbtCd();

        csMessage.setClientId(clientId);
        csMessage.setOpcSbtCd(opcSbtCd);
        csMessage.setSenderFunctionId(FUNCTION_ID);
        csMessage.setSenderFunctionName(PublishingFunctionNameConstants.SVRE_CHANGE_MANAGER);
        csMessage.setSenderIpAddress(AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS));
    }

    /**
     * <p>[概 要] 電文に電文共通ヘッダを設定します。(ビル、警報削除要求電文用(初期ロードのクラスを使用しているため))</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param csMessage 電文
     * @param initLoadInfo 初期ロード情報
     * @param opcSbtCd 東西OPC識別CD
     */
    protected void setCommonHeader(
            AbstractCsMessage csMessage,
            InitialLoadingBO initLoadInfo,
            int opcSbtCd) {

        csMessage.setClientId(initLoadInfo.getTermId());
        csMessage.setOpcSbtCd(opcSbtCd);
        csMessage.setSenderFunctionId(FUNCTION_ID);
        csMessage.setSenderFunctionName(PublishingFunctionNameConstants.SVRE_CHANGE_MANAGER);
        csMessage.setSenderIpAddress(AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS));
    }

    // III-V1-5-1 削除開始
    ///**
    // * <p>[概 要] DBリンク名称を取得します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @return dbLinkName DBリンク名称
    // */
    //private String getDbLinkName() {
    //    DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
    //    String dbLinkName = dscProxy.getEastAndWestDbLinkName();
    //    return "@" + dbLinkName;
    //
    //}
    // III-V1-5-1 削除終了

    /**
     * <p>[概 要] 参照スキーマ名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return schemaName 参照スキーマ名
     */
    private String getSchemaName() {
        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        String schemaName = dscProxy.getSecondarySchema();
        return schemaName + ".";
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return functionName;
    }

    /**
     * <p>[概 要] メイン処理を実行します。</p>
     * <p>[詳 細] このクラスではこのメソッドは実行されません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContext 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext newContext)
        throws BusinessComponentException, EscapeBusinessComponentException {
        // 何も実装しません
    }

    /**
     * <p>[概 要] 多発警報設定解除電文を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param termList 配信端末リスト
     * @throws SQLException データベースアクセスエラー
     */
    protected void sendManyMaskCancel(BusinessComponentContext context, Set termList) throws SQLException {

        //コネクションの取得
        DBConnection conn = (DBConnection)context.get(IBusinessComponent.DB_CONNECTION_KEY);

        Iterator itr = termList.iterator();
        while (itr.hasNext()) {
            String termId = (String)itr.next();

            // 多発警報設定解除情報を取得
            TerminalBO param = new TerminalBO();
            param.setTermId(termId);

            ISelectDataAccessObject selManyMaskHistory = new SelectManyMaskHistoryDAO(
                    functionName, (String)context.get(SevereDestructionContextConstants.USER_ID_KEY));
            ArrayList resultAl = (ArrayList)selManyMaskHistory.select(conn, param);


            int size = resultAl.size();
            if (size > 0) {
                // 多発警報設定を削除
                HintClause hintClause = new HintClause();
                hintClause.setComment(HINT_DEL);

                WhereClause where = new WhereClause();

                for (int i = 0; i < size; i++) {
                    ChatteringCancelInfoBO delInfo = (ChatteringCancelInfoBO)resultAl.get(i);

                    where.clear();
                    where.longColumn("A_CHATTERING_ID").equal(delInfo.getChatteringId());

                    SimpleSQLExecuter.delete(conn, "E_CHATTERING", where, hintClause);
                }


                // 多発警報設定解除電文を作成
                ManyMaskCancelMessageBO message = new ManyMaskCancelMessageBO();
                setCommonHeader(context, termId, message);

                // 多発警報設定解除電文に多発警報設定解除情報を設定
                for (int i = 0; i < size; i++) {
                    ChatteringCancelInfoBO chatInfo = (ChatteringCancelInfoBO)resultAl.get(i);

                    ManyMaskCancelBO detail = new ManyMaskCancelBO();
                    detail.setBillId(chatInfo.getBillId());
                    detail.setGenId(chatInfo.getHaKeihoId());
                    message.addDetailList(detail);
                }

                try {
                    if (MHH.isDebug()) {
                        MHH.debug("多発警報解除電文 = " + message.toString());
                    }
                    sendSpecificTerminal(termId, message);

                } catch (EscapeBusinessComponentException e) {

                }
            }
        }
    }

    /**
     * <p>[概 要] 切り戻し・引き取り中に接続した端末の初期ロードを依頼します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
   　* <p>[履 歴] CWK2-0054SI4 対応により追加。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param connectTermList 接続端末リスト
     * @throws BusinessComponentException コンポーネント実行例外
     */
    protected void initLoadRequest(BusinessComponentContext context, Set connectTermList)
            throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("<<初期ロード依頼処理 start>> ");
        }

        DBConnection conn = (DBConnection)context.get(IBusinessComponent.DB_CONNECTION_KEY);

        InitialLoadingManager initLoadManager = InitialLoadingManager.getInstance();
        AlarmPublisherManager publishManager = AlarmPublisherManager.getInstance();

        Iterator itr = connectTermList.iterator();
        while (itr.hasNext()) {
            InitialLoadingTermInfo initLoadTermInfo
                    = initLoadManager.getInitialLoadingTermInfo((String)itr.next());
            if (MHH.isDebug()) {
                MHH.debug("接続端末データ = " + initLoadTermInfo.toString());
            }

            if (initLoadTermInfo.getReturnReceiptConnectFlg()) {
                // CWK2-0075FC2 修正開始
//                TerminalBO termInfo = getTermInfo(
//                      conn, initLoadTermInfo.getTermId(), publishManager.getUserkbnCd(initLoadTermInfo.getTermId()));
                int userKbnCd = publishManager.getUserkbnCd(initLoadTermInfo.getTermId());
                if (userKbnCd == NullValueConstants.INT_NULL) {
                    if (MHH.isDebug()) {
                        MHH.debug("切り戻し・引き取り中に接続した端末の初期ロード依頼時、ユーザ区分CD取得失敗");
                    }
                    continue;
                }
                TerminalBO termInfo = getTermInfo(
                        conn, initLoadTermInfo.getTermId(), userKbnCd);
                // CWK2-0075FC2 修正終了

                // 初期ロードを依頼
                InitialLoadingBO initLoad = new InitialLoadingBO();
                initLoad.setLoadMode(InitialLoadingModeConstants.NORMAL);
                initLoad.setTermId(termInfo.getTermId());
                initLoad.setUserkbnCd(termInfo.getTermSbt());
                initLoad.setKansiFlg(termInfo.getKansiFlg());

                context.put(InitialLoadingManager.LOAD_BO, initLoad);

                try {
                    initLoadManager.startInitialLoading(context);

                } catch (EscapeBusinessComponentException escEx) {
                    // 初期ロードの依頼に失敗しても、処理を停止しない
                }

                initLoadTermInfo.setReturnReceiptConnectFlg(false);
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("<<初期ロード依頼処理 end>> ");
        }
    }
}

/*
 * $Log$
 */