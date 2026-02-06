package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipchgnotice.equipchgnotice;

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
 * <p>[概 要] 情報転送装置ビル定間隔要求中取得アクセスクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 */
final class InfoTransEquipBilRegIntReqDuringGetDAO extends AbstractSelectDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InfoTransEquipBilRegIntReqDuringGetDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createSelHint("",
                    "InfoTransEquipBilRegIntReqDuringGetDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(InfoTransEquipBilRegIntReqDuringGetDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "情報転送装置ビル定間隔要求中取得";

    /**
     * SQL です。
     */
    private static final String SQL = "SELECT "
                    + HINT
                    + "COUNT(A_YOUKYUK_ID) CNT"     // 件数
                    + " FROM"
                    + " E_XFER X"                   // 情報転送装置
                    + ", E_REQUEST R"               // 要求管理
                    + " WHERE"
                    + " X.A_XFER_RID = ?"           // 情報転送装置履歴 ID
                    + " AND"
                    // 要求管理と情報転送装置を結合
                    + " R.A_BILL_ID = X.A_BILL_ID"
                    + " AND"
                    + " R.A_YOUKYU_SBT = ?";        // 要求種別 CD 「定間隔計測」

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザID
     */
    public InfoTransEquipBilRegIntReqDuringGetDAO(String userId) {
        super(FUNCTION_NAME, userId);
    }

    /**
     * <p>[概 要] 実行する SQL を作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo ビジネスオブジェクト
     * @return SQL 実行する SQL
     */
    protected String createSql(IBusinessObject bo) {
        return SQL;
    }

    /**
     * <p>[概 要] SQL のパラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ps パラメタを設定するプリペアドステートメント
     * @param bo ビジネスオブジェクト
     * @return パラメタが設定されたプリペアドステートメント
     * @throws SQLException データベースアクセスエラーが発生した場合
      */
    protected PreparedStatement setParameter(PreparedStatement ps,
                    IBusinessObject bo) throws SQLException {

        InfoTransEquipBilRegIntReqDuringGetBO paramBO
                            = (InfoTransEquipBilRegIntReqDuringGetBO) bo;

        ps.setLong(1, paramBO.getXferRid());
        ps.setInt(2, paramBO.getYoukyuSbt());

        return ps;
    }

    /**
     * <p>[概 要] SQL 実行結果を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rs 実行結果
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    protected List getResult(ResultSet rs) throws SQLException {

        List lst = new ArrayList();
        // 検索結果は1レコードのみ
        if (rs.next()) {
            InfoTransEquipBilRegIntReqDuringGetBO record
                                = new InfoTransEquipBilRegIntReqDuringGetBO();
            record.setCount(rs.getInt("CNT"));
            lst.add(record);
        }
        return lst;
    }
}

/*
 * $Log: InfoTransEquipBilRegIntReqDuringGetDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
