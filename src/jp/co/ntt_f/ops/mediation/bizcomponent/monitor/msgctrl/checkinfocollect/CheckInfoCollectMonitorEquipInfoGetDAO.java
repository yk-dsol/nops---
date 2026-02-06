package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.checkinfocollect;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.common.util.db.PreparedStatementWrap;
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 診断情報収集監視装置情報取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/11/09 CWK2-0117PT 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田中 謙司
 */
public class CheckInfoCollectMonitorEquipInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckInfoCollectMonitorEquipInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("FIRST_ROWS",
                    "CheckInfoCollectMonitorEquipInfoGetDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(CheckInfoCollectMonitorEquipInfoGetDAO.class);

    /**
     * 実行機能名（処理名）
     */
    private static final String FUNCTION_NAME = "診断情報収集監視装置情報取得処理";

    /**
     * SQL（SELECT句）です。
     */
    private static final String SQL_SELECT =
        "SELECT "
        + HINT
        + " A.A_SOTI_ID AS A_SOTI_ID"                         // 監視装置.監視装置ID
        + ", A.A_FLOOR_CD AS A_FLOOR_CD"                      // 監視装置.設置フロアCD
        + ", A.A_BILL_ID AS A_BILL_ID"                        // 監視装置.ビルID
        + ", A.A_KSOUCHI_RID AS A_KSOUCHI_RID"                // 監視装置.監視装置履歴ID
        + ", A.A_SERIAL_CH_NO AS A_SERIAL_CH_NO"              // 監視装置.シリアルチャネル番号
        + ", A.A_SITEN_CD AS A_SITEN_CD"                      // ブロック支店CD
        + ", A.A_EIGYO_CD AS A_EIGYO_CD"                      // 県域支店CD
        + ", A.A_SC_CD AS A_SC_CD"                            // サービスセンタCD
        + ", B.A_XFER_ID AS A_XFER_ID"                        // 情報転送装置.情報転送装置ID
        + ", B.A_XFERUA_NO AS A_XFERUA_NO"                    // 情報転送装置.情報転送装置UA
        + ", B.A_CENTER_DIV_ID AS A_CENTER_DIV_ID"            // 情報転送装置.センタ接続装置ID
        + ", D.A_SITEN_RID  AS A_SITEN_RID"                   // ブロック支店.ブロック支店履歴ID
        + ", E.A_EIGYO_RID AS A_EIGYO_RID"                    // 県域支店.県域支店履歴ID
        + ", F.A_SC_RID AS A_SC_RID"                          // サービスセンタ.サービスセンタ履歴ID
        + ", G.A_FLOOR_NM AS A_FLOOR_NM"                      // 設置フロア.設置フロア名称
        + ", C.A_BILL_RID AS A_BILL_RID"                      // ビル.ビル履歴ID
        + ", H.A_SISNKAI_RID AS A_SISNKAI_RID_H"              // 資産管理会社①.資産管理会社履歴ID（ビル）
        + ", I.A_SISNKAI_RID AS A_SISNKAI_RID_I"              // 資産管理会社②.資産管理会社履歴ID（装置）
        + ", J.A_SISNJGSH_RID AS A_SISNJGSH_RID";             // 資産管理事業所.資産管理事業所履歴ID

    /**
     * SQL（FROM句）です。
     */
    private static final String SQL_FROM =
        " FROM"
        + " E_SOTI A"                           // 監視装置
        + ", E_XFER B"                          // 情報転送装置
        + ", E_KIKIBILL C"                      // ビル
        + ", E_SITEN D"                         // ブロック支店
        + ", E_EIGYO E"                         // 県域支店
        + ", E_SC F"                            // サービスセンタ
        + ", E_STFOOR G"                        // 設置フロア
        + ", E_SISNKAI H"                       // 資産管理会社①
        + ", E_SISNKAI I"                       // 資産管理会社②
        + ", E_SISNJGSH J";                     // 資産管理事業所

    /**
     * SQL（FROM句MURE異常更新用）です。
     */
    private static final String SQL_FROM_MURENGUPD = " FROM "
        + "E_SOTI A"                            // 監視装置
        + ", E_XFER B"                          // 情報転送装置
        + ", E_KIKIBILL C"                      // ビル
        + ", E_SITEN D"                         // ブロック支店
        + ", E_EIGYO E"                         // 県域支店
        + ", E_SC F"                            // サービスセンタ
        + ", E_STFOOR G"                        // 設置フロア
        + ", E_SISNKAI H"                       // 資産管理会社①
        + ", E_SISNKAI I"                       // 資産管理会社②
        + ", E_SISNJGSH J";                     // 資産管理事業所

    /**
     * SQL（WHERE句異常更新用）です。
     */
    private static final String SQL_WHERE_NGUPD = " WHERE "
        + "A.A_SOTI_ID = ?"                    // 監視装置.監視装置ID
        + " AND"
        + " A.A_GENYOU_FLG = '" + GenyouFlgConstants.FLAG_ON + "'"        // 現用
        + " AND"
        + " B.A_XFER_ID(+) = A.A_XFER_ID"       // 情報転送装置.情報転送装置ID
        + " AND"
        + " B.A_GENYOU_FLG(+) = '" + GenyouFlgConstants.FLAG_ON + "'"        // 現用
        + " AND"
        + " D.A_SITEN_CD(+) = A.A_SITEN_CD"     // ブロック支店.ブロック支店
        + " AND"
        + " D.A_GENYOU_FLG(+) = '" + GenyouFlgConstants.FLAG_ON + "'"        // 現用
        + " AND"
        + " E.A_EIGYO_CD(+) = A.A_EIGYO_CD"     // 県域支店.県域支店
        + " AND"
        + " E.A_GENYOU_FLG(+) = '" + GenyouFlgConstants.FLAG_ON + "'"        // 現用
        + " AND"
        + " F.A_SC_CD(+) = A.A_SC_CD"           // サービスセンタ.サービスセンタCD
        + " AND"
        + " F.A_GENYOU_FLG(+) = '" + GenyouFlgConstants.FLAG_ON + "'"        // 現用
        + " AND"
        + " C.A_BILL_ID(+) = A.A_BILL_ID"       // ビル.ビルID
        + " AND"
        + " C.A_GENYOU_FLG(+) = '" + GenyouFlgConstants.FLAG_ON + "'"        // 現用
        + " AND"
        + " H.A_SISNKAI_CD(+) = C.A_SISNKAI_CD" // 資産管理会社①.資産管理会社CD
        + " AND"
        + " H.A_GENYOU_FLG(+) = '" + GenyouFlgConstants.FLAG_ON + "'"        // 現用
        + " AND"
        + " I.A_SISNKAI_CD(+) = A.A_SISNKAI_CD" // 資産管理会社②.資産管理会社CD
        + " AND"
        + " I.A_GENYOU_FLG(+) = '" + GenyouFlgConstants.FLAG_ON + "'"        // 現用
        + " AND"
        + " J.A_SISNJGSH_CD(+) = A.A_SISNJGSH_CD"// 資産管理事務所.資産管理事務所CD
        + " AND"
        + " J.A_GENYOU_FLG(+) = '" + GenyouFlgConstants.FLAG_ON + "'"       // 現用
        + " AND"
        + " G.A_FLOOR_CD(+) = A.A_FLOOR_CD";     // フロア.フロア

    /**
     * SQL（WHERE句正常更新用）です。
     */
    private static final String SQL_WHERE_OKUPD = " WHERE "
        + "B.A_CENTER_DIV_ID = ?"                    // 情報転送装置.センタ接続装置ID
        + " AND"
        + " B.A_XFERUA_NO = ?"                  // 情報転送装置.情報転送装置UA
        + " AND"
        + " B.A_GENYOU_FLG = '" + GenyouFlgConstants.FLAG_ON + "'"        // 現用
        + " AND"
        + " A.A_XFER_ID = B.A_XFER_ID"           // 監視装置.情報転送装置ID
        + " AND"
        + " A.A_SERIAL_CH_NO = ?"               // 監視装置.シリアルチャネル番号
        + " AND"
        + " A.A_GENYOU_FLG = '" + GenyouFlgConstants.FLAG_ON + "'"        // 現用
        + " AND"
        + " C.A_BILL_ID(+) = A.A_BILL_ID"       // ビル.ビルID
        + " AND"
        + " C.A_GENYOU_FLG(+) = '" + GenyouFlgConstants.FLAG_ON + "'"        // 現用
        + " AND"
        + " D.A_SITEN_CD(+) = A.A_SITEN_CD"     // ブロック支店.ブロック支店
        + " AND"
        + " D.A_GENYOU_FLG(+) = '" + GenyouFlgConstants.FLAG_ON + "'"        // 現用
        + " AND"
        + " E.A_EIGYO_CD(+) = A.A_EIGYO_CD"     // 県域支店.県域支店
        + " AND"
        + " E.A_GENYOU_FLG(+) = '" + GenyouFlgConstants.FLAG_ON + "'"        // 現用
        + " AND"
        + " F.A_SC_CD(+) = A.A_SC_CD"           // サービスセンタ.サービスセンタCD
        + " AND"
        + " F.A_GENYOU_FLG(+) = '" + GenyouFlgConstants.FLAG_ON + "'"        // 現用
        + " AND"
        + " H.A_SISNKAI_CD(+) = C.A_SISNKAI_CD" // 資産管理会社①.資産管理会社CD
        + " AND"
        + " H.A_GENYOU_FLG(+) = '" + GenyouFlgConstants.FLAG_ON + "'"        // 現用
        + " AND"
        + " I.A_SISNKAI_CD(+) = A.A_SISNKAI_CD" // 資産管理会社②.資産管理会社CD
        + " AND"
        + " I.A_GENYOU_FLG(+) = '" + GenyouFlgConstants.FLAG_ON + "'"        // 現用
        + " AND"
        + " J.A_SISNJGSH_CD(+) = A.A_SISNJGSH_CD"// 資産管理事務所.資産管理事務所CD
        + " AND"
        + " J.A_GENYOU_FLG(+) = '" + GenyouFlgConstants.FLAG_ON + "'"        // 現用
        + " AND"
        + " G.A_FLOOR_CD(+) = A.A_FLOOR_CD";     // フロア.フロア

    /**
     * SQL（WHERE句MURE異常更新用）です。
     */
    private static final String SQL_WHERE_MURENGUPD = " WHERE "
        + " A.A_SOTI_ID = ?"
        + " AND"
        + " A.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON       // 現用
        + " AND"
        + " B.A_XFER_ID = A.A_XFER_ID"
        + " AND"
        + " B.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON       // 現用
        + " AND"
        + " D.A_SITEN_CD(+) = A.A_SITEN_CD"      // ブロック支店.ブロック支店
        + " AND"
        + " D.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON        // 現用
        + " AND"
        + " E.A_EIGYO_CD(+) = A.A_EIGYO_CD"      // 県域支店.県域支店
        + " AND"
        + " E.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON        // 現用
        + " AND"
        + " F.A_SC_CD(+) = A.A_SC_CD"            // サービスセンタ.サービスセンタCD
        + " AND"
        + " F.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON        // 現用
        + " AND"
        + " C.A_BILL_ID(+) = A.A_BILL_ID"        // ビル.ビルID
        + " AND"
        + " C.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON        // 現用
        + " AND"
        + " H.A_SISNKAI_CD(+) = C.A_SISNKAI_CD"  // 資産管理会社①.資産管理会社CD
        + " AND"
        + " H.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON        // 現用
        + " AND"
        + " I.A_SISNKAI_CD(+) = A.A_SISNKAI_CD"  // 資産管理会社②.資産管理会社CD
        + " AND"
        + " I.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON        // 現用
        + " AND"
        + " J.A_SISNJGSH_CD(+) = A.A_SISNJGSH_CD"// 資産管理事務所.資産管理事務所CD
        + " AND"
        + " J.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON        // 現用
        + " AND"
        + " G.A_FLOOR_CD(+) = A.A_FLOOR_CD";     // フロア.フロア

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public CheckInfoCollectMonitorEquipInfoGetDAO(String userId) {

        super(FUNCTION_NAME, userId);

    }


    /**
     * <p>[概 要] 実行するSQLを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行するSQL
     */
    protected String createSql(IBusinessObject bo) {

        CheckInfoCollectMonitorEquipInfoGetBO paramBO = (CheckInfoCollectMonitorEquipInfoGetBO) bo;
        String execSql;
        switch (paramBO.getShoriKbn()) {
            case CheckInfoCollectMonitorEquipInfoGetBO.SQL_NGUPD:
                // 異常更新用
                execSql = SQL_SELECT + SQL_FROM + SQL_WHERE_NGUPD;
                break;
            case CheckInfoCollectMonitorEquipInfoGetBO.SQL_OKUPD:
                // 正常更新用
                execSql = SQL_SELECT + SQL_FROM + SQL_WHERE_OKUPD;
                break;
            case CheckInfoCollectMonitorEquipInfoGetBO.SQL_MURENGUPD:
                // MURE異常更新用
                execSql = SQL_SELECT + SQL_FROM_MURENGUPD + SQL_WHERE_MURENGUPD;
                break;
            default :
                execSql = "";
                break;
        }
        return execSql;

    }


    /**
     * <p>[概 要] SQLのパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
      */
    protected PreparedStatement setParameter(PreparedStatement ps,
                    IBusinessObject bo) throws SQLException {

        CheckInfoCollectMonitorEquipInfoGetBO paramBO = (CheckInfoCollectMonitorEquipInfoGetBO) bo;
        PreparedStatementWrap wrap = new PreparedStatementWrap(ps);
        int ind = 0;

        switch (paramBO.getShoriKbn()) {
        case CheckInfoCollectMonitorEquipInfoGetBO.SQL_NGUPD:
            // 異常更新用
            ps.setString(++ind, paramBO.getSotiId());           // 監視装置ID
            break;
        case CheckInfoCollectMonitorEquipInfoGetBO.SQL_OKUPD:
            // 正常更新用
            ps.setString(++ind, paramBO.getCenterDivId());          // センタ接続装置ID
            wrap.setIntNull(++ind, paramBO.getXferuaNo());        // 情報転送装置UA
            wrap.setIntNull(++ind, paramBO.getSerialChNo());       // シリアルチャネル番号
            break;
        case CheckInfoCollectMonitorEquipInfoGetBO.SQL_MURENGUPD:
            // MURE異常更新用
            ps.setString(++ind, paramBO.getSotiId());           // 監視装置ID
            break;
        default :
            break;
        }

        return ps;
    }


    /**
     * <p>[概 要] SQL実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        ArrayList lst = new ArrayList();
        if (rs != null) {
            while (rs.next()) {
                CheckInfoCollectMonitorEquipInfoGetBO record = new CheckInfoCollectMonitorEquipInfoGetBO();
                ResultSetWrap wrap = new ResultSetWrap(rs);
                record.setSotiId(rs.getString("A_SOTI_ID"));                      // 監視装置ID
                record.setFloorCd(rs.getInt("A_FLOOR_CD"));                       // 設置フロアCD
                record.setBillId(rs.getString("A_BILL_ID"));                      // ビルID
                record.setKsouchiRid(rs.getLong("A_KSOUCHI_RID"));                // 監視装置履歴ID
                record.setSerialChNo(wrap.getIntNull("A_SERIAL_CH_NO"));          // シリアルチャネル番号
                record.setSitenCd(wrap.getIntNull("A_SITEN_CD"));                 // ブロック支店CD
                record.setEigyoCd(wrap.getIntNull("A_EIGYO_CD"));                 // 県域支店CD
                record.setScCd(wrap.getIntNull("A_SC_CD"));                       // サービスセンタCD
                record.setXferId(rs.getString("A_XFER_ID"));                      // 情報転送装置ID
                record.setXferuaNo(wrap.getIntNull("A_XFERUA_NO"));               // 情報転送装置UA
                record.setCenterDivId(rs.getString("A_CENTER_DIV_ID"));           // センタ接続装置ID
                record.setSitenRid(wrap.getLongNull("A_SITEN_RID"));              // ブロック支店履歴ID
                record.setEigyoRid(wrap.getLongNull("A_EIGYO_RID"));              // 県域支店履歴ID
                record.setScRid(wrap.getLongNull("A_SC_RID"));                    // サービスセンタ履歴ID
                record.setFloorNm(rs.getString("A_FLOOR_NM"));                    // 設置フロア名称
                record.setBillRid(wrap.getLongNull("A_BILL_RID"));                // ビル履歴ID
                record.setSisnkaiBkRid(wrap.getLongNull("A_SISNKAI_RID_H"));      // 資産管理会社履歴ID（ビル）
                record.setSisnkaiSoRid(wrap.getLongNull("A_SISNKAI_RID_I"));      // 資産管理会社履歴ID（装置）
                record.setSisnjgshRid(wrap.getLongNull("A_SISNJGSH_RID"));        // 資産管理事業所履歴ID

                lst.add(record);
            }
        }
        return lst;
    }
}

/*
 * $Log: CheckInfoCollectMonitorEquipInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
