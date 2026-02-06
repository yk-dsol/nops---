package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupmonitorareacustterm;

import java.sql.SQLException;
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
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupmonitorareacustterm.SetupMonitorAreaCustTermBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視区域設定(お客様端末)画面初期表示情報取得ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/06/27 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.8 $</p>
 * @author 木下 章子
 * @author 2017/06/27 田頭 翼 III-V1-5-1 変更
 */
public final class SetupMonitorAreaCustTermInitBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupMonitorAreaCustTermInitBC.java,v 1.8 2017/06/28 04:16:10 t.tagashira Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SETUP_MONITOR_AREA_CUST_TERM_INIT_BC";

    /**
     * 検索結果が０件だったときのに出力する画面用のメッセージ ID です。
     */
    private static final String C_HIT0_ERROR = "CB12001";

    /**
     * 東ＯＰＣありフラグです。
     */
    private boolean eastOpcFlag = false;

    /**
     * 西ＯＰＣありフラグです。
     */
    private boolean westOpcFlag = false;

    /**
     * 東西ＯＰＣ識別が以外フラグです。
     */
    private boolean exceptOpcFlag = false;

    /**
     * 条件カラムです。
     */
    private WhereClause where = new WhereClause();

    /**
     * セレクトカラムです。
     */
    private SelectClause selClause = new SelectClause();

    /**
     * ヒント句  です。
     */
    private String hintComment = DBUtil.createSelHintComment("SetupMonitorAreaCustTermInitBC");

    /**
     * ヒントカラムです。
     */
    private HintClause hintClause = new HintClause();

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupMonitorAreaCustTermInitBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SetupMonitorAreaCustTermInitBC(BusinessComponentContext context) {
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

        // コネクションの取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        AbstractCsMessage req = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // 電文返信用BOの作成
        SetupMonitorAreaCustTermBO resMessage = (SetupMonitorAreaCustTermBO)req;

        try {
            if (MHH.isDebug()) {
                MHH.debug("初期処理：ＢＣ" + resMessage.toString());
            }

            // III-V1-5-1 修正開始
            //DBリンク名称を取得
            //DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
            //resMessage.setDbLinkNm(dscProxy.getEastAndWestDbLinkName());
            resMessage.setDbLinkNm(conn.getDbLinkName());

            //ブロック支店情報(エリアコンボボックス)を取得処理
            SelectSetupMonitorAreaCustTermSitenDAO sitenDao
                 = new SelectSetupMonitorAreaCustTermSitenDAO(req.getPersonalUserId());
            //ブロック支店情報のセット
            resMessage.setAreaComboboxDetail((List)sitenDao.select(conn, resMessage));

            if (resMessage.getAreaComboboxDetail().isEmpty()) {
                //ブロック支店が１件も取得できなかった場合
                resMessage.setDialogMessageId(C_HIT0_ERROR);
                resMessage.setDialogMessage(MessageHandlerUtil.getMessage(C_HIT0_ERROR));
                resMessage.setProcessResult(ProcessResultConstants.ERROR);
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resMessage);
                throw new EscapeBusinessComponentException();
            }

            // III-V1-5-1 削除開始
            ////激甚時の場合、自サーバのビルでエリア～ビルスプレッド情報取得処理
            //if (PublishingUtil.isSvreOpretion()) {
            //    //エリア～ビルスプレッド情報取得処理
            //    SelectSetupMonitorAreaCustTermOkanDAO okanDao
            //        = new SelectSetupMonitorAreaCustTermOkanDAO(req.getPersonalUserId());
            //    //パターン詳細情報のセット
            //    resMessage.setDetail((List)okanDao.select(conn, resMessage));
            //
            ////通常時の場合、自サーバのビルと対向センタのビルでエリア～ビルスプレッド情報取得処理
            //} else {
            // III-V1-5-1 削除終了
            //東西センタのどちらからデータを取得するかフラグを取得
            resMessage.setReferEastWestFlag(getSelectEatherEntityFlag(conn, req.getPersonalUserId(), resMessage));

            //エリア～ビルスプレッド情報取得処理
            SelectSetupMonitorAreaCustTermOkanNmlDAO okanDao
                = new SelectSetupMonitorAreaCustTermOkanNmlDAO(req.getPersonalUserId());
            //パターン詳細情報のセット
            resMessage.setDetail((List)okanDao.select(conn, resMessage));
            // III-V1-5-1 削除行
            //}

            //設定ＣＤを取得する。
            resMessage.setSetteiCd(getSetteiCd(conn, resMessage));

            //ビル設定情報取得
            SelectSetupMonitorAreaCustTermBilDAO bilDao
                 = new SelectSetupMonitorAreaCustTermBilDAO(req.getPersonalUserId());
            //ビル設定情報のセット
            resMessage.setBildetail((List)bilDao.select(conn, resMessage));
            //詳細が0件の場合、エラー
            if (resMessage.getBildetail().isEmpty()) {
                //エラー電文
                resMessage.setDialogMessageId(C_HIT0_ERROR);
                resMessage.setDialogMessage(MessageHandlerUtil.getMessage(C_HIT0_ERROR));
                resMessage.setProcessResult(ProcessResultConstants.ERROR);
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resMessage);
                throw new EscapeBusinessComponentException();
            }

            //設備設定情報取得
            SelectSetupMonitorAreaCustTermEquipDAO equipDao
                 = new SelectSetupMonitorAreaCustTermEquipDAO(req.getPersonalUserId());
            //設備設定情報のセット
            resMessage.setEquipdetail((List)equipDao.select(conn, resMessage));
            //詳細が0件の場合、エラー
            if (resMessage.getEquipdetail().isEmpty()) {
                //エラー電文
                resMessage.setDialogMessageId(C_HIT0_ERROR);
                resMessage.setDialogMessage(MessageHandlerUtil.getMessage(C_HIT0_ERROR));
                resMessage.setProcessResult(ProcessResultConstants.ERROR);
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resMessage);
                throw new EscapeBusinessComponentException();
            }

            //警報種別設定情報取得処理を行います。
            SelectSetupMonitorAreaCustTermKnskkDAO ksbtDao
                 = new SelectSetupMonitorAreaCustTermKnskkDAO(req.getPersonalUserId());
            //警報種別情報のセット
            resMessage.setKeihousbtDetail((List)ksbtDao.select(conn, resMessage));

            //端子種別設定情報取得処理を行います。
            SelectSetupMonitorAreaCustTermKnstsDAO tsbtDao
                 = new SelectSetupMonitorAreaCustTermKnstsDAO(req.getPersonalUserId());
            //端子種別情報のセット
            resMessage.setTikitaisisbtDetail((List)tsbtDao.select(conn, resMessage));

            if (MHH.isDebug()) {
                MHH.debug("初期処理：応答電文" + resMessage.toString());
            }

            //返信用電文のセット
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resMessage);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 東西どちらのエンティティを参照するか判断するフラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn     コネクション
     * @param userId   ユーザＩＤ
     * @param bo       ビジネスオブジェクト
     * @return 東西参照フラグ 0:全国  1:東日本  2:西日本
     * @throws SQLException SQLエラー
     */
    public int getSelectEatherEntityFlag(DBConnection conn, String userId, SetupMonitorAreaCustTermBO bo)
                              throws SQLException {

        //東西参照フラグ
        int referEastWestFlag = 0;

        //エリア～ビルスプレッドで表示するデータの持つ東西ＯＰＣ識別ＣＤを取得
        SelectSetupMonitorAreaCustTermOpcOkanDAO opcOkanDao
        = new SelectSetupMonitorAreaCustTermOpcOkanDAO(userId);
        List opcSbtList = (List)opcOkanDao.select(conn, bo);

        for (int i = 0; i < opcSbtList.size(); i++) {
            SetupMonitorAreaCustTermBO opcSbtBo = (SetupMonitorAreaCustTermBO)opcSbtList.get(i);

            if (opcSbtBo.getOpcSbtCd() == OpsSbtCdConstants.EAST) {
                eastOpcFlag = true;   //東OPCフラグ
            } else if (opcSbtBo.getOpcSbtCd() == OpsSbtCdConstants.WEST) {
                westOpcFlag = true;   //西OPCフラグ
            }
        }

        //東西どちらのＤＢを参照するのか判定
        if (eastOpcFlag && westOpcFlag) {          //東西両方のデータを参照する場合
            dblinkFlg = new Boolean(true);  //DBリンクフラグを立てる
            referEastWestFlag = 0;
        } else if (eastOpcFlag && !westOpcFlag
                || !eastOpcFlag && westOpcFlag) {  //片側のみ参照する場合

            //自サーバのみ参照する場合
            if ((bo.getOpcSbtCd() == OpsSbtCdConstants.EAST && eastOpcFlag)
                    || (bo.getOpcSbtCd() == OpsSbtCdConstants.WEST && westOpcFlag)) {
                referEastWestFlag = 1;  //フラグを「自センタ参照」にセットする
            } else {
                dblinkFlg = new Boolean(true);  //DBリンクフラグを立てる
                referEastWestFlag = 2;  //フラグを「対向センタ参照」にセットする
            }

        }

        return referEastWestFlag;
    }

    /**
     * <p>[概 要] お客様用監視資産管理会社の設定ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn     コネクション
     * @param bo       ビジネスオブジェクト
     * @return 東西参照フラグ 0:全国  1:東日本  2:西日本
     * @throws BusinessComponentException SQLエラー
     */
    public int getSetteiCd(DBConnection conn, SetupMonitorAreaCustTermBO bo)
        throws BusinessComponentException {

        int setteiCd = 0;
        where.clear();
        selClause.clear();
        hintClause.clear();

        hintClause.setComment(hintComment);
        selClause.column("A_SETTEI_CD");
        where.stringColumn("A_TERM_ID").equal(bo.getTermManageId());               //端末管理ID

        try { // 処理実行
            Iterator it
            = SimpleSQLExecuter.select(conn, "E_OK_BILL_SISN", selClause, where, hintClause).iterator();

            if (it.hasNext()) {
                setteiCd = Integer.parseInt(((HashMap)it.next()).get("A_SETTEI_CD").toString());
            }
            return setteiCd;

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
}

/*
 * $Log: SetupMonitorAreaCustTermInitBC.java,v $
 * Revision 1.8  2017/06/28 04:16:10  t.tagashira
 * 製造レビュー＿コメント票（様式）V4 - DBLinkを2つにする対応.xls No12の対応
 *
 */
