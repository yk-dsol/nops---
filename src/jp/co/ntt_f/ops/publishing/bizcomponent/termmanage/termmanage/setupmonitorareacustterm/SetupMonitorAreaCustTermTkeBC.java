package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupmonitorareacustterm;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupmonitorareacustterm.SetupMonitorAreaCustTermBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import java.util.List;
import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;

/**
 * <p>[概 要] 監視区域設定(お客様端末)画面コンボボックス情報取得ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2017/06/27 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.6 $</p>
 * @author 木下 章子
 * @author 2017/06/27 田頭 翼 III-V1-5-1 変更
 */
public final class SetupMonitorAreaCustTermTkeBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupMonitorAreaCustTermTkeBC.java,v 1.6 2017/06/28 04:16:51 t.tagashira Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SETUP_MONITOR_AREA_CUST_TERM_TKE_BC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupMonitorAreaCustTermTkeBC.class);

    /**
     * ヒント句 (INSERT) です。
     */
    private String hintComment = DBUtil.createUpdHintComment("SetupMonitorAreaCustTermTkeBC");

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SetupMonitorAreaCustTermTkeBC(BusinessComponentContext context) {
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
                    MHH.debug(FUNCTION_NAME + resMessage.toString());
                }
                SelectClause selClause = new SelectClause();
                WhereClause where = new WhereClause();
                OrderByClause ordClause = new OrderByClause();
                HintClause hintClause = new HintClause();

                //県域コンボボックス情報取得処理
                if (resMessage.getCmbFlg() == SetteiCdConstants.REGION) {
                    selClause.clear();
                    where.clear();
                    hintClause.clear();
                    hintClause.setComment(hintComment);
                    HashMap data = null;
                    // 項目
                    selClause.column("A_EIGYO_CD");
                    selClause.column("A_EIGYO_NM");
                    // 検索条件
                    where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);
                    where.intColumn("A_SITEN_CD").equal(resMessage.getSitenCd());
                    // ソート順
                    ordClause.column("A_EIGYO_CD").asc();
                    // 処理実行
                    Iterator it
                       = SimpleSQLExecuter.select(conn, "E_EIGYO", selClause, where, ordClause, hintClause).iterator();
                    List eigyoList = new ArrayList();
                    while (it.hasNext()) {
                        SetupMonitorAreaCustTermBO eigyoBo = new SetupMonitorAreaCustTermBO();
                        data = (HashMap)it.next();
                        eigyoBo.setEigyoCd(Integer.parseInt(data.get("A_EIGYO_CD").toString()));
                        eigyoBo.setEigyoNm(data.get("A_EIGYO_NM").toString());
                        eigyoList.add(eigyoBo);
                    }
                    //取得した県域情報を県域コンボボックス詳細リストにセットする
                    resMessage.setEigyoComboboxDetail(eigyoList);

                //サービスセンタコンボボックス情報取得処理
                } else if (resMessage.getCmbFlg() == SetteiCdConstants.SC) {
                    selClause.clear();
                    where.clear();
                    hintClause.clear();
                    hintClause.setComment(hintComment);
                    HashMap data = null;
                    // 項目
                    selClause.column("A_SC_CD");
                    selClause.column("A_SC_NM");
                    // 検索条件
                    where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);
                    where.intColumn("A_EIGYO_CD").equal(resMessage.getEigyoCd());
                    // ソート順
                    ordClause.column("A_SC_CD").asc();
                    // 処理実行
                    Iterator it
                       = SimpleSQLExecuter.select(conn, "E_SC", selClause, where, ordClause, hintClause).iterator();
                    List scList = new ArrayList();
                    while (it.hasNext()) {
                        SetupMonitorAreaCustTermBO scBo = new SetupMonitorAreaCustTermBO();
                        data = (HashMap)it.next();
                        scBo.setScCd(Integer.parseInt(data.get("A_SC_CD").toString()));
                        scBo.setScNm(data.get("A_SC_NM").toString());
                        scList.add(scBo);
                    }
                    //取得したサービスセンタ情報をサービスセンタコンボボックス詳細リストにセットする
                    resMessage.setScComboboxDetail(scList);

                //ビルコンボボックス情報取得処理
                } else if (resMessage.getCmbFlg() == SetteiCdConstants.BUILDING) {

                    // III-V1-5-1 削除開始
                    ////激甚時には自サーバーよりビル情報を取得
                    //if (PublishingUtil.isSvreOpretion()) {
                    //    //ビル設定情報取得
                    //    SelectSetupMonitorAreaCustTermBilCmbDAO bilDao
                    //         = new SelectSetupMonitorAreaCustTermBilCmbDAO(req.getPersonalUserId());
                    //    //ビル設定情報のセット
                    //    resMessage.setBilComboboxDetail((List)bilDao.select(conn, resMessage));
                    //} else {
                    // III-V1-5-1 削除開始
                    //東西どちらのセンタより情報を取得するか決定する。
                    SelectSetupMonitorAreaCustTermOpcBilCmbDAO opcBilCmbDAO
                      = new  SelectSetupMonitorAreaCustTermOpcBilCmbDAO(req.getPersonalUserId());
                    List opcBilCmbList = (List)opcBilCmbDAO.select(conn, resMessage);
                    SetupMonitorAreaCustTermBO opcBilCmbBo = (SetupMonitorAreaCustTermBO)opcBilCmbList.get(0);

                    //DBリンク名称を取得
                    if (opcBilCmbBo.getOpcSbtCd() == resMessage.getOpcSbtCd()) {
                        //設定情報が自センタの場合
                        resMessage.setDbLinkNm("");
                    } else {
                        //DBLINKフラグを立てる
                        dblinkFlg = new Boolean(true);
                        //設定情報が対向センタの場合
                        //DBリンク名称を取得
                        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
                        // III-V1-5-1 修正行
                        //resMessage.setDbLinkNm("@" + dscProxy.getEastAndWestDbLinkName());
                        resMessage.setDbLinkNm("@" + dscProxy.getDbLinkName(resMessage.getOpcSbtCd()));
                    }

                    //ビル設定情報取得
                    SelectSetupMonitorAreaCustTermBilCmbNmlDAO bilDao
                         = new SelectSetupMonitorAreaCustTermBilCmbNmlDAO(req.getPersonalUserId());
                    //ビル設定情報のセット
                    resMessage.setBilComboboxDetail((List)bilDao.select(conn, resMessage));
                    // III-V1-5-1 削除行
                    //}
                }

                if (MHH.isDebug()) {
                    MHH.debug(FUNCTION_NAME + "コンボボックス種別:" + resMessage.getCmbFlg() + "応答電文" +  resMessage.toString());
                }

                //返信用電文のセット
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resMessage);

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
 * $Log: SetupMonitorAreaCustTermTkeBC.java,v $
 * Revision 1.6  2017/06/28 04:16:51  t.tagashira
 * 製造レビュー＿コメント票（様式）V4 - DBLinkを2つにする対応.xls No13の対応
 *
 */
