package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.opestatinfodisp.opestatinfosetup;

import java.sql.SQLException;
import java.util.Iterator;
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
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.UserInfoUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.SetteiCdConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
import jp.co.ntt_f.ops.common.constants.UsKbnConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfosetup.BarcdEquipInfoReqMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.opestatinfodisp.opestatinfosetup.EquipInfoRsltMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;


/**
 * <p>[概 要] バーコード設備情報取得コンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
final class BarcdEquipInfoGetBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BarcdEquipInfoGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "バーコード設備情報取得処理";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "BarcdEquipInfoGetBC";

    /**
     * 画面用のエラーメッセージＩＤ（該当データ無し）です。
     */
    private static final String NODATA_ERROR = "CC04001";


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public BarcdEquipInfoGetBC(BusinessComponentContext context) {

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
            // コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // ＤＢ検索オブジェクトを生成
            EquipInfoSrchBO equipInfoSrchBO = new EquipInfoSrchBO();

            // 要求電文の取得
            BarcdEquipInfoReqMsgBO req = (BarcdEquipInfoReqMsgBO) context
                            .get(ICsMessage.REQUEST_MESSAGE_KEY);

            // 結果電文を生成
            EquipInfoRsltMsgBO rslt = new EquipInfoRsltMsgBO(req);

            String userId = req.getUserId(); // ユーザＩＤ
            String termId = req.getTermId(); // 端末管理ＩＤ
            String[] sotiId = req.getSotiId(); // 監視装置ＩＤ
            int sotiIdCnt = req.getSotiIdCnt(); // 監視装置ＩＤ件数
            int userKbnCd = req.getUserKbnCd(); // ユーザ区分コード
            int[] sitenCd = req.getSitenCd(); // ブロック支店ＣＤ
            int[] eigyoCd = req.getEigyoCd(); // 県域支店ＣＤ
            int[] scCd = req.getScCd(); // サービスセンタＣＤ

            // ログ出力情報格納
            equipInfoSrchBO.setUserId(userId);

            // 結果電文オブジェクトを格納
            equipInfoSrchBO.setRsltMsgBO(rslt);

            // 検索条件格納
            equipInfoSrchBO.setEventFlg(EquipInfoSrchBO.EVENTFGL_BARCODEINFOGET); // バーコード設備情報取得
            equipInfoSrchBO.setTermId(termId);
            equipInfoSrchBO.setSotiId(sotiId);
            equipInfoSrchBO.setSotiIdCnt(sotiIdCnt);
            equipInfoSrchBO.setUserKbnCd(userKbnCd);
            equipInfoSrchBO.setSitenCd(sitenCd);
            equipInfoSrchBO.setEigyoCd(eigyoCd);
            equipInfoSrchBO.setScCd(scCd);
            equipInfoSrchBO.setGenyouFlg(GenyouFlgConstants.FLAG_ON);  // 現用フラグ
            equipInfoSrchBO.setSetteiCd(SetteiCdConstants.ALL);        // 設定状況ＣＤ
            equipInfoSrchBO.setUsKbn(UsKbnConstants.STATE_INFO);       // 運転・試験区分
            equipInfoSrchBO.setSotiIfCd(SotiIfCdConstants.SNMP);       // 設備Ｉ／Ｆ種別

            // ☆お客様用監視設備資産管理会社検索☆
            if (UserInfoUtil.isCustomerUser(equipInfoSrchBO.getUserKbnCd())) {

                // すべての資産管理会社がお客様監視の対象であるかどうかをチェックする。
                if (isCustMonitorEquipAssetsManageCoAll(conn, equipInfoSrchBO)) {
                    equipInfoSrchBO.setAssetsManageCoCond(EquipInfoSrchBO.ASSETSMANAGECO_CONDFLG_ON); // 資産管理会社条件要
                } else {
                    equipInfoSrchBO.setAssetsManageCoCond(EquipInfoSrchBO.ASSETSMANAGECO_CONDFLG_OFF); // 資産管理会社条件不要
                }
            }

            // ☆バーコード設備情報取得処理実行☆
            EquipInfoGetDAO barcdEquipInfoGetDB = new EquipInfoGetDAO(userId);
            List barcdEquipInfoList = (List) barcdEquipInfoGetDB.select(conn, equipInfoSrchBO);

            rslt.setEquipCnt(barcdEquipInfoList.size());  // 件数の格納
            if (barcdEquipInfoList.size() > 0) {
                // リスト型を配列のリスト型にする。
                List[] tmp = (List[]) barcdEquipInfoList.toArray(new List[0]);
                rslt.setEquipInfo(tmp); // 設備情報

                // 取得結果ビルＩＤを検索条件に格納
                equipInfoSrchBO.setBillId(tmp[0].get(12).toString());

            } else {
                // エラー情報を結果電文へ格納
                rslt.setDialogMessageId(NODATA_ERROR);
                rslt.setDialogMessage(MessageHandlerUtil.getMessage(NODATA_ERROR));
                rslt.setProcessResult(ProcessResultConstants.ERROR);
                // 結果電文をコンポーネントコンテキストに格納
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, rslt);
                throw new EscapeBusinessComponentException();
            }

            // ☆ビル情報取得処理実行☆
            BillInfoGetDAO billInfoGetDB = new BillInfoGetDAO(userId);
            List billInfoList = (List) billInfoGetDB.select(conn, equipInfoSrchBO);
            if (billInfoList.size() > 0) {

                // リストの１件目の型はEquipInfoRsltMsgBOです。
                EquipInfoRsltMsgBO tmp = (EquipInfoRsltMsgBO) billInfoList.get(0);

                rslt.setSitenCd(tmp.getSitenCd());               // ブロック支店ＣＤ
                rslt.setSitenNm(tmp.getSitenNm());               // ブロック支店名称
                rslt.setOpcSbtCd(tmp.getOpcSbtCd());             // 東西ＯＰＣ識別ＣＤ
                rslt.setEigyoCd(tmp.getEigyoCd());               // 県域支店ＣＤ
                rslt.setEigyoNm(tmp.getEigyoNm());               // 県域支店名称
                rslt.setScCd(tmp.getScCd());                     // サービスセンタＣＤ
                rslt.setScNm(tmp.getScNm());                     // サービスセンタ名称
                rslt.setSisnkaiCd(tmp.getSisnkaiCd());           // 資産管理会社ＣＤ
                rslt.setSisnkaiNm(tmp.getSisnkaiNm());           // 資産管理会社名称
                rslt.setBillId(tmp.getBillId());                 // ビルＩＤ
                rslt.setBillNm(tmp.getBillNm());                 // ビル名称
                rslt.setBillKNm(tmp.getBillKNm());               // ビル読み仮名
                rslt.setBillRankCd(tmp.getBillRankCd());         // ビルランクＣＤ
                rslt.setBillRankNm(tmp.getBillRankNm());         // コード名称

            } else {
                // エラー情報を結果電文へ格納
                rslt.setDialogMessageId(NODATA_ERROR);
                rslt.setDialogMessage(MessageHandlerUtil.getMessage(NODATA_ERROR));
                rslt.setProcessResult(ProcessResultConstants.ERROR);
                // 結果電文をコンポーネントコンテキストに格納
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, rslt);
                throw new EscapeBusinessComponentException();
            }

            // ☆運転状態情報項目取得処理☆
            OpeStatInfoGetDAO opeStatInfoGetDB = new OpeStatInfoGetDAO(userId);
            List opeStatInfoList = (List) opeStatInfoGetDB.select(conn, equipInfoSrchBO);
            rslt.setOpeStatCnt(opeStatInfoList.size()); // 件数の格納
            if (opeStatInfoList.size() > 0) {

                // リスト型を配列のリスト型にする。
                rslt.setOpeStatInfo((List[]) opeStatInfoList.toArray(new List[0]));
            }

            // ☆設備群リスト情報取得処理☆
            EquipListInfoGetDAO equipListInfoGetDB = new EquipListInfoGetDAO(userId);
            List equipListInfoList = (List) equipListInfoGetDB.select(conn, equipInfoSrchBO);
            rslt.setEquipListCnt(equipListInfoList.size()); // 件数の格納
            if (equipListInfoList.size() > 0) {

                // リスト型を配列のリスト型にする。
                rslt.setEquipListInfo((List[]) equipListInfoList.toArray(new List[0]));
            }

            // ☆設置フロアリスト情報取得処理☆
            FloorListInfoGetDAO floorListInfoGetDB = new FloorListInfoGetDAO(userId);
            List floorListInfoList = (List) floorListInfoGetDB.select(conn, equipInfoSrchBO);
            rslt.setFloorListCnt(floorListInfoList.size());  // 件数の格納
            if (floorListInfoList.size() > 0) {

                // リスト型を配列のリスト型にする。
                rslt.setFloorListInfo((List[]) floorListInfoList.toArray(new List[0]));
            }


            // ☆資産管理会社リスト情報取得処理☆
            SisnkaiListInfoGetDAO sisnkaiListInfoGetDB = new SisnkaiListInfoGetDAO(userId);
            List sisnkaiListInfoList = (List) sisnkaiListInfoGetDB.select(conn, equipInfoSrchBO);
            rslt.setSisnkaiListCnt(sisnkaiListInfoList.size());  // 件数の格納
            if (sisnkaiListInfoList.size() > 0) {
                // リスト型を配列のリスト型にする。
                rslt.setSisnkaiListInfo((List[]) sisnkaiListInfoList.toArray(new List[0]));
            }

            // ＤＢ検索オブジェクトより結果電文を取得
            rslt = equipInfoSrchBO.getRsltMsgBO();

            // 処理ステータスを結果電文へ格納
            rslt.setProcessResult(ProcessResultConstants.NORMAL);

            // 結果電文をコンポーネントコンテキストに格納
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, rslt);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] お客様用監視設備資産管理会社情報に全表示があるか判定します。</p>
     * <p>[詳 細] お客様用監視設備資産管理会社テーブルを検索します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param equipInfoBO 検索条件
     * @return データが存在していたらtrue、していなければfalse
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private boolean isCustMonitorEquipAssetsManageCoAll(DBConnection conn,
                                                       EquipInfoSrchBO equipInfoBO)
                                                                throws SQLException {

        // 検索列
        SelectClause selClause = new SelectClause();

        selClause.column("A_TERM_ID");           // 端末管理ID

        // 検索条件
        WhereClause where = new WhereClause();
        where.stringColumn("A_TERM_ID").equal(equipInfoBO.getTermId()); // 端末管理ID
        where.intColumn("A_SETTEI_CD").equal(SetteiCdConstants.ALL);    // 全表示
        // ヒント句
        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));
        // SQL発行
        Iterator it = SimpleSQLExecuter.select(conn, "E_OK_KAN_SET_SISN", selClause,
                                        where, new OrderByClause(), hint).iterator();

        // １件以上ある場合
        if (it.hasNext()) {

            // 「資産管理会社条件不要」
            return false;

        }

        // 「資産管理会社条件要」
        return true;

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
 * $Log: BarcdEquipInfoGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
