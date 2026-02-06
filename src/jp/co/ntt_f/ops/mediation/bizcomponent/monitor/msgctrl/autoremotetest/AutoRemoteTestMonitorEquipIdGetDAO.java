package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.autoremotetest;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 監視装置ＩＤ取得永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 */
public class AutoRemoteTestMonitorEquipIdGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AutoRemoteTestMonitorEquipIdGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "監視装置ＩＤ取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
                    "AutoRemoteTestMonitorEquipIdGetDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(AutoRemoteTestMonitorEquipIdGetDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL = "SELECT "
        + HINT
        + " B.A_SOTI_ID"                            // 監視装置ID
        + ", B.A_FLOOR_CD"                          // 設置フロアCD
        + ", B.A_BILL_ID"                           // ビルID
        + ", B.A_KSOUCHI_RID"                       // 監視装置履歴ID
        + ", B.A_SERIAL_CH_NO"                      // シリアルチャネル番号
        + ", B.A_SITEN_CD"                          // ブロック支店CD
        + ", B.A_EIGYO_CD"                          // 県域支店CD
        + ", B.A_SC_CD"                             // サービスセンタCD
        + ", B.A_XFER_ID"                           // 情報転送装置ID
        + ", A.A_XFERUA_NO"                         // 情報転送装置UA
        + ", A.A_CENTER_DIV_ID"                     // センタ接続装置ID
        + ", D.A_SITEN_RID"                         // ブロック支店履歴ID
        + ", E.A_EIGYO_RID"                         // 県域支店履歴ID
        + ", F.A_SC_RID"                            // サービスセンタ履歴ID
        + ", G.A_FLOOR_NM"                          // 設置フロア名称
        + ", C.A_BILL_RID"                          // ビル履歴ID
        + ", H.A_SISNKAI_RID A_SISNKAI_BK_RID"      // 資産管理会社履歴ID（ビル）
        + ", I.A_SISNKAI_RID A_SISNKAI_SO_RID"      // 資産管理会社履歴ID（装置）
        + ", J.A_SISNJGSH_RID"                      // 資産管理事業所履歴ID
        + " FROM"
        + " E_XFER A"                               // 情報転送装置
        + ", E_SOTI B"                              // 監視装置
        + ", E_KIKIBILL C"                          // ビル
        + ", E_SITEN D"                             // ブロック支店
        + ", E_EIGYO E"                             // 県域支店
        + ", E_SC F"                                // サービスセンタ
        + ", E_STFOOR G"                            // 設置フロア
        + ", E_SISNKAI H"                           // 資産管理会社A
        + ", E_SISNKAI I"                           // 資産管理会社B
        + ", E_SISNJGSH J"                          // 資産管理事業所
        + " WHERE"
        + " A.A_CENTER_DIV_ID = ?"                  // センタ接続装置ID
        + " AND"
        + " A.A_XFERUA_NO = ?"                      // 情報転送装置UA
        + " AND"
        + " A.A_GENYOU_FLG = ?"                     // 現用フラグ
        + " AND"
        + " B.A_XFER_ID = A.A_XFER_ID"              // 情報転送装置ID
        + " AND"
        + " B.A_SERIAL_CH_NO = ?"                   // シリアルチャネル番号
        + " AND"
        + " B.A_GENYOU_FLG = ?"                     // 現用フラグ
        + " AND"
        + " C.A_BILL_ID(+) = B.A_BILL_ID"           // ビルID
        + " AND"
        + " C.A_GENYOU_FLG(+) = ?"                  // 現用フラグ
        + " AND"
        + " D.A_SITEN_CD(+) = B.A_SITEN_CD"         // ブロック支店
        + " AND"
        + " D.A_GENYOU_FLG(+) = ?"                  // 現用フラグ
        + " AND"
        + " E.A_EIGYO_CD(+) = B.A_EIGYO_CD"         // 県域支店
        + " AND"
        + " E.A_GENYOU_FLG(+) = ?"                  // 現用フラグ
        + " AND"
        + " F.A_SC_CD(+) = B.A_SC_CD"               // サービスセンタCD
        + " AND"
        + " F.A_GENYOU_FLG(+) = ?"                  // 現用フラグ
        + " AND"
        + " G.A_FLOOR_CD(+) = B.A_FLOOR_CD"         // 設置フロアCD
        + " AND"
        + " H.A_SISNKAI_CD(+) = C.A_SISNKAI_CD"     // 資産管理会社CD
        + " AND"
        + " H.A_GENYOU_FLG(+) = ?"                  // 現用フラグ
        + " AND"
        + " I.A_SISNKAI_CD(+) = B.A_SISNKAI_CD"     // 資産管理会社CD
        + " AND"
        + " I.A_GENYOU_FLG(+) = ?"                  // 現用フラグ
        + " AND"
        + " J.A_SISNJGSH_CD(+) = B.A_SISNJGSH_CD"   // 資産管理事業所CD
        + " AND"
        + " J.A_GENYOU_FLG(+) = ?";                 // 現用フラグ


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public AutoRemoteTestMonitorEquipIdGetDAO(String userId) {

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

        return SQL;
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

        AutoRemoteTestMonitorEquipIdGetBO paramBO = (AutoRemoteTestMonitorEquipIdGetBO) bo;

        ps.setString(1, paramBO.getCenterDivId());      // センタ接続装置ID
        ps.setInt(2, paramBO.getXferuaNo());            // 情報転送装置UA
        ps.setInt(3, GenyouFlgConstants.FLAG_ON);       // 現用データ
        ps.setInt(4, paramBO.getSerialChNo());          // シリアルチャネル番号
        ps.setInt(5, GenyouFlgConstants.FLAG_ON);       // 現用データ
        ps.setInt(6, GenyouFlgConstants.FLAG_ON);       // 現用データ
        ps.setInt(7, GenyouFlgConstants.FLAG_ON);       // 現用データ
        ps.setInt(8, GenyouFlgConstants.FLAG_ON);       // 現用データ
        ps.setInt(9, GenyouFlgConstants.FLAG_ON);       // 現用データ
        ps.setInt(10, GenyouFlgConstants.FLAG_ON);      // 現用データ
        ps.setInt(11, GenyouFlgConstants.FLAG_ON);      // 現用データ
        ps.setInt(12, GenyouFlgConstants.FLAG_ON);      // 現用データ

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
        while (rs.next()) {
            AutoRemoteTestMonitorEquipIdGetBO record = new AutoRemoteTestMonitorEquipIdGetBO();

            record.setSotiId(rs.getString("A_SOTI_ID"));                // 監視装置ID
            record.setFloorCd(rs.getInt("A_FLOOR_CD"));                 // 設置フロアCD
            record.setBillId(rs.getString("A_BILL_ID"));                // ビルID
            record.setKsouchiRid(rs.getLong("A_KSOUCHI_RID"));          // 監視装置履歴ID
            record.setSerialChNo(rs.getInt("A_SERIAL_CH_NO"));          // シリアルチャネル番号
            record.setSitenCd(rs.getInt("A_SITEN_CD"));                 // ブロック支店CD
            record.setEigyoCd(rs.getInt("A_EIGYO_CD"));                 // 県域支店CD
            record.setScCd(rs.getInt("A_SC_CD"));                       // サービスセンタCD
            record.setXferId(rs.getString("A_XFER_ID"));                // 情報転送装置ID
            record.setXferuaNo(rs.getInt("A_XFERUA_NO"));               // 情報転送装置UA
            record.setCenterDivId(rs.getString("A_CENTER_DIV_ID"));     // センタ接続装置ID
            record.setSitenRid(rs.getLong("A_SITEN_RID"));              // ブロック支店履歴ID
            record.setEigyoRid(rs.getLong("A_EIGYO_RID"));              // 県域支店履歴ID
            record.setScRid(rs.getLong("A_SC_RID"));                    // サービスセンタ履歴ID
            record.setFloorNm(rs.getString("A_FLOOR_NM"));              // 設置フロア名称
            record.setBillRid(rs.getLong("A_BILL_RID"));                // ビル履歴ID
            record.setSisnkaiBkRid(rs.getLong("A_SISNKAI_BK_RID"));     // 資産管理会社履歴ID（ビル）
            record.setSisnkaiSoRid(rs.getLong("A_SISNKAI_SO_RID"));     // 資産管理会社履歴ID（装置）
            record.setSisnjgshRid(rs.getLong("A_SISNJGSH_RID"));        // 資産管理事業所履歴ID

            lst.add(record);
        }
        return lst;
    }
}

/*
 * $Log: AutoRemoteTestMonitorEquipIdGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
