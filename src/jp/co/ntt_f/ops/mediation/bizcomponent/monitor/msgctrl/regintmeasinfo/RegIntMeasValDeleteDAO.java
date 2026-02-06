package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.regintmeasinfo;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.util.db.AbstractDeleteDAO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] 定間隔計測値削除永続化クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 */
final class RegIntMeasValDeleteDAO extends AbstractDeleteDAO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RegIntMeasValDeleteDAO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ヒント句です。
     */
    private static final String HINT = DBUtil.createDelHint("",
                    "RegIntMeasValDeleteDAO");

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(RegIntMeasValDeleteDAO.class);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "定間隔計測値削除";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザ ID
     */
    public RegIntMeasValDeleteDAO(String userId) {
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

        RegIntMeasValDeleteBO rec = (RegIntMeasValDeleteBO) bo;

        StringBuffer sql = new StringBuffer();
        sql.append("DELETE ");
        sql.append(HINT);
        sql.append(" FROM");
        sql.append(" E_TEIKAN T"); // 定間隔計測値
        sql.append(" WHERE");
        sql.append(" T.A_TEIKAN_KID IN ");
        sql.append(" (");
        sql.append(" SELECT");
        sql.append(" R.A_TEIKAN_KID");
        sql.append(" FROM");
        sql.append(" E_REQUEST R"); // 要求管理
        sql.append(" WHERE");
        sql.append(" R.A_XFER_ID IN ( ?");     // 情報転送装置 ID
        for (int i = 2; i <= rec.getXferId().size(); i++) {
            sql.append(" , ?");
        }
        sql.append(" )");
        sql.append(" AND");
        sql.append(" R.A_YOUKYU_SBT = ?"); // 要求種別 CD 「定間隔計測」
        sql.append(" )");

        return sql.toString();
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

        RegIntMeasValDeleteBO paramBO = (RegIntMeasValDeleteBO) bo;

        String xferId;
        int paramNum = 1;
        for (int i = 0; i < paramBO.getXferId().size(); i++) {
            xferId = (String) paramBO.getXferId().get(i);
            ps.setString(paramNum++, xferId);
        }
        ps.setInt(paramNum++, paramBO.getYoukyuSbt());

        return ps;
    }
}

/*
 * $Log: RegIntMeasValDeleteDAO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
