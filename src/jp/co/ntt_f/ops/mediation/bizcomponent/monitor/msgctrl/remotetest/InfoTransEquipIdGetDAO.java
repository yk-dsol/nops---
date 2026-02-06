package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.remotetest;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 情報転送装置ID取得クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
final class InfoTransEquipIdGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InfoTransEquipIdGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 処理名です。
     */
    private static final String FUNCTION_NAME = "情報転送装置ID取得";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("", "InfoTransEquipIdGetDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(InfoTransEquipIdGetDAO.class);

    /**
     * SQLです。
     */
    private static final String SQL =
        "SELECT "
        + HINT
        + " X.A_XFER_ID"                            // 情報転送装置ID
        + ", X.A_BILL_ID"                           // ビルID
        + ", R.A_ENSKN_ID"                          // 遠隔試験管理ID
        + " FROM"
        + " E_XFER X"                               // 情報転送装置
        + ", E_SOTI S"                              // 監視装置
        + ", E_REQUEST R"                           // 要求管理
        + " WHERE"
        + " X.A_CENTER_DIV_ID = ?"                  // センタ接続装置ID
        + " AND"
        + " X.A_XFERUA_NO = ?"                      // 情報転送装置UA
        + " AND"
        + " X.A_GENYOU_FLG = ?"                     // 現用フラグ
        + " AND"
        + " X.A_XFER_ID = S.A_XFER_ID"              // 情報転送装置ID
        + " AND"
        + " S.A_SERIAL_CH_NO = ?"                   // シリアルチャネル番号
        + " AND"
        + " S.A_GENYOU_FLG = ?"                     // 現用フラグ
        + " AND"
        + " S.A_SOTI_ID = R.A_SOTI_ID"              // 監視装置ID
        + " AND"
        + " R.A_YOUKYU_SBT = ?";                    // 要求種別CD


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public InfoTransEquipIdGetDAO(String userId) {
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

        InfoTransEquipIdGetBO paramBO = (InfoTransEquipIdGetBO) bo;

        int i = 1;
        ps.setString(i++, paramBO.getCenterDivId());      // センタ接続装置ID
        ps.setInt(i++, paramBO.getXferuaNo());            // 情報転送装置UA
        ps.setInt(i++, paramBO.getGenyouFlg());           // 現用フラグ
        ps.setInt(i++, paramBO.getSerialChNo());          // シリアルチャネル番号
        ps.setInt(i++, paramBO.getGenyouFlg());           // 現用フラグ
        ps.setInt(i++, paramBO.getYoukyuSbt());           // 要求種別CD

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
            InfoTransEquipIdGetBO record = new InfoTransEquipIdGetBO();
            record.setXferId(rs.getString("A_XFER_ID"));
            record.setBillId(rs.getString("A_BILL_ID"));
            record.setEnsknId(rs.getLong("A_ENSKN_ID"));

            lst.add(record);
        }
        return lst;
    }
}

/*
 * $Log: InfoTransEquipIdGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
