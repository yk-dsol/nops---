package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.setuptarget.setupmonitorareamesrinfocustterm;

import java.math.BigDecimal;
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
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.SisnkaiSbtConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.setuptarget.setupmonitorareamesrinfocustterm.SetupMonitorAreaMesrInfoCustTermBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視区域設定(災対・情報表示・お客様監視)登録チェックビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/12/25 v2_2-20 変更</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 木下 章子
 * @author 小西仁志　v2_2-20変更
 */
public final class SetupMonitorAreaMesrInfoCustTermChkEntBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupMonitorAreaMesrInfoCustTermChkEntBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SETUP_MONITOR_AREA_MUSR_INFO_CUST_TERM_CHK_ENT_BC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupMonitorAreaMesrInfoCustTermChkEntBC.class);

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT = DBUtil.createSelHintComment("SetupMonitorAreaMesrInfoCustTermChkEntBC");

    /**
     * 変更フラグです。
     */
    private boolean changeFlg = false;

    /**
     * 条件カラムです。
     */
    private WhereClause where = new WhereClause();

    /**
     * セレクトカラムです。
     */
    private SelectClause selClause = new SelectClause();

    /**
     * ヒントカラムです。
     */
    private HintClause hintClause = new HintClause();

    /**
     * ORDER BYカラムです。
     */
    private OrderByClause ordClause = new OrderByClause();

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SetupMonitorAreaMesrInfoCustTermChkEntBC(BusinessComponentContext context) {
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
        SetupMonitorAreaMesrInfoCustTermBO resMessage = new SetupMonitorAreaMesrInfoCustTermBO();
        resMessage = (SetupMonitorAreaMesrInfoCustTermBO)req;

        if (MHH.isDebug()) {
            MHH.debug("登録チェック：ＢＣ " + resMessage.toString());
        }

        if (req != null) {
            resMessage.setUserId(req.getUserId());
        }

        // 対象設定用監視設備資産管理会社の差分チェックを行う。
        // 初期ロードを行うか否かのフラグを設定する
        boolean initLoadFlg = checkInitLoad(resMessage, conn);
        resMessage.setInitLoadFlg(initLoadFlg);

        // 対象設定用監視資産管理会社の差分チェックを行う。
        if (!changeFlg) {

            kanSisnDifferenceCheck(resMessage, conn);
         }

        // 対象設定用監視区域設定の差分チェックを行う。
        // 対象設定用監視ビル設定の差分チェックを行う。
        if (!changeFlg) {

            areaBillDifferenceCheck(resMessage, conn);
        }

        if (changeFlg) {

            // 対象設定用確認設備資産管理会社の件数を取得し、確認区域が設定されているかを確認する。
            int count = selectCount(resMessage, conn, "E_TS_KAKU_SET_SISN");
            //件数が取得できた場合、対象設定用確認区域設定登録有無フラグをONにする
            if (count > 0) {
                resMessage.setTsKakuAreaEntryFlg(true);
            }
            // 対象設定用新設中設備監視設定の設定状況ＣＤを取得し、新設中設備が設定されているかを確認する。
            int setteiCd = selectSinSetKan(resMessage, conn);
            resMessage.setSinSetKanFlg(setteiCd);

        }

        //返信用電文のセット
        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resMessage);

    }

    /**
     * <p>[概 要] 指定されたエンティティの登録件数を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo         ビジネスオブジェクト
     * @param conn       コネクション
     * @param entity     エンティティ
     * @return int
     * @throws BusinessComponentException SQLエラー
     */
    private int selectCount(SetupMonitorAreaMesrInfoCustTermBO bo,
                                         DBConnection conn,
                                         String entity)
                                        throws BusinessComponentException {

        int count = 0;
        where.clear();
        hintClause.clear();
        hintClause.setComment(HINT);

        where.stringColumn("A_TERM_ID").equal(bo.getTermId());      //端末管理ID
        where.intColumn("A_USERKBN_CD").equal(bo.getUserKbnCd());   //ユーザ区分CD

        try {
            count = SimpleSQLExecuter.selectCount(conn, entity, where, hintClause);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        //取得件数を返却
        return count;
    }

    /**
     * <p>[概 要] 新設中設定の設定状況ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo         ビジネスオブジェクト
     * @param conn       コネクション
     * @return           設定状況CD
     * @throws BusinessComponentException SQLエラー
     */
    private int selectSinSetKan(SetupMonitorAreaMesrInfoCustTermBO bo,
                                         DBConnection conn)
                                        throws BusinessComponentException {

        where.clear();
        hintClause.clear();
        hintClause.setComment(HINT);
        selClause.clear();
        HashMap data = null;
        int setteiCd = NullValueConstants.INT_NULL;   //戻り値初期化

        selClause.column("A_SETTEI_CD");                            //設定状況CD
        where.stringColumn("A_TERM_ID").equal(bo.getTermId());      //端末管理ID
        where.intColumn("A_USERKBN_CD").equal(bo.getUserKbnCd());   //ユーザ区分CD

        try {
            // 処理実行
            //v2_2-20 変更開始
            //Iterator it
            //    = SimpleSQLExecuter.select(conn, "E_TS_SIN_SET_KAN", selClause, where, hintClause).iterator();
            Iterator it
                = SimpleSQLExecuter.select(conn, "E_TS_SIN_SET_KANS22", selClause, where, hintClause).iterator();
            //v2_2-20 変更終了

            while (it.hasNext()) {
                data = (HashMap)it.next();
                setteiCd = ((BigDecimal)data.get("A_SETTEI_CD")).intValue();
                break;
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        return setteiCd;
    }

    /**
     * <p>[概 要] 全初期ロード対象かチェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param resMessage     ビジネスオブジェクト
     * @param conn   コネクション
     * @return 全初期ロード対象の場合 true、そうでなければ false
     * @throws BusinessComponentException SQLエラー
     */
    private boolean checkInitLoad(SetupMonitorAreaMesrInfoCustTermBO resMessage, DBConnection conn)
    throws BusinessComponentException {

        List entryInfo;
        List clientInfo;

        //対象設定用監視設備資産管理会社を取得する
        entryInfo = selectTsKanSetSisn(resMessage, conn);

        //画面情報の設備資産管理会社情報を取得する
        clientInfo = new ArrayList();
        for (int i = 0; i < resMessage.getEquipdetail().size(); i++) {
            SetupMonitorAreaMesrInfoCustTermBO bo =
                (SetupMonitorAreaMesrInfoCustTermBO)resMessage.getEquipdetail().get(i);
            clientInfo.add(Integer.toString(bo.getSisnkaiCd()));
        }

        if (MHH.isDebug()) {
            MHH.debug("画面情報２：" + clientInfo);
            MHH.debug("サーバ情報２：" + entryInfo);
        }

        // 画面情報とＤＢ情報の件数を比較し、相違があれば全初期ロード対象
        if (entryInfo.size() != clientInfo.size()) {

            if (MHH.isDebug()) {
                MHH.debug("設備資産管理会社差分有（件数）");
            }
            changeFlg = true;
            return true;
        }

        // 件数が同じ場合内容で比較する
        if (differenceCheck(entryInfo, clientInfo)) {
            if (MHH.isDebug()) {
                MHH.debug("設備資産管理会社差分有（内容）");
            }
            changeFlg = true;
            return true;

        }
        return false;
    }

    /**
     * <p>[概 要] エリア～ビル（資産管理会社指定）の差分チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param resMessage     ビジネスオブジェクト
     * @param conn   コネクション
     * @throws BusinessComponentException SQLエラー
     */
    private void kanSisnDifferenceCheck(SetupMonitorAreaMesrInfoCustTermBO resMessage, DBConnection conn)
    throws BusinessComponentException {

        //対象設定用監視資産管理会社を取得する
        List dataList = selectTsKanSisn(resMessage, conn);

        HashMap data;

        // 資産管理会社識別
        int sisnkaiSbt = NullValueConstants.INT_NULL;
        // 設定状況ＣＤ
        int setteiCd = NullValueConstants.INT_NULL;

        if (!dataList.isEmpty()) {
            data = (HashMap)dataList.get(0);
            sisnkaiSbt = ((BigDecimal)data.get("A_SISNKAI_SBT")).intValue();
            setteiCd = ((BigDecimal)data.get("A_SETTEI_CD")).intValue();
        }

        List bildetail = resMessage.getBildetail();

        if (bildetail != null && !bildetail.isEmpty()) {

            //設定状況ＣＤが一致しない場合、
            if (setteiCd != ((SetupMonitorAreaMesrInfoCustTermBO)bildetail.get(0)).getSetteiCd()) {
                changeFlg = true;

                if (MHH.isDebug()) {
                    MHH.debug("設定状況ＣＤ（画面）：" + resMessage.getSetteiCd());
                    MHH.debug("設定状況ＣＤ（ＤＢ）：" + setteiCd);
                    MHH.debug("設定状況ＣＤで変更がありました。");
                }
                return;
            }
        }
        //資産管理会社識別が一致しない場合、
        if (sisnkaiSbt != resMessage.getSisnkaiSbt()) {
            changeFlg = true;

            if (MHH.isDebug()) {
                MHH.debug("資産管理会社識別（画面）：" + resMessage.getSisnkaiSbt());
                MHH.debug("資産管理会社識別（ＤＢ）：" + sisnkaiSbt);
                MHH.debug("資産管理会社識別で変更がありました。");
            }
            return;
        }
        // 資産管理会社識別＝ビル資産または、装置資産以外の場合は、以下の処理は不要
        if (!(sisnkaiSbt == SisnkaiSbtConstants.SISNKAI_BILL
                || sisnkaiSbt == SisnkaiSbtConstants.SISNKAI_SOTI)) {
            return;
        }
        // 資産管理会社の比較
        if (dataList.size() != resMessage.getBildetail().size()) {
            changeFlg = true;

            if (MHH.isDebug()) {
                MHH.debug("資産管理会社（数）（画面）：" + bildetail.size());
                MHH.debug("資産管理会社（数）（ＤＢ）：" + dataList.size());
                MHH.debug("資産管理会社（数）で変更がありました。");
            }
            return;
        }

        List clientInfo = new ArrayList();
        List entryInfo = new ArrayList();
        //資産管理会社識別に変更がない場合
        for (int i = 0; i < bildetail.size(); i++) {
            SetupMonitorAreaMesrInfoCustTermBO bo = new SetupMonitorAreaMesrInfoCustTermBO();
            // 画面情報
            bo = (SetupMonitorAreaMesrInfoCustTermBO)bildetail.get(i);
            clientInfo.add(Integer.toString(bo.getSisnkaiCd()));
            // ＤＢ情報
            data = (HashMap)dataList.get(i);
            entryInfo.add(Integer.toString(((BigDecimal)data.get("A_SISNKAI_CD")).intValue()));
        }

        if (MHH.isDebug()) {
            MHH.debug("画面情報１：" + clientInfo);
            MHH.debug("サーバ情報１：" + entryInfo);
        }
        changeFlg = differenceCheck(entryInfo, clientInfo);

    }

    /**
     * <p>[概 要] エリアビル、ビル(個別指定)設定の差分チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param resMessage     ビジネスオブジェクト
     * @param conn   コネクション
     * @throws BusinessComponentException SQLエラー
     */
    private void areaBillDifferenceCheck(SetupMonitorAreaMesrInfoCustTermBO resMessage, DBConnection conn)
    throws BusinessComponentException {

        //変数初期化
        List entryInfo = null;
        //対象設定用監視設備資産管理会社が変更なしの場合
        if (!changeFlg) {
            //対象設定用監視区域設定を取得する
            entryInfo = selectTsKanAreaOrBill(resMessage, conn, "E_TS_KAN_AREA");

            //差分チェック処理を行う
            changeFlg = areaBilDifferenceCheck(entryInfo, resMessage.getDetail());
        }

        //対象設定用監視区域設定が変更なしの場合
        if (!changeFlg) {
            //対象設定用監視区域設定を取得する
            entryInfo = selectTsKanAreaOrBill(resMessage, conn, "E_TS_KAN_BILL");

            //差分チェック処理を行う
            changeFlg = bilKoDifferenceCheck(entryInfo, resMessage.getBilKodetail());
        }


    }

    /**
     * <p>[概 要] 対象設定用監視資産管理会社の取得を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo     ビジネスオブジェクト
     * @param conn   コネクション
     * @return List
     * @throws BusinessComponentException SQLエラー
     */
    private List selectTsKanSisn(SetupMonitorAreaMesrInfoCustTermBO bo, DBConnection conn)
                throws BusinessComponentException {

        List entryInfo = new ArrayList();
        HashMap data = null;

        selClause.clear();
        where.clear();
        hintClause.clear();
        ordClause.clear();
        hintClause.setComment(HINT);
        // 項目
        selClause.column("A_SISNKAI_CD");                             //資産管理会社CD
        selClause.column("A_SISNKAI_SBT");                            //資産管理会社識別
        selClause.column("A_SETTEI_CD");                              //設定状況ＣＤ

        // 検索条件
        where.stringColumn("A_TERM_ID").equal(bo.getTermId());        //端末管理ID(電文共通ヘッダ)
        where.intColumn("A_USERKBN_CD").equal(bo.getUserKbnCd());     //ユーザ区分CD(電文共通ヘッダ)

        try {
            // 処理実行
            Iterator it
                = SimpleSQLExecuter.select(conn, "E_TS_KAN_SISN", selClause, where, ordClause, hintClause).iterator();

            while (it.hasNext()) {
                data = (HashMap)it.next();
                entryInfo.add(data);
            }

            return entryInfo;
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 対象設定用監視設備資産管理会社の取得を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo     ビジネスオブジェクト
     * @param conn   コネクション
     * @return List
     * @throws BusinessComponentException SQLエラー
     */
    private List selectTsKanSetSisn(SetupMonitorAreaMesrInfoCustTermBO bo, DBConnection conn)
                throws BusinessComponentException {

        List entryInfo = new ArrayList();
        HashMap data = null;

        selClause.clear();
        where.clear();
        hintClause.clear();
        ordClause.clear();
        hintClause.setComment(HINT);
        // 項目
        selClause.column("A_SISNKAI_CD");                             //資産管理会社CD

        // 検索条件
        where.stringColumn("A_TERM_ID").equal(bo.getTermId());        //端末管理ID(電文共通ヘッダ)
        where.intColumn("A_USERKBN_CD").equal(bo.getUserKbnCd());     //ユーザ区分CD(電文共通ヘッダ)

        try {
            // 処理実行
            Iterator it
                = SimpleSQLExecuter.select(
                        conn, "E_TS_KAN_SET_SISN", selClause, where, ordClause, hintClause).iterator();

            while (it.hasNext()) {
                data = (HashMap)it.next();
                entryInfo.add(data.get("A_SISNKAI_CD"));
            }

            return entryInfo;
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 対象設定用監視区域設定の取得を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo     ビジネスオブジェクト
     * @param conn   コネクション
     * @param entity エンティティ
     * @return List
     * @throws BusinessComponentException SQLエラー
     */
    private List selectTsKanAreaOrBill(SetupMonitorAreaMesrInfoCustTermBO bo, DBConnection conn, String entity)
                throws BusinessComponentException {

        List entryInfo = new ArrayList();
        HashMap data = null;

        selClause.clear();
        where.clear();
        hintClause.clear();
        ordClause.clear();
        hintClause.setComment(HINT);
        // 項目
        selClause.column("A_SITEN_CD");      //ブロック支店CD
        selClause.column("A_EIGYO_CD");      //県域支店CD
        selClause.column("A_SC_CD");         //サービスセンタCD
        if (entity.equals("E_TS_KAN_BILL")) {
            selClause.column("A_BILL_ID");   //ビルID
        }
        // 検索条件
        where.stringColumn("A_TERM_ID").equal(bo.getTermId());        //端末管理ID(電文共通ヘッダ)
        where.intColumn("A_USERKBN_CD").equal(bo.getUserKbnCd());     //ユーザ区分CD(電文共通ヘッダ)

        try {
            // 処理実行
            Iterator it
                = SimpleSQLExecuter.select(conn, entity, selClause, where, ordClause, hintClause).iterator();

            while (it.hasNext()) {
                data = (HashMap)it.next();
                SetupMonitorAreaMesrInfoCustTermBO row = new SetupMonitorAreaMesrInfoCustTermBO();
                row.setSitenCd(Integer.parseInt(data.get("A_SITEN_CD").toString()));
                row.setEigyoCd(Integer.parseInt(data.get("A_EIGYO_CD").toString()));
                row.setScCd(Integer.parseInt(data.get("A_SC_CD").toString()));
                if (entity.equals("E_TS_KAN_BILL")) {
                    row.setBillId(data.get("A_BILL_ID").toString());
                }

                entryInfo.add(row);

                if (MHH.isDebug()) {
                    MHH.debug(entryInfo.toString());
                }
            }

            return entryInfo;
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }


    /**
     * <p>[概 要] 差分チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  entryInfo   登録情報
     * @param  clientInfo  画面情報
     * @return boolean 差分があれば、true、なければ、false
     */
     private boolean differenceCheck(List entryInfo, List clientInfo) {

         boolean equalFlg  = false;  //同一のものがあるかどうか確認するフラグ（あればtrue）

         //同じものが有るあるかどうか確認するフラグ（あればtrue）
         for (int i = 0; i < entryInfo.size(); i++) {
             equalFlg = false;
             //同じものが有るあるかどうか確認するフラグ（あればtrue）
             for (int j = 0; j < clientInfo.size(); j++) {

                 if (entryInfo.get(i).toString().equals(clientInfo.get(j).toString())) {
                     equalFlg = true;
                     break;
                 }
             }
             // 差分があれば、true を返す
             if (!equalFlg) {
                 return true;
             }
         }
         return false;
     }

     /**
      * <p>[概 要] エリアビル設定の差分チェックを行います。</p>
      * <p>[詳 細] 特にありません。</p>
      * <p>[備 考] 特にありません。</p>
      * @param  entryInfo   登録情報
      * @param  clientInfo  画面情報
      * @return boolean
      */
      private boolean areaBilDifferenceCheck(List entryInfo, List clientInfo) {

          //フラグを初期化
          boolean changeFlag = false;
          boolean equalFlg  = false;  //同一のものがあるかどうか確認するフラグ（あればtrue）
          SetupMonitorAreaMesrInfoCustTermBO entryBo = new SetupMonitorAreaMesrInfoCustTermBO();
          SetupMonitorAreaMesrInfoCustTermBO clientBo = new SetupMonitorAreaMesrInfoCustTermBO();

          for (int i = 0; i < entryInfo.size(); i++) {
              entryBo = (SetupMonitorAreaMesrInfoCustTermBO)entryInfo.get(i);
              equalFlg  = false;
              for (int j = 0; j < clientInfo.size(); j++) {
                  clientBo = (SetupMonitorAreaMesrInfoCustTermBO)clientInfo.get(j);
                  if (entryBo.getSitenCd() == clientBo.getSitenCd()
                          && entryBo.getEigyoCd() == clientBo.getEigyoCd()
                          && entryBo.getScCd() == clientBo.getScCd()) {
                      equalFlg = true;
                      break;
                  }
              }
              if (!equalFlg) {
                  changeFlag =  true;
              }
          }

          equalFlg  = false;  //同一のものがあるかどうか確認するフラグ（あればtrue）
          for (int i = 0; i < clientInfo.size(); i++) {
              clientBo = (SetupMonitorAreaMesrInfoCustTermBO)clientInfo.get(i);
              equalFlg  = false;
              for (int j = 0; j < entryInfo.size(); j++) {
                  entryBo = (SetupMonitorAreaMesrInfoCustTermBO)entryInfo.get(j);
                  if (entryBo.getSitenCd() == clientBo.getSitenCd()
                          && entryBo.getEigyoCd() == clientBo.getEigyoCd()
                          && entryBo.getScCd() == clientBo.getScCd()) {
                      equalFlg = true;
                      break;
                  }
              }
              if (!equalFlg) {
                  changeFlag = true;
              }
          }

          return changeFlag;

      }
      /**
       * <p>[概 要] ビル(個別指定)設定の差分チェックを行います。</p>
       * <p>[詳 細] 特にありません。</p>
       * <p>[備 考] 特にありません。</p>
       * @param  entryInfo   登録情報
       * @param  clientInfo  画面情報
       * @return boolean
       */
       private boolean bilKoDifferenceCheck(List entryInfo, List clientInfo) {
           //フラグを初期化
           boolean changeFlag = false;
           boolean equalFlg  = false;  //同一のものがあるかどうか確認するフラグ（あればtrue）
           SetupMonitorAreaMesrInfoCustTermBO entryBo = new SetupMonitorAreaMesrInfoCustTermBO();
           SetupMonitorAreaMesrInfoCustTermBO clientBo = new SetupMonitorAreaMesrInfoCustTermBO();

           for (int i = 0; i < entryInfo.size(); i++) {
               entryBo = (SetupMonitorAreaMesrInfoCustTermBO)entryInfo.get(i);
               equalFlg  = false;
               for (int j = 0; j < clientInfo.size(); j++) {
                   clientBo = (SetupMonitorAreaMesrInfoCustTermBO)clientInfo.get(j);
                   if (entryBo.getSitenCd() == clientBo.getSitenCd()
                           && entryBo.getEigyoCd() == clientBo.getEigyoCd()
                           && entryBo.getScCd() == clientBo.getScCd()
                           && entryBo.getBillId().trim().equals(clientBo.getBillId().trim())) {
                       equalFlg = true;
                       break;
                   }
               }
               if (!equalFlg) {
                   changeFlag =  true;
               }
           }

           equalFlg  = false;  //同一のものがあるかどうか確認するフラグ（あればtrue）
           for (int i = 0; i < clientInfo.size(); i++) {
               clientBo = (SetupMonitorAreaMesrInfoCustTermBO)clientInfo.get(i);
               equalFlg  = false;
               for (int j = 0; j < entryInfo.size(); j++) {
                   entryBo = (SetupMonitorAreaMesrInfoCustTermBO)entryInfo.get(j);
                   if (entryBo.getSitenCd() == clientBo.getSitenCd()
                           && entryBo.getEigyoCd() == clientBo.getEigyoCd()
                           && entryBo.getScCd() == clientBo.getScCd()
                           && entryBo.getBillId().trim().equals(clientBo.getBillId().trim())) {
                       equalFlg = true;
                       break;
                   }
               }
               if (!equalFlg) {
                   changeFlag = true;
               }
           }

           return changeFlag;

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
 * $Log: SetupMonitorAreaMesrInfoCustTermChkEntBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
