package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.setuptarget.setupmonitorareamesrinfocustterm;

import java.sql.SQLException;
import java.util.ArrayList;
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
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.setuptarget.setupmonitorareamesrinfocustterm.SetupMonitorAreaMesrInfoCustTermBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視区域設定(災対・情報表示・お客様監視)画面コンボボックス情報取得ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 木下 章子
 */
public final class SetupMonitorAreaMesrInfoCustTermTkeCmbBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupMonitorAreaMesrInfoCustTermTkeCmbBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SETUP_MONITOR_AREA_MUSR_INFO_CUST_TERM_TKE_CMB_BC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupMonitorAreaMesrInfoCustTermTkeCmbBC.class);

    /**
     * 県域支店CDです。
     */
    private int eigyoCd = 0;

    /**
     * サービスセンタCDです。
     */
    private int scCd = 0;

    /**
     * 県域コンボボックスリストです。
     */
    private List eigyoList = null;

    /**
     * SCコンボボックスリストです。
     */
    private List scList = null;

    /**
     * 条件カラムです。
     */
    WhereClause where = new WhereClause();

    /**
     * ヒントカラムです。
     */
    HintClause hintClause = new HintClause();

    /**
     * セレクトカラムです。
     */
    SelectClause selClause = new SelectClause();

    /**
     * ORDER BYカラムです。
     */
    OrderByClause ordClause = new OrderByClause();

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT = DBUtil.createSelHintComment("SetupMonitorAreaMesrInfoCustTermTkeCmbBC");

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SetupMonitorAreaMesrInfoCustTermTkeCmbBC(BusinessComponentContext context) {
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

        // コネクションの取得
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        AbstractCsMessage req = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // 電文返信用BOの作成
        SetupMonitorAreaMesrInfoCustTermBO resMessage = new SetupMonitorAreaMesrInfoCustTermBO();
        resMessage = (SetupMonitorAreaMesrInfoCustTermBO)req;

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + resMessage.toString());
        }

        if (req != null) {
            resMessage.setUserId(req.getUserId());
        }

        //監視区域が全国の場合、
        if (resMessage.isAllAreasClientFlg()) {
            //県域コンボボックス情報取得処理
            if (resMessage.getCmbFlg() == SetteiCdConstants.REGION) {
                eigyoList = new ArrayList();
                eigyoCd = 0;
                getEigyoComboboxInfo(resMessage, conn);
            //サービスセンタコンボボックス情報取得処理
            } else {
                scList = new ArrayList();
                scCd = 0;
                getScComboboxInfo(resMessage, conn);
            }

        //監視区域が全国以外(基本監視区域を持つ)の場合
        } else {
            //県域コンボボックス情報取得処理
            if (resMessage.getCmbFlg() == SetteiCdConstants.REGION) {
                getKihonEigyoComboboxInfo(resMessage, conn);
            } else {
                //サービスセンタコンボボックス情報取得処理
                getKihonScComboboxInfo(resMessage, conn);
            }
        }

        //コンボボックス情報セット処理
        if (resMessage.getCmbFlg() == SetteiCdConstants.REGION) {
            //取得した県域情報を県域コンボボックス詳細リストにセットする
            resMessage.setEigyoComboboxDetail(eigyoList);

        } else if (resMessage.getCmbFlg() == SetteiCdConstants.SC) {
            //取得したサービスセンタ情報をサービスセンタコンボボックス詳細リストにセットする
            resMessage.setScComboboxDetail(scList);
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "コンボボックス種別:" + resMessage.getCmbFlg() + "応答電文" +  resMessage.toString());
        }

        //返信用電文のセット
        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resMessage);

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
     * <p>[概 要] 県域コンボボックス情報を取得する処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo         ビジネスオブジェクト
     * @param conn       コネクション
     * @throws BusinessComponentException SQLエラー
     */
    private void getEigyoComboboxInfo(SetupMonitorAreaMesrInfoCustTermBO bo,
                                        DBConnection conn)
                                        throws BusinessComponentException {

        int count = 0;
        selClause.clear();
        where.clear();
        hintClause.clear();
        hintClause.setComment(HINT);
        ordClause.clear();
        HashMap data = null;

        try {
            data = null;
            // 項目
            selClause.column("A_EIGYO_CD");
            selClause.column("A_EIGYO_NM");
            // 検索条件
            where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);
            where.intColumn("A_SITEN_CD").equal(bo.getSitenCd());
            //県域支店CDが0以外の場合、
            if (eigyoCd != 0) {
                where.intColumn("A_EIGYO_CD").equal(eigyoCd);
            }

            // ソート順
            ordClause.column("A_EIGYO_CD").asc();
            // 処理実行
            Iterator it
               = SimpleSQLExecuter.select(conn, "E_EIGYO", selClause, where, ordClause, hintClause).iterator();
            count = 0;
            while (it.hasNext()) {
                SetupMonitorAreaMesrInfoCustTermBO eigyoBo = new SetupMonitorAreaMesrInfoCustTermBO();
                data = (HashMap)it.next();
                eigyoBo.setEigyoCd(Integer.parseInt(data.get("A_EIGYO_CD").toString()));
                eigyoBo.setEigyoNm(data.get("A_EIGYO_NM").toString());
                eigyoList.add(eigyoBo);
                count++;

                if (MHH.isDebug()) {
                    MHH.debug("県域コンボボックス情報" + count + "  " +  bo.getEigyoNm());
                }
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }


    /**
     * <p>[概 要] サービスセンタコンボボックス情報を取得する処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo        ビジネスオブジェクト
     * @param conn      コネクション
     * @throws BusinessComponentException SQLエラー
     */
    private void getScComboboxInfo(SetupMonitorAreaMesrInfoCustTermBO bo,
                                     DBConnection conn)
                                     throws BusinessComponentException {
        int count = 0;
        selClause.clear();
        where.clear();
        hintClause.clear();
        ordClause.clear();
        hintClause.setComment(HINT);
        HashMap data = null;

        try {
            data = null;
            // 項目
            selClause.clear();
            where.clear();
            hintClause.clear();
            hintClause.setComment(HINT);
            data = null;
            // 項目
            selClause.column("A_SC_CD");
            selClause.column("A_SC_NM");
            // 検索条件
            where.intColumn("A_EIGYO_CD").equal(bo.getEigyoCd());     //県域支店CD
            where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);                 //現用フラグ(1)
            //ユーザEnのサービスセンタCDが0の場合、
            if (scCd != 0) {
                where.intColumn("A_SC_CD").equal(scCd);               //サービスセンタCD(ユーザEn)
            }

            // ソート順
            ordClause.column("A_SC_CD").asc();
            // 処理実行
            Iterator it
               = SimpleSQLExecuter.select(conn, "E_SC", selClause, where, ordClause, hintClause).iterator();
            count = 0;
            while (it.hasNext()) {
                SetupMonitorAreaMesrInfoCustTermBO scBo = new SetupMonitorAreaMesrInfoCustTermBO();
                data = (HashMap)it.next();
                scBo.setScCd(Integer.parseInt(data.get("A_SC_CD").toString()));
                scBo.setScNm(data.get("A_SC_NM").toString());
                scList.add(scBo);
                count++;

                if (MHH.isDebug()) {
                    MHH.debug("サービスセンタコンボボックス情報" + count + "  " +  bo.getScNm());
                }

            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }
    /**
     * <p>[概 要] 基本監視区域の県域コンボボックス情報を取得する処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo         ビジネスオブジェクト
     * @param conn       コネクション
     * @throws BusinessComponentException SQLエラー
     */
    private void getKihonEigyoComboboxInfo(SetupMonitorAreaMesrInfoCustTermBO bo,
                                        DBConnection conn)
                                        throws BusinessComponentException {

        //ユーザ情報取得処理
        selClause.clear();
        where.clear();
        hintClause.clear();
        hintClause.setComment(HINT);
        ordClause.clear();
        HashMap data = null;
        // 項目
        selClause.setDistinct(true);
        selClause.column("A_EIGYO_CD");
        // 検索条件
        where.stringColumn("A_TERM_ID").equal(bo.getTermId());     //自端末の端末管理ID
        where.intColumn("A_USERKBN_CD").equal(bo.getUserKbnCd());  //自端末のユーザ区分CD
        where.intColumn("A_SITEN_CD").equal(bo.getSitenCd());      //コンボボックスのブロック支店CD
        // ソート順
        ordClause.column("A_EIGYO_CD").asc();
        try {
            // 処理実行
            Iterator it
               = SimpleSQLExecuter.select(conn, "E_USER", selClause, where, ordClause, hintClause).iterator();

            //県域支店リストを初期化
            eigyoList = new ArrayList();

            //ユーザEnよりCDを取得
            while (it.hasNext()) {
                data = (HashMap)it.next();
                eigyoCd = Integer.parseInt(data.get("A_EIGYO_CD").toString());  //県域支店CD

                //県域コンボボックス情報取得処理
                getEigyoComboboxInfo(bo, conn);
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

    }
    /**
     * <p>[概 要] 基本監視区域の県域コンボボックス情報を取得する処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo         ビジネスオブジェクト
     * @param conn       コネクション
     * @throws BusinessComponentException SQLエラー
     */
    private void getKihonScComboboxInfo(SetupMonitorAreaMesrInfoCustTermBO bo,
                                        DBConnection conn)
                                        throws BusinessComponentException {

        //ユーザ情報取得処理
        selClause.clear();
        where.clear();
        hintClause.clear();
        hintClause.setComment(HINT);
        ordClause.clear();
        HashMap data = null;
        // 項目
        selClause.column("A_SC_CD");
        // 検索条件
        where.stringColumn("A_TERM_ID").equal(bo.getTermId());     //自端末の端末管理ID
        where.intColumn("A_USERKBN_CD").equal(bo.getUserKbnCd());  //自端末のユーザ区分CD
        where.intColumn("A_SITEN_CD").equal(bo.getSitenCd());      //コンボボックスのブロック支店CD
        // ソート順
        ordClause.column("A_SC_CD").asc();
        try {
            // 処理実行
            Iterator it
               = SimpleSQLExecuter.select(conn, "E_USER", selClause, where, ordClause, hintClause).iterator();

            //サービスセンタリストを初期化
            scList = new ArrayList();

            //ユーザEnよりCDを取得
            while (it.hasNext()) {
                data = (HashMap)it.next();
                scCd    = Integer.parseInt(data.get("A_SC_CD").toString());     //サービスセンタCD

                //サービスセンタコンボボックス情報取得処理
                getScComboboxInfo(bo, conn);
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

    }
}

/*
 * $Log: SetupMonitorAreaMesrInfoCustTermTkeCmbBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
