package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupothercoasstinfo;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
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
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupothercoasstinfo.SetupOtherCoAsstInfoBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;
//III-V1-5-1 削除行
//import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 他社資産情報設定の初期表示情報取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/06/27 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 平田 幸士
 * @author 2017/06/27 田頭 翼 III-V1-5-1 変更
 */
public final class SetupOtherCoAsstInfoInitBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupOtherCoAsstInfoInitBC.java,v 1.4 2017/06/27 01:09:42 t.tagashira Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SETUP_OTHER_CO_ASST_INFO_INIT_BC";

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "SetupOtherCoAsstInfoInitBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL =
        DBUtil.createSelHintComment(PGNAME);

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupOtherCoAsstInfoInitBC.class);

    /**
     * 他社資産情報行リストです。
     */
    private ArrayList detail = null;

    /**
     * 他社資産情報行です。
     */
    private List row = null;

    /**
     * 他社資産情報リストです。
     */
    private List col = null;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SetupOtherCoAsstInfoInitBC(BusinessComponentContext context) {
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

        try {
            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            AbstractCsMessage req = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            // 電文返信用BOの作成
            SetupOtherCoAsstInfoBO resMessage = new SetupOtherCoAsstInfoBO();
            resMessage = (SetupOtherCoAsstInfoBO)req;

            if (req != null) {
                resMessage.setUserId(req.getUserId());
            }

            //DBリンクの設定
            //DBLINK名
            String dbLinkNm = "";

            // III-V1-5-1 修正開始
            //DBリンク名を取得
            //DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
            //dbLinkNm = dscProxy.getEastAndWestDbLinkName();
            dbLinkNm = conn.getDbLinkName();
            // III-V1-5-1 修正終了

            // 詳細データ用リスト（他社資産情報データリスト）
            detail = new ArrayList();

            //お客様用監視設備資産管理会社Enの設定状況CDを取得
            int setupCd = getSetteiCd(conn, resMessage);

            //設定状況CDが全設定以外の場合だけ検索処理する
            if (setupCd != SetteiCdConstants.ALL) {

                //通常時
                if (!PublishingUtil.isSvreOpretion()) {
                    dblinkFlg = new Boolean(true);
                }

                //BOにDBリンクを設定
                resMessage.setDbLinkNm(dbLinkNm);

                // 初期情報取得
                // 他社資産情報取得用DAO生成
                SelectSetupOtherCoAsstInfoSetupInfoDAO otherCoAsstInfoSetupInfoDAO
                    = new SelectSetupOtherCoAsstInfoSetupInfoDAO(req.getPersonalUserId());
                // 他社資産情報の取得
                Iterator setupIt = otherCoAsstInfoSetupInfoDAO.select(conn, resMessage).iterator();

                // エンジン解除情報取得用DAO生成
                SelectSetupOtherCoAsstInfoEngInfoDAO otherCoAsstInfoEngInfoDAO
                    = new SelectSetupOtherCoAsstInfoEngInfoDAO(req.getPersonalUserId());
                // エンジン解除情報の取得
                List engList = (List)otherCoAsstInfoEngInfoDAO.select(conn, resMessage);
                Iterator engIt = null;

                // 編集用BOオブジェクト
                SetupOtherCoAsstInfoBO setupData = null;
                SetupOtherCoAsstInfoBO engData = null;

                // 取得した他社資産情報ごとに、エンジン解除情報配列をセットする
                while (setupIt.hasNext()) {
                    ArrayList dataList = new ArrayList();
                    setupData = (SetupOtherCoAsstInfoBO)setupIt.next();
                    engIt = engList.iterator();

                    while (engIt.hasNext()) {
                        engData = (SetupOtherCoAsstInfoBO)engIt.next();

                        if (setupData.getSisnkaiCd() == engData.getSisnkaiCd()) {

                            dataList.add(engData);
                        }
                    }
                    setupData.setEngList(dataList);

                    detail.add(setupData);
                }
            } else {
                //全設定の場合は、リスト内容をクリア
                detail.clear();
            }

            // エンジン解除情報配列をセットした他社資産情報データリストをBOに追加
            resMessage.setDetail(detail);

            //初期情報が取得できない場合、エラー電文を生成
            if (resMessage.getDetail().isEmpty()) {
                if (MHH.isDebug()) {
                    MHH.debug("初期情報が取得できません");
                }
                resMessage.setDialogMessageId("CB13001");
                resMessage.setDialogMessage(MessageHandlerUtil.getMessage("CB13001"));
                resMessage.setProcessResult(ProcessResultConstants.ERROR);
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resMessage);
                throw new EscapeBusinessComponentException();
            }

            //他社資産情報のセット
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resMessage);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 画面間パラメータの端末管理IDをキーにして、お客様用監視設備資産管理会社から設定状況CDを取得します</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param bo ビジネスオブジェクト
     * @return retSetteiCd 取得した設定状況CD
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int getSetteiCd(DBConnection conn, SetupOtherCoAsstInfoBO bo) throws SQLException {

        Iterator result = null;
        int retSetteiCd = 0;

        SelectClause selClause = new SelectClause();
        HintClause hintClause = new HintClause();
        WhereClause where = new WhereClause();

        where.clear();
        hintClause.clear();
        hintClause.setComment(HINT_SEL);

        selClause.setDistinct(true); //重複行を削除する

        // 項目
        selClause.column("A_SETTEI_CD");
        // 検索条件
        where.stringColumn("A_TERM_ID").equal(bo.getSelectedTermId());
        // 処理実行
        //SELECT
        result = SimpleSQLExecuter.select(conn, "E_OK_KAN_SET_SISN", selClause, where, hintClause).iterator();

        while (result.hasNext()) {
            //1件目のデータのみ取得
            HashMap resultMap = (HashMap)result.next();
            retSetteiCd = ((BigDecimal)resultMap.get("A_SETTEI_CD")).intValue();
        }

        if (MHH.isDebug()) {
            MHH.debug("設定状況CD：" + retSetteiCd);
        }

        return retSetteiCd;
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
 * $Log: SetupOtherCoAsstInfoInitBC.java,v $
 * Revision 1.4  2017/06/27 01:09:42  t.tagashira
 * DBLink名取得方法の変更
 *
 */