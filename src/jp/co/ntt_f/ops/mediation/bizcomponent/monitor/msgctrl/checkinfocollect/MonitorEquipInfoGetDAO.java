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
import jp.co.ntt_f.ops.common.util.db.ResultSetWrap;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 監視装置情報取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */

final class MonitorEquipInfoGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorEquipInfoGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "MonitorEquipInfoGetDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(MonitorEquipInfoGetDAO.class);

    /**
     * 実行機能名（処理名）
     */
    private static final String FUNCTION_NAME = "監視装置情報取得";

    /**
     * SQL（SELECT句）です。
     */
    private static final String SQL =
        "SELECT "
        + HINT
        + " S.A_SOTI_ID"
        + ", S.A_FLOOR_CD"
        + ", S.A_BILL_ID"
        + ", S.A_KSOUCHI_RID"
        + ", S.A_SERIAL_CH_NO"
        + ", S.A_SITEN_CD"
        + ", S.A_EIGYO_CD"
        + ", S.A_SC_CD"
        + ", X.A_XFER_ID"
        + ", X.A_XFERUA_NO"
        + ", X.A_CENTER_DIV_ID"
        + ", SI.A_SITEN_RID"
        + ", E.A_EIGYO_RID"
        + ", SC.A_SC_RID"
        + ", SF.A_FLOOR_NM"
        + ", B.A_BILL_RID"
        + ", SK1.A_SISNKAI_RID SISNKAI_RID_BILL"
        + ", SK2.A_SISNKAI_RID SISNKAI_RID_SOTI"
        + ", SJ.A_SISNJGSH_RID"
        + " FROM"
        + " E_SOTI S"                            // 監視装置
        + ", E_XFER X"                           // 情報転送装置
        + ", E_SITEN SI"                         // ブロック支店
        + ", E_EIGYO E"                          // 県域支店
        + ", E_SC SC"                            // サービスセンタ
        + ", E_STFOOR SF"                        // 設置フロア
        + ", E_KIKIBILL B"                       // ビル
        + ", E_SISNKAI SK1"                      // 資産管理会社A
        + ", E_SISNKAI SK2"                      // 資産管理会社B
        + ", E_SISNJGSH SJ"                      // 資産管理事業所
        + " WHERE"
        + " X.A_CENTER_DIV_ID = ?"
        + " AND"
        + " X.A_XFERUA_NO = ?"
        + " AND"
        + " X.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        + " AND"
        + " S.A_XFER_ID = X.A_XFER_ID"
        + " AND"
        + " S.A_SERIAL_CH_NO = ?"
        + " AND"
        + " S.A_GENYOU_FLG = " + GenyouFlgConstants.FLAG_ON
        + " AND"
        + " B.A_BILL_ID(+) = S.A_BILL_ID"
        + " AND"
        + " B.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON
        + " AND"
        + " SI.A_SITEN_CD(+) = S.A_SITEN_CD"
        + " AND"
        + " SI.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON
        + " AND"
        + " E.A_EIGYO_CD(+) = S.A_EIGYO_CD"
        + " AND"
        + " E.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON
        + " AND"
        + " SC.A_SC_CD(+) = S.A_SC_CD"
        + " AND"
        + " SC.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON
        + " AND"
        + " SK1.A_SISNKAI_CD(+) = B.A_SISNKAI_CD"
        + " AND"
        + " SK1.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON
        + " AND"
        + " SK2.A_SISNKAI_CD(+) = S.A_SISNKAI_CD"
        + " AND"
        + " SK2.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON
        + " AND"
        + " SJ.A_SISNJGSH_CD(+) = S.A_SISNJGSH_CD"
        + " AND"
        + " SJ.A_GENYOU_FLG(+) = " + GenyouFlgConstants.FLAG_ON
        + " AND"
        + " SF.A_FLOOR_CD(+) = S.A_FLOOR_CD";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public MonitorEquipInfoGetDAO(String userId) {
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
    protected PreparedStatement setParameter(PreparedStatement ps, IBusinessObject bo) throws SQLException {

        CheckInfoCollectMonitorEquipInfoGetBO paramBO = (CheckInfoCollectMonitorEquipInfoGetBO) bo;

        int i = 1;
        ps.setString(i++, paramBO.getCenterDivId());
        ps.setInt(i++, paramBO.getXferuaNo());
        ps.setInt(i++, paramBO.getSerialChNo());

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

        ArrayList list = new ArrayList();
        while (rs.next()) {
            CheckInfoCollectMonitorEquipInfoGetBO record = new CheckInfoCollectMonitorEquipInfoGetBO();
            ResultSetWrap wrap = new ResultSetWrap(rs);

            record.setSotiId(rs.getString("A_SOTI_ID"));                   // 監視装置ID
            record.setFloorCd(rs.getInt("A_FLOOR_CD"));                    // 設置フロアCD
            record.setBillId(rs.getString("A_BILL_ID"));                   // ビルID
            record.setKsouchiRid(rs.getLong("A_KSOUCHI_RID"));             // 監視装置履歴ID
            record.setSerialChNo(wrap.getIntNull("A_SERIAL_CH_NO"));       // シリアルチャネル番号
            record.setSitenCd(wrap.getIntNull("A_SITEN_CD"));              // ブロック支店CD
            record.setEigyoCd(wrap.getIntNull("A_EIGYO_CD"));              // 県域支店CD
            record.setScCd(wrap.getIntNull("A_SC_CD"));                    // サービスセンタCD
            record.setXferId(rs.getString("A_XFER_ID"));                   // 情報転送装置ID
            record.setXferuaNo(wrap.getIntNull("A_XFERUA_NO"));            // 情報転送装置UA
            record.setCenterDivId(rs.getString("A_CENTER_DIV_ID"));        // センタ接続装置ID
            record.setSitenRid(wrap.getLongNull("A_SITEN_RID"));           // ブロック支店履歴ID
            record.setEigyoRid(wrap.getLongNull("A_EIGYO_RID"));           // 県域支店履歴ID
            record.setScRid(wrap.getLongNull("A_SC_RID"));                 // サービスセンタ履歴ID
            record.setFloorNm(rs.getString("A_FLOOR_NM"));                 // 設置フロア名称
            record.setBillRid(wrap.getLongNull("A_BILL_RID"));             // ビル履歴ID
            record.setSisnkaiBkRid(wrap.getLongNull("SISNKAI_RID_BILL"));  // 資産管理会社履歴ID(ビル)
            record.setSisnkaiSoRid(wrap.getLongNull("SISNKAI_RID_SOTI"));  // 資産管理会社履歴ID(装置)
            record.setSisnjgshRid(wrap.getLongNull("A_SISNJGSH_RID"));     // 資産管理事業所履歴ID

            list.add(record);
        }

        return list;
    }
}

/*
 * $Log: MonitorEquipInfoGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
