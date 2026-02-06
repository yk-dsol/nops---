package jp.co.ntt_f.ops.operation.bizcomponent.support.common.equipmonitorequipjudge;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.TaiouSotiSbtCdConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 設備監視側装置判定を行います。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 */
public final class SComEquipMonitorEquipJudgeBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComEquipMonitorEquipJudgeBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "設備監視側装置判定";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "SComEquipMonitorEquipJudgeBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PG_NAME);

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SComEquipMonitorEquipJudgeBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SComEquipMonitorEquipJudgeBC() {
    }

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SComEquipMonitorEquipJudgeBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 設備監視側装置判定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 設備監視側装置判定処理に失敗した場合
     * @throws EscapeBusinessComponentException 設備監視側装置判定処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        try {

            // パラメータ取得
            SComEquipMonitorEquipJudgeBO paramBo =
                (SComEquipMonitorEquipJudgeBO) context.get(SComEquipMonitorEquipJudgeBO.PARAM_KEY);

            if (MHH.isDebug()) {
                MHH.debug("設備監視側装置判定処理を開始します。");
                MHH.debug("設備監視側装置判定パラメータ：" + paramBo.toString());
            }

            // DBコネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 監視装置IDのリストを取得
            List sotiIdList = paramBo.getSotiIdList();

            // 返却用監視装置IDのリスト
            List resSotiIdList = new ArrayList();

            // 対応装置種別CDのリスト
            List taiouSotisbtCdList = new ArrayList();

            // 設備IDのリスト
            List setubiIdList = new ArrayList();

            // 監視装置IDのリストが1000件以下の場合
            if (sotiIdList.size() <= 1000) {

                equipJudge(conn, sotiIdList, resSotiIdList, taiouSotisbtCdList, setubiIdList, paramBo);

            // 1000件より多い場合
            } else {

                // 監視装置IDの分割用リスト
                List bunkatuList = new ArrayList();

                int counter = 0;
                while (counter + 1000 < sotiIdList.size()) {

                    bunkatuList = new ArrayList(sotiIdList.subList(counter, counter + 1000));

                    equipJudge(conn, bunkatuList, resSotiIdList, taiouSotisbtCdList, setubiIdList, paramBo);

                    counter = counter + 1000;

                }

                bunkatuList = sotiIdList.subList(counter, sotiIdList.size());
                equipJudge(conn, bunkatuList, resSotiIdList, taiouSotisbtCdList, setubiIdList, paramBo);
            }

            // 結果をパラメータに設定する
            paramBo.setTaiouSotisbtCdList(taiouSotisbtCdList);
            paramBo.setSetubiIdList(setubiIdList);
            paramBo.setSotiIdList(resSotiIdList);

            if (MHH.isDebug()) {
                MHH.debug("設備監視側装置判定処理結果：" + paramBo.toString());
            }

            context.put(SComEquipMonitorEquipJudgeBO.PARAM_KEY, paramBo);

            // 処理終了
            return;



        } catch (SQLException e) {
            // データベースアクセスエラー
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 監視装置の種別を判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param sotiIdList 監視装置IDのリスト
     * @param resSotiIdList 返却用監視装置IDのリスト
     * @param taiouSotisbtCdList 対応装置種別CDのリスト
     * @param setubiIdList 設備IDのリスト
     * @param paramBo 設備監視側装置判定パラメータ
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void equipJudge(DBConnection conn, List sotiIdList, List resSotiIdList,
            List taiouSotisbtCdList, List setubiIdList, SComEquipMonitorEquipJudgeBO paramBo) throws SQLException  {

        // 監視装置テーブルからデータを取得する
        Iterator sotiIdIt = getSoti(conn, sotiIdList);
        Map sotiIdMap = null;
        Collection sotiIdCol = new ArrayList();
        // 監視装置テーブルにデータが存在した場合
        // 監視装置テーブルに存在するデータをCollectionに入れる
        while (sotiIdIt.hasNext()) {
            sotiIdMap = (HashMap) sotiIdIt.next();
            String sotiId = StringUtil.rtrim(sotiIdMap.get("A_SOTI_ID").toString());
            sotiIdCol.add(sotiId);
        }
        // 監視装置Collectionに設定があれば
        // 対応装置種別CDに"1"を入れて、設備IDをNULLにする。
        if (!sotiIdCol.isEmpty()) {


            // 監視装置Tblに存在する監視装置の数分、対応装置種別CDと設備IDをセットする
            for (int i = resSotiIdList.size(); i < resSotiIdList.size() + sotiIdCol.size(); i++) {
                taiouSotisbtCdList.add(i, new Integer(TaiouSotiSbtCdConstants.E_SOTI));
                setubiIdList.add(i, null);
            }
            // 返却パラメータに値をセットする。
            resSotiIdList.addAll(sotiIdCol);
            // 監視装置IDリストから今回取得した監視装置IDを削除する。
            sotiIdList.removeAll(sotiIdCol);
        }

        // 監視装置IDリストの件数が0になったら処理を終了する。
        if (sotiIdList.size() == 0) {
            return;
        }


        // センタ接続装置テーブルからデータを取得
        Iterator centerIt = getCenter(conn, sotiIdList);
        Map centerMap = null;
        Collection centerCol = new ArrayList();
        Collection centerSetubiCol = new ArrayList();
        // センタ接続装置テーブルにデータが存在した場合
        // センタ接続装置テーブルに存在するデータをCollectionに入れる
        while (centerIt.hasNext()) {
            centerMap = (HashMap) centerIt.next();
            String centerDivId = StringUtil.rtrim(centerMap.get("A_CENTER_DIV_ID").toString());
            centerCol.add(centerDivId);
            String setubiId = StringUtil.rtrim(centerMap.get("A_SETUBI_ID").toString());
            centerSetubiCol.add(setubiId);
        }
        // センタ接続装置Collectionに設定があれば
        // 対応装置種別CDに"2"を入れて、設備IDを設定する。
        if (!centerCol.isEmpty()) {


            // 監視装置Tblに存在する監視装置の数分、対応装置種別CDをセットする
            for (int i = resSotiIdList.size(); i < resSotiIdList.size() + centerCol.size(); i++) {
                taiouSotisbtCdList.add(i, new Integer(TaiouSotiSbtCdConstants.E_CENTER_DIV));
            }
            // 返却パラメータに値をセットする。
            resSotiIdList.addAll(centerCol);
            setubiIdList.addAll(centerSetubiCol);
            // 監視装置IDリストから今回取得した監視装置IDを削除する。
            sotiIdList.removeAll(centerCol);
        }

        // 監視装置IDリストの件数が0になったら処理を終了する。
        if (sotiIdList.size() == 0) {
            return;
        }


        // 情報転送装置テーブルからデータを取得
        Iterator xferIt = getXfer(conn, sotiIdList);
        Map xferMap = null;
        Collection xferCol = new ArrayList();
        Collection xferSetubiCol = new ArrayList();
        // 情報転送装置テーブルにデータが存在した場合
        // 情報転送装置テーブルに存在するデータをCollectionに入れる
        while (xferIt.hasNext()) {
            xferMap = (HashMap) xferIt.next();
            String xferId = StringUtil.rtrim(xferMap.get("A_XFER_ID").toString());
            xferCol.add(xferId);
            String setubiId = StringUtil.rtrim(xferMap.get("A_SETUBI_ID").toString());
            xferSetubiCol.add(setubiId);
        }
        // 情報転送装置Collectionに設定があれば
        // 対応装置種別CDに"2"を入れて、設備IDを設定する。
        if (!xferCol.isEmpty()) {

            // 監視装置Tblに存在する監視装置の数分、対応装置種別CDをセットする
            for (int i = resSotiIdList.size(); i < resSotiIdList.size() + xferCol.size(); i++) {
                taiouSotisbtCdList.add(i, new Integer(TaiouSotiSbtCdConstants.E_XFER));
            }
            // 返却パラメータに値をセットする。
            resSotiIdList.addAll(xferCol);
            setubiIdList.addAll(xferSetubiCol);
            // 監視装置IDリストから今回取得した監視装置IDを削除する。
            sotiIdList.removeAll(xferCol);
        }

        // 監視装置IDリストの件数が0になったら処理を終了する。
        if (sotiIdList.size() == 0) {
            return;
        }


        // 情報転送装置ユニットテーブルからデータを取得
        Iterator xferUnitIt = getXferUnit(conn, sotiIdList);
        Map xferUnitMap = null;
        Collection xferUnitCol = new ArrayList();
        Collection xferUnitSetubiCol = new ArrayList();
        // 情報転送装置テーブルにデータが存在した場合
        // 情報転送装置テーブルに存在するデータをCollectionに入れる
        while (xferUnitIt.hasNext()) {
            xferUnitMap = (HashMap) xferUnitIt.next();
            String xferUnitId = StringUtil.rtrim(xferUnitMap.get("A_XFERUNIT_ID").toString());
            xferUnitCol.add(xferUnitId);
            String setubiId = StringUtil.rtrim(xferUnitMap.get("A_SETUBI_ID").toString());
            xferUnitSetubiCol.add(setubiId);
        }
        // 情報転送装置ユニットCollectionに設定があれば
        // 対応装置種別CDに"2"を入れて、設備IDを設定する。
        if (!xferUnitCol.isEmpty()) {

            // 監視装置Tblに存在する監視装置の数分、対応装置種別CDをセットする
            for (int i = resSotiIdList.size(); i < resSotiIdList.size() + xferUnitCol.size(); i++) {
                taiouSotisbtCdList.add(i, new Integer(TaiouSotiSbtCdConstants.E_XFERUNIT));
            }
            // 返却パラメータに値をセットする。
            resSotiIdList.addAll(xferUnitCol);
            setubiIdList.addAll(xferUnitSetubiCol);
            // 監視装置IDリストから今回取得した監視装置IDを削除する。
            sotiIdList.removeAll(xferUnitCol);
        }

        // 監視装置IDリストの件数が0になったら処理を終了する。
        if (sotiIdList.size() == 0) {
            return;
        }


        // 簡易REテーブルからデータを取得
        Iterator reIt = getRe(conn, sotiIdList);
        Map reMap = null;
        Collection reCol = new ArrayList();
        Collection reSetubiCol = new ArrayList();
        // 情報転送装置テーブルにデータが存在した場合
        // 情報転送装置テーブルに存在するデータをCollectionに入れる
        while (reIt.hasNext()) {
            reMap = (HashMap) reIt.next();
            String reId = StringUtil.rtrim(reMap.get("A_KANNIRE_ID").toString());
            reCol.add(reId);
            String setubiId = StringUtil.rtrim(reMap.get("A_SETUBI_ID").toString());
            reSetubiCol.add(setubiId);
        }
        // 情報転送装置ユニットCollectionに設定があれば
        // 対応装置種別CDに"2"を入れて、設備IDを設定する。
        if (!reCol.isEmpty()) {


            // 監視装置Tblに存在する監視装置の数分、対応装置種別CDをセットする
            for (int i = resSotiIdList.size(); i < resSotiIdList.size() + reCol.size(); i++) {
                taiouSotisbtCdList.add(i, new Integer(TaiouSotiSbtCdConstants.E_KANNIRE));
            }
            // 返却パラメータに値をセットする。
            resSotiIdList.addAll(reCol);
            setubiIdList.addAll(reSetubiCol);
            // 監視装置IDリストから今回取得した監視装置IDを削除する。
            sotiIdList.removeAll(reCol);
        }

        // 監視装置IDリストの件数が0になったら処理を終了する。
        if (sotiIdList.size() == 0) {
            return;
        }


        // 監視装置IDがどのテーブルにも存在しなかった場合は
        // 対応装置種別CDに"0"を設定し、設備IDにNULLを設定する。
        for (int i = resSotiIdList.size(); i < sotiIdList.size() + resSotiIdList.size(); i++) {

            setubiIdList.add(i, null);
            taiouSotisbtCdList.add(i, new Integer(TaiouSotiSbtCdConstants.YET));
        }
        resSotiIdList.addAll(sotiIdList);
        return;
    }

    /**
     * <p>[概 要] 監視装置テーブルに入力パラメータの監視装置IDが存在するかを判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param sotiIdList 監視装置IDのリスト
     * @return 監視装置テーブルに存在する監視装置ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private Iterator getSoti(DBConnection conn, List sotiIdList) throws SQLException  {

        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        selClause.column("A_SOTI_ID");

        // 検索条件
        String[] sotiIdSt = new String[sotiIdList.size()];
        for (int i = 0; i < sotiIdList.size(); i++) {
            sotiIdSt[i] = sotiIdList.get(i).toString();

        }
        where.stringColumn("A_SOTI_ID").in(sotiIdSt);
        where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);
        HintClause hint = new HintClause();
        hint.setComment(HINT_SEL);
        Iterator it = SimpleSQLExecuter.select(conn, "E_SOTI", selClause, where, hint).iterator();

        return it;

    }

    /**
     * <p>[概 要] センタ接続装置テーブルから設備IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param sotiIdList 監視装置IDのリスト
     * @return 設備ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private Iterator getCenter(DBConnection conn, List sotiIdList) throws SQLException  {

        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        selClause.column("A_SETUBI_ID");
        selClause.column("A_CENTER_DIV_ID");
        // 検索条件
        String[] centerDivIdSt = new String[sotiIdList.size()];
        for (int i = 0; i < sotiIdList.size(); i++) {
            centerDivIdSt[i] = sotiIdList.get(i).toString();

        }
        where.stringColumn("A_CENTER_DIV_ID").in(centerDivIdSt);
        where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);
        HintClause hint = new HintClause();
        hint.setComment(HINT_SEL);
        Iterator it = SimpleSQLExecuter.select(conn, "E_CENTER_DIV", selClause, where, hint).iterator();

        return it;
    }

    /**
     * <p>[概 要] 情報転送装置テーブルから設備IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param sotiIdList 監視装置IDのリスト
     * @return 設備ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private Iterator getXfer(DBConnection conn, List sotiIdList) throws SQLException  {

        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        selClause.column("A_SETUBI_ID");
        selClause.column("A_XFER_ID");
        // 検索条件
        String[] xferIdSt = new String[sotiIdList.size()];
        for (int i = 0; i < sotiIdList.size(); i++) {
            xferIdSt[i] = sotiIdList.get(i).toString();

        }
        where.stringColumn("A_XFER_ID").in(xferIdSt);
        where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);
        HintClause hint = new HintClause();
        hint.setComment(HINT_SEL);
        Iterator it = SimpleSQLExecuter.select(conn, "E_XFER", selClause, where, hint).iterator();

        return it;
    }

    /**
     * <p>[概 要] 情報転送装置ユニットテーブルから設備IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param sotiIdList 監視装置IDのリスト
     * @return 設備ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private Iterator getXferUnit(DBConnection conn, List sotiIdList) throws SQLException  {

        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        selClause.column("A_SETUBI_ID");
        selClause.column("A_XFERUNIT_ID");
        // 検索条件
        String[] xferunitIdSt = new String[sotiIdList.size()];
        for (int i = 0; i < sotiIdList.size(); i++) {
            xferunitIdSt[i] = sotiIdList.get(i).toString();

        }
        where.stringColumn("A_XFERUNIT_ID").in(xferunitIdSt);
        where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);
        HintClause hint = new HintClause();
        hint.setComment(HINT_SEL);
        Iterator it = SimpleSQLExecuter.select(conn, "E_XFERUNIT", selClause, where, hint).iterator();

        return it;
    }

    /**
     * <p>[概 要] 簡易REテーブルから設備IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param sotiIdList 監視装置IDのリスト
     * @return 設備ID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private Iterator getRe(DBConnection conn, List sotiIdList) throws SQLException  {

        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        selClause.column("A_SETUBI_ID");
        selClause.column("A_KANNIRE_ID");
        // 検索条件
        String[] kannireIdSt = new String[sotiIdList.size()];
        for (int i = 0; i < sotiIdList.size(); i++) {
            kannireIdSt[i] = sotiIdList.get(i).toString();

        }
        where.stringColumn("A_KANNIRE_ID").in(kannireIdSt);
        where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);
        HintClause hint = new HintClause();
        hint.setComment(HINT_SEL);
        Iterator it = SimpleSQLExecuter.select(conn, "E_KANNIRE", selClause, where, hint).iterator();

        return it;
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
 * $Log: SComEquipMonitorEquipJudgeBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
